# Contributing to floppa_project

First off, thank you for considering contributing to **floppa_project ** — your help makes this collaborative project stronger and more efficient.

This document provides all the essential guidelines you'll need to make successful and impactful contributions. Whether you're fixing a typo or adding a major feature, your contribution is welcome.

---

## Why These Guidelines Matter

Following these guidelines shows that you respect the time and effort of other contributors and maintainers. It helps streamline the process of issue resolution, bug fixing, feature requests, and reviews.

---

## What You Can Contribute

We welcome contributions of all types:

- Bug reports
- Feature suggestions
- Documentation improvements
- Code fixes and new features
- Test enhancements

We are **not currently accepting** support-related questions or general inquiries through the issue tracker. For any questions, please contact the team directly.

---

## Ground Rules

- Create issues for any major changes before coding.
- Keep feature branches small and focused on a single concern.
- Write and maintain meaningful tests for your additions (`mvn test`).
- Ensure your code passes formatting checks (`mvn spotless:check`) before submitting.
- Avoid unnecessary complexity — use helper methods and classes only when justified.
- Use respectful, inclusive, and professional language at all times.

---

## Getting Started

### Prerequisites

- **Java 21**
- **Maven 3.x**
- **MongoDB** running locally

### Build & Run

```bash
mvn clean compile
mvn exec:java   # or however the app is launched
```

### Tests

```bash
mvn test
```

### Code Formatting

```bash
# Check formatting
mvn spotless:check

# Auto-fix formatting
mvn spotless:apply
```

> The CI pipeline runs formatting checks and tests automatically on every push to `main` or `develop` and on every pull request targeting those branches.

---

## Branch Naming Convention

| Type | Pattern | Example |
|------|---------|---------|
| Feature | `feature/<short-description>` | `feature/add-sale-endpoint` |
| Bug fix | `fix/<short-description>` | `fix/offer-validation-error` |
| Refactor | `refactor/<short-description>` | `refactor/product-service` |
| Tests | `test/<short-description>` | `test/sale-integration` |
| Docs | `docs/<short-description>` | `docs/update-readme` |

All branches should be created from `develop`, not from `main`.

---

## Workflow for a Significant Change

1. Create an issue describing the change.
2. Create a new branch from `develop` following the naming convention above.
3. Make your changes, keeping commits small and focused.
4. Add or update tests as needed.
5. Run `mvn spotless:apply` to enforce formatting.
6. Verify all tests pass with `mvn test`.
7. Submit a pull request targeting `develop` and describe your change clearly.

## Workflow for Small Fixes (e.g. typo or formatting)

1. Create an issue describing the fix.
2. Wait for approval.
3. Create a branch and apply the fix.
4. Submit a pull request targeting `develop`.

---

## Your First Contribution

Check for `good first issue` or `help wanted` labels in our issues — these are beginner-friendly and well-scoped.

Useful resources:
- [First Contributions Guide](https://github.com/firstcontributions/first-contributions)
- [How to Open Your First PR](https://makeapullrequest.com/)

---

## Reporting Bugs

For non-security-related bugs, open an issue and include:

1. Description of the bug
2. Steps to reproduce
3. Expected vs. actual results
4. Branch/commit used

For security vulnerabilities, **do not open an issue.** Contact the team directly with:

- Subject line: `SECURITY VULNERABILITY`
- Description and context
- Environment details

---

## Requesting Features or Enhancements

To propose a feature:

1. Open an issue labeled `enhancement` or `feature request`.
2. Include a short summary and rationale.
3. Describe the impact it would have on users or the system.
4. Optionally, include a rough implementation plan.

---

## Code Review Process

Pull requests are reviewed on a **weekly** basis. Contributors should:

- Respond promptly to feedback.
- Be open to changes or suggestions.
- Rebase onto `develop` if requested.

Inactive PRs (no response after 2 weeks) may be closed.

---

## Commit Messages and Code Style

- Use clear, descriptive commit messages following [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/).
- Format: `fix: correct offer validation`, `feat: add sale status endpoint`, `refactor: extract product repository`, etc.
- Code style is enforced by **Spotless** using Google Java Format — run `mvn spotless:apply` before committing.
- Import order enforced: `ca.ulaval.glo2003 → jakarta → org → java`.

---

## Community and Communication

Communication is done through GitHub issues and pull request discussions.

---

## Why We Chose This Model

We adapted this file from the [Nayafia Contribution Template](https://github.com/nayafia/contributing-template/blob/HEAD/CONTRIBUTING-template.md) for its clear structure and completeness, tailoring it to floppa_project's Java/Maven stack, branch conventions, and CI pipeline.

This document is written in English to make the project accessible to as many developers as possible.

---

Thank you for your interest in contributing to floppa_project (Team 22)!
