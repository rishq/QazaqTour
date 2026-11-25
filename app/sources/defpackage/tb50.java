package defpackage;

import android.os.IBinder;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzv;
import com.google.android.gms.internal.ads.zzbud;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tb50 implements a150, k250, s150 {
    public final ec50 b;
    public final String c;
    public final String d;
    public r050 g;
    public zze h;
    public JSONObject l;
    public JSONObject m;
    public boolean n;
    public boolean o;
    public boolean p;
    public String i = "";
    public String j = "";
    public String k = "";
    public int e = 0;
    public sb50 f = sb50.zza;

    public tb50(ec50 ec50Var, dq50 dq50Var, String str) {
        this.b = ec50Var;
        this.d = str;
        this.c = dq50Var.f;
    }

    public static JSONObject b(zze zzeVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorDomain", zzeVar.d);
        jSONObject.put("errorCode", zzeVar.b);
        jSONObject.put("errorDescription", zzeVar.c);
        zze zzeVar2 = zzeVar.e;
        jSONObject.put("underlyingError", zzeVar2 == null ? null : b(zzeVar2));
        return jSONObject;
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
        if (this.b.g()) {
            if (!((List) zp50Var.b.c).isEmpty()) {
                this.e = ((fp50) ((List) zp50Var.b.c).get(0)).b;
            }
            if (!TextUtils.isEmpty(((hp50) zp50Var.b.d).l)) {
                this.i = ((hp50) zp50Var.b.d).l;
            }
            if (!TextUtils.isEmpty(((hp50) zp50Var.b.d).m)) {
                this.j = ((hp50) zp50Var.b.d).m;
            }
            if (((hp50) zp50Var.b.d).p.length() > 0) {
                this.m = ((hp50) zp50Var.b.d).p;
            }
            qa40 qa40Var = xa40.W8;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                if (this.b.w >= ((Long) qb40Var.c.a(xa40.X8)).longValue()) {
                    this.p = true;
                    return;
                }
                if (!TextUtils.isEmpty(((hp50) zp50Var.b.d).n)) {
                    this.k = ((hp50) zp50Var.b.d).n;
                }
                if (((hp50) zp50Var.b.d).o.length() > 0) {
                    this.l = ((hp50) zp50Var.b.d).o;
                }
                ec50 ec50Var = this.b;
                JSONObject jSONObject = this.l;
                int length = jSONObject != null ? jSONObject.toString().length() : 0;
                if (!TextUtils.isEmpty(this.k)) {
                    length += this.k.length();
                }
                long j = length;
                synchronized (ec50Var) {
                    ec50Var.w += j;
                }
            }
        }
    }

    @Override // defpackage.s150
    public final void V0(cz40 cz40Var) {
        ec50 ec50Var = this.b;
        if (ec50Var.g()) {
            this.g = cz40Var.f;
            this.f = sb50.zzb;
            if (((Boolean) qb40.d.c.a(xa40.a9)).booleanValue()) {
                ec50Var.b(this.c, this);
            }
        }
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectC;
        IBinder iBinder;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", this.f);
        jSONObject.put("format", fp50.a(this.e));
        if (((Boolean) qb40.d.c.a(xa40.a9)).booleanValue()) {
            jSONObject.put("isOutOfContext", this.n);
            if (this.n) {
                jSONObject.put("shown", this.o);
            }
        }
        r050 r050Var = this.g;
        if (r050Var != null) {
            jSONObjectC = c(r050Var);
        } else {
            zze zzeVar = this.h;
            JSONObject jSONObjectC2 = null;
            if (zzeVar != null && (iBinder = zzeVar.f) != null) {
                r050 r050Var2 = (r050) iBinder;
                jSONObjectC2 = c(r050Var2);
                if (r050Var2.f.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(b(this.h));
                    jSONObjectC2.put("errors", jSONArray);
                }
            }
            jSONObjectC = jSONObjectC2;
        }
        jSONObject.put("responseInfo", jSONObjectC);
        return jSONObject;
    }

    @Override // defpackage.a150
    public final void b1(zze zzeVar) {
        ec50 ec50Var = this.b;
        if (ec50Var.g()) {
            this.f = sb50.zzc;
            this.h = zzeVar;
            if (((Boolean) qb40.d.c.a(xa40.a9)).booleanValue()) {
                ec50Var.b(this.c, this);
            }
        }
    }

    public final JSONObject c(r050 r050Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("winningAdapterClassName", r050Var.b);
        jSONObject.put("responseSecsSinceEpoch", r050Var.g);
        jSONObject.put("responseId", r050Var.c);
        qa40 qa40Var = xa40.T8;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            String str = r050Var.h;
            if (!TextUtils.isEmpty(str)) {
                zvz.R("Bidding data: ".concat(String.valueOf(str)));
                jSONObject.put("biddingData", new JSONObject(str));
            }
        }
        if (!TextUtils.isEmpty(this.i)) {
            jSONObject.put("adRequestUrl", this.i);
        }
        if (!TextUtils.isEmpty(this.j)) {
            jSONObject.put("postBody", this.j);
        }
        if (!TextUtils.isEmpty(this.k)) {
            jSONObject.put("adResponseBody", this.k);
        }
        Object obj = this.l;
        if (obj != null) {
            jSONObject.put("adResponseHeaders", obj);
        }
        Object obj2 = this.m;
        if (obj2 != null) {
            jSONObject.put("transactionExtras", obj2);
        }
        if (((Boolean) qb40Var.c.a(xa40.W8)).booleanValue()) {
            jSONObject.put("hasExceededMemoryLimit", this.p);
        }
        JSONArray jSONArray = new JSONArray();
        for (zzv zzvVar : r050Var.f) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adapterClassName", zzvVar.b);
            jSONObject2.put("latencyMillis", zzvVar.c);
            if (((Boolean) qb40.d.c.a(xa40.U8)).booleanValue()) {
                jSONObject2.put("credentials", ua40.f.a.h(zzvVar.e));
            }
            zze zzeVar = zzvVar.d;
            jSONObject2.put("error", zzeVar == null ? null : b(zzeVar));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("adNetworks", jSONArray);
        return jSONObject;
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
        if (((Boolean) qb40.d.c.a(xa40.a9)).booleanValue()) {
            return;
        }
        ec50 ec50Var = this.b;
        if (ec50Var.g()) {
            ec50Var.b(this.c, this);
        }
    }
}
