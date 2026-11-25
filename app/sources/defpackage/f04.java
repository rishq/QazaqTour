package defpackage;

import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.camera.core.CameraUnavailableException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f04 implements rgn {
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final Object g;
    public final Object h;
    public Object i;

    public f04(List list, r34 r34Var, Executor executor) {
        list.getClass();
        executor.getClass();
        this.c = new Object();
        this.d = new CopyOnWriteArrayList();
        this.f = null;
        this.b = false;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            str.getClass();
            arrayList.add(new h34(iz4.l(str), null));
        }
        this.e = arrayList;
        this.g = r34Var;
        this.h = executor;
    }

    public lpi a() {
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            ((Executor) this.h).execute(new s41(this, tw3Var, (byte) 21));
            tw3Var.a = "FetchData for CameraAvailability";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        return ww3Var;
    }

    public Integer b(int i) {
        Integer num = (Integer) ((LinkedHashMap) this.h).get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        f04 f04Var = (f04) this.g;
        if (f04Var != null) {
            return f04Var.b(i);
        }
        return null;
    }

    public void c(View view) {
        euw euwVar;
        Window windowA = j630.a(view);
        if (windowA != null) {
            d81 d81Var = new d81(this, windowA, (byte) 21);
            View viewPeekDecorView = windowA.peekDecorView();
            if (viewPeekDecorView != null) {
                d81Var.invoke(viewPeekDecorView);
                return;
            }
            synchronized (a430.g) {
                try {
                    WeakHashMap weakHashMap = a430.f;
                    WeakReference weakReference = (WeakReference) weakHashMap.get(windowA);
                    a430 a430Var = weakReference != null ? (a430) weakReference.get() : null;
                    if (a430Var != null) {
                        euwVar = a430Var.c;
                    } else {
                        Window.Callback callback = windowA.getCallback();
                        if (callback == null) {
                            euwVar = new euw((byte) 23);
                        } else {
                            a430 a430Var2 = new a430(callback);
                            windowA.setCallback(a430Var2);
                            weakHashMap.put(windowA, new WeakReference(a430Var2));
                            euwVar = a430Var2.c;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((CopyOnWriteArrayList) euwVar.e).add(new i630(euwVar, windowA, d81Var));
        }
    }

    @Override // defpackage.rgn
    public void d(pgn pgnVar) {
        i1 i1Var;
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        do {
            if (!it.hasNext()) {
                i1Var = null;
                break;
            }
            i1Var = (i1) it.next();
        } while (!i1Var.b.equals(pgnVar));
        if (i1Var != null) {
            ((CopyOnWriteArrayList) this.d).remove(i1Var);
        }
        synchronized (this.c) {
            try {
                if (this.b && ((CopyOnWriteArrayList) this.d).isEmpty()) {
                    Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                    this.b = false;
                    i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(boolean z) {
        zgq zgqVar = (zgq) this.f;
        zgq zgqVar2 = (zgq) this.e;
        this.b = z;
        ((e6x) this.h).m(null, Integer.valueOf(z ? zgqVar2.b : zgqVar.b));
        ((e6x) this.g).m(null, z ? zgqVar2.a : zgqVar.a);
    }

    @Override // defpackage.rgn
    public void f(Executor executor, pgn pgnVar) {
        List listUnmodifiableList;
        Throwable th;
        executor.getClass();
        ((CopyOnWriteArrayList) this.d).add(new i1(executor, pgnVar));
        synchronized (this.c) {
            try {
                if (!this.b && !((CopyOnWriteArrayList) this.d).isEmpty()) {
                    Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                    this.b = true;
                    g();
                }
                listUnmodifiableList = Collections.unmodifiableList((List) this.e);
                th = (Throwable) this.f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executor.execute(new h1(th, new i1(executor, pgnVar), listUnmodifiableList, (byte) 0));
    }

    public void g() {
        if (((e04) this.i) != null) {
            Log.w("Camera2PresenceSrc", "Monitoring already started. Unregistering existing callback.");
            i();
        }
        Log.i("Camera2PresenceSrc", "Starting system availability monitoring.");
        e04 e04Var = new e04(this);
        this.i = e04Var;
        r34 r34Var = (r34) this.g;
        ((CameraManager) r34Var.a.b).registerAvailabilityCallback((Executor) this.h, e04Var);
        dl5.G(new v5e(a(), (byte) 0));
    }

    public void h() {
        ((Handler) this.h).post(new v330(this, (byte) 0));
    }

    public void i() {
        Log.i("Camera2PresenceSrc", "Stopping system availability monitoring.");
        e04 e04Var = (e04) this.i;
        if (e04Var != null) {
            try {
                ((CameraManager) ((r34) this.g).a.b).unregisterAvailabilityCallback(e04Var);
                Unit unit = Unit.a;
            } catch (Exception e) {
                Log.w("Camera2PresenceSrc", "Failed to unregister system availability callback.", e);
            } finally {
                this.i = null;
            }
        }
    }

    public void j(Window window) {
        yv2 yv2Var = (yv2) ((LinkedHashMap) this.g).remove(window);
        if (yv2Var == null) {
            return;
        }
        if (window.getCallback() == yv2Var) {
            Window.Callback callback = yv2Var.b;
            if (callback instanceof t3n) {
                callback = null;
            }
            window.setCallback(callback);
        } else {
            Window.Callback callback2 = window.getCallback();
            while (callback2 instanceof yv2) {
                yv2 yv2Var2 = (yv2) callback2;
                Window.Callback callback3 = yv2Var2.b;
                if (callback3 == yv2Var) {
                    yv2Var2.b = yv2Var.b;
                    break;
                }
                callback2 = callback3;
            }
        }
        ((zgj) this.f).debug("Unwrapped window callback");
    }

    public void k(ArrayList arrayList, CameraUnavailableException cameraUnavailableException) {
        byte b;
        List list;
        boolean z;
        List listUnmodifiableList;
        Throwable th;
        synchronized (this.c) {
            b = 0;
            try {
                if (cameraUnavailableException != null) {
                    z = ((Throwable) this.f) == null || !((List) this.e).isEmpty();
                    this.f = cameraUnavailableException;
                    list = Collections.EMPTY_LIST;
                    this.e = list;
                } else {
                    arrayList.getClass();
                    boolean z2 = (((Throwable) this.f) == null && ((List) this.e).equals(arrayList)) ? false : true;
                    this.f = null;
                    this.e = arrayList;
                    boolean z3 = z2;
                    list = arrayList;
                    z = z3;
                }
                listUnmodifiableList = Collections.unmodifiableList(list);
                th = (Throwable) this.f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder("Data changed. Notifying ");
            sb.append(((CopyOnWriteArrayList) this.d).size());
            sb.append(" observers. Error: ");
            sb.append(th != null);
            Log.d("CameraPresenceSrc", sb.toString());
            for (i1 i1Var : (CopyOnWriteArrayList) this.d) {
                i1Var.a.execute(new h1(th, i1Var, listUnmodifiableList, b));
            }
        }
    }

    public f04 l(List list) {
        list.getClass();
        f04 f04Var = new f04((dkl) this.c, (p410) this.d, (of20) this.f, this.b, this, (List) this.e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            umr umrVar = (umr) it.next();
            ((LinkedHashMap) f04Var.h).put(Integer.valueOf(umrVar.f), Integer.valueOf(umrVar.e));
        }
        return f04Var;
    }

    public f04(dkl dklVar, p410 p410Var, of20 of20Var, boolean z, f04 f04Var, List list) {
        dklVar.getClass();
        p410Var.getClass();
        of20Var.getClass();
        list.getClass();
        this.c = dklVar;
        this.d = p410Var;
        this.f = of20Var;
        this.b = z;
        this.g = f04Var;
        this.e = list;
        this.h = new LinkedHashMap();
        q2l.a.getClass();
        this.i = p2l.a();
    }

    public f04(y61 y61Var, x1e x1eVar, u61 u61Var, zgj zgjVar) {
        zgjVar.getClass();
        this.c = y61Var;
        this.d = x1eVar;
        this.e = u61Var;
        this.f = zgjVar;
        this.g = new LinkedHashMap();
        this.h = new Handler(Looper.getMainLooper());
        this.i = new w330(this);
    }

    public f04(String str, String str2, zgq zgqVar, zgq zgqVar2) {
        str.getClass();
        str2.getClass();
        this.c = str;
        this.d = str2;
        this.e = zgqVar;
        this.f = zgqVar2;
        this.b = true;
        this.g = al6.O(zgqVar.a);
        this.h = al6.O(Integer.valueOf(zgqVar.b));
        this.i = new edq(this, (byte) 1);
    }

    public f04(dkl dklVar, p410 p410Var, of20 of20Var, boolean z, List list, int i) {
        this(dklVar, p410Var, of20Var, z, (f04) null, (i & 32) != 0 ? y9a.b : list);
    }
}
