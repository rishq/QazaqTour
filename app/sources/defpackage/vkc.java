package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\rHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$Jx\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0016J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b6\u0010\u0016R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b8\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\b:\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\b<\u0010!R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u00100\u001a\u0004\b=\u0010\u0016R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010>\u001a\u0004\b?\u0010$¨\u0006@"}, d2 = {"Lvkc;", "Lblc;", "", "itemID", "Lolc;", "reactionSummary", "Lae3;", "commentSummary", "timestampMessage", "Lwq10;", "user", "Luz5;", "connection", "Lb40;", ggz.ACTIVITY, "description", "", "Lomc;", "photos", "<init>", "(Ljava/lang/String;Lolc;Lae3;Ljava/lang/String;Lwq10;Luz5;Lb40;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lolc;", "component3", "()Lae3;", "component4", "component5", "()Lwq10;", "component6", "()Luz5;", "component7", "()Lb40;", "component8", "component9", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lolc;Lae3;Ljava/lang/String;Lwq10;Luz5;Lb40;Ljava/lang/String;Ljava/util/List;)Lvkc;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItemID", "Lolc;", "getReactionSummary", "Lae3;", "getCommentSummary", "getTimestampMessage", "Lwq10;", "getUser", "Luz5;", "getConnection", "Lb40;", "getActivity", "getDescription", "Ljava/util/List;", "getPhotos", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class vkc implements blc {
    public static final int $stable = 8;
    private final b40 activity;
    private final ae3 commentSummary;

    @SerializedName("connection")
    private final uz5 connection;
    private final String description;
    private final String itemID;
    private final List<omc> photos;
    private final olc reactionSummary;
    private final String timestampMessage;
    private final wq10 user;

    public vkc(String str, olc olcVar, ae3 ae3Var, String str2, wq10 wq10Var, uz5 uz5Var, b40 b40Var, String str3, List<omc> list) {
        str.getClass();
        wq10Var.getClass();
        b40Var.getClass();
        str3.getClass();
        list.getClass();
        this.itemID = str;
        this.reactionSummary = olcVar;
        this.commentSummary = ae3Var;
        this.timestampMessage = str2;
        this.user = wq10Var;
        this.connection = uz5Var;
        this.activity = b40Var;
        this.description = str3;
        this.photos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ vkc copy$default(vkc vkcVar, String str, olc olcVar, ae3 ae3Var, String str2, wq10 wq10Var, uz5 uz5Var, b40 b40Var, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vkcVar.itemID;
        }
        if ((i & 2) != 0) {
            olcVar = vkcVar.reactionSummary;
        }
        if ((i & 4) != 0) {
            ae3Var = vkcVar.commentSummary;
        }
        if ((i & 8) != 0) {
            str2 = vkcVar.timestampMessage;
        }
        if ((i & 16) != 0) {
            wq10Var = vkcVar.user;
        }
        if ((i & 32) != 0) {
            uz5Var = vkcVar.connection;
        }
        if ((i & 64) != 0) {
            b40Var = vkcVar.activity;
        }
        if ((i & 128) != 0) {
            str3 = vkcVar.description;
        }
        if ((i & 256) != 0) {
            list = vkcVar.photos;
        }
        String str4 = str3;
        List list2 = list;
        uz5 uz5Var2 = uz5Var;
        b40 b40Var2 = b40Var;
        wq10 wq10Var2 = wq10Var;
        ae3 ae3Var2 = ae3Var;
        return vkcVar.copy(str, olcVar, ae3Var2, str2, wq10Var2, uz5Var2, b40Var2, str4, list2);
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
    public final b40 getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<omc> component9() {
        return this.photos;
    }

    public final vkc copy(String itemID, olc reactionSummary, ae3 commentSummary, String timestampMessage, wq10 user, uz5 connection, b40 activity, String description, List<omc> photos) {
        itemID.getClass();
        user.getClass();
        activity.getClass();
        description.getClass();
        photos.getClass();
        return new vkc(itemID, reactionSummary, commentSummary, timestampMessage, user, connection, activity, description, photos);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof vkc)) {
            return false;
        }
        vkc vkcVar = (vkc) other;
        return Intrinsics.f(this.itemID, vkcVar.itemID) && Intrinsics.f(this.reactionSummary, vkcVar.reactionSummary) && Intrinsics.f(this.commentSummary, vkcVar.commentSummary) && Intrinsics.f(this.timestampMessage, vkcVar.timestampMessage) && Intrinsics.f(this.user, vkcVar.user) && Intrinsics.f(this.connection, vkcVar.connection) && Intrinsics.f(this.activity, vkcVar.activity) && Intrinsics.f(this.description, vkcVar.description) && Intrinsics.f(this.photos, vkcVar.photos);
    }

    public final b40 getActivity() {
        return this.activity;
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

    public final List<omc> getPhotos() {
        return this.photos;
    }

    @Override // defpackage.blc
    public olc getReactionSummary() {
        return this.reactionSummary;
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
        return this.photos.hashCode() + fbu.a((this.activity.hashCode() + ((((this.user.hashCode() + ((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31)) * 31) + (this.connection != null ? this.connection.hashCode() : 0)) * 31)) * 31, 31, this.description);
    }

    public String toString() {
        String str = this.itemID;
        olc olcVar = this.reactionSummary;
        ae3 ae3Var = this.commentSummary;
        String str2 = this.timestampMessage;
        wq10 wq10Var = this.user;
        uz5 uz5Var = this.connection;
        b40 b40Var = this.activity;
        String str3 = this.description;
        List<omc> list = this.photos;
        StringBuilder sb = new StringBuilder("ActivityPhotosUploaded(itemID=");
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
        sb.append(", activity=");
        sb.append(b40Var);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", photos=");
        return u.l(")", sb, list);
    }
}
