package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzon;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ks30 implements Parcelable.Creator<zzae> {
    @Override // android.os.Parcelable.Creator
    public final zzae createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        zzon zzonVar = null;
        String strF2 = null;
        zzbf zzbfVar = null;
        zzbf zzbfVar2 = null;
        zzbf zzbfVar3 = null;
        long jH0 = 0;
        long jH1 = 0;
        long jH2 = 0;
        boolean zC0 = false;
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
                    zzonVar = (zzon) al6.e0(parcel, i, zzon.CREATOR);
                    break;
                case 5:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 6:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 7:
                    strF2 = al6.f0(i, parcel);
                    break;
                case '\b':
                    zzbfVar = (zzbf) al6.e0(parcel, i, zzbf.CREATOR);
                    break;
                case '\t':
                    jH1 = al6.H0(i, parcel);
                    break;
                case '\n':
                    zzbfVar2 = (zzbf) al6.e0(parcel, i, zzbf.CREATOR);
                    break;
                case 11:
                    jH2 = al6.H0(i, parcel);
                    break;
                case '\f':
                    zzbfVar3 = (zzbf) al6.e0(parcel, i, zzbf.CREATOR);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzae(strF0, strF1, zzonVar, jH0, zC0, strF2, zzbfVar, jH1, zzbfVar2, jH2, zzbfVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzae[] newArray(int i) {
        return new zzae[i];
    }
}
