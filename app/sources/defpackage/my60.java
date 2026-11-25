package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zzon;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class my60 implements Parcelable.Creator<zzon> {
    @Override // android.os.Parcelable.Creator
    public final zzon createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        int iG0 = 0;
        String strF0 = null;
        Long lValueOf = null;
        Float fValueOf = null;
        String strF1 = null;
        String strF2 = null;
        Double dValueOf = null;
        long jH0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 2:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 3:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 4:
                    int iI0 = al6.I0(i, parcel);
                    if (iI0 != 0) {
                        al6.b1(parcel, iI0, 8);
                        lValueOf = Long.valueOf(parcel.readLong());
                    } else {
                        lValueOf = null;
                    }
                    break;
                case 5:
                    int iI1 = al6.I0(i, parcel);
                    if (iI1 != 0) {
                        al6.b1(parcel, iI1, 4);
                        fValueOf = Float.valueOf(parcel.readFloat());
                    } else {
                        fValueOf = null;
                    }
                    break;
                case 6:
                    strF1 = al6.f0(i, parcel);
                    break;
                case 7:
                    strF2 = al6.f0(i, parcel);
                    break;
                case '\b':
                    int iI2 = al6.I0(i, parcel);
                    if (iI2 != 0) {
                        al6.b1(parcel, iI2, 8);
                        dValueOf = Double.valueOf(parcel.readDouble());
                    } else {
                        dValueOf = null;
                    }
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzon(iG0, strF0, jH0, lValueOf, fValueOf, strF1, strF2, dValueOf);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzon[] newArray(int i) {
        return new zzon[i];
    }
}
