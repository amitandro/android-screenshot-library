import UIKit

class ViewController: UIViewController {
    
    private let titleLabel: UILabel = {
        let label = UILabel()
        label.text = "iOS App"
        label.font = UIFont.boldSystemFont(ofSize: 24)
        label.textAlignment = .center
        label.translatesAutoresizingMaskIntoConstraints = false
        return label
    }()
    
    private let testButton: UIButton = {
        let button = UIButton(type: .system)
        button.setTitle("Test API Connection", for: .normal)
        button.titleLabel?.font = UIFont.systemFont(ofSize: 18)
        button.translatesAutoresizingMaskIntoConstraints = false
        return button
    }()
    
    private let responseLabel: UILabel = {
        let label = UILabel()
        label.text = "Tap button to test API"
        label.font = UIFont.systemFont(ofSize: 16)
        label.textAlignment = .center
        label.numberOfLines = 0
        label.translatesAutoresizingMaskIntoConstraints = false
        return label
    }()
    
    private let apiService = ApiService()
    
    override func viewDidLoad() {
        super.viewDidLoad()
        setupUI()
        setupActions()
    }
    
    private func setupUI() {
        view.backgroundColor = .systemBackground
        
        view.addSubview(titleLabel)
        view.addSubview(testButton)
        view.addSubview(responseLabel)
        
        NSLayoutConstraint.activate([
            titleLabel.centerXAnchor.constraint(equalTo: view.centerXAnchor),
            titleLabel.topAnchor.constraint(equalTo: view.safeAreaLayoutGuide.topAnchor, constant: 100),
            
            testButton.centerXAnchor.constraint(equalTo: view.centerXAnchor),
            testButton.topAnchor.constraint(equalTo: titleLabel.bottomAnchor, constant: 40),
            
            responseLabel.centerXAnchor.constraint(equalTo: view.centerXAnchor),
            responseLabel.topAnchor.constraint(equalTo: testButton.bottomAnchor, constant: 40),
            responseLabel.leadingAnchor.constraint(equalTo: view.leadingAnchor, constant: 20),
            responseLabel.trailingAnchor.constraint(equalTo: view.trailingAnchor, constant: -20)
        ])
    }
    
    private func setupActions() {
        testButton.addTarget(self, action: #selector(testApiConnection), for: .touchUpInside)
    }
    
    @objc private func testApiConnection() {
        apiService.getHealth { [weak self] result in
            DispatchQueue.main.async {
                switch result {
                case .success(let response):
                    self?.responseLabel.text = "Status: \(response.status)\nMessage: \(response.message)"
                case .failure(let error):
                    self?.responseLabel.text = "Error: \(error.localizedDescription)"
                }
            }
        }
    }
}
