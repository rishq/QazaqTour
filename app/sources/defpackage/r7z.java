package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r7z implements s7z {
    public final g800 a;
    public final tfg b;
    public final ga00 c;

    public r7z(g800 g800Var, tfg tfgVar, ga00 ga00Var) {
        this.a = g800Var;
        this.b = tfgVar;
        this.c = ga00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r7z)) {
            return false;
        }
        r7z r7zVar = (r7z) obj;
        return this.a.equals(r7zVar.a) && this.b.equals(r7zVar.b) && Intrinsics.f(this.c, r7zVar.c);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b.b);
        ga00 ga00Var = this.c;
        return iB + (ga00Var == null ? 0 : ga00Var.hashCode());
    }

    public final String toString() {
        return "Success(graph=" + this.a + ", photos=" + this.b + ", trailInfo=" + this.c + ")";
    }
}
