package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mwm {
    public static final mwm Constrained;
    public static final mwm Full;
    public static final mwm Offline;
    public static final /* synthetic */ mwm[] b;
    public static final /* synthetic */ yra c;

    static {
        mwm mwmVar = new mwm("Offline", 0);
        Offline = mwmVar;
        mwm mwmVar2 = new mwm("Constrained", 1);
        Constrained = mwmVar2;
        mwm mwmVar3 = new mwm("Full", 2);
        Full = mwmVar3;
        mwm[] mwmVarArr = {mwmVar, mwmVar2, mwmVar3};
        b = mwmVarArr;
        c = new yra(mwmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mwm valueOf(String str) {
        return (mwm) Enum.valueOf(mwm.class, str);
    }

    public static mwm[] values() {
        return (mwm[]) b.clone();
    }
}
