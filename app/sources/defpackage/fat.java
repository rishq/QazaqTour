package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fat {
    public static final fat Ltr;
    public static final fat Rtl;
    public static final /* synthetic */ fat[] b;
    public static final /* synthetic */ yra c;

    static {
        fat fatVar = new fat("Ltr", 0);
        Ltr = fatVar;
        fat fatVar2 = new fat("Rtl", 1);
        Rtl = fatVar2;
        fat[] fatVarArr = {fatVar, fatVar2};
        b = fatVarArr;
        c = new yra(fatVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fat valueOf(String str) {
        return (fat) Enum.valueOf(fat.class, str);
    }

    public static fat[] values() {
        return (fat[]) b.clone();
    }
}
