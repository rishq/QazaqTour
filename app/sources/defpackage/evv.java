package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class evv {
    public static final evv IGNORE_CACHE_EXPIRATION;
    public static final evv SKIP_CACHE_LOOKUP;
    public static final evv USE_CACHE;
    public static final /* synthetic */ evv[] b;

    static {
        evv evvVar = new evv("USE_CACHE", 0);
        USE_CACHE = evvVar;
        evv evvVar2 = new evv("SKIP_CACHE_LOOKUP", 1);
        SKIP_CACHE_LOOKUP = evvVar2;
        evv evvVar3 = new evv("IGNORE_CACHE_EXPIRATION", 2);
        IGNORE_CACHE_EXPIRATION = evvVar3;
        b = new evv[]{evvVar, evvVar2, evvVar3};
    }

    public static evv valueOf(String str) {
        return (evv) Enum.valueOf(evv.class, str);
    }

    public static evv[] values() {
        return (evv[]) b.clone();
    }
}
