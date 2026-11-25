package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J@\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Lvtq;", "", "", "localId", "", "pointsData", "indexedElevationData", "ndimensionalData", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "clone", "()Lvtq;", "Lcuq;", "toPolylineData", "()Lcuq;", "", "hasPopulatedPointsData", "()Z", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lvtq;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getLocalId", "Ljava/lang/String;", "getPointsData", "getIndexedElevationData", "getNdimensionalData", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class vtq {

    @SerializedName("indexedElevationData")
    private final String indexedElevationData;
    private final Long localId;

    @iuj
    private final String ndimensionalData;

    @SerializedName("pointsData")
    @iuj
    private final String pointsData;

    public /* synthetic */ vtq(Long l, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ vtq copy$default(vtq vtqVar, Long l, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = vtqVar.localId;
        }
        if ((i & 2) != 0) {
            str = vtqVar.pointsData;
        }
        if ((i & 4) != 0) {
            str2 = vtqVar.indexedElevationData;
        }
        if ((i & 8) != 0) {
            str3 = vtqVar.ndimensionalData;
        }
        return vtqVar.copy(l, str, str2, str3);
    }

    public final vtq clone() {
        return copy$default(this, null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getLocalId() {
        return this.localId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPointsData() {
        return this.pointsData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIndexedElevationData() {
        return this.indexedElevationData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNdimensionalData() {
        return this.ndimensionalData;
    }

    public final vtq copy(Long localId, String pointsData, String indexedElevationData, String ndimensionalData) {
        return new vtq(localId, pointsData, indexedElevationData, ndimensionalData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof vtq)) {
            return false;
        }
        vtq vtqVar = (vtq) other;
        return Intrinsics.f(this.localId, vtqVar.localId) && Intrinsics.f(this.pointsData, vtqVar.pointsData) && Intrinsics.f(this.indexedElevationData, vtqVar.indexedElevationData) && Intrinsics.f(this.ndimensionalData, vtqVar.ndimensionalData);
    }

    public final String getIndexedElevationData() {
        return this.indexedElevationData;
    }

    public final Long getLocalId() {
        return this.localId;
    }

    public final String getNdimensionalData() {
        return this.ndimensionalData;
    }

    public final String getPointsData() {
        return this.pointsData;
    }

    public final boolean hasPopulatedPointsData() {
        String str = this.pointsData;
        return !(str == null || StringsKt.T(str));
    }

    public int hashCode() {
        Long l = this.localId;
        int iHashCode = (((((l == null ? 0 : l.hashCode()) * 31) + (this.pointsData == null ? 0 : this.pointsData.hashCode())) * 31) + (this.indexedElevationData == null ? 0 : this.indexedElevationData.hashCode())) * 31;
        String str = this.ndimensionalData;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final cuq toPolylineData() {
        Double dValueOf = Double.valueOf(100000.0d);
        if (this.pointsData != null) {
            return l3j.D(this.pointsData, new guq(iz4.j(fg9.LATITUDE, fg9.LONGITUDE), iz4.j(dValueOf, dValueOf)));
        }
        String str = this.ndimensionalData;
        if (str == null) {
            return null;
        }
        fg9 fg9Var = fg9.LATITUDE;
        fg9 fg9Var2 = fg9.LONGITUDE;
        fg9 fg9Var3 = fg9.ELEVATION;
        fg9 fg9Var4 = fg9.TIMESTAMP;
        fg9 fg9Var5 = fg9.HACCURACY;
        return l3j.D(str, new guq(iz4.j(fg9Var, fg9Var2, fg9Var3, fg9Var4, fg9Var5, fg9Var5), iz4.j(dValueOf, dValueOf, dValueOf, Double.valueOf(100.0d), dValueOf, dValueOf)));
    }

    public String toString() {
        Long l = this.localId;
        String str = this.pointsData;
        return rr4.r(hza.g("Polyline(localId=", l, ", pointsData=", str, ", indexedElevationData="), this.indexedElevationData, ", ndimensionalData=", this.ndimensionalData, ")");
    }

    public vtq(Long l, String str, String str2, String str3) {
        this.localId = l;
        this.pointsData = str;
        this.indexedElevationData = str2;
        this.ndimensionalData = str3;
    }

    public vtq() {
        this(null, null, null, null, 15, null);
    }
}
