import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class SystemStats {
    public static Map<String, Long> getMemoryInfo() throws Exception{

        Map<String, Long> memStats = new HashMap<>();

        try (Stream<String> lines = Files.lines(Paths.get("/proc/meminfo"))) {
            
            lines.forEach(line -> {

                if (line.startsWith("MemTotal:") || line.startsWith("MemFree:")) {
                    String[] parts = line.split("\\s+");
                    memStats.put(parts[0].replace(":", ""), Long.parseLong(parts[1]));
                }
            });
        } 
        
        return memStats;
    }
}