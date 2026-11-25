package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lsjy;", "Lw7l;", "Ltjy;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class sjy extends w7l {
    public final zxm c;
    public final Function1 d;
    public final Function1 e;
    public final Function1 f;

    public sjy(zxm zxmVar, Function1 function1, Function1 function2, Function1 function3) {
        this.c = zxmVar;
        this.d = function1;
        this.e = function2;
        this.f = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sjy)) {
            return false;
        }
        sjy sjyVar = (sjy) obj;
        return this.c == sjyVar.c && this.d == sjyVar.d && this.e == sjyVar.e && this.f == sjyVar.f;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + (this.c.hashCode() * 31)) * 31;
        Function1 function1 = this.e;
        return this.f.hashCode() + ((iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new tjy(this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        tjy tjyVar = (tjy) n7lVar;
        tjyVar.r.c = null;
        zxm zxmVar = this.c;
        tjyVar.r = zxmVar;
        zxmVar.c = tjyVar;
        zxmVar.d = tjyVar.o ? b1z.Attached : b1z.Detached;
        tjyVar.s = this.d;
        tjyVar.t = this.e;
        tjyVar.u = this.f;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
