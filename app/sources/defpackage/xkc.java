package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0010\u0010 \u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b\"\u0010#Jr\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0015J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b5\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\f\u00108\u001a\u0004\b9\u0010\u001eR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b:\u0010\u0015R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\b<\u0010!R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010=\u001a\u0004\b>\u0010#¨\u0006?"}, d2 = {"Lxkc;", "Lblc;", "", "itemID", "Lolc;", "reactionSummary", "Lae3;", "commentSummary", "timestampMessage", "Lwq10;", "user", "Luz5;", "connection", "description", "Lfet;", "review", "Lnoc;", "trail", "<init>", "(Ljava/lang/String;Lolc;Lae3;Ljava/lang/String;Lwq10;Luz5;Ljava/lang/String;Lfet;Lnoc;)V", "component1", "()Ljava/lang/String;", "component2", "()Lolc;", "component3", "()Lae3;", "component4", "component5", "()Lwq10;", "component6", "()Luz5;", "component7", "component8", "()Lfet;", "component9", "()Lnoc;", "copy", "(Ljava/lang/String;Lolc;Lae3;Ljava/lang/String;Lwq10;Luz5;Ljava/lang/String;Lfet;Lnoc;)Lxkc;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItemID", "Lolc;", "getReactionSummary", "Lae3;", "getCommentSummary", "getTimestampMessage", "Lwq10;", "getUser", "Luz5;", "getConnection", "getDescription", "Lfet;", "getReview", "Lnoc;", "getTrail", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class xkc implements blc {
    public static final int $stable = 8;
    private final ae3 commentSummary;

    @SerializedName("connection")
    private final uz5 connection;
    private final String description;
    private final String itemID;
    private final olc reactionSummary;
    private final fet review;
    private final String timestampMessage;
    private final noc trail;
    private final wq10 user;

    public xkc(String str, olc olcVar, ae3 ae3Var, String str2, wq10 wq10Var, uz5 uz5Var, String str3, fet fetVar, noc nocVar) {
        str.getClass();
        wq10Var.getClass();
        str3.getClass();
        fetVar.getClass();
        nocVar.getClass();
        this.itemID = str;
        this.reactionSummary = olcVar;
        this.commentSummary = ae3Var;
        this.timestampMessage = str2;
        this.user = wq10Var;
        this.connection = uz5Var;
        this.description = str3;
        this.review = fetVar;
        this.trail = nocVar;
    }

    public static /* synthetic */ xkc copy$default(xkc xkcVar, String str, olc olcVar, ae3 ae3Var, String str2, wq10 wq10Var, uz5 uz5Var, String str3, fet fetVar, noc nocVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xkcVar.itemID;
        }
        if ((i & 2) != 0) {
            olcVar = xkcVar.reactionSummary;
        }
        if ((i & 4) != 0) {
            ae3Var = xkcVar.commentSummary;
        }
        if ((i & 8) != 0) {
            str2 = xkcVar.timestampMessage;
        }
        if ((i & 16) != 0) {
            wq10Var = xkcVar.user;
        }
        if ((i & 32) != 0) {
            uz5Var = xkcVar.connection;
        }
        if ((i & 64) != 0) {
            str3 = xkcVar.description;
        }
        if ((i & 128) != 0) {
            fetVar = xkcVar.review;
        }
        if ((i & 256) != 0) {
            nocVar = xkcVar.trail;
        }
        fet fetVar2 = fetVar;
        noc nocVar2 = nocVar;
        uz5 uz5Var2 = uz5Var;
        String str4 = str3;
        wq10 wq10Var2 = wq10Var;
        ae3 ae3Var2 = ae3Var;
        return xkcVar.copy(str, olcVar, ae3Var2, str2, wq10Var2, uz5Var2, str4, fetVar2, nocVar2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemID() {
        return this.itemID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final olc getReactionSummary() {
        return this.reactionSummary;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ae3 getCommentSummary() {
        return this.commentSummary;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimestampMessage() {
        return this.timestampMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final wq10 getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final uz5 getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final fet getReview() {
        return this.review;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final noc getTrail() {
        return this.trail;
    }

    public final xkc copy(String itemID, olc reactionSummary, ae3 commentSummary, String timestampMessage, wq10 user, uz5 connection, String description, fet review, noc trail) {
        itemID.getClass();
        user.getClass();
        description.getClass();
        review.getClass();
        trail.getClass();
        return new xkc(itemID, reactionSummary, commentSummary, timestampMessage, user, connection, description, review, trail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof xkc)) {
            return false;
        }
        xkc xkcVar = (xkc) other;
        return Intrinsics.f(this.itemID, xkcVar.itemID) && Intrinsics.f(this.reactionSummary, xkcVar.reactionSummary) && Intrinsics.f(this.commentSummary, xkcVar.commentSummary) && Intrinsics.f(this.timestampMessage, xkcVar.timestampMessage) && Intrinsics.f(this.user, xkcVar.user) && Intrinsics.f(this.connection, xkcVar.connection) && Intrinsics.f(this.description, xkcVar.description) && Intrinsics.f(this.review, xkcVar.review) && Intrinsics.f(this.trail, xkcVar.trail);
    }

    @Override // defpackage.blc
    public ae3 getCommentSummary() {
        return this.commentSummary;
    }

    @Override // defpackage.blc
    public uz5 getConnection() {
        return this.connection;
    }

    public final String getDescription() {
        return this.description;
    }

    @Override // defpackage.blc
    public String getItemID() {
        return this.itemID;
    }

    @Override // defpackage.blc
    public olc getReactionSummary() {
        return this.reactionSummary;
    }

    public final fet getReview() {
        return this.review;
    }

    public final String getTimestampMessage() {
        return this.timestampMessage;
    }

    public final noc getTrail() {
        return this.trail;
    }

    @Override // defpackage.blc
    public wq10 getUser() {
        return this.user;
    }

    public int hashCode() {
        int iHashCode = this.itemID.hashCode() * 31;
        olc olcVar = this.reactionSummary;
        int iHashCode2 = (iHashCode + (olcVar == null ? 0 : olcVar.hashCode())) * 31;
        ae3 ae3Var = this.commentSummary;
        int iHashCode3 = (iHashCode2 + (ae3Var == null ? 0 : ae3Var.hashCode())) * 31;
        String str = this.timestampMessage;
        return this.trail.hashCode() + ((this.review.hashCode() + fbu.a((((this.user.hashCode() + ((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31)) * 31) + (this.connection != null ? this.connection.hashCode() : 0)) * 31, 31, this.description)) * 31);
    }

    public String toString() {
        return "ReviewCreated(itemID=" + this.itemID + ", reactionSummary=" + this.reactionSummary + ", commentSummary=" + this.commentSummary + ", timestampMessage=" + this.timestampMessage + ", user=" + this.user + ", connection=" + this.connection + ", description=" + this.description + ", review=" + this.review + ", trail=" + this.trail + ")";
    }
}
