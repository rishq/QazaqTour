package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vuz {
    public static final vuz Hidden;
    public static final vuz LotteryUnavailable;
    public static final vuz Offline;
    public static final vuz Online;
    public static final /* synthetic */ vuz[] b;
    public static final /* synthetic */ yra c;

    static {
        vuz vuzVar = new vuz("Hidden", 0);
        Hidden = vuzVar;
        vuz vuzVar2 = new vuz("Online", 1);
        Online = vuzVar2;
        vuz vuzVar3 = new vuz("Offline", 2);
        Offline = vuzVar3;
        vuz vuzVar4 = new vuz("LotteryUnavailable", 3);
        LotteryUnavailable = vuzVar4;
        vuz[] vuzVarArr = {vuzVar, vuzVar2, vuzVar3, vuzVar4};
        b = vuzVarArr;
        c = new yra(vuzVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vuz valueOf(String str) {
        return (vuz) Enum.valueOf(vuz.class, str);
    }

    public static vuz[] values() {
        return (vuz[]) b.clone();
    }
}
