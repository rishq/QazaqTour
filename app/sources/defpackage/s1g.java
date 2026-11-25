package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ls1g;", "Lw7l;", "Lw1g;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class s1g extends w7l {
    public final lgl c;

    public s1g(lgl lglVar) {
        this.c = lglVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s1g) && Intrinsics.f(((s1g) obj).c, this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() * 31;
    }

    @Override // defpackage.w7l
    public final n7l k() {
        w1g w1gVar = new w1g();
        w1gVar.p = this.c;
        return w1gVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("hoverable");
        logVar.b().c(this.c, "interactionSource");
        logVar.b().c(Boolean.TRUE, "enabled");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        w1g w1gVar = (w1g) n7lVar;
        lgl lglVar = w1gVar.p;
        lgl lglVar2 = this.c;
        if (Intrinsics.f(lglVar, lglVar2)) {
            return;
        }
        w1gVar.e1();
        w1gVar.p = lglVar2;
    }
}
