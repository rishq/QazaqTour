package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.ImageWriter;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.f;
import androidx.fragment.app.f0;
import androidx.fragment.app.g;
import androidx.fragment.app.strictmode.Violation;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mapbox.maps.renderer.RendererError;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.egl.EGLCore;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class om8 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ om8(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        Object fctVar;
        long j;
        boolean z;
        long j2 = -9223372036854775807L;
        byte b = 1;
        switch (this.b) {
            case 0:
                z340 z340Var = (z340) this.c;
                ouv ouvVar = (ouv) this.d;
                synchronized (((HashSet) z340Var.c)) {
                    ((HashSet) z340Var.c).remove(ouvVar);
                    break;
                }
                return;
            case 1:
                kn8 kn8Var = (kn8) this.c;
                Uri uri = (Uri) this.d;
                kn8Var.k = false;
                if (kn8Var.b.equals(kn8Var.n.s) || kn8Var.m) {
                    kn8Var.c(uri);
                    return;
                }
                return;
            case 2:
                DefaultInAppMessageViewWrapper.ViewOnLayoutChangeListenerC02282.m80onLayoutChange$lambda0((DefaultInAppMessageViewWrapper) this.c, (ViewGroup) this.d);
                return;
            case 3:
                ((g) this.c).a((f0) this.d);
                return;
            case 4:
                uzd.j((Rect) this.d, (View) this.c);
                return;
            case 5:
                f fVar = (f) this.c;
                ViewGroup viewGroup = (ViewGroup) this.d;
                viewGroup.getClass();
                Iterator it = fVar.c.iterator();
                while (it.hasNext()) {
                    f0 f0Var = ((zq8) it.next()).a;
                    View view = f0Var.c.getView();
                    if (view != null) {
                        f0Var.a.applyState(view, viewGroup);
                    }
                }
                return;
            case 6:
                gr8 gr8Var = (gr8) this.c;
                ttx ttxVar = (ttx) this.d;
                Surface surfaceB = ttxVar.b(gr8Var.d, new g54(gr8Var, ttxVar, b));
                gr8Var.b.l(surfaceB);
                gr8Var.i.put(ttxVar, surfaceB);
                return;
            case 7:
                ((gr8) this.c).l.add((ts2) this.d);
                return;
            case 8:
                final gr8 gr8Var2 = (gr8) this.c;
                final cux cuxVar = (cux) this.d;
                gr8Var2.j++;
                gbl gblVar = gr8Var2.b;
                j6e.d((AtomicBoolean) gblVar.c, true);
                j6e.c((Thread) gblVar.e);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(gblVar.b);
                Size size = cuxVar.b;
                surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                dif difVar = gr8Var2.d;
                cuxVar.b(difVar, new e30((Object) gr8Var2, (Object) cuxVar, (byte) 22));
                cuxVar.a(surface, difVar, new s96() { // from class: er8
                    @Override // defpackage.s96
                    public final void accept(Object obj) {
                        gr8 gr8Var3 = gr8Var2;
                        cux cuxVar2 = cuxVar;
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        Surface surface2 = surface;
                        synchronized (cuxVar2.a) {
                            cuxVar2.m = null;
                            cuxVar2.n = null;
                        }
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface2.release();
                        gr8Var3.j--;
                        gr8Var3.c();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(gr8Var2, gr8Var2.e);
                return;
            case 9:
                ((ns8) ((zk60) this.c).d).i.b((pi20) this.d);
                return;
            case 10:
                bt8 bt8Var = (bt8) this.c;
                String str = (String) this.d;
                try {
                    bt8Var.e.get();
                    bt8Var.e(bt8.n.decrementAndGet(), bt8.m.get(), "Surface terminated");
                    return;
                } catch (Exception e) {
                    chj.F("DeferrableSurface", "Unexpected surface termination for " + bt8Var + "\nStack Trace:\n" + str);
                    synchronized (bt8Var.a) {
                        try {
                            throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", bt8Var, Boolean.valueOf(bt8Var.c), Integer.valueOf(bt8Var.b)), e);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            case 11:
                Callable callable = (Callable) this.c;
                ox50 ox50Var = (ox50) this.d;
                try {
                    ox50Var.j(callable.call());
                    return;
                } catch (Exception e2) {
                    ox50Var.l(e2);
                    return;
                }
            case 12:
                final su9 su9Var = (su9) this.c;
                cux cuxVar2 = (cux) this.d;
                su9Var.f++;
                qu9 qu9Var = su9Var.b;
                boolean z2 = cuxVar2.e;
                Size size2 = cuxVar2.b;
                j6e.d((AtomicBoolean) qu9Var.c, true);
                j6e.c((Thread) qu9Var.e);
                final SurfaceTexture surfaceTexture2 = new SurfaceTexture(z2 ? qu9Var.n : qu9Var.o);
                surfaceTexture2.setDefaultBufferSize(size2.getWidth(), size2.getHeight());
                final Surface surface2 = new Surface(surfaceTexture2);
                cuxVar2.a(surface2, su9Var.d, new s96() { // from class: ru9
                    @Override // defpackage.s96
                    public final void accept(Object obj) {
                        SurfaceTexture surfaceTexture3 = surfaceTexture2;
                        surfaceTexture3.setOnFrameAvailableListener(null);
                        surfaceTexture3.release();
                        surface2.release();
                        su9 su9Var2 = su9Var;
                        su9Var2.f--;
                        su9Var2.c();
                    }
                });
                if (z2) {
                    su9Var.j = surfaceTexture2;
                    return;
                } else {
                    su9Var.k = surfaceTexture2;
                    surfaceTexture2.setOnFrameAvailableListener(su9Var, su9Var.e);
                    return;
                }
            case 13:
                su9 su9Var2 = (su9) this.c;
                ttx ttxVar2 = (ttx) this.d;
                Surface surfaceB2 = ttxVar2.b(su9Var2.d, new g54(su9Var2, ttxVar2, (byte) 2));
                su9Var2.b.l(surfaceB2);
                su9Var2.i.put(ttxVar2, surfaceB2);
                return;
            case 14:
                EGLCore.notifyListeners$lambda$5((HashSet) this.c, (RendererError) this.d);
                return;
            case 15:
                EGLCore.addRendererStateListener$lambda$3((LinkedList) this.c, (RendererSetupErrorListener) this.d);
                return;
            case 16:
                File file = (File) this.c;
                File file2 = (File) this.d;
                try {
                    ect ectVar = gct.c;
                    wra entries = hax.getEntries();
                    ArrayList arrayList = new ArrayList(jz4.q(10, entries));
                    Iterator<E> it2 = entries.iterator();
                    while (it2.hasNext()) {
                        arrayList.add((File) l3j.x((hax) it2.next(), null, new x6a(file, (byte) 0), new x6a(file2, (byte) 1)).getValue());
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        byc.h((File) it3.next());
                    }
                    fctVar = Unit.a;
                    break;
                } catch (Throwable th2) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th2);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    Log.e("[Embrace]", "An error occurred while trying to disable Embrace SDK.", thB);
                    return;
                }
                return;
            case 17:
                m2b m2bVar = (m2b) this.c;
                s2b s2bVar = (s2b) this.d;
                int i = m2bVar.J - s2bVar.b;
                m2bVar.J = i;
                if (s2bVar.c) {
                    m2bVar.K = s2bVar.d;
                    m2bVar.L = true;
                }
                if (i == 0) {
                    avy avyVar = ((ihq) s2bVar.e).a;
                    int iH = -1;
                    if (!m2bVar.n0.a.p() && avyVar.p()) {
                        m2bVar.o0 = -1;
                        m2bVar.p0 = 0L;
                    }
                    if (!avyVar.p()) {
                        List listAsList = Arrays.asList(((kjq) avyVar).h);
                        ln1.F(listAsList.size() == m2bVar.p.size());
                        for (int i2 = 0; i2 < listAsList.size(); i2++) {
                            ((i2b) m2bVar.p.get(i2)).b = (avy) listAsList.get(i2);
                        }
                    }
                    if (m2bVar.L) {
                        boolean z3 = ((ihq) s2bVar.e).a.p() && m2bVar.n0.a.p();
                        boolean zB = ((ihq) s2bVar.e).b.b(m2bVar.n0.b);
                        boolean z4 = ((ihq) s2bVar.e).d == m2bVar.n0.s;
                        if (z3 || (zB && z4)) {
                            b = 0;
                        }
                        if (b != 0) {
                            iH = m2bVar.h();
                            if (avyVar.p() || ((ihq) s2bVar.e).b.c()) {
                                j2 = ((ihq) s2bVar.e).d;
                            } else {
                                ihq ihqVar = (ihq) s2bVar.e;
                                ark arkVar = ihqVar.b;
                                long j3 = ihqVar.d;
                                Object obj = arkVar.a;
                                suy suyVar = m2bVar.o;
                                avyVar.g(obj, suyVar);
                                j2 = j3 + suyVar.e;
                            }
                        }
                        j = j2;
                        z = b;
                    } else {
                        j = -9223372036854775807L;
                        z = 0;
                    }
                    int i3 = iH;
                    m2bVar.L = false;
                    m2bVar.V((ihq) s2bVar.e, 1, z, m2bVar.K, j, i3, false);
                    return;
                }
                return;
            case 18:
                ((FirebaseMessaging) this.c).lambda$deleteToken$9((hey) this.d);
                return;
            case 19:
                ((jmd) this.c).f((tw3) this.d);
                return;
            case 20:
                String str2 = (String) this.c;
                Violation violation = (Violation) this.d;
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in ".concat(str2), violation);
                throw violation;
            case 21:
                tw3 tw3Var = (tw3) this.c;
                ww3 ww3Var = (ww3) this.d;
                tw3Var.a(null);
                ww3Var.cancel(true);
                return;
            case 22:
                tlf tlfVar = (tlf) this.c;
                s6g s6gVar = (s6g) this.d;
                try {
                    String string = tlfVar.b.getSharedPreferences("PermissionTokenManager.healthdata", 0).getString("token", null);
                    if (string == null) {
                        string = "";
                    }
                    s6gVar.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("androidx.health.platform.client.impl.sdkservice.IGetPermissionTokenCallback");
                        parcelObtain.writeString(string);
                        s6gVar.b.transact(1, parcelObtain, null, 1);
                        return;
                    } finally {
                        parcelObtain.recycle();
                    }
                } catch (RemoteException e3) {
                    Log.e("tlf", "HealthDataSdkService#getPermissionToken failed: " + e3.getMessage());
                    return;
                }
            case 23:
                ivf ivfVar = (ivf) this.c;
                String str3 = (String) this.d;
                ln1.F(ivfVar.c);
                ((HashSet) ivfVar.m).remove(str3);
                if (((sfg) ivfVar.k) != null) {
                    ivfVar.k(-9223372036854775807L);
                    return;
                }
                return;
            case 24:
                jwf jwfVar = (jwf) this.c;
                jvf jvfVar = (jvf) this.d;
                kvf kvfVar = jwfVar.d;
                Uri uri2 = jvfVar.m;
                ln8 ln8Var = (ln8) ((lvf) kvfVar.b).c.e.get(uri2);
                if (ln8Var != null) {
                    ln8Var.e(true, uri2);
                    return;
                }
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ibg ibgVar = (ibg) this.c;
                hey heyVar = (hey) this.d;
                try {
                    heyVar.b(ibgVar.a());
                    return;
                } catch (Exception e4) {
                    heyVar.a(e4);
                    return;
                }
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((sf30) this.c).onImageReleased((ImageWriter) this.d);
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                fhg fhgVar = (fhg) this.c;
                n nVar = (n) this.d;
                if (qp6.a.contains(fhg.class)) {
                    return;
                }
                try {
                    fhgVar.f(new ArrayList(fhgVar.r), nVar);
                    return;
                } catch (Throwable th3) {
                    qp6.a(fhg.class, th3);
                    return;
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Context context = (Context) this.c;
                Handler handler = (Handler) this.d;
                String string2 = context.getFilesDir().toString();
                string2.getClass();
                twc twcVar = new twc(handler, string2);
                if (y.b) {
                    return;
                }
                try {
                    uty.a.l(new x());
                    break;
                } catch (Exception e5) {
                    y.b("ATLog", "Error initializing crash reporting", e5);
                }
                uty.a.l(new vwc(twcVar));
                y.b = true;
                for (oej oejVar : y.c) {
                    Throwable th4 = oejVar.c;
                    if (th4 != null) {
                        y.b(oejVar.a, oejVar.b, th4);
                    } else {
                        String str4 = oejVar.b;
                        if (str4 != null) {
                            y.e(oejVar.a, str4);
                        }
                    }
                }
                y.c.clear();
                return;
            default:
                xi50 xi50Var = (xi50) this.c;
                ov9 ov9Var = (ov9) this.d;
                HashSet hashSet = new HashSet();
                if (xi50Var != null) {
                    hashSet.addAll((LinkedHashSet) xi50Var.c);
                }
                ((ib9) ov9Var.h).getClass();
                return;
        }
    }

    public /* synthetic */ om8(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj3;
    }
}
