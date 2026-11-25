package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cp30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        int iG0 = -1;
        int iG1 = 0;
        int iG2 = 0;
        int iG3 = 0;
        int iG4 = 0;
        String strF0 = null;
        String strF1 = null;
        long jH0 = 0;
        long jH1 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG1 = al6.G0(i, parcel);
                    break;
                case 2:
                    iG2 = al6.G0(i, parcel);
                    break;
                case 3:
                    iG3 = al6.G0(i, parcel);
                    break;
                case 4:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 5:
                    jH1 = al6.H0(i, parcel);
                    break;
                case 6:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 7:
                    strF1 = al6.f0(i, parcel);
                    break;
                case '\b':
                    iG4 = al6.G0(i, parcel);
                    break;
                case '\t':
                    iG0 = al6.G0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new MethodInvocation(iG1, iG2, iG3, jH0, jH1, strF0, strF1, iG4, iG0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
