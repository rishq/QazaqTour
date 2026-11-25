package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n6a implements o6a {
    public final nnx a;

    public n6a(nnx nnxVar) {
        nnxVar.getClass();
        this.a = nnxVar;
    }

    public final vfx a() {
        return chj.R(chj.Z(this.a));
    }

    public final i1r b() {
        return chj.Z(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n6a) && Intrinsics.f(this.a, ((n6a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TierStyled(tier=" + this.a + ")";
    }
}
