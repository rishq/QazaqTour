package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hh20 {
    public final long a;
    public final String b;
    public final String c;

    public hh20(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hh20) {
            hh20 hh20Var = (hh20) obj;
            if (this.a == hh20Var.a && Intrinsics.f(this.b, hh20Var.b) && Intrinsics.f(this.c, hh20Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "VideoId(value=", ")");
        return u.p(rr4.w("VideoDirectUpload(videoId=", strJ, ", uploadUrl=", this.b, ", key="), vi20.a(this.c), ")");
    }
}
