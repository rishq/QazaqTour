package defpackage;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.view.View;
import android.view.Window;
import ch.qos.logback.classic.Level;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lm6 implements vr9 {
    public final Object b;
    public final Object c;

    public lm6(xxg xxgVar) {
        xxgVar.getClass();
        this.b = xxgVar;
        this.c = new ConcurrentHashMap();
    }

    public static Uri d(Uri uri) {
        Object fctVar;
        if (Build.VERSION.SDK_INT < 29) {
            return uri;
        }
        try {
            ect ectVar = gct.c;
            fctVar = MediaStore.setRequireOriginal(uri);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Object obj = uri;
        if (!(fctVar instanceof fct)) {
            obj = fctVar;
        }
        return (Uri) obj;
    }

    public static final Unit e(lm6 lm6Var, int i, Function0 function0, View view, Function0 function1) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) lm6Var.c;
        if (!concurrentHashMap.containsKey(Integer.valueOf(i))) {
            function0.invoke();
            concurrentHashMap.put(Integer.valueOf(i), new k31(function1, (byte) 4));
            view.getViewTreeObserver().registerFrameCommitCallback(new k31(function1, (byte) 5));
        }
        return Unit.a;
    }

    @Override // defpackage.vr9
    public void a(Activity activity, Function0 function0, Function0 function1) {
        v4d v4dVar;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c;
        activity.getClass();
        int iHashCode = activity.hashCode();
        if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
            return;
        }
        Window window = activity.getWindow();
        if (window.getCallback() == null) {
            if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
                return;
            }
            ((zxg) ((xxg) this.b)).c(pxg.d, new IllegalStateException("Fail to attach frame rendering callback because the callback on Window was null"));
            concurrentHashMap.put(Integer.valueOf(iHashCode), new n((byte) 9));
            return;
        }
        zpc zpcVar = new zpc(window, this, iHashCode, function0, function1);
        if (window.getCallback() != null) {
            if (window.peekDecorView() != null) {
                zpcVar.invoke();
                return;
            }
            s7c s7cVar = new s7c(zpcVar, (byte) 4);
            Window.Callback callback = window.getCallback();
            if (callback instanceof v4d) {
                v4dVar = (v4d) callback;
            } else {
                callback.getClass();
                v4d v4dVar2 = new v4d(callback);
                window.setCallback(v4dVar2);
                v4dVar = v4dVar2;
            }
            v4dVar.c.add(s7cVar);
        }
    }

    @Override // defpackage.vr9
    public void b(Activity activity) {
        Object fctVar;
        activity.getClass();
        int iHashCode = activity.hashCode();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c;
        Runnable runnable = (Runnable) concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (runnable != null) {
            try {
                ect ectVar = gct.c;
                fctVar = Boolean.valueOf(activity.getWindow().getDecorView().getViewTreeObserver().unregisterFrameCommitCallback(runnable));
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                ((zxg) ((xxg) this.b)).c(pxg.d, new IllegalStateException("Failed to unregister first draw callback", thB));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object c(Uri uri, String str, yk6 yk6Var) {
        km6 km6Var;
        if (yk6Var instanceof km6) {
            km6Var = (km6) yk6Var;
            int i = km6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                km6Var.j = i - Level.ALL_INT;
            } else {
                km6Var = new km6(this, yk6Var);
            }
        } else {
            km6Var = new km6(this, yk6Var);
        }
        Object objK0 = km6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = km6Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            io6 io6Var = (io6) this.c;
            zx5 zx5Var = new zx5((Object) this, (Object) uri, (Object) str, (Continuation) null, (byte) 2);
            km6Var.j = 1;
            objK0 = ln1.K0(io6Var, zx5Var, km6Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    public lm6(Application application, io6 io6Var) {
        io6Var.getClass();
        this.b = application;
        this.c = io6Var;
    }
}
