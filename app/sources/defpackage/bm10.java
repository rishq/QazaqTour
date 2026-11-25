package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bm10 implements dm10 {
    public final boolean a;
    public final cpy b;
    public final cpy c;
    public final ufx d;
    public final am10 e;
    public final boolean f;

    public bm10(boolean z, cpy cpyVar, cpy cpyVar2, ufx ufxVar, am10 am10Var, boolean z2) {
        cpyVar.getClass();
        ufxVar.getClass();
        am10Var.getClass();
        this.a = z;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = ufxVar;
        this.e = am10Var;
        this.f = z2;
    }

    @Override // defpackage.xm10
    public final boolean e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm10)) {
            return false;
        }
        bm10 bm10Var = (bm10) obj;
        return this.a == bm10Var.a && Intrinsics.f(this.b, bm10Var.b) && Intrinsics.f(this.c, bm10Var.c) && Intrinsics.f(this.d, bm10Var.d) && Intrinsics.f(this.e, bm10Var.e) && this.f == bm10Var.f;
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, Boolean.hashCode(this.a) * 31, 31);
        cpy cpyVar = this.c;
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + h18.c(this.d, (iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31)) * 31);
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
        return this.e;
    }

    public final String toString() {
        return "Inline(isPrimaryButtonEnabled=" + this.a + ", primaryButtonText=" + this.b + ", subtitleText=" + this.c + ", subtitleTextColor=" + this.d + ", buttonStyle=" + this.e + ", useDefaultSpacer=" + this.f + ")";
    }
}
