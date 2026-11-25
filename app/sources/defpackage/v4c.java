package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class v4c {
    public static final u4c Companion = new u4c();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ v4c(String str, int i, String str2, String str3) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, t4c.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v4c)) {
            return false;
        }
        v4c v4cVar = (v4c) obj;
        return Intrinsics.f(this.a, v4cVar.a) && Intrinsics.f(this.b, v4cVar.b) && Intrinsics.f(this.c, v4cVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("ExportsApiResponse(filename=", this.a, ", contentType=", this.b, ", content="), this.c, ")");
    }
}
