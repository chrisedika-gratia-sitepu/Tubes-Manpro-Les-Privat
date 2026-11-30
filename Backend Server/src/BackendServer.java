
package src;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;

public class BackendServer {
    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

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
