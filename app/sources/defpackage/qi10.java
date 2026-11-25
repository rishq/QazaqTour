package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class qi10 implements ui10 {
    public static final pi10 Companion = new pi10();
    public final String a;
    public final String b;

    public /* synthetic */ qi10(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, oi10.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi10)) {
            return false;
        }
        qi10 qi10Var = (qi10) obj;
        return Intrinsics.f(this.a, qi10Var.a) && Intrinsics.f(this.b, qi10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("General(title=", this.a, ", message=", this.b, ")");
    }

    public qi10(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }
}
