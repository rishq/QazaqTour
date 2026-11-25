package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z0u implements b1u {
    public final vie a;

    public z0u(vie vieVar) {
        vieVar.getClass();
        this.a = vieVar;
    }

    @Override // defpackage.b1u
    public final String a() {
        return "route_handle_out_and_back";
    }

    @Override // defpackage.b1u
    public final int b() {
        return R.drawable.route_handle_out_and_back;
    }

    @Override // defpackage.b1u
    public final vie c() {
        return this.a;
    }

    @Override // defpackage.b1u
    public final int d() {
        return R.drawable.route_handle_out_and_back_selected;
    }

    @Override // defpackage.b1u
    public final b1u e(vie vieVar) {
        vieVar.getClass();
        return new z0u(vieVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z0u) && Intrinsics.f(this.a, ((z0u) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return hza.e(this.a, "OutAndBack(coordinate=", ")");
    }
}
