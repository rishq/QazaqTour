package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p900 {
    public final x8g a;
    public final e9g b;
    public final cpy c;
    public final cpy d;
    public final ba00 e;
    public final boolean f;

    public p900(x8g x8gVar, e9g e9gVar, cpy cpyVar, cpy cpyVar2, ba00 ba00Var, boolean z) {
        this.a = x8gVar;
        this.b = e9gVar;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = ba00Var;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p900)) {
            return false;
        }
        p900 p900Var = (p900) obj;
        return Intrinsics.f(this.a, p900Var.a) && Intrinsics.f(this.b, p900Var.b) && Intrinsics.f(this.c, p900Var.c) && Intrinsics.f(this.d, p900Var.d) && Intrinsics.f(this.e, p900Var.e) && this.f == p900Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + rr4.b(this.d, rr4.b(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailHighlightItemViewState(icon=");
        sb.append(this.a);
        sb.append(", iconStyle=");
        sb.append(this.b);
        sb.append(", title=");
        sh5.w(sb, this.c, ", subtitle=", this.d, ", clickAction=");
        sb.append(this.e);
        sb.append(", hasIconBackground=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
