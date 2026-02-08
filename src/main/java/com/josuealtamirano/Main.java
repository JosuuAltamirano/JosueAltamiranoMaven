package com.josuealtamirano;

import com.github.lalyos.jfiglet.FigletFont;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (Screen screen = new DefaultTerminalFactory().createScreen()) {
            screen.startScreen();
            screen.setCursorPosition(null);

            // 1. Preparar las líneas del CV
            List<String> lineasCV = new ArrayList<>();
            // Añadimos el banner (convertido a líneas)
            String banner = FigletFont.convertOneLine("JOSUE");
            Collections.addAll(lineasCV, banner.split("\n"));

            lineasCV.add(""); // Espacio
            lineasCV.add("========================================");
            lineasCV.add("           CURRICULUM VITAE            ");
            lineasCV.add("========================================");
            lineasCV.add("NOMBRE: Josue Altamirano");
            lineasCV.add("ESTUDIOS: 1º DAM");
            lineasCV.add("LOCALIDAD: Valencia, España");
            lineasCV.add("HABILIDADES: Java, Maven, Git, Linux");
            lineasCV.add("----------------------------------------");
            lineasCV.add("");
            lineasCV.add("   (Fin del CV - Presiona una tecla)   ");

            // 2. Bucle de animación (Scroll)
            TerminalSize size = screen.getTerminalSize();
            int yOffset = size.getRows(); // Empezamos abajo del todo

            // La animación sigue mientras el texto no haya desaparecido por arriba
            while (yOffset > -lineasCV.size()) {
                drawFrame(screen, lineasCV, yOffset);

                Thread.sleep(100);
                yOffset--;

                // Si el usuario toca una tecla, paramos la animación
                if (screen.pollInput() != null) break;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    // El método que te dio el profe
    private static void drawFrame(Screen screen, List<String> lines, int yOffset) throws IOException {
        TerminalSize size = screen.getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();

        screen.clear(); // Borramos el  anterior
        TextGraphics tg = screen.newTextGraphics();

        for (int i = 0; i < lines.size(); i++) {
            int y = yOffset + i;

            // en caso la línea está fuera de la pantalla, no la dibujamos
            if (y < 0 || y >= height) continue;

            String line = lines.get(i);

            // Centrado horizontal
            int x = Math.max(0, (width - line.length()) / 2);

            // Recorte si la línea es más ancha que la terminal
            String visible = (line.length() > width) ? line.substring(0, width) : line;

            tg.putString(x, y, visible);
        }
        screen.refresh();
    }
}