package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sgj {
    public static final sgj DEBUG;
    public static final sgj ERROR;
    public static final sgj INFO;
    public static final sgj OFF;
    public static final sgj WARN;
    public static final /* synthetic */ sgj[] b;
    public static final /* synthetic */ yra c;

    static {
        sgj sgjVar = new sgj("DEBUG", 0);
        DEBUG = sgjVar;
        sgj sgjVar2 = new sgj("INFO", 1);
        INFO = sgjVar2;
        sgj sgjVar3 = new sgj("WARN", 2);
        WARN = sgjVar3;
        sgj sgjVar4 = new sgj("ERROR", 3);
        ERROR = sgjVar4;
        sgj sgjVar5 = new sgj("OFF", 4);
        OFF = sgjVar5;
        sgj[] sgjVarArr = {sgjVar, sgjVar2, sgjVar3, sgjVar4, sgjVar5};
        b = sgjVarArr;
        c = new yra(sgjVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sgj valueOf(String str) {
        return (sgj) Enum.valueOf(sgj.class, str);
    }

    public static sgj[] values() {
        return (sgj[]) b.clone();
    }
}
