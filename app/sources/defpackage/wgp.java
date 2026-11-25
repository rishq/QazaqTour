package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wgp {
    public static final wgp LowCellService;
    public static final wgp ParkPass;
    public static final /* synthetic */ wgp[] b;
    public static final /* synthetic */ yra c;

    static {
        wgp wgpVar = new wgp("LowCellService", 0);
        LowCellService = wgpVar;
        wgp wgpVar2 = new wgp("ParkPass", 1);
        ParkPass = wgpVar2;
        wgp[] wgpVarArr = {wgpVar, wgpVar2};
        b = wgpVarArr;
        c = new yra(wgpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wgp valueOf(String str) {
        return (wgp) Enum.valueOf(wgp.class, str);
    }

    public static wgp[] values() {
        return (wgp[]) b.clone();
    }
}
