package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yhb {
    public static final yhb MapFullBleed;
    public static final yhb MoreMap;
    public static final /* synthetic */ yhb[] b;
    public static final /* synthetic */ yra c;

    static {
        yhb yhbVar = new yhb("MapFullBleed", 0);
        MapFullBleed = yhbVar;
        yhb yhbVar2 = new yhb("MoreMap", 1);
        MoreMap = yhbVar2;
        yhb[] yhbVarArr = {yhbVar, yhbVar2};
        b = yhbVarArr;
        c = new yra(yhbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yhb valueOf(String str) {
        return (yhb) Enum.valueOf(yhb.class, str);
    }

    public static yhb[] values() {
        return (yhb[]) b.clone();
    }
}
