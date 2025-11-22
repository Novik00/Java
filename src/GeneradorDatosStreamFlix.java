import java.io.FileWriter;
import java.io.IOException;

public class GeneradorDatosStreamFlix {
    
    public static void generarDataset() throws IOException {

        FileWriter writer = new FileWriter("streamflix_data.arff");

        writer.write("@relation streamflix_recomendacion\n\n");
        
        writer.write("@attribute edad numeric\n");
        writer.write("@attribute categoria_favorita {ACCION,COMEDIA,TERROR,ROMANCE,CIENCIA_FICCION}\n");
        writer.write("@attribute tiempo_uso {bajo,medio,alto}\n");
        writer.write("@attribute premium {si,no}\n");
        writer.write("@attribute recomendacion {PELICULAS_NUEVAS,SERIES,RECOMENDACIONES_PERSONALIZAS,CATALOGO_CLASICO}\n\n");
        
        writer.write("@data\n");

        String[] datos = {
            "25,ACCION,alto,si,PELICULAS_NUEVAS",
            "18,COMEDIA,medio,no,SERIES", 
            "35,TERROR,alto,si,RECOMENDACIONES_PERSONALIZAS",
            "22,ROMANCE,bajo,no,CATALOGO_CLASICO",
            "30,CIENCIA_FICCION,alto,si,PELICULAS_NUEVAS",
            "16,ACCION,medio,no,SERIES"
        };
        
        for (String dato : datos) {
            writer.write(dato + "\n");
        }
        
        writer.close();
    }
}