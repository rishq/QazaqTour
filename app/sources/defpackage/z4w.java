package defpackage;

import android.content.SharedPreferences;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z4w extends bl20 {
    public final SharedPreferences c;
    public final e6x d;
    public final g1s e;

    public z4w(SharedPreferences sharedPreferences, io6 io6Var) {
        sharedPreferences.getClass();
        io6Var.getClass();
        this.c = sharedPreferences;
        e6x e6xVarO = al6.O("");
        this.d = e6xVarO;
        Continuation continuation = null;
        byte b = 3;
        this.e = oo3.U(j740.v(new nfd(p45.G(a930.p(new mtv(this, continuation, b)), io6Var), e6xVarO, new e6m((int) b, continuation, (byte) 19))), a930.G(this), new t4x(5000L, Long.MAX_VALUE), b5w.c);
    }

    public static ArrayList B6(SharedPreferences sharedPreferences) {
        Map<String, ?> all = sharedPreferences.getAll();
        all.getClass();
        ArrayList arrayList = new ArrayList(all.size());
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            key.getClass();
            String string = value != null ? value.toString() : null;
            if (string == null) {
                string = "";
            }
            arrayList.add(new a5w(key, sdx.J(SyslogConstants.LOG_CLOCK, string)));
        }
        return arrayList;
    }
}
