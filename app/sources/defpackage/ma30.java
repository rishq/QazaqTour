package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lma30;", "Lw7l;", "Loa30;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ma30 extends w7l {
    public final tg9 c;
    public final boolean d;
    public final Function2 e;
    public final Object f;
    public final String g;

    public ma30(tg9 tg9Var, boolean z, Function2 function2, Object obj, String str) {
        this.c = tg9Var;
        this.d = z;
        this.e = function2;
        this.f = obj;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ma30.class != obj.getClass()) {
            return false;
        }
        ma30 ma30Var = (ma30) obj;
        return this.c == ma30Var.c && this.d == ma30Var.d && Intrinsics.f(this.f, ma30Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.b(this.c.hashCode() * 31, 31, this.d);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        oa30 oa30Var = new oa30();
        oa30Var.p = this.c;
        oa30Var.q = this.d;
        oa30Var.r = this.e;
        return oa30Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c(this.g);
        logVar.b().c(this.f, "align");
        logVar.b().c(Boolean.valueOf(this.d), "unbounded");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        oa30 oa30Var = (oa30) n7lVar;
        oa30Var.p = this.c;
        oa30Var.q = this.d;
        oa30Var.r = this.e;
    }
}
