package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r9 extends dn30 implements z5g {
    public static Account E3(z5g z5gVar) {
        if (z5gVar == null) {
            return null;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            c270 c270Var = (c270) z5gVar;
            Parcel parcelL0 = c270Var.l0(2, c270Var.E1());
            Account account = (Account) pq40.a(parcelL0, Account.CREATOR);
            parcelL0.recycle();
            return account;
        } catch (RemoteException unused) {
            Log.w("AccountAccessor", "Remote account accessor probably died");
            return null;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public static z5g n3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        return iInterfaceQueryLocalInterface instanceof z5g ? (z5g) iInterfaceQueryLocalInterface : new c270(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 0);
    }
}
