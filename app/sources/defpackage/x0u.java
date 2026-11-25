package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x0u implements b1u {
    public final vie a;

    public x0u(vie vieVar) {
        vieVar.getClass();
        this.a = vieVar;
    }

    @Override // defpackage.b1u
    public final String a() {
        return "route_handle_default";
    }

    @Override // defpackage.b1u
    public final int b() {
        return R.drawable.route_handle_default;
    }

    @Override // defpackage.b1u
    public final vie c() {
        return this.a;
    }

    @Override // defpackage.b1u
    public final int d() {
        return R.drawable.route_handle_default_selected;
    }

    @Override // defpackage.b1u
    public final b1u e(vie vieVar) {
        vieVar.getClass();
        return new x0u(vieVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x0u) && Intrinsics.f(this.a, ((x0u) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return hza.e(this.a, "DefaultWithOffset(coordinate=", ")");
    }
}
