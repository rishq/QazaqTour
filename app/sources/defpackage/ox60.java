package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.internal.zzn;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ox60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        int iG0 = 0;
        byte bD0 = 0;
        byte bD1 = 0;
        byte bD2 = 0;
        byte bD3 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 3:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 4:
                    strF1 = al6.f0(i, parcel);
                    break;
                case 5:
                    strF2 = al6.f0(i, parcel);
                    break;
                case 6:
                    strF3 = al6.f0(i, parcel);
                    break;
                case 7:
                    strF4 = al6.f0(i, parcel);
                    break;
                case '\b':
                    strF5 = al6.f0(i, parcel);
                    break;
                case '\t':
                    bD0 = al6.D0(i, parcel);
                    break;
                case '\n':
                    bD1 = al6.D0(i, parcel);
                    break;
                case 11:
                    bD2 = al6.D0(i, parcel);
                    break;
                case '\f':
                    bD3 = al6.D0(i, parcel);
                    break;
                case '\r':
                    strF6 = al6.f0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzn(iG0, strF0, strF1, strF2, strF3, strF4, strF5, bD0, bD1, bD2, bD3, strF6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzn[i];
    }
}
