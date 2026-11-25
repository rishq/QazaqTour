package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vmi {
    public static final vmi AllPublic;
    public static final vmi ContainsPrivateContent;
    public static final /* synthetic */ vmi[] b;
    public static final /* synthetic */ yra c;

    static {
        vmi vmiVar = new vmi("AllPublic", 0);
        AllPublic = vmiVar;
        vmi vmiVar2 = new vmi("ContainsPrivateContent", 1);
        ContainsPrivateContent = vmiVar2;
        vmi[] vmiVarArr = {vmiVar, vmiVar2};
        b = vmiVarArr;
        c = new yra(vmiVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vmi valueOf(String str) {
        return (vmi) Enum.valueOf(vmi.class, str);
    }

    public static vmi[] values() {
        return (vmi[]) b.clone();
    }
}
