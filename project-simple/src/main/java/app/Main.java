package app;

import com.github.lalyos.jfiglet.FigletFont;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws Exception {
        System.out.println(banner("Hello World!"));
    }

    static String banner(String text) throws IOException {
        return FigletFont.convertOneLine(text);
    }

}
