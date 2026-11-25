package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.google.android.play.integrity.internal.af;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ah30 {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final hm30 b;
    public final String c;
    public final ArrayList d;
    public final HashSet e;
    public final Object f;
    public boolean g;
    public final Intent h;
    public final ss4 i;
    public final WeakReference j;
    public final mm30 k;
    public final AtomicInteger l;
    public csv m;
    public em30 n;

    public ah30(Context context, hm30 hm30Var, Intent intent) {
        ss4 ss4Var = ss4.A;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = new Object();
        this.k = new mm30(this, (byte) 0);
        this.l = new AtomicInteger(0);
        this.a = context;
        this.b = hm30Var;
        this.c = "IntegrityService";
        this.h = intent;
        this.i = ss4Var;
        this.j = new WeakReference(null);
    }

    public static /* bridge */ /* synthetic */ void b(ah30 ah30Var, bh30 bh30Var) {
        em30 em30Var = ah30Var.n;
        hm30 hm30Var = ah30Var.b;
        ArrayList arrayList = ah30Var.d;
        if (em30Var != null || ah30Var.g) {
            if (!ah30Var.g) {
                bh30Var.run();
                return;
            } else {
                hm30Var.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(bh30Var);
                return;
            }
        }
        hm30Var.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(bh30Var);
        csv csvVar = new csv(ah30Var, (byte) 1);
        ah30Var.m = csvVar;
        ah30Var.g = true;
        if (ah30Var.a.bindService(ah30Var.h, csvVar, 1)) {
            return;
        }
        hm30Var.a("Failed to bind to the service.", new Object[0]);
        ah30Var.g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((jm30) it.next()).a(new af());
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((hey) it.next()).c(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
