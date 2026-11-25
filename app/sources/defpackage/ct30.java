package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.google.android.gms.ads.internal.util.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ct30 extends d840 {
    public final /* synthetic */ OutOfContextTestingActivity b;
    public final /* synthetic */ oi40 c;

    public ct30(OutOfContextTestingActivity outOfContextTestingActivity, oi40 oi40Var) {
        this.b = outOfContextTestingActivity;
        this.c = oi40Var;
    }

    @Override // defpackage.d840
    public final /* bridge */ /* synthetic */ Object a() {
        n640.T(this.b, "out_of_context_tester");
        return null;
    }

    @Override // defpackage.d840
    public final Object b(my40 my40Var) {
        OutOfContextTestingActivity outOfContextTestingActivity = this.b;
        ngn ngnVar = new ngn(outOfContextTestingActivity);
        xa40.a(outOfContextTestingActivity);
        if (((Boolean) qb40.d.c.a(xa40.b9)).booleanValue()) {
            return my40Var.O3(ngnVar, this.c, 250505300);
        }
        return null;
    }

    @Override // defpackage.d840
    public final Object c() {
        nc50 nc50Var;
        OutOfContextTestingActivity outOfContextTestingActivity = this.b;
        ngn ngnVar = new ngn(outOfContextTestingActivity);
        xa40.a(outOfContextTestingActivity);
        if (((Boolean) qb40.d.c.a(xa40.b9)).booleanValue()) {
            try {
                try {
                    IBinder iBinderB = zs40.d(outOfContextTestingActivity).b("com.google.android.gms.ads.DynamiteOutOfContextTesterCreatorImpl");
                    if (iBinderB == null) {
                        nc50Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator");
                        nc50Var = iInterfaceQueryLocalInterface instanceof nc50 ? (nc50) iInterfaceQueryLocalInterface : new nc50(iBinderB, "com.google.android.gms.ads.internal.client.IOutOfContextTesterCreator", (byte) 3);
                    }
                    return nc50Var.E3(ngnVar, this.c);
                } catch (Exception e) {
                    throw new zzr(e);
                }
            } catch (RemoteException e2) {
                e = e2;
                vl40.e(outOfContextTestingActivity).c("ClientApiBroker.getOutOfContextTester", e);
                return null;
            } catch (zzr e3) {
                e = e3;
                vl40.e(outOfContextTestingActivity).c("ClientApiBroker.getOutOfContextTester", e);
                return null;
            } catch (NullPointerException e4) {
                e = e4;
                vl40.e(outOfContextTestingActivity).c("ClientApiBroker.getOutOfContextTester", e);
                return null;
            }
        }
        return null;
    }
}
