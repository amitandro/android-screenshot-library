import Foundation

struct User: Codable {
    let id: Int
    let username: String
    let email: String
    let fullName: String?
    let phoneNumber: String?
    let role: String
    let active: Bool
    let createdAt: String
}
