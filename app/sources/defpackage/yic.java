package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JL\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b'\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006,"}, d2 = {"Lyic;", "", "", "id", "", "createdAt", "imgUrl", "caption", "", "photoScore", "Lwq10;", "user", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;DLwq10;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()D", "component6", "()Lwq10;", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;DLwq10;)Lyic;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getCreatedAt", "getImgUrl", "getCaption", "D", "getPhotoScore", "Lwq10;", "getUser", "AllTrails.cmty:cmty-feed-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class yic {
    private final String caption;

    @SerializedName("created_at")
    private final String createdAt;
    private final long id;
    private final String imgUrl;
    private final double photoScore;
    private final wq10 user;

    public yic(long j, String str, String str2, String str3, double d, wq10 wq10Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        wq10Var.getClass();
        this.id = j;
        this.createdAt = str;
        this.imgUrl = str2;
        this.caption = str3;
        this.photoScore = d;
        this.user = wq10Var;
    }

    public static /* synthetic */ yic copy$default(yic yicVar, long j, String str, String str2, String str3, double d, wq10 wq10Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j = yicVar.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = yicVar.createdAt;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = yicVar.imgUrl;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = yicVar.caption;
        }
        return yicVar.copy(j2, str4, str5, str3, (i & 16) != 0 ? yicVar.photoScore : d, (i & 32) != 0 ? yicVar.user : wq10Var);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getPhotoScore() {
        return this.photoScore;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final wq10 getUser() {
        return this.user;
    }

    public final yic copy(long id, String createdAt, String imgUrl, String caption, double photoScore, wq10 user) {
        createdAt.getClass();
        imgUrl.getClass();
        caption.getClass();
        user.getClass();
        return new yic(id, createdAt, imgUrl, caption, photoScore, user);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof yic)) {
            return false;
        }
        yic yicVar = (yic) other;
        return this.id == yicVar.id && Intrinsics.f(this.createdAt, yicVar.createdAt) && Intrinsics.f(this.imgUrl, yicVar.imgUrl) && Intrinsics.f(this.caption, yicVar.caption) && Double.compare(this.photoScore, yicVar.photoScore) == 0 && Intrinsics.f(this.user, yicVar.user);
    }

    public final String getCaption() {
        return this.caption;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final long getId() {
        return this.id;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final double getPhotoScore() {
        return this.photoScore;
    }

    public final wq10 getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.user.hashCode() + jg3.a(this.photoScore, fbu.a(fbu.a(fbu.a(Long.hashCode(this.id) * 31, 31, this.createdAt), 31, this.imgUrl), 31, this.caption), 31);
    }

    public String toString() {
        long j = this.id;
        String str = this.createdAt;
        String str2 = this.imgUrl;
        String str3 = this.caption;
        double d = this.photoScore;
        wq10 wq10Var = this.user;
        StringBuilder sbS = rr4.s(j, "FeedColdStartPhoto(id=", ", createdAt=", str);
        rr4.B(sbS, ", imgUrl=", str2, ", caption=", str3);
        jg3.o(sbS, ", photoScore=", d, ", user=");
        sbS.append(wq10Var);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ yic(long j, String str, String str2, String str3, double d, wq10 wq10Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, (i & 8) != 0 ? "" : str3, d, wq10Var);
    }
}
