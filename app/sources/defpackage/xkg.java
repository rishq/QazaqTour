package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xkg {
    public static final xkg CONFIRM;
    public static final xkg DENY;
    public static final xkg DISMISS;
    public static final /* synthetic */ xkg[] b;
    public static final /* synthetic */ yra c;

    static {
        xkg xkgVar = new xkg("CONFIRM", 0);
        CONFIRM = xkgVar;
        xkg xkgVar2 = new xkg("DENY", 1);
        DENY = xkgVar2;
        xkg xkgVar3 = new xkg("DISMISS", 2);
        DISMISS = xkgVar3;
        xkg[] xkgVarArr = {xkgVar, xkgVar2, xkgVar3};
        b = xkgVarArr;
        c = new yra(xkgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xkg valueOf(String str) {
        return (xkg) Enum.valueOf(xkg.class, str);
    }

    public static xkg[] values() {
        return (xkg[]) b.clone();
    }
}
