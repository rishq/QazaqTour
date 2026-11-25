package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lqyh;", "Lw7l;", "Luyh;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class qyh extends w7l {
    public final vyh c;
    public final il3 d;
    public final lbo e;

    public qyh(vyh vyhVar, il3 il3Var, lbo lboVar) {
        this.c = vyhVar;
        this.d = il3Var;
        this.e = lboVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qyh)) {
            return false;
        }
        qyh qyhVar = (qyh) obj;
        return Intrinsics.f(this.c, qyhVar.c) && Intrinsics.f(this.d, qyhVar.d) && this.e == qyhVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b((this.d.hashCode() + (this.c.hashCode() * 31)) * 31, 31, false);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        uyh uyhVar = new uyh();
        uyhVar.p = this.c;
        uyhVar.q = this.d;
        uyhVar.r = this.e;
        return uyhVar;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        uyh uyhVar = (uyh) n7lVar;
        uyhVar.p = this.c;
        uyhVar.q = this.d;
        uyhVar.r = this.e;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
