package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ahg implements ServiceConnection {
    public final /* synthetic */ byte b;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        switch (this.b) {
            case 0:
                componentName.getClass();
                iBinder.getClass();
                AtomicBoolean atomicBoolean = bhg.a;
                ghg ghgVar = ghg.a;
                Context contextA = y8c.a();
                Object objI = null;
                if (!qp6.a.contains(ghg.class)) {
                    try {
                        objI = ghg.a.i(contextA, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
                    } catch (Throwable th) {
                        qp6.a(ghg.class, th);
                    }
                }
                bhg.g = objI;
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.b) {
            case 0:
                componentName.getClass();
                break;
        }
    }

    private final void b(ComponentName componentName) {
    }

    private final void a(ComponentName componentName, IBinder iBinder) {
    }
}
