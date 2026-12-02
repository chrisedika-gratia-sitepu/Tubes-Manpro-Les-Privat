package src;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

public class BackendServer {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // ==========================================
        // AUTHENTICATION (LOGIN & REGISTRASI)
        // ==========================================

        // Endpoint untuk registrasi akun pengguna baru
        server.createContext("/api/register", new AuthAndBookingHandlers.RegisterHandler());

        // Endpoint untuk login pengguna
        server.createContext("/api/login", new AuthAndBookingHandlers.LoginHandler());


        // ==========================================
        // FITUR SISWA
        // ==========================================

        // Mengambil daftar siswa
        server.createContext("/api/siswa", new SiswaHandlers.GetSiswaHandler());

        // Mengambil daftar les yang diikuti siswa
        server.createContext("/api/les/siswa", new SiswaHandlers.GetStudentLessonsHandler());

        // Mengambil daftar mata pelajaran
        server.createContext("/api/mapel", new SiswaHandlers.GetMapelHandler());

        // Mengambil daftar jenjang pendidikan
        server.createContext("/api/jenjang", new SiswaHandlers.GetJenjangHandler());


        // ==========================================
        // FITUR GURU
        // ==========================================

        // Mengambil daftar guru
        server.createContext("/api/guru", new GuruHandlers.GetGuruHandler());

        // Mengambil daftar les yang diajar oleh guru
        server.createContext("/api/les/guru", new GuruHandlers.GetTeacherLessonsHandler());

        // Mengambil daftar jadwal guru
        server.createContext("/api/jadwal", new GuruHandlers.GetJadwalHandler());


        // ==========================================
        // FITUR LES / PEMESANAN
        // ==========================================

        // Endpoint untuk melakukan pemesanan les
        server.createContext("/api/les", new AuthAndBookingHandlers.BookingHandler());

        // Mengambil daftar keahlian berdasarkan jenjang les
        server.createContext("/api/les/jenjang/keahlian", new LesJadwalHandler.GetKeahlianHandler());

        // Mengambil daftar keahlian
        server.createContext("/api/keahlian", new LesJadwalHandler.GetKeahlianHandler());

        // Endpoint untuk menambahkan jadwal les
        server.createContext("/api/jadwal/add", new LesJadwalHandler.PostJadwalHandler());


        // ==========================================
        // FITUR ADMIN
        // ==========================================

        // Mengambil informasi statistik dashboard admin
        server.createContext("/api/admin/stats", new AdminHandlers.AdminStatsHandler());

        // Mengambil daftar seluruh siswa
        server.createContext("/api/admin/students", new AdminHandlers.AdminStudentsHandler());

        // Mengambil daftar seluruh guru
        server.createContext("/api/admin/teachers", new AdminHandlers.AdminTeachersHandler());

        // Mengambil daftar seluruh admin
        server.createContext("/api/admin/admins", new AdminHandlers.AdminAdminsHandler());

        // Mengambil daftar seluruh jadwal les
        server.createContext("/api/admin/schedules", new AdminHandlers.AdminScheduleHandler());

        // Memperbarui data jadwal les
        server.createContext("/api/admin/schedules/update", new AdminHandlers.UpdateScheduleHandler());

        // Menghapus jadwal les
        server.createContext("/api/admin/schedules/delete", new AdminHandlers.DeleteScheduleHandler());


        // ==========================================
        // MANAJEMEN DATA GURU OLEH ADMIN
        // ==========================================

        // Menghapus data guru
        server.createContext("/api/admin/teachers/delete", new GuruHandlers.DeleteTeacherHandler());

        // Memperbarui data guru
        server.createContext("/api/admin/teachers/update", new GuruHandlers.UpdateTeacherHandler());


        // ==========================================
        // MANAJEMEN DATA SISWA OLEH ADMIN
        // ==========================================

        // Menghapus data siswa
        server.createContext("/api/admin/students/delete", new AdminHandlers.DeleteStudentHandler());

        // Memperbarui data siswa
        server.createContext("/api/admin/students/update", new AdminHandlers.UpdateStudentHandler());


        // ==========================================
        // MANAJEMEN DATA ADMIN
        // ==========================================

        // Menghapus data admin
        server.createContext("/api/admin/admins/delete", new AdminHandlers.DeleteAdminHandler());

        // Memperbarui data admin
        server.createContext("/api/admin/admins/update", new AdminHandlers.UpdateAdminHandler());


        // ==========================================
        // MANAJEMEN SLOT GURU OLEH ADMIN
        // ==========================================

        // Mengambil daftar slot jadwal guru
        server.createContext("/api/admin/slots", new AdminHandlers.AdminSlotGuruHandler());

        // Memperbarui slot jadwal guru
        server.createContext("/api/admin/slots/update", new AdminHandlers.AdminUpdateSlotHandler());

        // Menghapus slot jadwal guru
        server.createContext("/api/admin/slots/delete", new AdminHandlers.AdminDeleteSlotHandler());


        // ==========================================
        // PENGATURAN SERVER
        // ==========================================

        // Mengambil konfigurasi opsi yang digunakan admin
        server.createContext("/api/admin/options", new AdminHandlers.AdminOptionsHandler());

        // Menggunakan executor default
        server.setExecutor(null);

        // Menampilkan informasi bahwa server telah berjalan
        System.out.println("Server Back-End Java jalan di: http://localhost:8080");

        // Menjalankan server
        server.start();
    }
}