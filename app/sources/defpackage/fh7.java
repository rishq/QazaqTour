package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fh7 {
    public static final fh7 e = new fh7(isg.H(new umq[0]), null, null);
    public final tfg a;
    public final ulq b;
    public final lqq c;
    public final umq d;

    public fh7(tfg tfgVar, ulq ulqVar, lqq lqqVar) {
        this.a = tfgVar;
        this.b = ulqVar;
        this.c = lqqVar;
        for (Object obj : tfgVar.b) {
            if (ulq.a(((umq) obj).a, this.b)) {
                this.d = (umq) obj;
            }
        }
        obj = null;
        this.d = (umq) obj;
    }

    public static fh7 a(fh7 fh7Var, tfg tfgVar, ulq ulqVar, lqq lqqVar, int i) {
        if ((i & 1) != 0) {
            tfgVar = fh7Var.a;
        }
        if ((i & 2) != 0) {
            ulqVar = fh7Var.b;
        }
        if ((i & 4) != 0) {
            lqqVar = fh7Var.c;
        }
        fh7Var.getClass();
        return new fh7(tfgVar, ulqVar, lqqVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh7)) {
            return false;
        }
        fh7 fh7Var = (fh7) obj;
        return this.a.equals(fh7Var.a) && Intrinsics.f(this.b, fh7Var.b) && this.c == fh7Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        ulq ulqVar = this.b;
        int iHashCode2 = (iHashCode + (ulqVar == null ? 0 : Long.hashCode(ulqVar.a))) * 31;
        lqq lqqVar = this.c;
        return iHashCode2 + (lqqVar != null ? lqqVar.hashCode() : 0);
    }

    public final String toString() {
        return "CustomRouteEditorPoisViewState(pois=" + this.a + ", selectedPoiId=" + this.b + ", prioritizedPoiType=" + this.c + ")";
    }
}
