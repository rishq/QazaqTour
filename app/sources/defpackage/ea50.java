package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzbud;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ea50 implements k250, q150, a150, s450 {
    public final ia50 b;
    public final sa50 c;
    public final int d;

    public ea50(ia50 ia50Var, sa50 sa50Var, int i) {
        this.b = ia50Var;
        this.c = sa50Var;
        this.d = i;
    }

    @Override // defpackage.q150
    public final void D0() {
        ia50 ia50Var = this.b;
        ConcurrentHashMap concurrentHashMap = ia50Var.a;
        ConcurrentHashMap concurrentHashMap2 = ia50Var.a;
        concurrentHashMap.put("action", "loaded");
        d(ia50Var.c, ga50.e);
        if (((Boolean) qb40.d.c.a(xa40.jc)).booleanValue()) {
            concurrentHashMap2.put("mafe", true != k130.b("MUTE_AUDIO") ? "0" : "1");
        }
        this.c.b(concurrentHashMap2, false);
    }

    @Override // defpackage.k250
    public final void T0(zp50 zp50Var) {
        ia50 ia50Var = this.b;
        ia50Var.getClass();
        gi40 gi40Var = zp50Var.b;
        List list = (List) gi40Var.c;
        if (!list.isEmpty()) {
            fp50 fp50Var = (fp50) list.get(0);
            ia50Var.a("ad_format", fp50.a(fp50Var.b));
            if (fp50Var.b == 6) {
                ia50Var.a.put("as", true != ia50Var.b.g ? "0" : "1");
            }
        }
        ia50Var.a("gqi", ((hp50) gi40Var.d).b);
    }

    @Override // defpackage.s450
    public final void a(bg40 bg40Var) {
        String str;
        qa40 qa40Var = xa40.B6;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            boolean zBooleanValue = ((Boolean) wa40Var2.a(xa40.h7)).booleanValue();
            ia50 ia50Var = this.b;
            if (zBooleanValue) {
                ia50Var.a.put("sgw", String.valueOf(this.d));
            }
            sa50 sa50Var = this.c;
            if (bg40Var == null) {
                ConcurrentHashMap concurrentHashMap = ia50Var.a;
                ConcurrentHashMap concurrentHashMap2 = ia50Var.a;
                concurrentHashMap.put("action", "sgs");
                concurrentHashMap2.put("request_id", "-1");
                sa50Var.b(concurrentHashMap2, false);
                return;
            }
            zzbud zzbudVar = bg40Var.d;
            Bundle bundle = bg40Var.e;
            if (zzbudVar != null) {
                d(zzbudVar.n, ga50.d);
            } else if (bundle != null && !bundle.isEmpty()) {
                d(bundle, ga50.d);
            }
            try {
                JSONObject jSONObject = new JSONObject(TextUtils.isEmpty(bg40Var.c) ? bg40Var.b : bg40Var.c);
                ConcurrentHashMap concurrentHashMap3 = ia50Var.a;
                ConcurrentHashMap concurrentHashMap4 = ia50Var.a;
                concurrentHashMap3.put("action", "sgs");
                if (((Boolean) wa40Var2.a(xa40.o9)).booleanValue()) {
                    try {
                        str = jSONObject.getJSONObject("extras").getBoolean("accept_3p_cookie") ? "1" : "0";
                    } catch (JSONException e) {
                        zvz.U("Error retrieving JSONObject from the requestJson, ", e);
                        str = "na";
                    }
                } else {
                    str = "na";
                }
                concurrentHashMap4.put("tpc", str);
                if (zzbudVar != null) {
                    ia50Var.b(zzbudVar.b);
                }
                sa50Var.b(concurrentHashMap4, false);
            } catch (JSONException unused) {
                ConcurrentHashMap concurrentHashMap5 = ia50Var.a;
                ConcurrentHashMap concurrentHashMap6 = ia50Var.a;
                concurrentHashMap5.put("action", "sgf");
                concurrentHashMap6.put("sgf_reason", "request_invalid");
                sa50Var.b(concurrentHashMap6, false);
            }
        }
    }

    @Override // defpackage.s450
    public final void b(String str) {
        qa40 qa40Var = xa40.B6;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            boolean zBooleanValue = ((Boolean) qb40Var.c.a(xa40.h7)).booleanValue();
            ia50 ia50Var = this.b;
            if (zBooleanValue) {
                ia50Var.a.put("sgw", String.valueOf(this.d));
            }
            ia50Var.a.put("action", "sgf");
            ia50Var.a("sgf_reason", str);
            this.c.b(ia50Var.a, false);
        }
    }

    @Override // defpackage.a150
    public final void b1(zze zzeVar) {
        ia50 ia50Var = this.b;
        ia50Var.a.put("action", "ftl");
        ia50Var.a("ftl", String.valueOf(zzeVar.b));
        ia50Var.a("ed", zzeVar.d);
        if (((Boolean) qb40.d.c.a(xa40.P6)).booleanValue()) {
            ia50Var.a("emsg", zzeVar.c);
        }
        this.c.b(ia50Var.a, false);
    }

    public final void c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            long j = bundle.getLong(str);
            if (j >= 0) {
                this.b.a(str, String.valueOf(j));
            }
        }
    }

    public final void d(Bundle bundle, o160 o160Var) {
        if (!((Boolean) qb40.d.c.a(xa40.b2)).booleanValue() || bundle == null) {
            return;
        }
        String strZza = fa50.PUBLIC_API_CALLBACK.zza();
        g470.A.getClass();
        bundle.putLong(strZza, System.currentTimeMillis());
        boolean zContainsKey = bundle.containsKey("ls");
        ia50 ia50Var = this.b;
        if (zContainsKey) {
            ia50Var.a("ls", true != bundle.getBoolean("ls") ? "0" : "1");
        }
        int size = o160Var.size();
        for (int i = 0; i < size; i++) {
            ga50 ga50Var = (ga50) o160Var.get(i);
            long j = bundle.getLong(ga50Var.b.zza(), -1L);
            long j2 = bundle.getLong(ga50Var.c.zza(), -1L);
            if (j > 0 && j2 > 0) {
                ia50Var.a(ga50Var.a, String.valueOf(j2 - j));
            }
        }
        c(bundle.getBundle("client_sig_latency_key"));
        c(bundle.getBundle("gms_sig_latency_key"));
        if (((Boolean) qb40.d.c.a(xa40.h7)).booleanValue()) {
            if (bundle.containsKey("sod_h")) {
                ia50Var.a("sod_h", true != bundle.getBoolean("sod_h") ? "0" : "1");
            }
            if (bundle.containsKey("cmr")) {
                ia50Var.a("cmr", String.valueOf(bundle.getInt("cmr")));
            }
        }
    }

    @Override // defpackage.k250
    public final void q0(zzbud zzbudVar) {
        this.b.b(zzbudVar.b);
    }
}
