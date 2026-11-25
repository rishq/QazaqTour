package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.zzf;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pf50 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        ArrayList arrayListH0 = null;
        zzf zzfVar = null;
        boolean zC0 = true;
        int iG0 = 0;
        int iG1 = 0;
        boolean zC1 = false;
        boolean zC2 = false;
        boolean zC3 = false;
        int iG2 = 0;
        boolean zC4 = false;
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
                    iG0 = al6.G0(i, parcel);
                    break;
                case 5:
                    iG1 = al6.G0(i, parcel);
                    break;
                case 6:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 7:
                    zC2 = al6.C0(i, parcel);
                    break;
                case '\b':
                    strF2 = al6.f0(i, parcel);
                    break;
                case '\t':
                    zC3 = al6.C0(i, parcel);
                    break;
                case '\n':
                    strF3 = al6.f0(i, parcel);
                    break;
                case 11:
                    strF4 = al6.f0(i, parcel);
                    break;
                case '\f':
                    iG2 = al6.G0(i, parcel);
                    break;
                case '\r':
                    arrayListH0 = al6.h0(i, parcel);
                    break;
                case 14:
                    zC4 = al6.C0(i, parcel);
                    break;
                case 15:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 16:
                    zzfVar = (zzf) al6.e0(parcel, i, zzf.CREATOR);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new ConnectionConfiguration(strF0, strF1, iG0, iG1, zC1, zC2, strF2, zC3, strF3, strF4, iG2, arrayListH0, zC4, zC0, zzfVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionConfiguration[i];
    }
}
