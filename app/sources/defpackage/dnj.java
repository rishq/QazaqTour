package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dnj implements p73 {
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final p2j e;
    public final pm9 f;

    public dnj(boolean z, boolean z2, boolean z3, p2j p2jVar, pm9 pm9Var) {
        p2jVar.getClass();
        pm9Var.getClass();
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = p2jVar;
        this.f = pm9Var;
    }

    public static dnj c(dnj dnjVar, boolean z, boolean z2, boolean z3, cnj cnjVar, pm9 pm9Var, int i) {
        if ((i & 1) != 0) {
            z = dnjVar.b;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            z2 = dnjVar.c;
        }
        boolean z5 = z2;
        if ((i & 4) != 0) {
            z3 = dnjVar.d;
        }
        boolean z6 = z3;
        p2j p2jVar = cnjVar;
        if ((i & 8) != 0) {
            p2jVar = dnjVar.e;
        }
        p2j p2jVar2 = p2jVar;
        if ((i & 16) != 0) {
            pm9Var = dnjVar.f;
        }
        pm9 pm9Var2 = pm9Var;
        dnjVar.getClass();
        p2jVar2.getClass();
        pm9Var2.getClass();
        return new dnj(z4, z5, z6, p2jVar2, pm9Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnj)) {
            return false;
        }
        dnj dnjVar = (dnj) obj;
        return this.b == dnjVar.b && this.c == dnjVar.c && this.d == dnjVar.d && Intrinsics.f(this.e, dnjVar.e) && Intrinsics.f(this.f, dnjVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + jg3.b(jg3.b(Boolean.hashCode(this.b) * 31, 31, this.c), 31, this.d)) * 31);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("LowCellServiceViewState(isLowCellServiceTrail=", this.b, ", isMapDownloaded=", this.c, ", showDrawer=");
        sbE.append(this.d);
        sbE.append(", drawerViewState=");
        sbE.append(this.e);
        sbE.append(", downloadIndicatorViewState=");
        sbE.append(this.f);
        sbE.append(")");
        return sbE.toString();
    }
}
