package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0015"}, d2 = {"Lrnx;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "content", "Lrnx$a;", "Lrnx$a;", "c", "()Lrnx$a;", "illustration", "", "Ljava/lang/Double;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Double;", "order", "e", LinkHeader.Parameters.Title, "analyticsTitle", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class rnx {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("content")
    private final String content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("illustration")
    private final a illustration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("order")
    private final Double order;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName(LinkHeader.Parameters.Title)
    private final String title;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("analyticsTitle")
    private final String analyticsTitle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lrnx$a;", "", "Backpack", "Bear", "Binoculars", "Butterfly", "Cairn", "Deer", "Flower", "Leaf", "Sign", "Tent", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class a {

        @SerializedName("backpack")
        public static final a Backpack;

        @SerializedName("bear")
        public static final a Bear;

        @SerializedName("binoculars")
        public static final a Binoculars;

        @SerializedName("butterfly")
        public static final a Butterfly;

        @SerializedName("cairn")
        public static final a Cairn;

        @SerializedName("deer")
        public static final a Deer;

        @SerializedName("flower")
        public static final a Flower;

        @SerializedName("leaf")
        public static final a Leaf;

        @SerializedName("sign")
        public static final a Sign;

        @SerializedName("tent")
        public static final a Tent;
        public static final /* synthetic */ a[] b;
        public static final /* synthetic */ yra c;

        static {
            a aVar = new a("Backpack", 0);
            Backpack = aVar;
            a aVar2 = new a("Bear", 1);
            Bear = aVar2;
            a aVar3 = new a("Binoculars", 2);
            Binoculars = aVar3;
            a aVar4 = new a("Butterfly", 3);
            Butterfly = aVar4;
            a aVar5 = new a("Cairn", 4);
            Cairn = aVar5;
            a aVar6 = new a("Deer", 5);
            Deer = aVar6;
            a aVar7 = new a("Flower", 6);
            Flower = aVar7;
            a aVar8 = new a("Leaf", 7);
            Leaf = aVar8;
            a aVar9 = new a("Sign", 8);
            Sign = aVar9;
            a aVar10 = new a("Tent", 9);
            Tent = aVar10;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10};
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
    public final String getAnalyticsTitle() {
        return this.analyticsTitle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getIllustration() {
        return this.illustration;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Double getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rnx)) {
            return false;
        }
        rnx rnxVar = (rnx) obj;
        return Intrinsics.f(this.content, rnxVar.content) && this.illustration == rnxVar.illustration && Intrinsics.f(this.order, rnxVar.order) && Intrinsics.f(this.title, rnxVar.title) && Intrinsics.f(this.analyticsTitle, rnxVar.analyticsTitle);
    }

    public final int hashCode() {
        return ((((((((this.content == null ? 0 : this.content.hashCode()) * 31) + (this.illustration == null ? 0 : this.illustration.hashCode())) * 31) + (this.order == null ? 0 : this.order.hashCode())) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.analyticsTitle != null ? this.analyticsTitle.hashCode() : 0);
    }

    public final String toString() {
        String str = this.content;
        a aVar = this.illustration;
        Double d = this.order;
        String str2 = this.title;
        String str3 = this.analyticsTitle;
        StringBuilder sb = new StringBuilder("SubsectionApiModel(content=");
        sb.append(str);
        sb.append(", illustration=");
        sb.append(aVar);
        sb.append(", order=");
        sb.append(d);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", analyticsTitle=");
        return u.p(sb, str3, ")");
    }
}
