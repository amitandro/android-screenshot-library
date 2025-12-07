import Foundation

struct ApiService {
    static let baseURL = "http://localhost:8080/api/"
    
    static func checkHealth() async throws -> HealthResponse {
        guard let url = URL(string: "\(baseURL)health") else {
            throw ApiError.invalidURL
        }
        
        let (data, _) = try await URLSession.shared.data(from: url)
        return try JSONDecoder().decode(HealthResponse.self, from: data)
    }
    
    static func getUser(id: Int64) async throws -> ApiResponse<User> {
        guard let url = URL(string: "\(baseURL)users/\(id)") else {
            throw ApiError.invalidURL
        }
        
        let (data, _) = try await URLSession.shared.data(from: url)
        return try JSONDecoder().decode(ApiResponse<User>.self, from: data)
    }
    
    static func createUser(name: String, email: String) async throws -> ApiResponse<User> {
        guard let url = URL(string: "\(baseURL)users") else {
            throw ApiError.invalidURL
        }
        
        var request = URLRequest(url: url)
        request.httpMethod = "POST"
        request.setValue("application/json", forHTTPHeaderField: "Content-Type")
        
        let body = ["name": name, "email": email]
        request.httpBody = try JSONEncoder().encode(body)
        
        let (data, _) = try await URLSession.shared.data(for: request)
        return try JSONDecoder().decode(ApiResponse<User>.self, from: data)
    }
}

struct HealthResponse: Codable {
    let status: String
    let message: String
}

struct ApiResponse<T: Codable>: Codable {
    let success: Bool
    let message: String
    let data: T?
}

struct User: Codable {
    let id: Int64
    let name: String
    let email: String
}

enum ApiError: Error {
    case invalidURL
    case invalidResponse
    case decodingError
}
