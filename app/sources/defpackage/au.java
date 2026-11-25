package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lau;", "Lw7l;", "Lbu;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class au extends w7l {
    public final Function2 c;

    public au(Function2 function2) {
        this.c = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof au) {
            return this.c == ((au) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        bu buVar = new bu();
        buVar.r = this.c;
        w1 w1Var = new w1(buVar, (byte) 11);
        zt ztVar = new zt();
        ztVar.p = w1Var;
        buVar.c1(ztVar);
        return buVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "addTextContextMenuDataComponentsWithResources";
        logVar.c.c(this.c, "builder");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((bu) n7lVar).r = this.c;
    }
}
