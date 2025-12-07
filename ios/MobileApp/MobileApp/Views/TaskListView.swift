import SwiftUI

struct TaskListView: View {
    @EnvironmentObject var taskService: TaskService
    @State private var showCreateTask = false
    
    var body: some View {
        NavigationStack {
            VStack(spacing: 0) {
                // Stats Section
                if let stats = taskService.stats {
                    StatsView(stats: stats)
                        .padding()
                }
                
                // Tasks List
                if taskService.isLoading && taskService.tasks.isEmpty {
                    Spacer()
                    ProgressView()
                    Spacer()
                } else if taskService.tasks.isEmpty {
                    Spacer()
                    EmptyStateView()
                    Spacer()
                } else {
                    List {
                        ForEach(taskService.tasks) { task in
                            NavigationLink(destination: TaskDetailView(task: task)) {
                                TaskRowView(task: task)
                            }
                            .swipeActions(edge: .trailing) {
                                Button(role: .destructive) {
                                    deleteTask(task)
                                } label: {
                                    Label("Delete", systemImage: "trash")
                                }
                            }
                            .swipeActions(edge: .leading) {
                                if task.status != .COMPLETED {
                                    Button {
                                        completeTask(task)
                                    } label: {
                                        Label("Complete", systemImage: "checkmark")
                                    }
                                    .tint(.green)
                                }
                            }
                        }
                    }
                    .listStyle(.plain)
                    .refreshable {
                        await refreshData()
                    }
                }
            }
            .navigationTitle("My Tasks")
            .toolbar {
                ToolbarItem(placement: .navigationBarTrailing) {
                    Button {
                        showCreateTask = true
                    } label: {
                        Image(systemName: "plus")
                    }
                }
            }
            .sheet(isPresented: $showCreateTask) {
                CreateTaskView()
                    .environmentObject(taskService)
            }
        }
    }
    
    private func refreshData() async {
        await taskService.fetchTasks()
        await taskService.fetchStats()
    }
    
    private func deleteTask(_ task: Task) {
        Task {
            await taskService.deleteTask(taskId: task.id)
        }
    }
    
    private func completeTask(_ task: Task) {
        Task {
            await taskService.updateTaskStatus(taskId: task.id, status: .COMPLETED)
        }
    }
}

struct StatsView: View {
    let stats: TaskStats
    
    var body: some View {
        HStack(spacing: 12) {
            StatCard(title: "Pending", count: Int(stats.pending), color: .orange)
            StatCard(title: "In Progress", count: Int(stats.inProgress), color: .blue)
            StatCard(title: "Completed", count: Int(stats.completed), color: .green)
        }
    }
}

struct StatCard: View {
    let title: String
    let count: Int
    let color: Color
    
    var body: some View {
        VStack(spacing: 4) {
            Text("\(count)")
                .font(.title2)
                .fontWeight(.bold)
                .foregroundColor(color)
            
            Text(title)
                .font(.caption)
                .foregroundColor(color)
        }
        .frame(maxWidth: .infinity)
        .padding(.vertical, 12)
        .background(color.opacity(0.1))
        .cornerRadius(8)
    }
}

struct EmptyStateView: View {
    var body: some View {
        VStack(spacing: 16) {
            Image(systemName: "checkmark.circle")
                .font(.system(size: 60))
                .foregroundColor(.blue)
            
            Text("No tasks yet")
                .font(.headline)
            
            Text("Tap + to create your first task")
                .foregroundColor(.secondary)
        }
    }
}

struct TaskRowView: View {
    let task: Task
    
    var body: some View {
        HStack(spacing: 12) {
            // Priority indicator
            Circle()
                .fill(priorityColor)
                .frame(width: 10, height: 10)
            
            VStack(alignment: .leading, spacing: 4) {
                Text(task.title)
                    .fontWeight(.medium)
                    .lineLimit(1)
                
                if let description = task.description {
                    Text(description)
                        .font(.caption)
                        .foregroundColor(.secondary)
                        .lineLimit(1)
                }
            }
            
            Spacer()
            
            // Status badge
            Text(task.status.displayName)
                .font(.caption)
                .fontWeight(.medium)
                .padding(.horizontal, 8)
                .padding(.vertical, 4)
                .background(statusColor.opacity(0.1))
                .foregroundColor(statusColor)
                .cornerRadius(4)
        }
        .padding(.vertical, 4)
    }
    
    private var priorityColor: Color {
        switch task.priority {
        case .LOW: return .green
        case .MEDIUM: return .yellow
        case .HIGH: return .orange
        case .URGENT: return .red
        }
    }
    
    private var statusColor: Color {
        switch task.status {
        case .PENDING: return .orange
        case .IN_PROGRESS: return .blue
        case .COMPLETED: return .green
        case .CANCELLED: return .red
        }
    }
}

struct TaskListView_Previews: PreviewProvider {
    static var previews: some View {
        TaskListView()
            .environmentObject(TaskService())
    }
}
