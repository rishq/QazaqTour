package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ewc implements oat {
    public final /* synthetic */ byte a;

    @Override // defpackage.oat
    public final boolean a(Object obj, bbo bboVar) {
        switch (this.a) {
            case 0:
                break;
            case 1:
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
                return new zc1((File) obj);
            case 1:
                return new zc1((Bitmap) obj, (byte) 3);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new pze(drawable, (byte) 1);
                }
                return null;
        }
    }
}
