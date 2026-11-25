package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sc3 implements oat {
    public final /* synthetic */ byte a;
    public final xc3 b;

    public sc3() {
        this.a = (byte) 0;
        this.b = new fb20((byte) 25);
    }

    @Override // defpackage.oat
    public final boolean a(Object obj, bbo bboVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // defpackage.oat
    public final iat b(Object obj, int i, int i2, bbo bboVar) {
        switch (this.a) {
            case 0:
                return c((ImageDecoder.Source) obj, i, i2, bboVar);
            default:
                return yc3.b(this.b, ((g2x) obj).b());
        }
    }

    public yc3 c(ImageDecoder.Source source, int i, int i2, bbo bboVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new vp8(i, i2, bboVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new yc3((fb20) this.b, bitmapDecodeBitmap);
    }

    public sc3(xc3 xc3Var) {
        this.a = (byte) 1;
        this.b = xc3Var;
    }
}
