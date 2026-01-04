package H0;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import java.nio.ByteBuffer;

public final class T implements U {
    public void initializeExtractor(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) {
        mediaExtractor.setDataSource(new S(byteBuffer));
    }

    public void initializeRetriever(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
        mediaMetadataRetriever.setDataSource(new S(byteBuffer));
    }
}
