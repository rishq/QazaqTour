package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0017J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0017J\u0010\u0010#\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0084\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0017J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b8\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010 R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b=\u0010\u0017R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b>\u0010\u0017R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\b@\u0010$R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010A\u001a\u0004\bB\u0010&¨\u0006C"}, d2 = {"Lwkc;", "Lblc;", "", "itemID", "Lolc;", "reactionSummary", "Lae3;", "commentSummary", "timestampMessage", "Lwq10;", "user", "Luz5;", "connection", "description", "subtext", "Leqc;", "list", "", "Lpu;", "additions", "<init>", "(Ljava/lang/String;Lolc;Lae3;Ljava/lang/String;Lwq10;Luz5;Ljava/lang/String;Ljava/lang/String;Leqc;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lolc;", "component3", "()Lae3;", "component4", "component5", "()Lwq10;", "component6", "()Luz5;", "component7", "component8", "component9", "()Leqc;", "component10", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lolc;Lae3;Ljava/lang/String;Lwq10;Luz5;Ljava/lang/String;Ljava/lang/String;Leqc;Ljava/util/List;)Lwkc;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItemID", "Lolc;", "getReactionSummary", "Lae3;", "getCommentSummary", "getTimestampMessage", "Lwq10;", "getUser", "Luz5;", "getConnection", "getDescription", "getSubtext", "Leqc;", "getList", "Ljava/util/List;", "getAdditions", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class wkc implements blc {
    public static final int $stable = 8;
    private final List<pu> additions;
    private final ae3 commentSummary;

    @SerializedName("connection")
    private final uz5 connection;
    private final String description;
    private final String itemID;
    private final eqc list;
    private final olc reactionSummary;
    private final String subtext;
    private final String timestampMessage;
    private final wq10 user;

    /* JADX WARN: Multi-variable type inference failed */
    public wkc(String str, olc olcVar, ae3 ae3Var, String str2, wq10 wq10Var, uz5 uz5Var, String str3, String str4, eqc eqcVar, List<? extends pu> list) {
        str.getClass();
        wq10Var.getClass();
        str3.getClass();
        eqcVar.getClass();
        list.getClass();
        this.itemID = str;
        this.reactionSummary = olcVar;
        this.commentSummary = ae3Var;
        this.timestampMessage = str2;
        this.user = wq10Var;
        this.connection = uz5Var;
        this.description = str3;
        this.subtext = str4;
        this.list = eqcVar;
        this.additions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ wkc copy$default(wkc wkcVar, String str, olc olcVar, ae3 ae3Var, String str2, wq10 wq10Var, uz5 uz5Var, String str3, String str4, eqc eqcVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wkcVar.itemID;
        }
        if ((i & 2) != 0) {
            olcVar = wkcVar.reactionSummary;
        }
        if ((i & 4) != 0) {
            ae3Var = wkcVar.commentSummary;
        }
        if ((i & 8) != 0) {
            str2 = wkcVar.timestampMessage;
        }
        if ((i & 16) != 0) {
            wq10Var = wkcVar.user;
        }
        if ((i & 32) != 0) {
            uz5Var = wkcVar.connection;
        }
        if ((i & 64) != 0) {
            str3 = wkcVar.description;
        }
        if ((i & 128) != 0) {
            str4 = wkcVar.subtext;
        }
        if ((i & 256) != 0) {
            eqcVar = wkcVar.list;
        }
        if ((i & 512) != 0) {
            list = wkcVar.additions;
        }
        eqc eqcVar2 = eqcVar;
        List list2 = list;
        String str5 = str3;
        String str6 = str4;
        wq10 wq10Var2 = wq10Var;
        uz5 uz5Var2 = uz5Var;
        return wkcVar.copy(str, olcVar, ae3Var, str2, wq10Var2, uz5Var2, str5, str6, eqcVar2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemID() {
        return this.itemID;
    }

    public final List<pu> component10() {
        return this.additions;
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
    public final String getSubtext() {
        return this.subtext;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final eqc getList() {
        return this.list;
    }

    public final wkc copy(String itemID, olc reactionSummary, ae3 commentSummary, String timestampMessage, wq10 user, uz5 connection, String description, String subtext, eqc list, List<? extends pu> additions) {
        itemID.getClass();
        user.getClass();
        description.getClass();
        list.getClass();
        additions.getClass();
        return new wkc(itemID, reactionSummary, commentSummary, timestampMessage, user, connection, description, subtext, list, additions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof wkc)) {
            return false;
        }
        wkc wkcVar = (wkc) other;
        return Intrinsics.f(this.itemID, wkcVar.itemID) && Intrinsics.f(this.reactionSummary, wkcVar.reactionSummary) && Intrinsics.f(this.commentSummary, wkcVar.commentSummary) && Intrinsics.f(this.timestampMessage, wkcVar.timestampMessage) && Intrinsics.f(this.user, wkcVar.user) && Intrinsics.f(this.connection, wkcVar.connection) && Intrinsics.f(this.description, wkcVar.description) && Intrinsics.f(this.subtext, wkcVar.subtext) && Intrinsics.f(this.list, wkcVar.list) && Intrinsics.f(this.additions, wkcVar.additions);
    }

    public final List<pu> getAdditions() {
        return this.additions;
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

    public final eqc getList() {
        return this.list;
    }

    @Override // defpackage.blc
    public olc getReactionSummary() {
        return this.reactionSummary;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getTimestampMessage() {
        return this.timestampMessage;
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
        int iA = fbu.a((((this.user.hashCode() + ((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31)) * 31) + (this.connection == null ? 0 : this.connection.hashCode())) * 31, 31, this.description);
        String str2 = this.subtext;
        int iHashCode4 = str2 != null ? str2.hashCode() : 0;
        return this.additions.hashCode() + ((this.list.hashCode() + ((iA + iHashCode4) * 31)) * 31);
    }

    public String toString() {
        String str = this.itemID;
        olc olcVar = this.reactionSummary;
        ae3 ae3Var = this.commentSummary;
        String str2 = this.timestampMessage;
        wq10 wq10Var = this.user;
        uz5 uz5Var = this.connection;
        String str3 = this.description;
        String str4 = this.subtext;
        eqc eqcVar = this.list;
        List<pu> list = this.additions;
        StringBuilder sb = new StringBuilder("ListAdditions(itemID=");
        sb.append(str);
        sb.append(", reactionSummary=");
        sb.append(olcVar);
        sb.append(", commentSummary=");
        sb.append(ae3Var);
        sb.append(", timestampMessage=");
        sb.append(str2);
        sb.append(", user=");
        sb.append(wq10Var);
        sb.append(", connection=");
        sb.append(uz5Var);
        sb.append(", description=");
        rr4.B(sb, str3, ", subtext=", str4, ", list=");
        sb.append(eqcVar);
        sb.append(", additions=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }
}
