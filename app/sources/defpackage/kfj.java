package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kfj {
    public static final kfj ERROR;
    public static final kfj INFO;
    public static final kfj WARNING;
    public static final /* synthetic */ kfj[] b;
    public static final /* synthetic */ yra c;

    static {
        kfj kfjVar = new kfj("INFO", 0);
        INFO = kfjVar;
        kfj kfjVar2 = new kfj("WARNING", 1);
        WARNING = kfjVar2;
        kfj kfjVar3 = new kfj("ERROR", 2);
        ERROR = kfjVar3;
        kfj[] kfjVarArr = {kfjVar, kfjVar2, kfjVar3};
        b = kfjVarArr;
        c = new yra(kfjVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kfj valueOf(String str) {
        return (kfj) Enum.valueOf(kfj.class, str);
    }

    public static kfj[] values() {
        return (kfj[]) b.clone();
    }
}
