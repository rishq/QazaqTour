package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class uen {
    public static final uen FORCE_FLEXIBILITY;
    public static final uen NOT_NULL;
    public static final uen NULLABLE;
    public static final /* synthetic */ uen[] b;

    static {
        uen uenVar = new uen("FORCE_FLEXIBILITY", 0);
        FORCE_FLEXIBILITY = uenVar;
        uen uenVar2 = new uen("NULLABLE", 1);
        NULLABLE = uenVar2;
        uen uenVar3 = new uen("NOT_NULL", 2);
        NOT_NULL = uenVar3;
        b = new uen[]{uenVar, uenVar2, uenVar3};
    }

    public static uen valueOf(String str) {
        return (uen) Enum.valueOf(uen.class, str);
    }

    public static uen[] values() {
        return (uen[]) b.clone();
    }
}
