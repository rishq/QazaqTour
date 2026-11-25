package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"La2o;", "Lw7l;", "Lf2o;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a2o extends w7l {
    public final float c;
    public final float d;
    public final b2o e;

    public a2o(float f, float f2, b2o b2oVar) {
        this.c = f;
        this.d = f2;
        this.e = b2oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        a2o a2oVar = obj instanceof a2o ? (a2o) obj : null;
        return a2oVar != null && fp9.b(this.c, a2oVar.c) && fp9.b(this.d, a2oVar.d);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + h18.b(Float.hashCode(this.c) * 31, this.d, 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        f2o f2oVar = new f2o();
        f2oVar.p = this.c;
        f2oVar.q = this.d;
        f2oVar.r = true;
        return f2oVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        this.e.invoke(logVar);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        f2o f2oVar = (f2o) n7lVar;
        float f = f2oVar.p;
        float f2 = this.c;
        boolean zB = fp9.b(f, f2);
        float f3 = this.d;
        if (!zB || !fp9.b(f2oVar.q, f3) || !f2oVar.r) {
            ln1.y0(f2oVar).W(false);
        }
        f2oVar.p = f2;
        f2oVar.q = f3;
        f2oVar.r = true;
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) fp9.c(this.c)) + ", y=" + ((Object) fp9.c(this.d)) + ", rtlAware=true)";
    }
}
