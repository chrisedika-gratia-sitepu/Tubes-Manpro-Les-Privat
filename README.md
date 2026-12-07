# Tubes Les Privat
### Tugas Besar Manajemen Proyek

Repository Pengembangan web les privat sebagai tugas besar Mata kuliah Manajemen Proyek

> Repository ini digunakan sebagai pusat kolaborasi tim dalam pengembangan web, pengelolaan source code, dekumentasi, dan pemantauan proges pekerjaan menggunakan github.

Untuk melihat daftar tugas, pembagian pekerjaan, dan perkembangan pengerjaan proyek, anggota tim dapat mengakses Kaban Board melalui salah satu platfrom berikut:
 - Trello : https://trello.com/b/ZsIWew6S/tubes-manpro-les-privat
 - Github Projects : https://github.com/users/chrisedika-gratia-sitepu/projects/4/views/1

Setiap anggota tim wajib memperbarui status pengerjaan task sesuai dengan progres masing-masing. Apabila task telah selesai dikerjakan, anggota yang bersangkutan wajib menginformasikannya kepada Project Manger (PM) untuk dilakukan pemeriksaan dan verifikasi sebelum task dinyatakan selesai(Done).

## Struktur Direktori

```
Tubes-Manpro-Les-Privat/
├── Backend Server/
│   ├── src/                   (File Java sumber)
│   │   ├── BackendServer.java
│   │   ├── AdminHandlers.java
│   │   ├── AuthAndBookingHandlers.java
│   │   ├── GuruHandlers.java
│   │   ├── SiswaHandlers.java
│   │   ├── DatabaseConfig.java
│   │   ├── ServerUtils.java
│   │   └── LesJadwalHandler.java
│   └── bin/                   (File .class hasil kompilasi)
├── Frontend/
│   ├── src/
│   │   ├── App.tsx
│   │   ├── main.tsx
│   │   ├── index.css
│   │   ├── globals.css
│   │   ├── theme.css
│   │   ├── tailwind.css
│   │   ├── fonts.css
│   │   ├── vite-env.d.ts.ts
│   │   ├── components/
│   │   │   ├── common.tsx
│   │   │   └── ui/                  (Komponen UI shadcn)
│   │   └── pages/
│   │       ├── LoginPage.tsx
│   │       ├── RegisterPage.tsx
│   │       ├── admin/
│   │       │   ├── AdminDashboard.tsx
│   │       │   ├── AdminStudents.tsx
│   │       │   ├── AdminTeachers.tsx
│   │       │   ├── AdminAdmins.tsx
│   │       │   └── AdminManageSchedule.tsx
│   │       ├── guru/
│   │       │   ├── TeacherDashboard.tsx
│   │       │   ├── TeacherAvailability.tsx
│   │       │   └── TeacherSchedule.tsx
│   │       └── siswa/
│   │           ├── StudentDashboard.tsx
│   │           ├── BookLesson.tsx
│   │           └── MyLessons.tsx
│   ├── index.html
│   ├── vite.config.ts
│   ├── package.json
│   └── dist/                    (Hasil build production)
├── DatabaseSQL/
│   ├── CreateDatabase.sql
│   ├── CreateTable.sql
│   └── DummyInsert.sql
├── lib/
│   └── postgresql-42.7.15.jar    (JDBC Driver PostgreSQL)
├── ERD Final.pdf
├── README.md
└── .gitignore
```