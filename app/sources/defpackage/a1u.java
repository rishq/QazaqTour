package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a1u implements b1u {
    public final vie a;

    public a1u(vie vieVar) {
        vieVar.getClass();
        this.a = vieVar;
    }

    @Override // defpackage.b1u
    public final String a() {
        return "route_handle_start";
    }

    @Override // defpackage.b1u
    public final int b() {
        return R.drawable.route_handle_start;
    }

    @Override // defpackage.b1u
    public final vie c() {
        return this.a;
    }

    @Override // defpackage.b1u
    public final int d() {
        return R.drawable.route_handle_start_selected;
    }

    @Override // defpackage.b1u
    public final b1u e(vie vieVar) {
        vieVar.getClass();
        return new a1u(vieVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1u) && Intrinsics.f(this.a, ((a1u) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return hza.e(this.a, "Start(coordinate=", ")");
    }
}
