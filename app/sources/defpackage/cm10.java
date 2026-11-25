package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cm10 implements dm10 {
    public final boolean a;
    public final cpy b;
    public final cpy c;
    public final ufx d;
    public final ufx e;
    public final am10 f;

    /* JADX WARN: Illegal instructions before constructor call */
    public cm10(cpy cpyVar, bpy bpyVar, int i) {
        l29 l29Var = l29.d;
        if ((i & 8) != 0) {
            mx8 mx8Var = zfx.a;
        }
        mx8 mx8Var2 = zfx.a;
        this(true, cpyVar, bpyVar, l29Var, l29Var, (i & 64) != 0 ? zl10.a : yl10.a);
    }

    public static cm10 d(cm10 cm10Var, boolean z, cpy cpyVar, cpy cpyVar2, int i) {
        if ((i & 1) != 0) {
            z = cm10Var.a;
        }
        boolean z2 = z;
        if ((i & 2) != 0) {
            cpyVar = cm10Var.b;
        }
        cpy cpyVar3 = cpyVar;
        if ((i & 4) != 0) {
            cpyVar2 = cm10Var.c;
        }
        ufx ufxVar = cm10Var.d;
        ufx ufxVar2 = cm10Var.e;
        am10 am10Var = cm10Var.f;
        cpyVar3.getClass();
        ufxVar.getClass();
        ufxVar2.getClass();
        am10Var.getClass();
        return new cm10(z2, cpyVar3, cpyVar2, ufxVar, ufxVar2, am10Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cm10)) {
            return false;
        }
        cm10 cm10Var = (cm10) obj;
        return this.a == cm10Var.a && Intrinsics.f(this.b, cm10Var.b) && Intrinsics.f(this.c, cm10Var.c) && Intrinsics.f(this.d, cm10Var.d) && Intrinsics.f(this.e, cm10Var.e) && Intrinsics.f(this.f, cm10Var.f);
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, Boolean.hashCode(this.a) * 31, 31);
        cpy cpyVar = this.c;
        return this.f.hashCode() + h18.c(this.e, h18.c(this.d, (iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 961), 31);
    }

    @Override // defpackage.dm10
    public final cpy q() {
        return this.b;
    }

    @Override // defpackage.dm10
    public final boolean r() {
        return this.a;
    }

    @Override // defpackage.dm10
    public final am10 s() {
        return this.f;
    }

    public final String toString() {
        return "Sticky(isPrimaryButtonEnabled=" + this.a + ", primaryButtonText=" + this.b + ", subtitleText=" + this.c + ", subtitleTextColor=" + this.d + ", pricingText=null, pricingTextColor=" + this.e + ", buttonStyle=" + this.f + ")";
    }

    public cm10(boolean z, cpy cpyVar, cpy cpyVar2, ufx ufxVar, ufx ufxVar2, am10 am10Var) {
        ufxVar.getClass();
        am10Var.getClass();
        this.a = z;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = ufxVar;
        this.e = ufxVar2;
        this.f = am10Var;
    }
}
