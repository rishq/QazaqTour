package defpackage;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzbjz;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzduh;
import com.google.android.gms.internal.ads.zzeez;
import io.netty.handler.codec.http.HttpConstants;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jg40 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jg40(gu50 gu50Var, vp40 vp40Var) {
        this.a = (byte) 16;
        this.b = gu50Var;
    }

    private final lpi b(Object obj) {
        gu50 gu50Var = (gu50) this.b;
        Exception exc = (Exception) obj;
        synchronized (gu50Var) {
            gu50Var.b = true;
            throw exc;
        }
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) throws JSONException, zzduh {
        vk60 vk60Var;
        z460 z460VarG;
        sk50 sk50Var;
        int i = 0;
        byte b = 5;
        byte b2 = 10;
        byte b3 = 4;
        byte b4 = 2;
        switch (this.a) {
            case 0:
                hg40 hg40Var = (hg40) obj;
                sp40 sp40Var = new sp40();
                ig40 ig40Var = new ig40(sp40Var);
                zzbjz zzbjzVar = (zzbjz) this.b;
                Parcel parcelL0 = hg40Var.l0();
                m540.c(parcelL0, zzbjzVar);
                m540.e(parcelL0, ig40Var);
                hg40Var.d2(2, parcelL0);
                return sp40Var;
            case 1:
                Object obj2 = this.b;
                sp40 sp40Var2 = new sp40();
                m170 m170Var = g470.A.c;
                String string = UUID.randomUUID().toString();
                if40.o.a(string, new ki40(sp40Var2));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", string);
                jSONObject.put("args", (JSONObject) obj2);
                ((xh40) obj).n("google.afma.activeView.handleUpdate", jSONObject);
                return sp40Var2;
            case 2:
                do40 do40Var = (do40) this.b;
                Map map = (Map) obj;
                if (map != null) {
                    try {
                        for (String str : map.keySet()) {
                            JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                            if (jSONArrayOptJSONArray != null) {
                                synchronized (do40Var.h) {
                                    try {
                                        int length = jSONArrayOptJSONArray.length();
                                        synchronized (do40Var.h) {
                                            try {
                                                vk60Var = (vk60) do40Var.b.get(str);
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                            break;
                                        }
                                        if (vk60Var == null) {
                                            fo40.a("Cannot find the corresponding resource object for " + str);
                                        } else {
                                            for (int i2 = 0; i2 < length; i2++) {
                                                String string2 = jSONArrayOptJSONArray.getJSONObject(i2).getString("threat_type");
                                                vk60Var.d();
                                                wk60.C((wk60) vk60Var.c, string2);
                                            }
                                            do40Var.f |= length > 0;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } catch (JSONException e) {
                        if (((Boolean) kc40.a.e()).booleanValue()) {
                            zvz.S("Failed to get SafeBrowsing metadata", e);
                        }
                        return ha50.d(new Exception("Safebrowsing report transmission failed."));
                    }
                }
                if (do40Var.f) {
                    synchronized (do40Var.h) {
                        yj60 yj60Var = do40Var.a;
                        yj60Var.d();
                        fl60.N((fl60) yj60Var.c, 10);
                        break;
                    }
                }
                boolean z = do40Var.f;
                if (!(z && do40Var.g.h) && (!(do40Var.k && do40Var.g.g) && (z || !do40Var.g.e))) {
                    return f660.c;
                }
                synchronized (do40Var.h) {
                    try {
                        for (vk60 vk60Var2 : do40Var.b.values()) {
                            yj60 yj60Var2 = do40Var.a;
                            wk60 wk60Var = (wk60) vk60Var2.c();
                            yj60Var2.d();
                            fl60.F((fl60) yj60Var2.c, wk60Var);
                        }
                        yj60 yj60Var3 = do40Var.a;
                        ArrayList arrayList = do40Var.c;
                        yj60Var3.d();
                        fl60.D((fl60) yj60Var3.c, arrayList);
                        yj60 yj60Var4 = do40Var.a;
                        ArrayList arrayList2 = do40Var.d;
                        yj60Var4.d();
                        fl60.E((fl60) yj60Var4.c, arrayList2);
                        if (((Boolean) kc40.a.e()).booleanValue()) {
                            StringBuilder sb = new StringBuilder("Sending SB report\n  url: " + ((fl60) do40Var.a.c).B() + "\n  clickUrl: " + ((fl60) do40Var.a.c).A() + "\n  resources: \n");
                            for (wk60 wk60Var2 : Collections.unmodifiableList(((fl60) do40Var.a.c).C())) {
                                sb.append("    [");
                                sb.append(wk60Var2.z());
                                sb.append("] ");
                                sb.append(wk60Var2.B());
                            }
                            fo40.a(sb.toString());
                        }
                        byte[] bArrC = ((fl60) do40Var.a.c()).c();
                        String str2 = do40Var.g.c;
                        new qi40(do40Var.e);
                        ag40 ag40VarA = qi40.a(1, str2, null, bArrC);
                        if (((Boolean) kc40.a.e()).booleanValue()) {
                            ag40VarA.b.k(new hl30((byte) 9), qp40.a);
                        }
                        z460VarG = ha50.g(ag40VarA, new ew30(b), qp40.g);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return z460VarG;
            case 3:
                String str3 = (String) qb40.d.c.a(xa40.Q9);
                Uri.Builder builder = (Uri.Builder) this.b;
                builder.appendQueryParameter(str3, "12");
                return ha50.e(builder.toString());
            case 4:
                ((f2w) this.b).s((Throwable) obj);
                return f660.c;
            case 5:
                return ((od50) this.b).a((zzbud) obj);
            case 6:
                return obj != null ? (z460) this.b : ha50.d(new zzeez(1, "Retrieve required value in native ad response failed."));
            case 7:
                a850 a850Var = (a850) this.b;
                gt40 gt40VarA = a850Var.c.a(zzr.e0(), null, null);
                e840 e840Var = new e840(gt40VarA);
                a850Var.a(gt40VarA);
                gt40VarA.W().i = new vo30(e840Var, HttpConstants.CR);
                gt40VarA.loadUrl((String) qb40.d.c.a(xa40.J3));
                return e840Var;
            case 8:
                qd50 qd50Var = (qd50) obj;
                return ha50.e(new zp50(new vp40(((bd50) this.b).c, b2), gi40.k(new InputStreamReader(qd50Var.a), qd50Var.b)));
            case 9:
                String str4 = (String) obj;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String str5 = (String) this.b;
                try {
                    jSONObject4.put("headers", new JSONObject());
                    jSONObject4.put("body", str4);
                    jSONObject3.put("base_url", "");
                    jSONObject3.put("signals", new JSONObject(str5));
                    jSONObject2.put("request", jSONObject3);
                    jSONObject2.put("response", jSONObject4);
                    jSONObject2.put("flags", new JSONObject());
                    return ha50.e(jSONObject2);
                } catch (JSONException e2) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e2.getCause())));
                }
            case 10:
                return ((ii40) this.b).b((JSONObject) obj);
            case 11:
                return ha50.e(new zp50(new vp40(((cd50) this.b).d, b2), gi40.k(new StringReader(((JSONObject) obj).toString()), null)));
            case 12:
                xl50 xl50Var = (xl50) this.b;
                Throwable th4 = (Throwable) obj;
                if (((Boolean) qb40.d.c.a(xa40.h2)).booleanValue()) {
                    om50 om50Var = xl50Var.a;
                    g470.A.g.h("OptionalSignalTimeout:" + om50Var.b(), th4);
                }
                return f660.c;
            case 13:
                Throwable th5 = (Throwable) obj;
                String str6 = "";
                ((xm50) this.b).c.a(new kd50(th5, b3));
                if (th5 instanceof SecurityException) {
                    sk50Var = new sk50(str6, b4, b4);
                } else if (th5 instanceof IllegalStateException) {
                    sk50Var = new sk50(str6, 3, b4);
                } else if (th5 instanceof IllegalArgumentException) {
                    sk50Var = new sk50(str6, b3, b4);
                } else {
                    sk50Var = th5 instanceof TimeoutException ? new sk50(str6, b, b4) : new sk50(str6, i, b4);
                }
                return ha50.e(sk50Var);
            case 14:
                return ha50.e(new gk50((String) ((ck50) this.b).c, b3));
            case 15:
                k3l k3lVar = (k3l) this.b;
                hr50 hr50Var = (hr50) obj;
                if (hr50Var != null) {
                    br50 br50Var = hr50Var.a;
                    bo50 bo50Var = hr50Var.b;
                    if (bo50Var != null) {
                        k940 k940VarA = q940.A();
                        i940 i940VarC = j940.C();
                        l940 l940Var = l940.IN_MEMORY;
                        i940VarC.d();
                        ((j940) i940VarC.c).z(l940Var);
                        n940 n940VarC = n940.C();
                        i940VarC.d();
                        ((j940) i940VarC.c).A(n940VarC);
                        k940VarA.d();
                        ((q940) k940VarA.c).z((j940) i940VarC.c());
                        br50Var.a.g().f.z0((q940) k940VarA.c());
                        return k3lVar.R(br50Var, bo50Var.b);
                    }
                }
                throw new zzduh(1, "Empty prefetch");
            case 16:
                return b(obj);
            default:
                return ha50.e(((or50) this.b).a(obj));
        }
    }

    public /* synthetic */ jg40(li40 li40Var, Object obj) {
        this.a = (byte) 1;
        this.b = obj;
    }

    public /* synthetic */ jg40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
