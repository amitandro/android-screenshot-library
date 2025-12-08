import Foundation

class TaskService: ObservableObject {
    @Published var tasks: [Task] = []
    @Published var stats: TaskStats?
    @Published var isLoading = false
    @Published var error: String?
    
    private let networkService = NetworkService.shared
    
    @MainActor
    func fetchTasks() async {
        isLoading = true
        error = nil
        
        do {
            let response: PagedResponse<Task> = try await networkService.request(
                endpoint: "tasks?page=0&size=50"
            )
            tasks = response.content
        } catch {
            self.error = "Failed to load tasks"
            print("Fetch tasks error: \(error)")
        }
        
        isLoading = false
    }
    
    @MainActor
    func fetchStats() async {
        do {
            let stats: TaskStats = try await networkService.request(endpoint: "tasks/stats")
            self.stats = stats
        } catch {
            print("Fetch stats error: \(error)")
        }
    }
    
    @MainActor
    func createTask(title: String, description: String?, priority: TaskPriority) async -> Bool {
        isLoading = true
        error = nil
        
        do {
            let request = TaskRequest(
                title: title,
                description: description,
                status: nil,
                priority: priority,
                dueDate: nil
            )
            let _: Task = try await networkService.request(
                endpoint: "tasks",
                method: "POST",
                body: request
            )
            
            await fetchTasks()
            await fetchStats()
            isLoading = false
            return true
        } catch {
            self.error = "Failed to create task"
            print("Create task error: \(error)")
            isLoading = false
            return false
        }
    }
    
    @MainActor
    func updateTaskStatus(taskId: Int64, status: TaskStatus) async {
        do {
            let body = ["status": status.rawValue]
            let _: Task = try await networkService.request(
                endpoint: "tasks/\(taskId)/status",
                method: "PATCH",
                body: body
            )
            
            await fetchTasks()
            await fetchStats()
        } catch {
            self.error = "Failed to update task"
            print("Update task error: \(error)")
        }
    }
    
    @MainActor
    func deleteTask(taskId: Int64) async -> Bool {
        do {
            try await networkService.requestVoid(
                endpoint: "tasks/\(taskId)",
                method: "DELETE"
            )
            
            await fetchTasks()
            await fetchStats()
            return true
        } catch {
            self.error = "Failed to delete task"
            print("Delete task error: \(error)")
            return false
        }
    }
    
    @MainActor
    func getTask(id: Int64) async -> Task? {
        do {
            let task: Task = try await networkService.request(endpoint: "tasks/\(id)")
            return task
        } catch {
            print("Get task error: \(error)")
            return nil
        }
    }
}
