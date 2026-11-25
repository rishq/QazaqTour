package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.zaw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ip30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        Account account = null;
        int iG0 = 0;
        int iG1 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iG0 = al6.G0(i, parcel);
            } else if (c == 2) {
                account = (Account) al6.e0(parcel, i, Account.CREATOR);
            } else if (c == 3) {
                iG1 = al6.G0(i, parcel);
            } else if (c != 4) {
                al6.T0(i, parcel);
            } else {
                googleSignInAccount = (GoogleSignInAccount) al6.e0(parcel, i, GoogleSignInAccount.CREATOR);
            }
        }
        al6.n0(iZ0, parcel);
        return new zaw(iG0, account, iG1, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zaw[i];
    }
}
