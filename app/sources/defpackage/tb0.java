package defpackage;

import android.app.Application;
import com.amplitude.android.plugins.AndroidLifecyclePlugin;
import com.amplitude.core.platform.Plugin;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tb0 {
    public static final tb0 a = new tb0();
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    public final void a(va0 va0Var) {
        Continuation continuation;
        va0 va0Var2;
        byte b2;
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        String str = va0Var.a.e;
        synchronized (this) {
            LinkedHashMap linkedHashMap = b;
            oz4.z(linkedHashMap.values(), qa0.j);
            WeakReference weakReference = (WeakReference) linkedHashMap.get(str);
            continuation = null;
            va0Var2 = weakReference != null ? (va0) weakReference.get() : null;
            b2 = 0;
            try {
                try {
                    Runtime.getRuntime().addShutdownHook(new sa0(new WeakReference(va0Var), b2));
                } catch (Throwable th) {
                    AtomicBoolean atomicBoolean = va0Var.w;
                    if (atomicBoolean != null) {
                        atomicBoolean.compareAndSet(false, true);
                        throw th;
                    }
                    Intrinsics.l("retired");
                    throw null;
                }
            } catch (IllegalStateException unused) {
            }
            Application applicationB = va0Var.b();
            ji jiVar = va0Var.t;
            if (jiVar == null) {
                Intrinsics.l("activityLifecycleCallbacks");
                throw null;
            }
            applicationB.registerActivityLifecycleCallbacks(jiVar);
            b.put(str, new WeakReference(va0Var));
            if (va0Var2 == null) {
                va0Var2 = null;
            } else {
                if (va0Var2 == va0Var || va0Var2.b() != va0Var.b()) {
                    va0Var2 = null;
                }
                if (va0Var2 == null) {
                    va0Var2 = null;
                } else {
                    AtomicBoolean atomicBoolean2 = va0Var2.w;
                    if (atomicBoolean2 == null) {
                        Intrinsics.l("retired");
                        throw null;
                    }
                    if (!atomicBoolean2.compareAndSet(false, true)) {
                        va0Var2 = null;
                    }
                }
            }
        }
        if (va0Var2 == null) {
            return;
        }
        va0Var2.f().warn("Amplitude instance '" + str + "' was replaced by a newer instance with the same name and is now inactive.");
        zuy zuyVar = va0Var2.g;
        try {
            ect ectVar = gct.c;
            Application applicationB2 = va0Var2.b();
            ji jiVar2 = va0Var2.t;
            if (jiVar2 == null) {
                Intrinsics.l("activityLifecycleCallbacks");
                throw null;
            }
            applicationB2.unregisterActivityLifecycleCallbacks(jiVar2);
            fctVar = Unit.a;
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                va0Var2.f().warn("Failed to unregister activity lifecycle callbacks: " + thB);
            }
            try {
                zuyVar.getClass();
                zuyVar.g.close(null);
                fctVar2 = Unit.a;
            } catch (Throwable th2) {
                ect ectVar2 = gct.c;
                fctVar2 = new fct(th2);
            }
            Throwable thB2 = gct.b(fctVar2);
            if (thB2 != null) {
                va0Var2.f().warn("Failed to close the event queue: " + thB2);
            }
            try {
                els elsVar = new els();
                zuyVar.f(new ta0(elsVar, b2));
                AndroidLifecyclePlugin androidLifecyclePlugin = (AndroidLifecyclePlugin) ((Plugin) elsVar.b);
                if (androidLifecyclePlugin != null) {
                    androidLifecyclePlugin.b();
                    fctVar3 = Unit.a;
                } else {
                    fctVar3 = null;
                }
            } catch (Throwable th3) {
                ect ectVar3 = gct.c;
                fctVar3 = new fct(th3);
            }
            Throwable thB3 = gct.b(fctVar3);
            if (thB3 != null) {
                va0Var2.f().warn("Failed to stop Android autocapture: " + thB3);
            }
            ln1.f0(va0Var2.c, va0Var2.d, null, new gw(va0Var2, continuation, (byte) 2), 2);
        } catch (Throwable th4) {
            ect ectVar4 = gct.c;
            fctVar = new fct(th4);
        }
    }

    public final void b(va0 va0Var, Function0 function0) {
        va0Var.getClass();
        if (!(va0Var instanceof va0)) {
            va0Var = null;
        }
        if (va0Var == null) {
            function0.invoke();
            return;
        }
        synchronized (this) {
            try {
                WeakReference weakReference = (WeakReference) b.get(va0Var.a.e);
                if ((weakReference != null ? (va0) weakReference.get() : null) == va0Var) {
                    function0.invoke();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
