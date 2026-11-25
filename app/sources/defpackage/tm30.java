package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tm30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        Bundle bundleB0 = null;
        int iG0 = 0;
        int iG1 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iG0 = al6.G0(i, parcel);
            } else if (c == 2) {
                iG1 = al6.G0(i, parcel);
            } else if (c != 3) {
                al6.T0(i, parcel);
            } else {
                bundleB0 = al6.b0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new GoogleSignInOptionsExtensionParcelable(iG0, iG1, bundleB0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInOptionsExtensionParcelable[i];
    }
}
