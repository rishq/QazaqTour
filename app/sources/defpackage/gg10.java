package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gg10 implements s63 {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public gg10(int i, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gg10)) {
            return false;
        }
        gg10 gg10Var = (gg10) obj;
        return this.a == gg10Var.a && this.b == gg10Var.b && this.c == gg10Var.c && this.d == gg10Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        return rr4.m(", needsDeferredSync=", ")", d6e.s(this.a, this.b, "UpgradeWelcomeState(welcomeStringRes=", ", welcomeAnimationLottieRes=", ", hasShownIntroAnimation="), this.c, this.d);
    }
}
