package defpackage;

import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchFlashRequiredFor3aUpdateQuirk;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzden;
import com.google.android.gms.internal.ads.zzfaw;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.mapbox.bindgen.Expected;
import com.mapbox.maps.StylePack;
import com.mapbox.maps.StylePackError;
import com.mapbox.maps.StylePacksCallback;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vwh implements StylePacksCallback, hu5, cm9, hh30, c2j, iys, j33, zsk, c660, a350, tv60, d550, uj50, OnCompleteListener {
    public final /* synthetic */ byte b;
    public final Object c;

    public vwh(byte b) {
        this.b = b;
        switch (b) {
            case 12:
                this.c = new ThreadLocal();
                break;
            default:
                this.c = (ExtraCroppingQuirk) lb9.a.d(ExtraCroppingQuirk.class);
                break;
        }
    }

    public static t9v T(x9v x9vVar) {
        String strA;
        w9v w9vVar = x9vVar instanceof w9v ? (w9v) x9vVar : null;
        String strM = d6e.m(w9vVar != null ? w9vVar.c() : null, "header");
        if (w9vVar == null || (strA = w9vVar.a()) == null) {
            strA = "";
        }
        return new t9v(strM, strA);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:88:0x0248  */
    public static b1l l(b40 b40Var, boolean z) {
        b40 b40Var2;
        Pair pair;
        double d;
        wbv wbvVarB;
        v9i lineDisplayProperty;
        double d2;
        y0l y0lVar;
        double d3;
        double dSqrt;
        double d4;
        y0l y0lVar2;
        n3l n3lVar;
        b40Var.getClass();
        if (b40Var.getRoutes().isEmpty()) {
            b40Var2 = b40Var;
            pair = new Pair(wm.a(b40Var2, cbz.Strict).a, a1l.Track);
        } else {
            List<xwt> routes = b40Var.getRoutes();
            ArrayList arrayList = new ArrayList(jz4.q(10, routes));
            Iterator<T> it = routes.iterator();
            while (it.hasNext()) {
                List<bci> lineSegments = ((xwt) it.next()).getLineSegments();
                lineSegments.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (bci bciVar : lineSegments) {
                    ArrayList arrayListB = wm.b(bciVar.getPolyline());
                    if (arrayListB == null) {
                        vtq polyline = bciVar.getPolyline();
                        String pointsData = polyline != null ? polyline.getPointsData() : null;
                        if (pointsData == null) {
                            pointsData = "";
                        }
                        List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
                        Double dValueOf = Double.valueOf(100000.0d);
                        arrayListB = a3j.K(l3j.D(pointsData, new guq(listJ, iz4.j(dValueOf, dValueOf))).a);
                    }
                    oz4.w(arrayList2, arrayListB);
                }
                arrayList.add(arrayList2);
            }
            pair = new Pair(arrayList, a1l.Route);
            b40Var2 = b40Var;
        }
        List list = (List) pair.b;
        a1l a1lVar = (a1l) pair.c;
        list.getClass();
        a1lVar.getClass();
        List list2 = list;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (true) {
            d = 0.001d;
            if (!it2.hasNext()) {
                break;
            }
            List<vie> list3 = (List) it2.next();
            vei veiVar = new vei(list3.size());
            for (vie vieVar : list3) {
                vie vieVar2 = (vie) CollectionsKt.f0(veiVar);
                if (vieVar2 == null || vieVar2.b(vieVar) > 0.001d) {
                    veiVar.add(vieVar);
                }
            }
            arrayList3.add(a.a(veiVar));
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it3 = arrayList3.iterator();
        double d5 = 0.0d;
        while (true) {
            int i = 0;
            if (!it3.hasNext()) {
                b1l b1lVar = new b1l(arrayList4, a1lVar);
                if (a1lVar != a1l.Route) {
                    return b1lVar;
                }
                ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                for (Object obj : arrayList4) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    z0l z0lVar = (z0l) obj;
                    xwt xwtVar = (xwt) CollectionsKt.W(i, b40Var2.getRoutes());
                    String color = (xwtVar == null || (lineDisplayProperty = xwtVar.getLineDisplayProperty()) == null) ? null : lineDisplayProperty.getColor();
                    if (color != null) {
                        wbv.Companion.getClass();
                        wbvVarB = vbv.c(color);
                        if (wbvVarB == null) {
                            wbvVarB = vbv.b(wbv.Companion, i);
                        }
                    } else {
                        wbvVarB = vbv.b(wbv.Companion, i);
                    }
                    arrayList5.add(z0l.a(z0lVar, null, wbvVarB, 1));
                    i = i2;
                }
                return b1l.f(b1lVar, arrayList5);
            }
            List list4 = (List) it3.next();
            ArrayList arrayList6 = new ArrayList();
            double d6 = d5;
            for (Object obj2 : list4) {
                int i3 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                vie vieVar3 = (vie) obj2;
                if (i == 0) {
                    d2 = d;
                    y0lVar2 = new y0l(vieVar3, d6, 0.0d);
                } else {
                    vie vieVar4 = (vie) list4.get(i - 1);
                    d2 = d;
                    double dB = vieVar3.b(vieVar4) / d2;
                    n3l n3lVar2 = vieVar4.d;
                    if (n3lVar2 != null) {
                        n3l n3lVar3 = vieVar3.d;
                        if (n3lVar3 != null) {
                            y0lVar = null;
                            n3lVar = new n3l(n3lVar3.a - n3lVar2.a);
                        } else {
                            y0lVar = null;
                            n3lVar = null;
                        }
                        d3 = n3lVar != null ? n3lVar.a : 0.0d;
                        dSqrt = Math.sqrt(Math.pow(d3, 2.0d) + Math.pow(dB, 2.0d));
                        if (!z) {
                            dSqrt = dB;
                        }
                        d4 = dSqrt + d6;
                        if (dB > 0.0d) {
                            y0lVar2 = new y0l(vieVar3, d4, (d3 * 100.0d) / dB);
                            d6 = d4;
                        } else {
                            d6 = d4;
                            y0lVar2 = y0lVar;
                        }
                    } else {
                        y0lVar = null;
                    }
                    dSqrt = Math.sqrt(Math.pow(d3, 2.0d) + Math.pow(dB, 2.0d));
                    if (!z) {
                        dSqrt = dB;
                    }
                    d4 = dSqrt + d6;
                    if (dB > 0.0d) {
                        y0lVar2 = new y0l(vieVar3, d4, (d3 * 100.0d) / dB);
                        d6 = d4;
                    } else {
                        d6 = d4;
                        y0lVar2 = y0lVar;
                    }
                }
                if (y0lVar2 != null) {
                    arrayList6.add(y0lVar2);
                }
                i = i3;
                d = d2;
            }
            arrayList4.add(new z0l(arrayList6, null));
            d5 = d6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object C(b40 b40Var, yk6 yk6Var) {
        c1l c1lVar;
        if (yk6Var instanceof c1l) {
            c1lVar = (c1l) yk6Var;
            int i = c1lVar.k;
            if ((i & Level.ALL_INT) != 0) {
                c1lVar.k = i - Level.ALL_INT;
            } else {
                c1lVar = new c1l(this, yk6Var);
            }
        } else {
            c1lVar = new c1l(this, yk6Var);
        }
        Object objS = c1lVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c1lVar.k;
        if (i2 == 0) {
            hzg.W(objS);
            zk60 zk60Var = (zk60) this.c;
            c1lVar.h = b40Var;
            c1lVar.k = 1;
            objS = zk60Var.s(b40Var, c1lVar);
            if (objS == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b40Var = c1lVar.h;
            hzg.W(objS);
        }
        return l(b40Var, ((Boolean) objS).booleanValue());
    }

    public ArrayList D0(int i) {
        ArrayList arrayList = new ArrayList();
        ywh ywhVar = (ywh) this.c;
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            pwh pwhVar = ywhVar.b ? ywhVar.c : (pwh) ((nqw) ywhVar.e).getValue();
            if (pwhVar != null) {
                cls clsVar = new cls();
                clsVar.b = 1;
                List list = (List) pwhVar.k.invoke(Integer.valueOf(i));
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Pair pair = (Pair) list.get(i2);
                    zzh zzhVar = ywhVar.o;
                    int iIntValue = ((Number) pair.b).intValue();
                    long j = ((b96) pair.c).a;
                    fzq fzqVar = ywh.w;
                    clsVar = clsVar;
                    ai aiVar = new ai((ArrayList) null, clsVar, list, i, pwhVar);
                    rc2 rc2Var = zzhVar.c;
                    arrayList.add(rc2Var != null ? rc2Var.k(iIntValue, j, zzhVar.b, false, aiVar) : uu9.a);
                }
                Unit unit = Unit.a;
            }
            return arrayList;
        } finally {
            eo1.H(wpwVarV, wpwVarC, function1E);
        }
    }

    public boolean E0() {
        TorchFlashRequiredFor3aUpdateQuirk torchFlashRequiredFor3aUpdateQuirk = (TorchFlashRequiredFor3aUpdateQuirk) this.c;
        boolean z = false;
        if (torchFlashRequiredFor3aUpdateQuirk != null) {
            if (!(ky3.o(torchFlashRequiredFor3aUpdateQuirk.a, 5) == 5)) {
                z = true;
            }
        }
        chj.D("UseFlashModeTorchFor3aUpdate", "shouldUseFlashModeTorch: " + z);
        return z;
    }

    public void G() {
        ((WeakReference) this.c).clear();
    }

    public void H(Context context) {
        context.getClass();
        wsr[] wsrVarArrValues = wsr.values();
        ArrayList arrayList = new ArrayList(wsrVarArrValues.length);
        for (wsr wsrVar : wsrVarArrValues) {
            arrayList.add(new NotificationChannel(wsrVar.getKey(context), wsrVar.getDisplayName(context), wsrVar.getImportanceLevel()));
        }
        ((NotificationManagerCompat) this.c).createNotificationChannels(arrayList);
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        SavedActivity savedActivity = (SavedActivity) this.c;
        int i = SavedActivity.y1;
        q06.a((q06) savedActivity.i1.getValue(), "SavedActivity", str, str2);
    }

    @Override // defpackage.hu5
    public void Q() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 5:
                dsm dsmVar = (dsm) obj;
                dsmVar.h.V6(yg0.Delete);
                dsmVar.h.B6(e0m.b);
                break;
            case 9:
                cv5 cv5Var = RecordingDetailFragment.P;
                dfs dfsVarE0 = ((RecordingDetailFragment) obj).e0();
                ln1.f0(a930.G(dfsVarE0), null, null, new res(dfsVarE0, null, (byte) 1), 3);
                break;
            default:
                ((rlt) obj).a.invoke();
                break;
        }
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        ((s150) obj).V0((cz40) this.c);
    }

    @Override // defpackage.uj50
    /* JADX INFO: renamed from: b */
    public void mo424b() {
        synchronized (((zn50) this.c)) {
            ((zn50) this.c).l = null;
        }
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        switch (this.b) {
            case 22:
                ((i050) this.c).b.i();
                return;
            default:
                zp50 zp50Var = (zp50) obj;
                if (((Boolean) qb40.d.c.a(xa40.Q5)).booleanValue()) {
                    te50 te50Var = ((bd50) this.c).e;
                    int i = ((hp50) zp50Var.b.d).f;
                    synchronized (te50Var.g) {
                        te50Var.b = i;
                        break;
                    }
                    te50 te50Var2 = ((bd50) this.c).e;
                    long j = ((hp50) zp50Var.b.d).g;
                    synchronized (te50Var2.h) {
                        te50Var2.c = j;
                        break;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.hu5
    public void e0() {
        byte b = this.b;
    }

    public Object f0() {
        return ((WeakReference) this.c).get();
    }

    @Override // defpackage.tv60
    public void g() {
        c250 c250Var = ((i950) this.c).g;
        synchronized (c250Var) {
            try {
                if (c250Var.j) {
                    return;
                }
                ScheduledFuture scheduledFuture = c250Var.k;
                if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                    c250Var.h = -1L;
                } else {
                    c250Var.k.cancel(false);
                    long j = c250Var.f;
                    c250Var.e.getClass();
                    c250Var.h = j - SystemClock.elapsedRealtime();
                }
                ScheduledFuture scheduledFuture2 = c250Var.l;
                if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
                    c250Var.i = -1L;
                } else {
                    c250Var.l.cancel(false);
                    long j2 = c250Var.g;
                    c250Var.e.getClass();
                    c250Var.i = j2 - SystemClock.elapsedRealtime();
                }
                c250Var.j = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.cm9
    public void i(String str) {
        try {
            ErrorDialog errorDialog = new ErrorDialog();
            Bundle bundle = new Bundle();
            bundle.putString("ERROR_MESSAGE", str);
            errorDialog.setArguments(bundle);
            errorDialog.b0(((SavedActivity) this.c).getSupportFragmentManager(), "ErrorDialog");
        } catch (IllegalStateException e) {
            y.i("MapLayerMenuSheetFragment", "Unable to display error: " + str, e);
        }
    }

    @Override // defpackage.uj50
    public void k(cz40 cz40Var) {
        wx40 wx40Var = (wx40) cz40Var;
        synchronized (((zn50) this.c)) {
            try {
                wx40 wx40Var2 = ((zn50) this.c).l;
                if (wx40Var2 != null) {
                    wx40Var2.b();
                }
                zn50 zn50Var = (zn50) this.c;
                zn50Var.l = wx40Var;
                gt40 gt40Var = wx40Var.j;
                if (gt40Var != null) {
                    gt40Var.G0(zn50Var);
                }
                zn50 zn50Var2 = (zn50) this.c;
                zn50Var2.g.g(new xx40(wx40Var, zn50Var2, zn50Var2.g, zn50Var2.i));
                wx40Var.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.j33
    public void l0(ConnectionResult connectionResult) {
        synchronized (((sb60) this.c).e) {
            try {
                sb60 sb60Var = (sb60) this.c;
                sb60Var.h = null;
                if (((z640) sb60Var.f) != null) {
                    sb60Var.f = null;
                }
                sb60Var.e.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        mp50 mp50Var = (mp50) mh1Var;
        PendingIntent pendingIntent = (PendingIntent) this.c;
        mp50Var.getClass();
        cn1.x(pendingIntent);
        d270 d270Var = (d270) mp50Var.getService();
        Parcel parcelE1 = d270Var.E1();
        rq40.b(parcelE1, pendingIntent);
        d270Var.n3(6, parcelE1);
        heyVar.b(null);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((CountDownLatch) this.c).countDown();
    }

    @Override // defpackage.c2j
    public b2j onCreateLoader(int i, Bundle bundle) {
        SignInHubActivity signInHubActivity = (SignInHubActivity) this.c;
        Set set = n1f.a;
        synchronized (set) {
        }
        return new op30(signInHubActivity, set);
    }

    @Override // defpackage.c2j
    public /* bridge */ /* synthetic */ void onLoadFinished(b2j b2jVar, Object obj) {
        SignInHubActivity signInHubActivity = (SignInHubActivity) this.c;
        signInHubActivity.setResult(signInHubActivity.f, signInHubActivity.g);
        signInHubActivity.finish();
    }

    @Override // defpackage.tv60
    public void p() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        c250 c250Var = ((i950) this.c).g;
        synchronized (c250Var) {
            try {
                if (c250Var.j) {
                    if (c250Var.h > 0 && (scheduledFuture2 = c250Var.k) != null && scheduledFuture2.isCancelled()) {
                        c250Var.X1(c250Var.h);
                    }
                    if (c250Var.i > 0 && (scheduledFuture = c250Var.l) != null && scheduledFuture.isCancelled()) {
                        c250Var.Y1(c250Var.i);
                    }
                    c250Var.j = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.hu5
    public void p0() {
        switch (this.b) {
            case 5:
                ((dsm) this.c).h.V6(yg0.Cancel);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v5, types: [fct] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.ArrayList] */
    @Override // com.mapbox.maps.StylePacksCallback
    public void run(Expected expected) {
        String message;
        Object fctVar;
        expected.getClass();
        d74 d74Var = (d74) this.c;
        if (d74Var.p() instanceof q6n) {
            List list = (List) expected.getValue();
            if (list != null) {
                ect ectVar = gct.c;
                List<StylePack> list2 = list;
                fctVar = new ArrayList(jz4.q(10, list2));
                for (StylePack stylePack : list2) {
                    String styleURI = stylePack.getStyleURI();
                    styleURI.getClass();
                    String strName = stylePack.getGlyphsRasterizationMode().name();
                    long requiredResourceCount = stylePack.getRequiredResourceCount();
                    long completedResourceCount = stylePack.getCompletedResourceCount();
                    long completedResourceSize = stylePack.getCompletedResourceSize();
                    Date expires = stylePack.getExpires();
                    fctVar.add(new rik(styleURI, strName, requiredResourceCount, completedResourceCount, completedResourceSize, expires != null ? expires.toInstant() : null));
                }
            } else {
                ect ectVar2 = gct.c;
                StylePackError stylePackError = (StylePackError) expected.getError();
                if (stylePackError == null || (message = stylePackError.getMessage()) == null) {
                    message = "unknown Mapbox error";
                }
                fctVar = new fct(new IllegalStateException(message));
            }
            d74Var.resumeWith(new gct(fctVar));
        }
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        switch (this.b) {
            case 22:
                return;
            default:
                if (((Boolean) qb40.d.c.a(xa40.Q5)).booleanValue()) {
                    Matcher matcher = bd50.h.matcher(th.getMessage());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        te50 te50Var = ((bd50) this.c).e;
                        int i = Integer.parseInt(strGroup);
                        synchronized (te50Var.g) {
                            te50Var.b = i;
                            break;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.zsk
    public void t(uc50 uc50Var) {
        try {
            ((yj40) this.c).l(uc50Var.o());
        } catch (RemoteException e) {
            zvz.U("", e);
        }
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) throws zzden {
        Object obj = ((qg50) this.c).b;
        try {
            ((oq50) obj).b(z);
            try {
                ((oq50) obj).a.a0();
            } catch (Throwable th) {
                throw new zzfaw(th);
            }
        } catch (zzfaw e) {
            zvz.X("Cannot show rewarded video.", e);
            throw new zzden(e.getCause());
        }
    }

    @Override // defpackage.hh30
    public Object a() {
        return this.c;
    }

    private final void C0() {
    }

    private final void g0() {
    }

    private final void q0() {
    }

    private final void y0() {
    }

    private final void z0() {
    }

    public /* synthetic */ vwh(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    private final void J0(Throwable th) {
    }

    @Override // defpackage.c2j
    public void onLoaderReset(b2j b2jVar) {
    }

    public vwh(ozq ozqVar) {
        this.b = HttpConstants.CR;
        ozqVar.getClass();
        this.c = ozqVar;
    }

    public vwh(NotificationManagerCompat notificationManagerCompat) {
        this.b = (byte) 6;
        notificationManagerCompat.getClass();
        this.c = notificationManagerCompat;
    }

    public vwh(u8h u8hVar) {
        this.b = (byte) 8;
        u8hVar.getClass();
        this.c = u8hVar;
    }

    public vwh(jkh jkhVar) {
        this.b = (byte) 14;
        this.c = (TorchFlashRequiredFor3aUpdateQuirk) jkhVar.d(TorchFlashRequiredFor3aUpdateQuirk.class);
    }

    public vwh(d74 d74Var, k3l k3lVar) {
        this.b = (byte) 2;
        this.c = d74Var;
    }

    public vwh(eju ejuVar) {
        this.b = (byte) 15;
        this.c = new WeakReference(ejuVar);
    }
}
