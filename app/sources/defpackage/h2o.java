package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh2o;", "Lw7l;", "Li2o;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h2o extends w7l {
    public final Function1 c;
    public final g5m d;

    public h2o(Function1 function1, g5m g5mVar) {
        this.c = function1;
        this.d = g5mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        h2o h2oVar = obj instanceof h2o ? (h2o) obj : null;
        return h2oVar != null && this.c == h2oVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.c.hashCode() * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        i2o i2oVar = new i2o();
        i2oVar.p = this.c;
        i2oVar.q = true;
        return i2oVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        this.d.invoke(logVar);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        i2o i2oVar = (i2o) n7lVar;
        Function1 function1 = i2oVar.p;
        Function1 function2 = this.c;
        if (function1 != function2 || !i2oVar.q) {
            ln1.y0(i2oVar).W(false);
        }
        i2oVar.p = function2;
        i2oVar.q = true;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.c + ", rtlAware=true)";
    }
}
