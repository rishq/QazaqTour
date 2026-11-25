package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class q0k {
    public final String a;
    public final b2p b;
    public final Function0 c;
    public final k4k d;
    public final gh5 e;

    public q0k(String str, b2p b2pVar, Function0 function0, k4k k4kVar, gh5 gh5Var) {
        str.getClass();
        b2pVar.getClass();
        function0.getClass();
        this.a = str;
        this.b = b2pVar;
        this.c = function0;
        this.d = k4kVar;
        this.e = gh5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0k)) {
            return false;
        }
        q0k q0kVar = (q0k) obj;
        return Intrinsics.f(this.a, q0kVar.a) && Intrinsics.f(this.b, q0kVar.b) && Intrinsics.f(this.c, q0kVar.c) && Intrinsics.f(this.d, q0kVar.d) && Intrinsics.f(this.e, q0kVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        k4k k4kVar = this.d;
        int iHashCode2 = (iHashCode + (k4kVar == null ? 0 : k4kVar.hashCode())) * 961;
        gh5 gh5Var = this.e;
        return iHashCode2 + (gh5Var != null ? gh5Var.hashCode() : 0);
    }

    public final String toString() {
        return "MapLayerDetail(title=" + this.a + ", painter=" + this.b + ", onRemoveClick=" + this.c + ", opacity=" + this.d + ", onMoreDetailsClick=null, legend=" + this.e + ")";
    }
}
