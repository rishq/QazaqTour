package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y75 {
    public static final y75 d;
    public final p0p a;
    public final xr10 b;
    public final Map c;

    static {
        p0p p0pVar = new p0p(new gv6(new rso(y9a.b), (byte) 2), p0p.e, p0p.f, new vpo((byte) 10));
        xr10 xr10Var = xr10.c;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        d = new y75(p0pVar, xr10Var, aaaVar);
    }

    public y75(p0p p0pVar, xr10 xr10Var, Map map) {
        xr10Var.getClass();
        map.getClass();
        this.a = p0pVar;
        this.b = xr10Var;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y75) {
            y75 y75Var = (y75) obj;
            if (this.a == y75Var.a && Intrinsics.f(this.b, y75Var.b) && Intrinsics.f(this.c, y75Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + yjx.a(this.a.hashCode() * 31, 31, this.b.b);
    }

    public final String toString() {
        return "State(pagingData=" + this.a + ", connectionsCacheMap=" + this.b + ", connectionLoadingMap=" + this.c + ")";
    }
}
