package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y3u implements a4u {
    public final d3u a;
    public final b40 b;
    public final t60 c;
    public final quq d;
    public final u3u e;

    public y3u(d3u d3uVar, b40 b40Var, t60 t60Var, quq quqVar, u3u u3uVar) {
        d3uVar.getClass();
        b40Var.getClass();
        quqVar.getClass();
        this.a = d3uVar;
        this.b = b40Var;
        this.c = t60Var;
        this.d = quqVar;
        this.e = u3uVar;
    }

    @Override // defpackage.a4u
    public final quq b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3u)) {
            return false;
        }
        y3u y3uVar = (y3u) obj;
        return Intrinsics.f(this.a, y3uVar.a) && Intrinsics.f(this.b, y3uVar.b) && Intrinsics.f(this.c, y3uVar.c) && Intrinsics.f(this.d, y3uVar.d) && Intrinsics.f(this.e, y3uVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        t60 t60Var = this.c;
        int iHashCode2 = (this.d.hashCode() + ((iHashCode + (t60Var == null ? 0 : t60Var.hashCode())) * 31)) * 31;
        u3u u3uVar = this.e;
        return iHashCode2 + (u3uVar != null ? u3uVar.hashCode() : 0);
    }

    public final String toString() {
        return "Ready(candidate=" + this.a + ", map=" + this.b + ", trail=" + this.c + ", polylineWithSections=" + this.d + ", calculatedRoute=" + this.e + ")";
    }
}
