package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001c"}, d2 = {"La9f;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "", "La8v;", "b", "Ljava/util/List;", "()Ljava/util/List;", "sections", "Lvpy;", "c", "Lvpy;", "()Lvpy;", "theme", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "()Ljava/lang/String;", RtspHeaders.Values.URL, "", "e", "Z", "()Z", "isContentInRequestedLanguage", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class a9f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("id")
    private final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("sections")
    private final List<a8v> sections;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("theme")
    private final vpy theme;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName(RtspHeaders.Values.URL)
    private final String url;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("content_is_in_requested_language")
    private final boolean isContentInRequestedLanguage;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getSections() {
        return this.sections;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final vpy getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsContentInRequestedLanguage() {
        return this.isContentInRequestedLanguage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a9f)) {
            return false;
        }
        a9f a9fVar = (a9f) obj;
        return Intrinsics.f(this.id, a9fVar.id) && Intrinsics.f(this.sections, a9fVar.sections) && Intrinsics.f(this.theme, a9fVar.theme) && Intrinsics.f(this.url, a9fVar.url) && this.isContentInRequestedLanguage == a9fVar.isContentInRequestedLanguage;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isContentInRequestedLanguage) + ((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.sections == null ? 0 : this.sections.hashCode())) * 31) + (this.theme == null ? 0 : this.theme.hashCode())) * 31) + (this.url != null ? this.url.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Long l = this.id;
        List<a8v> list = this.sections;
        vpy vpyVar = this.theme;
        String str = this.url;
        boolean z = this.isContentInRequestedLanguage;
        StringBuilder sb = new StringBuilder("GuideApiModel(id=");
        sb.append(l);
        sb.append(", sections=");
        sb.append(list);
        sb.append(", theme=");
        sb.append(vpyVar);
        sb.append(", url=");
        sb.append(str);
        sb.append(", isContentInRequestedLanguage=");
        return u.m(")", sb, z);
    }
}
