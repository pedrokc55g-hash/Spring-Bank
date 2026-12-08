---
name: spring-bank-jira
description: >
  Official standard for organizing, naming, and describing Jira work items in the
  Spring Bank project (project SB). Use whenever the user asks to plan, create,
  review, break down, or update Epics, Stories, Subtasks, or Bugs in Spring Bank's Jira.
---

# Spring Bank — Jira Card Standard

This skill defines the standard hierarchy, naming convention, and description structure
for **Spring Bank** Jira work items, modeled after the `KAN` reference project, with
all project content written 100% in **English**.

## Jira Project Context

- **Site**: `pedrokc55g.atlassian.net`
- **Project (Space)**: `SB` (`spring-bank`)
- **Board**: `34` (`https://pedrokc55g.atlassian.net/jira/software/projects/SB/boards/34`)
- **Available Issue Types in `SB`**: `Epic`, `Story`, `Subtask`, `Task`, `Bug`

---

## 1. Work Item Hierarchy

Organize Spring Bank work items into **3 levels**:

1. **Epic** — Groups a major area of the project (e.g., `Structure`, `Authentication`, `Banking`, `Quality & Docs`).
2. **Story** (`--parent <EPIC_KEY>`) — A cohesive functional or technical deliverable under an Epic, scoped to a single layer (`[BE]` or `[FE]`).
3. **Subtask** (`--parent <STORY_KEY>`) — An atomic, independently implementable and testable unit of work under a Story.

> **Note on `Bug`:** Use for defects found after implementation, keeping the `[BE]` or `[FE]` prefix in the summary.

---

## 2. Naming Convention (Summary)

### Epics
- Short, clear English name without a `[BE]`/`[FE]` prefix (an Epic may contain both backend and frontend stories).
- Examples: `Structure`, `Authentication`, `Banking`, `Quality & Docs`.

### Stories, Subtasks, and Bugs
- **Mandatory prefix** at the beginning of the summary:
  - `[FE]` — **Frontend** work (React, Vite, routing, components, state, styling, API integration).
  - `[BE]` — **Backend** work (Spring Boot, JPA entities, repositories, services, controllers, security, tests, H2 database).
- **Format**: `[PREFIX] Action verb + clear deliverable` (in English)
- **Valid examples**:
  - `[BE] Structure identity, authentication, and database foundation`
  - `[BE] Implement account registration endpoint (POST /api/auth/register)`
  - `[BE] Implement expense endpoint with merchant name (POST /api/transactions/expense)`
  - `[FE] Implement login and registration screens`
  - `[FE] Integrate Home screen with dashboard summary and transaction history`

---

## 3. Description Standard (5 Mandatory Sections)

Every **Story** and **Subtask** description must be written 100% in **English** using **Markdown**, with the exact **5 sections** below:

### Story Template

```markdown
## Objective

Describe in 1–2 paragraphs the purpose of the story in Spring Bank, the value delivered, and the expected outcome.

## Dependencies

This story consists of the following subtasks:

* Subtask 1 (e.g., Entity modeling).
* Subtask 2 (e.g., Endpoint or screen implementation).
* Subtask 3 (e.g., Tests / integration).

## Work

### 1. Name of the first work block

* Detail or responsibility 1.
* Detail or responsibility 2.

### 2. Name of the second work block

* Detail or responsibility 1.
* Detail or responsibility 2.

## Validation

* How to validate the deliverable end-to-end (local run, API calls, automated tests, build).
* Expected behavior for success and error cases.

## Acceptance Criteria

* [ ] Objective, verifiable criterion 1.
* [ ] Objective, verifiable criterion 2.
* [ ] Objective, verifiable criterion 3.
```

### Subtask Template

```markdown
## Objective

Explain objectively what this subtask implements in Spring Bank and why it is needed.

## Dependencies

| Dependency | Purpose |
|---|---|
| Prerequisite resource, library, endpoint, or prior card | Why it is needed in this subtask. |
| Another dependency (if applicable) | Corresponding purpose. |

## Work

1. First objective technical step.
2. Second objective technical step.
3. Third objective technical step.
4. Validations, error handling, or required integration.

## Validation

* Practical step to test the implementation (e.g., run `./mvnw.cmd test`, call endpoint, test UI flow).
* Edge case or error scenario to verify.

## Acceptance Criteria

* [ ] Binary, verifiable condition 1.
* [ ] Binary, verifiable condition 2.
* [ ] Binary, verifiable condition 3.
```

---

## 4. Rules for Creating Items via `twg` CLI

1. **Never bulk-create or bulk-modify Jira items without aligning with the user first**, unless explicitly asked to execute immediately.
2. **Always pass `--description-format markdown`** when calling `twg jira workitem create` or `update`, so `##` headings, tables, numbered lists, and `[ ]` checkboxes convert properly to Atlassian Document Format (ADF).
3. **Always link the parent** using `--parent <KEY>` (`Story` -> `Epic`, `Subtask` -> `Story`).
4. **Add helpful labels** when applicable (e.g., `backend`, `frontend`, `auth`, `banking`, `setup`, `tests`, `docs`).
5. **Example command**:

```powershell
$twg = "$env:LOCALAPPDATA\Programs\twg\bin\twg.exe"
& $twg --mode agent jira workitem create `
  --space SB `
  --type "Subtask" `
  --parent SB-10 `
  --summary "[BE] Implement deposit endpoint" `
  --description-file ".\card-desc.md" `
  --description-format markdown `
  --labels "backend,banking" `
  -o json
```

6. After creating or updating items, **verify the output** and report the created keys (`SB-XX`) and URLs back to the user.
