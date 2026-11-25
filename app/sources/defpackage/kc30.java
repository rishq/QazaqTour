package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kc30 implements lc30 {
    public final apy a;
    public final apy b;
    public final apy c;
    public final tc30 d;
    public final tc30 e;
    public final ufx f;
    public final tc30 g;

    public kc30(apy apyVar, apy apyVar2, apy apyVar3, tc30 tc30Var, tc30 tc30Var2, ufx ufxVar, tc30 tc30Var3) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = apyVar3;
        this.d = tc30Var;
        this.e = tc30Var2;
        this.f = ufxVar;
        this.g = tc30Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kc30)) {
            return false;
        }
        kc30 kc30Var = (kc30) obj;
        return this.a.equals(kc30Var.a) && this.b.equals(kc30Var.b) && this.c.equals(kc30Var.c) && this.d.equals(kc30Var.d) && this.e.equals(kc30Var.e) && this.f.equals(kc30Var.f) && Intrinsics.f(this.g, kc30Var.g);
    }

    public final int hashCode() {
        int iC = h18.c(this.f, (this.e.hashCode() + ((this.d.hashCode() + cy3.b(cy3.b(this.a.a.hashCode() * 31, 31, this.b.a), 31, this.c.a)) * 31)) * 31, 31);
        tc30 tc30Var = this.g;
        return iC + (tc30Var == null ? 0 : tc30Var.hashCode());
    }

    public final String toString() {
        return "Ready(title=" + this.a + ", subtitle=" + this.b + ", cta=" + this.c + ", badgeImageLight=" + this.d + ", badgeImageDark=" + this.e + ", backgroundColor=" + this.f + ", backgroundImage=" + this.g + ")";
    }
}
