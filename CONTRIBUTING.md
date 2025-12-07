# Contributing to Screenshot Library

Thank you for your interest in contributing to the Screenshot Library project! This document provides guidelines and instructions for contributing.

## Code of Conduct

Please be respectful and constructive in all interactions. We aim to foster an inclusive and welcoming environment.

## How to Contribute

### Reporting Bugs

1. Check if the bug has already been reported in Issues
2. If not, create a new issue with:
   - Clear title and description
   - Steps to reproduce
   - Expected vs actual behavior
   - Platform/environment details
   - Screenshots if applicable

### Suggesting Features

1. Check if the feature has been suggested
2. Create an issue describing:
   - Use case and motivation
   - Proposed solution
   - Alternative approaches considered
   - Impact on existing functionality

### Pull Requests

1. **Fork the repository**

2. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

3. **Make your changes**
   - Follow existing code style
   - Add tests for new functionality
   - Update documentation as needed
   - Keep commits atomic and well-described

4. **Test your changes**
   - Android: Run `./gradlew test`
   - iOS: Run tests in Xcode
   - Backend: Run `mvn test`

5. **Commit with clear messages**
   ```bash
   git commit -m "Add feature: description of what you added"
   ```

6. **Push to your fork**
   ```bash
   git push origin feature/your-feature-name
   ```

7. **Create a Pull Request**
   - Provide a clear description
   - Reference related issues
   - Ensure CI checks pass

## Development Setup

### Android

```bash
cd android
./gradlew build
```

Requirements:
- Android Studio
- JDK 17
- Android SDK 24+

### iOS

```bash
cd ios
pod install
open ScreenshotLibrary.xcworkspace
```

Requirements:
- Xcode 14+
- macOS
- CocoaPods

### Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Requirements:
- Java 17+
- Maven 3.6+

## Coding Standards

### Android (Kotlin)

- Follow [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Use meaningful variable names
- Maximum line length: 120 characters
- Use ktlint for formatting

### iOS (Swift)

- Follow [Swift API Design Guidelines](https://swift.org/documentation/api-design-guidelines/)
- Use SwiftLint
- Prefer Swift over Objective-C
- Document public APIs

### Backend (Java)

- Follow [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)
- Use Lombok judiciously
- Write JavaDoc for public methods
- Prefer composition over inheritance

## Testing Guidelines

### Unit Tests

- Write tests for all new functionality
- Aim for >80% code coverage
- Use meaningful test names
- Follow AAA pattern (Arrange, Act, Assert)

### Integration Tests

- Test API endpoints
- Test database interactions
- Test mobile-backend integration

## Documentation

- Update README files for significant changes
- Add JavaDoc/KDoc/comments for complex logic
- Update API documentation
- Include examples for new features

## Commit Message Format

```
<type>(<scope>): <subject>

<body>

<footer>
```

Types:
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation
- `style`: Formatting
- `refactor`: Code restructuring
- `test`: Adding tests
- `chore`: Maintenance

Example:
```
feat(android): add screenshot compression

Implement JPEG compression for screenshots to reduce file size.
Compression quality is configurable via settings.

Closes #123
```

## Review Process

1. Maintainer reviews the PR
2. Feedback is provided if changes needed
3. Once approved, PR is merged
4. Contributor is credited in release notes

## Questions?

- Open an issue for general questions
- Tag maintainers for urgent matters
- Check existing documentation first

## License

By contributing, you agree that your contributions will be licensed under the MIT License.

---

Thank you for contributing to Screenshot Library! 🎉
