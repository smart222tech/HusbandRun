# GitHub Pages setup

A small development landing page is in the site/ directory. The deployment workflow is configured in .github/workflows/pages.yml.

One-time repository-owner action:
1. Open Settings → Pages in the GitHub repository.
2. Under Build and deployment, select GitHub Actions as the source.
3. Save. The next push to main that changes site/ (or a manual workflow run) can deploy the page.

The page is intentionally a development landing page, not a Google Play-ready product page. A final privacy policy must be written only after auditing the actual app code, SDKs, permissions, and network behavior.
