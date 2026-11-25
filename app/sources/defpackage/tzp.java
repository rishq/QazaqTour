package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class tzp {
    public static final szp Companion = new szp();
    public final long a;
    public final String b;
    public final long c;

    public /* synthetic */ tzp(int i, long j, long j2, String str) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, rzp.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tzp)) {
            return false;
        }
        tzp tzpVar = (tzp) obj;
        return this.a == tzpVar.a && Intrinsics.f(this.b, tzpVar.b) && this.c == tzpVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return hza.c(this.c, ", addedFromTrailId=", ")", rr4.s(this.a, "PermitNotificationRequestApiModel(permitId=", ", tripDate=", this.b));
    }

    public tzp(long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
    }
}
