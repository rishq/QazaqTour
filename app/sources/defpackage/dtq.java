package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R4\u0010\t\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ldtq;", "", "", "", "", "a", "Ljava/util/Map;", "getTrailIdToPois", "()Ljava/util/Map;", "trailIdToPois", "Lxpq;", "b", "Ljava/util/List;", "getPois", "()Ljava/util/List;", "pois", "shared-poi-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class dtq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("trailIdToPois")
    private final Map<Long, List<Long>> trailIdToPois;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("pointsOfInterest")
    private final List<xpq> pois;

    public final Pair a(jft jftVar) {
        Pair pair;
        jftVar.getClass();
        if (this.trailIdToPois == null) {
            k530.f("trailIdToPois is a required field");
            return null;
        }
        if (this.pois == null) {
            k530.f("pois is a required field");
            return null;
        }
        Map<Long, List<Long>> map = this.trailIdToPois;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Long, List<Long>> entry : map.entrySet()) {
            Long key = entry.getKey();
            List<Long> value = entry.getValue();
            if (key == null || value == null) {
                pair = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Long l : value) {
                    ulq ulqVar = l != null ? new ulq(l.longValue()) : null;
                    if (ulqVar != null) {
                        arrayList2.add(ulqVar);
                    }
                }
                pair = new Pair(key, arrayList2);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        List<xpq> list = this.pois;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((xpq) it.next()).a(jftVar));
        }
        return new Pair(arrayList3, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dtq)) {
            return false;
        }
        dtq dtqVar = (dtq) obj;
        return Intrinsics.f(this.trailIdToPois, dtqVar.trailIdToPois) && Intrinsics.f(this.pois, dtqVar.pois);
    }

    public final int hashCode() {
        return ((this.trailIdToPois == null ? 0 : this.trailIdToPois.hashCode()) * 31) + (this.pois != null ? this.pois.hashCode() : 0);
    }

    public final String toString() {
        return "PoisByAreaIdResponse(trailIdToPois=" + this.trailIdToPois + ", pois=" + this.pois + ")";
    }
}
