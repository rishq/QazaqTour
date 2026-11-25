package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.internal.zzb;
import com.google.android.gms.wearable.internal.zzcl;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qx40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        ArrayList arrayListJ0 = null;
        int iG0 = 0;
        boolean zC0 = false;
        boolean zC1 = false;
        boolean zC2 = false;
        boolean zC3 = false;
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
                    zC1 = al6.C0(i, parcel);
                    break;
                case 4:
                    zC2 = al6.C0(i, parcel);
                    break;
                case 5:
                    zC3 = al6.C0(i, parcel);
                    break;
                case 6:
                    arrayListJ0 = al6.j0(parcel, i, zzb.CREATOR);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzcl(iG0, zC0, zC1, zC2, zC3, arrayListJ0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzcl[i];
    }
}
