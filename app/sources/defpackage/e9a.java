package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e9a {
    public byte a = 1;
    public final y2l b;
    public y2l c;
    public y2l d;
    public int e;
    public int f;

    public e9a(y2l y2lVar) {
        this.b = y2lVar;
        this.c = y2lVar;
    }

    public final void a() {
        this.a = (byte) 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        u2l u2lVarB = this.c.b.b();
        int iA = u2lVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) u2lVarB.e).get(iA + u2lVarB.b) == 0) || this.e == 65039;
    }
}
