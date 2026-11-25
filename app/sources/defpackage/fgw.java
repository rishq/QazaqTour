package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fgw {
    public static final fgw Indicator;
    public static final fgw Item;
    public static final /* synthetic */ fgw[] b;
    public static final /* synthetic */ yra c;

    static {
        fgw fgwVar = new fgw("Item", 0);
        Item = fgwVar;
        fgw fgwVar2 = new fgw("Indicator", 1);
        Indicator = fgwVar2;
        fgw[] fgwVarArr = {fgwVar, fgwVar2};
        b = fgwVarArr;
        c = new yra(fgwVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fgw valueOf(String str) {
        return (fgw) Enum.valueOf(fgw.class, str);
    }

    public static fgw[] values() {
        return (fgw[]) b.clone();
    }
}
