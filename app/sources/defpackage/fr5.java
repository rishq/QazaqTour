package defpackage;

import android.util.Log;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fr5 {
    public static final Pattern e;
    public static final Pattern f;
    public final HashSet a = new HashSet();
    public final Executor b;
    public final rq5 c;
    public final rq5 d;

    static {
        Charset.forName("UTF-8");
        e = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public fr5(Executor executor, rq5 rq5Var, rq5 rq5Var2) {
        this.b = executor;
        this.c = rq5Var;
        this.d = rq5Var2;
    }

    public static HashSet b(rq5 rq5Var) {
        HashSet hashSet = new HashSet();
        uq5 uq5VarC = rq5Var.c();
        if (uq5VarC != null) {
            Iterator<String> itKeys = uq5VarC.b.keys();
            while (itKeys.hasNext()) {
                hashSet.add(itKeys.next());
            }
        }
        return hashSet;
    }

    public static String c(rq5 rq5Var, String str) {
        uq5 uq5VarC = rq5Var.c();
        if (uq5VarC == null) {
            return null;
        }
        try {
            return uq5VarC.b.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void d(String str, String str2) {
        Log.w("FirebaseRemoteConfig", u.k("No value of type '", str2, "' exists for parameter key '", str, "'."));
    }

    public final void a(String str, uq5 uq5Var) {
        if (uq5Var == null) {
            return;
        }
        synchronized (this.a) {
            try {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    this.b.execute(new er5((azs) it.next(), str, uq5Var, (byte) 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
