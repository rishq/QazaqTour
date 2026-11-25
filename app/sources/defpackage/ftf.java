package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ftf implements dtf {
    public final yhz a;
    public final String b;
    public final wu9 c;

    public ftf(yhz yhzVar, String str, wu9 wu9Var) {
        str.getClass();
        this.a = yhzVar;
        this.b = str;
        this.c = wu9Var;
    }

    @Override // defpackage.dtf
    public final wu9 a() {
        return this.c;
    }

    @Override // defpackage.dtf
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ftf)) {
            return false;
        }
        ftf ftfVar = (ftf) obj;
        return this.a.equals(ftfVar.a) && Intrinsics.f(this.b, ftfVar.b) && Intrinsics.f(this.c, ftfVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        wu9 wu9Var = this.c;
        return iA + (wu9Var == null ? 0 : Long.hashCode(wu9Var.b));
    }

    public final String toString() {
        return "Trail(detailCard=" + this.a + ", headerImageUrl=" + this.b + ", estimatedDuration=" + this.c + ")";
    }
}
