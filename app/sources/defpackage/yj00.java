package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yj00 {
    public final t3w a;
    public final tfg b;
    public final cpy c;
    public final i99 d;

    public yj00(t3w t3wVar, tfg tfgVar, cpy cpyVar, i99 i99Var) {
        this.a = t3wVar;
        this.b = tfgVar;
        this.c = cpyVar;
        this.d = i99Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yj00)) {
            return false;
        }
        yj00 yj00Var = (yj00) obj;
        return this.a.equals(yj00Var.a) && this.b.equals(yj00Var.b) && this.c.equals(yj00Var.c) && Intrinsics.f(this.d, yj00Var.d);
    }

    public final int hashCode() {
        int iB = rr4.b(this.c, fbu.b(this.a.hashCode() * 31, 31, this.b.b), 31);
        i99 i99Var = this.d;
        return iB + (i99Var == null ? 0 : i99Var.hashCode());
    }

    public final String toString() {
        return "TrailShareCarouselItemViewState(asset=" + this.a + ", destinations=" + this.b + ", headerSubtitle=" + this.c + ", stats=" + this.d + ")";
    }
}
