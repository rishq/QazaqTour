package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zaw;
import com.google.android.gms.common.internal.zay;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xn30 extends o7g implements l1f, m1f {
    public static final xm30 k = eo30.a;
    public final Context d;
    public final Handler e;
    public final xm30 f;
    public final Set g;
    public final jq4 h;
    public taw i;
    public d9b j;

    public xn30(Context context, Handler handler, jq4 jq4Var) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
        this.d = context;
        this.e = handler;
        this.h = jq4Var;
        this.g = jq4Var.a;
        this.f = k;
    }

    public final void E3(zak zakVar) {
        this.e.post(new g050(this, zakVar, false, (byte) 8));
    }

    public final void a4(d9b d9bVar) {
        taw tawVar = this.i;
        if (tawVar != null) {
            tawVar.disconnect();
        }
        Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
        jq4 jq4Var = this.h;
        jq4Var.g = numValueOf;
        Handler handler = this.e;
        this.i = (taw) this.f.buildClient(this.d, handler.getLooper(), jq4Var, (Object) jq4Var.f, (l1f) this, (m1f) this);
        this.j = d9bVar;
        Set set = this.g;
        if (set == null || set.isEmpty()) {
            handler.post(new v31(this, (byte) 14));
            return;
        }
        taw tawVar2 = this.i;
        tawVar2.getClass();
        tawVar2.connect(new xi50(tawVar2));
    }

    public final void b4() {
        taw tawVar = this.i;
        if (tawVar != null) {
            tawVar.disconnect();
        }
    }

    public final void c4(zak zakVar) {
        Set set;
        ConnectionResult connectionResult = zakVar.c;
        if (connectionResult.isSuccess()) {
            zay zayVar = zakVar.d;
            cn1.x(zayVar);
            ConnectionResult connectionResult2 = zayVar.d;
            if (!connectionResult2.isSuccess()) {
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(connectionResult2)), new Exception());
                this.j.n(connectionResult2);
                this.i.disconnect();
                return;
            }
            d9b d9bVar = this.j;
            IBinder iBinder = zayVar.c;
            z5g z5gVarN3 = iBinder == null ? null : r9.n3(iBinder);
            d9bVar.getClass();
            if (z5gVarN3 == null || (set = this.g) == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                d9bVar.n(new ConnectionResult(4, null, null));
            } else {
                d9bVar.e = z5gVarN3;
                d9bVar.f = set;
                if (d9bVar.b) {
                    ((qh1) d9bVar.c).getRemoteService(z5gVarN3, set);
                }
            }
        } else {
            this.j.n(connectionResult);
        }
        this.i.disconnect();
    }

    public final /* synthetic */ wn30 d4() {
        return this.j;
    }

    @Override // defpackage.l06
    public final void g0(int i) {
        d9b d9bVar = this.j;
        hn30 hn30Var = (hn30) ((o1f) d9bVar.g).k.get((ti1) d9bVar.d);
        if (hn30Var != null) {
            if (hn30Var.j) {
                hn30Var.k(new ConnectionResult(17, null, null));
            } else {
                hn30Var.g0(i);
            }
        }
    }

    @Override // defpackage.l06
    public final void i1() {
        taw tawVar = this.i;
        tawVar.getClass();
        try {
            tawVar.b.getClass();
            Account account = new Account(m33.DEFAULT_ACCOUNT, "com.google");
            GoogleSignInAccount googleSignInAccountB = m33.DEFAULT_ACCOUNT.equals(account.name) ? eax.a(tawVar.getContext()).b() : null;
            Integer num = tawVar.d;
            cn1.x(num);
            zaw zawVar = new zaw(2, account, num.intValue(), googleSignInAccountB);
            io30 io30Var = (io30) tawVar.getService();
            zai zaiVar = new zai(1, zawVar);
            io30Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(io30Var.d);
            int i = rn30.a;
            parcelObtain.writeInt(1);
            zaiVar.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                io30Var.c.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                E3(new zak(1, new ConnectionResult(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // defpackage.s4o
    public final void l0(ConnectionResult connectionResult) {
        this.j.n(connectionResult);
    }
}
