import SwiftUI

struct ProfileView: View {
    @EnvironmentObject var authManager: AuthManager
    @State private var showLogoutAlert = false
    
    var body: some View {
        NavigationStack {
            List {
                // Profile Section
                Section {
                    HStack(spacing: 16) {
                        Image(systemName: "person.circle.fill")
                            .font(.system(size: 60))
                            .foregroundColor(.blue)
                        
                        VStack(alignment: .leading, spacing: 4) {
                            if let user = authManager.currentUser {
                                Text(user.fullName ?? user.username)
                                    .font(.headline)
                                
                                Text(user.email)
                                    .font(.subheadline)
                                    .foregroundColor(.secondary)
                            } else {
                                Text("Loading...")
                                    .foregroundColor(.secondary)
                            }
                        }
                    }
                    .padding(.vertical, 8)
                }
                
                // Account Info
                if let user = authManager.currentUser {
                    Section("Account Information") {
                        InfoRow(icon: "person", label: "Username", value: user.username)
                        InfoRow(icon: "envelope", label: "Email", value: user.email)
                        if let fullName = user.fullName {
                            InfoRow(icon: "textformat", label: "Full Name", value: fullName)
                        }
                        if let createdAt = user.createdAt {
                            InfoRow(icon: "calendar", label: "Member Since", value: formatDate(createdAt))
                        }
                    }
                }
                
                // App Info
                Section("About") {
                    InfoRow(icon: "info.circle", label: "Version", value: "1.0.0")
                    InfoRow(icon: "gear", label: "Build", value: "1")
                }
                
                // Logout
                Section {
                    Button(action: { showLogoutAlert = true }) {
                        HStack {
                            Image(systemName: "rectangle.portrait.and.arrow.right")
                                .foregroundColor(.red)
                            Text("Logout")
                                .foregroundColor(.red)
                        }
                    }
                }
            }
            .navigationTitle("Profile")
            .alert("Logout", isPresented: $showLogoutAlert) {
                Button("Cancel", role: .cancel) { }
                Button("Logout", role: .destructive) {
                    authManager.logout()
                }
            } message: {
                Text("Are you sure you want to logout?")
            }
            .refreshable {
                await authManager.fetchCurrentUser()
            }
        }
    }
    
    private func formatDate(_ dateString: String) -> String {
        // Simple date formatting - in production, use proper date parsing
        if let index = dateString.firstIndex(of: "T") {
            return String(dateString[..<index])
        }
        return dateString
    }
}

struct InfoRow: View {
    let icon: String
    let label: String
    let value: String
    
    var body: some View {
        HStack {
            Label(label, systemImage: icon)
                .foregroundColor(.secondary)
            Spacer()
            Text(value)
        }
    }
}

struct ProfileView_Previews: PreviewProvider {
    static var previews: some View {
        ProfileView()
            .environmentObject(AuthManager())
    }
}
