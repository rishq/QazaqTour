package com.alltrails.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.b40;
import defpackage.phd;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001.B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\b\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010\u0011J@\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b%\u0010\u0011J\u0010\u0010&\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b&\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u001fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u0011¨\u0006/"}, d2 = {"Lcom/alltrails/model/MapIdentifier;", "Landroid/os/Parcelable;", "", "mapRemoteId", "mapLocalId", "trailRemoteId", "", "mapSlug", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "Lb40;", b40.PRESENTATION_TYPE_MAP, "(Lb40;)V", "shortDesc", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Long;", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/alltrails/model/MapIdentifier;", "toString", "hashCode", "Ljava/lang/Long;", "getMapRemoteId", "getMapLocalId", "getTrailRemoteId", "Ljava/lang/String;", "getMapSlug", "CREATOR", "a", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class MapIdentifier implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MapIdentifier NONE = new MapIdentifier(null, null, null, null);
    private final Long mapLocalId;
    private final Long mapRemoteId;
    private final String mapSlug;
    private final Long trailRemoteId;

    /* JADX WARN: Illegal instructions before constructor call */
    public MapIdentifier(Parcel parcel) {
        parcel.getClass();
        Class cls = Long.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        Long l = value instanceof Long ? (Long) value : null;
        Object value2 = parcel.readValue(cls.getClassLoader());
        Long l2 = value2 instanceof Long ? (Long) value2 : null;
        Object value3 = parcel.readValue(cls.getClassLoader());
        Long l3 = value3 instanceof Long ? (Long) value3 : null;
        Object value4 = parcel.readValue(String.class.getClassLoader());
        this(l, l2, l3, value4 instanceof String ? (String) value4 : null);
    }

    public static /* synthetic */ MapIdentifier copy$default(MapIdentifier mapIdentifier, Long l, Long l2, Long l3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            l = mapIdentifier.mapRemoteId;
        }
        if ((i & 2) != 0) {
            l2 = mapIdentifier.mapLocalId;
        }
        if ((i & 4) != 0) {
            l3 = mapIdentifier.trailRemoteId;
        }
        if ((i & 8) != 0) {
            str = mapIdentifier.mapSlug;
        }
        return mapIdentifier.copy(l, l2, l3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getMapRemoteId() {
        return this.mapRemoteId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getMapLocalId() {
        return this.mapLocalId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTrailRemoteId() {
        return this.trailRemoteId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMapSlug() {
        return this.mapSlug;
    }

    public final MapIdentifier copy(Long mapRemoteId, Long mapLocalId, Long trailRemoteId, String mapSlug) {
        return new MapIdentifier(mapRemoteId, mapLocalId, trailRemoteId, mapSlug);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (!(other instanceof MapIdentifier)) {
            return false;
        }
        MapIdentifier mapIdentifier = (MapIdentifier) other;
        if (Intrinsics.f(this.mapRemoteId, mapIdentifier.mapRemoteId) || Intrinsics.f(this.mapLocalId, mapIdentifier.mapLocalId)) {
            return true;
        }
        String str = this.mapSlug;
        return str != null ? str.equals(mapIdentifier.mapSlug) : false;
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

    public final String shortDesc() {
        Long l = this.mapLocalId;
        if (l != null) {
            return "ML:" + l;
        }
        Long l2 = this.mapRemoteId;
        if (l2 != null) {
            return "MR:" + l2;
        }
        Long l3 = this.trailRemoteId;
        if (l3 == null) {
            return "MS";
        }
        return "TR:" + l3;
    }

    public String toString() {
        Long l = this.mapRemoteId;
        Long l2 = this.mapLocalId;
        Long l3 = this.trailRemoteId;
        String str = this.mapSlug;
        StringBuilder sbD = phd.d("MapIdentifier(mapRemoteId=", l, ", mapLocalId=", l2, ", trailRemoteId=");
        sbD.append(l3);
        sbD.append(", mapSlug=");
        sbD.append(str);
        sbD.append(")");
        return sbD.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.getClass();
        parcel.writeValue(this.mapRemoteId);
        parcel.writeValue(this.mapLocalId);
        parcel.writeValue(this.trailRemoteId);
        parcel.writeValue(this.mapSlug);
    }

    /* JADX INFO: renamed from: com.alltrails.model.MapIdentifier$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/alltrails/model/MapIdentifier$a;", "Landroid/os/Parcelable$Creator;", "Lcom/alltrails/model/MapIdentifier;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "createFromParcel", "(Landroid/os/Parcel;)Lcom/alltrails/model/MapIdentifier;", "", ContentDisposition.Parameters.Size, "", "newArray", "(I)[Lcom/alltrails/model/MapIdentifier;", "NONE", "Lcom/alltrails/model/MapIdentifier;", "getNONE", "()Lcom/alltrails/model/MapIdentifier;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<MapIdentifier> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapIdentifier createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new MapIdentifier(parcel);
        }

        public final MapIdentifier getNONE() {
            return MapIdentifier.NONE;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapIdentifier[] newArray(int size) {
            return new MapIdentifier[size];
        }
    }

    public /* synthetic */ MapIdentifier(Long l, Long l2, Long l3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, l2, l3, (i & 8) != 0 ? null : str);
    }

    public MapIdentifier(Long l, Long l2, Long l3, String str) {
        this.mapRemoteId = l;
        this.mapLocalId = l2;
        this.trailRemoteId = l3;
        this.mapSlug = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapIdentifier(b40 b40Var) {
        this(b40Var.getRemoteId() > 0 ? Long.valueOf(b40Var.getRemoteId()) : null, b40Var.getLocalId() > 0 ? Long.valueOf(b40Var.getLocalId()) : null, b40Var.getTrailId() > 0 ? Long.valueOf(b40Var.getTrailId()) : null, null);
        b40Var.getClass();
    }
}
