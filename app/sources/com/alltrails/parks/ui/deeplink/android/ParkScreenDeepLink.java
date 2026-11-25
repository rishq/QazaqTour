package com.alltrails.parks.ui.deeplink.android;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/alltrails/parks/ui/deeplink/android/ParkScreenDeepLink;", "Landroid/os/Parcelable;", "General", "Lcom/alltrails/parks/ui/deeplink/android/ParkScreenDeepLink$General;", "parks-ui-deeplink-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ParkScreenDeepLink extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/parks/ui/deeplink/android/ParkScreenDeepLink$General;", "Lcom/alltrails/parks/ui/deeplink/android/ParkScreenDeepLink;", "parks-ui-deeplink-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class General implements ParkScreenDeepLink {
        public static final General b = new General();
        public static final Parcelable.Creator<General> CREATOR = new a();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<General> {
            @Override // android.os.Parcelable.Creator
            public final General createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return General.b;
            }

            @Override // android.os.Parcelable.Creator
            public final General[] newArray(int i) {
                return new General[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof General);
        }

        public final int hashCode() {
            return 1562497109;
        }

        public final String toString() {
            return "General";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }
}
