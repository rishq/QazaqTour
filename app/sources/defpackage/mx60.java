package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.internal.playcore_age_signals.zzp;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mx60 {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final x860 b;
    public boolean g;
    public final Intent h;
    public csv l;
    public c6g m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final mm30 j = new mm30(this, 1);
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "AgeSignalsService";
    public final WeakReference i = new WeakReference(null);

    public mx60(Context context, x860 x860Var, Intent intent) {
        this.a = context;
        this.b = x860Var;
        this.h = intent;
    }

    public static /* bridge */ /* synthetic */ void b(mx60 mx60Var, qf50 qf50Var) {
        c6g c6gVar = mx60Var.m;
        ArrayList arrayList = mx60Var.d;
        x860 x860Var = mx60Var.b;
        if (c6gVar != null || mx60Var.g) {
            if (!mx60Var.g) {
                qf50Var.run();
                return;
            } else {
                x860Var.d("Waiting to bind to the service.", new Object[0]);
                arrayList.add(qf50Var);
                return;
            }
        }
        x860Var.d("Initiate binding to the service.", new Object[0]);
        arrayList.add(qf50Var);
        csv csvVar = new csv(mx60Var);
        mx60Var.l = csvVar;
        mx60Var.g = true;
        if (mx60Var.a.bindService(mx60Var.h, csvVar, 1)) {
            return;
        }
        x860Var.d("Failed to bind to the service.", new Object[0]);
        mx60Var.g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((mf50) it.next()).a(new zzp());
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                String str = this.c;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(hey heyVar) {
        synchronized (this.f) {
            this.e.remove(heyVar);
        }
        a().post(new pn60(this));
    }
}
