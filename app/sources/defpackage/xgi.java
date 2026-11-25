package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xgi implements zgi {
    public final String a;
    public final String b;
    public final List c;

    public xgi(String str, String str2, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xgi)) {
            return false;
        }
        xgi xgiVar = (xgi) obj;
        return Intrinsics.f(this.a, xgiVar.a) && Intrinsics.f(this.b, xgiVar.b) && Intrinsics.f(this.c, xgiVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.l(")", rr4.w("LowCellConnectivity(title=", this.a, ", subtitle=", this.b, ", trailIds="), this.c);
    }
}
