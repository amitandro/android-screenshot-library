import Foundation

enum APIError: Error {
    case invalidURL
    case networkError(Error)
    case invalidResponse
    case decodingError(Error)
    case serverError(String)
    
    var localizedDescription: String {
        switch self {
        case .invalidURL:
            return "Invalid URL"
        case .networkError(let error):
            return "Network error: \(error.localizedDescription)"
        case .invalidResponse:
            return "Invalid response from server"
        case .decodingError(let error):
            return "Data decoding error: \(error.localizedDescription)"
        case .serverError(let message):
            return message
        }
    }
}

class APIService {
    static let shared = APIService()
    
    private init() {}
    
    private func makeRequest<T: Codable>(
        endpoint: String,
        method: String = "GET",
        body: Codable? = nil
    ) async throws -> T {
        guard let url = URL(string: Config.baseURL + endpoint) else {
            throw APIError.invalidURL
        }
        
        var request = URLRequest(url: url)
        request.httpMethod = method
        request.setValue("application/json", forHTTPHeaderField: "Content-Type")
        
        // Add auth token if available
        if let token = TokenManager.shared.getToken() {
            request.setValue("Bearer \(token)", forHTTPHeaderField: "Authorization")
        }
        
        // Add body if present
        if let body = body {
            request.httpBody = try JSONEncoder().encode(body)
        }
        
        do {
            let (data, response) = try await URLSession.shared.data(for: request)
            
            guard let httpResponse = response as? HTTPURLResponse,
                  (200...299).contains(httpResponse.statusCode) else {
                throw APIError.invalidResponse
            }
            
            let decoder = JSONDecoder()
            let result = try decoder.decode(T.self, from: data)
            return result
        } catch let error as DecodingError {
            throw APIError.decodingError(error)
        } catch let error as APIError {
            throw error
        } catch {
            throw APIError.networkError(error)
        }
    }
    
    // MARK: - Authentication
    
    func register(request: RegisterRequest) async throws -> AuthResponse {
        let response: ApiResponse<AuthResponse> = try await makeRequest(
            endpoint: "auth/register",
            method: "POST",
            body: request
        )
        
        if let data = response.data {
            return data
        } else {
            throw APIError.serverError(response.message ?? "Registration failed")
        }
    }
    
    func login(request: LoginRequest) async throws -> AuthResponse {
        let response: ApiResponse<AuthResponse> = try await makeRequest(
            endpoint: "auth/login",
            method: "POST",
            body: request
        )
        
        if let data = response.data {
            return data
        } else {
            throw APIError.serverError(response.message ?? "Login failed")
        }
    }
    
    // MARK: - Users
    
    func getAllUsers() async throws -> [User] {
        let response: ApiResponse<[User]> = try await makeRequest(endpoint: "users")
        return response.data ?? []
    }
    
    func getCurrentUser() async throws -> User {
        let response: ApiResponse<User> = try await makeRequest(endpoint: "users/me")
        
        if let data = response.data {
            return data
        } else {
            throw APIError.serverError(response.message ?? "Failed to fetch user")
        }
    }
    
    // MARK: - Posts
    
    func getAllPosts() async throws -> [Post] {
        let response: ApiResponse<[Post]> = try await makeRequest(endpoint: "posts")
        return response.data ?? []
    }
    
    func getPublishedPosts() async throws -> [Post] {
        let response: ApiResponse<[Post]> = try await makeRequest(endpoint: "posts/published")
        return response.data ?? []
    }
    
    func createPost(post: Post) async throws -> Post {
        let response: ApiResponse<Post> = try await makeRequest(
            endpoint: "posts",
            method: "POST",
            body: post
        )
        
        if let data = response.data {
            return data
        } else {
            throw APIError.serverError(response.message ?? "Failed to create post")
        }
    }
    
    func updatePost(id: Int, post: Post) async throws -> Post {
        let response: ApiResponse<Post> = try await makeRequest(
            endpoint: "posts/\(id)",
            method: "PUT",
            body: post
        )
        
        if let data = response.data {
            return data
        } else {
            throw APIError.serverError(response.message ?? "Failed to update post")
        }
    }
    
    func deletePost(id: Int) async throws {
        let _: ApiResponse<String> = try await makeRequest(
            endpoint: "posts/\(id)",
            method: "DELETE"
        )
    }
}
