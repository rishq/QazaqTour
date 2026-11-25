package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eir {
    public static final eir Completed;
    public static final eir InProgress;
    public static final /* synthetic */ eir[] b;
    public static final /* synthetic */ yra c;

    static {
        eir eirVar = new eir("InProgress", 0);
        InProgress = eirVar;
        eir eirVar2 = new eir("Completed", 1);
        Completed = eirVar2;
        eir[] eirVarArr = {eirVar, eirVar2};
        b = eirVarArr;
        c = new yra(eirVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static eir valueOf(String str) {
        return (eir) Enum.valueOf(eir.class, str);
    }

    public static eir[] values() {
        return (eir[]) b.clone();
    }
}
