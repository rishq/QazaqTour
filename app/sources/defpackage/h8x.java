package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h8x {
    public static final h8x Complete;
    public static final h8x Empty;
    public static final h8x Incomplete;
    public static final /* synthetic */ h8x[] b;
    public static final /* synthetic */ yra c;

    static {
        h8x h8xVar = new h8x("Complete", 0);
        Complete = h8xVar;
        h8x h8xVar2 = new h8x("Incomplete", 1);
        Incomplete = h8xVar2;
        h8x h8xVar3 = new h8x("Empty", 2);
        Empty = h8xVar3;
        h8x[] h8xVarArr = {h8xVar, h8xVar2, h8xVar3};
        b = h8xVarArr;
        c = new yra(h8xVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static h8x valueOf(String str) {
        return (h8x) Enum.valueOf(h8x.class, str);
    }

    public static h8x[] values() {
        return (h8x[]) b.clone();
    }
}
