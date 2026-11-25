package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x6e {
    public static final x6e INCREASING_LOOKAHEAD_BUFFER;
    public static final x6e INVALID_ACCURACY;
    public static final x6e OUT_OF_ORDER;
    public static final x6e UNDER_LOCATION_COUNT_RECEIVED_THRESHOLD;
    public static final x6e UNDER_MINIMUM_DISTANCE_THRESHOLD;
    public static final /* synthetic */ x6e[] b;
    public static final /* synthetic */ yra c;

    static {
        x6e x6eVar = new x6e("OUT_OF_ORDER", 0);
        OUT_OF_ORDER = x6eVar;
        x6e x6eVar2 = new x6e("UNDER_MINIMUM_DISTANCE_THRESHOLD", 1);
        UNDER_MINIMUM_DISTANCE_THRESHOLD = x6eVar2;
        x6e x6eVar3 = new x6e("UNDER_LOCATION_COUNT_RECEIVED_THRESHOLD", 2);
        UNDER_LOCATION_COUNT_RECEIVED_THRESHOLD = x6eVar3;
        x6e x6eVar4 = new x6e("INCREASING_LOOKAHEAD_BUFFER", 3);
        INCREASING_LOOKAHEAD_BUFFER = x6eVar4;
        x6e x6eVar5 = new x6e("INVALID_ACCURACY", 4);
        INVALID_ACCURACY = x6eVar5;
        x6e[] x6eVarArr = {x6eVar, x6eVar2, x6eVar3, x6eVar4, x6eVar5};
        b = x6eVarArr;
        c = new yra(x6eVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static x6e valueOf(String str) {
        return (x6e) Enum.valueOf(x6e.class, str);
    }

    public static x6e[] values() {
        return (x6e[]) b.clone();
    }
}
