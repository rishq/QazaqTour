package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nsh {
    public static final nsh Default;
    public static final /* synthetic */ nsh[] b;
    public static final /* synthetic */ yra c;

    static {
        nsh nshVar = new nsh("Default", 0);
        Default = nshVar;
        nsh[] nshVarArr = {nshVar};
        b = nshVarArr;
        c = new yra(nshVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nsh valueOf(String str) {
        return (nsh) Enum.valueOf(nsh.class, str);
    }

    public static nsh[] values() {
        return (nsh[]) b.clone();
    }

    public final String getId() {
        return "polyline_last_saved_route";
    }
}
