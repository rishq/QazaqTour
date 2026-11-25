package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ni10 implements ui10 {
    public static final mi10 Companion = new mi10();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final boolean f;

    public /* synthetic */ ni10(int i, int i2, String str, String str2, String str3, String str4, boolean z) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, li10.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i2;
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni10)) {
            return false;
        }
        ni10 ni10Var = (ni10) obj;
        return Intrinsics.f(this.a, ni10Var.a) && Intrinsics.f(this.b, ni10Var.b) && Intrinsics.f(this.c, ni10Var.c) && Intrinsics.f(this.d, ni10Var.d) && this.e == ni10Var.e && this.f == ni10Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + d6e.a(this.e, fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CrossPlatform(title=", this.a, ", message=", this.b, ", primaryCta=");
        rr4.B(sbW, this.c, ", secondaryCta=", this.d, ", primaryCtaDestinationUrlRes=");
        sbW.append(this.e);
        sbW.append(", forceExternal=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }

    public ni10(int i, String str, String str2, String str3, String str4, boolean z) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = z;
    }
}
