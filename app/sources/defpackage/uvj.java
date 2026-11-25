package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uvj implements lzq {
    public static final uvj IsMapboxDebugModeEnabled;
    public static final uvj NavigatorTiltAndPerspectiveEnabled;
    public static final /* synthetic */ uvj[] b;
    public static final /* synthetic */ yra c;

    static {
        uvj uvjVar = new uvj("IsMapboxDebugModeEnabled", 0);
        IsMapboxDebugModeEnabled = uvjVar;
        uvj uvjVar2 = new uvj("NavigatorTiltAndPerspectiveEnabled", 1);
        NavigatorTiltAndPerspectiveEnabled = uvjVar2;
        uvj[] uvjVarArr = {uvjVar, uvjVar2};
        b = uvjVarArr;
        c = new yra(uvjVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static uvj valueOf(String str) {
        return (uvj) Enum.valueOf(uvj.class, str);
    }

    public static uvj[] values() {
        return (uvj[]) b.clone();
    }

    @Override // defpackage.lzq
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
