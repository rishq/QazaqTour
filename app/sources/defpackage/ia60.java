package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ia60 {
    public static final cf7 a;

    static {
        cf7 cf7Var;
        synchronized (cb60.class) {
            cf7Var = cb60.a;
            if (cf7Var == null) {
                cf7Var = new cf7();
                synchronized (cb60.class) {
                    if (cb60.a != null) {
                        throw new IllegalStateException("init() already called");
                    }
                    cb60.a = cf7Var;
                }
            }
        }
        a = cf7Var;
    }
}
