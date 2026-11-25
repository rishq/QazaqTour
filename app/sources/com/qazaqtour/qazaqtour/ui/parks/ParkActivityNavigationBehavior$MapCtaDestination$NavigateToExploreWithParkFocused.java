package com.qazaqtour.qazaqtour.ui.parks;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/qazaqtour/qazaqtour/ui/parks/ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused implements ParkActivityNavigationBehavior {
    public static final ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused b = new ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused();
    public static final Parcelable.Creator<ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused> {
        @Override // android.os.Parcelable.Creator
        public final ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused createFromParcel(Parcel parcel) {
            parcel.getClass();
            parcel.readInt();
            return ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused.b;
        }

        @Override // android.os.Parcelable.Creator
        public final ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused[] newArray(int i) {
            return new ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ParkActivityNavigationBehavior$MapCtaDestination$NavigateToExploreWithParkFocused);
    }

    public final int hashCode() {
        return -1544909583;
    }

    public final String toString() {
        return "NavigateToExploreWithParkFocused";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(1);
    }
}
