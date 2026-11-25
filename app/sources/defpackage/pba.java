package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class pba {
    public static final oba Companion = new oba();
    public final long a;
    public final Double b;
    public final Double c;
    public final String d;

    public /* synthetic */ pba(int i, long j, Double d, Double d2, String str) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, nba.a.getDescriptor());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pba)) {
            return false;
        }
        pba pbaVar = (pba) obj;
        return this.a == pbaVar.a && Intrinsics.f(this.b, pbaVar.b) && Intrinsics.f(this.c, pbaVar.c) && Intrinsics.f(this.d, pbaVar.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "Request(videoId=" + this.a + ", latitude=" + this.b + ", longitude=" + this.c + ", recordedAt=" + this.d + ")";
    }

    public pba(long j, Double d, Double d2, String str) {
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = str;
    }
}
