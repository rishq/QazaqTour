package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tta {
    public static final tta BOUNDARY;
    public static final tta END;
    public static final tta IMMEDIATE;
    public static final /* synthetic */ tta[] b;

    static {
        tta ttaVar = new tta("IMMEDIATE", 0);
        IMMEDIATE = ttaVar;
        tta ttaVar2 = new tta("BOUNDARY", 1);
        BOUNDARY = ttaVar2;
        tta ttaVar3 = new tta("END", 2);
        END = ttaVar3;
        b = new tta[]{ttaVar, ttaVar2, ttaVar3};
    }

    public static tta valueOf(String str) {
        return (tta) Enum.valueOf(tta.class, str);
    }

    public static tta[] values() {
        return (tta[]) b.clone();
    }
}
