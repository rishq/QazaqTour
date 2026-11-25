package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qq4 {
    public final String a;
    public final float b;
    public final x1a c;
    public final cpy d;
    public final cpy e;
    public final uoy f;

    public qq4(String str, float f, x1a x1aVar, cpy cpyVar, cpy cpyVar2, uoy uoyVar) {
        str.getClass();
        x1aVar.getClass();
        this.a = str;
        this.b = f;
        this.c = x1aVar;
        this.d = cpyVar;
        this.e = cpyVar2;
        this.f = uoyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq4)) {
            return false;
        }
        qq4 qq4Var = (qq4) obj;
        return Intrinsics.f(this.a, qq4Var.a) && Float.compare(this.b, qq4Var.b) == 0 && this.c == qq4Var.c && this.d.equals(qq4Var.d) && this.e.equals(qq4Var.e) && this.f.equals(qq4Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + rr4.b(this.e, rr4.b(this.d, (this.c.hashCode() + h18.b(this.a.hashCode() * 31, this.b, 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "ClimbPillViewState(climbId=" + pq4.a(this.a) + ", progress=" + this.b + ", difficulty=" + this.c + ", distanceRemaining=" + this.d + ", gainRemaining=" + this.e + ", label=" + this.f + ")";
    }
}
