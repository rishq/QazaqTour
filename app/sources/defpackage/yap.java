package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yap {
    public final uih a;
    public final xty b;
    public final Integer c;
    public final boolean d;

    public yap(uih uihVar, xty xtyVar, Integer num, boolean z) {
        this.a = uihVar;
        this.b = xtyVar;
        this.c = num;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yap)) {
            return false;
        }
        yap yapVar = (yap) obj;
        return Intrinsics.f(this.a, yapVar.a) && Intrinsics.f(this.b, yapVar.b) && Intrinsics.f(this.c, yapVar.c) && this.d == yapVar.d;
    }

    public final int hashCode() {
        int iHashCode;
        uih uihVar = this.a;
        int iHashCode2 = (uihVar == null ? 0 : Double.hashCode(uihVar.a)) * 31;
        xty xtyVar = this.b;
        if (xtyVar == null) {
            iHashCode = 0;
        } else {
            long j = xtyVar.a;
            vu9 vu9Var = wu9.c;
            iHashCode = Long.hashCode(j);
        }
        int i = (iHashCode2 + iHashCode) * 31;
        Integer num = this.c;
        return Boolean.hashCode(this.d) + ((i + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ParkDownloadInfo(downloadKilobytesEstimatedByServer=" + this.a + ", boundaryLastUpdatedTimestamp=" + this.b + ", downloadTrailsCount=" + this.c + ", shouldReportDownloadSize=" + this.d + ")";
    }
}
