package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tq30 extends d840 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ oi40 d;

    public tq30(Context context, String str, oi40 oi40Var) {
        this.b = context;
        this.c = str;
        this.d = oi40Var;
    }

    @Override // defpackage.d840
    public final Object a() {
        n640.T(this.b, "rewarded");
        return new hw50();
    }

    @Override // defpackage.d840
    public final Object b(my40 my40Var) {
        return my40Var.V1(new ngn(this.b), this.c, this.d, 250505300);
    }

    @Override // defpackage.d840
    public final Object c() {
        nn40 nn40Var;
        String str = this.c;
        oi40 oi40Var = this.d;
        Context context = this.b;
        ngn ngnVar = new ngn(context);
        try {
            try {
                IBinder iBinderB = zs40.d(context).b("com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl");
                if (iBinderB == null) {
                    nn40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
                    nn40Var = iInterfaceQueryLocalInterface instanceof nn40 ? (nn40) iInterfaceQueryLocalInterface : new nn40(iBinderB, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator", (byte) 3);
                }
                IBinder iBinderE3 = nn40Var.E3(ngnVar, str, oi40Var);
                if (iBinderE3 == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface2 = iBinderE3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
                return iInterfaceQueryLocalInterface2 instanceof jn40 ? (jn40) iInterfaceQueryLocalInterface2 : new hn40(iBinderE3);
            } catch (Exception e) {
                throw new zzr(e);
            }
        } catch (RemoteException e2) {
            e = e2;
            zvz.Y("#007 Could not call remote method.", e);
            return null;
        } catch (zzr e3) {
            e = e3;
            zvz.Y("#007 Could not call remote method.", e);
            return null;
        }
    }
}
