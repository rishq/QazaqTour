package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzon;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class z250 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ Object c;
    public /* synthetic */ Object d;

    public /* synthetic */ z250(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        synchronized (((hv60) this.d)) {
            try {
                ((hv60) this.d).b = false;
                if (!((hv60) this.d).d.i2()) {
                    ((hv60) this.d).d.j().o.b("Connected to remote service");
                    ou60 ou60Var = ((hv60) this.d).d;
                    j660 j660Var = (j660) this.c;
                    ou60Var.S1();
                    cn1.x(j660Var);
                    ou60Var.f = j660Var;
                    ou60Var.m2();
                    ou60Var.l2();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        boolean z;
        byte b = 1;
        switch (this.b) {
            case 0:
                try {
                    ((a350) this.c).mo404a(this.d);
                    return;
                } catch (Throwable th) {
                    g470.A.g.g("EventEmitter.notify", th);
                    zvz.O("Event emitter exception.", th);
                    return;
                }
            case 1:
                int i = x550.G;
                ((gt40) this.c).b("onVideoEvent", (JSONObject) this.d);
                return;
            case 2:
                ((sa50) this.c).d.l((String) this.d);
                return;
            case 3:
                ((pb50) this.c).i.execute(new o340((sp40) this.d, (byte) 28));
                return;
            case 4:
                fc50 fc50Var = (fc50) this.c;
                String str = (String) this.d;
                ec50 ec50Var = fc50Var.d;
                synchronized (ec50Var) {
                    try {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("platform", "ANDROID");
                            if (!TextUtils.isEmpty(ec50Var.k)) {
                                jSONObject.put("sdkVersion", "afma-sdk-a-v" + ec50Var.k);
                            }
                            jSONObject.put("internalSdkVersion", ec50Var.i);
                            jSONObject.put("osVersion", Build.VERSION.RELEASE);
                            jSONObject.put("adapters", ec50Var.d.a());
                            qa40 qa40Var = xa40.c9;
                            qb40 qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                String str2 = g470.A.g.g;
                                if (!TextUtils.isEmpty(str2)) {
                                    jSONObject.put("plugin", str2);
                                }
                            }
                            long j = ec50Var.q;
                            g470 g470Var = g470.A;
                            g470Var.getClass();
                            if (j < System.currentTimeMillis() / 1000) {
                                ec50Var.o = "{}";
                            }
                            jSONObject.put("networkExtras", ec50Var.o);
                            jSONObject.put("adSlots", ec50Var.h());
                            jSONObject.put("appInfo", ec50Var.e.a());
                            String str3 = g470Var.g.d().n().e;
                            if (!TextUtils.isEmpty(str3)) {
                                jSONObject.put("cld", new JSONObject(str3));
                            }
                            if (((Boolean) qb40Var.c.a(xa40.S8)).booleanValue() && (jSONObject2 = ec50Var.p) != null) {
                                zvz.R("Server data: " + jSONObject2.toString());
                                jSONObject.put("serverData", ec50Var.p);
                            }
                            if (((Boolean) qb40Var.c.a(xa40.R8)).booleanValue()) {
                                jSONObject.put("openAction", ec50Var.v);
                                jSONObject.put("gesture", ec50Var.r);
                            }
                            jSONObject.put("isGamRegisteredTestDevice", g470Var.m.g());
                            sp50 sp50Var = ua40.f.a;
                            jSONObject.put("isSimulator", sp50.l());
                            if (((Boolean) qb40Var.c.a(xa40.e9)).booleanValue()) {
                                jSONObject.put("uiStorage", new JSONObject(ec50Var.x));
                            }
                            if (!TextUtils.isEmpty((CharSequence) qb40Var.c.a(xa40.g9))) {
                                jSONObject.put("gmaDisk", (JSONObject) ec50Var.h.b);
                            }
                            if (!TextUtils.isEmpty((CharSequence) qb40Var.c.a(xa40.f9))) {
                                jSONObject.put("userDisk", (JSONObject) ec50Var.g.b);
                            }
                        } catch (JSONException e) {
                            g470.A.g.g("Inspector.toJson", e);
                            zvz.X("Ad inspector encountered an error", e);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONObject.put("redirectUrl", str);
                        break;
                    } catch (JSONException unused) {
                    }
                }
                fc50Var.e.a("window.inspectorInfo", jSONObject.toString());
                return;
            case 5:
                if (((Boolean) qb40.d.c.a(xa40.U4)).booleanValue() && nn1.k.c) {
                    View view = (View) this.d;
                    xt50 xt50Var = (xt50) this.c;
                    cu50 cu50Var = cu50.zzc;
                    if (xt50Var.f) {
                        return;
                    }
                    xt50Var.b.a(view, cu50Var);
                    return;
                }
                return;
            case 6:
                f2w f2wVar = (f2w) this.c;
                vwh vwhVar = (vwh) this.d;
                Iterator it = ((HashMap) f2wVar.f).values().iterator();
                while (it.hasNext()) {
                    ((xt50) it.next()).a();
                }
                Timer timer = new Timer();
                timer.schedule(new bg50(f2wVar, vwhVar, timer), 1000L);
                return;
            case 7:
                ((sj50) ((xd50) ((ftg) ((f2w) this.c).g).f).e).b1((zze) this.d);
                return;
            case 8:
                ((qo50) ((f2w) this.c).g).d.b1((zze) this.d);
                return;
            case 9:
                InputStream inputStream = (InputStream) this.c;
                try {
                    try {
                        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream((ParcelFileDescriptor) this.d);
                        try {
                            kf60.x(inputStream, autoCloseOutputStream, false);
                            autoCloseOutputStream.close();
                            inputStream.close();
                            return;
                        } catch (Throwable th3) {
                            try {
                                autoCloseOutputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        if (inputStream == null) {
                            throw th5;
                        }
                        try {
                            inputStream.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (IOException unused2) {
                    return;
                }
            case 10:
                ou50.c((WebView) this.c, (String) this.d);
                return;
            case 11:
                cf7 cf7Var = (cf7) this.c;
                Runnable runnable = (Runnable) this.d;
                if (((ux50) cf7Var.j) != null || cf7Var.b) {
                    if (!cf7Var.b) {
                        runnable.run();
                        return;
                    }
                    ((x860) cf7Var.e).d("Waiting to bind to the service.", new Object[0]);
                    synchronized (((ArrayList) cf7Var.f)) {
                        ((ArrayList) cf7Var.f).add(runnable);
                        break;
                    }
                    return;
                }
                ((x860) cf7Var.e).d("Initiate binding to the service.", new Object[0]);
                synchronized (((ArrayList) cf7Var.f)) {
                    ((ArrayList) cf7Var.f).add(runnable);
                    break;
                }
                csv csvVar = new csv(cf7Var, (byte) 3);
                cf7Var.i = csvVar;
                cf7Var.b = true;
                if (((Context) cf7Var.d).bindService((Intent) cf7Var.g, csvVar, 1)) {
                    return;
                }
                ((x860) cf7Var.e).d("Failed to bind to the service.", new Object[0]);
                cf7Var.b = false;
                synchronized (((ArrayList) cf7Var.f)) {
                    ((ArrayList) cf7Var.f).clear();
                    break;
                }
                return;
            case 12:
                i23 i23Var = (i23) this.c;
                try {
                    i23Var.b.p(((to) this.d).a);
                    return;
                } catch (IllegalStateException e2) {
                    vl40.e(i23Var.getContext()).c("BaseAdView.loadAd", e2);
                    return;
                }
            case 13:
                fq60 fq60Var = (fq60) this.c;
                s2b s2bVar = (s2b) this.d;
                int i2 = fq60Var.C - s2bVar.b;
                fq60Var.C = i2;
                if (s2bVar.c) {
                    fq60Var.D = s2bVar.d;
                    fq60Var.E = true;
                }
                if (i2 == 0) {
                    ci40 ci40Var = ((at60) s2bVar.e).a;
                    if (!fq60Var.U.a.o() && ci40Var.o()) {
                        fq60Var.V = -1;
                        fq60Var.W = 0L;
                    }
                    if (!ci40Var.o()) {
                        List listAsList = Arrays.asList(((ht60) ci40Var).h);
                        i150.f(listAsList.size() == fq60Var.q.size());
                        for (int i3 = 0; i3 < listAsList.size(); i3++) {
                            ((aq60) fq60Var.q.get(i3)).b = (ci40) listAsList.get(i3);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (fq60Var.E) {
                        if (((at60) s2bVar.e).b.equals(fq60Var.U.b) && ((at60) s2bVar.e).d == fq60Var.U.r) {
                            b = 0;
                        }
                        if (b != 0) {
                            if (ci40Var.o() || ((at60) s2bVar.e).b.b()) {
                                j2 = ((at60) s2bVar.e).d;
                            } else {
                                at60 at60Var = (at60) s2bVar.e;
                                z270 z270Var = at60Var.b;
                                j2 = at60Var.d;
                                ci40Var.n(z270Var.a, fq60Var.p);
                            }
                        }
                        z = b;
                    } else {
                        z = 0;
                    }
                    long j3 = j2;
                    fq60Var.E = false;
                    fq60Var.h2((at60) s2bVar.e, 1, z, fq60Var.D, j3, -1);
                    return;
                }
                return;
            case 14:
                ((eu30) ((jp40) this.c).e).c.getWindow().setBackgroundDrawable((BitmapDrawable) this.d);
                return;
            case 15:
                ((uq60) this.c).k2((List) this.d);
                return;
            case 16:
                uq60 uq60Var = (uq60) this.d;
                Bundle bundle = (Bundle) this.c;
                uq60Var.S1();
                uq60Var.Y1();
                String string = bundle.getString("name");
                String string2 = bundle.getString("origin");
                cn1.u(string);
                cn1.u(string2);
                cn1.x(bundle.get("value"));
                ln60 ln60Var = (ln60) uq60Var.c;
                if (!ln60Var.f()) {
                    uq60Var.j().p.b("Conditional property not set since app measurement is disabled");
                    return;
                }
                zzon zzonVar = new zzon(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
                try {
                    qy60 qy60VarQ1 = uq60Var.Q1();
                    bundle.getString("app_id");
                    zzbf zzbfVarH2 = qy60VarQ1.h2(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true);
                    qy60 qy60VarQ2 = uq60Var.Q1();
                    bundle.getString("app_id");
                    zzbf zzbfVarH3 = qy60VarQ2.h2(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true);
                    qy60 qy60VarQ3 = uq60Var.Q1();
                    bundle.getString("app_id");
                    ln60Var.q().b2(new zzae(bundle.getString("app_id"), string2, zzonVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), zzbfVarH3, bundle.getLong("trigger_timeout"), zzbfVarH2, bundle.getLong("time_to_live"), qy60VarQ3.h2(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true)));
                    return;
                } catch (IllegalArgumentException unused3) {
                    return;
                }
            case 17:
                uq60 uq60Var2 = (uq60) this.d;
                ln60 ln60Var2 = (ln60) uq60Var2.c;
                uj60 uj60VarK1 = uq60Var2.K1();
                i540 i540Var = (i540) this.c;
                uj60VarK1.S1();
                uj60VarK1.S1();
                i540 i540VarC = i540.c(uj60VarK1.c2().getString("dma_consent_settings", null));
                int i4 = i540Var.a;
                if (!zp60.h(i4, i540VarC.a)) {
                    uq60Var2.j().n.a(Integer.valueOf(i4), "Lower precedence consent source ignored, proposed source");
                    return;
                }
                SharedPreferences.Editor editorEdit = uj60VarK1.c2().edit();
                editorEdit.putString("dma_consent_settings", i540Var.b);
                editorEdit.apply();
                uq60Var2.j().p.a(i540Var, "Setting DMA consent(FE)");
                ou60 ou60VarQ = ln60Var2.q();
                ou60VarQ.S1();
                ou60VarQ.Y1();
                if (ou60VarQ.k2() && ou60VarQ.Q1().f() < 241200) {
                    ln60Var2.q().f2(false);
                    return;
                }
                ou60 ou60VarQ2 = ln60Var2.q();
                ou60VarQ2.S1();
                ou60VarQ2.Y1();
                mu60 mu60Var = new mu60(b);
                mu60Var.c = ou60VarQ2;
                ou60VarQ2.c2(mu60Var);
                return;
            case 18:
                a();
                return;
            case 19:
                ((u350) this.c).mo566a((n370) this.d);
                return;
            default:
                w470 w470Var = (w470) this.c;
                try {
                    w470Var.a(((Callable) this.d).call());
                    return;
                } catch (Exception e3) {
                    w470Var.c(e3);
                    return;
                } catch (Throwable th7) {
                    w470Var.c(new RuntimeException(th7));
                    return;
                }
        }
    }

    public /* synthetic */ z250() {
        this.b = (byte) 15;
    }

    public /* synthetic */ z250(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj;
    }
}
