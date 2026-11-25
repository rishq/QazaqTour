package defpackage;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d2a {
    public static final d2a f;
    public final quq a;
    public final n3l b;
    public final mx10 c;
    public final Map d;
    public final Set e;

    static {
        mx10 mx10Var = mx10.Forward;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        f = new d2a(null, null, mx10Var, aaaVar, jaa.b);
    }

    public d2a(quq quqVar, n3l n3lVar, mx10 mx10Var, Map map, Set set) {
        mx10Var.getClass();
        map.getClass();
        set.getClass();
        this.a = quqVar;
        this.b = n3lVar;
        this.c = mx10Var;
        this.d = map;
        this.e = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2a)) {
            return false;
        }
        d2a d2aVar = (d2a) obj;
        return Intrinsics.f(this.a, d2aVar.a) && Intrinsics.f(this.b, d2aVar.b) && this.c == d2aVar.c && Intrinsics.f(this.d, d2aVar.d) && Intrinsics.f(this.e, d2aVar.e);
    }

    public final int hashCode() {
        quq quqVar = this.a;
        int iHashCode = (quqVar == null ? 0 : quqVar.hashCode()) * 31;
        n3l n3lVar = this.b;
        return this.e.hashCode() + yjx.a((this.c.hashCode() + ((iHashCode + (n3lVar != null ? Double.hashCode(n3lVar.a) : 0)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "ProgressUpdate(polyline=" + this.a + ", userDistance=" + this.b + ", userDirection=" + this.c + ", climbStatus=" + this.d + ", dismissedClimbs=" + this.e + ")";
    }
}
