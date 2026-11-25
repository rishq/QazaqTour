package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ypu implements gw6, yzw, h4e, b260, fs30, a350, ai40, d550, c060 {
    public final /* synthetic */ byte b;

    public ypu(gjk gjkVar) {
        this.b = (byte) 12;
    }

    public static final SharedPreferences d(Context context) {
        try {
            return context.getSharedPreferences("google_ads_flags", 0);
        } catch (IllegalStateException e) {
            zvz.X("", e);
            return null;
        }
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 19:
                ((b150) obj).n();
                break;
            case 20:
                ((y070) obj).i1();
                break;
            default:
                ((h450) obj).Q();
                break;
        }
    }

    @Override // defpackage.h4e
    public Object apply(Object obj) {
        List list = (List) obj;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return ((s930) list.get(0)).a();
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 15:
                pz60.c.get();
                Boolean bool = (Boolean) rz60.k.a();
                bool.getClass();
                return bool;
            case 16:
                tz60.c.get();
                Boolean bool2 = (Boolean) wz60.b.a();
                bool2.getClass();
                return bool2;
            case 18:
                uv60.c.get();
                Boolean bool3 = (Boolean) wv60.a.a();
                bool3.getClass();
                return bool3;
            case 23:
                cw60.c.get();
                Long l = (Long) fw60.F.a();
                l.getClass();
                return l;
            case 24:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.m.a()).longValue());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                Long l2 = (Long) fw60.H.a();
                l2.getClass();
                return l2;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ay60.c.get();
                Boolean bool4 = (Boolean) cy60.c.a();
                bool4.getClass();
                return bool4;
            default:
                return -1;
        }
    }

    @Override // defpackage.ai40
    public JSONObject c(Object obj) throws JSONException {
        be50 be50Var = (be50) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) qb40.d.c.a(xa40.V8)).booleanValue()) {
            jSONObject2.put("ad_request_url", be50Var.c.f);
            jSONObject2.put("ad_request_post_body", be50Var.c.c);
        }
        mm40 mm40Var = be50Var.c;
        ee50 ee50Var = be50Var.a;
        jSONObject2.put("base_url", mm40Var.b);
        jSONObject2.put("signals", be50Var.b);
        jSONObject3.put("body", ee50Var.c);
        jSONObject3.put("headers", ua40.f.a.i(ee50Var.b));
        jSONObject3.put("response_code", ee50Var.a);
        jSONObject3.put("latency", ee50Var.d);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", be50Var.c.h);
        return jSONObject;
    }

    @Override // defpackage.fs30
    public /* synthetic */ cs30[] e(Uri uri, Map map) {
        AtomicInteger atomicInteger = ts40.v;
        return new cs30[]{new jw30(), new nv30()};
    }

    @Override // defpackage.yzw
    public long i(long j) {
        return -1L;
    }

    public String toString() {
        switch (this.b) {
            case 3:
                return "<Internal-Null-Value>";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ypu(byte b) {
        this.b = b;
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) {
    }
}
