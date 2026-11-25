package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oc4 extends zc3 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(wgh.a);

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        return obj instanceof oc4;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return -670243078;
    }
}
