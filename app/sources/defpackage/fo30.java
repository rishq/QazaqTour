package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fo30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        ArrayList arrayListJ0 = null;
        ArrayList arrayListJ1 = null;
        Account account = null;
        String strF0 = null;
        String strF1 = null;
        String strF2 = null;
        int iG0 = 0;
        boolean zC0 = false;
        boolean zC1 = false;
        boolean zC2 = false;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 2:
                    arrayListJ1 = al6.j0(parcel, i, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) al6.e0(parcel, i, Account.CREATOR);
                    break;
                case 4:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 5:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 6:
                    zC2 = al6.C0(i, parcel);
                    break;
                case 7:
                    strF0 = al6.f0(i, parcel);
                    break;
                case '\b':
                    strF1 = al6.f0(i, parcel);
                    break;
                case '\t':
                    arrayListJ0 = al6.j0(parcel, i, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case '\n':
                    strF2 = al6.f0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new GoogleSignInOptions(iG0, arrayListJ1, account, zC0, zC1, zC2, strF0, strF1, GoogleSignInOptions.e0(arrayListJ0), strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
