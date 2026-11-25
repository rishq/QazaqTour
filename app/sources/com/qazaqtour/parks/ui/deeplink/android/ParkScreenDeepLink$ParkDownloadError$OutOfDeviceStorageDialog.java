package com.qazaqtour.parks.ui.deeplink.android;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\bÇ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/qazaqtour/parks/ui/deeplink/android/ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog", "", "parks-ui-deeplink-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog implements ParkScreenDeepLink {
    public static final ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog b = new ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog();
    public static final Parcelable.Creator<ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final class a implements Parcelable.Creator<ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog> {
        @Override // android.os.Parcelable.Creator
        public final ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog createFromParcel(Parcel parcel) {
            parcel.getClass();
            parcel.readInt();
            return ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog.b;
        }

        @Override // android.os.Parcelable.Creator
        public final ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog[] newArray(int i) {
            return new ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ParkScreenDeepLink$ParkDownloadError$OutOfDeviceStorageDialog);
    }

    public final int hashCode() {
        return 229070035;
    }

    public final String toString() {
        return "OutOfDeviceStorageDialog";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(1);
    }
}
