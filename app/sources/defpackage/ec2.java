package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.io.Serializable;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ec2 implements ServiceConnection {
    public final /* synthetic */ byte b;
    public final Serializable c;
    public final Object d;

    public ec2() {
        this.b = (byte) 0;
        this.c = new AtomicBoolean(false);
        this.d = new LinkedBlockingDeque();
    }

    public IBinder a() throws InterruptedException {
        if (((AtomicBoolean) this.c).compareAndSet(true, true)) {
            k530.f("Binder already consumed");
            return null;
        }
        Object objTake = ((LinkedBlockingDeque) this.d).take();
        objTake.getClass();
        return (IBinder) objTake;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (iBinder != null) {
                    try {
                        ((LinkedBlockingDeque) obj).put(iBinder);
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
                break;
            default:
                bm60 bm60Var = (bm60) obj;
                if (iBinder == null) {
                    qc60 qc60Var = bm60Var.a.j;
                    ln60.e(qc60Var);
                    qc60Var.k.b("Install Referrer connection returned with null binder");
                } else {
                    try {
                        int i = hp40.b;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                        xp40 er40Var = iInterfaceQueryLocalInterface instanceof xp40 ? (xp40) iInterfaceQueryLocalInterface : new er40(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", (byte) 3);
                        qc60 qc60Var2 = bm60Var.a.j;
                        ln60.e(qc60Var2);
                        qc60Var2.p.b("Install Referrer Service connected");
                        dn60 dn60Var = bm60Var.a.k;
                        ln60.e(dn60Var);
                        dn60Var.d2(new m650(this, er40Var, this));
                    } catch (RuntimeException e) {
                        qc60 qc60Var3 = bm60Var.a.j;
                        ln60.e(qc60Var3);
                        qc60Var3.k.a(e, "Exception occurred while calling Install Referrer API");
                    }
                }
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.b) {
            case 0:
                break;
            default:
                qc60 qc60Var = ((bm60) this.d).a.j;
                ln60.e(qc60Var);
                qc60Var.p.b("Install Referrer Service disconnected");
                break;
        }
    }

    public ec2(bm60 bm60Var, String str) {
        this.b = (byte) 1;
        this.d = bm60Var;
        this.c = str;
    }

    private final void b(ComponentName componentName) {
    }
}
