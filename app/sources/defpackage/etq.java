package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Letq;", "", "", "Lxpq;", "a", "Ljava/util/List;", "getPois", "()Ljava/util/List;", "pois", "Lftq;", "b", "Lftq;", "getDisplayHints", "()Lftq;", "displayHints", "shared-poi-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class etq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("pointsOfInterest")
    private final List<xpq> pois;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("displayHints")
    private final ftq displayHints;

    public final Pair a(jft jftVar) {
        jftVar.getClass();
        if (this.pois == null) {
            k530.f("pois is a required field");
            return null;
        }
        List<xpq> list = this.pois;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((xpq) it.next()).a(jftVar));
        }
        ftq ftqVar = this.displayHints;
        return new Pair(arrayList, ftqVar != null ? new pmq(ftqVar.getDisplayCount(), ftqVar.getPaginationMessage()) : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof etq)) {
            return false;
        }
        etq etqVar = (etq) obj;
        return Intrinsics.f(this.pois, etqVar.pois) && Intrinsics.f(this.displayHints, etqVar.displayHints);
    }

    public final int hashCode() {
        return ((this.pois == null ? 0 : this.pois.hashCode()) * 31) + (this.displayHints != null ? this.displayHints.hashCode() : 0);
    }

    public final String toString() {
        return "PoisByTrailIdResponse(pois=" + this.pois + ", displayHints=" + this.displayHints + ")";
    }
}
