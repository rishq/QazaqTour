package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class djg {
    public static final djg No;
    public static final djg NotInitialized;
    public static final djg Yes;
    public static final /* synthetic */ djg[] b;
    public static final /* synthetic */ yra c;

    static {
        djg djgVar = new djg("Yes", 0);
        Yes = djgVar;
        djg djgVar2 = new djg("No", 1);
        No = djgVar2;
        djg djgVar3 = new djg("NotInitialized", 2);
        NotInitialized = djgVar3;
        djg[] djgVarArr = {djgVar, djgVar2, djgVar3};
        b = djgVarArr;
        c = new yra(djgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static djg valueOf(String str) {
        return (djg) Enum.valueOf(djg.class, str);
    }

    public static djg[] values() {
        return (djg[]) b.clone();
    }
}
