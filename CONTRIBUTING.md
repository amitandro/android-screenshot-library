# Contributing to Screenshot Library

Thank you for your interest in contributing to the Screenshot Library project! This document provides guidelines and instructions for contributing.

## Code of Conduct

By participating in this project, you agree to maintain a respectful and collaborative environment.

## How to Contribute

### Reporting Bugs

1. **Check existing issues** to avoid duplicates
2. **Use the bug report template** when creating a new issue
3. **Include detailed information:**
   - Steps to reproduce
   - Expected behavior
   - Actual behavior
   - Environment details (OS, versions, device)
   - Screenshots or logs if applicable

### Suggesting Features

1. **Check existing feature requests** first
2. **Use the feature request template**
3. **Provide clear use cases** and benefits
4. **Be open to discussion** about implementation

### Pull Requests

#### Before You Start

1. **Fork the repository**
2. **Create a feature branch** from `develop`:
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. **Check for existing work** on similar features

#### Development Guidelines

##### Android Development

- Follow Kotlin coding conventions
- Use Jetpack Compose best practices
- Write unit tests for new features
- Update documentation as needed
- Run lint before committing:
  ```bash
  ./gradlew lint
  ```

##### iOS Development

- Follow Swift style guide
- Use SwiftUI best practices
- Write unit tests for new features
- Run SwiftLint if available
- Update documentation as needed

##### Backend Development

- Follow Java/Spring Boot best practices
- Write unit and integration tests
- Document API changes in Swagger
- Run tests before committing:
  ```bash
  mvn test
  ```

#### Code Style

**Kotlin (Android):**
```kotlin
// Use descriptive names
fun uploadScreenshot(file: File): Result<UploadResponse>

// Use proper spacing
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Implementation
    }
}
```

**Swift (iOS):**
```swift
// Use descriptive names
func uploadScreenshot(imageData: Data) -> Result<Response, Error>

// Use proper spacing
class ScreenshotService: ObservableObject {
    func captureScreenshot() {
        // Implementation
    }
}
```

**Java (Backend):**
```java
// Use descriptive names
public Screenshot saveScreenshot(MultipartFile file) {
    // Implementation
}

// Follow Spring Boot conventions
@RestController
@RequestMapping("/api/screenshots")
public class ScreenshotController {
    // Implementation
}
```

#### Testing

- Write unit tests for all new features
- Maintain or improve code coverage
- Test on multiple devices/platforms
- Include integration tests where appropriate

**Running Tests:**

```bash
# Android
cd android
./gradlew test

# Backend
cd backend
mvn test

# iOS
# Run tests in Xcode: Cmd + U
```

#### Commit Messages

Use clear, descriptive commit messages following this format:

```
type(scope): subject

body (optional)

footer (optional)
```

**Types:**
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation changes
- `style`: Code style changes (formatting, etc.)
- `refactor`: Code refactoring
- `test`: Adding or updating tests
- `chore`: Maintenance tasks

**Examples:**
```
feat(android): add screenshot compression before upload

fix(backend): resolve file upload size limit issue

docs(api): update API specification with new endpoints

test(ios): add unit tests for ScreenshotService
```

#### Pull Request Process

1. **Update documentation** for any changed functionality
2. **Add tests** for new features
3. **Update the README** if needed
4. **Run all tests** and ensure they pass
5. **Update version numbers** if applicable
6. **Create the pull request:**
   - Use a clear, descriptive title
   - Reference related issues
   - Describe what changed and why
   - Include screenshots for UI changes

7. **Address review feedback** promptly
8. **Ensure CI/CD checks pass**

#### Pull Request Template

```markdown
## Description
Brief description of changes

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Breaking change
- [ ] Documentation update

## Testing
- [ ] Unit tests pass
- [ ] Integration tests pass
- [ ] Manual testing completed

## Checklist
- [ ] Code follows project style guidelines
- [ ] Self-review completed
- [ ] Documentation updated
- [ ] Tests added/updated
- [ ] No new warnings generated
```

## Development Setup

See [SETUP_GUIDE.md](docs/SETUP_GUIDE.md) for detailed setup instructions.

### Quick Start

```bash
# Clone your fork
git clone https://github.com/YOUR_USERNAME/screenshot-library.git
cd screenshot-library

# Add upstream remote
git remote add upstream https://github.com/ORIGINAL_OWNER/screenshot-library.git

# Create feature branch
git checkout -b feature/my-feature

# Make changes and commit
git add .
git commit -m "feat(scope): description"

# Push to your fork
git push origin feature/my-feature
```

## Project Structure

```
screenshot-library/
├── android/          # Android application
├── ios/             # iOS application
├── backend/         # Spring Boot backend
├── docs/            # Documentation
│   ├── api/        # API documentation
│   └── ...
├── .github/         # GitHub workflows
└── ...
```

## Branching Strategy

- `master`: Production-ready code
- `develop`: Development branch
- `feature/*`: New features
- `bugfix/*`: Bug fixes
- `hotfix/*`: Urgent fixes for production

## Release Process

1. Create release branch from `develop`
2. Update version numbers
3. Update CHANGELOG.md
4. Create pull request to `master`
5. Tag release after merge
6. Deploy to production

## Code Review Guidelines

### For Contributors

- Be open to feedback
- Respond to comments promptly
- Make requested changes
- Keep discussions professional

### For Reviewers

- Be constructive and respectful
- Explain the reasoning behind suggestions
- Approve when ready or request changes
- Focus on code quality and best practices

## Questions or Need Help?

- **Documentation**: Check the [docs](docs/) directory
- **Issues**: Search existing GitHub issues
- **Discussions**: Use GitHub Discussions for questions
- **Email**: Contact maintainers (if provided)

## Recognition

Contributors will be recognized in:
- CONTRIBUTORS.md file
- Release notes
- Project documentation

## License

By contributing, you agree that your contributions will be licensed under the same license as the project (MIT License).

---

Thank you for contributing to Screenshot Library! 🎉
