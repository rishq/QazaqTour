package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fn30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        String strF2 = null;
        String strF3 = null;
        Uri uri = null;
        String strF4 = null;
        String strF5 = null;
        ArrayList arrayListJ0 = null;
        String strF6 = null;
        String strF7 = null;
        long jH0 = 0;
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
                    strF2 = al6.f0(i, parcel);
                    break;
                case 5:
                    strF3 = al6.f0(i, parcel);
                    break;
                case 6:
                    uri = (Uri) al6.e0(parcel, i, Uri.CREATOR);
                    break;
                case 7:
                    strF4 = al6.f0(i, parcel);
                    break;
                case '\b':
                    jH0 = al6.H0(i, parcel);
                    break;
                case '\t':
                    strF5 = al6.f0(i, parcel);
                    break;
                case '\n':
                    arrayListJ0 = al6.j0(parcel, i, Scope.CREATOR);
                    break;
                case 11:
                    strF6 = al6.f0(i, parcel);
                    break;
                case '\f':
                    strF7 = al6.f0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new GoogleSignInAccount(strF0, strF1, strF2, strF3, uri, strF4, jH0, strF5, arrayListJ0, strF6, strF7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
