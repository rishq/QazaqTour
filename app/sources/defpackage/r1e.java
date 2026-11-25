package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r1e {
    public static final r1e KEYS_ARE_KEYS;
    public static final r1e KEYS_ARE_PATHS;
    public static final /* synthetic */ r1e[] b;

    static {
        r1e r1eVar = new r1e("KEYS_ARE_PATHS", 0);
        KEYS_ARE_PATHS = r1eVar;
        r1e r1eVar2 = new r1e("KEYS_ARE_KEYS", 1);
        KEYS_ARE_KEYS = r1eVar2;
        b = new r1e[]{r1eVar, r1eVar2};
    }

    public static r1e valueOf(String str) {
        return (r1e) Enum.valueOf(r1e.class, str);
    }

    public static r1e[] values() {
        return (r1e[]) b.clone();
    }
}
