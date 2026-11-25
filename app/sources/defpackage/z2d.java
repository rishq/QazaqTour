package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z2d extends BroadcastReceiver {
    public static final AtomicReference b = new AtomicReference();
    public final Context a;

    public z2d(Context context) {
        this.a = context;
    }

    public static void a(Context context) {
        AtomicReference atomicReference = b;
        if (atomicReference.get() == null) {
            z2d z2dVar = new z2d(context);
            while (!atomicReference.compareAndSet(null, z2dVar)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(z2dVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (a3d.k) {
            try {
                Iterator it = ((g52) a3d.l.values()).iterator();
                while (it.hasNext()) {
                    ((a3d) it.next()).e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.unregisterReceiver(this);
    }
}
