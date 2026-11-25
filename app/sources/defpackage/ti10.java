package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ti10 implements ui10 {
    public static final si10 Companion = new si10();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    public /* synthetic */ ti10(int i, int i2, String str, String str2, String str3, String str4) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, ri10.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ti10)) {
            return false;
        }
        ti10 ti10Var = (ti10) obj;
        return Intrinsics.f(this.a, ti10Var.a) && Intrinsics.f(this.b, ti10Var.b) && Intrinsics.f(this.c, ti10Var.c) && Intrinsics.f(this.d, ti10Var.d) && this.e == ti10Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("UnableToUpgrade(title=", this.a, ", message=", this.b, ", primaryCta=");
        rr4.B(sbW, this.c, ", secondaryCta=", this.d, ", primaryCtaDestinationUrlRes=");
        return d6e.q(sbW, ")", this.e);
    }

    public ti10(String str, String str2, String str3, String str4) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = R.string.create_new_support_ticket_url;
    }
}
