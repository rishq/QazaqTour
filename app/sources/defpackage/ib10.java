package defpackage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lib10;", "Lw7l;", "Ljb10;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ib10 extends w7l {
    public final g430 c;

    public ib10(g430 g430Var) {
        this.c = g430Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ib10) {
            return Intrinsics.f(((ib10) obj).c, this.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        jb10 jb10Var = new jb10();
        jb10Var.r = this.c;
        return jb10Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        Unit unit = Unit.a;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        jb10 jb10Var = (jb10) n7lVar;
        g430 g430Var = jb10Var.r;
        g430 g430Var2 = this.c;
        if (Intrinsics.f(g430Var2, g430Var)) {
            return;
        }
        jb10Var.r = g430Var2;
        jb10Var.d1();
    }
}
