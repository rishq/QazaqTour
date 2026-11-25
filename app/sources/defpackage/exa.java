package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class exa {
    public static final exa EVENT;
    public static final exa IDENTIFY;
    public static final /* synthetic */ exa[] b;
    public static final /* synthetic */ yra c;

    static {
        exa exaVar = new exa("EVENT", 0);
        EVENT = exaVar;
        exa exaVar2 = new exa("IDENTIFY", 1);
        IDENTIFY = exaVar2;
        exa[] exaVarArr = {exaVar, exaVar2};
        b = exaVarArr;
        c = new yra(exaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static exa valueOf(String str) {
        return (exa) Enum.valueOf(exa.class, str);
    }

    public static exa[] values() {
        return (exa[]) b.clone();
    }
}
