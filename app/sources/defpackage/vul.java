package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vul {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public vul(long j, float f, float f2, float f3, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vul.class == obj.getClass()) {
            vul vulVar = (vul) obj;
            return this.c == vulVar.c && this.d == vulVar.d && this.b == vulVar.b && this.a == vulVar.a && this.e == vulVar.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + d6e.a(this.a, h18.b(h18.b(Float.hashCode(this.c) * 31, this.d, 31), this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigationEvent(touchX=");
        sb.append(this.c);
        sb.append(", touchY=");
        sb.append(this.d);
        sb.append(", progress=");
        sb.append(this.b);
        sb.append(", swipeEdge=");
        sb.append(this.a);
        sb.append(", frameTimeMillis=");
        return u.n(sb, this.e, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
