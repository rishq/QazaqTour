package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lj60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        ArrayList arrayListJ0 = null;
        String strF0 = null;
        ArrayList arrayListJ1 = null;
        String strF1 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                arrayListJ0 = al6.j0(parcel, i, ActivityTransition.CREATOR);
            } else if (c == 2) {
                strF0 = al6.f0(i, parcel);
            } else if (c == 3) {
                arrayListJ1 = al6.j0(parcel, i, ClientIdentity.CREATOR);
            } else if (c != 4) {
                al6.T0(i, parcel);
            } else {
                strF1 = al6.f0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new ActivityTransitionRequest(arrayListJ0, strF0, arrayListJ1, strF1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ActivityTransitionRequest[i];
    }
}
