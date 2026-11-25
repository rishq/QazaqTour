package defpackage;

import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.zzbqv;
import com.google.android.gms.internal.ads.zzfaw;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o950 {
    public final mq50 a;
    public final n950 b;

    public o950(mq50 mq50Var, n950 n950Var) {
        this.a = mq50Var;
        this.b = n950Var;
    }

    public final ck40 a(String str) throws RemoteException {
        ui40 ui40Var = (ui40) ((AtomicReference) this.a.e).get();
        if (ui40Var == null) {
            zvz.W("Unexpected call to adapter creator.");
            k530.k();
            return null;
        }
        ck40 ck40VarT = ui40Var.t(str);
        n950 n950Var = this.b;
        synchronized (n950Var) {
            if (n950Var.a.containsKey(str)) {
                return ck40VarT;
            }
            try {
                n950Var.a.put(str, new m950(str, ck40VarT.d(), ck40VarT.f(), true));
                return ck40VarT;
            } catch (Throwable unused) {
                return ck40VarT;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[Catch: all -> 0x0019, JSONException -> 0x005c, TryCatch #1 {JSONException -> 0x005c, blocks: (B:18:0x004b, B:20:0x0057, B:23:0x005e, B:25:0x0064, B:26:0x0069), top: B:42:0x004b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e A[Catch: all -> 0x0019, JSONException -> 0x005c, TryCatch #1 {JSONException -> 0x005c, blocks: (B:18:0x004b, B:20:0x0057, B:23:0x005e, B:25:0x0064, B:26:0x0069), top: B:42:0x004b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 A[Catch: all -> 0x0019, JSONException -> 0x005c, TryCatch #1 {JSONException -> 0x005c, blocks: (B:18:0x004b, B:20:0x0057, B:23:0x005e, B:25:0x0064, B:26:0x0069), top: B:42:0x004b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0069 A[Catch: all -> 0x0019, JSONException -> 0x005c, TRY_LEAVE, TryCatch #1 {JSONException -> 0x005c, blocks: (B:18:0x004b, B:20:0x0057, B:23:0x005e, B:25:0x0064, B:26:0x0069), top: B:42:0x004b, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14, types: [ui40] */
    /* JADX WARN: Type inference failed for: r5v15, types: [wi40] */
    /* JADX WARN: Type inference failed for: r5v16, types: [lj40] */
    /* JADX WARN: Type inference failed for: r5v17, types: [wi40] */
    /* JADX WARN: Type inference failed for: r5v18, types: [lj40] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ui40] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final oq50 b(String str, JSONObject jSONObject) throws zzfaw {
        ?? Z;
        String string;
        n950 n950Var = this.b;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                Z = new lj40(new AdMobAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                Z = new lj40(new zzbqv());
            } else {
                Z = (ui40) ((AtomicReference) this.a.e).get();
                if (Z == 0) {
                    zvz.W("Unexpected call to adapter creator.");
                    throw new RemoteException();
                }
                if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    string = jSONObject.getString("class_name");
                    if (Z.b0(string)) {
                        Z = Z.z("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                    } else if (Z.G(string)) {
                        Z = Z.z(string);
                    } else {
                        Z = Z.z("com.google.ads.mediation.customevent.CustomEventAdapter");
                    }
                } else {
                    ?? r5 = Z;
                    if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                        try {
                            string = jSONObject.getString("class_name");
                            if (Z.b0(string)) {
                                Z = Z.z("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
                            } else if (Z.G(string)) {
                                Z = Z.z(string);
                            } else {
                                Z = Z.z("com.google.ads.mediation.customevent.CustomEventAdapter");
                            }
                        } catch (JSONException e) {
                            zvz.U("Invalid custom event.", e);
                            r5 = Z;
                            Z = r5.z(str);
                        }
                    } else {
                        Z = r5.z(str);
                    }
                }
            }
            oq50 oq50Var = new oq50(Z);
            n950Var.b(str, oq50Var);
            return oq50Var;
        } catch (Throwable th) {
            if (((Boolean) qb40.d.c.a(xa40.Z8)).booleanValue()) {
                n950Var.b(str, null);
            }
            throw new zzfaw(th);
        }
    }
}
