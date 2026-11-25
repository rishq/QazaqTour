package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ln50 {
    public static ln50 c;
    public final Object a = new Object();
    public final y6t b = new y6t(new ArrayList(), x6t.DEFAULT);

    static {
        new HashSet(Arrays.asList(jo.APP_OPEN_AD, jo.INTERSTITIAL, jo.REWARDED));
    }

    public ln50() {
        new ArrayList();
    }

    public static ln50 a() {
        ln50 ln50Var;
        synchronized (ln50.class) {
            try {
                ln50Var = c;
                if (ln50Var == null) {
                    ln50Var = new ln50();
                    c = ln50Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ln50Var;
    }
}
