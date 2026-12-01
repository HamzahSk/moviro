Before implementing any UI changes, read and follow the `oil-ui` skill installed in this Codex workflow, as well as `AGENTS.md`, `AI-POLICY.md`, and `COMPOSE.md` in the repository[span_5](start_span)[span_5](end_span)[span_6](start_span)[span_6](end_span). Adapt the `oil-ui` guidance cleanly to Jetpack Compose, Material 3, and existing MVI / project conventions while preserving Android TV support and existing features (such as download, bookmarks/status, history, casting, and source/provider switching)[span_7](start_span)[span_7](end_span)[span_8](start_span)[span_8](end_span).

Goal: Upgrade the UI/UX into a cleaner, lighter, modern "chill vibes" dark interface with tighter proportions and more breathing room.

1. Skill, Proportions & Shapes ("border/bezel" & boxy shapes):
- Apply the `oil-ui` design system faithfully.
- Tighten oversized borders, outer margins, card/chip/button padding, and floating/bottom nav/pill heights slightly so there is more usable screen space and less visual bulk.
- Replace overly boxy/stiff shapes with smooth, modern Material 3 corner radii (e.g., softer rounded pills/chips, cards, and action controls) while keeping visual hierarchy crisp and relaxed.

2. Navigation & Home Header:
- Remove the dedicated Search item from the bottom navigation bar[span_9](start_span)[span_9](end_span)[span_10](start_span)[span_10](end_span)[span_11](start_span)[span_11](end_span)[span_12](start_span)[span_12](end_span).
- Move Search access into the top header on the Home screen[span_13](start_span)[span_13](end_span).

3. Search Screen Redesign:
- Redesign the Search screen so it looks modern rather than dated/boxy: cleaner search input bar, refined filter chips ("Movie", "Seri TV", "Anime", "Drama Asia"), cleaner recent search history rows with subtle dividers/spacing, and a tidy "Hapus riwayat" action[span_14](start_span)[span_14](end_span).

4. Library Screen Layout:
- Keep status filter tabs ("Sedang Ditonton", "Selesai", "Ditunda", "Dihentikan", "Ingin Ditonton", etc.) near the top of the Library content area (below the top area, not shoved into a cramped header), compact and easy to scan horizontally[span_15](start_span)[span_15](end_span)[span_16](start_span)[span_16](end_span).
- Refine poster cards and floating/action controls (like "Urutkan") so they feel lighter and match the updated radii and spacing[span_17](start_span)[span_17](end_span).

5. Detail Page Upgrade:
- Upgrade the Detail screen (`3 Body Problem` view) for a cleaner, more modern layout and chill dark aesthetic[span_18](start_span)[span_18](end_span):
  - Place horizontal source-switcher buttons/pills in a clean row right below the banner/header area so switching sources (e.g., `Idlix` and other sources) is effortless and immediately visible[span_19](start_span)[span_19](end_span)[span_20](start_span)[span_20](end_span).
  - Polish metadata, synopsis, genre chips, primary play CTA, episode sort/download controls, episode list cards, and status action pill ("Sedang Ditonton") with better spacing, lighter visual weight, and smoother corners[span_21](start_span)[span_21](end_span).

6. Code Cleanup & Performance / APK Size Hygiene:
- Remove dead/unused UI code, redundant wrappers, and heavy UI patterns that add bloat or slow down rendering/build size.
- Do NOT remove functional feature code (such as download managers, playback/extractors, watch status, or provider logic). Simplify heavy UI compositions instead.
- Follow `AGENTS.md` rules: keep changes scoped to this request, do not alter package names, application IDs, or dependency versions unnecessarily, keep Kotlin Multiplatform `commonMain` free of Android-only APIs, and do not touch/commit secrets or keystores[span_22](start_span)[span_22](end_span).
- Run relevant Gradle checks/tests per `AGENTS.md` and report the exact commands run and their results[span_23](start_span)[span_23](end_span).
