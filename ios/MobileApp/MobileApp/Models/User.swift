import Foundation

struct User: Codable, Identifiable {
    let id: Int64
    let username: String
    let email: String
    let fullName: String?
    let profileImageUrl: String?
    let roles: [String]?
    let createdAt: String?
    let updatedAt: String?
}

struct AuthRequest: Codable {
    let usernameOrEmail: String
    let password: String
}

struct RegisterRequest: Codable {
    let username: String
    let email: String
    let password: String
    let fullName: String?
}

struct AuthResponse: Codable {
    let token: String
    let tokenType: String
    let userId: Int64
    let username: String
    let email: String
    let fullName: String?
}
