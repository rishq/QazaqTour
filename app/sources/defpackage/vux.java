package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vux {
    public final String a;
    public final String b;
    public final String c;

    public vux(String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vux)) {
            return false;
        }
        vux vuxVar = (vux) obj;
        return Intrinsics.f(this.a, vuxVar.a) && Intrinsics.f(this.b, vuxVar.b) && Intrinsics.f(this.c, vuxVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("SurfaceTypeDetail(identifier=", this.a, ", label=", this.b, ", color="), this.c, ")");
    }
}
