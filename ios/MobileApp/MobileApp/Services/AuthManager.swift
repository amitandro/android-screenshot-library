import Foundation
import SwiftUI

class AuthManager: ObservableObject {
    @Published var isAuthenticated = false
    @Published var currentUser: User?
    @Published var isLoading = false
    @Published var error: String?
    
    private let networkService = NetworkService.shared
    
    init() {
        checkAuthentication()
    }
    
    private func checkAuthentication() {
        if let token = UserDefaults.standard.string(forKey: "jwt_token"), !token.isEmpty {
            isAuthenticated = true
            Task {
                await fetchCurrentUser()
            }
        }
    }
    
    @MainActor
    func login(usernameOrEmail: String, password: String) async {
        isLoading = true
        error = nil
        
        do {
            let request = AuthRequest(usernameOrEmail: usernameOrEmail, password: password)
            let response: AuthResponse = try await networkService.request(
                endpoint: "auth/login",
                method: "POST",
                body: request
            )
            
            networkService.setToken(response.token)
            UserDefaults.standard.set(response.userId, forKey: "user_id")
            
            isAuthenticated = true
            await fetchCurrentUser()
        } catch {
            self.error = "Login failed. Please check your credentials."
            print("Login error: \(error)")
        }
        
        isLoading = false
    }
    
    @MainActor
    func register(username: String, email: String, password: String, fullName: String?) async -> Bool {
        isLoading = true
        error = nil
        
        do {
            let request = RegisterRequest(
                username: username,
                email: email,
                password: password,
                fullName: fullName
            )
            let _: User = try await networkService.request(
                endpoint: "auth/register",
                method: "POST",
                body: request
            )
            
            isLoading = false
            return true
        } catch {
            self.error = "Registration failed. Please try again."
            print("Register error: \(error)")
            isLoading = false
            return false
        }
    }
    
    @MainActor
    func fetchCurrentUser() async {
        do {
            let user: User = try await networkService.request(endpoint: "users/me")
            currentUser = user
        } catch {
            print("Fetch user error: \(error)")
        }
    }
    
    @MainActor
    func logout() {
        networkService.clearToken()
        isAuthenticated = false
        currentUser = nil
    }
}
