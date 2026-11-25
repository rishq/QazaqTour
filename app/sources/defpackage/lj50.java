package defpackage;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzef;
import com.google.android.gms.internal.location.zzeh;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lj50 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        zzef zzefVar = null;
        IBinder iBinderF0 = null;
        IBinder iBinderF1 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderF2 = null;
        String strF0 = null;
        int iG0 = 1;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 2:
                    zzefVar = (zzef) al6.e0(parcel, i, zzef.CREATOR);
                    break;
                case 3:
                    iBinderF0 = al6.F0(i, parcel);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) al6.e0(parcel, i, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderF1 = al6.F0(i, parcel);
                    break;
                case 6:
                    iBinderF2 = al6.F0(i, parcel);
                    break;
                case 7:
                default:
                    al6.T0(i, parcel);
                    break;
                case '\b':
                    strF0 = al6.f0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzeh(iG0, zzefVar, iBinderF0, iBinderF1, pendingIntent, iBinderF2, strF0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzeh[i];
    }
}
