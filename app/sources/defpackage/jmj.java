package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jmj {
    public static final Executor e;
    public final LinkedHashSet a = new LinkedHashSet(1);
    public final LinkedHashSet b = new LinkedHashSet(1);
    public final Handler c = new Handler(Looper.getMainLooper());
    public volatile hmj d = null;

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            e = new lz1((byte) 1);
        } else {
            e = Executors.newCachedThreadPool(new kmj());
        }
    }

    public jmj(Callable callable, boolean z) {
        if (z) {
            try {
                d((hmj) callable.call());
                return;
            } catch (Throwable th) {
                d(new hmj(th));
                return;
            }
        }
        Executor executor = e;
        imj imjVar = new imj(callable);
        imjVar.b = this;
        executor.execute(imjVar);
    }

    public final synchronized void a(fmj fmjVar) {
        Throwable th;
        try {
            hmj hmjVar = this.d;
            if (hmjVar != null && (th = hmjVar.b) != null) {
                fmjVar.onResult(th);
            }
            this.b.add(fmjVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(fmj fmjVar) {
        elj eljVar;
        try {
            hmj hmjVar = this.d;
            if (hmjVar != null && (eljVar = hmjVar.a) != null) {
                fmjVar.onResult(eljVar);
            }
            this.a.add(fmjVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        hmj hmjVar = this.d;
        if (hmjVar == null) {
            return;
        }
        elj eljVar = hmjVar.a;
        if (eljVar != null) {
            synchronized (this) {
                Iterator it = new ArrayList(this.a).iterator();
                while (it.hasNext()) {
                    ((fmj) it.next()).onResult(eljVar);
                }
            }
            return;
        }
        Throwable th = hmjVar.b;
        synchronized (this) {
            ArrayList arrayList = new ArrayList(this.b);
            if (arrayList.isEmpty()) {
                ygj.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((fmj) it2.next()).onResult(th);
            }
        }
    }

    public final void d(hmj hmjVar) {
        if (this.d != null) {
            k530.f("A task may only be set once.");
            return;
        }
        this.d = hmjVar;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.c.post(new z1(this, (byte) 10));
        }
    }

    public jmj(elj eljVar) {
        d(new hmj(eljVar));
    }
}
