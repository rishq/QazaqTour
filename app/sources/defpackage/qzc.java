package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qzc {
    public static final qzc DISTANCE_AWAY;
    public static final qzc MULTI_SELECT;
    public static final qzc NONE;
    public static final qzc RANGE_SLIDER;
    public static final qzc RATING_SLIDER;
    public static final qzc SINGLE_SELECT;
    public static final qzc SORT;
    public static final /* synthetic */ qzc[] b;
    public static final /* synthetic */ yra c;

    static {
        qzc qzcVar = new qzc("SINGLE_SELECT", 0);
        SINGLE_SELECT = qzcVar;
        qzc qzcVar2 = new qzc("MULTI_SELECT", 1);
        MULTI_SELECT = qzcVar2;
        qzc qzcVar3 = new qzc("RATING_SLIDER", 2);
        RATING_SLIDER = qzcVar3;
        qzc qzcVar4 = new qzc("RANGE_SLIDER", 3);
        RANGE_SLIDER = qzcVar4;
        qzc qzcVar5 = new qzc("DISTANCE_AWAY", 4);
        DISTANCE_AWAY = qzcVar5;
        qzc qzcVar6 = new qzc("SORT", 5);
        SORT = qzcVar6;
        qzc qzcVar7 = new qzc("NONE", 6);
        NONE = qzcVar7;
        qzc[] qzcVarArr = {qzcVar, qzcVar2, qzcVar3, qzcVar4, qzcVar5, qzcVar6, qzcVar7};
        b = qzcVarArr;
        c = new yra(qzcVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qzc valueOf(String str) {
        return (qzc) Enum.valueOf(qzc.class, str);
    }

    public static qzc[] values() {
        return (qzc[]) b.clone();
    }
}
