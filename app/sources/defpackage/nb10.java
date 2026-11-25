package defpackage;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nb10 implements v6l {
    public static final nb10 b = new nb10(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ nb10(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.v6l
    public final u6l a(pl40 pl40Var) {
        switch (this.a) {
            case 0:
                return ob10.b;
            case 1:
                return new vq3(new s2l(), (byte) 0);
            case 2:
                return new vq3(new w2l((byte) 27), (byte) 0);
            case 3:
                return new ob10((byte) 1);
            case 4:
                return new ddx(pl40Var.b(Uri.class, AssetFileDescriptor.class), (byte) 0);
            case 5:
                return new ddx(pl40Var.b(Uri.class, ParcelFileDescriptor.class), (byte) 0);
            case 6:
                return new ddx(pl40Var.b(Uri.class, InputStream.class), (byte) 0);
            case 7:
                return new ddx(pl40Var.b(q0f.class, InputStream.class), (byte) 1);
            default:
                return new dq10(pl40Var.b(q0f.class, InputStream.class));
        }
    }
}
