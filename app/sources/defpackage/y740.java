package defpackage;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.overlay.zzc;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y740 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        boolean zC0 = false;
        String strF0 = null;
        String strF1 = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        Intent intent = null;
        IBinder iBinderF0 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 3:
                    strF1 = al6.f0(i, parcel);
                    break;
                case 4:
                    strF2 = al6.f0(i, parcel);
                    break;
                case 5:
                    strF3 = al6.f0(i, parcel);
                    break;
                case 6:
                    strF4 = al6.f0(i, parcel);
                    break;
                case 7:
                    strF5 = al6.f0(i, parcel);
                    break;
                case '\b':
                    strF6 = al6.f0(i, parcel);
                    break;
                case '\t':
                    intent = (Intent) al6.e0(parcel, i, Intent.CREATOR);
                    break;
                case '\n':
                    iBinderF0 = al6.F0(i, parcel);
                    break;
                case 11:
                    zC0 = al6.C0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzc(strF0, strF1, strF2, strF3, strF4, strF5, strF6, intent, iBinderF0, zC0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzc[i];
    }
}
