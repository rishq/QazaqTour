package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.webkit.WebView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.h;
import androidx.work.Worker;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.wear.datalayer.QazaqTourWearableListenerService;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.internal.ads.zzbqv;
import com.google.android.gms.internal.ads.zzfaw;
import com.google.android.gms.net.CronetProviderInstaller;
import com.google.android.gms.wearable.internal.zzbj;
import com.google.android.material.datepicker.b;
import com.google.android.material.textfield.TextInputLayout;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d660 implements Runnable {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ d660(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        t930 t930Var;
        wbr wbrVar = ((j3y) this.d).b.f;
        String str = (String) this.c;
        synchronized (wbrVar.k) {
            try {
                la30 la30VarC = wbrVar.c(str);
                t930Var = la30VarC != null ? la30VarC.e : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (t930Var == null || !t930Var.b()) {
            return;
        }
        synchronized (((j3y) this.d).d) {
            ((j3y) this.d).g.put(ghz.c(t930Var), t930Var);
            j3y j3yVar = (j3y) this.d;
            ((j3y) this.d).h.put(ghz.c(t930Var), k830.a(j3yVar.i, t930Var, ((i930) j3yVar.c).b, j3yVar));
        }
    }

    private final void b() {
        Application application;
        d640 d640Var = (d640) this.d;
        View view = (View) this.c;
        try {
            z540 z540Var = new z540(d640Var.p, d640Var.g, d640Var.h, d640Var.i, d640Var.j, d640Var.k, d640Var.l, d640Var.m);
            wgw wgwVar = g470.A.f;
            synchronized (wgwVar.d) {
                try {
                    a640 a640Var = (a640) wgwVar.e;
                    application = a640Var != null ? a640Var.c : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (application != null && !TextUtils.isEmpty(d640Var.n)) {
                String str = (String) view.getTag(application.getResources().getIdentifier((String) qb40.d.c.a(xa40.Y), "id", application.getPackageName()));
                if (str != null && str.equals(d640Var.n)) {
                    return;
                }
            }
            xm xmVarA = d640Var.a(view, z540Var);
            z540Var.b();
            if (xmVarA.a == 0 && xmVarA.b == 0) {
                return;
            }
            int i = xmVarA.b;
            if (i != 0) {
                if (i == 0) {
                }
                d640Var.e.A(z540Var);
            } else if (z540Var.k == 0) {
                return;
            }
            t040 t040Var = d640Var.e;
            synchronized (t040Var.c) {
                try {
                    if (((LinkedList) t040Var.e).contains(z540Var)) {
                        return;
                    }
                    d640Var.e.A(z540Var);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e) {
            zvz.U("Exception in fetchContentOnUIThread", e);
            g470.A.g.h("ContentFetchTask.fetchContent", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v5, types: [ed4] */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thG;
        vh40 vh40Var;
        final byte b = 0;
        final byte b2 = 1;
        lpi lpiVar = null;
        Object n540Var = null;
        try {
            switch (this.b) {
                case 0:
                    c660 c660Var = (c660) this.d;
                    Future future = (Future) this.c;
                    if ((future instanceof x460) && (thG = ((x460) future).g()) != null) {
                        c660Var.s(thG);
                        return;
                    }
                    try {
                        c660Var.c(ha50.j(future));
                        return;
                    } catch (ExecutionException e) {
                        c660Var.s(e.getCause());
                        return;
                    } catch (Throwable th) {
                        c660Var.s(th);
                        return;
                    }
                case 1:
                    WebView webView = (WebView) this.d;
                    sp spVar = (sp) this.c;
                    if (spVar.a || spVar.b) {
                        return;
                    }
                    if (webView == null || webView.getProgress() != 100) {
                        if (webView != null) {
                            webView.stopLoading();
                        }
                        spVar.c.invoke();
                        return;
                    }
                    return;
                case 2:
                    try {
                        ed4 ed4Var = (ed4) this.d;
                        Object objS = k4q.S((lpi) this.c);
                        tw3 tw3Var = ed4Var.c;
                        if (tw3Var != null) {
                            tw3Var.a(objS);
                        }
                        break;
                    } catch (CancellationException unused) {
                        ((ed4) this.d).cancel(false);
                    } catch (ExecutionException e2) {
                        ed4 ed4Var2 = (ed4) this.d;
                        Throwable cause = e2.getCause();
                        tw3 tw3Var2 = ed4Var2.c;
                        if (tw3Var2 != null) {
                            tw3Var2.b(cause);
                        }
                    }
                    return;
                case 3:
                    b bVar = (b) this.d;
                    TextInputLayout textInputLayout = bVar.b;
                    SimpleDateFormat simpleDateFormat = bVar.c;
                    Context context = textInputLayout.getContext();
                    textInputLayout.setError(context.getString(R.string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_use), (String) this.c) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_example), simpleDateFormat.format(new Date(da20.c().getTimeInMillis()))));
                    ((sew) bVar).h.a();
                    return;
                case 4:
                    eo8 eo8Var = (eo8) this.d;
                    ArrayList<h> arrayList = (ArrayList) this.c;
                    for (h hVar : arrayList) {
                        eo8Var.getClass();
                        View view = hVar.itemView;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        eo8Var.o.add(hVar);
                        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(eo8Var.c).setListener(new zn8(eo8Var, hVar, view, viewPropertyAnimatorAnimate)).start();
                    }
                    arrayList.clear();
                    eo8Var.l.remove(arrayList);
                    return;
                case 5:
                    tfw tfwVar = (tfw) this.c;
                    tfwVar.b.a();
                    synchronized (tfwVar.c) {
                        synchronized (((koa) this.d)) {
                            if (((koa) this.d).b.c.contains(new ioa((tfw) this.c, yqk.m))) {
                                koa koaVar = (koa) this.d;
                                tfw tfwVar2 = (tfw) this.c;
                                koaVar.getClass();
                                try {
                                    tfwVar2.h(koaVar.q, 5);
                                } catch (Throwable th2) {
                                    throw new lw3(th2);
                                }
                            }
                            ((koa) this.d).c();
                            break;
                        }
                    }
                    return;
                case 6:
                    synchronized (((hgd) this.d)) {
                        ((hgd) this.d).t.remove((Collection) this.c);
                        break;
                    }
                    hgd hgdVar = (hgd) this.d;
                    hgdVar.X((Collection) this.c, hgdVar.s);
                    return;
                case 7:
                    d74 d74Var = (d74) this.c;
                    try {
                        ect ectVar = gct.c;
                        d74Var.resumeWith(((lpi) this.d).get());
                        return;
                    } catch (Throwable th3) {
                        Throwable cause2 = th3.getCause();
                        if (cause2 == null) {
                            cause2 = th3;
                        }
                        if (th3 instanceof CancellationException) {
                            d74Var.cancel(cause2);
                            return;
                        } else {
                            ect ectVar2 = gct.c;
                            d74Var.resumeWith(new fct(cause2));
                            return;
                        }
                    }
                case 8:
                    z72 z72Var = (z72) this.d;
                    Object obj = this.c;
                    boolean z = z72Var.d.get();
                    a82 a82Var = z72Var.g;
                    if (z) {
                        a82Var.dispatchOnCancelled(z72Var, obj);
                    } else {
                        a82Var.dispatchOnLoadComplete(z72Var, obj);
                    }
                    z72Var.c = k7l.FINISHED;
                    return;
                case 9:
                    e layoutManager = ((RecyclerView) this.c).getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.n0((Parcelable) this.d);
                        return;
                    }
                    return;
                case 10:
                    ((d74) this.d).C((m0b) this.c, Unit.a);
                    return;
                case 11:
                    a();
                    return;
                case 12:
                    ((m7i) this.c).a((k730) this.d);
                    return;
                case 13:
                    puv puvVar = (puv) this.c;
                    try {
                        puvVar.h(((Worker) this.d).getForegroundInfo());
                        return;
                    } catch (Throwable th4) {
                        puvVar.i(th4);
                        return;
                    }
                case 14:
                    tpi tpiVar = (tpi) this.c;
                    spi spiVar = (spi) this.d;
                    rpi rpiVar = tpiVar.b;
                    if (rpiVar == null) {
                        spiVar.q();
                        return;
                    }
                    try {
                        spiVar.h(rpiVar.a);
                        return;
                    } catch (RuntimeException e3) {
                        spiVar.q();
                        throw e3;
                    }
                case 15:
                    Context context2 = (Context) this.c;
                    hey heyVar = (hey) this.d;
                    try {
                        CronetProviderInstaller.zzc(context2);
                        heyVar.b(null);
                        return;
                    } catch (Exception e4) {
                        heyVar.a(e4);
                        return;
                    }
                case 16:
                    zzbj zzbjVar = (zzbj) this.c;
                    QazaqTourWearableListenerService qazaqtourWearableListenerService = ((xu30) this.d).d;
                    zzbjVar.Z(qazaqtourWearableListenerService);
                    zzbjVar.Z(qazaqtourWearableListenerService.i);
                    return;
                case 17:
                    Future future2 = (Future) this.c;
                    if (future2.isDone() || future2.isCancelled()) {
                        return;
                    }
                    Runnable runnable = (Runnable) this.d;
                    future2.cancel(true);
                    tq40.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                case 18:
                    ua3 ua3Var = (ua3) this.c;
                    xi50 xi50Var = (xi50) this.d;
                    do60 do60Var = do60.EXECUTE_ASYNC_TIMEOUT;
                    db3 db3Var = cw40.k;
                    ua3Var.z(do60Var, 7, db3Var);
                    ok40 ok40Var = tl40.c;
                    fr40 fr40Var = fr40.f;
                    ge5 ge5Var = (ge5) xi50Var.c;
                    db3Var.getClass();
                    ge5Var.S(new hcr(db3Var, fr40Var));
                    return;
                case 19:
                    b();
                    return;
                case 20:
                    boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.O4)).booleanValue();
                    wgw wgwVar = (wgw) this.c;
                    Context context3 = (Context) this.d;
                    if (zBooleanValue) {
                        try {
                            try {
                                IBinder iBinderB = zs40.d(context3).b("com.google.android.gms.ads.clearcut.DynamiteClearcutLogger");
                                int i = o540.b;
                                if (iBinderB != null) {
                                    IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.clearcut.IClearcut");
                                    n540Var = iInterfaceQueryLocalInterface instanceof p540 ? (p540) iInterfaceQueryLocalInterface : new n540(iBinderB, "com.google.android.gms.ads.clearcut.IClearcut", (byte) 3);
                                }
                                wgwVar.d = n540Var;
                                ((n540) ((p540) wgwVar.d)).E3(new ngn(context3));
                                wgwVar.c = true;
                                return;
                            } catch (Exception e5) {
                                throw new zzr(e5);
                            }
                        } catch (RemoteException | zzr | NullPointerException unused2) {
                            zvz.R("Cannot dynamite load clearcut");
                            return;
                        }
                    }
                    return;
                case 21:
                    ((hh40) this.c).b.l((String) this.d);
                    return;
                case 22:
                    wh40 wh40Var = (wh40) this.c;
                    vh40 vh40Var2 = (vh40) this.d;
                    g470.A.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        zvz.N("loadJavascriptEngine > Before createJavascriptEngine");
                        Context context4 = wh40Var.b;
                        final String str = wh40Var.c;
                        vh40Var = vh40Var2;
                        try {
                            final hh40 hh40Var = new hh40(context4, wh40Var.d);
                            zvz.N("loadJavascriptEngine > After createJavascriptEngine");
                            zvz.N("loadJavascriptEngine > Before setting new engine loaded listener");
                            n35 n35Var = new n35();
                            n35Var.d = wh40Var;
                            n35Var.e = arrayList2;
                            n35Var.c = jCurrentTimeMillis;
                            n35Var.b = vh40Var;
                            n35Var.f = hh40Var;
                            hh40Var.b.W().i = new w030((Object) n35Var, (byte) 6);
                            zvz.N("loadJavascriptEngine > Before registering GmsgHandler for /jsLoaded");
                            hh40Var.k("/jsLoaded", new sh40(wh40Var, jCurrentTimeMillis, vh40Var, hh40Var));
                            ug10 ug10Var = new ug10((byte) 9);
                            th40 th40Var = new th40(wh40Var, hh40Var, ug10Var);
                            ug10Var.c = th40Var;
                            zvz.N("loadJavascriptEngine > Before registering GmsgHandler for /requestReload");
                            hh40Var.k("/requestReload", th40Var);
                            zvz.N("loadJavascriptEngine > javascriptPath: ".concat(String.valueOf(str)));
                            if (str.endsWith(".js")) {
                                zvz.N("loadJavascriptEngine > Before newEngine.loadJavascript");
                                zvz.N("loadJavascript on adWebView from path: ".concat(str));
                                final String str2 = "<!DOCTYPE html><html><head><script src=\"" + str + "\"></script></head><body></body></html>";
                                hh40.g(new Runnable() { // from class: fh40
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        String str3 = str2;
                                        hh40 hh40Var2 = hh40Var;
                                        switch (b3) {
                                            case 0:
                                                hh40Var2.b.loadUrl(str3);
                                                break;
                                            default:
                                                hh40Var2.b.loadData(str3, "text/html", "UTF-8");
                                                break;
                                        }
                                    }
                                });
                                zvz.N("loadJavascriptEngine > After newEngine.loadJavascript");
                            } else if (str.startsWith("<html>")) {
                                zvz.N("loadJavascriptEngine > Before newEngine.loadHtml");
                                zvz.N("loadHtml on adWebView from html");
                                hh40.g(new a6e(hh40Var, str, (byte) 20));
                                zvz.N("loadJavascriptEngine > After newEngine.loadHtml");
                            } else {
                                zvz.N("loadJavascriptEngine > Before newEngine.loadHtmlWrapper");
                                zvz.N("loadHtmlWrapper on adWebView from path: ".concat(str));
                                hh40.g(new Runnable() { // from class: fh40
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b;
                                        String str3 = str;
                                        hh40 hh40Var2 = hh40Var;
                                        switch (b3) {
                                            case 0:
                                                hh40Var2.b.loadUrl(str3);
                                                break;
                                            default:
                                                hh40Var2.b.loadData(str3, "text/html", "UTF-8");
                                                break;
                                        }
                                    }
                                });
                                zvz.N("loadJavascriptEngine > After newEngine.loadHtmlWrapper");
                            }
                            zvz.N("loadJavascriptEngine > Before calling ADMOB_UI_HANDLER.postDelayed");
                            m170.l.postDelayed(new kh40(wh40Var, vh40Var, hh40Var, arrayList2, jCurrentTimeMillis, (byte) 1), ((Integer) qb40.d.c.a(xa40.c)).intValue());
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                            zvz.U("Error creating webview.", th);
                            qa40 qa40Var = xa40.s7;
                            qb40 qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                vh40Var.C("SdkJavascriptFactory.loadJavascriptEngine.createJavascriptEngine", th);
                                return;
                            } else if (((Boolean) qb40Var.c.a(xa40.u7)).booleanValue()) {
                                g470.A.g.g("SdkJavascriptFactory.loadJavascriptEngine", th);
                                vh40Var.B();
                                return;
                            } else {
                                g470.A.g.h("SdkJavascriptFactory.loadJavascriptEngine", th);
                                vh40Var.B();
                                return;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        vh40Var = vh40Var2;
                    }
                    break;
                case 23:
                    r760 r760Var = g470.A.b;
                    r760.c(((zzbqv) this.d).a, (AdOverlayInfoParcel) this.c, true, null);
                    return;
                case 24:
                    ((e9y) ((jb40) this.c).c).b.evaluateJavascript((String) this.d, null);
                    return;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    sp40 sp40Var = (sp40) this.d;
                    try {
                        sp40Var.a(nw.a((Context) this.c));
                        return;
                    } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e6) {
                        sp40Var.b(e6);
                        zvz.U("Exception while getting advertising Id info", e6);
                        return;
                    }
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    vr40 vr40Var = (vr40) this.c;
                    String str3 = (String) this.d;
                    iq40 iq40Var = vr40Var.g;
                    if (iq40Var != null) {
                        iq40Var.c("error", "what", "ExoPlayerAdapter error", "extra", str3);
                        return;
                    }
                    return;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    super/*android.webkit.WebView*/.loadUrl((String) this.d);
                    return;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    qv40 qv40Var = (qv40) this.c;
                    Runnable runnable2 = (Runnable) this.d;
                    int i2 = qv40.r;
                    cn1.t("Adapters must be initialized on the main thread.");
                    HashMap map = g470.A.g.d().n().c;
                    if (map.isEmpty()) {
                        return;
                    }
                    if (runnable2 != null) {
                        try {
                            runnable2.run();
                        } catch (Throwable th7) {
                            zvz.X("Could not initialize rewarded ads.", th7);
                            return;
                        }
                        break;
                    }
                    if (((ui40) ((AtomicReference) qv40Var.d.a.e).get()) != null) {
                        HashMap map2 = new HashMap();
                        Iterator it = map.values().iterator();
                        while (it.hasNext()) {
                            for (mi40 mi40Var : ((ni40) it.next()).a) {
                                String str4 = mi40Var.b;
                                for (String str5 : mi40Var.a) {
                                    if (!map2.containsKey(str5)) {
                                        map2.put(str5, new ArrayList());
                                    }
                                    if (str4 != null) {
                                        ((List) map2.get(str5)).add(str4);
                                    }
                                }
                            }
                        }
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : map2.entrySet()) {
                            String str6 = (String) entry.getKey();
                            try {
                                qg50 qg50VarA = qv40Var.e.a(str6, jSONObject);
                                if (qg50VarA != null) {
                                    oq50 oq50Var = (oq50) qg50VarA.b;
                                    boolean zA = oq50Var.a();
                                    wi40 wi40Var = oq50Var.a;
                                    if (!zA) {
                                        try {
                                            if (wi40Var.F()) {
                                                try {
                                                    wi40Var.v0(new ngn(qv40Var.b), (kh50) qg50VarA.c, (List) entry.getValue());
                                                    zvz.R("Initialized rewarded video mediation adapter " + str6);
                                                } catch (Throwable th8) {
                                                    throw new zzfaw(th8);
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            throw new zzfaw(th9);
                                        }
                                    }
                                }
                            } catch (zzfaw e7) {
                                zvz.X("Failed to initialize rewarded video mediation adapter \"" + str6 + "\"", e7);
                            }
                        }
                        return;
                    }
                    return;
                default:
                    yw40 yw40Var = (yw40) this.c;
                    Throwable th10 = (Throwable) this.d;
                    boolean zBooleanValue2 = ((Boolean) qb40.d.c.a(xa40.V9)).booleanValue();
                    Context context5 = yw40Var.a;
                    if (zBooleanValue2) {
                        wl40 wl40VarG = vl40.g(context5);
                        yw40Var.i = wl40VarG;
                        wl40VarG.c("AttributionReporting.getUpdatedUrlAndRegisterSource", th10);
                        return;
                    } else {
                        wl40 wl40VarE = vl40.e(context5);
                        yw40Var.h = wl40VarE;
                        wl40VarE.c("AttributionReportingSampled.getUpdatedUrlAndRegisterSource", th10);
                        return;
                    }
            }
        } finally {
            ((ed4) this.d).h = null;
        }
        ((ed4) this.d).h = null;
    }

    public String toString() {
        switch (this.b) {
            case 0:
                xq50 xq50Var = new xq50(d660.class.getSimpleName());
                c660 c660Var = (c660) this.d;
                m330 m330Var = new m330((byte) 22, false);
                ((m330) xq50Var.e).d = m330Var;
                xq50Var.e = m330Var;
                m330Var.c = c660Var;
                return xq50Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ d660(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }
}
