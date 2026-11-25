package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJh\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b2\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b4\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00107\u001a\u0004\b8\u0010\u001f¨\u00069"}, d2 = {"Lykc;", "Lblc;", "", "itemID", "Lolc;", "reactionSummary", "Lae3;", "commentSummary", "timestampMessage", "description", "Lwq10;", "user", "Luz5;", "connection", "Lnoc;", "trail", "<init>", "(Ljava/lang/String;Lolc;Lae3;Ljava/lang/String;Ljava/lang/String;Lwq10;Luz5;Lnoc;)V", "component1", "()Ljava/lang/String;", "component2", "()Lolc;", "component3", "()Lae3;", "component4", "component5", "component6", "()Lwq10;", "component7", "()Luz5;", "component8", "()Lnoc;", "copy", "(Ljava/lang/String;Lolc;Lae3;Ljava/lang/String;Ljava/lang/String;Lwq10;Luz5;Lnoc;)Lykc;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItemID", "Lolc;", "getReactionSummary", "Lae3;", "getCommentSummary", "getTimestampMessage", "getDescription", "Lwq10;", "getUser", "Luz5;", "getConnection", "Lnoc;", "getTrail", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ykc implements blc {
    public static final int $stable = 8;
    private final ae3 commentSummary;

    @SerializedName("connection")
    private final uz5 connection;
    private final String description;
    private final String itemID;
    private final olc reactionSummary;
    private final String timestampMessage;
    private final noc trail;
    private final wq10 user;

    public ykc(String str, olc olcVar, ae3 ae3Var, String str2, String str3, wq10 wq10Var, uz5 uz5Var, noc nocVar) {
        str.getClass();
        str3.getClass();
        wq10Var.getClass();
        nocVar.getClass();
        this.itemID = str;
        this.reactionSummary = olcVar;
        this.commentSummary = ae3Var;
        this.timestampMessage = str2;
        this.description = str3;
        this.user = wq10Var;
        this.connection = uz5Var;
        this.trail = nocVar;
    }

    public static /* synthetic */ ykc copy$default(ykc ykcVar, String str, olc olcVar, ae3 ae3Var, String str2, String str3, wq10 wq10Var, uz5 uz5Var, noc nocVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ykcVar.itemID;
        }
        if ((i & 2) != 0) {
            olcVar = ykcVar.reactionSummary;
        }
        if ((i & 4) != 0) {
            ae3Var = ykcVar.commentSummary;
        }
        if ((i & 8) != 0) {
            str2 = ykcVar.timestampMessage;
        }
        if ((i & 16) != 0) {
            str3 = ykcVar.description;
        }
        if ((i & 32) != 0) {
            wq10Var = ykcVar.user;
        }
        if ((i & 64) != 0) {
            uz5Var = ykcVar.connection;
        }
        if ((i & 128) != 0) {
            nocVar = ykcVar.trail;
        }
        uz5 uz5Var2 = uz5Var;
        noc nocVar2 = nocVar;
        String str4 = str3;
        wq10 wq10Var2 = wq10Var;
        return ykcVar.copy(str, olcVar, ae3Var, str2, str4, wq10Var2, uz5Var2, nocVar2);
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
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final wq10 getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final uz5 getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final noc getTrail() {
        return this.trail;
    }

    public final ykc copy(String itemID, olc reactionSummary, ae3 commentSummary, String timestampMessage, String description, wq10 user, uz5 connection, noc trail) {
        itemID.getClass();
        description.getClass();
        user.getClass();
        trail.getClass();
        return new ykc(itemID, reactionSummary, commentSummary, timestampMessage, description, user, connection, trail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ykc)) {
            return false;
        }
        ykc ykcVar = (ykc) other;
        return Intrinsics.f(this.itemID, ykcVar.itemID) && Intrinsics.f(this.reactionSummary, ykcVar.reactionSummary) && Intrinsics.f(this.commentSummary, ykcVar.commentSummary) && Intrinsics.f(this.timestampMessage, ykcVar.timestampMessage) && Intrinsics.f(this.description, ykcVar.description) && Intrinsics.f(this.user, ykcVar.user) && Intrinsics.f(this.connection, ykcVar.connection) && Intrinsics.f(this.trail, ykcVar.trail);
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
        return this.trail.hashCode() + ((((this.user.hashCode() + fbu.a((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31, this.description)) * 31) + (this.connection != null ? this.connection.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "TrailCompleted(itemID=" + this.itemID + ", reactionSummary=" + this.reactionSummary + ", commentSummary=" + this.commentSummary + ", timestampMessage=" + this.timestampMessage + ", description=" + this.description + ", user=" + this.user + ", connection=" + this.connection + ", trail=" + this.trail + ")";
    }
}
