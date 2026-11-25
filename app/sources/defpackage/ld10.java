package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lld10;", "Lw7l;", "Lmd10;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ld10 extends w7l {
    public final float c;
    public final float d;

    public ld10(float f, float f2) {
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ld10)) {
            return false;
        }
        ld10 ld10Var = (ld10) obj;
        return fp9.b(this.c, ld10Var.c) && fp9.b(this.d, ld10Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        md10 md10Var = new md10();
        md10Var.p = this.c;
        md10Var.q = this.d;
        return md10Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("defaultMinSize");
        logVar.b().c(new fp9(this.c), "minWidth");
        logVar.b().c(new fp9(this.d), "minHeight");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        md10 md10Var = (md10) n7lVar;
        md10Var.p = this.c;
        md10Var.q = this.d;
    }
}
