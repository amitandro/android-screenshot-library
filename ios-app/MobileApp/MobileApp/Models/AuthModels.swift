import Foundation

struct LoginRequest: Codable {
    let username: String
    let password: String
}

struct RegisterRequest: Codable {
    let username: String
    let email: String
    let password: String
    let fullName: String?
    let phoneNumber: String?
}

struct AuthResponse: Codable {
    let token: String
    let type: String
    let userId: Int
    let username: String
    let email: String
    let role: String
}

struct ApiResponse<T: Codable>: Codable {
    let success: Bool
    let message: String?
    let data: T?
}
