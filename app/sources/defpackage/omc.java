package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Lomc;", "", "", "id", "", "createdAt", "imgUrl", "caption", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lomc;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getId", "Ljava/lang/String;", "getCreatedAt", "getImgUrl", "getCaption", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class omc {
    public static final int $stable = 0;
    private final String caption;

    @SerializedName("created_at")
    private final String createdAt;
    private final long id;
    private final String imgUrl;

    public omc(long j, String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.id = j;
        this.createdAt = str;
        this.imgUrl = str2;
        this.caption = str3;
    }

    public static /* synthetic */ omc copy$default(omc omcVar, long j, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = omcVar.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = omcVar.createdAt;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = omcVar.imgUrl;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = omcVar.caption;
        }
        return omcVar.copy(j2, str4, str5, str3);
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

    public final omc copy(long id, String createdAt, String imgUrl, String caption) {
        createdAt.getClass();
        imgUrl.getClass();
        caption.getClass();
        return new omc(id, createdAt, imgUrl, caption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof omc)) {
            return false;
        }
        omc omcVar = (omc) other;
        return this.id == omcVar.id && Intrinsics.f(this.createdAt, omcVar.createdAt) && Intrinsics.f(this.imgUrl, omcVar.imgUrl) && Intrinsics.f(this.caption, omcVar.caption);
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

    public int hashCode() {
        return this.caption.hashCode() + fbu.a(fbu.a(Long.hashCode(this.id) * 31, 31, this.createdAt), 31, this.imgUrl);
    }

    public String toString() {
        long j = this.id;
        String str = this.createdAt;
        String str2 = this.imgUrl;
        String str3 = this.caption;
        StringBuilder sbS = rr4.s(j, "FeedPhoto(id=", ", createdAt=", str);
        rr4.B(sbS, ", imgUrl=", str2, ", caption=", str3);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ omc(long j, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, (i & 8) != 0 ? "" : str3);
    }
}
