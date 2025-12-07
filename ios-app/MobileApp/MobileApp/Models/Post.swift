import Foundation

struct Post: Codable {
    let id: Int?
    let title: String
    let content: String
    let authorId: Int?
    let authorName: String?
    let published: Bool?
    let createdAt: String?
    let updatedAt: String?
}
