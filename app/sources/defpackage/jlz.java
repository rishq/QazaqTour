package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jlz implements p73 {
    public final hlz b;
    public final boolean c;
    public final wy d;

    public jlz(hlz hlzVar, boolean z, wy wyVar) {
        this.b = hlzVar;
        this.c = z;
        this.d = wyVar;
    }

    public static jlz c(jlz jlzVar, hlz hlzVar, boolean z, vy vyVar, int i) {
        if ((i & 1) != 0) {
            hlzVar = jlzVar.b;
        }
        if ((i & 2) != 0) {
            z = jlzVar.c;
        }
        wy wyVar = vyVar;
        if ((i & 4) != 0) {
            wyVar = jlzVar.d;
        }
        jlzVar.getClass();
        wyVar.getClass();
        return new jlz(hlzVar, z, wyVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jlz)) {
            return false;
        }
        jlz jlzVar = (jlz) obj;
        return Intrinsics.f(this.b, jlzVar.b) && this.c == jlzVar.c && Intrinsics.f(this.d, jlzVar.d);
    }

    public final int hashCode() {
        hlz hlzVar = this.b;
        return this.d.hashCode() + jg3.b((hlzVar == null ? 0 : hlzVar.hashCode()) * 31, 31, this.c);
    }

    public final String toString() {
        return "TrailDetailAlertsViewState(alertTag=" + this.b + ", showDrawer=" + this.c + ", drawerViewState=" + this.d + ")";
    }

    public /* synthetic */ jlz() {
        this(null, false, uy.b);
    }
}
