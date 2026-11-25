package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vli {
    public static final vli LastUpdated;
    public static final vli Name;
    public static final /* synthetic */ vli[] b;
    public static final /* synthetic */ yra c;

    static {
        vli vliVar = new vli("LastUpdated", 0);
        LastUpdated = vliVar;
        vli vliVar2 = new vli("Name", 1);
        Name = vliVar2;
        vli[] vliVarArr = {vliVar, vliVar2};
        b = vliVarArr;
        c = new yra(vliVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vli valueOf(String str) {
        return (vli) Enum.valueOf(vli.class, str);
    }

    public static vli[] values() {
        return (vli[]) b.clone();
    }
}
