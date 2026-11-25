package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pvg {
    public static final pvg APPLICATION;
    public static final pvg NETWORK;
    public static final /* synthetic */ pvg[] b;
    public static final /* synthetic */ yra c;

    static {
        pvg pvgVar = new pvg("APPLICATION", 0);
        APPLICATION = pvgVar;
        pvg pvgVar2 = new pvg("NETWORK", 1);
        NETWORK = pvgVar2;
        pvg[] pvgVarArr = {pvgVar, pvgVar2};
        b = pvgVarArr;
        c = new yra(pvgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pvg valueOf(String str) {
        return (pvg) Enum.valueOf(pvg.class, str);
    }

    public static pvg[] values() {
        return (pvg[]) b.clone();
    }
}
