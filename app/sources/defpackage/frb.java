package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lfrb;", "Ljrb;", "Lfnb;", "a", "Lfnb;", "getCenter", "()Lfnb;", "center", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class frb implements jrb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("center")
    private final fnb center;

    public frb(fnb fnbVar) {
        this.center = fnbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof frb) && Intrinsics.f(this.center, ((frb) obj).center);
    }

    public final int hashCode() {
        if (this.center == null) {
            return 0;
        }
        return this.center.hashCode();
    }

    public final String toString() {
        return "Center(center=" + this.center + ")";
    }
}
