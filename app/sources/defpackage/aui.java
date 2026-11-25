package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Laui;", "", "", "a", "Ljava/lang/String;", "getPolyline", "()Ljava/lang/String;", "polyline", "", "b", "I", "getOrder", "()I", "order", "navigator-liveshare-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class aui {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("polyline")
    private final String polyline;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("order")
    private final int order;

    public aui(String str, int i) {
        str.getClass();
        this.polyline = str;
        this.order = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aui)) {
            return false;
        }
        aui auiVar = (aui) obj;
        return Intrinsics.f(this.polyline, auiVar.polyline) && this.order == auiVar.order;
    }

    public final int hashCode() {
        return Integer.hashCode(this.order) + (this.polyline.hashCode() * 31);
    }

    public final String toString() {
        return jwo.j(this.order, "LiveSharePolyline(polyline=", this.polyline, ", order=", ")");
    }
}
