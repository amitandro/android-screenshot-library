import Foundation

struct ApiResponse: Codable {
    let message: String?
    let status: String?
}

class ApiService {
    static let shared = ApiService()
    
    private let baseURL = "http://localhost:8080/" // Update with your backend URL
    private let session: URLSession
    
    private init() {
        let configuration = URLSessionConfiguration.default
        configuration.timeoutIntervalForRequest = 30
        configuration.timeoutIntervalForResource = 60
        self.session = URLSession(configuration: configuration)
    }
    
    func getHealth() async throws -> [String: String] {
        return try await performRequest(endpoint: "api/v1/health")
    }
    
    func getHello() async throws -> [String: String] {
        return try await performRequest(endpoint: "api/v1/hello")
    }
    
    private func performRequest(endpoint: String) async throws -> [String: String] {
        guard let url = URL(string: baseURL + endpoint) else {
            throw ApiError.invalidURL
        }
        
        var request = URLRequest(url: url)
        request.httpMethod = "GET"
        request.setValue("application/json", forHTTPHeaderField: "Content-Type")
        request.setValue("application/json", forHTTPHeaderField: "Accept")
        
        let (data, response) = try await session.data(for: request)
        
        guard let httpResponse = response as? HTTPURLResponse else {
            throw ApiError.invalidResponse
        }
        
        guard (200...299).contains(httpResponse.statusCode) else {
            throw ApiError.httpError(statusCode: httpResponse.statusCode)
        }
        
        guard let json = try JSONSerialization.jsonObject(with: data) as? [String: String] else {
            throw ApiError.decodingError
        }
        
        return json
    }
}

enum ApiError: Error {
    case invalidURL
    case invalidResponse
    case httpError(statusCode: Int)
    case decodingError
}
