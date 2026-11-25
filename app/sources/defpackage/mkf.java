package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mkf {
    public final t60 a;
    public final boolean b;
    public final Map c;
    public final boolean d;
    public final bb9 e;
    public final boolean f;

    public mkf(t60 t60Var, boolean z, Map map, boolean z2, bb9 bb9Var, boolean z3) {
        t60Var.getClass();
        map.getClass();
        bb9Var.getClass();
        this.a = t60Var;
        this.b = z;
        this.c = map;
        this.d = z2;
        this.e = bb9Var;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mkf)) {
            return false;
        }
        mkf mkfVar = (mkf) obj;
        return Intrinsics.f(this.a, mkfVar.a) && this.b == mkfVar.b && Intrinsics.f(this.c, mkfVar.c) && this.d == mkfVar.d && Intrinsics.f(this.e, mkfVar.e) && this.f == mkfVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + jg3.b(yjx.a(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31);
    }

    public final String toString() {
        return "HeaderInputs(trail=" + this.a + ", loading=" + this.b + ", trailIdToUserLists=" + this.c + ", isConnected=" + this.d + ", deviceIntegrationState=" + this.e + ", isHikeTogetherEnabled=" + this.f + ")";
    }
}
