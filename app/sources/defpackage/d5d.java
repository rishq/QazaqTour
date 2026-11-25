package defpackage;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d5d extends zc3 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(wgh.a);

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.zc3
    public final Bitmap c(xc3 xc3Var, Bitmap bitmap, int i, int i2) {
        return so00.b(xc3Var, bitmap, i, i2);
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        return obj instanceof d5d;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return 1572326941;
    }
}
