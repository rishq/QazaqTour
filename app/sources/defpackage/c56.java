package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.KeyEvent;
import ch.qos.logback.classic.Level;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c56 implements f3s, mk9, tvg, yvg, mfq, hdr, jvv, j5w {
    public final /* synthetic */ byte b;

    public /* synthetic */ c56(byte b) {
        this.b = b;
    }

    public static yct c(OkHttpClient okHttpClient, Context context, Gson gson) {
        m930 m930Var = new m930((byte) 10);
        Objects.requireNonNull(okHttpClient, "client == null");
        m930Var.b = okHttpClient;
        ri1.a.getClass();
        m930Var.d(ri1.a(context));
        ((ArrayList) m930Var.d).add(s8f.c(gson));
        m930Var.a(new ke5((byte) 1));
        return m930Var.e();
    }

    public static rt60 e() {
        return new rt60(null, sjk.d(new Pair(2, null), new Pair(4, null), new Pair(9, null), new Pair(17, null), new Pair(341, null)), sjk.d(new Pair(102, null), new Pair(190, null), new Pair(412, null)), null, null, null);
    }

    public static HashMap g(JSONObject jSONObject) {
        int iOptInt;
        HashSet hashSet;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        if (jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        int length = jSONArrayOptJSONArray.length();
        if (length > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                    if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length2 = jSONArrayOptJSONArray2.length();
                        if (length2 > 0) {
                            int i3 = 0;
                            while (true) {
                                int i4 = i3 + 1;
                                int iOptInt2 = jSONArrayOptJSONArray2.optInt(i3);
                                if (iOptInt2 != 0) {
                                    hashSet.add(Integer.valueOf(iOptInt2));
                                }
                                if (i4 >= length2) {
                                    break;
                                }
                                i3 = i4;
                            }
                        }
                    }
                    map.put(Integer.valueOf(iOptInt), hashSet);
                }
                if (i2 >= length) {
                    break;
                }
                i = i2;
            }
        }
        return map;
    }

    @Override // defpackage.j5w
    public ycd a(ojx ojxVar) {
        return new gv6(h5w.START, (byte) 2);
    }

    @Override // defpackage.jvv
    public tuv b(qyx qyxVar, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int iOptInt = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        h4d h4dVar = jSONObject.has("session") ? new h4d(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new h4d(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        ruv ruvVar = new ruv(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = iOptInt;
        if (jSONObject.has("expires_at")) {
            jCurrentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            jCurrentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new tuv(jCurrentTimeMillis, h4dVar, ruvVar, dOptDouble, dOptDouble2, iOptInt2);
    }

    public synchronized rt60 d() {
        rt60 rt60VarE;
        rt60VarE = rt60.i;
        if (rt60VarE == null) {
            rt60VarE = e();
            rt60.i = rt60VarE;
        }
        return rt60VarE;
    }

    public ehh f(KeyEvent keyEvent) {
        int iL = j62.L(keyEvent);
        int i = nn1.l;
        ehh ehhVar = null;
        if (nn1.x(iL, 9)) {
            long jG = ta20.G(keyEvent);
            int i2 = xgh.S;
            if (xgh.a(jG, wq60.w())) {
                ehhVar = ehh.SELECT_LINE_LEFT;
            } else if (xgh.a(jG, wq60.x())) {
                ehhVar = ehh.SELECT_LINE_RIGHT;
            } else if (xgh.a(jG, wq60.y())) {
                ehhVar = ehh.SELECT_HOME;
            } else if (xgh.a(jG, wq60.v())) {
                ehhVar = ehh.SELECT_END;
            }
        } else if (nn1.x(iL, 1)) {
            long jG2 = ta20.G(keyEvent);
            int i3 = xgh.S;
            if (xgh.a(jG2, wq60.w())) {
                ehhVar = ehh.LINE_LEFT;
            } else if (xgh.a(jG2, wq60.x())) {
                ehhVar = ehh.LINE_RIGHT;
            } else if (xgh.a(jG2, wq60.y())) {
                ehhVar = ehh.HOME;
            } else if (xgh.a(jG2, wq60.v())) {
                ehhVar = ehh.END;
            } else if (xgh.a(jG2, wq60.t())) {
                ehhVar = ehh.DELETE_FROM_LINE_START;
            }
        }
        return ehhVar == null ? zvz.f.j(keyEvent) : ehhVar;
    }

    @Override // defpackage.f3s
    public vmh getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // defpackage.hdr
    public void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.hdr
    public void i(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0064->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0081 -> B:25:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0084 -> B:25:0x0064). Please report as a decompilation issue!!! */
    public Object j(List list, nlg nlgVar, yk6 yk6Var) throws Throwable {
        y78 y78Var;
        List list2;
        Iterator it;
        els elsVar;
        Throwable th;
        Function1 function1;
        if (yk6Var instanceof y78) {
            y78Var = (y78) yk6Var;
            int i = y78Var.l;
            if ((i & Level.ALL_INT) != 0) {
                y78Var.l = i - Level.ALL_INT;
            } else {
                y78Var = new y78(this, yk6Var);
            }
        } else {
            y78Var = new y78(this, yk6Var);
        }
        Object obj = y78Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y78Var.l;
        if (i2 == 0) {
            ArrayList arrayListY = rr4.y(obj);
            a88 a88Var = new a88(list, arrayListY, null);
            y78Var.h = arrayListY;
            y78Var.l = 1;
            if (((p98) nlgVar).a(a88Var, y78Var) != vo6Var) {
                list2 = arrayListY;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            list2 = (List) y78Var.h;
            hzg.W(obj);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = y78Var.i;
            elsVar = (els) y78Var.h;
            try {
                hzg.W(obj);
            } catch (Throwable th2) {
                Object obj2 = elsVar.b;
                if (obj2 == null) {
                    elsVar.b = th2;
                } else {
                    lza.a((Throwable) obj2, th2);
                }
            }
        }
        while (it.hasNext()) {
            function1 = (Function1) it.next();
            y78Var.h = elsVar;
            y78Var.i = it;
            y78Var.l = 2;
            if (function1.invoke(y78Var) == vo6Var) {
                return vo6Var;
            }
        }
        th = (Throwable) elsVar.b;
        if (th == null) {
            return Unit.a;
        }
        throw th;
        els elsVar2 = new els();
        it = list2.iterator();
        elsVar = elsVar2;
        while (it.hasNext()) {
            function1 = (Function1) it.next();
            y78Var.h = elsVar;
            y78Var.i = it;
            y78Var.l = 2;
            if (function1.invoke(y78Var) == vo6Var) {
                return vo6Var;
            }
        }
        th = (Throwable) elsVar.b;
        if (th == null) {
            return Unit.a;
        }
        throw th;
    }

    public String toString() {
        switch (this.b) {
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }
}
