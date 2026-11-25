package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lqld;", "Lw7l;", "Lrld;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class qld extends w7l {
    public final Function1 c;

    public qld(Function1 function1) {
        this.c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qld) {
            return this.c == ((qld) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        rld rldVar = new rld();
        rldVar.p = this.c;
        return rldVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("onFocusChanged");
        logVar.b().c(this.c, "onFocusChanged");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((rld) n7lVar).p = this.c;
    }
}
