package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pi30 implements Application.ActivityLifecycleCallbacks {
    public static volatile boolean e;
    public static final pi30 b = new pi30();
    public static final LinkedList c = new LinkedList();
    public static final Object d = new Object();
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static final CopyOnWriteArraySet g = new CopyOnWriteArraySet();
    public static final CopyOnWriteArraySet h = new CopyOnWriteArraySet();
    public static final WeakHashMap i = new WeakHashMap();
    public static final Object j = new Object();
    public static final dl30 k = new dl30();

    public static View a(View view) {
        Object objInvoke;
        try {
            Object objInvoke2 = view.getClass().getMethod("getDialog", null).invoke(view, null);
            if (objInvoke2 != null) {
                Object objInvoke3 = objInvoke2.getClass().getMethod("isShowing", null).invoke(objInvoke2, null);
                Boolean bool = objInvoke3 instanceof Boolean ? (Boolean) objInvoke3 : null;
                if (bool != null && bool.booleanValue() && (objInvoke = objInvoke2.getClass().getMethod("getWindow", null).invoke(objInvoke2, null)) != null) {
                    Object objInvoke4 = objInvoke.getClass().getMethod("getDecorView", null).invoke(objInvoke, null);
                    View view2 = objInvoke4 instanceof View ? (View) objInvoke4 : null;
                    if (view2 != null && view2.isAttachedToWindow() && view2.getWidth() > 0 && view2.getHeight() > 0) {
                        return view2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static void b(Activity activity) {
        synchronized (d) {
            LinkedList linkedList = c;
            oz4.A(linkedList, new ag30(activity, (byte) 2));
            linkedList.add(new WeakReference(activity));
        }
    }

    public static void c(View view, ArrayList arrayList) {
        String lowerCase;
        View viewA;
        String string;
        if (view instanceof ViewGroup) {
            try {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    try {
                        View childAt = ((ViewGroup) view).getChildAt(i2);
                        if (childAt != null && childAt.isAttachedToWindow()) {
                            Object tag = childAt.getTag();
                            if (tag == null || (string = tag.toString()) == null) {
                                lowerCase = "";
                            } else {
                                Locale locale = Locale.ROOT;
                                locale.getClass();
                                lowerCase = string.toLowerCase(locale);
                                lowerCase.getClass();
                            }
                            if (((StringsKt.L(lowerCase, "react", false) && StringsKt.L(lowerCase, "modal", false)) || StringsKt.L(childAt.getClass().getName(), "ReactModal", true)) && childAt.isAttachedToWindow() && (viewA = a(childAt)) != null) {
                                arrayList.add(viewA);
                            }
                            if (childAt instanceof ViewGroup) {
                                c(childAt, arrayList);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (IndexOutOfBoundsException | Exception unused2) {
            }
        }
    }

    public static void d(Window window) {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArraySet copyOnWriteArraySet = h;
        for (Object obj : copyOnWriteArraySet) {
            Window window2 = (Window) ((WeakReference) obj).get();
            if (window2 == null || window2 == window) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            copyOnWriteArraySet.remove((WeakReference) it.next());
        }
    }

    public static void e(pg30 pg30Var) {
        CopyOnWriteArraySet copyOnWriteArraySet = g;
        Iterator it = copyOnWriteArraySet.iterator();
        it.getClass();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == null) {
                copyOnWriteArraySet.remove(weakReference);
            }
        }
        copyOnWriteArraySet.add(new WeakReference(pg30Var));
        si30 si30Var = si30.a;
        si30.c(tos.a.b(pg30.class).A() + " added. Total listeners: " + copyOnWriteArraySet.size(), null, 0, 6);
    }

    public static Activity f() {
        boolean z;
        boolean z2;
        Activity activity;
        int i2 = Build.VERSION.SDK_INT;
        si30 si30Var = si30.a;
        si30.b(fbu.f(i2, "Using reflection fallback on Android "), ezw.DEBUG, 1);
        try {
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
                if (objInvoke != null) {
                    Field declaredField = cls.getDeclaredField("mActivities");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(objInvoke);
                    Map map = obj instanceof Map ? (Map) obj : null;
                    if (map != null) {
                        Activity activity2 = null;
                        for (Object obj2 : map.values()) {
                            Class<?> cls2 = obj2.getClass();
                            try {
                                Field declaredField2 = cls2.getDeclaredField("paused");
                                declaredField2.setAccessible(true);
                                z = declaredField2.getBoolean(obj2);
                            } catch (NoSuchFieldException unused) {
                                si30 si30Var2 = si30.a;
                                si30.c("paused field not found on ActivityClientRecord", ezw.DEBUG, 0, 4);
                                z = false;
                            }
                            try {
                                Field declaredField3 = cls2.getDeclaredField("stopped");
                                declaredField3.setAccessible(true);
                                z2 = declaredField3.getBoolean(obj2);
                            } catch (NoSuchFieldException unused2) {
                                si30 si30Var3 = si30.a;
                                si30.c("stopped field not found on ActivityClientRecord", ezw.DEBUG, 0, 4);
                                z2 = false;
                            }
                            try {
                                Field declaredField4 = cls2.getDeclaredField(ggz.ACTIVITY);
                                declaredField4.setAccessible(true);
                                Object obj3 = declaredField4.get(obj2);
                                activity = obj3 instanceof Activity ? (Activity) obj3 : null;
                            } catch (NoSuchFieldException unused3) {
                                si30 si30Var4 = si30.a;
                                si30.c("activity field not found on ActivityClientRecord", ezw.DEBUG, 0, 4);
                            }
                            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                                if (!z && !z2) {
                                    return activity;
                                }
                                if (!z2 && activity2 == null) {
                                    activity2 = activity;
                                }
                            }
                        }
                        return activity2;
                    }
                }
                return null;
            } catch (NoSuchFieldException e2) {
                si30 si30Var5 = si30.a;
                si30.c(rr4.l("mActivities field not found: ", e2.getMessage()), ezw.DEBUG, 0, 4);
                return null;
            }
        } catch (ClassNotFoundException e3) {
            si30 si30Var6 = si30.a;
            si30.c(rr4.l("ActivityThread class not found: ", e3.getMessage()), ezw.DEBUG, 0, 4);
            return null;
        } catch (NoSuchMethodException e4) {
            si30 si30Var7 = si30.a;
            si30.c(rr4.l("currentActivityThread method not found: ", e4.getMessage()), ezw.DEBUG, 0, 4);
            return null;
        } catch (SecurityException e5) {
            si30 si30Var8 = si30.a;
            si30.c(rr4.l("Security exception accessing ActivityThread: ", e5.getMessage()), ezw.WARNING, 0, 4);
            return null;
        } catch (Exception e6) {
            si30 si30Var9 = si30.a;
            si30.c(rr4.l("Fallback activity detection failed: ", e6.getMessage()), ezw.DEBUG, 0, 4);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Activity g() {
        ArrayList<Activity> arrayList;
        k7i k7iVarB;
        synchronized (d) {
            arrayList = new ArrayList();
            Iterator itDescendingIterator = c.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                Activity activity = (Activity) ((WeakReference) itDescendingIterator.next()).get();
                if (activity == null) {
                    itDescendingIterator.remove();
                } else {
                    try {
                        if (activity.isFinishing() || activity.isDestroyed()) {
                            itDescendingIterator.remove();
                        } else {
                            arrayList.add(activity);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            Unit unit = Unit.a;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Activity activity2 = null;
        for (Activity activity3 : arrayList) {
            try {
                if (activity3.getWindow() != null) {
                    try {
                        k7iVarB = activity3 instanceof l8i ? ((l8i) activity3).getLifecycle().b() : null;
                    } catch (Exception unused2) {
                    }
                    if (k7iVarB != null) {
                        if (k7iVarB.isAtLeast(k7i.RESUMED)) {
                            return activity3;
                        }
                        if (k7iVarB.isAtLeast(k7i.STARTED) && activity2 == null) {
                            activity2 = activity3;
                        }
                    } else if (activity2 == null) {
                        activity2 = activity3;
                    }
                } else {
                    continue;
                }
            } catch (Exception unused3) {
            }
        }
        return activity2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean h(Activity activity) {
        try {
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                if (activity instanceof l8i) {
                    return ((l8i) activity).getLifecycle().b().isAtLeast(k7i.RESUMED);
                }
                return true;
            }
            return false;
        } catch (Exception e2) {
            si30 si30Var = si30.a;
            si30.c(u.j("Error checking activity resumed state: ", e2.getClass().getSimpleName(), ": ", e2.getMessage()), ezw.DEBUG, 0, 4);
            return false;
        }
    }

    public static void i(Activity activity) {
        CopyOnWriteArraySet<WeakReference> copyOnWriteArraySet = g;
        try {
            si30 si30Var = si30.a;
            si30.c("notifyActivityChanged called with activity: " + activity, null, 0, 6);
            si30.c("Notifying " + copyOnWriteArraySet.size() + " activity listeners", null, 1, 2);
            int i2 = 0;
            int i3 = 0;
            for (WeakReference weakReference : copyOnWriteArraySet) {
                pg30 pg30Var = (pg30) weakReference.get();
                if (pg30Var != null) {
                    try {
                        pg30Var.a(activity);
                        i2++;
                    } catch (Exception e2) {
                        si30 si30Var2 = si30.a;
                        si30.c("Listener callback failed: " + e2.getClass().getSimpleName() + ": " + e2.getMessage(), ezw.ERROR, 0, 4);
                    }
                } else {
                    i3++;
                    copyOnWriteArraySet.remove(weakReference);
                }
            }
            si30 si30Var3 = si30.a;
            si30.c("Notified " + i2 + " activity listeners, removed " + i3 + " null refs", null, 0, 6);
        } catch (Exception e3) {
            si30 si30Var4 = si30.a;
            si30.c(u.j("EXCEPTION in notifyActivityChanged: ", e3.getClass().getSimpleName(), ": ", e3.getMessage()), ezw.ERROR, 0, 4);
        }
    }

    public static ArrayList j() {
        ArrayList arrayList = new ArrayList();
        Iterator it = h.iterator();
        while (it.hasNext()) {
            Window window = (Window) ((WeakReference) it.next()).get();
            if (window != null) {
                arrayList.add(window);
            }
        }
        return arrayList;
    }

    public static void k(Activity activity) {
        if (activity instanceof q) {
            q qVar = (q) activity;
            if (qVar.isDestroyed() || qVar.isFinishing()) {
                return;
            }
            y supportFragmentManager = qVar.getSupportFragmentManager();
            supportFragmentManager.getClass();
            if (supportFragmentManager.K) {
                return;
            }
            synchronized (j) {
                WeakHashMap weakHashMap = i;
                if (weakHashMap.containsKey(activity)) {
                    return;
                }
                if (supportFragmentManager.T()) {
                    return;
                }
                k78 k78Var = new k78(activity, (byte) 1);
                try {
                    supportFragmentManager.c0(k78Var, true);
                    weakHashMap.put(activity, k78Var);
                } catch (IllegalStateException e2) {
                    si30 si30Var = si30.a;
                    si30.c("Could not register fragment callbacks: " + e2.getMessage(), ezw.WARNING, 0, 4);
                }
                Unit unit = Unit.a;
            }
        }
    }

    public static void l(Activity activity) {
        if (activity instanceof q) {
            synchronized (j) {
                swd swdVar = (swd) i.remove(activity);
                if (swdVar != null) {
                    try {
                        if (!((q) activity).getSupportFragmentManager().K) {
                            ((q) activity).getSupportFragmentManager().q0(swdVar);
                        }
                    } catch (Exception e2) {
                        si30 si30Var = si30.a;
                        si30.c("Error unregistering activity callbacks: " + e2.getMessage(), ezw.ERROR, 0, 4);
                    }
                    Unit unit = Unit.a;
                }
            }
        }
    }

    public static Activity m() {
        try {
            Activity activityG = g();
            return activityG != null ? activityG : f();
        } catch (Exception e2) {
            if (f.compareAndSet(false, true)) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "";
                }
                dl30.g(k, "Error determining current activity", null, message, 26);
            }
            si30 si30Var = si30.a;
            si30.c(d6e.B("Error determining current activity: ", e2.getMessage(), "."), ezw.ERROR, 0, 4);
            return null;
        }
    }

    public static View n() {
        Window window;
        View decorView;
        View rootView;
        try {
            Activity activityM = m();
            if (activityM != null && activityM.isDestroyed()) {
                return null;
            }
            if ((activityM != null && activityM.isFinishing()) || activityM == null || (window = activityM.getWindow()) == null || (decorView = window.getDecorView()) == null || (rootView = decorView.getRootView()) == null || !rootView.isAttachedToWindow()) {
                return null;
            }
            return rootView;
        } catch (Exception unused) {
            return null;
        }
    }

    public static ArrayList o() {
        Collection collection;
        View decorView;
        Window window;
        View decorView2;
        Activity activityM = m();
        if (activityM != null) {
            ArrayList arrayList = new ArrayList();
            collection = arrayList;
            if (activityM instanceof q) {
                q qVar = (q) activityM;
                collection = arrayList;
                if (!qVar.isDestroyed()) {
                    collection = arrayList;
                    if (!qVar.isFinishing()) {
                        try {
                            y supportFragmentManager = ((q) activityM).getSupportFragmentManager();
                            supportFragmentManager.getClass();
                            if (supportFragmentManager.K || supportFragmentManager.T()) {
                                collection = y9a.b;
                            } else {
                                List<Fragment> listF = supportFragmentManager.c.f();
                                listF.getClass();
                                for (Fragment fragment : listF) {
                                    try {
                                        if (fragment.isAdded() && !fragment.isDetached() && !fragment.isRemoving()) {
                                            Dialog dialog = fragment instanceof BottomSheetDialogFragment ? ((BottomSheetDialogFragment) fragment).m : fragment instanceof DialogFragment ? ((DialogFragment) fragment).m : null;
                                            if (dialog != null && dialog.isShowing() && dialog.getWindow() != null && (window = dialog.getWindow()) != null && (decorView2 = window.getDecorView()) != null) {
                                                if (!decorView2.isAttachedToWindow() || decorView2.isInLayout()) {
                                                    decorView2 = null;
                                                }
                                                if (decorView2 != null) {
                                                    arrayList.add(decorView2);
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                                try {
                                    View viewN = n();
                                    collection = arrayList;
                                    if (viewN != null) {
                                        collection = arrayList;
                                        if (viewN.isAttachedToWindow()) {
                                            collection = arrayList;
                                            if (!viewN.isInLayout()) {
                                                c(viewN, arrayList);
                                                collection = arrayList;
                                            }
                                        }
                                    }
                                } catch (Exception e2) {
                                    si30 si30Var = si30.a;
                                    si30.c("Error traversing overlays: " + e2.getMessage(), ezw.ERROR, 0, 4);
                                    collection = arrayList;
                                }
                            }
                        } catch (IllegalStateException unused2) {
                            collection = y9a.b;
                        }
                    }
                }
            }
        } else {
            collection = y9a.b;
        }
        ArrayList arrayListO0 = CollectionsKt.O0(collection);
        ArrayList arrayListJ = j();
        ArrayList<View> arrayList2 = new ArrayList();
        Iterator it = arrayListJ.iterator();
        while (it.hasNext()) {
            try {
                decorView = ((Window) it.next()).getDecorView();
                if (!decorView.isAttachedToWindow() || decorView.getWidth() <= 0 || decorView.getHeight() <= 0 || decorView.isInLayout()) {
                    decorView = null;
                }
            } catch (Exception unused3) {
            }
            if (decorView != null) {
                arrayList2.add(decorView);
            }
        }
        for (View view : arrayList2) {
            if (!arrayListO0.isEmpty()) {
                Iterator it2 = arrayListO0.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (((View) it2.next()) != view);
            }
            arrayListO0.add(view);
        }
        return arrayListO0;
    }

    public static void p(pg30 pg30Var) {
        CopyOnWriteArraySet copyOnWriteArraySet = g;
        int size = copyOnWriteArraySet.size();
        Iterator it = copyOnWriteArraySet.iterator();
        it.getClass();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            pg30 pg30Var2 = (pg30) weakReference.get();
            if (pg30Var2 == null || pg30Var2 == pg30Var) {
                copyOnWriteArraySet.remove(weakReference);
            }
        }
        si30 si30Var = si30.a;
        si30.c(tos.a.b(pg30.class).A() + " removed. Listeners: " + size + " -> " + copyOnWriteArraySet.size(), null, 0, 6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        si30 si30Var = si30.a;
        si30.c("onActivityCreated: " + activity, null, 0, 6);
        k(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        si30 si30Var = si30.a;
        si30.c("onActivityDestroyed: " + activity, null, 0, 6);
        synchronized (d) {
            oz4.A(c, new ag30(activity, (byte) 3));
        }
        l(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        si30 si30Var = si30.a;
        si30.c("onActivityPaused: " + activity, null, 0, 6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        try {
            si30 si30Var = si30.a;
            si30.c("onActivityResumed: " + activity, null, 0, 6);
            si30.c("Activity is now ready: " + activity, null, 0, 6);
            i(activity);
        } catch (Exception e2) {
            si30 si30Var2 = si30.a;
            si30.c(u.j("EXCEPTION in onActivityResumed: ", e2.getClass().getSimpleName(), ": ", e2.getMessage()), ezw.ERROR, 0, 4);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
        si30 si30Var = si30.a;
        si30.c("onActivitySaveInstanceState: " + activity, null, 0, 6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        si30 si30Var = si30.a;
        si30.c("onActivityStarted: " + activity, null, 0, 6);
        b(activity);
        k(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        si30 si30Var = si30.a;
        si30.c("onActivityStopped: " + activity, ezw.WARNING, 0, 4);
        els elsVar = new els();
        synchronized (d) {
            try {
                LinkedList linkedList = c;
                oz4.A(linkedList, new ag30(activity, (byte) 4));
                ArrayList arrayList = new ArrayList();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    Activity activity2 = (Activity) ((WeakReference) it.next()).get();
                    String string = activity2 != null ? activity2.toString() : null;
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                elsVar.b = arrayList;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Activity activityM = m();
        si30 si30Var2 = si30.a;
        ezw ezwVar = ezw.DEBUG;
        si30.c("After removing " + activity + ", currentActivity is: " + activityM, ezwVar, 0, 4);
        si30.c("Activities in stack: " + elsVar.b, ezwVar, 0, 4);
        l(activity);
        i(activityM);
    }

    public final void q(Context context) {
        Activity activity;
        Unit unit;
        k7i k7iVarB;
        context.getClass();
        try {
            si30 si30Var = si30.a;
            si30.c("ActivityTracker.track() called with context: " + context, null, 0, 6);
            si30.c("Is activity: " + (context instanceof Activity), null, 1, 2);
            si30.c("Is lifecycle owner: " + (context instanceof l8i), null, 1, 2);
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application == null) {
                si30.c("Could not get Application from context, cannot register lifecycle callbacks", ezw.ERROR, 0, 4);
                return;
            }
            if (e) {
                si30.c("Already registered for lifecycle callbacks", null, 0, 6);
                if ((context instanceof l8i) && (context instanceof Activity) && h((Activity) context)) {
                    si30.c("Adding already-resumed activity to tracking: " + context, null, 0, 6);
                    b((Activity) context);
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
            } else {
                si30.c("Registering activity lifecycle callbacks...", null, 0, 6);
                application.registerActivityLifecycleCallbacks(this);
                e = true;
                si30.c("Activity lifecycle callbacks registered successfully", null, 0, 6);
                if ((context instanceof l8i) && (context instanceof Activity) && h((Activity) context)) {
                    si30.c("Activity (" + context + ") is already started and ready.", null, 0, 6);
                    b((Activity) context);
                    activity = (Activity) context;
                } else {
                    if (context instanceof Activity) {
                        ComponentCallbacks2 componentCallbacks2 = (Activity) context;
                        try {
                            k7iVarB = componentCallbacks2 instanceof l8i ? ((l8i) componentCallbacks2).getLifecycle().b() : null;
                        } catch (Exception unused) {
                        }
                        si30.c("Activity provided but not yet resumed: " + context + ", lifecycleState=" + k7iVarB, null, 0, 6);
                    } else {
                        si30.c("Non-activity context provided, will wait for activity lifecycle callbacks", null, 0, 6);
                    }
                    activity = null;
                }
            }
            if (activity != null) {
                si30.c("Notifying listeners of already-resumed activity: " + activity, null, 0, 6);
                i(activity);
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                si30.c("No activity to notify immediately, waiting for lifecycle callbacks", null, 0, 6);
            }
            si30.c("ActivityTracker.track() completed successfully", null, 0, 6);
        } catch (Exception e2) {
            si30 si30Var2 = si30.a;
            si30.c(u.j("EXCEPTION in ActivityTracker.track(): ", e2.getClass().getSimpleName(), ": ", e2.getMessage()), ezw.ERROR, 0, 4);
        }
    }
}
