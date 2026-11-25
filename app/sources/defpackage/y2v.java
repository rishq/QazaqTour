package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y2v {
    public static final y2v Area;
    public static final y2v List;
    public static final y2v Park;
    public static final y2v Trail;
    public static final /* synthetic */ y2v[] b;
    public static final /* synthetic */ yra c;

    static {
        y2v y2vVar = new y2v("Trail", 0);
        Trail = y2vVar;
        y2v y2vVar2 = new y2v("List", 1);
        List = y2vVar2;
        y2v y2vVar3 = new y2v("Park", 2);
        Park = y2vVar3;
        y2v y2vVar4 = new y2v("Area", 3);
        Area = y2vVar4;
        y2v[] y2vVarArr = {y2vVar, y2vVar2, y2vVar3, y2vVar4};
        b = y2vVarArr;
        c = new yra(y2vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static y2v valueOf(String str) {
        return (y2v) Enum.valueOf(y2v.class, str);
    }

    public static y2v[] values() {
        return (y2v[]) b.clone();
    }
}
