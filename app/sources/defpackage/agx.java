package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lagx;", "Lw7l;", "Lbgx;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class agx extends w7l {
    public final Function0 c;

    public agx(Function0 function0) {
        this.c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof agx) {
            return this.c == ((agx) obj).c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new bgx(this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "stylusHandwriting";
        logVar.c.c(this.c, "onHandwritingSlopExceeded");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((bgx) n7lVar).r = this.c;
    }
}
