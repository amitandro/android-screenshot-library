import Foundation

struct ScreenshotUploadRequest: Codable {
    let deviceId: String
    let platform: String
    let timestamp: Int64
    let filePath: String
}

struct ScreenshotUploadResponse: Codable {
    let id: Int64
    let message: String
    let url: String?
}

struct ScreenshotMetadata: Codable, Identifiable {
    let id: Int64
    let deviceId: String
    let platform: String
    let timestamp: Int64
    let filePath: String
    let uploadedAt: String
}
