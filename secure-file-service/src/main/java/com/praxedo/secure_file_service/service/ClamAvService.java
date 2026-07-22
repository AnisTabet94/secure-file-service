package com.praxedo.secure_file_service.service;

import com.praxedo.secure_file_service.entity.FileStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;


@Service
@Slf4j
public class ClamAvService {

    @Value("${antivirus.host}")
    private String host;


    @Value("${antivirus.port}")
    private int port;



    public FileStatus scan(Path file) {


        if (file == null || !Files.exists(file)) {

            log.error("Fichier inexistant : {}", file);
            return FileStatus.ERROR;
        }


        try (
                Socket socket = new Socket(host, port);
                OutputStream outputStream = socket.getOutputStream();
                InputStream inputStream = socket.getInputStream()
        ) {

            log.info("Connexion ClamAV {}:{}", host, port);

            /*
             * Commande ClamAV INSTREAM
             */
            outputStream.write("zINSTREAM\0".getBytes());

            /*
             * Envoi du fichier par morceaux
             */
            try (InputStream fileInputStream = Files.newInputStream(file)) {


                byte[] buffer = new byte[4096];
                int bytesRead;

                while ((bytesRead = fileInputStream.read(buffer)) != -1) {

                    /*
                     * ClamAV attend :
                     *
                     * 4 bytes = taille du bloc
                     * N bytes = données
                     */

                    outputStream.write(
                            new byte[]{
                                    (byte) ((bytesRead >> 24) & 0xff),
                                    (byte) ((bytesRead >> 16) & 0xff),
                                    (byte) ((bytesRead >> 8) & 0xff),
                                    (byte) (bytesRead & 0xff)
                            }
                    );


                    outputStream.write(buffer, 0, bytesRead);
                }
            }

            /*
             * Envoyer bloc vide = fin du stream
             */
            outputStream.write(new byte[]{0, 0, 0, 0});

            outputStream.flush();

            /*
             * Lecture réponse ClamAV
             */
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            String response = reader.readLine();

            log.info("Réponse ClamAV : {}", response);

            if (response == null) {
                return FileStatus.ERROR;
            }

            if (response.contains("OK")) {
                return FileStatus.CLEAN;
            }

            if (response.contains("FOUND")) {
                return FileStatus.INFECTED;
            }

            return FileStatus.ERROR;

        } catch (IOException e) {

            log.error("Erreur pendant le scan ClamAV", e);

            return FileStatus.ERROR;
        }

    }

}
