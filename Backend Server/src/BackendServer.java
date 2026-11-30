
package src;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

public class BackendServer {
    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        // API Login dan Register
        server.createContext("/api/register", new AuthAndBookingHandlers.RegisterHandler());
        server.createContext("/api/login", new AuthAndBookingHandlers.LoginHandler());

        // API Hak Akses Admin
        server.createContext("/api/admin", new AdminHandlers.GetAdminHandler());
        server.createContext("/api/admin/stats", new AdminHandlers.AdminStatsHandler());
        server.createContext("/api/admin/students", new AdminHandlers.AdminStudentsHandler());
        server.createContext("/api/admin/teachers", new AdminHandlers.AdminTeachersHandler());
        server.createContext("/api/admin/admins", new AdminHandlers.AdminAdminsHandler());

        // Api Jadwal Mengajar (Hari dan Jam)
        server.createContext("/api/jadwal", new GuruHandlers.GetJadwalHandler());
        server.createContext("/api/jadwal/add", new LesJadwalHandler.PostJadwalHandler());

        // API Keahlian Mengajar (Mapel dan Jenjang)

        server.createContext("/api/keahlian", new LesJadwalHandler.GetKeahlianHandler());
        server.createContext("/api/mapel", new SiswaHandlers.GetMapelHandler());
        server.createContext("/api/jenjang", new SiswaHandlers.GetJenjangHandler());

        // API Kesedian Mengajar Guru

        // Jadwal Mengajar (Hari dan Jam)
        server.createContext("/api/jadwal", new GuruHandlers.GetJadwalHandler());
        server.createContext("/api/jadwal/add", new LesJadwalHandler.PostJadwalHandler());

        // Keahlian Mengajar (Mata Pelajaran dan Jenjang)
        server.createContext("/api/keahlian", new LesJadwalHandler.GetKeahlianHandler());
        server.createContext("/api/mapel", new SiswaHandlers.GetMapelHandler());
        server.createContext("/api/jenjang", new SiswaHandlers.GetJenjangHandler());
        server.start();

        System.out.println("Server berjalan di http://localhost:8080");
    }
}
