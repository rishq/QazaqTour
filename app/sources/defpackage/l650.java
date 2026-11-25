package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.infra.wear.datalayer.AllTrailsWearableListenerService;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzo;
import com.google.android.gms.wearable.internal.zzgp;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l650 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ Object c;
    public /* synthetic */ Object d;

    public /* synthetic */ l650(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        j470 j470Var = (j470) this.c;
        rs30 rs30Var = (rs30) this.d;
        j470Var.x = j470Var.p == null ? rs30Var : new gs30(-9223372036854775807L, 0L);
        j470Var.y = rs30Var.b();
        boolean z = false;
        if (!j470Var.F && rs30Var.b() == -9223372036854775807L) {
            z = true;
        }
        j470Var.z = z;
        j470Var.A = true == z ? 7 : 1;
        if (j470Var.t) {
            j470Var.f.s(j470Var.y, rs30Var.h(), j470Var.z);
        } else {
            j470Var.t();
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0413  */
    /* JADX WARN: Code duplicated, block: B:334:0x0420 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0227  */
    /* JADX WARN: Code duplicated, block: B:81:0x0239  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        View view;
        String strB;
        Object sx50Var;
        Long lValueOf;
        sy0 gumVar;
        on0 on0Var;
        sy0 fumVar;
        byte b = 6;
        byte b2 = 20;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        boolean z = false;
        objArr = 0;
        Object[] objArr6 = 0;
        byte b3 = 1;
        switch (this.b) {
            case 0:
                n650 n650Var = (n650) this.c;
                ViewGroup viewGroup = (ViewGroup) this.d;
                b650 b650Var = n650Var.d;
                dq50 dq50Var = n650Var.b;
                mp60 mp60Var = n650Var.a;
                synchronized (b650Var) {
                    view = b650Var.o;
                }
                if (view != null) {
                    z = viewGroup != null;
                    if (b650Var.g() == 2 || b650Var.g() == 1) {
                        mp60Var.e(dq50Var.f, String.valueOf(b650Var.g()), z);
                        return;
                    } else {
                        if (b650Var.g() == 6) {
                            mp60Var.e(dq50Var.f, "2", z);
                            mp60Var.e(dq50Var.f, "1", z);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 1:
                ((sa50) this.c).d.l((String) this.d);
                return;
            case 2:
                try {
                    ((pg40) this.d).H0(((pb50) this.c).a());
                    return;
                } catch (RemoteException e) {
                    zvz.U("", e);
                    return;
                }
            case 3:
                rc50 rc50Var = (rc50) this.c;
                Context context = (Context) this.d;
                pa50 pa50Var = rc50Var.c;
                gb40 gb40Var = g470.A.l;
                if (gb40Var.c.getAndSet(true)) {
                    return;
                }
                gb40Var.d = context;
                gb40Var.e = pa50Var;
                if (gb40Var.g != null || (strB = ew7.b(context)) == null) {
                    return;
                }
                ew7.a(context, strB, gb40Var);
                return;
            case 4:
                if (((Boolean) qb40.d.c.a(xa40.U4)).booleanValue() && nn1.k.c) {
                    ((xt50) this.c).b((View) this.d);
                    return;
                }
                return;
            case 5:
                dh50 dh50Var = (dh50) this.c;
                gt40 gt40Var = (gt40) this.d;
                gt40Var.Y0();
                dq50 dq50Var2 = dh50Var.d;
                ut40 ut40VarQ = gt40Var.q();
                zzfx zzfxVar = dq50Var2.a;
                if (zzfxVar != null && ut40VarQ != null) {
                    ut40VarQ.d4(zzfxVar);
                }
                if (!((Boolean) qb40.d.c.a(xa40.i1)).booleanValue() || gt40Var.isAttachedToWindow()) {
                    return;
                }
                gt40Var.onPause();
                gt40Var.S();
                return;
            case 6:
                ((tn50) ((f2w) this.c).g).d.b1((zze) this.d);
                return;
            case 7:
                ((qo50) ((f2w) this.c).g).e.b1((zze) this.d);
                return;
            case 8:
                ((wr50) ((sb60) this.c).h).c.R1(new vo30((qr50) this.d, b2));
                return;
            case 9:
                ((hey) this.d).b(nw50.a((Context) this.c, "GLAS"));
                return;
            case 10:
                IBinder iBinder = (IBinder) this.d;
                int i = tx50.b;
                if (iBinder == null) {
                    sx50Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.lmd.protocol.ILmdOverlayService");
                    sx50Var = iInterfaceQueryLocalInterface instanceof ux50 ? (ux50) iInterfaceQueryLocalInterface : new sx50(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService", (byte) 3);
                }
                csv csvVar = (csv) this.c;
                cf7 cf7Var = (cf7) csvVar.c;
                cf7Var.j = sx50Var;
                ((x860) cf7Var.e).d("linkToDeath", new Object[0]);
                try {
                    cf7 cf7Var2 = (cf7) csvVar.c;
                    ux50 ux50Var = (ux50) cf7Var2.j;
                    if (ux50Var == null) {
                        throw null;
                    }
                    ((wm30) ux50Var).c.linkToDeath((mm30) cf7Var2.h, 0);
                    cf7 cf7Var3 = (cf7) csvVar.c;
                    cf7Var3.b = false;
                    synchronized (((ArrayList) cf7Var3.f)) {
                        try {
                            Iterator it = ((ArrayList) ((cf7) csvVar.c).f).iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            ((ArrayList) ((cf7) csvVar.c).f).clear();
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                } catch (RemoteException e2) {
                    ((x860) ((cf7) csvVar.c).e).b(e2, "linkToDeath failed", new Object[0]);
                }
                break;
            case 11:
                rt60 rt60Var = (rt60) this.c;
                hey heyVar = (hey) this.d;
                Context context2 = (Context) rt60Var.b;
                String string = rt60.P(context2).getString("app_set_id", null);
                long j = rt60.P(context2).getLong("app_set_id_last_used_time", -1L);
                long j2 = j != -1 ? 33696000000L + j : -1L;
                if (string != null && System.currentTimeMillis() <= j2) {
                    try {
                        rt60.Q(context2);
                    } catch (vr60 e3) {
                        heyVar.a(e3);
                        return;
                    }
                    break;
                } else {
                    string = UUID.randomUUID().toString();
                    try {
                        if (!context2.getSharedPreferences("app_set_id_storage", 0).edit().putString("app_set_id", string).commit()) {
                            String strValueOf = String.valueOf(context2.getPackageName());
                            Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                            throw new vr60("Failed to store the app set ID.");
                        }
                        rt60.Q(context2);
                        if (!context2.getSharedPreferences("app_set_id_storage", 0).edit().putLong("app_set_id_creation_time", System.currentTimeMillis()).commit()) {
                            String strValueOf2 = String.valueOf(context2.getPackageName());
                            Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                            throw new vr60("Failed to store the app set ID creation time.");
                        }
                    } catch (vr60 e4) {
                        heyVar.a(e4);
                        return;
                    }
                }
                heyVar.b(new AppSetIdInfo(string, 1));
                return;
            case 12:
                mp60 mp60Var2 = (mp60) this.c;
                SharedPreferences sharedPreferences = ((Context) this.d).getSharedPreferences("admob", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                try {
                    synchronized (mp60Var2.a) {
                        try {
                            mp60Var2.f = sharedPreferences;
                            mp60Var2.g = editorEdit;
                            NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
                            mp60Var2.h = mp60Var2.f.getBoolean("use_https", mp60Var2.h);
                            mp60Var2.u = mp60Var2.f.getBoolean("content_url_opted_out", mp60Var2.u);
                            mp60Var2.i = mp60Var2.f.getString("content_url_hashes", mp60Var2.i);
                            mp60Var2.k = mp60Var2.f.getBoolean("gad_idless", mp60Var2.k);
                            mp60Var2.v = mp60Var2.f.getBoolean("content_vertical_opted_out", mp60Var2.v);
                            mp60Var2.j = mp60Var2.f.getString("content_vertical_hashes", mp60Var2.j);
                            mp60Var2.r = mp60Var2.f.getInt("version_code", mp60Var2.r);
                            if (((Boolean) wb40.g.e()).booleanValue() && qb40.d.c.j) {
                                mp60Var2.n = new gp40("", 0L);
                            } else {
                                mp60Var2.n = new gp40(mp60Var2.f.getString("app_settings_json", mp60Var2.n.e), mp60Var2.f.getLong("app_settings_last_update_ms", mp60Var2.n.f));
                            }
                            mp60Var2.o = mp60Var2.f.getLong("app_last_background_time_ms", mp60Var2.o);
                            mp60Var2.q = mp60Var2.f.getInt("request_in_session_count", mp60Var2.q);
                            mp60Var2.p = mp60Var2.f.getLong("first_ad_req_time_ms", mp60Var2.p);
                            mp60Var2.s = mp60Var2.f.getStringSet("never_pool_slots", mp60Var2.s);
                            mp60Var2.w = mp60Var2.f.getString("display_cutout", mp60Var2.w);
                            mp60Var2.B = mp60Var2.f.getInt("app_measurement_npa", mp60Var2.B);
                            mp60Var2.C = mp60Var2.f.getInt("sd_app_measure_npa", mp60Var2.C);
                            mp60Var2.D = mp60Var2.f.getLong("sd_app_measure_npa_ts", mp60Var2.D);
                            mp60Var2.x = mp60Var2.f.getString("inspector_info", mp60Var2.x);
                            mp60Var2.y = mp60Var2.f.getBoolean("linked_device", mp60Var2.y);
                            mp60Var2.z = mp60Var2.f.getString("linked_ad_unit", mp60Var2.z);
                            mp60Var2.A = mp60Var2.f.getString("inspector_ui_storage", mp60Var2.A);
                            mp60Var2.l = mp60Var2.f.getString("IABTCF_TCString", mp60Var2.l);
                            mp60Var2.m = mp60Var2.f.getInt("gad_has_consent_for_cookies", mp60Var2.m);
                            try {
                                mp60Var2.t = new JSONObject(mp60Var2.f.getString("native_advanced_settings", "{}"));
                            } catch (JSONException e5) {
                                zvz.X("Could not convert native advanced settings to json object", e5);
                            }
                            mp60Var2.m();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th3) {
                    g470.A.g.h("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread", th3);
                    zvz.O("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread, errorMessage = ", th3);
                    return;
                }
            case 13:
                uq60 uq60Var = (uq60) this.c;
                String str = (String) this.d;
                ln60 ln60Var = (ln60) uq60Var.c;
                e960 e960VarO = ln60Var.o();
                String str2 = e960VarO.r;
                if (str2 != null && !str2.equals(str)) {
                    objArr6 = 1;
                }
                e960VarO.r = str;
                if (objArr6 != 0) {
                    ln60Var.o().d2();
                    return;
                }
                return;
            case 14:
                q950 q950Var = (q950) this.c;
                uq60 uq60Var2 = (uq60) this.d;
                vv60 vv60VarX1 = uq60Var2.X1();
                ln60 ln60Var2 = (ln60) uq60Var2.c;
                if (vv60VarX1.K1().e2().i(xp60.ANALYTICS_STORAGE)) {
                    uj60 uj60VarK1 = vv60VarX1.K1();
                    ((ln60) vv60VarX1.c).o.getClass();
                    if (!uj60VarK1.Z1(System.currentTimeMillis()) && vv60VarX1.K1().t.a() != 0) {
                        lValueOf = Long.valueOf(vv60VarX1.K1().t.a());
                    }
                    if (lValueOf == null) {
                        qy60 qy60Var = ln60Var2.m;
                        ln60.c(qy60Var);
                        qy60Var.s2(q950Var, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            q950Var.j0(null);
                            return;
                        } catch (RemoteException e6) {
                            qc60 qc60Var = ln60Var2.j;
                            ln60.e(qc60Var);
                            qc60Var.h.a(e6, "getSessionId failed with exception");
                            return;
                        }
                    }
                }
                vv60VarX1.j().m.b("Analytics storage consent denied; will not get session id");
                lValueOf = null;
                if (lValueOf == null) {
                    q950Var.j0(null);
                    return;
                }
                qy60 qy60Var2 = ln60Var2.m;
                ln60.c(qy60Var2);
                qy60Var2.s2(q950Var, lValueOf.longValue());
                return;
            case 15:
                ((uq60) this.d).f2((Boolean) this.c, true);
                return;
            case 16:
                uq60 uq60Var3 = ((AppMeasurementDynamiteService) this.d).b.q;
                ln60.d(uq60Var3);
                lng lngVar = (lng) this.c;
                uq60Var3.S1();
                uq60Var3.Y1();
                lng lngVar2 = uq60Var3.f;
                if (lngVar != lngVar2) {
                    cn1.z("EventInterceptor already set.", lngVar2 == null);
                }
                uq60Var3.f = lngVar;
                return;
            case 17:
                ou60 ou60Var = (ou60) this.d;
                j660 j660Var = ou60Var.f;
                ln60 ln60Var3 = (ln60) ou60Var.c;
                if (j660Var == null) {
                    ou60Var.j().h.b("Failed to send current screen to service");
                    return;
                }
                try {
                    du60 du60Var = (du60) this.c;
                    if (du60Var == null) {
                        j660Var.l1(0L, null, null, ln60Var3.b.getPackageName());
                    } else {
                        j660Var.l1(du60Var.c, du60Var.a, du60Var.b, ln60Var3.b.getPackageName());
                    }
                    ou60Var.m2();
                    return;
                } catch (RemoteException e7) {
                    ou60Var.j().h.a(e7, "Failed to send current screen to the service");
                    return;
                }
            case 18:
                zzo zzoVar = (zzo) this.c;
                ou60 ou60Var2 = (ou60) this.d;
                j660 j660Var2 = ou60Var2.f;
                if (j660Var2 == null) {
                    ou60Var2.j().h.b("Failed to send consent settings to service");
                    return;
                }
                try {
                    j660Var2.y2(zzoVar);
                    ou60Var2.m2();
                    return;
                } catch (RemoteException e8) {
                    ou60Var2.j().h.a(e8, "Failed to send consent settings to the service");
                    return;
                }
            case 19:
                ou60 ou60Var3 = ((hv60) this.d).d;
                ComponentName componentName = (ComponentName) this.c;
                ou60Var3.S1();
                if (ou60Var3.f != null) {
                    ou60Var3.f = null;
                    ou60Var3.j().p.a(componentName, "Disconnected from device MeasurementService");
                    ou60Var3.S1();
                    ou60Var3.g2();
                    return;
                }
                return;
            case 20:
                ir30 ir30Var = (ir30) this.c;
                synchronized (((zh8) this.d)) {
                }
                int i2 = vi50.a;
                ow60 ow60Var = ir30Var.b.b.s;
                ow60Var.i(ow60Var.j((z270) ow60Var.d.g), 1013, new q760((byte) 10));
                return;
            case 21:
                a();
                return;
            default:
                AllTrailsWearableListenerService allTrailsWearableListenerService = ((xu30) this.d).d;
                zzgp zzgpVar = (zzgp) this.c;
                zzgpVar.getClass();
                String strZ = zzgpVar.Z();
                byte[] bArr = zzgpVar.d;
                bArr.getClass();
                w5q w5qVarT = e3o.t(strZ, new String(bArr, Charsets.UTF_8));
                byte b4 = 4;
                if (w5qVarT instanceof p5q) {
                    int i3 = f30.b[((p5q) w5qVarT).a.ordinal()];
                    if (i3 == 1) {
                        ((pcz) allTrailsWearableListenerService.g()).w(b9m.WatchApp);
                        return;
                    }
                    if (i3 == 2) {
                        ((pcz) allTrailsWearableListenerService.g()).E(b9m.WatchApp);
                        return;
                    }
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                return;
                            }
                            k530.a();
                            return;
                        } else {
                            qdz qdzVarG = allTrailsWearableListenerService.g();
                            b9m b9mVar = b9m.WatchApp;
                            pcz pczVar = (pcz) qdzVarG;
                            b9mVar.getClass();
                            ln1.f0(pczVar.k, null, null, new ybz(pczVar, b9mVar, objArr5 == true ? 1 : 0, b3), 3);
                            return;
                        }
                    }
                    qdz qdzVarG2 = allTrailsWearableListenerService.g();
                    b9m b9mVar2 = b9m.WatchApp;
                    pcz pczVar2 = (pcz) qdzVarG2;
                    b9mVar2.getClass();
                    pczVar2.q.a();
                    b40 b40Var = pczVar2.Q;
                    if (b40Var != null) {
                        b40Var.setMarkedForSync(true);
                        abz abzVar = pczVar2.R;
                        if (abzVar != null) {
                            pczVar2.l.updateTrackWithSystemTime(abzVar, System.currentTimeMillis());
                        }
                        ln1.f0(pczVar2.k, null, null, new zbz(pczVar2, b40Var, b9mVar2, null), 3);
                        pczVar2.x.a.b(new nmt(b40Var.getDataUid()));
                        return;
                    }
                    return;
                }
                if (w5qVarT instanceof s5q) {
                    ((pcz) allTrailsWearableListenerService.g()).E(((s5q) w5qVarT).a);
                    return;
                }
                if (w5qVarT instanceof n5q) {
                    qdz qdzVarG3 = allTrailsWearableListenerService.g();
                    long j3 = ((n5q) w5qVarT).a;
                    pcz pczVar3 = (pcz) qdzVarG3;
                    swf swfVar = pczVar3.p;
                    ahv ahvVar = new ahv(0L, j3);
                    sgm sgmVar = sgm.WEARABLE;
                    sgmVar.getClass();
                    cn1.h0(new bfw(ddw.f(ahvVar), new bis(new suu(swfVar, sgmVar, b2), b2), z ? (byte) 1 : (byte) 0), new weu("TrackRecorder", d6e.i(j3, "Failed to load route, trailRemoteId: "), (byte) 3), new obz(pczVar3, z ? (byte) 1 : (byte) 0));
                    return;
                }
                if (w5qVarT instanceof r5q) {
                    qdz qdzVarG4 = allTrailsWearableListenerService.g();
                    rq20 rq20Var = ((r5q) w5qVarT).a;
                    pcz pczVar4 = (pcz) qdzVarG4;
                    tcz tczVar = pczVar4.x;
                    wvh wvhVar = pczVar4.i;
                    d7s d7sVarG = ((r7s) wvhVar.get()).g();
                    String strValueOf3 = String.valueOf(d7sVarG != null ? Long.valueOf(d7sVarG.b) : null);
                    d7s d7sVarG2 = ((r7s) wvhVar.get()).g();
                    boolean z2 = (d7sVarG2 != null ? hzg.a0(d7sVarG2.b) : null) != null;
                    eez eezVar = pczVar4.W;
                    eezVar.getClass();
                    int i4 = qcz.a[rq20Var.ordinal()];
                    if (i4 == 1) {
                        fumVar = new fum(Boolean.valueOf(eezVar == eez.PAUSED), Boolean.valueOf(eezVar.isRecording()), Boolean.valueOf(z2), strValueOf3);
                    } else if (i4 == 2) {
                        fumVar = new w((byte) 27);
                    } else {
                        if (i4 != 3) {
                            k530.a();
                            return;
                        }
                        fumVar = new ium(Boolean.valueOf(eezVar == eez.PAUSED), Boolean.valueOf(eezVar.isRecording()), Boolean.valueOf(z2), strValueOf3);
                    }
                    tczVar.a.b(fumVar);
                    return;
                }
                if (!(w5qVarT instanceof l5q)) {
                    if (Intrinsics.f(w5qVarT, o5q.a)) {
                        odz odzVarH = allTrailsWearableListenerService.h();
                        ln1.f0(odzVarH.b, odzVarH.c, null, new ea(odzVarH, objArr3 == true ? 1 : 0, (byte) 25), 2);
                        return;
                    }
                    if (Intrinsics.f(w5qVarT, q5q.a)) {
                        to6 to6Var = allTrailsWearableListenerService.m;
                        if (to6Var != null) {
                            ln1.f0(to6Var, null, null, new l0(allTrailsWearableListenerService, objArr2 == true ? 1 : 0, (byte) 8), 3);
                            return;
                        } else {
                            Intrinsics.l("coroutineScope");
                            throw null;
                        }
                    }
                    if (Intrinsics.f(w5qVarT, t5q.a)) {
                        odz odzVarH2 = allTrailsWearableListenerService.h();
                        ln1.f0(odzVarH2.b, odzVarH2.c, null, new c1w(odzVarH2, objArr == true ? 1 : 0, b4), 2);
                        return;
                    } else if (w5qVarT == null) {
                        d6e.C("Unrecognized wear message on path ", zzgpVar.Z(), "WearableListenerService");
                        return;
                    } else {
                        k530.a();
                        return;
                    }
                }
                l5q l5qVar = (l5q) w5qVarT;
                p9b p9bVar = allTrailsWearableListenerService.j;
                if (p9bVar == null) {
                    Intrinsics.l("logWearAnalyticsMessage");
                    throw null;
                }
                if (l5qVar.equals(u5q.a)) {
                    gumVar = new w((byte) 1);
                } else {
                    if (!l5qVar.equals(v5q.a)) {
                        if (l5qVar instanceof m5q) {
                            int i5 = nfj.a[((m5q) l5qVar).a.ordinal()];
                            if (i5 == 1) {
                                on0Var = on0.CueSheet;
                            } else if (i5 == 2) {
                                on0Var = on0.Map;
                            } else {
                                k530.a();
                            }
                            gumVar = new gum(on0Var);
                        } else {
                            k530.a();
                        }
                        if (l5qVar.equals(v5q.a)) {
                            odz odzVarH3 = allTrailsWearableListenerService.h();
                            ln1.f0(odzVarH3.b, odzVarH3.c, null, new xcz(odzVarH3, objArr4 == true ? 1 : 0, b), 2);
                            return;
                        } else {
                            if (!l5qVar.equals(u5q.a) || (l5qVar instanceof m5q)) {
                                return;
                            }
                            k530.a();
                            return;
                        }
                    }
                    z6s z6sVarN = ((r7s) ((a7s) p9bVar.d)).n();
                    gumVar = new hum(z6sVarN.a, Boolean.valueOf(z6sVarN.b));
                }
                ((hz0) p9bVar.c).b(gumVar);
                if (l5qVar.equals(v5q.a)) {
                    odz odzVarH4 = allTrailsWearableListenerService.h();
                    ln1.f0(odzVarH4.b, odzVarH4.c, null, new xcz(odzVarH4, objArr4 == true ? 1 : 0, b), 2);
                    return;
                } else if (l5qVar.equals(u5q.a)) {
                    return;
                } else {
                    return;
                }
        }
    }

    public /* synthetic */ l650() {
        this.b = HttpConstants.CR;
    }

    public /* synthetic */ l650(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.c = obj2;
        this.d = obj;
    }
}
