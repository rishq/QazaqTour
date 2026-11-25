package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sk7 extends gl7 {
    public final x8g f;
    public final cpy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk7(x8g x8gVar, cpy cpyVar) {
        super("advanced_routing_option_applied", x8gVar, null, cpyVar, true);
        x8gVar.getClass();
        cpyVar.getClass();
        c39 c39Var = c39.SHORT;
        this.f = x8gVar;
        this.g = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sk7)) {
            return false;
        }
        sk7 sk7Var = (sk7) obj;
        return Intrinsics.f(this.f, sk7Var.f) && Intrinsics.f(this.g, sk7Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + (this.f.hashCode() * 31);
    }

    public final String toString() {
        return "AdvancedRoutingOptionApplied(icon=" + this.f + ", message=" + this.g + ")";
    }
}
