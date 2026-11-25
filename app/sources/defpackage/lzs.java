package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lzs {
    public final long a;
    public final String b;
    public final long c;

    public lzs(long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lzs)) {
            return false;
        }
        lzs lzsVar = (lzs) obj;
        return this.a == lzsVar.a && Intrinsics.f(this.b, lzsVar.b) && this.c == lzsVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return hza.c(this.c, ", lastUpdatedMillis=", ")", rr4.s(this.a, "RemoteKey(id=", ", nextPage=", this.b));
    }
}
