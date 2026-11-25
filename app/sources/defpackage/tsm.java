package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tsm extends ul2 {
    public final mcs a;
    public final String b;
    public final long c;
    public final boolean d;

    public tsm(mcs mcsVar, String str, long j, boolean z) {
        this.a = mcsVar;
        this.b = str;
        this.c = j;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tsm)) {
            return false;
        }
        tsm tsmVar = (tsm) obj;
        return this.a.equals(tsmVar.a) && Intrinsics.f(this.b, tsmVar.b) && this.c == tsmVar.c && this.d == tsmVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.d) + u.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        return "OnLaunchRecordingDetailEvent(identifier=" + this.a + ", name=" + this.b + ", loadedTrailRemoteId=" + this.c + ", skipReviewFlow=" + this.d + ")";
    }
}
