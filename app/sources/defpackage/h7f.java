package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h7f {
    public final k7f a;
    public final to5 b;
    public final String c;
    public final vie d;
    public final long e;
    public final boolean f;

    public h7f(k7f k7fVar, to5 to5Var, String str, vie vieVar, long j, boolean z) {
        to5Var.getClass();
        str.getClass();
        this.a = k7fVar;
        this.b = to5Var;
        this.c = str;
        this.d = vieVar;
        this.e = j;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h7f)) {
            return false;
        }
        h7f h7fVar = (h7f) obj;
        return Intrinsics.f(this.a, h7fVar.a) && this.b == h7fVar.b && Intrinsics.f(this.c, h7fVar.c) && this.d.equals(h7fVar.d) && this.e == h7fVar.e && this.f == h7fVar.f;
    }

    public final int hashCode() {
        k7f k7fVar = this.a;
        return Boolean.hashCode(this.f) + u.b(jwo.a(this.d, fbu.a((this.b.hashCode() + ((k7fVar == null ? 0 : Long.hashCode(k7fVar.a)) * 31)) * 31, 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        return "GroundReportSheetState(sourceRemoteId=" + this.a + ", type=" + this.b + ", title=" + this.c + ", coordinate=" + this.d + ", timestampMillis=" + this.e + ", isOwnReport=" + this.f + ")";
    }
}
