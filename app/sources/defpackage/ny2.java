package defpackage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lny2;", "Lw7l;", "Lqy2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ny2 extends w7l {
    public final long c;
    public final yl3 d;
    public final float e;
    public final rwv f;

    public ny2(long j, yl3 yl3Var, float f, rwv rwvVar, int i) {
        j = (i & 1) != 0 ? vz4.j : j;
        yl3Var = (i & 2) != 0 ? null : yl3Var;
        this.c = j;
        this.d = yl3Var;
        this.e = f;
        this.f = rwvVar;
    }

    public final boolean equals(Object obj) {
        ny2 ny2Var = obj instanceof ny2 ? (ny2) obj : null;
        if (ny2Var == null) {
            return false;
        }
        long j = ny2Var.c;
        int i = vz4.k;
        return l610.a(this.c, j) && Intrinsics.f(this.d, ny2Var.d) && this.e == ny2Var.e && Intrinsics.f(this.f, ny2Var.f);
    }

    public final int hashCode() {
        int i = vz4.k;
        k610 k610Var = l610.c;
        int iHashCode = Long.hashCode(this.c) * 31;
        yl3 yl3Var = this.d;
        return this.f.hashCode() + h18.b((iHashCode + (yl3Var != null ? yl3Var.hashCode() : 0)) * 31, this.e, 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        qy2 qy2Var = new qy2();
        qy2Var.p = this.c;
        qy2Var.q = this.d;
        qy2Var.r = this.e;
        qy2Var.s = this.f;
        qy2Var.t = 9205357640488583168L;
        return qy2Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        Unit unit = Unit.a;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        qy2 qy2Var = (qy2) n7lVar;
        qy2Var.p = this.c;
        qy2Var.q = this.d;
        qy2Var.r = this.e;
        rwv rwvVar = qy2Var.s;
        rwv rwvVar2 = this.f;
        if (!Intrinsics.f(rwvVar, rwvVar2)) {
            qy2Var.s = rwvVar2;
            cn3.a0(qy2Var);
        }
        hzg.y(qy2Var);
    }
}
