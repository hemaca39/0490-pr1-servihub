package cat.pratfp.servihub.pr1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.concurrent.TimeUnit;

/**
 * ServiHub v1 · el llançador multiprocés.
 * <p>
 * Cada mètode llança un o més processos fills amb {@link ProcessBuilder} i en controla el resultat.
 * Hi ha <b>20 forats</b> marcats amb {@code TODO FORAT xx}: substituïu cada {@code Forat.n(xx)} per la línia de codi correcta.
 */
public final class Llancador {

    private Llancador() {}

    // =====================================================================
    // BLOC A · Llançar un procés i esperar-lo (forats 01, 02 i 03) · proves A1-A3
    // =====================================================================

    /**
     * Llança un procés, n'espera el final i en retorna el codi de retorn.
     * El fill escriu directament a la consola del pare.
     *
     * @param ordre programa i arguments
     * @return el codi de retorn del fill
     * @throws IOException si el programa no es pot llançar (per exemple, si no existeix)
     */
    public static int executa(String... ordre) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(ordre);
        // TODO FORAT 01 · Fes que el fill escrigui directament a la consola del pare (sessió 2, Ex2LlancaIEspera).
        pb.inheritIO();
        // TODO FORAT 02 · Llança el procés fill i desa'l a la variable p.
        Process p = pb.start();
        // TODO FORAT 03 · Espera que el fill acabi i retorna el seu codi de retorn.
        return p.waitFor();
    }

    // =====================================================================
    // BLOC B · Llegir la sortida d'un procés (forat 04) · proves B1-B2
    // =====================================================================

    /**
     * Llegeix un flux de text sencer, línia a línia, fins al final (EOF).
