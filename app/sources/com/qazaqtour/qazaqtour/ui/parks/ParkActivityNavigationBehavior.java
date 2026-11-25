package com.qazaqtour.qazaqtour.ui.parks;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/parks/ParkActivityNavigationBehavior;", "Landroid/os/Parcelable;", "Default", "WelcomeToParkAutoDownload", "Lcom/qazaqtour/qazaqtour/ui/parks/ParkActivityNavigationBehavior$Default;", "Lcom/qazaqtour/qazaqtour/ui/parks/ParkActivityNavigationBehavior$WelcomeToParkAutoDownload;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ParkActivityNavigationBehavior extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/parks/ParkActivityNavigationBehavior$Default;", "Lcom/qazaqtour/qazaqtour/ui/parks/ParkActivityNavigationBehavior;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class Default implements ParkActivityNavigationBehavior {
        public static final Default b = new Default();
        public static final Parcelable.Creator<Default> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<Default> {
            @Override // android.os.Parcelable.Creator
            public final Default createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Default.b;
            }

            @Override // android.os.Parcelable.Creator
            public final Default[] newArray(int i) {
                return new Default[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Default);
        }

        public final int hashCode() {
            return -1257572348;
        }

        public final String toString() {
            return "Default";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/parks/ParkActivityNavigationBehavior$WelcomeToParkAutoDownload;", "Lcom/qazaqtour/qazaqtour/ui/parks/ParkActivityNavigationBehavior;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class WelcomeToParkAutoDownload implements ParkActivityNavigationBehavior {
        public static final WelcomeToParkAutoDownload b = new WelcomeToParkAutoDownload();
        public static final Parcelable.Creator<WelcomeToParkAutoDownload> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<WelcomeToParkAutoDownload> {
            @Override // android.os.Parcelable.Creator
            public final WelcomeToParkAutoDownload createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return WelcomeToParkAutoDownload.b;
            }

            @Override // android.os.Parcelable.Creator
            public final WelcomeToParkAutoDownload[] newArray(int i) {
                return new WelcomeToParkAutoDownload[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WelcomeToParkAutoDownload);
        }

        public final int hashCode() {
            return 1376807681;
        }

        public final String toString() {
            return "WelcomeToParkAutoDownload";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }
}
