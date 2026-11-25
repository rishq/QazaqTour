package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.internal.zzjs;
import com.google.android.gms.wearable.internal.zzq;
import com.google.android.gms.wearable.internal.zzu;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w070 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        zzjs zzjsVar = null;
        String strF2 = null;
        String strF3 = null;
        Float fValueOf = null;
        zzu zzuVar = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 2:
                    strF1 = al6.f0(i, parcel);
                    break;
                case 3:
                    zzjsVar = (zzjs) al6.e0(parcel, i, zzjs.CREATOR);
                    break;
                case 4:
                    strF2 = al6.f0(i, parcel);
                    break;
                case 5:
                    strF3 = al6.f0(i, parcel);
                    break;
                case 6:
                    int iI0 = al6.I0(i, parcel);
                    if (iI0 != 0) {
                        al6.b1(parcel, iI0, 4);
                        fValueOf = Float.valueOf(parcel.readFloat());
                    } else {
                        fValueOf = null;
                    }
                    break;
                case 7:
                    zzuVar = (zzu) al6.e0(parcel, i, zzu.CREATOR);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzq(strF0, strF1, zzjsVar, strF2, strF3, fValueOf, zzuVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzq[i];
    }
}
