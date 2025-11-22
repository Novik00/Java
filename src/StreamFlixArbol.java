import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import weka.classifiers.trees.J48;

public class StreamFlixArbol {
    public static void main(String[] args) throws Exception {
        System.out.println("STREAMFLIX");

        GeneradorDatosStreamFlix.generarDataset();

        DataSource source = new DataSource("streamflix_data.arff");
        Instances data = source.getDataSet();
        data.setClassIndex(data.numAttributes() - 1);
        
        System.out.println(" Generando datos de entrenamiento...");
        System.out.println("Datos guardados en: streamflix_data.arff");
    
        J48 arbol = new J48();
        arbol.buildClassifier(data);
        
        System.out.println("Arbol de decision creado exitosamente!");
        System.out.println("\n\n PREDICCION DE EJEMPLO:");
        predecirUsuario(arbol, data, "Daniel", 25, "ACCION", "alto", "si");
    }
    
    public static void predecirUsuario(J48 arbol, Instances data, String nombre,
                                     int edad, String categoriaFavorita, 
                                     String tiempoUso, String suscripcionPremium) throws Exception {
        
        weka.core.Instance nuevoUsuario = new weka.core.DenseInstance(5);
        nuevoUsuario.setDataset(data);
        
        nuevoUsuario.setValue(0, edad);
        nuevoUsuario.setValue(1, categoriaFavorita);
        nuevoUsuario.setValue(2, tiempoUso);
        nuevoUsuario.setValue(3, suscripcionPremium);
        double prediccion = arbol.classifyInstance(nuevoUsuario);
        String recomendacion = data.classAttribute().value((int)prediccion);
        
        System.out.println("Usuario: " + nombre + ", " + edad + " años, " + categoriaFavorita);
        System.out.println("Tiempo uso: " + tiempoUso + ", Premium: " + suscripcionPremium);
        System.out.println("Recomendacion: " + recomendacion);
    }
}