package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0015"}, d2 = {"Ld5s;", "", "", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", LinkHeader.Parameters.Title, "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "c", DateTokenConverter.CONVERTER_KEY, "slug", "photoUrl", "backgroundColor", "f", "getTopic", "topic", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class d5s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Title)
    private final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("ID")
    private final Long id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("slug")
    private final String slug;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("photoUrl")
    private final String photoUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("backgroundColor")
    private final String backgroundColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("topic")
    private final String topic;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSlug() {
        return this.slug;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5s)) {
            return false;
        }
        d5s d5sVar = (d5s) obj;
        return Intrinsics.f(this.title, d5sVar.title) && Intrinsics.f(this.id, d5sVar.id) && Intrinsics.f(this.slug, d5sVar.slug) && Intrinsics.f(this.photoUrl, d5sVar.photoUrl) && Intrinsics.f(this.backgroundColor, d5sVar.backgroundColor) && Intrinsics.f(this.topic, d5sVar.topic);
    }

    public final int hashCode() {
        return ((((((((((this.title == null ? 0 : this.title.hashCode()) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.photoUrl == null ? 0 : this.photoUrl.hashCode())) * 31) + (this.backgroundColor == null ? 0 : this.backgroundColor.hashCode())) * 31) + (this.topic != null ? this.topic.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        Long l = this.id;
        String str2 = this.slug;
        String str3 = this.photoUrl;
        String str4 = this.backgroundColor;
        String str5 = this.topic;
        StringBuilder sbH = hza.h("RecommendationApiModel(title=", str, ", id=", l, ", slug=");
        rr4.B(sbH, str2, ", photoUrl=", str3, ", backgroundColor=");
        return rr4.r(sbH, str4, ", topic=", str5, ")");
    }
}
