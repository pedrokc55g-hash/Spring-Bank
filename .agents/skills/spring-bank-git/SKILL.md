---
name: spring-bank-git
description: >
  End-to-end Git and GitHub Pull Request manager for Spring Bank. Defines branch,
  commit, and PR naming/description standards tailored for daily multi-change commits,
  creates a feature branch, commits all changes with a structured description, pushes
  to origin, and opens a Pull Request against main/master.
---

# Spring Bank — Git & Pull Request Workflow

Use this skill whenever the user asks to commit, push, or open a Pull Request / Merge Request
(e.g., `/spring-bank-git`, "push my changes", "open a PR").

Because this is a personal learning repository with daily progress, **a single commit and PR
may bundle multiple features, fixes, or refactors together** (no strict 1-commit-per-card rule).
All branch names, commit messages, and PR descriptions must be written **100% in English**.

---

## 1. Branch Naming Convention

Create a new branch from the latest base branch (`main` — or `master` if `main` does not exist):

`<type>/<YYYY-MM-DD>-<short-kebab-summary>` or `<type>/<short-kebab-summary>`

- Allowed `<type>`:
  - `feat` — new features or endpoints/screens
  - `fix` — bug fixes
  - `chore` — setup, tooling, skills, dependencies, configs
  - `refactor` — structural/Clean Architecture improvements
  - `docs` — README or documentation updates
- Examples:
  - `feat/2026-12-08-auth-and-domain-models`
  - `feat/banking-deposit-and-expense`
  - `chore/project-setup-and-skills`

---

## 2. Commit Naming & Description Standard

### Commit Title (Subject Line)
Format: `<type>(<scope>): <concise summary of the batch>` (imperative mood, <= 72 chars)

- Common `<scope>` values:
  - `be` (Backend only)
  - `fe` (Frontend only)
  - `fullstack` (Backend + Frontend)
  - `setup` / `docs` / `tests`
- Examples:
  - `feat(be): add domain entities, auth use cases, and JWT security`
  - `feat(fullstack): implement dashboard summary, deposit, and restaurant expense`
  - `chore(setup): initialize Spring Boot backend and project skills`

### Commit Body (Detailed Description)
Inspired by the Spring Bank Jira card format, group everything done in this commit clearly:

```markdown
## Summary
Brief 1–2 sentence overview of what this batch accomplishes in Spring Bank.

## Changes
- [BE] Bullet describing backend changes (layers, endpoints, entities, tests).
- [FE] Bullet describing frontend changes (pages, components, API integration).
- [Docs/Config] Bullet describing setup, skills, or documentation updates (if any).

## Validation
- Commands or manual checks performed (e.g., `.\mvnw.cmd test`, `npm run build`).
```

---

## 3. Pull Request (MR) Standard

Use the same structured style as the Jira cards for the PR body:

- **PR Title**: Same as or slightly broader than the commit title (e.g., `feat(be): implement user registration and JWT login`).
- **PR Body**:

```markdown
## Objective
Summarize the goal of this Pull Request and what functionality or milestone it delivers.

## Changes
### Backend (`[BE]`)
- List of backend additions/updates (omit section if none).

### Frontend (`[FE]`)
- List of frontend additions/updates (omit section if none).

### Setup / Docs
- List of config, skills, or README updates (omit section if none).

## Validation
- How changes were verified (tests run, build status, manual endpoint/UI checks).

## Checklist
- [ ] Code follows Spring Bank Clean Architecture & Java/React standards
- [ ] No secrets, credentials, or unintended build artifacts committed
- [ ] Ready for review and merge into `main`
```

---

## 4. Execution Workflow

When invoked, follow these steps in order:

1. **Inspect repository state**:
   - Run `git status`, `git branch -a`, and `git diff --stat` (plus `git diff` / untracked file inspection as needed to write an accurate summary).
   - Check if there are any sensitive files (`.env`, credentials, tokens) or unintended artifacts (`target/`, `node_modules/`) that must not be staged.
2. **Determine base branch & create feature branch**:
   - Detect the default branch (`main` or `master`).
   - If currently on `main`/`master`, create and switch to a new branch: `git checkout -b <branch-name>`.
   - If already on a feature branch for this batch, confirm whether to keep it or create a fresh one.
3. **Stage and commit**:
   - Stage changes (`git add -A` or selective paths if needed).
   - Commit using a multi-line message (`git commit -F <temp-file>` or structured `-m` args) following Section 2.
4. **Push branch & open PR**:
   - Push to remote: `git push -u origin <branch-name>`.
   - Create the PR targeting the base branch using GitHub CLI:
     ```powershell
     gh pr create --base main --head <branch-name> --title "<PR Title>" --body-file "<pr-body.md>"
     ```
   - Note: Network commands (`git push`, `gh pr create`) may require running outside the sandbox.
   - If `gh` is not authenticated, inform the user and provide the GitHub compare URL (`https://github.com/<owner>/<repo>/compare/<base>...<branch>?expand=1`) so they can open the PR in one click.
5. **Report back**:
   - Share the created branch name, commit hash + title, and the clickable **Pull Request URL** so the user can review and merge on GitHub.
