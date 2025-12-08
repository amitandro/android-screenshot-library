import Foundation

struct Task: Codable, Identifiable {
    let id: Int64
    let title: String
    let description: String?
    let status: TaskStatus
    let priority: TaskPriority
    let dueDate: String?
    let createdAt: String?
    let updatedAt: String?
    let completedAt: String?
    let userId: Int64
}

enum TaskStatus: String, Codable, CaseIterable {
    case PENDING
    case IN_PROGRESS
    case COMPLETED
    case CANCELLED
    
    var displayName: String {
        switch self {
        case .PENDING: return "Pending"
        case .IN_PROGRESS: return "In Progress"
        case .COMPLETED: return "Completed"
        case .CANCELLED: return "Cancelled"
        }
    }
}

enum TaskPriority: String, Codable, CaseIterable {
    case LOW
    case MEDIUM
    case HIGH
    case URGENT
    
    var displayName: String {
        rawValue.capitalized
    }
}

struct TaskRequest: Codable {
    let title: String
    let description: String?
    let status: TaskStatus?
    let priority: TaskPriority?
    let dueDate: String?
}

struct TaskStats: Codable {
    let pending: Int64
    let inProgress: Int64
    let completed: Int64
    let cancelled: Int64
    
    var total: Int64 {
        pending + inProgress + completed + cancelled
    }
}

struct PagedResponse<T: Codable>: Codable {
    let content: [T]
    let totalElements: Int64
    let totalPages: Int
    let number: Int
    let size: Int
}
