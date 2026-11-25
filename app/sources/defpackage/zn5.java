package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zn5 implements ao5 {
    public final yn5 a;
    public final tfg b;
    public final String c;
    public final i1r d;

    public zn5(yn5 yn5Var, tfg tfgVar, String str, i1r i1rVar) {
        yn5Var.getClass();
        tfgVar.getClass();
        i1rVar.getClass();
        this.a = yn5Var;
        this.b = tfgVar;
        this.c = str;
        this.d = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn5)) {
            return false;
        }
        zn5 zn5Var = (zn5) obj;
        return Intrinsics.f(this.a, zn5Var.a) && Intrinsics.f(this.b, zn5Var.b) && Intrinsics.f(this.c, zn5Var.c) && this.d == zn5Var.d;
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b.b);
        String str = this.c;
        return this.d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "Unentitled(overview=" + this.a + ", cards=" + this.b + ", mapStaticUrl=" + this.c + ", premiumBadge=" + this.d + ")";
    }
}
