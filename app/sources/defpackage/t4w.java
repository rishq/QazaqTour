package defpackage;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t4w implements aih {
    public static final ydi e;
    public final SharedPreferences a;
    public final t7a b;
    public final ThreadLocal c;
    public final AtomicBoolean d;

    static {
        cn3.q0(adx.a);
        gdx gdxVar = gdx.a;
        e = cn3.j(gdxVar, gdxVar);
    }

    public t4w(SharedPreferences sharedPreferences, t7a t7aVar) {
        sharedPreferences.getClass();
        t7aVar.getClass();
        this.a = sharedPreferences;
        this.b = t7aVar;
        this.c = new ThreadLocal();
        this.d = new AtomicBoolean(false);
    }

    public final void a(Function0 function0) {
        ThreadLocal threadLocal = this.c;
        if (threadLocal.get() != null) {
            function0.invoke();
            return;
        }
        r4w r4wVar = new r4w();
        threadLocal.set(r4wVar);
        try {
            function0.invoke();
        } finally {
            threadLocal.remove();
            c(r4wVar);
        }
    }

    public final void b(Function1 function1) {
        Object obj = (r4w) this.c.get();
        if (obj != null) {
            function1.invoke(obj);
            return;
        }
        Object objH = h(new q4w(this, (byte) 0));
        objH.getClass();
        u4w u4wVar = new u4w((SharedPreferences.Editor) objH, this.b);
        try {
            function1.invoke(u4wVar);
            Unit unit = Unit.a;
            sm30.p(u4wVar, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(u4wVar, th);
                throw th2;
            }
        }
    }

    public final void c(r4w r4wVar) {
        LinkedHashMap linkedHashMap = r4wVar.b;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Object objH = h(new q4w(this, (byte) 1));
        objH.getClass();
        u4w u4wVar = new u4w((SharedPreferences.Editor) objH, this.b);
        try {
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((s4w) it.next()).b.invoke(u4wVar);
            }
            Unit unit = Unit.a;
            sm30.p(u4wVar, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(u4wVar, th);
                throw th2;
            }
        }
    }

    public final Integer d(String str) {
        s4w s4wVar;
        Object objH;
        str.getClass();
        p4w p4wVar = new p4w(this, str, (byte) 2);
        r4w r4wVar = (r4w) this.c.get();
        if (r4wVar == null || (s4wVar = (s4w) r4wVar.b.get(str)) == null) {
            objH = h(p4wVar);
        } else {
            Object obj = s4wVar.a;
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            objH = (Integer) obj;
        }
        return (Integer) objH;
    }

    public final String e(String str) {
        s4w s4wVar;
        Object objH;
        p4w p4wVar = new p4w(this, str, (byte) 1);
        r4w r4wVar = (r4w) this.c.get();
        if (r4wVar == null || (s4wVar = (s4w) r4wVar.b.get(str)) == null) {
            objH = h(p4wVar);
        } else {
            Object obj = s4wVar.a;
            if (!(obj instanceof String)) {
                obj = null;
            }
            objH = (String) obj;
        }
        return (String) objH;
    }

    public final Map f(String str) {
        s4w s4wVar;
        Object objH;
        p4w p4wVar = new p4w(this, str, (byte) 0);
        r4w r4wVar = (r4w) this.c.get();
        if (r4wVar == null || (s4wVar = (s4w) r4wVar.b.get(str)) == null) {
            objH = h(p4wVar);
        } else {
            Object obj = s4wVar.a;
            if (!(obj instanceof Map)) {
                obj = null;
            }
            objH = (Map) obj;
        }
        return (Map) objH;
    }

    public final Set g(String str) {
        s4w s4wVar;
        Object objH;
        p4w p4wVar = new p4w(this, str, (byte) 3);
        r4w r4wVar = (r4w) this.c.get();
        if (r4wVar == null || (s4wVar = (s4w) r4wVar.b.get(str)) == null) {
            objH = h(p4wVar);
        } else {
            Object obj = s4wVar.a;
            if (!p310.g(obj)) {
                obj = null;
            }
            objH = (Set) obj;
        }
        return (Set) objH;
    }

    public final Object h(Function0 function0) {
        boolean z = false;
        if (!this.d.compareAndSet(false, true)) {
            return function0.invoke();
        }
        a4a a4aVar = a4a.a;
        if (Build.VERSION.SDK_INT >= 29 && Trace.isEnabled()) {
            z = true;
        }
        if (z) {
            Trace.beginSection("emb-prefs-first-read");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            return function0.invoke();
        } finally {
            h18.p(jElapsedRealtime, a4a.b, "prefs-first-read");
            if (z) {
                Trace.endSection();
            }
        }
    }
}
