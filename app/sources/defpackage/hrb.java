package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R(\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lhrb;", "Ljrb;", "", "Lfnb;", "a", "Ljava/util/List;", "getPolygons", "()Ljava/util/List;", "polygons", "AllTrails:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class hrb implements jrb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("polygons")
    private final List<List<fnb>> polygons;

    public hrb(ArrayList arrayList) {
        this.polygons = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hrb) && Intrinsics.f(this.polygons, ((hrb) obj).polygons);
    }

    public final int hashCode() {
        if (this.polygons == null) {
            return 0;
        }
        return this.polygons.hashCode();
    }

    public final String toString() {
        return yjx.j("Polygons(polygons=", ")", this.polygons);
    }
}
