package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lnyh;", "Lw7l;", "Loyh;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class nyh extends w7l {
    public final u2d c;
    public final qzw d;
    public final qzw e;

    public nyh(u2d u2dVar, qzw qzwVar, qzw qzwVar2) {
        this.c = u2dVar;
        this.d = qzwVar;
        this.e = qzwVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nyh)) {
            return false;
        }
        nyh nyhVar = (nyh) obj;
        return Intrinsics.f(this.c, nyhVar.c) && this.d.equals(nyhVar.d) && this.e.equals(nyhVar.e);
    }

    public final int hashCode() {
        u2d u2dVar = this.c;
        int iHashCode = u2dVar == null ? 0 : u2dVar.hashCode();
        return this.e.hashCode() + ((this.d.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        oyh oyhVar = new oyh();
        oyhVar.p = this.c;
        oyhVar.q = this.d;
        oyhVar.r = this.e;
        return oyhVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "animateItem";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "fadeInSpec");
        v52Var.c(this.d, "placementSpec");
        v52Var.c(this.e, "fadeOutSpec");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        oyh oyhVar = (oyh) n7lVar;
        oyhVar.p = this.c;
        oyhVar.q = this.d;
        oyhVar.r = this.e;
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.c + ", placementSpec=" + this.d + ", fadeOutSpec=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
