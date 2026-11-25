package defpackage;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ad1 implements oat {
    public final /* synthetic */ byte a;
    public final lng b;

    public /* synthetic */ ad1(lng lngVar, byte b) {
        this.a = b;
        this.b = lngVar;
    }

    @Override // defpackage.oat
    public final boolean a(Object obj, bbo bboVar) throws IOException {
        byte b = this.a;
        lng lngVar = this.b;
        switch (b) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeA = cd2.A((ArrayList) lngVar.c, (ByteBuffer) obj);
                if (imageHeaderParser$ImageTypeA != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeA == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
            default:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeZ = cd2.z((ArrayList) lngVar.c, (InputStream) obj, (lwh) lngVar.d);
                if (imageHeaderParser$ImageTypeZ != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeZ == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
        }
    }

    @Override // defpackage.oat
    public final iat b(Object obj, int i, int i2, bbo bboVar) {
        switch (this.a) {
            case 0:
                return lng.e(ImageDecoder.createSource((ByteBuffer) obj), i, i2, bboVar);
            default:
                return lng.e(ImageDecoder.createSource(hr3.b((InputStream) obj)), i, i2, bboVar);
        }
    }
}
