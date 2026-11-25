package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pw4 {
    public static final pw4 TransferOwnership;
    public static final pw4 ViewCollaborators;
    public static final /* synthetic */ pw4[] b;
    public static final /* synthetic */ yra c;

    static {
        pw4 pw4Var = new pw4("ViewCollaborators", 0);
        ViewCollaborators = pw4Var;
        pw4 pw4Var2 = new pw4("TransferOwnership", 1);
        TransferOwnership = pw4Var2;
        pw4[] pw4VarArr = {pw4Var, pw4Var2};
        b = pw4VarArr;
        c = new yra(pw4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pw4 valueOf(String str) {
        return (pw4) Enum.valueOf(pw4.class, str);
    }

    public static pw4[] values() {
        return (pw4[]) b.clone();
    }
}
