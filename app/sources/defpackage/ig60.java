package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ig60 {
    public static final ig60 b;
    public static final ig60 c;
    public final hg60 a;

    static {
        byte b2 = 6;
        b = new ig60(new sz50(b2));
        c = new ig60(new r160(b2));
        new ig60(new i660(b2));
        new ig60(new t360(b2));
        new ig60(new e060(b2));
        new ig60(new y060(b2));
        new ig60(new l060(b2));
    }

    public ig60(jg60 jg60Var) {
        this.a = !ma60.a() ? "The Android Project".equals(System.getProperty("java.vendor")) ? new yg20(jg60Var, (byte) 20) : new qt50(jg60Var) : new vp40(jg60Var, HttpConstants.CR);
    }
}
