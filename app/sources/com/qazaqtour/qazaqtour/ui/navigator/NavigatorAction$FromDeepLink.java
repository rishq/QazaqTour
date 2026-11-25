package com.qazaqtour.qazaqtour.ui.navigator;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d6e;
import defpackage.f0m;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"com/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$FromDeepLink", "Lf0m;", "Landroid/os/Parcelable;", "TrailLoaded", "MapLoaded", "Lcom/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$FromDeepLink$MapLoaded;", "Lcom/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$FromDeepLink$TrailLoaded;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class NavigatorAction$FromDeepLink extends f0m implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$FromDeepLink$MapLoaded;", "Lcom/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$FromDeepLink;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapLoaded extends NavigatorAction$FromDeepLink {
        public static final Parcelable.Creator<MapLoaded> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<MapLoaded> {
            @Override // android.os.Parcelable.Creator
            public final MapLoaded createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new MapLoaded(parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final MapLoaded[] newArray(int i) {
                return new MapLoaded[i];
            }
        }

        public MapLoaded(long j) {
            this.b = j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MapLoaded) && this.b == ((MapLoaded) obj).b;
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        public final String toString() {
            return d6e.j(this.b, "MapLoaded(mapRemoteId=", ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeLong(this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$FromDeepLink$TrailLoaded;", "Lcom/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$FromDeepLink;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class TrailLoaded extends NavigatorAction$FromDeepLink {
        public static final Parcelable.Creator<TrailLoaded> CREATOR = new a();
        public final long b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<TrailLoaded> {
            @Override // android.os.Parcelable.Creator
            public final TrailLoaded createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new TrailLoaded(parcel.readLong());
            }

            @Override // android.os.Parcelable.Creator
            public final TrailLoaded[] newArray(int i) {
                return new TrailLoaded[i];
            }
        }

        public TrailLoaded(long j) {
            this.b = j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TrailLoaded) && this.b == ((TrailLoaded) obj).b;
        }

        public final int hashCode() {
            return Long.hashCode(this.b);
        }

        public final String toString() {
            return d6e.j(this.b, "TrailLoaded(trailId=", ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeLong(this.b);
        }
    }
}
