package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcs9;", "Lw7l;", "Lds9;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class cs9 extends w7l {
    public final Function1 c;

    public cs9(Function1 function1) {
        this.c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cs9) {
            return this.c == ((cs9) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        ds9 ds9Var = new ds9();
        ds9Var.p = this.c;
        return ds9Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("drawWithContent");
        logVar.b().c(this.c, "onDraw");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((ds9) n7lVar).p = this.c;
    }
}
