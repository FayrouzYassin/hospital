# Smart Hospital Management System

Alexandria University — Faculty of Engineering — Computer and Communications Engineering  
**Course:** Programming II (Fall 2026)  
**Tech Stack:** Java, Java Swing (`CardLayout`), File-Based Persistence (`.txt` / `.dat`)

## Team Work Distribution & Branch Strategy
- `main`: Protected integration branch (merge via Pull Requests only).
- `feature/patient-scheduling` (**Member 1**): `patient`, `appointment`, `queue` packages.
- `feature/medical-pharmacy` (**Member 2**): `consultation`, `prescription`, `pharmacy` packages.
- `feature/admin-billing` (**Member 3**): `auth`, `admin`, `billing`, `dashboard`, `app` packages.

## Shared Rules
1. Never commit directly to `main`.
2. Only edit files inside your assigned packages.
3. Shared contracts (`common` package) require team approval before modification.
4. All services depend on repository/integration interfaces, never concrete file repositories or Swing UI classes.
