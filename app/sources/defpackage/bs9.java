package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lbs9;", "Lw7l;", "Lgt3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class bs9 extends w7l {
    public final Function1 c;

    public bs9(Function1 function1) {
        this.c = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bs9) {
            return this.c == ((bs9) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new gt3(new jt3(), this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("drawWithCache");
        logVar.b().c(this.c, "onBuildDrawCache");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        gt3 gt3Var = (gt3) n7lVar;
        gt3Var.s = this.c;
        gt3Var.c1();
    }
}
