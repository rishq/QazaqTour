package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lnhh;", "Lw7l;", "Lphh;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class nhh extends w7l {
    public final Function1 c;
    public final Function1 d;

    public nhh(Function1 function1, Function1 function2) {
        this.c = function1;
        this.d = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nhh)) {
            return false;
        }
        nhh nhhVar = (nhh) obj;
        return this.c == nhhVar.c && this.d == nhhVar.d;
    }

    public final int hashCode() {
        Function1 function1 = this.c;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function2 = this.d;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        phh phhVar = new phh();
        phhVar.p = this.c;
        phhVar.q = this.d;
        return phhVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        Function1 function1 = this.c;
        if (function1 != null) {
            logVar.c("onKeyEvent");
            logVar.b().c(function1, "onKeyEvent");
        }
        Function1 function2 = this.d;
        if (function2 != null) {
            logVar.c("onPreviewKeyEvent");
            logVar.b().c(function2, "onPreviewKeyEvent");
        }
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        phh phhVar = (phh) n7lVar;
        phhVar.p = this.c;
        phhVar.q = this.d;
    }
}
