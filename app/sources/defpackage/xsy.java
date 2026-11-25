package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xsy {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public xsy(int i, int i2, int i3, int i4, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xsy)) {
            return false;
        }
        xsy xsyVar = (xsy) obj;
        return this.a.equals(xsyVar.a) && this.b == xsyVar.b && this.c == xsyVar.c && this.d == xsyVar.d && this.e == xsyVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return this.a + ServerSentEventKt.SPACE + this.b + ServerSentEventKt.SPACE + this.c + ServerSentEventKt.SPACE + this.d + " - " + this.e;
    }
}
