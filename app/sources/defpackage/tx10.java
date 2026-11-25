package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tx10 {
    public static final String TRAIL_ATTRIBUTE_ID_INDEX = "trailAttributeId";
    public static final String USER_LOCAL_ID_INDEX = "userLocalId";
    private final long id;
    private final long trailAttributeId;
    private final long userLocalId;
    public static final a Companion = new a(null);
    private static final String USER_FAVORITE_ACTIVITY_TABLE_NAME = "UserFavoriteActivity";

    public tx10(long j, long j2, long j3) {
        this.id = j;
        this.userLocalId = j2;
        this.trailAttributeId = j3;
    }

    public static /* synthetic */ tx10 copy$default(tx10 tx10Var, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = tx10Var.id;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = tx10Var.userLocalId;
        }
        long j5 = j2;
        if ((i & 4) != 0) {
            j3 = tx10Var.trailAttributeId;
        }
        return tx10Var.copy(j4, j5, j3);
    }

    public static final String getUSER_FAVORITE_ACTIVITY_TABLE_NAME() {
        return Companion.getUSER_FAVORITE_ACTIVITY_TABLE_NAME();
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.userLocalId;
    }

    public final long component3() {
        return this.trailAttributeId;
    }

    public final tx10 copy(long j, long j2, long j3) {
        return new tx10(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx10)) {
            return false;
        }
        tx10 tx10Var = (tx10) obj;
        return this.id == tx10Var.id && this.userLocalId == tx10Var.userLocalId && this.trailAttributeId == tx10Var.trailAttributeId;
    }

    public final long getId() {
        return this.id;
    }

    public final long getTrailAttributeId() {
        return this.trailAttributeId;
    }

    public final long getUserLocalId() {
        return this.userLocalId;
    }

    public int hashCode() {
        return Long.hashCode(this.trailAttributeId) + u.b(Long.hashCode(this.id) * 31, 31, this.userLocalId);
    }

    public String toString() {
        long j = this.id;
        long j2 = this.userLocalId;
        long j3 = this.trailAttributeId;
        StringBuilder sbP = fbu.p(j, "UserFavoriteActivity(id=", ", userLocalId=");
        sbP.append(j2);
        return hza.c(j3, ", trailAttributeId=", ")", sbP);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getUSER_FAVORITE_ACTIVITY_TABLE_NAME() {
            return tx10.USER_FAVORITE_ACTIVITY_TABLE_NAME;
        }

        private a() {
        }

        public static /* synthetic */ void getUSER_FAVORITE_ACTIVITY_TABLE_NAME$annotations() {
        }
    }
}
