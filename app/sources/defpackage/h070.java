package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.zzp;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h070 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        boolean zC0 = false;
        boolean zC1 = false;
        boolean zC2 = false;
        boolean zC3 = false;
        boolean zC4 = false;
        String strF0 = null;
        IBinder iBinderF0 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 2:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 3:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 4:
                    iBinderF0 = al6.F0(i, parcel);
                    break;
                case 5:
                    zC2 = al6.C0(i, parcel);
                    break;
                case 6:
                    zC3 = al6.C0(i, parcel);
                    break;
                case 7:
                default:
                    al6.T0(i, parcel);
                    break;
                case '\b':
                    zC4 = al6.C0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzp(strF0, zC0, zC1, iBinderF0, zC2, zC3, zC4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzp[i];
    }
}
