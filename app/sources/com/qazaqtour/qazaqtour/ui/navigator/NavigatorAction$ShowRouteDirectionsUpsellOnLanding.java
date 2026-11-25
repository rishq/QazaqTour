package com.qazaqtour.qazaqtour.ui.navigator;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.f0m;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"com/qazaqtour/qazaqtour/ui/navigator/NavigatorAction$ShowRouteDirectionsUpsellOnLanding", "Lf0m;", "Landroid/os/Parcelable;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NavigatorAction$ShowRouteDirectionsUpsellOnLanding extends f0m implements Parcelable {
    public static final NavigatorAction$ShowRouteDirectionsUpsellOnLanding b = new NavigatorAction$ShowRouteDirectionsUpsellOnLanding();
    public static final Parcelable.Creator<NavigatorAction$ShowRouteDirectionsUpsellOnLanding> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<NavigatorAction$ShowRouteDirectionsUpsellOnLanding> {
        @Override // android.os.Parcelable.Creator
        public final NavigatorAction$ShowRouteDirectionsUpsellOnLanding createFromParcel(Parcel parcel) {
            parcel.getClass();
            parcel.readInt();
            return NavigatorAction$ShowRouteDirectionsUpsellOnLanding.b;
        }

        @Override // android.os.Parcelable.Creator
        public final NavigatorAction$ShowRouteDirectionsUpsellOnLanding[] newArray(int i) {
            return new NavigatorAction$ShowRouteDirectionsUpsellOnLanding[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(1);
    }
}
