package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import com.qazaqtour.qazaqtour.ui.dialog.ErrorDialog;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class xp30 implements hu5, rhw, cm9, nzk, x3o, iw3, c1g {
    public static xp30 c;
    public static final xp30 d = new xp30();
    public Object b;

    public xp30(Context context, byte b) {
        String strE;
        switch (b) {
            case 10:
                this.b = (CameraManager) context.getSystemService("camera");
                break;
            default:
                eax eaxVarA = eax.a(context);
                this.b = eaxVarA;
                eaxVarA.b();
                String strE2 = eaxVarA.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(strE2) && (strE = eaxVarA.e(eax.f("googleSignInOptions", strE2))) != null) {
                    try {
                        GoogleSignInOptions.Z(strE);
                    } catch (JSONException unused) {
                        return;
                    }
                }
                break;
        }
    }

    public static boolean D(RuntimeException runtimeException) {
        StackTraceElement[] stackTrace;
        if (Build.VERSION.SDK_INT == 28) {
            if ((!runtimeException.getClass().equals(RuntimeException.class) || (stackTrace = runtimeException.getStackTrace()) == null || stackTrace.length < 0) ? false : "_enableShutterSound".equals(stackTrace[0].getMethodName())) {
                return true;
            }
        }
        return false;
    }

    public static synchronized xp30 G(Context context) {
        xp30 xp30Var;
        Context applicationContext = context.getApplicationContext();
        synchronized (xp30.class) {
            xp30Var = c;
            if (xp30Var == null) {
                xp30Var = new xp30(applicationContext, (byte) 0);
                c = xp30Var;
            }
        }
        return xp30Var;
        return xp30Var;
    }

    public static jm8 a(f9j f9jVar) {
        new n4g((byte) 0);
        f9jVar.getClass();
        new HashMap();
        throw null;
    }

    public static bqa b(xp30 xp30Var, String str, String str2, String str3, long j, Long l, String str4) {
        ko40 ko40Var;
        xp30Var.getClass();
        str.getClass();
        str3.getClass();
        ko40 ko40Var2 = xc8.a;
        if (str3.equals("session") && c.t(str, "user.", false)) {
            ko40Var = xc8.b;
        } else if (str3.equals("session") && c.t(str, "location.", false)) {
            ko40Var = xc8.f;
        } else if (str3.equals("process")) {
            ko40Var = xc8.c;
        } else if (str3.equals("permanent")) {
            ko40Var = xc8.d;
        } else {
            ko40Var = str3.equals("session") ? xc8.e : new ko40("telemetry", a.c("property"));
        }
        return new bqa(0L, j, str, str2, (String) ko40Var.d, CollectionsKt.b0((ArrayList) ko40Var.e, ".", null, null, null, 62), (pe8) ko40Var.c, str3, l, str4, Thread.currentThread().getName());
    }

    public vf3 A(String str, String str2, pg2 pg2Var, String str3) {
        str.getClass();
        str2.getClass();
        return new vf3(new u82(str, str2, pg2Var, str3, (en2) this.b), (byte) 2);
    }

    public Boolean B(Float f) {
        if (f != null) {
            return Boolean.valueOf(C(f.floatValue()));
        }
        return null;
    }

    public boolean C(float f) {
        if (f <= 0.0f || f > 100.0f) {
            return false;
        }
        if (f == 100.0f) {
            return true;
        }
        String str = (String) ((v2y) ((h2q) this.b).c.f).getValue();
        return f >= (((float) Integer.valueOf(str.substring(str.length() + (-6)), 16).intValue()) / ((float) ((int) (Math.pow(16.0d, 6.0d) - 1.0d)))) * 100.0f;
    }

    public long E() {
        return TimeUnit.MILLISECONDS.toNanos(((cr4) this.b).d());
    }

    public void F(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        try {
            try {
                ((CameraManager) this.b).openCamera(str, executor, stateCallback);
            } catch (SecurityException e) {
                throw e;
            }
        } catch (CameraAccessException e2) {
            throw new CameraAccessExceptionCompat(e2);
        } catch (IllegalArgumentException | SecurityException e3) {
        } catch (RuntimeException e4) {
            if (!D(e4)) {
                throw e4;
            }
            throw new CameraAccessExceptionCompat(e4);
        }
    }

    public synchronized void H() {
        eax eaxVar = (eax) this.b;
        ReentrantLock reentrantLock = eaxVar.a;
        reentrantLock.lock();
        try {
            eaxVar.b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) this.b;
        WeakHashMap weakHashMap = tj20.a;
        i530 i530Var2 = collapsingToolbarLayout.getFitsSystemWindows() ? i530Var : null;
        if (!Objects.equals(collapsingToolbarLayout.z, i530Var2)) {
            collapsingToolbarLayout.z = i530Var2;
            collapsingToolbarLayout.requestLayout();
        }
        return i530Var.a.c();
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        q06.a(((e23) this.b).l, "BaseActivityBaseFragmentMapCardActionHandler", str, str2);
    }

    @Override // defpackage.hu5
    public void Q() {
        y.a("QazaqTourSettingsFragment", "Triggered delete all map layer downloads");
        v1k v1kVar = ((QazaqTourSettingsFragment) this.b).S;
        if (v1kVar == null) {
            Intrinsics.l("mapLayerDownloadWorker");
            throw null;
        }
        qty qtyVar = (qty) v1kVar.s;
        qtyVar.getClass();
        byte b = 0;
        byte b2 = 1;
        ln1.B0(new bfw(new rew(new gty(qtyVar, b), b2).l(v1kVar.C), new e42(new m1k(v1kVar, b2), (byte) 18), b).l(tvu.a), "QazaqTourSettingsFragment", "Failed to delete downloads", null, 4);
    }

    public void c(byte b) {
        ((Parcel) this.b).writeByte(b);
    }

    @Override // defpackage.iw3
    public void d(wv3 wv3Var, lbt lbtVar) {
        ((je5) this.b).complete(lbtVar);
    }

    @Override // defpackage.nzk
    public void e(dzk dzkVar, MenuItem menuItem) {
        ((jb4) this.b).g.removeCallbacksAndMessages(dzkVar);
    }

    @Override // defpackage.c1g
    public String f() {
        return null;
    }

    @Override // defpackage.rhw
    public Object g(t1s t1sVar) {
        return cn3.M(new k0(((n72) this.b).g, (byte) 7), t1sVar);
    }

    public void h(float f) {
        ((Parcel) this.b).writeFloat(f);
    }

    @Override // defpackage.cm9
    public void i(String str) {
        try {
            ErrorDialog errorDialog = new ErrorDialog();
            Bundle bundle = new Bundle();
            bundle.putString("ERROR_MESSAGE", str);
            errorDialog.setArguments(bundle);
            errorDialog.b0(((e23) this.b).c.getChildFragmentManager(), "ErrorDialog");
        } catch (IllegalStateException e) {
            y.i("BaseActivityBaseFragmentMapCardActionHandler", "Unable to display error: " + str, e);
        }
    }

    @Override // defpackage.c1g
    public void k(sxs sxsVar) {
        sxsVar.invoke();
    }

    @Override // defpackage.nzk
    public void l(dzk dzkVar, ozk ozkVar) {
        jb4 jb4Var = (jb4) this.b;
        Handler handler = jb4Var.g;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = jb4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (dzkVar == ((ib4) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new hb4(this, i2 < arrayList.size() ? (ib4) arrayList.get(i2) : null, ozkVar, dzkVar, (byte) 0), dzkVar, SystemClock.uptimeMillis() + 200);
    }

    public void m(long j) {
        long jB = qoy.b(j);
        byte b = 0;
        if (!soy.a(jB, 0L)) {
            if (soy.a(jB, 4294967296L)) {
                b = 1;
            } else if (soy.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        c(b);
        if (soy.a(qoy.b(j), 0L)) {
            return;
        }
        h(qoy.c(j));
    }

    @Override // defpackage.c1g
    public void n(String str) {
        ((t4w) ((aih) this.b)).b(new zac(str, (byte) 4));
    }

    public np4 o(k9h k9hVar) {
        Object fctVar;
        y6s y6sVar;
        if (k9hVar == null) {
            return null;
        }
        try {
            ect ectVar = gct.c;
            u8h u8hVar = (u8h) this.b;
            u8hVar.getClass();
            fctVar = (wp4) u8hVar.a(wp4.Companion.serializer(), k9hVar);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        wp4 wp4Var = (wp4) fctVar;
        if (wp4Var == null) {
            return null;
        }
        if (wp4Var instanceof qp4) {
            String href = ((qp4) wp4Var).getHref();
            if (href == null) {
                return null;
            }
            if (StringsKt.T(href)) {
                href = null;
            }
            if (href != null) {
                return new hp4(href);
            }
            return null;
        }
        if (!(wp4Var instanceof tp4)) {
            if (wp4Var instanceof rp4) {
                String authHref = ((rp4) wp4Var).getAuthHref();
                if (authHref == null) {
                    return null;
                }
                if (StringsKt.T(authHref)) {
                    authHref = null;
                }
                if (authHref != null) {
                    return new ip4(authHref);
                }
                return null;
            }
            if (wp4Var instanceof sp4) {
                String url = ((sp4) wp4Var).getUrl();
                if (url == null) {
                    return null;
                }
                if (StringsKt.T(url)) {
                    url = null;
                }
                if (url != null) {
                    return new jp4(url);
                }
                return null;
            }
            if (wp4Var.equals(up4.INSTANCE)) {
                return lp4.a;
            }
            if (!(wp4Var instanceof vp4)) {
                k530.a();
                return null;
            }
            vp4 vp4Var = (vp4) wp4Var;
            nnx nnxVarF = iyi.F(vp4Var.getSubscriptionTier());
            String upsellTrigger = vp4Var.getUpsellTrigger();
            if (upsellTrigger == null || StringsKt.T(upsellTrigger)) {
                upsellTrigger = null;
            }
            if (nnxVarF == null || upsellTrigger == null) {
                return null;
            }
            return new mp4(nnxVarF, upsellTrigger);
        }
        tp4 tp4Var = (tp4) wp4Var;
        String page = tp4Var.getPage();
        if (page == null || StringsKt.T(page)) {
            page = null;
        }
        String slug = tp4Var.getSlug();
        if (slug == null || StringsKt.T(slug)) {
            slug = null;
        }
        if (page == null || slug == null) {
            return null;
        }
        switch (page) {
            case "trail-detail":
                y6sVar = v6s.a;
                break;
            case "list-ui":
                y6sVar = t6s.a;
                break;
            case "park-detail":
                y6sVar = u6s.a;
                break;
            case "join-challenge":
                y6sVar = s6s.a;
                break;
            case "view-challenge":
                y6sVar = x6s.a;
                break;
            case "trending-top-sights":
                y6sVar = w6s.a;
                break;
            default:
                y6sVar = null;
                break;
        }
        if (y6sVar != null) {
            return new kp4(y6sVar, slug);
        }
        return null;
    }

    public nt9 p(hqk hqkVar) {
        hqkVar.b.getClass();
        hqkVar.b.getClass();
        return nt9.a;
    }

    public jb1 q() {
        return (jb1) this.b;
    }

    @Override // defpackage.c1g
    public String r() {
        return null;
    }

    public CameraCharacteristics s(String str) throws CameraAccessExceptionCompat {
        try {
            try {
                return ((CameraManager) this.b).getCameraCharacteristics(str);
            } catch (CameraAccessException e) {
                throw new CameraAccessExceptionCompat(e);
            }
        } catch (RuntimeException e2) {
            if (D(e2)) {
                throw new CameraAccessExceptionCompat(e2);
            }
            throw e2;
        }
    }

    @Override // defpackage.c1g
    public String t() {
        return ((t4w) ((aih) this.b)).e("io.embrace.dart.sdk.version");
    }

    @Override // defpackage.iw3
    public void u(wv3 wv3Var, Throwable th) {
        ((je5) this.b).completeExceptionally(th);
    }

    @Override // defpackage.c1g
    public String v() {
        return ((t4w) ((aih) this.b)).e("io.embrace.flutter.sdk.version");
    }

    @Override // defpackage.c1g
    public void w(String str) {
        ((t4w) ((aih) this.b)).b(new zac(str, (byte) 3));
    }

    public Set x() {
        return Collections.EMPTY_SET;
    }

    public Handler y() {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            return handler;
        }
        Intrinsics.l("handler");
        throw null;
    }

    public Location z() {
        vie vieVarU = ((anc) this.b).u();
        if (vieVarU != null) {
            return c0f.M(vieVarU);
        }
        return null;
    }

    @Override // defpackage.hu5
    public void e0() {
    }

    @Override // defpackage.hu5
    public void p0() {
    }

    @Override // defpackage.c1g
    public void j(String str) {
    }

    @Override // defpackage.c1g
    public void setJavaScriptPatchNumber(String str) {
    }

    public /* synthetic */ xp30(Object obj) {
        this.b = obj;
    }

    public xp30(byte b) {
        switch (b) {
            case 18:
                this.b = new Object();
                break;
            case 24:
                this.b = (ExtraSupportedSurfaceCombinationsQuirk) lb9.a.d(ExtraSupportedSurfaceCombinationsQuirk.class);
                break;
            default:
                this.b = new Regex("[-–]");
                break;
        }
    }
}
