package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bkp {
    public static final bkp Danger;
    public static final bkp Info;
    public static final bkp ParkClosure;
    public static final /* synthetic */ bkp[] b;
    public static final /* synthetic */ yra c;

    static {
        bkp bkpVar = new bkp("ParkClosure", 0);
        ParkClosure = bkpVar;
        bkp bkpVar2 = new bkp("Danger", 1);
        Danger = bkpVar2;
        bkp bkpVar3 = new bkp("Info", 2);
        Info = bkpVar3;
        bkp[] bkpVarArr = {bkpVar, bkpVar2, bkpVar3};
        b = bkpVarArr;
        c = new yra(bkpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bkp valueOf(String str) {
        return (bkp) Enum.valueOf(bkp.class, str);
    }

    public static bkp[] values() {
        return (bkp[]) b.clone();
    }
}
