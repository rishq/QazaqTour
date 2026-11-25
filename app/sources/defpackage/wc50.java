package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.zzdw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wc50 implements Parcelable.Creator<zzdw> {
    @Override // android.os.Parcelable.Creator
    public final zzdw createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        long jH0 = 0;
        long jH1 = 0;
        boolean zC0 = false;
        String strF0 = null;
        String strF1 = null;
        String strF2 = null;
        Bundle bundleB0 = null;
        String strF3 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 2:
                    jH1 = al6.H0(i, parcel);
                    break;
                case 3:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 4:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 5:
                    strF1 = al6.f0(i, parcel);
                    break;
                case 6:
                    strF2 = al6.f0(i, parcel);
                    break;
                case 7:
                    bundleB0 = al6.b0(i, parcel);
                    break;
                case '\b':
                    strF3 = al6.f0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzdw(jH0, jH1, zC0, strF0, strF1, strF2, bundleB0, strF3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzdw[] newArray(int i) {
        return new zzdw[i];
    }
}
