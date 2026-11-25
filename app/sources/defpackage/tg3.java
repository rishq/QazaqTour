package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ltg3;", "Lw7l;", "Lsg3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class tg3 extends w7l {
    public final float c;
    public final wrw d;
    public final rwv e;

    public tg3(float f, wrw wrwVar, rwv rwvVar) {
        this.c = f;
        this.d = wrwVar;
        this.e = rwvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tg3)) {
            return false;
        }
        tg3 tg3Var = (tg3) obj;
        return fp9.b(this.c, tg3Var.c) && this.d.equals(tg3Var.d) && Intrinsics.f(this.e, tg3Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + (Float.hashCode(this.c) * 31)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new sg3(this.c, this.d, this.e);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("border");
        logVar.b().c(new fp9(this.c), "width");
        v52 v52VarB = logVar.b();
        long j = this.d.a;
        v52VarB.c(new vz4(j), "color");
        logVar.d(new vz4(j));
        logVar.b().c(this.e, "shape");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        sg3 sg3Var = (sg3) n7lVar;
        float f = sg3Var.s;
        gt3 gt3Var = sg3Var.v;
        float f2 = this.c;
        if (!fp9.b(f, f2)) {
            sg3Var.s = f2;
            gt3Var.c1();
        }
        wrw wrwVar = sg3Var.t;
        wrw wrwVar2 = this.d;
        if (!Intrinsics.f(wrwVar, wrwVar2)) {
            sg3Var.t = wrwVar2;
            gt3Var.c1();
        }
        rwv rwvVar = sg3Var.u;
        rwv rwvVar2 = this.e;
        if (Intrinsics.f(rwvVar, rwvVar2)) {
            return;
        }
        sg3Var.u = rwvVar2;
        gt3Var.c1();
        cn3.a0(sg3Var);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) fp9.c(this.c)) + ", brush=" + this.d + ", shape=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
