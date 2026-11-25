package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tmm {
    public static final smm Companion;
    public static final tmm Moderate;
    public static final tmm Steep;
    public static final tmm VerySteep;
    public static final /* synthetic */ tmm[] b;
    public static final /* synthetic */ yra c;

    static {
        tmm tmmVar = new tmm("Moderate", 0);
        Moderate = tmmVar;
        tmm tmmVar2 = new tmm("Steep", 1);
        Steep = tmmVar2;
        tmm tmmVar3 = new tmm("VerySteep", 2);
        VerySteep = tmmVar3;
        tmm[] tmmVarArr = {tmmVar, tmmVar2, tmmVar3};
        b = tmmVarArr;
        c = new yra(tmmVarArr);
        Companion = new smm();
    }

    public static wra getEntries() {
        return c;
    }

    public static tmm valueOf(String str) {
        return (tmm) Enum.valueOf(tmm.class, str);
    }

    public static tmm[] values() {
        return (tmm[]) b.clone();
    }
}
