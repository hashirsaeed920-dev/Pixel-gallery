# Pixel Gallery V2

Dark-mode community photo sharing starter built with HTML/CSS/JavaScript, Supabase Auth, Database and Storage. Deploy the static frontend with GitHub Pages.

## Features
- Email/password sign-up and login
- Public photo feed and uploads for signed-in users
- Editable display name and bio
- Like/unlike photos
- Add comments
- Search profiles by username and follow/unfollow
- Responsive dark interface

## Setup
1. Create a Supabase project.
2. In Supabase SQL Editor, run the complete `supabase-setup.sql`.
3. In Supabase Project Settings -> API, copy the Project URL and publishable/anon public key.
4. Edit `index.html`: replace `YOUR_SUPABASE_PROJECT_URL` and `YOUR_SUPABASE_ANON_PUBLIC_KEY`.
5. Never put a service-role or secret key in frontend code.

## GitHub Pages
1. Sign in at https://github.com.
2. Create a **Public** repository named `pixel-gallery`.
3. Upload `index.html` to the repository root and commit.
4. Open Settings -> Pages.
5. Set Source to **Deploy from a branch**, Branch to **main**, folder to **/(root)**, then Save.
6. Wait for GitHub Pages to publish. Your site URL is shown in Settings -> Pages and is usually `https://YOUR-USERNAME.github.io/pixel-gallery/`.

## Important privacy and moderation notes
This is a learning/demo starter, not a fully moderated social network. The feed, profiles, comments, likes and follow relationships are publicly readable. Uploaded images are public. Do not upload private or identifying images or information. Before inviting the public, add reporting, blocking, admin moderation, abuse/rate limiting, account recovery, and data deletion workflows. Monitor Supabase quotas and storage usage. Configure email confirmation and allowed redirect URLs in Supabase Auth settings for your deployed GitHub Pages URL.
