package defpackage;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.view.InputEvent;
import com.google.android.gms.internal.ads.zzbud;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ii40 implements g560 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public /* synthetic */ ii40(edj edjVar, Long l, pa50 pa50Var, is50 is50Var, ds50 ds50Var) {
        this.a = (byte) 2;
        this.c = l;
        this.d = pa50Var;
        this.e = is50Var;
        this.b = ds50Var;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) throws JSONException {
        lpi lpiVarD;
        f660 f660VarE;
        switch (this.a) {
            case 0:
                return b(obj);
            case 1:
                yw40 yw40Var = (yw40) this.c;
                Uri.Builder builder = (Uri.Builder) this.d;
                String str = (String) this.b;
                InputEvent inputEvent = (InputEvent) this.e;
                if (((Integer) obj).intValue() != 1) {
                    builder.appendQueryParameter((String) qb40.d.c.a(xa40.Q9), "10");
                    return ha50.e(builder.toString());
                }
                Uri.Builder builderBuildUpon = builder.build().buildUpon();
                qa40 qa40Var = xa40.R9;
                wa40 wa40Var = qb40.d.c;
                builderBuildUpon.appendQueryParameter((String) wa40Var.a(qa40Var), "1");
                builderBuildUpon.appendQueryParameter((String) wa40Var.a(xa40.Q9), "12");
                if (str.contains((CharSequence) wa40Var.a(xa40.S9))) {
                    builderBuildUpon.authority((String) wa40Var.a(xa40.T9));
                }
                mg50 mg50Var = yw40Var.c;
                Uri uriBuild = builderBuildUpon.build();
                mg50Var.getClass();
                try {
                    uok uokVar = mg50Var.a;
                    Objects.requireNonNull(uokVar);
                    lpiVarD = uokVar.c(uriBuild, inputEvent);
                    break;
                } catch (Exception e) {
                    lpiVarD = ha50.d(e);
                }
                return ha50.h(a660.r(lpiVarD), new jg40((Object) builder, (byte) 3), yw40Var.f);
            case 2:
                Long l = (Long) this.c;
                pa50 pa50Var = (pa50) this.d;
                is50 is50Var = (is50) this.e;
                ds50 ds50Var = (ds50) this.b;
                JSONObject jSONObject = (JSONObject) obj;
                boolean zOptBoolean = jSONObject.optBoolean("isSuccessful", false);
                if (zOptBoolean) {
                    String string = jSONObject.getString("appSettingsJson");
                    mp60 mp60VarD = g470.A.g.d();
                    mp60VarD.l();
                    synchronized (mp60VarD.a) {
                        try {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (string == null || string.equals(mp60VarD.n.e)) {
                                mp60VarD.n.f = jCurrentTimeMillis;
                            } else {
                                mp60VarD.n = new gp40(string, jCurrentTimeMillis);
                                SharedPreferences.Editor editor = mp60VarD.g;
                                if (editor != null) {
                                    editor.putString("app_settings_json", string);
                                    mp60VarD.g.putLong("app_settings_last_update_ms", jCurrentTimeMillis);
                                    mp60VarD.g.apply();
                                }
                                mp60VarD.m();
                                Iterator it = mp60VarD.c.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (l != null) {
                        g470.A.getClass();
                        edj.Q(pa50Var, "cld_s", SystemClock.elapsedRealtime() - l.longValue());
                    }
                }
                ds50Var.d(zOptBoolean);
                is50Var.b(ds50Var.o());
                return f660.c;
            case 3:
                xd50 xd50Var = (xd50) this.c;
                return ha50.h(((wd50) this.d).l((zzbud) this.e), (g560) this.b, (pp40) xd50Var.c);
            case 4:
                fi50 fi50Var = (fi50) this.c;
                fp50 fp50Var = (fp50) this.d;
                zp50 zp50Var = (zp50) this.e;
                ng50 ng50Var = (ng50) this.b;
                ds50 ds50VarA = cs50.a(12, fi50Var.j);
                ds50VarA.G(fp50Var.E);
                ds50VarA.e();
                lpi lpiVarI = ha50.i(ng50Var.a(zp50Var, fp50Var), fp50Var.R, TimeUnit.MILLISECONDS, fi50Var.f);
                fi50Var.h.a(zp50Var, fp50Var, lpiVarI, fi50Var.c);
                gs50.d(lpiVarI, fi50Var.k, ds50VarA, false);
                return lpiVarI;
            default:
                gu50 gu50Var = (gu50) this.c;
                vp40 vp40Var = (vp40) this.d;
                xq50 xq50Var = (xq50) this.e;
                bo50 bo50Var = (bo50) this.b;
                br50 br50Var = (br50) obj;
                synchronized (gu50Var) {
                    try {
                        gu50Var.b = true;
                        br50Var.a = (l050) ((m330) vp40Var.c).c;
                        if (gu50Var.a) {
                            f660VarE = ha50.e(new hr50(br50Var, bo50Var));
                        } else {
                            xq50Var.f(bo50Var.g, br50Var);
                            f660VarE = f660.c;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return f660VarE;
        }
    }

    public sp40 b(Object obj) {
        sp40 sp40Var = new sp40();
        uh40 uh40VarA = ((wh40) this.e).a();
        zvz.N("callJs > getEngine: Promise created");
        uh40VarA.D(new gi40(this, uh40VarA, obj, sp40Var, (byte) 0), new g620((Object) sp40Var, (Object) uh40VarA, (byte) 11));
        return sp40Var;
    }

    public /* synthetic */ ii40(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public ii40(wh40 wh40Var, String str, ai40 ai40Var, zh40 zh40Var) {
        this.a = (byte) 0;
        this.e = wh40Var;
        this.b = str;
        this.d = ai40Var;
        this.c = zh40Var;
    }

    public /* synthetic */ ii40(yw40 yw40Var, Uri.Builder builder, String str, InputEvent inputEvent) {
        this.a = (byte) 1;
        this.c = yw40Var;
        this.d = builder;
        this.b = str;
        this.e = inputEvent;
    }
}
