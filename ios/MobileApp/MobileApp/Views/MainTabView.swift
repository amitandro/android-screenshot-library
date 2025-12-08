import SwiftUI

struct MainTabView: View {
    @EnvironmentObject var authManager: AuthManager
    @StateObject private var taskService = TaskService()
    
    var body: some View {
        TabView {
            TaskListView()
                .environmentObject(taskService)
                .tabItem {
                    Label("Tasks", systemImage: "checklist")
                }
            
            ProfileView()
                .tabItem {
                    Label("Profile", systemImage: "person.circle")
                }
        }
        .onAppear {
            Task {
                await taskService.fetchTasks()
                await taskService.fetchStats()
            }
        }
    }
}

struct MainTabView_Previews: PreviewProvider {
    static var previews: some View {
        MainTabView()
            .environmentObject(AuthManager())
    }
}
