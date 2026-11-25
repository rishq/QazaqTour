package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ojo implements pjo {
    public final ysy a;
    public final String b;
    public final double c;
    public final xio d;
    public final jxr e;

    public ojo(ysy ysyVar, String str, double d, xio xioVar, jxr jxrVar) {
        xioVar.getClass();
        this.a = ysyVar;
        this.b = str;
        this.c = d;
        this.d = xioVar;
        this.e = jxrVar;
    }

    @Override // defpackage.pjo
    public final xio a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ojo)) {
            return false;
        }
        ojo ojoVar = (ojo) obj;
        return this.a.equals(ojoVar.a) && this.b.equals(ojoVar.b) && Double.compare(this.c, ojoVar.c) == 0 && Intrinsics.f(this.d, ojoVar.d) && this.e == ojoVar.e;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + jg3.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31)) * 31;
        jxr jxrVar = this.e;
        return iHashCode + (jxrVar == null ? 0 : jxrVar.hashCode());
    }

    public final String toString() {
        return "RasterTile(tiles=" + this.a + ", layerId=" + this.b + ", designedOpacity=" + this.c + ", parameterSpec=" + this.d + ", colorRamp=" + this.e + ")";
    }
}
