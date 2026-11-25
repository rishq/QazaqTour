package defpackage;

import android.graphics.ImageDecoder;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cr3 implements oat {
    public final /* synthetic */ byte a;
    public final sc3 b;

    public cr3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new sc3();
                break;
            default:
                this.b = new sc3();
                break;
        }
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
        byte b = this.a;
        sc3 sc3Var = this.b;
        switch (b) {
            case 0:
                return sc3Var.c(ImageDecoder.createSource((ByteBuffer) obj), i, i2, bboVar);
            default:
                return sc3Var.c(ImageDecoder.createSource(hr3.b((InputStream) obj)), i, i2, bboVar);
        }
    }
}
