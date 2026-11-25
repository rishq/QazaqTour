package defpackage;

import com.alltrails.model.MapIdentifier;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tc5 {
    private final Long mapLocalId;
    private final Long mapRemoteId;
    private final String mapSlug;
    private final Long trailRemoteId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tc5(MapIdentifier mapIdentifier) {
        this(mapIdentifier.getMapRemoteId(), mapIdentifier.getMapLocalId(), mapIdentifier.getTrailRemoteId(), mapIdentifier.getMapSlug());
        mapIdentifier.getClass();
    }

    public static /* synthetic */ tc5 copy$default(tc5 tc5Var, Long l, Long l2, Long l3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            l = tc5Var.mapRemoteId;
        }
        if ((i & 2) != 0) {
            l2 = tc5Var.mapLocalId;
        }
        if ((i & 4) != 0) {
            l3 = tc5Var.trailRemoteId;
        }
        if ((i & 8) != 0) {
            str = tc5Var.mapSlug;
        }
        return tc5Var.copy(l, l2, l3, str);
    }

    public final Long component1() {
        return this.mapRemoteId;
    }

    public final Long component2() {
        return this.mapLocalId;
    }

    public final Long component3() {
        return this.trailRemoteId;
    }

    public final String component4() {
        return this.mapSlug;
    }

    public final tc5 copy(Long l, Long l2, Long l3, String str) {
        return new tc5(l, l2, l3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc5)) {
            return false;
        }
        tc5 tc5Var = (tc5) obj;
        return Intrinsics.f(this.mapRemoteId, tc5Var.mapRemoteId) && Intrinsics.f(this.mapLocalId, tc5Var.mapLocalId) && Intrinsics.f(this.trailRemoteId, tc5Var.trailRemoteId) && Intrinsics.f(this.mapSlug, tc5Var.mapSlug);
    }

    public final Long getMapLocalId() {
        return this.mapLocalId;
    }

    public final Long getMapRemoteId() {
        return this.mapRemoteId;
    }

    public final String getMapSlug() {
        return this.mapSlug;
    }

    public final Long getTrailRemoteId() {
        return this.trailRemoteId;
    }

    public int hashCode() {
        Long l = this.mapRemoteId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.mapLocalId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.trailRemoteId;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.mapSlug;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final MapIdentifier toMapIdentifier() {
        return new MapIdentifier(this.mapRemoteId, this.mapLocalId, this.trailRemoteId, this.mapSlug);
    }

    public String toString() {
        Long l = this.mapRemoteId;
        Long l2 = this.mapLocalId;
        Long l3 = this.trailRemoteId;
        String str = this.mapSlug;
        StringBuilder sbD = phd.d("ComparableMapIdentifier(mapRemoteId=", l, ", mapLocalId=", l2, ", trailRemoteId=");
        sbD.append(l3);
        sbD.append(", mapSlug=");
        sbD.append(str);
        sbD.append(")");
        return sbD.toString();
    }

    public /* synthetic */ tc5(Long l, Long l2, Long l3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, l2, l3, (i & 8) != 0 ? null : str);
    }

    public tc5(Long l, Long l2, Long l3, String str) {
        this.mapRemoteId = l;
        this.mapLocalId = l2;
        this.trailRemoteId = l3;
        this.mapSlug = str;
    }
}
