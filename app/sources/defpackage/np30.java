package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class np30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strF1 = "";
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 4) {
                strF0 = al6.f0(i, parcel);
            } else if (c == 7) {
                googleSignInAccount = (GoogleSignInAccount) al6.e0(parcel, i, GoogleSignInAccount.CREATOR);
            } else if (c != '\b') {
                al6.T0(i, parcel);
            } else {
                strF1 = al6.f0(i, parcel);
            }
        }
        al6.n0(iZ0, parcel);
        return new SignInAccount(strF0, googleSignInAccount, strF1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SignInAccount[i];
    }
}
