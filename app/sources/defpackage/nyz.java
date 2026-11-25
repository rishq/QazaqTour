package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nyz {
    public static final nyz OverviewTag;
    public static final nyz Row;
    public static final /* synthetic */ nyz[] b;
    public static final /* synthetic */ yra c;

    static {
        nyz nyzVar = new nyz("Row", 0);
        Row = nyzVar;
        nyz nyzVar2 = new nyz("OverviewTag", 1);
        OverviewTag = nyzVar2;
        nyz[] nyzVarArr = {nyzVar, nyzVar2};
        b = nyzVarArr;
        c = new yra(nyzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nyz valueOf(String str) {
        return (nyz) Enum.valueOf(nyz.class, str);
    }

    public static nyz[] values() {
        return (nyz[]) b.clone();
    }
}
