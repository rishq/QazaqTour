package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.messaging.RemoteMessage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class tzs implements Parcelable.Creator<RemoteMessage> {
    @Override // android.os.Parcelable.Creator
    public final RemoteMessage createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        Bundle bundleB0 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            if (((char) i) != 2) {
                al6.T0(i, parcel);
            } else {
                bundleB0 = al6.b0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new RemoteMessage(bundleB0);
    }

    @Override // android.os.Parcelable.Creator
    public final RemoteMessage[] newArray(int i) {
        return new RemoteMessage[i];
    }
}
