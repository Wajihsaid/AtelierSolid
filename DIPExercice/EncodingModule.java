package DIPExercice;

import java.io.IOException;

public class EncodingModule {
    private IEncoder encoder;

    public EncodingModule(IEncoder encoder) {
        this.encoder = encoder;
    }

    public void encodeData(IDataReader reader, IDataWriter writer) throws IOException {
        String data = reader.read();
        String encodedData = encoder.encode(data);
        writer.write(encodedData);
    }
}
