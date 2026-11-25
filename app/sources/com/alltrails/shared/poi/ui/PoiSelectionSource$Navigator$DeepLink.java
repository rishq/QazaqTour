package com.alltrails.shared.poi.ui;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.hqq;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"com/alltrails/shared/poi/ui/PoiSelectionSource$Navigator$DeepLink", "", "Landroid/os/Parcelable;", "PushNotification", "TrailDetailsPage", "Lcom/alltrails/shared/poi/ui/PoiSelectionSource$Navigator$DeepLink$PushNotification;", "Lcom/alltrails/shared/poi/ui/PoiSelectionSource$Navigator$DeepLink$TrailDetailsPage;", "shared-poi-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface PoiSelectionSource$Navigator$DeepLink extends hqq, Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/shared/poi/ui/PoiSelectionSource$Navigator$DeepLink$PushNotification;", "Lcom/alltrails/shared/poi/ui/PoiSelectionSource$Navigator$DeepLink;", "shared-poi-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class PushNotification implements PoiSelectionSource$Navigator$DeepLink {
        public static final PushNotification b = new PushNotification();
        public static final Parcelable.Creator<PushNotification> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<PushNotification> {
            @Override // android.os.Parcelable.Creator
            public final PushNotification createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return PushNotification.b;
            }

            @Override // android.os.Parcelable.Creator
            public final PushNotification[] newArray(int i) {
                return new PushNotification[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PushNotification);
        }

        public final int hashCode() {
            return -1438971393;
        }

        public final String toString() {
            return "PushNotification";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/shared/poi/ui/PoiSelectionSource$Navigator$DeepLink$TrailDetailsPage;", "Lcom/alltrails/shared/poi/ui/PoiSelectionSource$Navigator$DeepLink;", "shared-poi-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class TrailDetailsPage implements PoiSelectionSource$Navigator$DeepLink {
        public static final TrailDetailsPage b = new TrailDetailsPage();
        public static final Parcelable.Creator<TrailDetailsPage> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<TrailDetailsPage> {
            @Override // android.os.Parcelable.Creator
            public final TrailDetailsPage createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return TrailDetailsPage.b;
            }

            @Override // android.os.Parcelable.Creator
            public final TrailDetailsPage[] newArray(int i) {
                return new TrailDetailsPage[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TrailDetailsPage);
        }

        public final int hashCode() {
            return 734560997;
        }

        public final String toString() {
            return "TrailDetailsPage";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }
}
