package com.qazaqtour.byot.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.hza;
import defpackage.jg3;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/qazaqtour/byot/ui/navigation/GetFlyoverIntentProvider$CustomRouteFlyoverArgs", "Landroid/os/Parcelable;", "custom-route-editor-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class GetFlyoverIntentProvider$CustomRouteFlyoverArgs implements Parcelable {
    public static final Parcelable.Creator<GetFlyoverIntentProvider$CustomRouteFlyoverArgs> CREATOR = new a();
    public final Long b;
    public final String c;
    public final String d;
    public final double e;
    public final String f;
    public final String g;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<GetFlyoverIntentProvider$CustomRouteFlyoverArgs> {
        @Override // android.os.Parcelable.Creator
        public final GetFlyoverIntentProvider$CustomRouteFlyoverArgs createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GetFlyoverIntentProvider$CustomRouteFlyoverArgs(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final GetFlyoverIntentProvider$CustomRouteFlyoverArgs[] newArray(int i) {
            return new GetFlyoverIntentProvider$CustomRouteFlyoverArgs[i];
        }
    }

    public GetFlyoverIntentProvider$CustomRouteFlyoverArgs(Long l, String str, String str2, double d, String str3, String str4) {
        d6e.z(str, str2, str3, str4);
        this.b = l;
        this.c = str;
        this.d = str2;
        this.e = d;
        this.f = str3;
        this.g = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetFlyoverIntentProvider$CustomRouteFlyoverArgs)) {
            return false;
        }
        GetFlyoverIntentProvider$CustomRouteFlyoverArgs getFlyoverIntentProvider$CustomRouteFlyoverArgs = (GetFlyoverIntentProvider$CustomRouteFlyoverArgs) obj;
        return Intrinsics.f(this.b, getFlyoverIntentProvider$CustomRouteFlyoverArgs.b) && Intrinsics.f(this.c, getFlyoverIntentProvider$CustomRouteFlyoverArgs.c) && Intrinsics.f(this.d, getFlyoverIntentProvider$CustomRouteFlyoverArgs.d) && Double.compare(this.e, getFlyoverIntentProvider$CustomRouteFlyoverArgs.e) == 0 && Intrinsics.f(this.f, getFlyoverIntentProvider$CustomRouteFlyoverArgs.f) && Intrinsics.f(this.g, getFlyoverIntentProvider$CustomRouteFlyoverArgs.g);
    }

    public final int hashCode() {
        Long l = this.b;
        return this.g.hashCode() + fbu.a(jg3.a(this.e, fbu.a(fbu.a((l == null ? 0 : l.hashCode()) * 31, 31, this.c), 31, this.d), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("CustomRouteFlyoverArgs(routeCanonicalId=", this.b, ", routeName=", this.c, ", routeLocation=");
        sbG.append(this.d);
        sbG.append(", length=");
        sbG.append(this.e);
        rr4.B(sbG, ", locationPolyline=", this.f, ", smoothedElevationPolyline=", this.g);
        sbG.append(")");
        return sbG.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Long l = this.b;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeDouble(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
    }
}
