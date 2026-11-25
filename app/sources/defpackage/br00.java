package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class br00 {
    public static volatile i48 e;
    public final qyx a;
    public final qyx b;
    public final kq8 c;
    public final iu d;

    public br00(qyx qyxVar, qyx qyxVar2, kq8 kq8Var, iu iuVar, m930 m930Var) {
        this.a = qyxVar;
        this.b = qyxVar2;
        this.c = kq8Var;
        this.d = iuVar;
        ((Executor) m930Var.b).execute(new z1(m930Var, (byte) 20));
    }

    public static br00 a() {
        i48 i48Var = e;
        if (i48Var != null) {
            return i48Var.f();
        }
        k530.f("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (br00.class) {
                try {
                    if (e == null) {
                        context.getClass();
                        e = new i48(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final tq00 c(hs3 hs3Var) {
        byte[] bytes;
        Set setUnmodifiableSet = hs3Var instanceof hs3 ? Collections.unmodifiableSet(hs3.d) : Collections.singleton(new zaa("proto"));
        rt60 rt60VarA = qv2.a();
        hs3Var.getClass();
        rt60VarA.b = "cct";
        String str = hs3Var.a;
        String str2 = hs3Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = u.j("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        rt60VarA.c = bytes;
        return new tq00(setUnmodifiableSet, rt60VarA.b(), this);
    }
}
