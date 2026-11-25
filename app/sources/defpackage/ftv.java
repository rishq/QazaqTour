package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ftv {
    public static final ftv CRASHLYTICS;
    public static final ftv MATT_SAYS_HI;
    public static final ftv PERFORMANCE;
    public static final /* synthetic */ ftv[] b;

    static {
        ftv ftvVar = new ftv("CRASHLYTICS", 0);
        CRASHLYTICS = ftvVar;
        ftv ftvVar2 = new ftv("PERFORMANCE", 1);
        PERFORMANCE = ftvVar2;
        ftv ftvVar3 = new ftv("MATT_SAYS_HI", 2);
        MATT_SAYS_HI = ftvVar3;
        b = new ftv[]{ftvVar, ftvVar2, ftvVar3};
    }

    public static ftv valueOf(String str) {
        return (ftv) Enum.valueOf(ftv.class, str);
    }

    public static ftv[] values() {
        return (ftv[]) b.clone();
    }
}
