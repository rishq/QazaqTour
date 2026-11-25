package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lvig;", "Lw7l;", "Lwig;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class vig extends w7l {
    public final lgl c;
    public final xig d;

    public vig(lgl lglVar, xig xigVar) {
        this.c = lglVar;
        this.d = xigVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vig)) {
            return false;
        }
        vig vigVar = (vig) obj;
        return Intrinsics.f(this.c, vigVar.c) && this.d.equals(vigVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        wt8 wt8VarA = this.d.a(this.c);
        wig wigVar = new wig();
        wigVar.r = wt8VarA;
        wigVar.c1(wt8VarA);
        return wigVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "indication";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "interactionSource");
        v52Var.c(this.d, "indication");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        wig wigVar = (wig) n7lVar;
        wt8 wt8VarA = this.d.a(this.c);
        wigVar.d1(wigVar.r);
        wigVar.r = wt8VarA;
        wigVar.c1(wt8VarA);
    }
}
