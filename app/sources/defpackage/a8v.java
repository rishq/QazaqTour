package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001c\u0010\u0005R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001e\u0010\u0005R\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b!\u0010\u001aR\"\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\u0011\u0010\u001a¨\u0006%"}, d2 = {"La8v;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "content", "b", "curatedBy", "", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "order", DateTokenConverter.CONVERTER_KEY, "photoUrl", "La8v$a;", "e", "La8v$a;", "f", "()La8v$a;", "sectionType", "", "Lrnx;", "Ljava/util/List;", "g", "()Ljava/util/List;", "sections", "h", "shareUrl", IntegerTokenConverter.CONVERTER_KEY, LinkHeader.Parameters.Title, "Locf;", "j", "trails", "Ld5s;", "recommendations", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class a8v {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("content")
    private final String content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("curatedBy")
    private final String curatedBy;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("order")
    private final Integer order;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("photoUrl")
    private final String photoUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("sectionType")
    private final a sectionType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("sections")
    private final List<rnx> sections;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("shareUrl")
    private final String shareUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Title)
    private final String title;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("trails")
    private final List<ocf> trails;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("guideRecommendations")
    private final List<d5s> recommendations;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"La8v$a;", "", "Cover", "Main", "Sections", "Trails", "Recommendations", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class a {

        @SerializedName("cover")
        public static final a Cover;

        @SerializedName("main")
        public static final a Main;

        @SerializedName("guide_recommendations")
        public static final a Recommendations;

        @SerializedName("guide_sections")
        public static final a Sections;

        @SerializedName("guide_trails")
        public static final a Trails;
        public static final /* synthetic */ a[] b;
        public static final /* synthetic */ yra c;

        static {
            a aVar = new a("Cover", 0);
            Cover = aVar;
            a aVar2 = new a("Main", 1);
            Main = aVar2;
            a aVar3 = new a("Sections", 2);
            Sections = aVar3;
            a aVar4 = new a("Trails", 3);
            Trails = aVar4;
            a aVar5 = new a("Recommendations", 4);
            Recommendations = aVar5;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
            b = aVarArr;
            c = new yra(aVarArr);
        }

        public static wra getEntries() {
            return c;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCuratedBy() {
        return this.curatedBy;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getRecommendations() {
        return this.recommendations;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a8v)) {
            return false;
        }
        a8v a8vVar = (a8v) obj;
        return Intrinsics.f(this.content, a8vVar.content) && Intrinsics.f(this.curatedBy, a8vVar.curatedBy) && Intrinsics.f(this.order, a8vVar.order) && Intrinsics.f(this.photoUrl, a8vVar.photoUrl) && this.sectionType == a8vVar.sectionType && Intrinsics.f(this.sections, a8vVar.sections) && Intrinsics.f(this.shareUrl, a8vVar.shareUrl) && Intrinsics.f(this.title, a8vVar.title) && Intrinsics.f(this.trails, a8vVar.trails) && Intrinsics.f(this.recommendations, a8vVar.recommendations);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final a getSectionType() {
        return this.sectionType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getSections() {
        return this.sections;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.content == null ? 0 : this.content.hashCode()) * 31) + (this.curatedBy == null ? 0 : this.curatedBy.hashCode())) * 31) + (this.order == null ? 0 : this.order.hashCode())) * 31) + (this.photoUrl == null ? 0 : this.photoUrl.hashCode())) * 31) + (this.sectionType == null ? 0 : this.sectionType.hashCode())) * 31) + (this.sections == null ? 0 : this.sections.hashCode())) * 31) + (this.shareUrl == null ? 0 : this.shareUrl.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.trails == null ? 0 : this.trails.hashCode())) * 31) + (this.recommendations != null ? this.recommendations.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final List getTrails() {
        return this.trails;
    }

    public final String toString() {
        String str = this.content;
        String str2 = this.curatedBy;
        Integer num = this.order;
        String str3 = this.photoUrl;
        a aVar = this.sectionType;
        List<rnx> list = this.sections;
        String str4 = this.shareUrl;
        String str5 = this.title;
        List<ocf> list2 = this.trails;
        List<d5s> list3 = this.recommendations;
        StringBuilder sbW = rr4.w("Section(content=", str, ", curatedBy=", str2, ", order=");
        h18.r(sbW, num, ", photoUrl=", str3, ", sectionType=");
        sbW.append(aVar);
        sbW.append(", sections=");
        sbW.append(list);
        sbW.append(", shareUrl=");
        rr4.B(sbW, str4, ", title=", str5, ", trails=");
        sbW.append(list2);
        sbW.append(", recommendations=");
        sbW.append(list3);
        sbW.append(")");
        return sbW.toString();
    }
}
