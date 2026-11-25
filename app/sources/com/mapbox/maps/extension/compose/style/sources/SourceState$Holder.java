package com.mapbox.maps.extension.compose.style.sources;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.GeoJSONSourceData;
import defpackage.lje;
import defpackage.mje;
import defpackage.qfu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/mapbox/maps/extension/compose/style/sources/SourceState$Holder", "Landroid/os/Parcelable;", "extension-compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SourceState$Holder implements Parcelable {
    public static final Parcelable.Creator<SourceState$Holder> CREATOR = new a();
    public final String b;
    public final LinkedHashMap c;
    public final lje d;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<SourceState$Holder> {
        @Override // android.os.Parcelable.Creator
        public final SourceState$Holder createFromParcel(Parcel parcel) {
            lje ljeVar;
            parcel.getClass();
            String string = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (i2 == i) {
                    break;
                }
                String string2 = parcel.readString();
                if (parcel.readInt() != 1) {
                    z = false;
                }
                String string3 = parcel.readString();
                string3.getClass();
                Value value = Value.fromJson(string3).getValue();
                value.getClass();
                linkedHashMap.put(string2, new Pair(Boolean.valueOf(z), value));
                i2++;
            }
            String string4 = parcel.readString();
            string4.getClass();
            int i3 = mje.a[GeoJSONSourceData.Type.valueOf(string4).ordinal()];
            if (i3 == 1) {
                String string5 = parcel.readString();
                string5.getClass();
                Feature featureFromJson = Feature.fromJson(string5);
                featureFromJson.getClass();
                ljeVar = new lje(featureFromJson);
            } else if (i3 == 2) {
                String string6 = parcel.readString();
                string6.getClass();
                Geometry geometry = Feature.fromJson(string6).geometry();
                geometry.getClass();
                GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf(geometry);
                geoJSONSourceDataValueOf.getClass();
                ljeVar = new lje(geoJSONSourceDataValueOf);
            } else if (i3 == 3) {
                int i4 = parcel.readInt();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < i4; i5++) {
                    String string7 = parcel.readString();
                    string7.getClass();
                    Feature featureFromJson2 = Feature.fromJson(string7);
                    featureFromJson2.getClass();
                    arrayList.add(featureFromJson2);
                }
                ljeVar = new lje(arrayList);
            } else {
                if (i3 != 4) {
                    qfu.h(parcel, "Cannot create GeoJSONData from parcel ");
                    return null;
                }
                String string8 = parcel.readString();
                string8.getClass();
                ljeVar = new lje(string8);
            }
            return new SourceState$Holder(string, linkedHashMap, ljeVar);
        }

        @Override // android.os.Parcelable.Creator
        public final SourceState$Holder[] newArray(int i) {
            return new SourceState$Holder[i];
        }
    }

    public SourceState$Holder(String str, LinkedHashMap linkedHashMap, lje ljeVar) {
        str.getClass();
        ljeVar.getClass();
        this.b = str;
        this.c = linkedHashMap;
        this.d = ljeVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SourceState$Holder)) {
            return false;
        }
        SourceState$Holder sourceState$Holder = (SourceState$Holder) obj;
        return Intrinsics.f(this.b, sourceState$Holder.b) && this.c.equals(sourceState$Holder.c) && Intrinsics.f(this.d, sourceState$Holder.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Holder(sourcedId=" + this.b + ", savedProperties=" + this.c + ", geoJSONData=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b);
        LinkedHashMap linkedHashMap = this.c;
        parcel.writeInt(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            parcel.writeString((String) entry.getKey());
            Pair pair = (Pair) entry.getValue();
            pair.getClass();
            parcel.writeInt(((Boolean) pair.b).booleanValue() ? 1 : 0);
            parcel.writeString(((Value) pair.c).toJson());
        }
        lje ljeVar = this.d;
        ljeVar.getClass();
        GeoJSONSourceData geoJSONSourceData = ljeVar.a;
        parcel.writeString(geoJSONSourceData.getTypeInfo().name());
        GeoJSONSourceData.Type typeInfo = geoJSONSourceData.getTypeInfo();
        int i2 = typeInfo == null ? -1 : mje.a[typeInfo.ordinal()];
        if (i2 == 1) {
            parcel.writeString(geoJSONSourceData.getFeature().toJson());
            return;
        }
        if (i2 == 2) {
            parcel.writeString(Feature.fromGeometry(geoJSONSourceData.getGeometry()).toJson());
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            }
            parcel.writeString(geoJSONSourceData.getString());
        } else {
            parcel.writeInt(geoJSONSourceData.getList().size());
            List<Feature> list = geoJSONSourceData.getList();
            list.getClass();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeString(((Feature) it.next()).toJson());
            }
        }
    }
}
