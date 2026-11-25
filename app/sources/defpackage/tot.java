package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tot {
    public static final tot EMPTY_RESULTS;
    public static final tot GENERAL_ERROR;
    public static final tot OFFLINE_ERROR;
    public static final /* synthetic */ tot[] b;
    public static final /* synthetic */ yra c;

    static {
        tot totVar = new tot("EMPTY_RESULTS", 0);
        EMPTY_RESULTS = totVar;
        tot totVar2 = new tot("OFFLINE_ERROR", 1);
        OFFLINE_ERROR = totVar2;
        tot totVar3 = new tot("GENERAL_ERROR", 2);
        GENERAL_ERROR = totVar3;
        tot[] totVarArr = {totVar, totVar2, totVar3};
        b = totVarArr;
        c = new yra(totVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tot valueOf(String str) {
        return (tot) Enum.valueOf(tot.class, str);
    }

    public static tot[] values() {
        return (tot[]) b.clone();
    }
}
