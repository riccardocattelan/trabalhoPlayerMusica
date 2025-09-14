package musicPlayer;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import components.MyFrame;

public class BuscadordeMusicas {

    public static List<String> buscarMusicas() {
        String diretorioUsuario = System.getProperty("user.home");
        Path caminhoInicial = Paths.get(diretorioUsuario);

        List<String> nomesDasMusicas = new ArrayList<>();

        System.out.println("🔍 Buscando músicas em: " + caminhoInicial);

        try {
            Files.walkFileTree(caminhoInicial, new SimpleFileVisitor<Path>() {

                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    String nomeDoArquivo = file.getFileName().toString();
                    if (nomeDoArquivo.toLowerCase().endsWith(".mp3")) {
                        nomesDasMusicas.add(nomeDoArquivo);
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFileFailed(Path file, IOException exc) throws IOException {
                    if (exc instanceof AccessDeniedException) {
                        System.err.println("Acesso negado, ignorando: " + file);
                        return FileVisitResult.CONTINUE;
                    }
                    throw exc;
                }
            });
        } catch (IOException e) {
            System.err.println("❗️ Erro geral durante a busca: " + e.getMessage());
        }

        return nomesDasMusicas;
    }

    public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException{
        List<String> musicas = buscarMusicas();
        if (musicas.isEmpty()) {
            System.out.println("\nNenhuma música foi encontrada.");
        } else {
            System.out.println("\n🎶 Músicas encontradas (" + musicas.size() + "):");
            musicas.forEach(System.out::println);
        }
        MyFrame MyFrame = new MyFrame();
    }
}
