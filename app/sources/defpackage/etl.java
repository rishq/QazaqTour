package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class etl extends oul {
    public static final dtl Companion = new dtl();
    public static final xvh[] l = {myh.a(f2i.PUBLICATION, new prl(HttpConstants.CR)), null, null, null, null, null, null, null, null, null};
    public final tcs b;
    public final boolean c;
    public final String d;
    public final Long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final String k;

    public /* synthetic */ etl(int i, tcs tcsVar, boolean z, String str, Long l2, boolean z2, boolean z3, boolean z4, boolean z5, String str2, String str3) {
        if (1023 != (i & 1023)) {
            waj.j0(i, 1023, ctl.a.getDescriptor());
            throw null;
        }
        this.b = tcsVar;
        this.c = z;
        this.d = str;
        this.e = l2;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = str2;
        this.k = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof etl)) {
            return false;
        }
        etl etlVar = (etl) obj;
        return Intrinsics.f(this.b, etlVar.b) && this.c == etlVar.c && Intrinsics.f(this.d, etlVar.d) && Intrinsics.f(this.e, etlVar.e) && this.f == etlVar.f && this.g == etlVar.g && this.h == etlVar.h && this.i == etlVar.i && Intrinsics.f(this.j, etlVar.j) && Intrinsics.f(this.k, etlVar.k);
    }

    public final int hashCode() {
        int iB = jg3.b(this.b.hashCode() * 31, 31, this.c);
        String str = this.d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.e;
        int iB2 = jg3.b(jg3.b(jg3.b(jg3.b((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        String str2 = this.j;
        int iHashCode2 = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordingDetail(identifier=");
        sb.append(this.b);
        sb.append(", isFreshRecording=");
        sb.append(this.c);
        sb.append(", newRecordingName=");
        sb.append(this.d);
        sb.append(", loadedTrailId=");
        sb.append(this.e);
        sb.append(", shouldSkipReviewFlow=");
        cy3.r(", showReviewEdit=", ", isDeepLink=", sb, this.f, this.g);
        cy3.r(", showMemory=", ", tagalongInvitationHash=", sb, this.h, this.i);
        return rr4.r(sb, this.j, ", mapSlug=", this.k, ")");
    }

    public etl(tcs tcsVar, boolean z, boolean z2, boolean z3, String str, String str2) {
        this.b = tcsVar;
        this.c = false;
        this.d = null;
        this.e = null;
        this.f = false;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = str;
        this.k = str2;
    }
}
