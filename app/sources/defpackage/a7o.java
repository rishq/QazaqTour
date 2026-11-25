package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"La7o;", "Lw7l;", "Lb7o;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a7o extends w7l {
    public final Function1 c;

    public a7o(Function1 function1) {
        this.c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a7o) {
            return this.c == ((a7o) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new b7o(this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("onSizeChanged");
        logVar.b().c(this.c, "onSizeChanged");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((b7o) n7lVar).c1(this.c);
    }
}
