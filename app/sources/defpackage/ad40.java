package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.internal.ads.zzben;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ad40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        int iG0 = 0;
        boolean zC0 = false;
        int iG1 = 0;
        boolean zC1 = false;
        int iG2 = 0;
        boolean zC2 = false;
        int iG3 = 0;
        int iG4 = 0;
        boolean zC3 = false;
        int iG5 = 0;
        zzfx zzfxVar = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 2:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 3:
                    iG1 = al6.G0(i, parcel);
                    break;
                case 4:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 5:
                    iG2 = al6.G0(i, parcel);
                    break;
                case 6:
                    zzfxVar = (zzfx) al6.e0(parcel, i, zzfx.CREATOR);
                    break;
                case 7:
                    zC2 = al6.C0(i, parcel);
                    break;
                case '\b':
                    iG3 = al6.G0(i, parcel);
                    break;
                case '\t':
                    iG4 = al6.G0(i, parcel);
                    break;
                case '\n':
                    zC3 = al6.C0(i, parcel);
                    break;
                case 11:
                    iG5 = al6.G0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzben(iG0, zC0, iG1, zC1, iG2, zzfxVar, zC2, iG3, iG4, zC3, iG5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzben[i];
    }
}
