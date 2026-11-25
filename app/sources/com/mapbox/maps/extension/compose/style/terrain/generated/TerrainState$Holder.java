package com.mapbox.maps.extension.compose.style.terrain.generated;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.compose.style.sources.SourceState$Holder;
import defpackage.fbu;
import defpackage.yjx;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/mapbox/maps/extension/compose/style/terrain/generated/TerrainState$Holder", "Landroid/os/Parcelable;", "extension-compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TerrainState$Holder implements Parcelable {
    public static final Parcelable.Creator<TerrainState$Holder> CREATOR = new a();
    public final SourceState$Holder b;
    public final Map c;
    public final boolean d;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<TerrainState$Holder> {
        @Override // android.os.Parcelable.Creator
        public final TerrainState$Holder createFromParcel(Parcel parcel) {
            parcel.getClass();
            SourceState$Holder sourceState$HolderCreateFromParcel = parcel.readInt() == 0 ? null : SourceState$Holder.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                String string = parcel.readString();
                String string2 = parcel.readString();
                string2.getClass();
                Value value = Value.fromJson(string2).getValue();
                value.getClass();
                linkedHashMap.put(string, value);
            }
            return new TerrainState$Holder(sourceState$HolderCreateFromParcel, linkedHashMap, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final TerrainState$Holder[] newArray(int i) {
            return new TerrainState$Holder[i];
        }
    }

    public TerrainState$Holder(SourceState$Holder sourceState$Holder, Map map, boolean z) {
        this.b = sourceState$Holder;
        this.c = map;
        this.d = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TerrainState$Holder)) {
            return false;
        }
        TerrainState$Holder terrainState$Holder = (TerrainState$Holder) obj;
        return Intrinsics.f(this.b, terrainState$Holder.b) && this.c.equals(terrainState$Holder.c) && this.d == terrainState$Holder.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        SourceState$Holder sourceState$Holder = this.b;
        int iA = yjx.a((sourceState$Holder == null ? 0 : sourceState$Holder.hashCode()) * 31, 31, this.c);
        boolean z = this.d;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return iA + r3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Holder(rasterDemSourceStateHolder=");
        sb.append(this.b);
        sb.append(", savedProperties=");
        sb.append(this.c);
        sb.append(", initial=");
        return fbu.n(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        SourceState$Holder sourceState$Holder = this.b;
        if (sourceState$Holder == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sourceState$Holder.writeToParcel(parcel, i);
        }
        Map map = this.c;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            Value value = (Value) entry.getValue();
            value.getClass();
            parcel.writeString(value.toJson());
        }
        parcel.writeInt(this.d ? 1 : 0);
    }
}
