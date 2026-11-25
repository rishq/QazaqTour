package defpackage;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lk62;", "Lw7l;", "Lo62;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k62 extends w7l {
    public final float c;
    public final boolean d;

    public k62(float f, boolean z) {
        this.c = f;
        this.d = z;
        if (f > 0.0f) {
            return;
        }
        emg.a("aspectRatio " + f + " must be > 0");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        k62 k62Var = obj instanceof k62 ? (k62) obj : null;
        if (k62Var != null && this.c == k62Var.c) {
            return this.d == ((k62) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (Float.hashCode(this.c) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        o62 o62Var = new o62();
        o62Var.p = this.c;
        o62Var.q = this.d;
        return o62Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        Unit unit = Unit.a;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        o62 o62Var = (o62) n7lVar;
        o62Var.p = this.c;
        o62Var.q = this.d;
    }
}
