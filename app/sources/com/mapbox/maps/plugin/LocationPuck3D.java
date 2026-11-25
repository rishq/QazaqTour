package com.mapbox.maps.plugin;

import android.os.Parcel;
import android.os.Parcelable;
import ch.qos.logback.core.CoreConstants;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.h18;
import defpackage.h7l;
import defpackage.p6l;
import defpackage.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/mapbox/maps/plugin/LocationPuck3D;", "Lcom/mapbox/maps/plugin/LocationPuck;", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LocationPuck3D extends LocationPuck {
    public static final Parcelable.Creator<LocationPuck3D> CREATOR = new a();
    public final String b;
    public final List c;
    public final float d;
    public final List e;
    public final String f;
    public final List g;
    public final List h;
    public final boolean i;
    public final boolean j;
    public final h7l k;
    public final float l;
    public final String m;
    public final String n;
    public final String o;
    public final int p;
    public final String q;
    public final float r;
    public final String s;
    public final List t;
    public final List u;
    public final p6l v;
    public final String w;
    public final String x;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<LocationPuck3D> {
        @Override // android.os.Parcelable.Creator
        public final LocationPuck3D createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(Float.valueOf(parcel.readFloat()));
            }
            float f = parcel.readFloat();
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(Float.valueOf(parcel.readFloat()));
            }
            String string2 = parcel.readString();
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(Float.valueOf(parcel.readFloat()));
            }
            int i7 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList4.add(Float.valueOf(parcel.readFloat()));
            }
            return new LocationPuck3D(string, arrayList, f, arrayList2, string2, arrayList3, arrayList4, parcel.readInt() != 0, parcel.readInt() != 0, h7l.valueOf(parcel.readString()), parcel.readFloat(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readFloat(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList(), p6l.valueOf(parcel.readString()), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final LocationPuck3D[] newArray(int i) {
            return new LocationPuck3D[i];
        }
    }

    public LocationPuck3D(String str, List list, float f, List list2, String str2, List list3, List list4, boolean z, boolean z2, h7l h7lVar, float f2, String str3, String str4, String str5, int i, String str6, float f3, String str7, List list5, List list6, p6l p6lVar, String str8, String str9) {
        str.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        h7lVar.getClass();
        list5.getClass();
        list6.getClass();
        p6lVar.getClass();
        str8.getClass();
        this.b = str;
        this.c = list;
        this.d = f;
        this.e = list2;
        this.f = str2;
        this.g = list3;
        this.h = list4;
        this.i = z;
        this.j = z2;
        this.k = h7lVar;
        this.l = f2;
        this.m = str3;
        this.n = str4;
        this.o = str5;
        this.p = i;
        this.q = str6;
        this.r = f3;
        this.s = str7;
        this.t = list5;
        this.u = list6;
        this.v = p6lVar;
        this.w = str8;
        this.x = str9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationPuck3D)) {
            return false;
        }
        LocationPuck3D locationPuck3D = (LocationPuck3D) obj;
        return Intrinsics.f(this.b, locationPuck3D.b) && Intrinsics.f(this.c, locationPuck3D.c) && Float.compare(this.d, locationPuck3D.d) == 0 && Intrinsics.f(this.e, locationPuck3D.e) && Intrinsics.f(this.f, locationPuck3D.f) && Intrinsics.f(this.g, locationPuck3D.g) && Intrinsics.f(this.h, locationPuck3D.h) && this.i == locationPuck3D.i && this.j == locationPuck3D.j && this.k == locationPuck3D.k && Float.compare(this.l, locationPuck3D.l) == 0 && Intrinsics.f(this.m, locationPuck3D.m) && Intrinsics.f(this.n, locationPuck3D.n) && Intrinsics.f(this.o, locationPuck3D.o) && this.p == locationPuck3D.p && Intrinsics.f(this.q, locationPuck3D.q) && Float.compare(this.r, locationPuck3D.r) == 0 && Intrinsics.f(this.s, locationPuck3D.s) && Intrinsics.f(this.t, locationPuck3D.t) && Intrinsics.f(this.u, locationPuck3D.u) && this.v == locationPuck3D.v && Intrinsics.f(this.w, locationPuck3D.w) && Intrinsics.f(this.x, locationPuck3D.x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final int hashCode() {
        int iB = fbu.b(h18.b(fbu.b(this.b.hashCode() * 31, 31, this.c), this.d, 31), 31, this.e);
        String str = this.f;
        int iB2 = fbu.b(fbu.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.g), 31, this.h);
        boolean z = this.i;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        int i = (iB2 + r4) * 31;
        boolean z2 = this.j;
        int iB3 = h18.b((this.k.hashCode() + ((i + (z2 ? 1 : z2)) * 31)) * 31, this.l, 31);
        String str2 = this.m;
        int iHashCode = (iB3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.n;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.o;
        int iA = d6e.a(this.p, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.q;
        int iB4 = h18.b((iA + (str5 == null ? 0 : str5.hashCode())) * 31, this.r, 31);
        String str6 = this.s;
        int iA2 = fbu.a((this.v.hashCode() + fbu.b(fbu.b((iB4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.t), 31, this.u)) * 31, 31, this.w);
        String str7 = this.x;
        return iA2 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationPuck3D(modelUri=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append(this.c);
        sb.append(", modelOpacity=");
        sb.append(this.d);
        sb.append(", modelScale=");
        sb.append(this.e);
        sb.append(", modelScaleExpression=");
        sb.append(this.f);
        sb.append(", modelTranslation=");
        sb.append(this.g);
        sb.append(", modelRotation=");
        sb.append(this.h);
        sb.append(", modelCastShadows=");
        sb.append(this.i);
        sb.append(", modelReceiveShadows=");
        sb.append(this.j);
        sb.append(", modelScaleMode=");
        sb.append(this.k);
        sb.append(", modelEmissiveStrength=");
        sb.append(this.l);
        sb.append(", modelEmissiveStrengthExpression=");
        sb.append(this.m);
        sb.append(", modelOpacityExpression=");
        sb.append(this.n);
        sb.append(", modelRotationExpression=");
        sb.append(this.o);
        sb.append(", modelColor=");
        sb.append(this.p);
        sb.append(", modelColorExpression=");
        sb.append(this.q);
        sb.append(", modelColorMixIntensity=");
        sb.append(this.r);
        sb.append(", modelColorMixIntensityExpression=");
        sb.append(this.s);
        sb.append(", materialOverrides=");
        sb.append(this.t);
        sb.append(", nodeOverrides=");
        sb.append(this.u);
        sb.append(", modelElevationReference=");
        sb.append(this.v);
        sb.append(", modelColorUseTheme=");
        sb.append(this.w);
        sb.append(", modelColorUseThemeExpression=");
        return u.o(sb, this.x, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b);
        List list = this.c;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            parcel.writeFloat(((Number) it.next()).floatValue());
        }
        parcel.writeFloat(this.d);
        List list2 = this.e;
        parcel.writeInt(list2.size());
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            parcel.writeFloat(((Number) it2.next()).floatValue());
        }
        parcel.writeString(this.f);
        List list3 = this.g;
        parcel.writeInt(list3.size());
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            parcel.writeFloat(((Number) it3.next()).floatValue());
        }
        List list4 = this.h;
        parcel.writeInt(list4.size());
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            parcel.writeFloat(((Number) it4.next()).floatValue());
        }
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeString(this.k.name());
        parcel.writeFloat(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeInt(this.p);
        parcel.writeString(this.q);
        parcel.writeFloat(this.r);
        parcel.writeString(this.s);
        parcel.writeStringList(this.t);
        parcel.writeStringList(this.u);
        parcel.writeString(this.v.name());
        parcel.writeString(this.w);
        parcel.writeString(this.x);
    }
}
