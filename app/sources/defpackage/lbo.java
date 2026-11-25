package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lbo {
    public static final lbo Horizontal;
    public static final lbo Vertical;
    public static final /* synthetic */ lbo[] b;
    public static final /* synthetic */ yra c;

    static {
        lbo lboVar = new lbo("Vertical", 0);
        Vertical = lboVar;
        lbo lboVar2 = new lbo("Horizontal", 1);
        Horizontal = lboVar2;
        lbo[] lboVarArr = {lboVar, lboVar2};
        b = lboVarArr;
        c = new yra(lboVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lbo valueOf(String str) {
        return (lbo) Enum.valueOf(lbo.class, str);
    }

    public static lbo[] values() {
        return (lbo[]) b.clone();
    }
}
