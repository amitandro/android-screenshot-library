import Foundation

class TokenManager {
    static let shared = TokenManager()
    
    private let defaults = UserDefaults.standard
    private let tokenKey = "auth_token"
    private let userIdKey = "user_id"
    private let usernameKey = "username"
    
    private init() {}
    
    func saveToken(_ token: String) {
        defaults.set(token, forKey: tokenKey)
    }
    
    func getToken() -> String? {
        return defaults.string(forKey: tokenKey)
    }
    
    func saveUserId(_ userId: Int) {
        defaults.set(userId, forKey: userIdKey)
    }
    
    func getUserId() -> Int? {
        let userId = defaults.integer(forKey: userIdKey)
        return userId != 0 ? userId : nil
    }
    
    func saveUsername(_ username: String) {
        defaults.set(username, forKey: usernameKey)
    }
    
    func getUsername() -> String? {
        return defaults.string(forKey: usernameKey)
    }
    
    func isLoggedIn() -> Bool {
        return getToken() != nil
    }
    
    func clearAll() {
        defaults.removeObject(forKey: tokenKey)
        defaults.removeObject(forKey: userIdKey)
        defaults.removeObject(forKey: usernameKey)
    }
}
