package utils;

import jakarta.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;

/**
 *
 * @author Prof. Dr. David Buzatto
 */
public class Utils {
    
    public static String obterDados( HttpServletRequest request ) throws IOException {
        
        StringBuilder sb = new StringBuilder();
        String line;
        
        try ( BufferedReader reader = request.getReader() ) {
            while ( ( line = reader.readLine() ) != null ) {
                sb.append( line );
            }
        }
        
        return sb.toString();
        
    }
    
}
