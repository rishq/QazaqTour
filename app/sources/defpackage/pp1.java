package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lpp1;", "Lw7l;", "Lan6;", "Lxhv;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class pp1 extends w7l implements xhv {
    public final boolean c;
    public final Function1 d;

    public pp1(Function1 function1, boolean z) {
        this.c = z;
        this.d = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pp1)) {
            return false;
        }
        pp1 pp1Var = (pp1) obj;
        return this.c == pp1Var.c && this.d == pp1Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + (Boolean.hashCode(this.c) * 31);
    }

    @Override // defpackage.xhv
    public final whv j() {
        whv whvVar = new whv();
        whvVar.d = this.c;
        this.d.invoke(whvVar);
        return whvVar;
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new an6(this.c, false, this.d);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("semantics");
        logVar.b().c(Boolean.valueOf(this.c), "mergeDescendants");
        yhv.a(logVar, j());
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        an6 an6Var = (an6) n7lVar;
        an6Var.p = this.c;
        an6Var.r = this.d;
    }
}
