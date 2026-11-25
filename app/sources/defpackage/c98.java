package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c98 {
    public static final c98 DATA_DISK_CACHE;
    public static final c98 LOCAL;
    public static final c98 MEMORY_CACHE;
    public static final c98 REMOTE;
    public static final c98 RESOURCE_DISK_CACHE;
    public static final /* synthetic */ c98[] b;

    static {
        c98 c98Var = new c98("LOCAL", 0);
        LOCAL = c98Var;
        c98 c98Var2 = new c98("REMOTE", 1);
        REMOTE = c98Var2;
        c98 c98Var3 = new c98("DATA_DISK_CACHE", 2);
        DATA_DISK_CACHE = c98Var3;
        c98 c98Var4 = new c98("RESOURCE_DISK_CACHE", 3);
        RESOURCE_DISK_CACHE = c98Var4;
        c98 c98Var5 = new c98("MEMORY_CACHE", 4);
        MEMORY_CACHE = c98Var5;
        b = new c98[]{c98Var, c98Var2, c98Var3, c98Var4, c98Var5};
    }

    public static c98 valueOf(String str) {
        return (c98) Enum.valueOf(c98.class, str);
    }

    public static c98[] values() {
        return (c98[]) b.clone();
    }
}
