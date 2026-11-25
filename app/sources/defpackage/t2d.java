package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t2d {
    public static final t2d i;
    public final boolean a;
    public final nev b;
    public final tfg c;
    public final x8g d;
    public final cpy e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    static {
        tfg tfgVarH = isg.H(new vpm[0]);
        mx8 mx8Var = mx8.a;
        i = new t2d(false, null, tfgVarH, fx8.j, new apy("Hiking"), false, false, false);
    }

    public t2d(boolean z, nev nevVar, tfg tfgVar, x8g x8gVar, cpy cpyVar, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = nevVar;
        this.c = tfgVar;
        this.d = x8gVar;
        this.e = cpyVar;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    public static t2d a(t2d t2dVar, boolean z, nev nevVar, w8g w8gVar, apy apyVar, int i2) {
        if ((i2 & 1) != 0) {
            z = t2dVar.a;
        }
        boolean z2 = z;
        if ((i2 & 2) != 0) {
            nevVar = t2dVar.b;
        }
        nev nevVar2 = nevVar;
        tfg tfgVar = t2dVar.c;
        x8g x8gVar = w8gVar;
        if ((i2 & 8) != 0) {
            x8gVar = t2dVar.d;
        }
        x8g x8gVar2 = x8gVar;
        cpy cpyVar = apyVar;
        if ((i2 & 16) != 0) {
            cpyVar = t2dVar.e;
        }
        boolean z3 = t2dVar.f;
        boolean z4 = t2dVar.g;
        boolean z5 = t2dVar.h;
        t2dVar.getClass();
        return new t2d(z2, nevVar2, tfgVar, x8gVar2, cpyVar, z3, z4, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2d)) {
            return false;
        }
        t2d t2dVar = (t2d) obj;
        return this.a == t2dVar.a && Intrinsics.f(this.b, t2dVar.b) && this.c.equals(t2dVar.c) && this.d.equals(t2dVar.d) && this.e.equals(t2dVar.e) && this.f == t2dVar.f && this.g == t2dVar.g && this.h == t2dVar.h;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        nev nevVar = this.b;
        return Boolean.hashCode(this.h) + jg3.b(jg3.b(rr4.b(this.e, (this.d.hashCode() + fbu.b((iHashCode + (nevVar == null ? 0 : nevVar.hashCode())) * 31, 31, this.c.b)) * 31, 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FinishConfirmationViewState(isShowingActivitySelector=");
        sb.append(this.a);
        sb.append(", selectedActivityViewState=");
        sb.append(this.b);
        sb.append(", stats=");
        sb.append(this.c);
        sb.append(", activityIcon=");
        sb.append(this.d);
        sb.append(", activityName=");
        sb.append(this.e);
        sb.append(", shouldPromptPostNavigate=");
        sb.append(this.f);
        sb.append(", isShowingPostNavPrompt=");
        return rr4.m(", offlineUxThisSession=", ")", sb, this.g, this.h);
    }
}
