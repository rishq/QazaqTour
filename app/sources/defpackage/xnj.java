package defpackage;

import android.view.View;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lxnj;", "Lw7l;", "Lznj;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class xnj extends w7l {
    public final Function1 c;
    public final Function1 d;
    public final hfq e;

    public xnj(Function1 function1, Function1 function2, hfq hfqVar) {
        this.c = function1;
        this.d = function2;
        this.e = hfqVar;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + jg3.b(h18.b(h18.b(u.b(jg3.b(h18.b(this.c.hashCode() * 961, Float.NaN, 31), 31, true), 31, 9205357640488583168L), Float.NaN, 31), Float.NaN, 31), 31, true)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new znj(this.c, this.d, this.e);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("magnifier");
        logVar.b().c(this.c, "sourceCenter");
        logVar.b().c(null, "magnifierCenter");
        logVar.b().c(Float.valueOf(Float.NaN), "zoom");
        logVar.b().c(new ip9(9205357640488583168L), ContentDisposition.Parameters.Size);
        logVar.b().c(new fp9(Float.NaN), "cornerRadius");
        logVar.b().c(new fp9(Float.NaN), "elevation");
        logVar.b().c(Boolean.TRUE, "clippingEnabled");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        znj znjVar = (znj) n7lVar;
        float f = znjVar.r;
        long j = znjVar.t;
        float f2 = znjVar.u;
        boolean z = znjVar.s;
        float f3 = znjVar.v;
        boolean z2 = znjVar.w;
        hfq hfqVar = znjVar.x;
        View view = znjVar.y;
        j39 j39Var = znjVar.z;
        znjVar.p = this.c;
        znjVar.r = Float.NaN;
        znjVar.s = true;
        znjVar.t = 9205357640488583168L;
        znjVar.u = Float.NaN;
        znjVar.v = Float.NaN;
        znjVar.w = true;
        znjVar.q = this.d;
        hfq hfqVar2 = this.e;
        znjVar.x = hfqVar2;
        View viewK = dl5.K(znjVar);
        j39 j39Var2 = ln1.y0(znjVar).z;
        if (znjVar.A != null) {
            liv livVar = aoj.a;
            if (((!Float.isNaN(Float.NaN) || !Float.isNaN(f)) && Float.NaN != f && !hfqVar2.b()) || 9205357640488583168L != j || !fp9.b(Float.NaN, f2) || !fp9.b(Float.NaN, f3) || true != z || true != z2 || !hfqVar2.equals(hfqVar) || !viewK.equals(view) || !Intrinsics.f(j39Var2, j39Var)) {
                znjVar.d1();
            }
        }
        znjVar.e1();
    }
}
