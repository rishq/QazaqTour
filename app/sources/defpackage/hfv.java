package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hfv extends ifv {
    public final String b;
    public final List c;
    public final boolean d;
    public final y60 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hfv(String str, List list, boolean z, y60 y60Var) {
        super(z);
        str.getClass();
        list.getClass();
        y60Var.getClass();
        this.b = str;
        this.c = list;
        this.d = z;
        this.e = y60Var;
    }

    @Override // defpackage.ifv
    public final String a() {
        return this.b;
    }

    @Override // defpackage.ifv
    public final List b() {
        return this.c;
    }

    @Override // defpackage.ifv
    public final boolean c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hfv)) {
            return false;
        }
        hfv hfvVar = (hfv) obj;
        return Intrinsics.f(this.b, hfvVar.b) && Intrinsics.f(this.c, hfvVar.c) && this.d == hfvVar.d && Intrinsics.f(this.e, hfvVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b(fbu.b(this.b.hashCode() * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "Trail(routeName=" + this.b + ", routeStats=" + this.c + ", isLowCellService=" + this.d + ", identity=" + this.e + ")";
    }
}
