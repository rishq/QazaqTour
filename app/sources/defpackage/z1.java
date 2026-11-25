package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity;
import com.mapbox.maps.renderer.FpsManager;
import com.mapbox.maps.renderer.MapboxRenderThread;
import io.ktor.server.engine.EmbeddedServer;
import java.nio.MappedByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z1 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    private final void a() {
        boolean z;
        String str;
        lxc lxcVar = (lxc) this.c;
        synchronized (((AtomicMarkableReference) lxcVar.g)) {
            try {
                z = false;
                if (((AtomicMarkableReference) lxcVar.g).isMarked()) {
                    str = (String) ((AtomicMarkableReference) lxcVar.g).getReference();
                    ((AtomicMarkableReference) lxcVar.g).set(str, false);
                    z = true;
                } else {
                    str = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            ((d2l) lxcVar.b).i((String) lxcVar.a, str);
        }
    }

    private final void b() {
        oh9 oh9Var = (oh9) this.c;
        Map mapUnmodifiableMap = null;
        ((AtomicReference) oh9Var.b).set(null);
        synchronized (oh9Var) {
            if (((AtomicMarkableReference) oh9Var.c).isMarked()) {
                pih pihVar = (pih) ((AtomicMarkableReference) oh9Var.c).getReference();
                synchronized (pihVar) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(pihVar.a));
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) oh9Var.c;
                atomicMarkableReference.set((pih) atomicMarkableReference.getReference(), false);
            }
        }
        if (mapUnmodifiableMap != null) {
            lxc lxcVar = (lxc) oh9Var.d;
            ((d2l) lxcVar.b).g((String) lxcVar.a, mapUnmodifiableMap, oh9Var.a);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindFocus;
        switch (this.b) {
            case 0:
                ((b2) this.c).b();
                return;
            case 1:
                g41 g41Var = (g41) this.c;
                Trace.beginSection("measureAndLayout");
                try {
                    g41Var.e.t(true);
                    Unit unit = Unit.a;
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        g41Var.n();
                        Trace.endSection();
                        g41Var.J = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 2:
                ajd ajdVar = (ajd) this.c;
                if (qp6.a.contains(fn1.class)) {
                    return;
                }
                try {
                    ajdVar.getClass();
                    fn1.d(ajdVar);
                    return;
                } catch (Throwable th3) {
                    qp6.a(fn1.class, th3);
                    return;
                }
            case 3:
                ComponentActivity componentActivity = (ComponentActivity) this.c;
                int i = ComponentActivity.b;
                componentActivity.invalidateMenu();
                return;
            case 4:
                dhc dhcVar = (dhc) this.c;
                ygc ygcVar = dhcVar.a;
                ehc ehcVar = ehc.a;
                ygcVar.e(ehc.b(dhcVar.b));
                return;
            case 5:
                qqd qqdVar = (qqd) this.c;
                synchronized (qqdVar.c) {
                    try {
                        if (qqdVar.g == null) {
                            return;
                        }
                        try {
                            ird irdVarC = qqdVar.c();
                            int i2 = irdVarC.f;
                            if (i2 == 2) {
                                synchronized (qqdVar.c) {
                                }
                            }
                            if (i2 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i2 + ")");
                            }
                            try {
                                int i3 = w9z.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = qqdVar.a;
                                ird[] irdVarArr = {irdVarC};
                                roy royVar = c510.a;
                                Trace.beginSection(u9z.f("TypefaceCompat.createFromFontInfo"));
                                try {
                                    Typeface typefaceC = c510.a.c(context, irdVarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer mappedByteBufferD = dpy.d(qqdVar.a, irdVarC.a);
                                    if (mappedByteBufferD == null || typefaceC == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        opv opvVar = new opv(typefaceC, oo3.R(mappedByteBufferD));
                                        Trace.endSection();
                                        Trace.endSection();
                                        synchronized (qqdVar.c) {
                                            try {
                                                uq50 uq50Var = qqdVar.g;
                                                if (uq50Var != null) {
                                                    uq50Var.U(opvVar);
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                            break;
                                        }
                                        qqdVar.b();
                                        return;
                                    } catch (Throwable th5) {
                                        int i4 = w9z.a;
                                        Trace.endSection();
                                        throw th5;
                                    }
                                } catch (Throwable th6) {
                                    Trace.endSection();
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                int i5 = w9z.a;
                                Trace.endSection();
                                throw th7;
                            }
                            break;
                        } catch (Throwable th8) {
                            synchronized (qqdVar.c) {
                                try {
                                    uq50 uq50Var2 = qqdVar.g;
                                    if (uq50Var2 != null) {
                                        uq50Var2.S(th8);
                                    }
                                    qqdVar.b();
                                    return;
                                } catch (Throwable th9) {
                                    throw th9;
                                }
                            }
                        }
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 6:
                FpsManager.onRenderingPausedRunnable$lambda$1((FpsManager) this.c);
                return;
            case 7:
                o3i o3iVar = (o3i) this.c;
                y.e("LegacyDownloadTileServer", "Shutting down server");
                EmbeddedServer embeddedServer = o3iVar.e;
                if (embeddedServer != null) {
                    try {
                        embeddedServer.stop(1000L, 1000L);
                        return;
                    } catch (Exception e) {
                        y.b("LegacyDownloadTileServer", "Error stopping server", e);
                        return;
                    }
                }
                return;
            case 8:
                ((rej) this.c).b();
                return;
            case 9:
                ylj yljVar = (ylj) this.c;
                Semaphore semaphore = yljVar.O;
                em5 em5Var = yljVar.q;
                if (em5Var == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    em5Var.p(yljVar.c.a());
                    break;
                } catch (InterruptedException unused) {
                } finally {
                    semaphore.release();
                }
                return;
            case 10:
                ((jmj) this.c).c();
                return;
            case 11:
                MapboxRenderThread.prepareRenderFrameRunnable$lambda$4((MapboxRenderThread) this.c);
                return;
            case 12:
                ((wm8) this.c).invoke();
                return;
            case 13:
                var varVar = (var) this.c;
                p8i p8iVar = varVar.g;
                if (varVar.c == 0) {
                    varVar.d = true;
                    p8iVar.f(j7i.ON_PAUSE);
                }
                if (varVar.b == 0 && varVar.d) {
                    p8iVar.f(j7i.ON_STOP);
                    varVar.e = true;
                    return;
                }
                return;
            case 14:
                iut.setRippleState$lambda$1((iut) this.c);
                return;
            case 15:
                ((cuu) this.c).requestLayout();
                return;
            case 16:
                mmy mmyVar = (mmy) this.c;
                rt60 rt60Var = mmyVar.b;
                mmyVar.n = null;
                cil cilVar = mmyVar.m;
                View view = mmyVar.a;
                if (!view.isFocused() && (viewFindFocus = view.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                    cilVar.i();
                    return;
                }
                els elsVar = new els();
                els elsVar2 = new els();
                Object[] objArr = cilVar.b;
                int i6 = cilVar.d;
                for (int i7 = 0; i7 < i6; i7++) {
                    kmy kmyVar = (kmy) objArr[i7];
                    int i8 = lmy.a[kmyVar.ordinal()];
                    if (i8 == 1) {
                        Boolean bool = Boolean.TRUE;
                        elsVar.b = bool;
                        elsVar2.b = bool;
                    } else if (i8 == 2) {
                        Boolean bool2 = Boolean.FALSE;
                        elsVar.b = bool2;
                        elsVar2.b = bool2;
                    } else if (i8 != 3 && i8 != 4) {
                        k530.a();
                        return;
                    } else if (!Intrinsics.f(elsVar.b, Boolean.FALSE)) {
                        elsVar2.b = Boolean.valueOf(kmyVar == kmy.ShowKeyboard);
                    }
                }
                cilVar.i();
                if (Intrinsics.f(elsVar.b, Boolean.TRUE)) {
                    ((InputMethodManager) ((xvh) rt60Var.c).getValue()).restartInput((View) rt60Var.b);
                }
                Boolean bool3 = (Boolean) elsVar2.b;
                if (bool3 != null) {
                    if (bool3.booleanValue()) {
                        ((c6j) ((c6j) rt60Var.d).c).G();
                    } else {
                        ((c6j) ((c6j) rt60Var.d).c).v();
                    }
                }
                if (Intrinsics.f(elsVar.b, Boolean.FALSE)) {
                    ((InputMethodManager) ((xvh) rt60Var.c).getValue()).restartInput((View) rt60Var.b);
                    return;
                }
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                i830 i830Var = (i830) this.c;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + i830Var.a.getAction() + " finishing.");
                i830Var.b.d(null);
                return;
            default:
                m930 m930Var = (m930) this.c;
                ((tfu) m930Var.e).g(new w920(m930Var));
                return;
        }
    }
}
