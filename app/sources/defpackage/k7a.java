package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k7a extends BroadcastReceiver implements fxm {
    public final Context b;
    public final vy2 c;
    public final xxg d;
    public final v2y e;
    public final IntentFilter f;
    public k66 g;
    public final CopyOnWriteArrayList h;
    public final AtomicBoolean i;

    public k7a(Context context, vy2 vy2Var, xxg xxgVar, v2y v2yVar) {
        context.getClass();
        this.b = context;
        this.c = vy2Var;
        this.d = xxgVar;
        this.e = v2yVar;
        this.f = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        this.g = h66.b;
        this.h = new CopyOnWriteArrayList();
        this.i = new AtomicBoolean(false);
    }

    @Override // defpackage.fxm
    public final void J0() {
        this.c.a.submit(new ig5(this, (byte) 23)).getClass();
    }

    @Override // defpackage.fxm
    public final void N(exm exmVar) {
        this.h.add(exmVar);
        exmVar.b(this.g);
    }

    public final k66 a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.e.getValue();
            if (connectivityManager == null) {
                return h66.b;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return f66.b;
            }
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                return type != 1 ? l66.c : l66.a;
            }
            return l66.b;
        } catch (Exception e) {
            ((zxg) this.d).c(cxg.d, e);
            return l66.c;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.i.getAndSet(false)) {
            try {
                ect ectVar = gct.c;
                this.b.unregisterReceiver(this);
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        try {
            k66 k66VarA = a();
            if (Intrinsics.f(this.g, k66VarA)) {
                return;
            }
            this.g = k66VarA;
            Iterator it = this.h.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((exm) it.next()).b(k66VarA);
            }
        } catch (Exception e) {
            ((zxg) this.d).c(cxg.d, e);
        }
    }
}
