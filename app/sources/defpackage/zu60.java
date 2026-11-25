package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.zzl;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zu60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        boolean zC0 = false;
        boolean zC1 = false;
        boolean zC2 = false;
        int iG0 = 0;
        boolean zC3 = false;
        boolean zC4 = false;
        boolean zC5 = false;
        float fE0 = 0.0f;
        String strF0 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 3:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 4:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 5:
                    zC2 = al6.C0(i, parcel);
                    break;
                case 6:
                    fE0 = al6.E0(i, parcel);
                    break;
                case 7:
                    iG0 = al6.G0(i, parcel);
                    break;
                case '\b':
                    zC3 = al6.C0(i, parcel);
                    break;
                case '\t':
                    zC4 = al6.C0(i, parcel);
                    break;
                case '\n':
                    zC5 = al6.C0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzl(zC0, zC1, strF0, zC2, fE0, iG0, zC3, zC4, zC5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzl[i];
    }
}
