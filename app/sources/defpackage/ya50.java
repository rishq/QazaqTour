package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ya50 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;

    public /* synthetic */ ya50(wl60 wl60Var, byte b) {
        this.a = b;
        this.b = wl60Var;
    }

    public md50 a() {
        Context contextA = ((iu40) this.b).a();
        md50 md50Var = new md50();
        md50Var.i = (byte) 1;
        md50Var.g = new z640(contextA, g470.A.r.q(), (jd50) md50Var, (jd50) md50Var);
        return md50Var;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.wl60
    public final Object g() {
        String strValueOf;
        Object r260Var;
        byte b = this.a;
        wl60 wl60Var = this.b;
        switch (b) {
            case 0:
                za50 za50Var = (za50) wl60Var.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                Set setO = kdw.o(za50Var, pp40Var);
                av50.b(setO);
                return setO;
            case 1:
                za50 za50Var2 = (za50) wl60Var.g();
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                Set setO2 = kdw.o(za50Var2, pp40Var2);
                av50.b(setO2);
                return setO2;
            case 2:
                za50 za50Var3 = (za50) wl60Var.g();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                Set setO3 = kdw.o(za50Var3, pp40Var3);
                av50.b(setO3);
                return setO3;
            case 3:
                tb50 tb50Var = (tb50) wl60Var.g();
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new i450(tb50Var, pp40Var4);
            case 4:
                tb50 tb50Var2 = (tb50) wl60Var.g();
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new i450(tb50Var2, pp40Var5);
            case 5:
                return new i450((rc50) wl60Var.g(), qp40.g);
            case 6:
                zzm zzmVar = ((q050) wl60Var).a().d;
                zzc zzcVar = zzmVar.t;
                if (((Boolean) qb40.d.c.a(xa40.S6)).booleanValue()) {
                    String str = zzmVar.y;
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            strValueOf = new JSONObject(str).getString("request_id");
                            if (TextUtils.isEmpty(strValueOf)) {
                                if (zzcVar != null) {
                                    try {
                                        strValueOf = new JSONObject(zzcVar.b).getString("request_id");
                                        if (TextUtils.isEmpty(strValueOf)) {
                                            strValueOf = String.valueOf(ua40.f.e.nextInt() & Integer.MAX_VALUE);
                                        }
                                    } catch (JSONException unused) {
                                    }
                                } else {
                                    strValueOf = String.valueOf(ua40.f.e.nextInt() & Integer.MAX_VALUE);
                                }
                            }
                        } catch (JSONException unused2) {
                        }
                    } else if (zzcVar != null) {
                        strValueOf = new JSONObject(zzcVar.b).getString("request_id");
                        if (TextUtils.isEmpty(strValueOf)) {
                            strValueOf = String.valueOf(ua40.f.e.nextInt() & Integer.MAX_VALUE);
                        }
                    } else {
                        strValueOf = String.valueOf(ua40.f.e.nextInt() & Integer.MAX_VALUE);
                    }
                } else {
                    strValueOf = String.valueOf(ua40.f.e.nextInt() & Integer.MAX_VALUE);
                }
                av50.b(strValueOf);
                return strValueOf;
            case 7:
                Context contextA = ((iu40) wl60Var).a();
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                return new ed50(contextA, pp40Var6, (byte) 1);
            case 8:
                return a();
            case 9:
                return new vwh((Object) ((uu40) wl60Var).g(), (byte) 26);
            case 10:
                se50 se50Var = (se50) wl60Var.g();
                pp40 pp40Var7 = qp40.a;
                av50.b(pp40Var7);
                return new i450(se50Var, pp40Var7);
            case 11:
                return new qe50(((iu40) wl60Var).a());
            case 12:
                return new mg50(((iu40) wl60Var).a());
            case 13:
                return new fn3(((iu40) wl60Var).a());
            case 14:
                return new aj50((o950) wl60Var.g());
            case 15:
                return new mj50((pa50) wl60Var.g());
            case 16:
                return new xj50((Set) wl60Var.g(), (byte) 1);
            case 17:
                pp40 pp40Var8 = qp40.a;
                av50.b(pp40Var8);
                return new mk50(pp40Var8, ((iu40) wl60Var).a(), (byte) 0);
            case 18:
                return new xj50(((q050) wl60Var).a(), (byte) 2);
            case 19:
                return new xj50((co50) wl60Var.g(), (byte) 3);
            case 20:
                pp40 pp40Var9 = qp40.a;
                av50.b(pp40Var9);
                el50 el50Var = new el50(pp40Var9, (byte) 0);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) wl60Var.g();
                qa40 qa40Var = xa40.Y3;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    xl50 xl50Var = new xl50(el50Var, ((Integer) qb40Var.c.a(xa40.Z3)).intValue(), scheduledExecutorService);
                    int i = t160.d;
                    r260Var = new r260(xl50Var);
                } else {
                    int i2 = t160.d;
                    r260Var = m260.k;
                }
                av50.b(r260Var);
                return r260Var;
            case 21:
                pp40 pp40Var10 = qp40.a;
                av50.b(pp40Var10);
                return new xl50(new el50(pp40Var10, (byte) 1), ((Integer) qb40.d.c.a(xa40.Qb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 22:
                Context contextA2 = ((iu40) wl60Var).a();
                pp40 pp40Var11 = qp40.a;
                av50.b(pp40Var11);
                return new mk50(contextA2, pp40Var11, (byte) 3);
            case 23:
                pp40 pp40Var12 = qp40.a;
                av50.b(pp40Var12);
                return new mk50(pp40Var12, ((iu40) wl60Var).a(), (byte) 4);
            case 24:
                pp40 pp40Var13 = qp40.a;
                av50.b(pp40Var13);
                return new ck50(pp40Var13, ((q050) wl60Var).a(), (byte) 3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                pp40 pp40Var14 = qp40.a;
                av50.b(pp40Var14);
                return new ck50(pp40Var14, (ec50) wl60Var.g(), (byte) 5);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new xj50((ep50) wl60Var.g(), (byte) 4);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                pp40 pp40Var15 = qp40.a;
                av50.b(pp40Var15);
                return new el50(((iu40) wl60Var).a(), pp40Var15);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new mm50((no50) wl60Var.g());
            default:
                pp40 pp40Var16 = qp40.a;
                av50.b(pp40Var16);
                return new mk50(pp40Var16, ((iu40) wl60Var).a(), (byte) 5);
        }
    }
}
