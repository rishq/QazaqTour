package defpackage;

import android.graphics.drawable.Drawable;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.datastore.preferences.protobuf.a;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class s0f implements e0l, bzk, zdy, yy0, dl3, hfw, l7o, b5o, n4o, x3o, pox, xy0 {
    public static volatile s0f d;
    public static final hhe e;
    public static final ihe f;
    public static final igu g = new igu(9);
    public static final i660 h = new i660(0);
    public final /* synthetic */ byte b;
    public Object c;

    static {
        byte b = 1;
        e = new hhe(b);
        f = new ihe(b);
    }

    public s0f(byte b) {
        o1l o1lVar;
        p1l p1lVar;
        this.b = b;
        switch (b) {
            case 1:
                try {
                    o1lVar = (o1l) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    o1lVar = e;
                }
                o1l[] o1lVarArr = {hhe.b, o1lVar};
                koj kojVar = new koj();
                kojVar.a = o1lVarArr;
                Charset charset = dwg.a;
                this.c = kojVar;
                break;
            case 2:
                snr snrVar = snr.c;
                try {
                    p1lVar = (p1l) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    p1lVar = f;
                }
                p1l[] p1lVarArr = {ihe.b, p1lVar};
                loj lojVar = new loj();
                lojVar.a = p1lVarArr;
                Charset charset2 = fwg.a;
                this.c = lojVar;
                break;
            case 4:
                jf60 jf60Var = jf60.c;
                vo30 vo30Var = new vo30((Object) new ga60[]{fb20.w, h}, (byte) 22);
                Charset charset3 = ex50.a;
                this.c = vo30Var;
                break;
            case 5:
                this.c = new c8(this);
                break;
            case 9:
                this.c = myh.b(p41.m);
                break;
            case 21:
                this.c = new CountDownLatch(1);
                break;
            default:
                this.c = new HashSet();
                break;
        }
    }

    public static String B(Bundle bundle, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    public void A(float f2, float f3, long j) {
        k74 k74VarK = ((rt60) this.c).k();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        k74VarK.g(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        k74VarK.a(f2, f3);
        k74VarK.g(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void C(float f2, float f3) {
        ((rt60) this.c).k().g(f2, f3);
    }

    public void D(int i, xr3 xr3Var) {
        ((os4) this.c).j(i, xr3Var);
    }

    public void E(int i, yr3 yr3Var) {
        ((ns4) this.c).p(i, yr3Var);
    }

    public void F(int i, Object obj, jwu jwuVar) {
        os4 os4Var = (os4) this.c;
        os4Var.w(i, 3);
        jwuVar.e((q1l) obj, os4Var.a);
        os4Var.w(i, 4);
    }

    public void G(int i, Object obj, kwu kwuVar) {
        ns4 ns4Var = (ns4) this.c;
        ns4Var.B(i, 3);
        kwuVar.e((a) obj, ns4Var.a);
        ns4Var.B(i, 4);
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        f530 f530Var = i530Var.a;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.c;
        if (!Objects.equals(coordinatorLayout.o, i530Var)) {
            coordinatorLayout.o = i530Var;
            boolean z = i530Var.d() > 0;
            coordinatorLayout.p = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            if (!f530Var.s()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    WeakHashMap weakHashMap = tj20.a;
                    if (childAt.getFitsSystemWindows() && ((gm6) childAt.getLayoutParams()).a != null && f530Var.s()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return i530Var;
    }

    @Override // defpackage.zdy
    public void a(Drawable drawable) {
        n72 n72Var = (n72) this.c;
        n72Var.l(new j72(drawable != null ? n72Var.j(drawable) : null));
    }

    @Override // defpackage.dl3
    public void b(cl3 cl3Var) {
        this.c = cl3Var;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Registered Firebase Analytics event receiver for breadcrumbs", null);
        }
    }

    @Override // defpackage.hfw
    public void c(cj9 cj9Var) {
        ((oe5) this.c).c(cj9Var);
    }

    @Override // defpackage.yy0
    public void d(Bundle bundle, String str) {
        cl3 cl3Var = (cl3) this.c;
        if (cl3Var != null) {
            try {
                ((zp6) cl3Var).a("$A$:" + B(bundle, str));
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    @Override // defpackage.n4o
    public void e() {
        ((CountDownLatch) this.c).countDown();
    }

    @Override // defpackage.e0l
    public void f(dzk dzkVar, boolean z) {
        if (dzkVar instanceof sgx) {
            dzkVar.m().c(false);
        }
        e0l e0lVar = ((androidx.appcompat.widget.a) this.c).f;
        if (e0lVar != null) {
            e0lVar.f(dzkVar, z);
        }
    }

    @Override // defpackage.xy0
    public void g(Bundle bundle) {
        ((lc0) ((ic0) this.c)).a("clx", "_ae", bundle);
    }

    public void i(v71 v71Var, int i) {
        ((rt60) this.c).k().c(v71Var, i);
    }

    @Override // defpackage.bzk
    public void j(dzk dzkVar) {
        bzk bzkVar = ((ActionMenuView) this.c).w;
        if (bzkVar != null) {
            bzkVar.j(dzkVar);
        }
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        tuv tuvVar = (tuv) obj;
        fzq fzqVar = (fzq) this.c;
        if (tuvVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.d(null);
        }
        xp6 xp6Var = (xp6) fzqVar.d;
        xp6Var.g();
        xp6Var.m.t(null, (jr6) xp6Var.e.c);
        xp6Var.q.d(null);
        return Tasks.d(null);
    }

    @Override // defpackage.e0l
    public boolean l(dzk dzkVar) {
        androidx.appcompat.widget.a aVar = (androidx.appcompat.widget.a) this.c;
        if (dzkVar == aVar.d) {
            return false;
        }
        aVar.z = ((ozk) ((sgx) dzkVar).getItem()).a;
        e0l e0lVar = aVar.f;
        if (e0lVar != null) {
            return e0lVar.l(dzkVar);
        }
        return false;
    }

    public void m(float f2, float f3, float f4, float f5, int i) {
        ((rt60) this.c).k().f(f2, f3, f4, f5, i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c A[RETURN] */
    @Override // defpackage.bzk
    public boolean n(dzk dzkVar, MenuItem menuItem) {
        boolean zOnMenuItemSelected;
        pc pcVar = ((ActionMenuView) this.c).B;
        if (pcVar != null) {
            Toolbar toolbar = ((t0z) pcVar).b;
            Iterator it = toolbar.H.b.iterator();
            while (it.hasNext()) {
                if (((g0l) it.next()).c(menuItem)) {
                    zOnMenuItemSelected = true;
                    if (zOnMenuItemSelected) {
                        return true;
                    }
                }
            }
            x0z x0zVar = toolbar.J;
            zOnMenuItemSelected = x0zVar != null ? ((y0z) x0zVar).b.b.onMenuItemSelected(0, menuItem) : false;
            if (zOnMenuItemSelected) {
                return true;
            }
        }
        return false;
    }

    public b8 o(int i) {
        return null;
    }

    @Override // defpackage.hfw
    public void onError(Throwable th) {
        ((oe5) this.c).onError(th);
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 19:
                ((oe5) this.c).a();
                break;
            default:
                ((CountDownLatch) this.c).countDown();
                break;
        }
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        ((CountDownLatch) this.c).countDown();
    }

    public void q() {
        ((wl5) this.c).getClass();
    }

    public b8 r(int i) {
        return null;
    }

    public bl20 s(ceh cehVar) {
        cehVar.getClass();
        return euw.m((euw) this.c, cehVar);
    }

    public zgj t(va0 va0Var) {
        va0Var.getClass();
        return (zgj) ((v2y) this.c).getValue();
    }

    public void u(float f2, float f3, float f4, float f5) {
        rt60 rt60Var = (rt60) this.c;
        k74 k74VarK = rt60Var.k();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (rt60Var.o() >> 32)) - (f4 + f2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (rt60Var.o() & 4294967295L)) - (f5 + f3))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            fmg.a("Width and height must be greater than or equal to zero");
        }
        rt60Var.K(jFloatToRawIntBits);
        k74VarK.g(f2, f3);
    }

    public void v(dr5 dr5Var, Thread thread, Throwable th) {
        xp6 xp6Var = (xp6) this.c;
        synchronized (xp6Var) {
            try {
                String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                try {
                    gb20.a(((jr6) xp6Var.e.c).c(new vp6(xp6Var, System.currentTimeMillis(), th, thread, dr5Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                } catch (Exception e2) {
                    Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean w(int i, int i2, Bundle bundle) {
        return false;
    }

    public JSONObject x() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.c;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(p45.d0(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        p45.t(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    p45.t(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            p45.t(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            p45.t(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void y(to1 to1Var) {
        je50 je50Var = (je50) this.c;
        synchronized (je50Var.e) {
            for (int i = 0; i < je50Var.e.size(); i++) {
                try {
                    if (to1Var.equals(((Pair) je50Var.e.get(i)).first)) {
                        Log.w(je50Var.a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            he50 he50Var = new he50(to1Var);
            je50Var.e.add(new Pair(to1Var, he50Var));
            if (je50Var.i != null) {
                try {
                    je50Var.i.registerOnMeasurementEventListener(he50Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(je50Var.a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            je50Var.g(new so50(je50Var, he50Var, (byte) 1));
        }
    }

    public void z(long j, float f2) {
        k74 k74VarK = ((rt60) this.c).k();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        k74VarK.g(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        k74VarK.n(f2);
        k74VarK.g(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public /* synthetic */ s0f(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public s0f(v7b v7bVar) {
        this.b = (byte) 23;
        v7bVar.getClass();
        this.c = v7bVar;
    }

    public s0f(ns4 ns4Var) {
        this.b = (byte) 18;
        fwg.a(ns4Var, "output");
        this.c = ns4Var;
        ns4Var.a = this;
    }

    public s0f(os4 os4Var) {
        this.b = (byte) 17;
        dwg.a(os4Var, "output");
        this.c = os4Var;
        os4Var.a = this;
    }

    public /* synthetic */ s0f(byte b, boolean z) {
        this.b = b;
    }

    public s0f(lxc lxcVar) {
        this.b = (byte) 15;
        this.c = new File((File) lxcVar.c, "com.crashlytics.settings.json");
    }

    public s0f(ll20 ll20Var, il20 il20Var, hw6 hw6Var) {
        this.b = (byte) 3;
        ll20Var.getClass();
        il20Var.getClass();
        hw6Var.getClass();
        this.c = new euw(ll20Var, il20Var, hw6Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0f(ol20 ol20Var) {
        this(ol20Var.getViewModelStore(), baj.T(ol20Var), baj.S(ol20Var));
        this.b = (byte) 3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0f(ol20 ol20Var, il20 il20Var) {
        this(ol20Var.getViewModelStore(), il20Var, baj.S(ol20Var));
        this.b = (byte) 3;
        il20Var.getClass();
    }

    public void h(int i, b8 b8Var, String str, Bundle bundle) {
    }
}
