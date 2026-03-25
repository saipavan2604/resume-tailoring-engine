# Web Frontend (Angular)

This folder is for the Angular application. You can initialize it with:

```bash
cd web-frontend
npx @angular/cli@17 new resume-tailoring-ui --routing --style=scss
```

Then configure OAuth2 / OIDC against `auth-service` and API gateway.

Recommended app structure:
- `src/app/auth` (login, callback, guards)
- `src/app/dashboard` (student list, JD, generated resumes)
- `src/app/services` (profile, jd, match, generation APIs)
- `src/app/shared` (models, utilities, layout)
