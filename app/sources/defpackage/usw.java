package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class usw {
    public static final usw INITIAL_VARIANTS;
    public static final usw LOCAL_STORAGE;
    public static final /* synthetic */ usw[] b;

    static {
        usw uswVar = new usw("LOCAL_STORAGE", 0);
        LOCAL_STORAGE = uswVar;
        usw uswVar2 = new usw("INITIAL_VARIANTS", 1);
        INITIAL_VARIANTS = uswVar2;
        b = new usw[]{uswVar, uswVar2};
    }

    public static usw valueOf(String str) {
        return (usw) Enum.valueOf(usw.class, str);
    }

    public static usw[] values() {
        return (usw[]) b.clone();
    }
}
