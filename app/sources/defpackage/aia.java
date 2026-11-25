package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class aia {
    public static final zha Companion = new zha();
    public final long a;
    public final String b;
    public final String c;

    public /* synthetic */ aia(long j, String str, String str2, int i) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, yha.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aia)) {
            return false;
        }
        aia aiaVar = (aia) obj;
        return this.a == aiaVar.a && Intrinsics.f(this.b, aiaVar.b) && Intrinsics.f(this.c, aiaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.q(rr4.s(this.a, "Response(id=", ", uploadUrl=", this.b), ", uploadId=", this.c, ")");
    }
}
