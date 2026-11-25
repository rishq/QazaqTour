package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eu20 extends x8k {
    public final long i;
    public final vie j;
    public final boolean k;
    public final String l;
    public final int m;
    public final uu20 n;
    public final dv20 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu20(long j, vie vieVar, boolean z, String str, int i, uu20 uu20Var) {
        dv20 dv20Var;
        super(j, vieVar, c9k.WaypointPin, z, i);
        vieVar.getClass();
        str.getClass();
        uu20Var.getClass();
        this.i = j;
        this.j = vieVar;
        this.k = z;
        this.l = str;
        this.m = i;
        this.n = uu20Var;
        switch (vu20.a[uu20Var.ordinal()]) {
            case 1:
                dv20Var = wu20.a;
                break;
            case 2:
                dv20Var = av20.a;
                break;
            case 3:
                dv20Var = bv20.a;
                break;
            case 4:
                dv20Var = cv20.a;
                break;
            case 5:
                dv20Var = zu20.a;
                break;
            case 6:
                dv20Var = yu20.a;
                break;
            case 7:
                dv20Var = xu20.a;
                break;
            default:
                k530.a();
                throw null;
        }
        this.o = dv20Var;
    }

    @Override // defpackage.x8k
    public final vie b() {
        return this.j;
    }

    @Override // defpackage.x8k
    public final long c() {
        return this.i;
    }

    @Override // defpackage.x8k
    public final boolean e() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu20)) {
            return false;
        }
        eu20 eu20Var = (eu20) obj;
        return n9g.a(this.i, eu20Var.i) && Intrinsics.f(this.j, eu20Var.j) && this.k == eu20Var.k && Intrinsics.f(this.l, eu20Var.l) && this.m == eu20Var.m && this.n == eu20Var.n;
    }

    @Override // defpackage.x8k
    public final Map f() {
        return d6e.w(p9d.Name.getKey(), this.l);
    }

    public final int hashCode() {
        return this.n.hashCode() + d6e.a(this.m, fbu.a(jg3.b(jwo.a(this.j, Long.hashCode(this.i) * 31, 31), 31, this.k), 31, this.l), 31);
    }

    public final String toString() {
        String strB = n9g.b(this.i);
        StringBuilder sb = new StringBuilder("WaypointPin(id=");
        sb.append(strB);
        sb.append(", coordinate=");
        sb.append(this.j);
        sb.append(", selected=");
        jg3.n(", name=", this.l, ", order=", sb, this.k);
        sb.append(this.m);
        sb.append(", waypointType=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
