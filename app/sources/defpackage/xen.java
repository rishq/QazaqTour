package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xen implements egh {
    public final egh a;
    public final fmv b;

    public xen(egh eghVar) {
        eghVar.getClass();
        this.a = eghVar;
        this.b = new fmv(eghVar.getDescriptor());
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        if (xh8Var.D()) {
            return xh8Var.f(this.a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xen.class == obj.getClass() && Intrinsics.f(this.a, ((xen) obj).a);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        if (obj == null) {
            taaVar.u();
        } else {
            taaVar.A();
            taaVar.v(this.a, obj);
        }
    }
}
