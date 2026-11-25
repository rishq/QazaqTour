package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class n310 {
    public static final n310 ACCEPT_NULL;
    public static final n310 NOT_NULL;
    public static final n310 START;
    public static final n310 UNKNOWN;
    public static final /* synthetic */ n310[] b;

    static {
        l310 l310Var = new l310("START", 0, null);
        START = l310Var;
        j310 j310Var = new j310("ACCEPT_NULL", 1, null);
        ACCEPT_NULL = j310Var;
        m310 m310Var = new m310("UNKNOWN", 2, null);
        UNKNOWN = m310Var;
        k310 k310Var = new k310("NOT_NULL", 3, null);
        NOT_NULL = k310Var;
        b = new n310[]{l310Var, j310Var, m310Var, k310Var};
    }

    public n310(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        super(str, i);
    }

    public static n310 a(od10 od10Var) {
        od10Var.getClass();
        if (od10Var.d0()) {
            return ACCEPT_NULL;
        }
        return v5g.R(w2l.q.c1(), bb20.h0(od10Var), w210.d) ? NOT_NULL : UNKNOWN;
    }

    public static n310 valueOf(String str) {
        return (n310) Enum.valueOf(n310.class, str);
    }

    public static n310[] values() {
        return (n310[]) b.clone();
    }

    public abstract n310 combine(od10 od10Var);
}
