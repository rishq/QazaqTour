package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ag7 {
    public static final ag7 f;
    public final cpy a;
    public final String b;
    public final pau c;
    public final tfg d;
    public final x8g e;

    static {
        apy apyVar = new apy("");
        pau pauVar = pau.Hike;
        tfg tfgVarH = isg.H(new uj7[0]);
        mx8 mx8Var = mx8.a;
        f = new ag7(apyVar, null, pauVar, tfgVarH, fx8.j);
    }

    public ag7(cpy cpyVar, String str, pau pauVar, tfg tfgVar, x8g x8gVar) {
        pauVar.getClass();
        x8gVar.getClass();
        this.a = cpyVar;
        this.b = str;
        this.c = pauVar;
        this.d = tfgVar;
        this.e = x8gVar;
    }

    public static ag7 a(ag7 ag7Var, apy apyVar, String str, pau pauVar, tfg tfgVar, x8g x8gVar, int i) {
        cpy cpyVar = apyVar;
        if ((i & 1) != 0) {
            cpyVar = ag7Var.a;
        }
        cpy cpyVar2 = cpyVar;
        if ((i & 2) != 0) {
            str = ag7Var.b;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            pauVar = ag7Var.c;
        }
        pau pauVar2 = pauVar;
        if ((i & 8) != 0) {
            tfgVar = ag7Var.d;
        }
        tfg tfgVar2 = tfgVar;
        if ((i & 16) != 0) {
            x8gVar = ag7Var.e;
        }
        x8g x8gVar2 = x8gVar;
        ag7Var.getClass();
        pauVar2.getClass();
        tfgVar2.getClass();
        x8gVar2.getClass();
        return new ag7(cpyVar2, str2, pauVar2, tfgVar2, x8gVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag7)) {
            return false;
        }
        ag7 ag7Var = (ag7) obj;
        return this.a.equals(ag7Var.a) && Intrinsics.f(this.b, ag7Var.b) && this.c == ag7Var.c && this.d.equals(ag7Var.d) && Intrinsics.f(this.e, ag7Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.e.hashCode() + fbu.b((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.d.b);
    }

    public final String toString() {
        return "CustomRouteEditorHeaderViewState(routeNameLabel=" + this.a + ", routeDescriptionLabel=" + this.b + ", routingMode=" + this.c + ", stats=" + this.d + ", activityIconSource=" + this.e + ")";
    }
}
