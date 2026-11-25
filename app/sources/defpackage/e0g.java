package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Le0g;", "Lw7l;", "Lf0g;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e0g extends w7l {
    public final ia3 c;

    public e0g(ia3 ia3Var) {
        this.c = ia3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        e0g e0gVar = obj instanceof e0g ? (e0g) obj : null;
        if (e0gVar == null) {
            return false;
        }
        return this.c.equals(e0gVar.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c.a);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        f0g f0gVar = new f0g();
        f0gVar.p = this.c;
        return f0gVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "align";
        logVar.b = this.c;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((f0g) n7lVar).p = this.c;
    }
}
