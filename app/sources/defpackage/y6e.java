package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y6e {
    public static final /* synthetic */ y6e[] b;
    public static final /* synthetic */ yra c;
    public static final y6e increasingLookaheadBuffer;
    public static final y6e invalidAccuracy;
    public static final y6e outOfOrder;
    public static final y6e underLocationCountReceivedThreshold;
    public static final y6e underMinimumDistanceThreshold;

    static {
        y6e y6eVar = new y6e("outOfOrder", 0);
        outOfOrder = y6eVar;
        y6e y6eVar2 = new y6e("underMinimumDistanceThreshold", 1);
        underMinimumDistanceThreshold = y6eVar2;
        y6e y6eVar3 = new y6e("underLocationCountReceivedThreshold", 2);
        underLocationCountReceivedThreshold = y6eVar3;
        y6e y6eVar4 = new y6e("increasingLookaheadBuffer", 3);
        increasingLookaheadBuffer = y6eVar4;
        y6e y6eVar5 = new y6e("invalidAccuracy", 4);
        invalidAccuracy = y6eVar5;
        y6e[] y6eVarArr = {y6eVar, y6eVar2, y6eVar3, y6eVar4, y6eVar5};
        b = y6eVarArr;
        c = new yra(y6eVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static y6e valueOf(String str) {
        return (y6e) Enum.valueOf(y6e.class, str);
    }

    public static y6e[] values() {
        return (y6e[]) b.clone();
    }
}
