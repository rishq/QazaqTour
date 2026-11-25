package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qww {
    public static final qww OBJECT_PARAMETER_GENERIC;
    public static final qww OBJECT_PARAMETER_NON_GENERIC;
    public static final qww ONE_COLLECTION_PARAMETER;
    public static final /* synthetic */ qww[] b;

    static {
        qww qwwVar = new qww("ONE_COLLECTION_PARAMETER", 0);
        ONE_COLLECTION_PARAMETER = qwwVar;
        qww qwwVar2 = new qww("OBJECT_PARAMETER_NON_GENERIC", 1);
        OBJECT_PARAMETER_NON_GENERIC = qwwVar2;
        qww qwwVar3 = new qww("OBJECT_PARAMETER_GENERIC", 2);
        OBJECT_PARAMETER_GENERIC = qwwVar3;
        b = new qww[]{qwwVar, qwwVar2, qwwVar3};
    }

    public static qww valueOf(String str) {
        return (qww) Enum.valueOf(qww.class, str);
    }

    public static qww[] values() {
        return (qww[]) b.clone();
    }
}
