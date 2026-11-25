package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ltf20;", "Lw7l;", "Luf20;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class tf20 extends w7l {
    public final ja3 c;

    public tf20(ja3 ja3Var) {
        this.c = ja3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        tf20 tf20Var = obj instanceof tf20 ? (tf20) obj : null;
        if (tf20Var == null) {
            return false;
        }
        return Intrinsics.f(this.c, tf20Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        uf20 uf20Var = new uf20();
        uf20Var.p = this.c;
        return uf20Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "align";
        logVar.b = this.c;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((uf20) n7lVar).p = this.c;
    }
}
