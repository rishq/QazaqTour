package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lim5;", "Lw7l;", "Ljm5;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class im5 extends w7l {
    public final hm5 c;

    public im5(q2q q2qVar) {
        this.c = q2qVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof im5) && Intrinsics.f(((im5) obj).c, this.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        jm5 jm5Var = new jm5();
        jm5Var.p = this.c;
        return jm5Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("<Injected CompositionLocalMap>");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        jm5 jm5Var = (jm5) n7lVar;
        hm5 hm5Var = this.c;
        jm5Var.p = hm5Var;
        ln1.y0(jm5Var).b0(hm5Var);
    }
}
