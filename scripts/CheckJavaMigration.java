import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

import javax.tools.*;

class CheckJavaMigration {
    public static void main(String[] args) throws Exception {
        Path root = Path.of(args[0]), build = Path.of(args[1]);
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        List<Path> files;
        try (var stream = Files.walk(root)) {
            files = stream.filter(p -> p.toString().endsWith(".java")).sorted().toList();
        }
        try (StandardJavaFileManager manager =
                compiler.getStandardFileManager(null, null, StandardCharsets.UTF_8)) {
            boolean ok =
                    compiler.getTask(
                                    null,
                                    manager,
                                    null,
                                    List.of("-encoding", "UTF-8", "--release", "17", "-d", build.toString()),
                                    null,
                                    manager.getJavaFileObjectsFromPaths(files))
                            .call();
            if (!ok) System.exit(1);
        }
        System.out.println("COMPILED " + files.size() + " sources together");
    }
}
