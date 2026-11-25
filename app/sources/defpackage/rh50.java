package defpackage;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzed;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rh50 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        IBinder iBinderF0 = null;
        IBinder iBinderF1 = null;
        PendingIntent pendingIntent = null;
        String strF0 = null;
        int iG0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iG0 = al6.G0(i, parcel);
            } else if (c == 2) {
                iBinderF0 = al6.F0(i, parcel);
            } else if (c == 3) {
                iBinderF1 = al6.F0(i, parcel);
            } else if (c == 4) {
                pendingIntent = (PendingIntent) al6.e0(parcel, i, PendingIntent.CREATOR);
            } else if (c != 6) {
                al6.T0(i, parcel);
            } else {
                strF0 = al6.f0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new zzed(iG0, iBinderF0, iBinderF1, pendingIntent, strF0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzed[i];
    }
}
