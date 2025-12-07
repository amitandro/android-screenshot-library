import Foundation

struct HealthResponse: Codable {
    let status: String
    let message: String
}

class ApiService {
    private let baseURL = "http://localhost:8080"
    
    func getHealth(completion: @escaping (Result<HealthResponse, Error>) -> Void) {
        guard let url = URL(string: "\(baseURL)/api/health") else {
            completion(.failure(NSError(domain: "Invalid URL", code: -1)))
            return
        }
        
        var request = URLRequest(url: url)
        request.httpMethod = "GET"
        
        URLSession.shared.dataTask(with: request) { data, response, error in
            if let error = error {
                completion(.failure(error))
                return
            }
            
            guard let data = data else {
                completion(.failure(NSError(domain: "No data", code: -1)))
                return
            }
            
            do {
                let healthResponse = try JSONDecoder().decode(HealthResponse.self, from: data)
                completion(.success(healthResponse))
            } catch {
                completion(.failure(error))
            }
        }.resume()
    }
    
    func getHello(completion: @escaping (Result<[String: String], Error>) -> Void) {
        guard let url = URL(string: "\(baseURL)/api/hello") else {
            completion(.failure(NSError(domain: "Invalid URL", code: -1)))
            return
        }
        
        var request = URLRequest(url: url)
        request.httpMethod = "GET"
        
        URLSession.shared.dataTask(with: request) { data, response, error in
            if let error = error {
                completion(.failure(error))
                return
            }
            
            guard let data = data else {
                completion(.failure(NSError(domain: "No data", code: -1)))
                return
            }
            
            do {
                let helloResponse = try JSONDecoder().decode([String: String].self, from: data)
                completion(.success(helloResponse))
            } catch {
                completion(.failure(error))
            }
        }.resume()
    }
}
