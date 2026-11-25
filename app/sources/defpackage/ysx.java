package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ysx {
    public static final ysx WITHOUT_FEATURE_COMBO;
    public static final ysx WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT;
    public static final ysx WITH_FEATURE_COMBO;
    public static final /* synthetic */ ysx[] b;

    static {
        ysx ysxVar = new ysx("WITHOUT_FEATURE_COMBO", 0);
        WITHOUT_FEATURE_COMBO = ysxVar;
        ysx ysxVar2 = new ysx("WITH_FEATURE_COMBO", 1);
        WITH_FEATURE_COMBO = ysxVar2;
        ysx ysxVar3 = new ysx("WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT", 2);
        WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT = ysxVar3;
        b = new ysx[]{ysxVar, ysxVar2, ysxVar3};
    }

    public static ysx valueOf(String str) {
        return (ysx) Enum.valueOf(ysx.class, str);
    }

    public static ysx[] values() {
        return (ysx[]) b.clone();
    }
}
