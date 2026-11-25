package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zpg {
    public static final zpg Completed;
    public static final zpg InProgress;
    public static final /* synthetic */ zpg[] b;
    public static final /* synthetic */ yra c;

    static {
        zpg zpgVar = new zpg("InProgress", 0);
        InProgress = zpgVar;
        zpg zpgVar2 = new zpg("Completed", 1);
        Completed = zpgVar2;
        zpg[] zpgVarArr = {zpgVar, zpgVar2};
        b = zpgVarArr;
        c = new yra(zpgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zpg valueOf(String str) {
        return (zpg) Enum.valueOf(zpg.class, str);
    }

    public static zpg[] values() {
        return (zpg[]) b.clone();
    }
}
