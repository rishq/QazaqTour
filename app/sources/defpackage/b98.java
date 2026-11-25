package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b98 {
    public static final b98 DISK;
    public static final b98 MEMORY;
    public static final b98 MEMORY_CACHE;
    public static final b98 NETWORK;
    public static final /* synthetic */ b98[] b;
    public static final /* synthetic */ yra c;

    static {
        b98 b98Var = new b98("MEMORY_CACHE", 0);
        MEMORY_CACHE = b98Var;
        b98 b98Var2 = new b98("MEMORY", 1);
        MEMORY = b98Var2;
        b98 b98Var3 = new b98("DISK", 2);
        DISK = b98Var3;
        b98 b98Var4 = new b98("NETWORK", 3);
        NETWORK = b98Var4;
        b98[] b98VarArr = {b98Var, b98Var2, b98Var3, b98Var4};
        b = b98VarArr;
        c = new yra(b98VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b98 valueOf(String str) {
        return (b98) Enum.valueOf(b98.class, str);
    }

    public static b98[] values() {
        return (b98[]) b.clone();
    }
}
