package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lomq;", "", "", "a", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", ContentType.Text.TYPE, "b", "getAttribution", "attribution", "shared-poi-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class omq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(ContentType.Text.TYPE)
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("descriptionSourceUrl")
    private final String attribution;

    public final mmq a() {
        return new mmq(this.text, this.attribution);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof omq)) {
            return false;
        }
        omq omqVar = (omq) obj;
        return Intrinsics.f(this.text, omqVar.text) && Intrinsics.f(this.attribution, omqVar.attribution);
    }

    public final int hashCode() {
        return ((this.text == null ? 0 : this.text.hashCode()) * 31) + (this.attribution != null ? this.attribution.hashCode() : 0);
    }

    public final String toString() {
        return u.k("PoiDescriptionResponse(text=", this.text, ", attribution=", this.attribution, ")");
    }
}
