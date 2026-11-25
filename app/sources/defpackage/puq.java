package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class puq {
    public static final puq e = new puq(isg.H(new cuq[0]), false, null, null, 14);
    public final tfg a;
    public final boolean b;
    public final ouq c;
    public final fuq d;

    public puq(tfg tfgVar, boolean z, ouq ouqVar, fuq fuqVar) {
        tfgVar.getClass();
        ouqVar.getClass();
        fuqVar.getClass();
        this.a = tfgVar;
        this.b = z;
        this.c = ouqVar;
        this.d = fuqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof puq)) {
            return false;
        }
        puq puqVar = (puq) obj;
        return Intrinsics.f(this.a, puqVar.a) && this.b == puqVar.b && this.c == puqVar.c && this.d == puqVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + jg3.b(this.a.b.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "PolylineViewState(data=" + this.a + ", shouldAnimateLastSegment=" + this.b + ", variant=" + this.c + ", polylineDirectionIndicatorViewState=" + this.d + ")";
    }

    public /* synthetic */ puq(tfg tfgVar, boolean z, ouq ouqVar, fuq fuqVar, int i) {
        this(tfgVar, (i & 2) != 0 ? false : z, (i & 4) != 0 ? ouq.ROUTE_LINE : ouqVar, (i & 8) != 0 ? fuq.Default : fuqVar);
    }
}
