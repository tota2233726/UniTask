# UniTask development instructions
Developer: Mohamed Maher Shehda Fayyad
Course: Mobile Application Development 3_176

- Follow the approved Stage 01 proposal and preserve the five main screens: Login & Register, Dashboard, Tasks & Assignments, Course Notes, Profile & Settings.
- Use Kotlin and Jetpack Compose with Material 3. Keep layouts, state, navigation and code understandable to a student. Prefer course-taught patterns.
- Follow MVVM: data models and sample repository in data, state and actions in viewmodel, composables in ui, routes and navigation in navigation.
- Use ViewModel for shared state, remember for transient state, rememberSaveable for suitable UI inputs and filters. Do not persist passwords.
- Prefer reusable composables; avoid duplicated code, unnecessary comments, abstractions, dependencies and advanced frameworks.
- Use one Navigation Compose NavHost; preserve back stack and logout behavior.
- Keep consistent theme, spacing, colors and accessible labels. Test light and dark modes.
- Stage 02 uses mock data only. Do not implement Room, Firebase, REST or actual notifications until required.
- Compile, run and test the five screens and CRUD actions. Capture screenshots only from a running application; never fabricate results.
- Use the same GitHub repository in later stages. Make meaningful commits. Never publish credentials, signing keys or private student data.
