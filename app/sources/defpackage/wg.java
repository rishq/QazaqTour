package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wg {
    public final long a;
    public final og b;
    public final qg c;
    public final pg d;
    public final List e;

    public wg(long j, og ogVar, qg qgVar, pg pgVar) {
        this.a = j;
        this.b = ogVar;
        this.c = qgVar;
        this.d = pgVar;
        this.e = iz4.j(ogVar, qgVar, pgVar);
    }

    public static wg a(wg wgVar, pg pgVar) {
        return new wg(wgVar.a, wgVar.b, wgVar.c, pgVar);
    }

    public final pg b() {
        return this.d;
    }

    public final long c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wg)) {
            return false;
        }
        wg wgVar = (wg) obj;
        return this.a == wgVar.a && this.b.equals(wgVar.b) && this.c.equals(wgVar.c) && this.d.equals(wgVar.d);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d.a) + ((this.c.a.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ActivityCardUiModel(id=" + this.a + ", coreUiModel=" + this.b + ", listCountUiModel=" + this.c + ", editModeUiModel=" + this.d + ")";
    }
}
