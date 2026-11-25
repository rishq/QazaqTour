package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yrw {
    public static final yrw CONSTANT;
    public static final yrw ERROR;
    public static final yrw SLACK;
    public static final yrw UNKNOWN;
    public static final yrw UNRESTRICTED;
    public static final /* synthetic */ yrw[] b;

    static {
        yrw yrwVar = new yrw("UNRESTRICTED", 0);
        UNRESTRICTED = yrwVar;
        yrw yrwVar2 = new yrw("CONSTANT", 1);
        CONSTANT = yrwVar2;
        yrw yrwVar3 = new yrw("SLACK", 2);
        SLACK = yrwVar3;
        yrw yrwVar4 = new yrw("ERROR", 3);
        ERROR = yrwVar4;
        yrw yrwVar5 = new yrw("UNKNOWN", 4);
        UNKNOWN = yrwVar5;
        b = new yrw[]{yrwVar, yrwVar2, yrwVar3, yrwVar4, yrwVar5};
    }

    public static yrw valueOf(String str) {
        return (yrw) Enum.valueOf(yrw.class, str);
    }

    public static yrw[] values() {
        return (yrw[]) b.clone();
    }
}
