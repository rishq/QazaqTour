package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sev implements tev {
    public final pev a;
    public final long b;
    public final String c;

    public sev(pev pevVar, long j, String str) {
        str.getClass();
        this.a = pevVar;
        this.b = j;
        this.c = str;
    }

    @Override // defpackage.tev
    public final pev c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sev)) {
            return false;
        }
        sev sevVar = (sev) obj;
        return this.a.equals(sevVar.a) && n9g.a(this.b, sevVar.b) && Intrinsics.f(this.c, sevVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + u.b(this.a.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String strB = n9g.b(this.b);
        StringBuilder sb = new StringBuilder("Waypoint(coordinate=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(strB);
        sb.append(", name=");
        return u.p(sb, this.c, ")");
    }
}
