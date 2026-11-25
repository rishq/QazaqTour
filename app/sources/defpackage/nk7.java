package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nk7 {
    public static final nk7 i = new nk7(kl7.h, false, false, nur.a, qu7.c, false, false, false);
    public final kl7 a;
    public final boolean b;
    public final boolean c;
    public final our d;
    public final qu7 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public nk7(kl7 kl7Var, boolean z, boolean z2, our ourVar, qu7 qu7Var, boolean z3, boolean z4, boolean z5) {
        kl7Var.getClass();
        ourVar.getClass();
        qu7Var.getClass();
        this.a = kl7Var;
        this.b = z;
        this.c = z2;
        this.d = ourVar;
        this.e = qu7Var;
        this.f = z3;
        this.g = z4;
        this.h = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk7)) {
            return false;
        }
        nk7 nk7Var = (nk7) obj;
        return Intrinsics.f(this.a, nk7Var.a) && this.b == nk7Var.b && this.c == nk7Var.c && Intrinsics.f(this.d, nk7Var.d) && Intrinsics.f(this.e, nk7Var.e) && this.f == nk7Var.f && this.g == nk7Var.g && this.h == nk7Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + jg3.b(jg3.b(d6e.a(this.e.a, (this.d.hashCode() + jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomRouteEditorStickyContentViewState(toastViewState=");
        sb.append(this.a);
        sb.append(", isToastVisible=");
        sb.append(this.b);
        sb.append(", isCustomRouteEditorOptionsVisible=");
        sb.append(this.c);
        sb.append(", quickActionMenuCtaState=");
        sb.append(this.d);
        sb.append(", pathDrawToggleViewState=");
        sb.append(this.e);
        sb.append(", isPathDrawToggleVisible=");
        sb.append(this.f);
        sb.append(", isSmartDrawToggleVisible=");
        return rr4.m(", isSmartDrawToggleChecked=", ")", sb, this.g, this.h);
    }
}
