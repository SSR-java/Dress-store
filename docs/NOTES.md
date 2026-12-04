> **If I learn something new, I will add it here.**

# I Am Learning About Git Tags and Releases

### Why Is This Important?

Because learning Git tags and releases shifts your mindset from just **saving code** to **shipping software**.

While branches track ongoing work that constantly changes, tags act as permanent, unmoving bookmarks for finished milestones—like `v1.0.0`. Releases build on top of those tags (on platforms like GitHub or GitLab) to package your code with human-readable notes and downloadable files for end users.

---

## Why You Should Learn Them

* **Safe rollbacks and hotfixes.** If a new deployment breaks production, a tag lets you instantly jump back to the exact last-known working state or spin up an isolated bug-fix branch without digging through messy commit hashes.
* **Clear team and user communication.** Instead of telling teammates or users to "check commit `8f92a1c`," you can point them to a clean, understandable milestone like `v2.1.0`.
* **Dependency management.** When other projects, libraries, or teammates rely on your code, tags let them lock onto a specific, stable version so your future updates don't unexpectedly break their work.
* **Automated deployments (CI/CD).** Most modern DevOps pipelines use tags as triggers—pushing a version tag can automatically run tests, build binaries, and deploy your app to servers or package registries.

---

## What It Teaches You About Software Engineering

* **Semantic Versioning (SemVer).** You learn the industry-standard `MAJOR.MINOR.PATCH` system, forcing you to think carefully about whether your code changes break existing features (`2.0.0`), add safe new features (`1.1.0`), or just fix bugs (`1.0.1`).
* **The difference between development and production.** It teaches you to separate active, messy work-in-progress (branches) from audited, stable, and immutable snapshots ready for the public (tags).
* **Writing for humans (Changelogs).** Creating releases trains you to summarize technical commits into clear release notes so users and stakeholders actually understand what changed and why it matters.
* **Release accountability and security.** Using annotated and GPG/SSH-signed tags introduces you to software auditing—proving *who* approved a release, *when* it happened, and verifying that the code hasn't been tampered with.
