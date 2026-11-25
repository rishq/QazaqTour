package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzbwk;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eo40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        ArrayList arrayListH0 = null;
        ArrayList arrayListH1 = null;
        boolean zC0 = false;
        boolean zC1 = false;
        boolean zC2 = false;
        boolean zC3 = false;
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
                    zC0 = al6.C0(i, parcel);
                    break;
                case 5:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 6:
                    arrayListH0 = al6.h0(i, parcel);
                    break;
                case 7:
                    zC2 = al6.C0(i, parcel);
                    break;
                case '\b':
                    zC3 = al6.C0(i, parcel);
                    break;
                case '\t':
                    arrayListH1 = al6.h0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzbwk(strF0, strF1, zC0, zC1, arrayListH0, zC2, zC3, arrayListH1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbwk[i];
    }
}
