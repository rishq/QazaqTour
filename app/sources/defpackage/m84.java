package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m84 {
    public static final m84 CLOSED;
    public static final m84 GET_SURFACE;
    public static final m84 INITIALIZED;
    public static final m84 OPENED;
    public static final m84 OPENING;
    public static final m84 RELEASED;
    public static final m84 RELEASING;
    public static final m84 UNINITIALIZED;
    public static final /* synthetic */ m84[] b;

    static {
        m84 m84Var = new m84("UNINITIALIZED", 0);
        UNINITIALIZED = m84Var;
        m84 m84Var2 = new m84("RELEASED", 1);
        RELEASED = m84Var2;
        m84 m84Var3 = new m84("INITIALIZED", 2);
        INITIALIZED = m84Var3;
        m84 m84Var4 = new m84("GET_SURFACE", 3);
        GET_SURFACE = m84Var4;
        m84 m84Var5 = new m84("RELEASING", 4);
        RELEASING = m84Var5;
        m84 m84Var6 = new m84("CLOSED", 5);
        CLOSED = m84Var6;
        m84 m84Var7 = new m84("OPENING", 6);
        OPENING = m84Var7;
        m84 m84Var8 = new m84("OPENED", 7);
        OPENED = m84Var8;
        b = new m84[]{m84Var, m84Var2, m84Var3, m84Var4, m84Var5, m84Var6, m84Var7, m84Var8};
    }

    public static m84 valueOf(String str) {
        return (m84) Enum.valueOf(m84.class, str);
    }

    public static m84[] values() {
        return (m84[]) b.clone();
    }
}
