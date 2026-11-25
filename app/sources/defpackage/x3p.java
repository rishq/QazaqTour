package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lx3p;", "Lw7l;", "Ly3p;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class x3p extends w7l {
    public final float c;
    public final w5x d;

    public x3p(float f, w5x w5xVar) {
        this.c = f;
        this.d = w5xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x3p) {
            x3p x3pVar = (x3p) obj;
            return this.c == x3pVar.c && this.d == x3pVar.d;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (this.d.hashCode() * 961);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        y3p y3pVar = new y3p();
        y3pVar.p = this.c;
        y3pVar.q = this.d;
        return y3pVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "fillParentMaxWidth";
        logVar.b = Float.valueOf(this.c);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        y3p y3pVar = (y3p) n7lVar;
        y3pVar.p = this.c;
        y3pVar.q = this.d;
    }
}
