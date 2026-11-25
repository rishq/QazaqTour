package defpackage;

import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j4d {
    public final g4d a;
    public final ezs b;

    public j4d(g4d g4dVar, ezs ezsVar, k4d k4dVar, to6 to6Var, io6 io6Var) {
        g4dVar.getClass();
        ezsVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.a = g4dVar;
        this.b = ezsVar;
        ln1.f0(to6Var, null, null, new p23((Object) io6Var, (Object) new hvp("FirebaseRemoteConfigManager", "initialize Firebase remote config"), (Object) this, (Object) k4dVar, (Continuation) null, (byte) 1), 3);
    }

    public final long a(String str) {
        Long lValueOf;
        fr5 fr5Var = this.a.g;
        rq5 rq5Var = fr5Var.c;
        uq5 uq5VarC = rq5Var.c();
        Long lValueOf2 = null;
        if (uq5VarC == null) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(uq5VarC.b.getLong(str));
            } catch (JSONException unused) {
                lValueOf = null;
            }
        }
        if (lValueOf != null) {
            fr5Var.a(str, rq5Var.c());
            return lValueOf.longValue();
        }
        uq5 uq5VarC2 = fr5Var.d.c();
        if (uq5VarC2 != null) {
            try {
                lValueOf2 = Long.valueOf(uq5VarC2.b.getLong(str));
            } catch (JSONException unused2) {
            }
        }
        if (lValueOf2 != null) {
            return lValueOf2.longValue();
        }
        fr5.d(str, "Long");
        return 0L;
    }

    public final String b(String str) {
        str.getClass();
        fr5 fr5Var = this.a.g;
        rq5 rq5Var = fr5Var.c;
        String strC = fr5.c(rq5Var, str);
        if (strC != null) {
            fr5Var.a(str, rq5Var.c());
            return strC;
        }
        String strC2 = fr5.c(fr5Var.d, str);
        if (strC2 != null) {
            return strC2;
        }
        fr5.d(str, "String");
        return "";
    }
}
