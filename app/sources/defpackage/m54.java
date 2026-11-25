package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m54 {
    public static final m54 INITIALIZED;
    public static final m54 INITIALIZING;
    public static final m54 INITIALIZING_ERROR;
    public static final m54 SHUTDOWN;
    public static final m54 UNINITIALIZED;
    public static final /* synthetic */ m54[] b;

    static {
        m54 m54Var = new m54("UNINITIALIZED", 0);
        UNINITIALIZED = m54Var;
        m54 m54Var2 = new m54("INITIALIZING", 1);
        INITIALIZING = m54Var2;
        m54 m54Var3 = new m54("INITIALIZING_ERROR", 2);
        INITIALIZING_ERROR = m54Var3;
        m54 m54Var4 = new m54("INITIALIZED", 3);
        INITIALIZED = m54Var4;
        m54 m54Var5 = new m54("SHUTDOWN", 4);
        SHUTDOWN = m54Var5;
        b = new m54[]{m54Var, m54Var2, m54Var3, m54Var4, m54Var5};
    }

    public static m54 valueOf(String str) {
        return (m54) Enum.valueOf(m54.class, str);
    }

    public static m54[] values() {
        return (m54[]) b.clone();
    }
}
