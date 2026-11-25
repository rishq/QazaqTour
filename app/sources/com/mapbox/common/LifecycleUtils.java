package com.mapbox.common;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import ch.qos.logback.core.CoreConstants;
import defpackage.a9i;
import defpackage.b9i;
import defpackage.c9i;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import defpackage.ggz;
import defpackage.pd2;
import defpackage.v39;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0003J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J,\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\nH\u0007J,\u0010\u0016\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mapbox/common/LifecycleUtils;", "", "()V", "TAG", "", "threadPool", "Ljava/util/concurrent/ExecutorService;", "getAppLifecycleStateFromActivityManager", "Lcom/mapbox/common/LifecycleState;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Context;", "buildVersion", "", "getAppStateLollipopAndHigher", "getAppStatePreLollipop", "getAppStateQAndHigher", "getLifecycleState", "", "looper", "Landroid/os/Looper;", "callback", "Lkotlin/Function1;", "hasServiceRunningInForeground", "", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LifecycleUtils {
    public static final LifecycleUtils INSTANCE = new LifecycleUtils();
    private static final String TAG = "LifecycleUtils";
    private static ExecutorService threadPool;

    static {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
        executorServiceNewFixedThreadPool.getClass();
        threadPool = executorServiceNewFixedThreadPool;
    }

    private LifecycleUtils() {
    }

    private final LifecycleState getAppStateLollipopAndHigher(Context context) {
        Object fctVar;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY);
        if (activityManager == null) {
            return LifecycleState.UNKNOWN;
        }
        LifecycleState lifecycleState = LifecycleState.BACKGROUND;
        for (ActivityManager.AppTask appTask : activityManager.getAppTasks()) {
            try {
                ect ectVar = gct.c;
                if (appTask.getTaskInfo().id != -1) {
                    lifecycleState = LifecycleState.FOREGROUND;
                }
                fctVar = Unit.a;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                Log.error("Failed to get task properties: " + thB, TAG);
            }
        }
        return lifecycleState;
    }

    private final LifecycleState getAppStatePreLollipop(Context context) {
        Object fctVar;
        ComponentName componentName;
        String packageName;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY);
        if (activityManager == null) {
            return LifecycleState.UNKNOWN;
        }
        String packageName2 = context.getApplicationContext().getPackageName();
        LifecycleState lifecycleState = LifecycleState.UNKNOWN;
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(32);
        for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
            try {
                ect ectVar = gct.c;
                if (runningTaskInfo == null || (componentName = runningTaskInfo.topActivity) == null || (packageName = componentName.getPackageName()) == null) {
                    fctVar = null;
                } else {
                    if (packageName.equals(packageName2)) {
                        lifecycleState = LifecycleState.FOREGROUND;
                    }
                    fctVar = Unit.a;
                }
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                Log.error("Failed to get task properties: " + thB, TAG);
            }
        }
        return (runningTasks.size() >= 32 || lifecycleState != LifecycleState.UNKNOWN) ? lifecycleState : LifecycleState.BACKGROUND;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.mapbox.common.LifecycleState] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private final LifecycleState getAppStateQAndHigher(Context context) {
        Object fctVar;
        String str = TAG;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY);
        if (activityManager == null) {
            return LifecycleState.UNKNOWN;
        }
        for (ActivityManager.AppTask appTask : activityManager.getAppTasks()) {
            try {
                ect ectVar = gct.c;
                Log.info("Task: " + appTask.getTaskInfo(), str);
                if (appTask.getTaskInfo().isRunning) {
                    str = LifecycleState.FOREGROUND;
                    return str;
                }
                fctVar = Unit.a;
                str = str;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
                str = str;
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                Log.error("Failed to get task properties: " + thB, str);
            }
        }
        return LifecycleState.BACKGROUND;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLifecycleState$lambda$24(Context context, Looper looper, Function1 function1) {
        Object fctVar;
        context.getClass();
        function1.getClass();
        LifecycleUtils lifecycleUtils = INSTANCE;
        try {
            ect ectVar = gct.c;
            byte b = 0;
            if (!lifecycleUtils.hasServiceRunningInForeground(context)) {
                LifecycleState appLifecycleStateFromActivityManager = lifecycleUtils.getAppLifecycleStateFromActivityManager(context);
                if (looper != null) {
                    fctVar = Boolean.valueOf(new Handler(looper).post(new c9i(function1, appLifecycleStateFromActivityManager, b)));
                } else {
                    function1.invoke(appLifecycleStateFromActivityManager);
                    fctVar = Unit.a;
                }
            } else if (looper != null) {
                fctVar = Boolean.valueOf(new Handler(looper).post(new b9i(function1, b)));
            } else {
                function1.invoke(LifecycleState.FOREGROUND);
                fctVar = Unit.a;
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            Log.error("Failed to get application state: " + thB, TAG);
            if (looper != null) {
                new Handler(looper).post(new b9i(function1, (byte) 1));
            } else {
                function1.invoke(LifecycleState.UNKNOWN);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLifecycleState$lambda$24$lambda$20$lambda$17$lambda$16(Function1 function1) {
        function1.getClass();
        function1.invoke(LifecycleState.FOREGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLifecycleState$lambda$24$lambda$20$lambda$19$lambda$18(Function1 function1, LifecycleState lifecycleState) {
        function1.getClass();
        lifecycleState.getClass();
        function1.invoke(lifecycleState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLifecycleState$lambda$24$lambda$23$lambda$22$lambda$21(Function1 function1) {
        function1.getClass();
        function1.invoke(LifecycleState.UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hasServiceRunningInForeground$lambda$15(Context context, Looper looper, Function1 function1) {
        context.getClass();
        function1.getClass();
        boolean zHasServiceRunningInForeground = INSTANCE.hasServiceRunningInForeground(context);
        if (looper != null) {
            new Handler(looper).post(new pd2((Object) function1, zHasServiceRunningInForeground, (byte) 4));
        } else {
            function1.invoke(Boolean.valueOf(zHasServiceRunningInForeground));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hasServiceRunningInForeground$lambda$15$lambda$14$lambda$13(Function1 function1, boolean z) {
        function1.getClass();
        function1.invoke(Boolean.valueOf(z));
    }

    public final LifecycleState getAppLifecycleStateFromActivityManager(int buildVersion, Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT < 29 || buildVersion < 29) {
            return buildVersion >= 21 ? getAppStateLollipopAndHigher(context) : getAppStatePreLollipop(context);
        }
        return getAppStateQAndHigher(context);
    }

    @v39
    public final LifecycleState getLifecycleState(Context context) {
        context.getClass();
        try {
            ect ectVar = gct.c;
            return hasServiceRunningInForeground(context) ? LifecycleState.FOREGROUND : getAppLifecycleStateFromActivityManager(context);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            Throwable thB = gct.b(new fct(th));
            if (thB != null) {
                Log.error("Failed to get application state: " + thB, TAG);
            }
            return LifecycleState.UNKNOWN;
        }
    }

    @v39
    public final boolean hasServiceRunningInForeground(Context context) {
        List<ActivityManager.RunningServiceInfo> runningServices;
        context.getClass();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY);
        String packageName = context.getPackageName();
        if (activityManager != null && (runningServices = activityManager.getRunningServices(Integer.MAX_VALUE)) != null) {
            List<ActivityManager.RunningServiceInfo> list = runningServices;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (ActivityManager.RunningServiceInfo runningServiceInfo : list) {
                if (runningServiceInfo != null && Intrinsics.f(runningServiceInfo.service.getPackageName(), packageName) && runningServiceInfo.foreground) {
                    return true;
                }
            }
        }
        return false;
    }

    public final LifecycleState getAppLifecycleStateFromActivityManager(Context context) {
        context.getClass();
        return getAppLifecycleStateFromActivityManager(Build.VERSION.SDK_INT, context);
    }

    public final void getLifecycleState(Context context, Looper looper, Function1<? super LifecycleState, Unit> callback) {
        context.getClass();
        callback.getClass();
        threadPool.submit(new a9i(context, looper, callback, (byte) 1));
    }

    public final void hasServiceRunningInForeground(Context context, Looper looper, Function1<? super Boolean, Unit> callback) {
        context.getClass();
        callback.getClass();
        threadPool.submit(new a9i(context, looper, callback, (byte) 0));
    }
}
