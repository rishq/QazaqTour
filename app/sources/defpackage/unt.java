package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class unt {
    public static final a Companion = new a(null);
    private static final String REVIEW_PARKING_CONDITION_TABLE_NAME = "ReviewParkingCondition";
    private final long id;
    private final String parkingConditionUid;
    private final long reviewLocalId;

    public unt(long j, long j2, String str) {
        str.getClass();
        this.id = j;
        this.reviewLocalId = j2;
        this.parkingConditionUid = str;
    }

    public static /* synthetic */ unt copy$default(unt untVar, long j, long j2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = untVar.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = untVar.reviewLocalId;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = untVar.parkingConditionUid;
        }
        return untVar.copy(j3, j4, str);
    }

    public static final String getREVIEW_PARKING_CONDITION_TABLE_NAME() {
        return Companion.getREVIEW_PARKING_CONDITION_TABLE_NAME();
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.reviewLocalId;
    }

    public final String component3() {
        return this.parkingConditionUid;
    }

    public final unt copy(long j, long j2, String str) {
        str.getClass();
        return new unt(j, j2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof unt)) {
            return false;
        }
        unt untVar = (unt) obj;
        return this.id == untVar.id && this.reviewLocalId == untVar.reviewLocalId && Intrinsics.f(this.parkingConditionUid, untVar.parkingConditionUid);
    }

    public final long getId() {
        return this.id;
    }

    public final String getParkingConditionUid() {
        return this.parkingConditionUid;
    }

    public final long getReviewLocalId() {
        return this.reviewLocalId;
    }

    public int hashCode() {
        return this.parkingConditionUid.hashCode() + u.b(Long.hashCode(this.id) * 31, 31, this.reviewLocalId);
    }

    public String toString() {
        long j = this.id;
        long j2 = this.reviewLocalId;
        String str = this.parkingConditionUid;
        StringBuilder sbP = fbu.p(j, "ReviewParkingCondition(id=", ", reviewLocalId=");
        jg3.j(j2, ", parkingConditionUid=", str, sbP);
        sbP.append(")");
        return sbP.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getRATING_REASON_UID() {
            return "parkingConditionUid";
        }

        public final String getREVIEW_LOCAL_ID() {
            return "reviewLocalId";
        }

        public final String getREVIEW_PARKING_CONDITION_TABLE_NAME() {
            return unt.REVIEW_PARKING_CONDITION_TABLE_NAME;
        }

        private a() {
        }

        public static /* synthetic */ void getREVIEW_PARKING_CONDITION_TABLE_NAME$annotations() {
        }
    }
}
