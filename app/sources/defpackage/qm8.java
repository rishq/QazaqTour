package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qm8 {
    public static final rt8 a;

    static {
        String property;
        rt8 rt8Var;
        int i = f4y.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            pi9 pi9Var = pi9.a;
            zhf zhfVar = boj.a;
            zhf zhfVar2 = zhfVar.e;
            rt8Var = zhfVar;
            if (zhfVar == null) {
                rt8Var = pm8.j;
            }
        } else {
            rt8Var = pm8.j;
        }
        a = rt8Var;
    }
}
