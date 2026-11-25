package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qfj {
    public static final qfj CRUMB;
    public static final qfj DEBUG;
    public static final qfj ERROR;
    public static final qfj INFO;
    public static final qfj VERBOSE;
    public static final qfj WARN;
    public static final /* synthetic */ qfj[] b;
    public static final /* synthetic */ yra c;

    static {
        qfj qfjVar = new qfj("VERBOSE", 0);
        VERBOSE = qfjVar;
        qfj qfjVar2 = new qfj("DEBUG", 1);
        DEBUG = qfjVar2;
        qfj qfjVar3 = new qfj("CRUMB", 2);
        CRUMB = qfjVar3;
        qfj qfjVar4 = new qfj("INFO", 3);
        INFO = qfjVar4;
        qfj qfjVar5 = new qfj("WARN", 4);
        WARN = qfjVar5;
        qfj qfjVar6 = new qfj("ERROR", 5);
        ERROR = qfjVar6;
        qfj[] qfjVarArr = {qfjVar, qfjVar2, qfjVar3, qfjVar4, qfjVar5, qfjVar6};
        b = qfjVarArr;
        c = new yra(qfjVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qfj valueOf(String str) {
        return (qfj) Enum.valueOf(qfj.class, str);
    }

    public static qfj[] values() {
        return (qfj[]) b.clone();
    }
}
