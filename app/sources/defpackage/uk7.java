package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uk7 extends gl7 {
    public final bpy f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk7(bpy bpyVar) {
        super("advanced_routing_option_maxed_out", null, null, bpyVar, true);
        c39 c39Var = c39.SHORT;
        this.f = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uk7) && this.f.equals(((uk7) obj).f);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f.a);
    }

    public final String toString() {
        return "AdvancedRoutingOptionMaxedOut(message=" + this.f + ")";
    }
}
