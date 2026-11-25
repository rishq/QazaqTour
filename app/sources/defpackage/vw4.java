package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vw4 {
    public static final vw4 Remove;
    public static final /* synthetic */ vw4[] b;
    public static final /* synthetic */ yra c;

    static {
        vw4 vw4Var = new vw4("Remove", 0);
        Remove = vw4Var;
        vw4[] vw4VarArr = {vw4Var};
        b = vw4VarArr;
        c = new yra(vw4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vw4 valueOf(String str) {
        return (vw4) Enum.valueOf(vw4.class, str);
    }

    public static vw4[] values() {
        return (vw4[]) b.clone();
    }
}
