package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lon6;", "Lw7l;", "Lrn6;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class on6 extends w7l {
    public final uo00 c;
    public final vly d;
    public final x5i e;
    public final boolean f;
    public final boolean g;
    public final e2o h;
    public final lly i;
    public final yeg j;
    public final vmd k;

    public on6(uo00 uo00Var, vly vlyVar, x5i x5iVar, boolean z, boolean z2, e2o e2oVar, lly llyVar, yeg yegVar, vmd vmdVar) {
        this.c = uo00Var;
        this.d = vlyVar;
        this.e = x5iVar;
        this.f = z;
        this.g = z2;
        this.h = e2oVar;
        this.i = llyVar;
        this.j = yegVar;
        this.k = vmdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof on6) {
            on6 on6Var = (on6) obj;
            if (this.c.equals(on6Var.c) && Intrinsics.f(this.d, on6Var.d) && this.e == on6Var.e && this.f == on6Var.f && this.g == on6Var.g && this.h.equals(on6Var.h) && this.i == on6Var.i && Intrinsics.f(this.j, on6Var.j) && Intrinsics.f(this.k, on6Var.k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + jg3.b(jg3.b(jg3.b((this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.f), 31, this.g)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        rn6 rn6Var = new rn6();
        rn6Var.r = this.c;
        rn6Var.s = this.d;
        rn6Var.t = this.e;
        rn6Var.u = this.f;
        rn6Var.v = this.g;
        rn6Var.w = this.h;
        lly llyVar = this.i;
        rn6Var.x = llyVar;
        rn6Var.y = this.j;
        rn6Var.z = this.k;
        llyVar.g = new pn6(rn6Var, (byte) 4);
        return rn6Var;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        rn6 rn6Var = (rn6) n7lVar;
        boolean z = rn6Var.u;
        boolean z2 = rn6Var.v;
        yeg yegVar = rn6Var.y;
        lly llyVar = rn6Var.x;
        rn6Var.r = this.c;
        vly vlyVar = this.d;
        rn6Var.s = vlyVar;
        rn6Var.t = this.e;
        boolean z3 = this.f;
        rn6Var.u = z3;
        rn6Var.w = this.h;
        lly llyVar2 = this.i;
        rn6Var.x = llyVar2;
        yeg yegVar2 = this.j;
        rn6Var.y = yegVar2;
        rn6Var.z = this.k;
        if (z3 != z || z3 != z || !Intrinsics.f(yegVar2, yegVar) || this.g != z2 || !tny.c(vlyVar.b)) {
            cn3.a0(rn6Var);
        }
        if (llyVar2 != llyVar) {
            llyVar2.g = new pn6(rn6Var, (byte) 0);
        }
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.c + ", value=" + this.d + ", state=" + this.e + ", readOnly=false, enabled=" + this.f + ", isPassword=" + this.g + ", offsetMapping=" + this.h + ", manager=" + this.i + ", imeOptions=" + this.j + ", focusRequester=" + this.k + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
