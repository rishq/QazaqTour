package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class roa {
    public static final roa PostExit;
    public static final roa PreEnter;
    public static final roa Visible;
    public static final /* synthetic */ roa[] b;
    public static final /* synthetic */ yra c;

    static {
        roa roaVar = new roa("PreEnter", 0);
        PreEnter = roaVar;
        roa roaVar2 = new roa("Visible", 1);
        Visible = roaVar2;
        roa roaVar3 = new roa("PostExit", 2);
        PostExit = roaVar3;
        roa[] roaVarArr = {roaVar, roaVar2, roaVar3};
        b = roaVarArr;
        c = new yra(roaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static roa valueOf(String str) {
        return (roa) Enum.valueOf(roa.class, str);
    }

    public static roa[] values() {
        return (roa[]) b.clone();
    }
}
