package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lhr00;", "Lw7l;", "Lir00;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class hr00 extends w7l {
    public final zzh c;

    public hr00(zzh zzhVar) {
        this.c = zzhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hr00) && Intrinsics.f(this.c, ((hr00) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        ir00 ir00Var = new ir00();
        ir00Var.p = this.c;
        return ir00Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "traversablePrefetchState";
        logVar.b = this.c;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((ir00) n7lVar).p = this.c;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
