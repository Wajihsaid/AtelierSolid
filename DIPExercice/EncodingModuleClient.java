package DIPExercice;

import java.io.IOException;
import java.net.URL;

public class EncodingModuleClient {
    public static void main(String[] args) throws IOException {
        IEncoder encoder = new Base64Encoder();
        EncodingModule module = new EncodingModule(encoder);

        // Exemple fichiers
        IDataReader fileReader = new FileReaderWriter("beforeEncryption.txt", "afterEncryption.txt");
        IDataWriter fileWriter = (IDataWriter) fileReader;
        module.encodeData(fileReader, fileWriter);

        // Exemple réseau vers base de données
        IDataReader networkReader = new NetworkReader(new URL("http", "myfirstappwith.appspot.com", "/index.html"));
        IDataWriter dbWriter = new MyDatabase();
        module.encodeData(networkReader, dbWriter);
    }
}
