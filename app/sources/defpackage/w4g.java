package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w4g {
    public long a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;

    public w4g(String str, String str2, long j, long j2, Long l, Long l2, Integer num, String str3, String str4, String str5, String str6, ftg ftgVar) {
        str.getClass();
        str2.getClass();
        this.c = str;
        this.d = str2;
        this.a = j;
        this.b = j2;
        this.i = l;
        this.j = l2;
        this.k = num;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.l = ftgVar;
    }

    public static void c(w4g w4gVar, cjg cjgVar, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        yq9 yq9Var = (yq9) w4gVar.c;
        gjg gjgVar = (gjg) w4gVar.f;
        if (gjgVar == null) {
            gjgVar = new gjg();
            gjgVar.r = null;
            gjgVar.s = Long.MAX_VALUE;
            gjgVar.t = false;
            w4gVar.f = gjgVar;
        }
        gjgVar.r = cjgVar;
        gjgVar.s = j;
        edj edjVar = (edj) w4gVar.j;
        lbo lboVar = yq9Var.r;
        if (edjVar == null) {
            w4gVar.j = new edj(lboVar, 2);
        } else {
            edjVar.c = lboVar;
            edjVar.b = j2;
        }
        gjgVar.t = false;
        w4gVar.h = gjgVar;
    }

    public void a() {
        ejg ejgVar = (ejg) this.d;
        if (ejgVar == null) {
            djg djgVar = djg.NotInitialized;
            ejgVar = new ejg();
            ejgVar.r = djgVar;
            ejgVar.s = false;
            this.d = ejgVar;
        }
        ejgVar.r = djg.NotInitialized;
        ejgVar.s = false;
        this.h = ejgVar;
    }

    public void b(cjg cjgVar, long j, edj edjVar) {
        fjg fjgVar = (fjg) this.g;
        if (fjgVar == null) {
            fjgVar = new fjg();
            fjgVar.r = null;
            fjgVar.s = Long.MAX_VALUE;
            this.g = fjgVar;
        }
        fjgVar.r = cjgVar;
        fjgVar.s = j;
        edjVar.b = 0L;
        this.h = fjgVar;
    }

    public ke20 d() {
        ke20 ke20Var = (ke20) this.i;
        if (ke20Var != null) {
            return ke20Var;
        }
        k530.l("Velocity Tracker not initialized.");
        return null;
    }

    public void e(cjg cjgVar, bjg bjgVar, long j) {
        yq9 yq9Var = (yq9) this.c;
        long jO = ln1.x0(yq9Var).O(0L);
        if (!z1o.d(this.a, 9205357640488583168L) && !z1o.d(jO, this.a)) {
            this.b = z1o.i(this.b, z1o.h(jO, this.a));
        }
        this.a = jO;
        lbo lboVar = yq9Var.r;
        lboVar.getClass();
        bv3 bv3Var = or9.a;
        if (Math.abs(Float.intBitsToFloat((int) (lboVar == lbo.Vertical ? j & 4294967295L : j >> 32))) > 2.0f) {
            u8o.t(d(), cjgVar, yq9Var.r, bjgVar, (kz2) this.k, this.b);
            kz2 kz2Var = (kz2) this.l;
            pgl pglVar = (pgl) kz2Var.d;
            int i = pglVar.b;
            if (i == 3) {
                int i2 = kz2Var.c;
                kz2Var.c = i2 + 1;
                if (i2 < 0 || i2 >= i) {
                    wg3.m("Index must be between 0 and size");
                    return;
                } else {
                    long[] jArr = pglVar.a;
                    long j2 = jArr[i2];
                    jArr[i2] = j;
                }
            } else {
                pglVar.a(j);
            }
            if (kz2Var.c == 3) {
                kz2Var.c = 0;
            }
            long[] jArr2 = pglVar.a;
            int i3 = pglVar.b;
            float fIntBitsToFloat = 0.0f;
            float fIntBitsToFloat2 = 0.0f;
            for (int i4 = 0; i4 < i3; i4++) {
                fIntBitsToFloat2 += Float.intBitsToFloat((int) (jArr2[i4] >> 32));
            }
            int i5 = pglVar.b;
            float f = fIntBitsToFloat2 / i5;
            long[] jArr3 = pglVar.a;
            for (int i6 = 0; i6 < i5; i6++) {
                fIntBitsToFloat += Float.intBitsToFloat((int) (jArr3[i6] & 4294967295L));
            }
            yq9Var.n1(new zp9((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat / pglVar.b)) & 4294967295L), true));
        }
    }

    public void f(cjg cjgVar, cjg cjgVar2, bjg bjgVar, long j) {
        yq9 yq9Var = (yq9) this.c;
        if (((ke20) this.i) == null) {
            this.i = new ke20();
        }
        this.b = 0L;
        u8o.t(d(), cjgVar, yq9Var.r, bjgVar, (kz2) this.k, this.b);
        long jH = z1o.h(u8o.M(cjgVar2, yq9Var.r, bjgVar), j);
        if (((Boolean) yq9Var.s.invoke(new ctq(1))).booleanValue()) {
            this.a = ln1.x0(yq9Var).O(0L);
            yq9Var.n1(new aq9(jH));
        }
        kz2 kz2Var = (kz2) this.l;
        kz2Var.c = 0;
        ((pgl) kz2Var.d).b = 0;
    }

    public JSONObject g(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("error", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) hc40.c.e()).booleanValue() ? ((Long) hc40.f.e()).longValue() : 0L);
        k(jSONObject);
        if (((Boolean) hc40.a.e()).booleanValue()) {
            jSONObject.put("as", ((tp50) this.f).a());
        }
        return jSONObject;
    }

    public JSONObject h(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("signal", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) hc40.c.e()).booleanValue() ? ((Long) hc40.f.e()).longValue() : 0L);
        k(jSONObject);
        if (((Boolean) hc40.a.e()).booleanValue()) {
            jSONObject.put("as", ((tp50) this.f).a());
        }
        return jSONObject;
    }

    public void i(String str) {
        try {
            gw7 gw7Var = (gw7) this.j;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gsppack", true);
            jSONObject.put("fpt", new Date(this.b).toString());
            k(jSONObject);
            if (((Boolean) hc40.a.e()).booleanValue()) {
                jSONObject.put("as", ((tp50) this.f).a());
            }
            gw7Var.s(jSONObject.toString());
            jb40 jb40Var = new jb40((byte) 0, this, str);
            if (((Boolean) hc40.c.e()).booleanValue()) {
                ((rx60) this.e).b((gw7) this.j, jb40Var);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            kvf.q((Context) this.l, jo.BANNER, new to((no) new no((byte) 0).g1(bundle)), jb40Var);
        } catch (JSONException e) {
            zvz.U("Error creating JSON: ", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (((java.lang.Boolean) defpackage.qb40.d.c.a(defpackage.xa40.y9)).booleanValue() != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.d
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0
            java.lang.Object r1 = r7.i
            ib40 r1 = (defpackage.ib40) r1
            if (r1 != 0) goto L10
            java.lang.String r7 = "PACT callback is not present, please initialize the PawCustomTabsImpl."
            defpackage.zvz.T(r7)
            return
        L10:
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.a
            boolean r1 = r1.get()
            if (r1 == 0) goto L19
            return
        L19:
            java.lang.Object r1 = r7.c
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto La4
            java.lang.Object r1 = r7.j
            gw7 r1 = (defpackage.gw7) r1
            if (r1 == 0) goto La4
            if (r0 == 0) goto La4
            long r1 = r7.a
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L30
            goto L40
        L30:
            g470 r1 = defpackage.g470.A
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r3 = r7.a
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L40
            goto L52
        L40:
            qa40 r1 = defpackage.xa40.y9
            qb40 r2 = defpackage.qb40.d
            wa40 r2 = r2.c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto La4
        L52:
            java.lang.Object r1 = r7.j
            gw7 r1 = (defpackage.gw7) r1
            java.lang.Object r2 = r7.c
            java.lang.String r2 = (java.lang.String) r2
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r1.getClass()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.Object r4 = r1.e
            dw7 r4 = (defpackage.dw7) r4
            java.lang.Object r1 = r1.d
            m6g r1 = (defpackage.m6g) r1
            android.os.Bundle r5 = new android.os.Bundle     // Catch: android.os.RemoteException -> L8a
            r5.<init>()     // Catch: android.os.RemoteException -> L8a
            boolean r6 = r5.isEmpty()     // Catch: android.os.RemoteException -> L8a
            if (r6 == 0) goto L7a
            r5 = 0
        L7a:
            if (r5 == 0) goto L85
            r3.putAll(r5)     // Catch: android.os.RemoteException -> L8a
            k6g r1 = (defpackage.k6g) r1     // Catch: android.os.RemoteException -> L8a
            r1.d2(r4, r2, r3)     // Catch: android.os.RemoteException -> L8a
            goto L8a
        L85:
            k6g r1 = (defpackage.k6g) r1     // Catch: android.os.RemoteException -> L8a
            r1.E1(r4, r2)     // Catch: android.os.RemoteException -> L8a
        L8a:
            java.lang.Object r7 = r7.h
            o340 r7 = (defpackage.o340) r7
            qa40 r1 = defpackage.xa40.z9
            qb40 r2 = defpackage.qb40.d
            wa40 r2 = r2.c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.schedule(r7, r1, r3)
            return
        La4:
            java.lang.String r7 = "PACT max retry connection duration timed out"
            defpackage.zvz.N(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4g.j():void");
    }

    public void k(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = (JSONArray) this.k;
            if (jSONArray == null) {
                jSONArray = new JSONArray((String) qb40.d.c.a(xa40.B9));
                this.k = jSONArray;
            }
            jSONObject.put("eids", jSONArray);
        } catch (JSONException e) {
            zvz.U("Error fetching the PACT active eids JSON: ", e);
        }
    }
}
