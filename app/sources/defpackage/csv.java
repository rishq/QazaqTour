package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.util.Log;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class csv implements ServiceConnection {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ csv(mx60 mx60Var) {
        this.b = (byte) 4;
        Objects.requireNonNull(mx60Var);
        this.c = mx60Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        u340 k240Var = null;
        Object[] objArr = 0;
        switch (this.b) {
            case 0:
                StringBuilder sb = new StringBuilder("Connected to SessionLifecycleService. Queue size ");
                zdk zdkVar = (zdk) this.c;
                LinkedBlockingDeque linkedBlockingDeque = (LinkedBlockingDeque) zdkVar.d;
                sb.append(linkedBlockingDeque.size());
                Log.d("SessionLifecycleClient", sb.toString());
                zdkVar.c = new Messenger(iBinder);
                ArrayList arrayList = new ArrayList();
                linkedBlockingDeque.drainTo(arrayList);
                ln1.f0(al6.J((CoroutineContext) zdkVar.b), null, null, new g5t((Object) zdkVar, (Object) arrayList, (Continuation) (objArr == true ? 1 : 0), (byte) 28), 3);
                break;
            case 1:
                ah30 ah30Var = (ah30) this.c;
                ah30Var.b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                ah30Var.a().post(new xg30(this, iBinder));
                break;
            case 2:
                tq40.g("BillingClientTesting", "Billing Override Service connected.");
                nt40 nt40Var = (nt40) this.c;
                int i = d340.c;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    k240Var = iInterfaceQueryLocalInterface instanceof u340 ? (u340) iInterfaceQueryLocalInterface : new k240(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 2);
                }
                nt40Var.F = k240Var;
                nt40Var.E = (byte) 2;
                nt40Var.H(26);
                break;
            case 3:
                cf7 cf7Var = (cf7) this.c;
                ((x860) cf7Var.e).d("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
                cf7Var.q(new l650(this, iBinder, (byte) 10));
                break;
            default:
                mx60 mx60Var = (mx60) this.c;
                mx60Var.b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                mx60Var.a().post(new zr60(this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.b) {
            case 0:
                Log.d("SessionLifecycleClient", "Disconnected from SessionLifecycleService");
                ((zdk) this.c).c = null;
                break;
            case 1:
                ah30 ah30Var = (ah30) this.c;
                ah30Var.b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                ah30Var.a().post(new zg30(this, b));
                break;
            case 2:
                tq40.h("BillingClientTesting", "Billing Override Service disconnected.");
                nt40 nt40Var = (nt40) this.c;
                nt40Var.F = null;
                nt40Var.E = (byte) 0;
                break;
            case 3:
                cf7 cf7Var = (cf7) this.c;
                ((x860) cf7Var.e).d("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
                cf7Var.q(new kd50((Object) this, (byte) 17));
                break;
            default:
                mx60 mx60Var = (mx60) this.c;
                mx60Var.b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                mx60Var.a().post(new pn60(this));
                break;
        }
    }

    public /* synthetic */ csv(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
