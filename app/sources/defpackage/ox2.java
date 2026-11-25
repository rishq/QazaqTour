package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ox2 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final long e;

    public ox2(vul vulVar) {
        vulVar.getClass();
        float f = vulVar.c;
        float f2 = vulVar.d;
        float f3 = vulVar.b;
        int i = vulVar.a;
        long j = vulVar.e;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = j;
    }

    public final float a() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat(touchX=");
        sb.append(this.a);
        sb.append(", touchY=");
        sb.append(this.b);
        sb.append(", progress=");
        sb.append(this.c);
        sb.append(", swipeEdge=");
        sb.append(this.d);
        sb.append(", frameTimeMillis=");
        return u.n(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
