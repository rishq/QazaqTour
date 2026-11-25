package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hra {
    public static final a Companion = new a(null);
    public static final String TableName = "ReviewDifficultyReason";
    private final String difficultyReasonUid;
    private final long id;
    private final long reviewLocalId;

    public hra(long j, long j2, String str) {
        str.getClass();
        this.id = j;
        this.reviewLocalId = j2;
        this.difficultyReasonUid = str;
    }

    public static /* synthetic */ hra copy$default(hra hraVar, long j, long j2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = hraVar.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = hraVar.reviewLocalId;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = hraVar.difficultyReasonUid;
        }
        return hraVar.copy(j3, j4, str);
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.reviewLocalId;
    }

    public final String component3() {
        return this.difficultyReasonUid;
    }

    public final hra copy(long j, long j2, String str) {
        str.getClass();
        return new hra(j, j2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hra)) {
            return false;
        }
        hra hraVar = (hra) obj;
        return this.id == hraVar.id && this.reviewLocalId == hraVar.reviewLocalId && Intrinsics.f(this.difficultyReasonUid, hraVar.difficultyReasonUid);
    }

    public final String getDifficultyReasonUid() {
        return this.difficultyReasonUid;
    }

    public final long getId() {
        return this.id;
    }

    public final long getReviewLocalId() {
        return this.reviewLocalId;
    }

    public int hashCode() {
        return this.difficultyReasonUid.hashCode() + u.b(Long.hashCode(this.id) * 31, 31, this.reviewLocalId);
    }

    public String toString() {
        long j = this.id;
        long j2 = this.reviewLocalId;
        String str = this.difficultyReasonUid;
        StringBuilder sbP = fbu.p(j, "EntityReviewDifficultyReason(id=", ", reviewLocalId=");
        jg3.j(j2, ", difficultyReasonUid=", str, sbP);
        sbP.append(")");
        return sbP.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }
}
