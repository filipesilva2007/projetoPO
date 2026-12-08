package backend;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class Persistencia{

    // Guardar o sistema num ficheiro
    public static void guardarSistema(Sistema sistema, String caminho)
            throws IOException {
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(caminho));

        out.writeObject(sistema);
        out.close();
    }

    // Carregar o sistema de um ficheiro
    public static Sistema carregarSistema(String caminho)
            throws IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream(caminho));
        Sistema sistema = (Sistema) in.readObject();
        
        in.close();
        return sistema;
    }
}
