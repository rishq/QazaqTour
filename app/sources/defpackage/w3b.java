package defpackage;

import android.app.Application;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class w3b {
    public static final ScheduledThreadPoolExecutor a = new ScheduledThreadPoolExecutor(4, new v3b());
    public static final OkHttpClient b = new OkHttpClient();
    public static final LinkedHashMap c = new LinkedHashMap();

    public static final xm8 a(Application application, String str, a4b a4bVar) {
        xm8 xm8Var;
        application.getClass();
        str.getClass();
        a4bVar.getClass();
        LinkedHashMap linkedHashMap = c;
        synchronized (linkedHashMap) {
            try {
                String strConcat = "$default_instance.".concat(str);
                Object obj = jc0.c;
                jc0 jc0VarE = j740.E("$default_instance");
                xm8Var = (xm8) linkedHashMap.get(strConcat);
                if (xm8Var == null) {
                    ofj.s = new ofj((byte) 23);
                    y3b y3bVarA = a4bVar.a();
                    if (a4bVar.f == null) {
                        y3bVarA.f = new q66(application, jc0VarE.a);
                    }
                    if (a4bVar.g == null) {
                        y3bVarA.g = new s0f(jc0VarE.b, (byte) 24);
                    }
                    xm8Var = new xm8(str, y3bVarA.a(), b, new a61(application), a);
                    linkedHashMap.put(strConcat, xm8Var);
                    if (a4bVar.e) {
                        m930 m930Var = jc0VarE.a;
                        vm8 vm8Var = new vm8(xm8Var, (byte) 1);
                        synchronized (m930Var.d) {
                            ((LinkedHashSet) m930Var.e).add(vm8Var);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xm8Var;
    }
}
