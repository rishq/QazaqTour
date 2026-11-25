package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dot {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public dot(String str, String str2, String str3, String str4, long j) {
        d6e.z(str, str2, str3, str4);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dot)) {
            return false;
        }
        dot dotVar = (dot) obj;
        return this.a == dotVar.a && Intrinsics.f(this.b, dotVar.b) && Intrinsics.f(this.c, dotVar.c) && Intrinsics.f(this.d, dotVar.d) && Intrinsics.f(this.e, dotVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ReviewReply(id=", ", comment=", this.b);
        rr4.B(sbS, ", commentLang=", this.c, ", commentOriginal=", this.d);
        return u.q(sbS, ", created=", this.e, ")");
    }
}
