package bo.p000app;

import android.util.Base64;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a6 implements s2 {
    private static final String d = BrazeLogger.getBrazeLogTag((Class<?>) a6.class);
    private final long a;
    private final long b;
    private w1 c;

    public a6() {
        long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
        this.b = jNowInMilliseconds;
        this.a = jNowInMilliseconds / 1000;
    }

    public String a(String str) {
        if (StringUtils.isNullOrBlank(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str, 0)).split("_")[0];
        } catch (Exception e) {
            BrazeLogger.e(d, "Unexpected error decoding Base64 encoded campaign Id " + str, e);
            return null;
        }
    }

    @Override // bo.p000app.s2
    public long b() {
        return this.a;
    }

    @Override // bo.p000app.s2
    public long e() {
        return this.b;
    }

    public a6(w1 w1Var) {
        this();
        this.c = w1Var;
    }

    @Override // bo.p000app.s2
    public w1 a() {
        return this.c;
    }
}
