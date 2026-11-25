package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rjo implements pjo {
    public final ysy a;
    public final xio b;
    public final nho c;

    public /* synthetic */ rjo(ysy ysyVar, nho nhoVar, int i) {
        this(ysyVar, (i & 2) != 0 ? vio.a : sio.a, (i & 4) != 0 ? nho.None : nhoVar);
    }

    @Override // defpackage.pjo
    public final xio a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rjo)) {
            return false;
        }
        rjo rjoVar = (rjo) obj;
        return Intrinsics.f(this.a, rjoVar.a) && Intrinsics.f(this.b, rjoVar.b) && this.c == rjoVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorInteractive(tiles=" + this.a + ", parameterSpec=" + this.b + ", interaction=" + this.c + ")";
    }

    public rjo(ysy ysyVar, xio xioVar, nho nhoVar) {
        xioVar.getClass();
        nhoVar.getClass();
        this.a = ysyVar;
        this.b = xioVar;
        this.c = nhoVar;
    }
}
