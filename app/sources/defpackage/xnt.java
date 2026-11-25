package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xnt {
    public static final a Companion = new a(null);
    private static final String REVIEW_RATING_REASON_TABLE_NAME = "ReviewRatingReason";
    private final long id;
    private final String ratingReasonUid;
    private final long reviewLocalId;

    public xnt(long j, long j2, String str) {
        str.getClass();
        this.id = j;
        this.reviewLocalId = j2;
        this.ratingReasonUid = str;
    }

    public static /* synthetic */ xnt copy$default(xnt xntVar, long j, long j2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = xntVar.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = xntVar.reviewLocalId;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = xntVar.ratingReasonUid;
        }
        return xntVar.copy(j3, j4, str);
    }

    public static final String getREVIEW_RATING_REASON_TABLE_NAME() {
        return Companion.getREVIEW_RATING_REASON_TABLE_NAME();
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.reviewLocalId;
    }

    public final String component3() {
        return this.ratingReasonUid;
    }

    public final xnt copy(long j, long j2, String str) {
        str.getClass();
        return new xnt(j, j2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xnt)) {
            return false;
        }
        xnt xntVar = (xnt) obj;
        return this.id == xntVar.id && this.reviewLocalId == xntVar.reviewLocalId && Intrinsics.f(this.ratingReasonUid, xntVar.ratingReasonUid);
    }

    public final long getId() {
        return this.id;
    }

    public final String getRatingReasonUid() {
        return this.ratingReasonUid;
    }

    public final long getReviewLocalId() {
        return this.reviewLocalId;
    }

    public int hashCode() {
        return this.ratingReasonUid.hashCode() + u.b(Long.hashCode(this.id) * 31, 31, this.reviewLocalId);
    }

    public String toString() {
        long j = this.id;
        long j2 = this.reviewLocalId;
        String str = this.ratingReasonUid;
        StringBuilder sbP = fbu.p(j, "ReviewRatingReason(id=", ", reviewLocalId=");
        jg3.j(j2, ", ratingReasonUid=", str, sbP);
        sbP.append(")");
        return sbP.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getRATING_REASON_UID() {
            return "ratingReasonUid";
        }

        public final String getREVIEW_LOCAL_ID() {
            return "reviewLocalId";
        }

        public final String getREVIEW_RATING_REASON_TABLE_NAME() {
            return xnt.REVIEW_RATING_REASON_TABLE_NAME;
        }

        private a() {
        }

        public static /* synthetic */ void getREVIEW_RATING_REASON_TABLE_NAME$annotations() {
        }
    }
}
