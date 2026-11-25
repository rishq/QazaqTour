package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vh30 {
    public final long a;
    public final hi30 b;
    public final String c;
    public final Integer d;

    public vh30(long j, hi30 hi30Var, String str, Integer num, int i) {
        str = (i & 4) != 0 ? null : str;
        num = (i & 8) != 0 ? null : num;
        hi30Var.getClass();
        this.a = j;
        this.b = hi30Var;
        this.c = str;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh30)) {
            return false;
        }
        vh30 vh30Var = (vh30) obj;
        return this.a == vh30Var.a && this.b == vh30Var.b && Intrinsics.f(this.c, vh30Var.c) && Intrinsics.f(this.d, vh30Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "EventDigest(timestamp=" + this.a + ", type=" + this.b + ", name=" + this.c + ", surveyId=" + this.d + ")";
    }
}
