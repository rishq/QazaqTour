package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nqk implements oqk {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final wh20 e;

    public nqk(String str, String str2, String str3, long j, wh20 wh20Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        wh20Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = wh20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nqk)) {
            return false;
        }
        nqk nqkVar = (nqk) obj;
        return Intrinsics.f(this.a, nqkVar.a) && Intrinsics.f(this.b, nqkVar.b) && Intrinsics.f(this.c, nqkVar.c) && this.d == nqkVar.d && Intrinsics.f(this.e, nqkVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + u.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Video(uri=", this.a, ", clientUid=", this.b, ", copiedTo=");
        sh5.t(this.d, this.c, ", copiedBytes=", sbW);
        sbW.append(", metadata=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
