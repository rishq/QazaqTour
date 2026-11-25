package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xna {
    public static final xna All;
    public static final xna AllExceptFinalEndpoint;
    public static final xna None;
    public static final /* synthetic */ xna[] b;
    public static final /* synthetic */ yra c;

    static {
        xna xnaVar = new xna("None", 0);
        None = xnaVar;
        xna xnaVar2 = new xna("All", 1);
        All = xnaVar2;
        xna xnaVar3 = new xna("AllExceptFinalEndpoint", 2);
        AllExceptFinalEndpoint = xnaVar3;
        xna[] xnaVarArr = {xnaVar, xnaVar2, xnaVar3};
        b = xnaVarArr;
        c = new yra(xnaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xna valueOf(String str) {
        return (xna) Enum.valueOf(xna.class, str);
    }

    public static xna[] values() {
        return (xna[]) b.clone();
    }
}
