package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rw30 extends d840 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ oi40 c;

    public rw30(Context context, oi40 oi40Var) {
        this.b = context;
        this.c = oi40Var;
    }

    @Override // defpackage.d840
    public final /* bridge */ /* synthetic */ Object a() {
        return null;
    }

    @Override // defpackage.d840
    public final Object b(my40 my40Var) {
        return my40Var.j1(new ngn(this.b), this.c, 250505300);
    }

    @Override // defpackage.d840
    public final Object c() {
        yk40 wk40Var;
        Context context = this.b;
        ngn ngnVar = new ngn(context);
        try {
            try {
                IBinder iBinderB = zs40.d(context).b("com.google.android.gms.ads.DynamiteOfflineUtilsCreatorImpl");
                int i = xk40.b;
                if (iBinderB == null) {
                    wk40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
                    wk40Var = iInterfaceQueryLocalInterface instanceof yk40 ? (yk40) iInterfaceQueryLocalInterface : new wk40(iBinderB, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator", (byte) 3);
                }
                return ((wk40) wk40Var).E3(ngnVar, this.c);
            } catch (Exception e) {
                throw new zzr(e);
            }
        } catch (RemoteException | zzr | NullPointerException unused) {
            return null;
        }
    }
}
