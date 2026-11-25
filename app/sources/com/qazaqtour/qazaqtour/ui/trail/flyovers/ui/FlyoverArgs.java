package com.qazaqtour.qazaqtour.ui.trail.flyovers.ui;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.hza;
import defpackage.jg3;
import defpackage.rr4;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs;", "Landroid/os/Parcelable;", "Trail", "CustomRoute", "TemporaryCustomRoute", "Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs$CustomRoute;", "Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs$TemporaryCustomRoute;", "Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs$Trail;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class FlyoverArgs implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs$CustomRoute;", "Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class CustomRoute extends FlyoverArgs {
        public static final Parcelable.Creator<CustomRoute> CREATOR = new a();
        public final long b;
        public final String c;
        public final String d;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<CustomRoute> {
            @Override // android.os.Parcelable.Creator
            public final CustomRoute createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new CustomRoute(parcel.readLong(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final CustomRoute[] newArray(int i) {
                return new CustomRoute[i];
            }
        }

        public CustomRoute(long j, String str, String str2) {
            str.getClass();
            str2.getClass();
            this.b = j;
            this.c = str;
            this.d = str2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CustomRoute)) {
                return false;
            }
            CustomRoute customRoute = (CustomRoute) obj;
            return this.b == customRoute.b && Intrinsics.f(this.c, customRoute.c) && Intrinsics.f(this.d, customRoute.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + fbu.a(Long.hashCode(this.b) * 31, 31, this.c);
        }

        public final String toString() {
            return u.q(rr4.s(this.b, "CustomRoute(routeCanonicalId=", ", routeName=", this.c), ", routeLocation=", this.d, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeLong(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs$TemporaryCustomRoute;", "Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class TemporaryCustomRoute extends FlyoverArgs {
        public static final Parcelable.Creator<TemporaryCustomRoute> CREATOR = new a();
        public final Long b;
        public final String c;
        public final String d;
        public final double e;
        public final String f;
        public final String g;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<TemporaryCustomRoute> {
            @Override // android.os.Parcelable.Creator
            public final TemporaryCustomRoute createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new TemporaryCustomRoute(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final TemporaryCustomRoute[] newArray(int i) {
                return new TemporaryCustomRoute[i];
            }
        }

        public TemporaryCustomRoute(Long l, String str, String str2, double d, String str3, String str4) {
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
            if (!(obj instanceof TemporaryCustomRoute)) {
                return false;
            }
            TemporaryCustomRoute temporaryCustomRoute = (TemporaryCustomRoute) obj;
            return Intrinsics.f(this.b, temporaryCustomRoute.b) && Intrinsics.f(this.c, temporaryCustomRoute.c) && Intrinsics.f(this.d, temporaryCustomRoute.d) && Double.compare(this.e, temporaryCustomRoute.e) == 0 && Intrinsics.f(this.f, temporaryCustomRoute.f) && Intrinsics.f(this.g, temporaryCustomRoute.g);
        }

        public final int hashCode() {
            Long l = this.b;
            return this.g.hashCode() + fbu.a(jg3.a(this.e, fbu.a(fbu.a((l == null ? 0 : l.hashCode()) * 31, 31, this.c), 31, this.d), 31), 31, this.f);
        }

        public final String toString() {
            StringBuilder sbG = hza.g("TemporaryCustomRoute(routeCanonicalId=", this.b, ", routeName=", this.c, ", routeLocation=");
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

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs$Trail;", "Lcom/qazaqtour/qazaqtour/ui/trail/flyovers/ui/FlyoverArgs;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Trail extends FlyoverArgs {
        public static final Parcelable.Creator<Trail> CREATOR = new a();
        public final long b;
        public final String c;
        public final String d;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Trail> {
            @Override // android.os.Parcelable.Creator
            public final Trail createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Trail(parcel.readLong(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final Trail[] newArray(int i) {
                return new Trail[i];
            }
        }

        public Trail(long j, String str, String str2) {
            str.getClass();
            str2.getClass();
            this.b = j;
            this.c = str;
            this.d = str2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Trail)) {
                return false;
            }
            Trail trail = (Trail) obj;
            return this.b == trail.b && Intrinsics.f(this.c, trail.c) && Intrinsics.f(this.d, trail.d);
        }

        public final int hashCode() {
            return this.d.hashCode() + fbu.a(Long.hashCode(this.b) * 31, 31, this.c);
        }

        public final String toString() {
            return u.q(rr4.s(this.b, "Trail(trailRemoteId=", ", trailName=", this.c), ", trailLocation=", this.d, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeLong(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
        }
    }
}
