package defpackage;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzbsv;
import com.google.android.gms.internal.ads.zzduh;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class zt30 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zt30(t850 t850Var, String str, JSONObject jSONObject) {
        this.a = (byte) 2;
        this.b = t850Var;
        this.d = str;
        this.c = jSONObject;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) throws JSONException {
        byte b = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                r340 r340Var = (r340) obj4;
                String str = (String) obj2;
                t850 t850Var = (t850) obj;
                ((t850[]) obj3)[0] = t850Var;
                Context context = r340Var.d;
                zzbsv zzbsvVar = r340Var.j;
                Map map = zzbsvVar.c;
                JSONObject jSONObjectE = ym40.e(context, map, map, zzbsvVar.b, null);
                JSONObject jSONObjectH = ym40.h(r340Var.d, r340Var.j.b);
                JSONObject jSONObjectG = ym40.g(r340Var.j.b);
                JSONObject jSONObjectF = ym40.f(r340Var.d, r340Var.j.b);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("asset_view_signal", jSONObjectE);
                jSONObject.put("ad_view_signal", jSONObjectH);
                jSONObject.put("scroll_view_signal", jSONObjectG);
                jSONObject.put("lock_screen_signal", jSONObjectF);
                if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
                    jSONObject.put("click_signal", ym40.d(null, r340Var.d, r340Var.l, r340Var.k));
                }
                return t850Var.a(str, jSONObject);
            case 1:
                kz40 kz40Var = (kz40) obj4;
                f2w f2wVar = (f2w) obj3;
                lpi lpiVar = (lpi) obj2;
                cz40 cz40Var = (cz40) obj;
                if (cz40Var != null) {
                    f2wVar.c(cz40Var);
                }
                return ha50.i(lpiVar, ((Long) sc40.a.e()).longValue(), TimeUnit.MILLISECONDS, kz40Var.b);
            case 2:
                String str2 = (String) obj2;
                JSONObject jSONObject2 = (JSONObject) obj3;
                gt40 gt40Var = (gt40) obj;
                mf40 mf40Var = ((t850) obj4).h;
                sp40 sp40Var = new sp40();
                m170 m170Var = g470.A.c;
                String string = UUID.randomUUID().toString();
                mf40Var.a(string, new wf40(sp40Var));
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("id", string);
                    jSONObject3.put("args", jSONObject2);
                    gt40Var.n(str2, jSONObject3);
                    break;
                } catch (Exception e) {
                    sp40Var.b(e);
                }
                return sp40Var;
            case 3:
                ug50 ug50Var = (ug50) obj4;
                lf40 lf40Var = ug50Var.f;
                dq50 dq50Var = ug50Var.c;
                ia50 ia50Var = ug50Var.i;
                fp50 fp50Var = (fp50) obj3;
                zp50 zp50Var = (zp50) obj2;
                qa40 qa40Var = xa40.d2;
                wa40 wa40Var = qb40.d.c;
                if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
                    n830.k(g470.A, ia50Var.c, fa50.RENDERING_WEBVIEW_CREATION_START.zza());
                }
                final gt40 gt40VarA = ug50Var.b.a(dq50Var.e, fp50Var, (hp50) zp50Var.b.d);
                boolean z = fp50Var.W;
                ip50 ip50Var = fp50Var.s;
                gt40VarA.A(z);
                if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
                    n830.k(g470.A, ia50Var.c, fa50.RENDERING_WEBVIEW_CREATION_END.zza());
                }
                sp40 sp40Var2 = new sp40();
                dv40 dv40Var = ug50Var.a;
                bv40 bv40Var = new bv40(dv40Var.c, dv40Var.d, new tnt(zp50Var, fp50Var, (String) null), new m330(new cf7(ug50Var.e, sp40Var2, fp50Var, gt40VarA, dq50Var, ug50Var.g, lf40Var, ug50Var.h, ug50Var.j), gt40VarA, HttpConstants.CR), new ad2(fp50Var.a0, (byte) 8));
                if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
                    n830.k(g470.A, ia50Var.c, fa50.RENDERING_AD_COMPONENT_CREATION_END.zza());
                }
                rl60 rl60Var = bv40Var.v;
                final byte b2 = 0;
                ((h950) rl60Var.g()).a(gt40VarA, false, ug50Var.g ? lf40Var : null, ia50Var.c);
                sp40Var2.a(bv40Var);
                ((f150) bv40Var.i.g()).O1(new g150() { // from class: tg50
                    @Override // defpackage.g150
                    public final void L() {
                        byte b3 = b2;
                        gt40 gt40Var2 = gt40VarA;
                        switch (b3) {
                            case 0:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            case 1:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            case 2:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            default:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                        }
                    }
                }, qp40.g);
                String strB = ip50Var.a;
                if (((Boolean) wa40Var.a(xa40.X4)).booleanValue() && ((hg50) bv40Var.h.g()).c()) {
                    strB = yt40.b(strB, yt40.a(fp50Var));
                }
                return ha50.g(h950.b(gt40VarA, ip50Var.b, strB, ia50Var.c), new d050(gt40VarA, fp50Var, bv40Var, (byte) 1), ug50Var.d);
            case 4:
                dh50 dh50Var = (dh50) obj4;
                ia50 ia50Var2 = dh50Var.g;
                zp50 zp50Var2 = (zp50) obj3;
                fp50 fp50Var2 = (fp50) obj2;
                qa40 qa40Var2 = xa40.d2;
                wa40 wa40Var2 = qb40.d.c;
                if (((Boolean) wa40Var2.a(qa40Var2)).booleanValue()) {
                    n830.k(g470.A, ia50Var2.c, fa50.RENDERING_WEBVIEW_CREATION_START.zza());
                }
                Context context2 = dh50Var.b;
                Executor executor = dh50Var.e;
                List list = fp50Var2.u;
                ip50 ip50Var2 = fp50Var2.s;
                zzr zzrVarA = fq50.a(context2, list);
                final gt40 gt40VarA2 = dh50Var.c.a(zzrVarA, fp50Var2, (hp50) zp50Var2.b.d);
                gt40VarA2.A(fp50Var2.W);
                View viewA = (((Boolean) wa40Var2.a(xa40.A7)).booleanValue() && fp50Var2.g0) ? ry40.a(context2, gt40VarA2.K(), fp50Var2) : new k950(context2, gt40VarA2.K(), (v340) dh50Var.f.apply(fp50Var2));
                if (((Boolean) wa40Var2.a(qa40Var2)).booleanValue()) {
                    n830.k(g470.A, ia50Var2.c, fa50.RENDERING_WEBVIEW_CREATION_END.zza());
                }
                py40 py40Var = dh50Var.a;
                fv40 fv40Var = (fv40) py40Var;
                ev40 ev40Var = new ev40(fv40Var.d, fv40Var.e, new tnt(zp50Var2, fp50Var2, (String) null), new gi40(viewA, gt40VarA2, new sk40(gt40VarA2), zzrVarA.j ? new gp50(-3, 0, true) : new gp50(zzrVarA.f, zzrVarA.c, false)));
                if (((Boolean) wa40Var2.a(qa40Var2)).booleanValue()) {
                    n830.k(g470.A, ia50Var2.c, fa50.RENDERING_AD_COMPONENT_CREATION_END.zza());
                }
                rl60 rl60Var2 = ev40Var.y;
                ((h950) rl60Var2.g()).a(gt40VarA2, false, null, ia50Var2.c);
                f150 f150Var = (f150) ev40Var.m.g();
                final byte b3 = 1;
                g150 g150Var = new g150() { // from class: tg50
                    @Override // defpackage.g150
                    public final void L() {
                        byte b4 = b3;
                        gt40 gt40Var2 = gt40VarA2;
                        switch (b4) {
                            case 0:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            case 1:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            case 2:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            default:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                        }
                    }
                };
                pp40 pp40Var = qp40.g;
                f150Var.O1(g150Var, pp40Var);
                String strB2 = ip50Var2.a;
                if (((Boolean) wa40Var2.a(xa40.X4)).booleanValue() && ((hg50) ev40Var.k.g()).c()) {
                    strB2 = yt40.b(strB2, yt40.a(fp50Var2));
                }
                sp40 sp40VarB = h950.b(gt40VarA2, ip50Var2.b, strB2, ia50Var2.c);
                n660 n660Var = sp40VarB.b;
                if (fp50Var2.M) {
                    n660Var.k(new ot40(gt40VarA2, (byte) 6), executor);
                }
                n660Var.k(new l650(dh50Var, gt40VarA2, (byte) 5), executor);
                return ha50.g(sp40VarB, new dx30((Object) ev40Var, (byte) 3), pp40Var);
            case 5:
                return ha50.e(ry40.a(((wg50) obj4).b, (View) obj3, (fp50) obj2));
            case 6:
                return ha50.e(ry40.a(((gh50) obj4).b, (View) obj3, (fp50) obj2));
            case 7:
                lh50 lh50Var = (lh50) obj4;
                lf40 lf40Var2 = lh50Var.g;
                dq50 dq50Var2 = lh50Var.d;
                ia50 ia50Var3 = lh50Var.j;
                fp50 fp50Var3 = (fp50) obj3;
                zp50 zp50Var3 = (zp50) obj2;
                qa40 qa40Var3 = xa40.d2;
                wa40 wa40Var3 = qb40.d.c;
                if (((Boolean) wa40Var3.a(qa40Var3)).booleanValue()) {
                    n830.k(g470.A, ia50Var3.c, fa50.RENDERING_WEBVIEW_CREATION_START.zza());
                }
                final gt40 gt40VarA3 = lh50Var.c.a(dq50Var2.e, fp50Var3, (hp50) zp50Var3.b.d);
                boolean z2 = fp50Var3.W;
                ip50 ip50Var3 = fp50Var3.s;
                gt40VarA3.A(z2);
                if (((Boolean) wa40Var3.a(qa40Var3)).booleanValue()) {
                    n830.k(g470.A, ia50Var3.c, fa50.RENDERING_WEBVIEW_CREATION_END.zza());
                }
                sp40 sp40Var3 = new sp40();
                hv40 hv40VarA = ((iv40) lh50Var.l).a(new tnt(zp50Var3, fp50Var3, (String) null), new m330(new vl40(lh50Var.b, lh50Var.f, sp40Var3, fp50Var3, gt40VarA3, dq50Var2, lh50Var.h, lf40Var2, lh50Var.i, lh50Var.k), gt40VarA3, HttpConstants.CR));
                rl60 rl60Var3 = hv40VarA.x;
                sp40Var3.a(hv40VarA);
                if (((Boolean) wa40Var3.a(qa40Var3)).booleanValue()) {
                    n830.k(g470.A, ia50Var3.c, fa50.RENDERING_AD_COMPONENT_CREATION_END.zza());
                }
                final byte b4 = 2;
                ((f150) hv40VarA.h.g()).O1(new g150() { // from class: tg50
                    @Override // defpackage.g150
                    public final void L() {
                        byte b5 = b4;
                        gt40 gt40Var2 = gt40VarA3;
                        switch (b5) {
                            case 0:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            case 1:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            case 2:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            default:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                        }
                    }
                }, qp40.g);
                String strB3 = ip50Var3.a;
                if (((Boolean) wa40Var3.a(xa40.X4)).booleanValue() && ((hg50) hv40VarA.g.g()).c()) {
                    strB3 = yt40.b(strB3, yt40.a(fp50Var3));
                }
                ((h950) rl60Var3.g()).a(gt40VarA3, true, lh50Var.h ? lf40Var2 : null, ia50Var3.c);
                return ha50.g(h950.b(gt40VarA3, ip50Var3.b, strB3, ia50Var3.c), new d050(gt40VarA3, fp50Var3, hv40VarA, (byte) 2), lh50Var.e);
            case 8:
                ph50 ph50Var = (ph50) obj4;
                zp50 zp50Var4 = (zp50) obj3;
                fp50 fp50Var4 = (fp50) obj2;
                JSONArray jSONArray = (JSONArray) obj;
                if (jSONArray.length() == 0) {
                    return ha50.d(new zzduh(3));
                }
                dq50 dq50Var3 = (dq50) zp50Var4.a.c;
                if (dq50Var3.k <= 1) {
                    return ha50.g(ph50Var.c(zp50Var4, fp50Var4, jSONArray.getJSONObject(0)), new ew30((byte) 11), ph50Var.b);
                }
                int length = jSONArray.length();
                if (((Boolean) qb40.d.c.a(xa40.e2)).booleanValue()) {
                    ph50Var.f.a("nsl", String.valueOf(length));
                }
                pq50 pq50Var = ph50Var.d;
                int i = dq50Var3.k;
                pq50Var.b(Math.min(length, dq50Var3.k));
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    if (i2 < length) {
                        arrayList.add(ph50Var.c(zp50Var4, fp50Var4, jSONArray.getJSONObject(i2)));
                    } else {
                        arrayList.add(ha50.d(new zzduh(3)));
                    }
                }
                return ha50.e(arrayList);
            default:
                lh50 lh50Var2 = (lh50) obj4;
                lf40 lf40Var3 = lh50Var2.g;
                dq50 dq50Var4 = lh50Var2.d;
                ia50 ia50Var4 = lh50Var2.j;
                fp50 fp50Var5 = (fp50) obj3;
                zp50 zp50Var5 = (zp50) obj2;
                qa40 qa40Var4 = xa40.d2;
                wa40 wa40Var4 = qb40.d.c;
                if (((Boolean) wa40Var4.a(qa40Var4)).booleanValue()) {
                    n830.k(g470.A, ia50Var4.c, fa50.RENDERING_WEBVIEW_CREATION_START.zza());
                }
                final gt40 gt40VarA4 = lh50Var2.c.a(dq50Var4.e, fp50Var5, (hp50) zp50Var5.b.d);
                boolean z3 = fp50Var5.W;
                ip50 ip50Var4 = fp50Var5.s;
                gt40VarA4.A(z3);
                if (((Boolean) wa40Var4.a(qa40Var4)).booleanValue()) {
                    n830.k(g470.A, ia50Var4.c, fa50.RENDERING_WEBVIEW_CREATION_END.zza());
                }
                sp40 sp40Var4 = new sp40();
                mv40 mv40Var = (mv40) lh50Var2.l;
                jv40 jv40Var = new jv40(mv40Var.c, mv40Var.d, new tnt(zp50Var5, fp50Var5, (String) null), new c950(new ork(lh50Var2.b, lh50Var2.c, dq50Var4, lh50Var2.f, fp50Var5, sp40Var4, gt40VarA4, lf40Var3, lh50Var2.h, lh50Var2.i, lh50Var2.j, lh50Var2.k), gt40VarA4, (byte) 0));
                sp40Var4.a(jv40Var);
                if (((Boolean) wa40Var4.a(qa40Var4)).booleanValue()) {
                    n830.k(g470.A, ia50Var4.c, fa50.RENDERING_AD_COMPONENT_CREATION_END.zza());
                }
                gt40VarA4.c1("/reward", new we40((r450) jv40Var.w.g(), (byte) 2));
                final byte b5 = 3;
                ((f150) jv40Var.h.g()).O1(new g150() { // from class: tg50
                    @Override // defpackage.g150
                    public final void L() {
                        byte b6 = b5;
                        gt40 gt40Var2 = gt40VarA4;
                        switch (b6) {
                            case 0:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            case 1:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            case 2:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                            default:
                                if (gt40Var2.W() != null) {
                                    gt40Var2.W().g0();
                                }
                                break;
                        }
                    }
                }, qp40.g);
                rl60 rl60Var4 = jv40Var.x;
                ((h950) rl60Var4.g()).a(gt40VarA4, true, lh50Var2.h ? lf40Var3 : null, ia50Var4.c);
                String strB4 = ip50Var4.a;
                if (((Boolean) wa40Var4.a(xa40.X4)).booleanValue() && ((hg50) jv40Var.g.g()).c()) {
                    strB4 = yt40.b(strB4, yt40.a(fp50Var5));
                }
                return ha50.g(h950.b(gt40VarA4, ip50Var4.b, strB4, ia50Var4.c), new d050(gt40VarA4, fp50Var5, jv40Var, (byte) 3), lh50Var2.e);
        }
    }

    public /* synthetic */ zt30(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ zt30(ng50 ng50Var, fp50 fp50Var, zp50 zp50Var, kmu kmuVar, byte b) {
        this.a = b;
        this.b = ng50Var;
        this.c = fp50Var;
        this.d = zp50Var;
    }
}
