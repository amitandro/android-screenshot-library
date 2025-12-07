import SwiftUI

struct TaskDetailView: View {
    @EnvironmentObject var taskService: TaskService
    @Environment(\.dismiss) var dismiss
    
    let task: Task
    @State private var showDeleteAlert = false
    
    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 20) {
                // Title
                Text(task.title)
                    .font(.title)
                    .fontWeight(.bold)
                
                // Status and Priority
                HStack(spacing: 16) {
                    // Status
                    HStack(spacing: 8) {
                        Image(systemName: statusIcon)
                            .foregroundColor(statusColor)
                        Text(task.status.displayName)
                            .foregroundColor(statusColor)
                    }
                    
                    Spacer()
                    
                    // Priority
                    HStack(spacing: 8) {
                        Image(systemName: "flag.fill")
                            .foregroundColor(priorityColor)
                        Text(task.priority.displayName)
                    }
                }
                .font(.callout)
                
                Divider()
                
                // Description
                if let description = task.description, !description.isEmpty {
                    VStack(alignment: .leading, spacing: 8) {
                        Text("Description")
                            .font(.headline)
                        
                        Text(description)
                            .foregroundColor(.secondary)
                    }
                    
                    Divider()
                }
                
                // Dates
                VStack(alignment: .leading, spacing: 12) {
                    if let dueDate = task.dueDate {
                        DateInfoRow(icon: "calendar", label: "Due", value: dueDate)
                    }
                    
                    if let createdAt = task.createdAt {
                        DateInfoRow(icon: "clock", label: "Created", value: createdAt)
                    }
                    
                    if let completedAt = task.completedAt {
                        DateInfoRow(icon: "checkmark.circle", label: "Completed", value: completedAt)
                    }
                }
                
                Spacer()
                
                // Action Buttons
                VStack(spacing: 12) {
                    if task.status != .COMPLETED {
                        Button(action: completeTask) {
                            Label("Mark as Complete", systemImage: "checkmark.circle.fill")
                                .frame(maxWidth: .infinity)
                                .padding()
                                .background(Color.green)
                                .foregroundColor(.white)
                                .cornerRadius(10)
                        }
                    }
                    
                    if task.status == .PENDING {
                        Button(action: startTask) {
                            Label("Start Task", systemImage: "play.circle.fill")
                                .frame(maxWidth: .infinity)
                                .padding()
                                .background(Color.blue)
                                .foregroundColor(.white)
                                .cornerRadius(10)
                        }
                    }
                    
                    Button(action: { showDeleteAlert = true }) {
                        Label("Delete Task", systemImage: "trash.fill")
                            .frame(maxWidth: .infinity)
                            .padding()
                            .background(Color.red.opacity(0.1))
                            .foregroundColor(.red)
                            .cornerRadius(10)
                    }
                }
            }
            .padding()
        }
        .navigationBarTitleDisplayMode(.inline)
        .alert("Delete Task", isPresented: $showDeleteAlert) {
            Button("Cancel", role: .cancel) { }
            Button("Delete", role: .destructive) {
                deleteTask()
            }
        } message: {
            Text("Are you sure you want to delete this task?")
        }
    }
    
    private var statusIcon: String {
        switch task.status {
        case .PENDING: return "hourglass"
        case .IN_PROGRESS: return "play.circle"
        case .COMPLETED: return "checkmark.circle.fill"
        case .CANCELLED: return "xmark.circle"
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
    
    private var priorityColor: Color {
        switch task.priority {
        case .LOW: return .green
        case .MEDIUM: return .yellow
        case .HIGH: return .orange
        case .URGENT: return .red
        }
    }
    
    private func completeTask() {
        Task {
            await taskService.updateTaskStatus(taskId: task.id, status: .COMPLETED)
            dismiss()
        }
    }
    
    private func startTask() {
        Task {
            await taskService.updateTaskStatus(taskId: task.id, status: .IN_PROGRESS)
            dismiss()
        }
    }
    
    private func deleteTask() {
        Task {
            let success = await taskService.deleteTask(taskId: task.id)
            if success {
                dismiss()
            }
        }
    }
}

struct DateInfoRow: View {
    let icon: String
    let label: String
    let value: String
    
    var body: some View {
        HStack(spacing: 8) {
            Image(systemName: icon)
                .foregroundColor(.secondary)
            Text("\(label):")
                .foregroundColor(.secondary)
            Text(value)
        }
        .font(.callout)
    }
}

struct TaskDetailView_Previews: PreviewProvider {
    static var previews: some View {
        NavigationStack {
            TaskDetailView(task: Task(
                id: 1,
                title: "Sample Task",
                description: "This is a sample task description",
                status: .PENDING,
                priority: .HIGH,
                dueDate: "2024-12-31",
                createdAt: "2024-01-01",
                updatedAt: nil,
                completedAt: nil,
                userId: 1
            ))
            .environmentObject(TaskService())
        }
    }
}
