package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rev implements tev {
    public final pev a;
    public final long b;
    public final String c;
    public final String d;

    public rev(pev pevVar, long j, String str, String str2) {
        str.getClass();
        this.a = pevVar;
        this.b = j;
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.tev
    public final pev c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rev)) {
            return false;
        }
        rev revVar = (rev) obj;
        return this.a.equals(revVar.a) && n9g.a(this.b, revVar.b) && Intrinsics.f(this.c, revVar.c) && Intrinsics.f(this.d, revVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(this.a.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String strB = n9g.b(this.b);
        StringBuilder sb = new StringBuilder("TrailPin(coordinate=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(strB);
        sb.append(", name=");
        return rr4.r(sb, this.c, ", location=", this.d, ")");
    }
}
