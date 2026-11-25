package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pnb {
    public static final pnb Exclude;
    public static final pnb Include;
    public static final /* synthetic */ pnb[] b;
    public static final /* synthetic */ yra c;

    static {
        pnb pnbVar = new pnb("Include", 0);
        Include = pnbVar;
        pnb pnbVar2 = new pnb("Exclude", 1);
        Exclude = pnbVar2;
        pnb[] pnbVarArr = {pnbVar, pnbVar2};
        b = pnbVarArr;
        c = new yra(pnbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pnb valueOf(String str) {
        return (pnb) Enum.valueOf(pnb.class, str);
    }

    public static pnb[] values() {
        return (pnb[]) b.clone();
    }
}
