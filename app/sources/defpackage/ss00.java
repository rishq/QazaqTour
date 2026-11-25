package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ss00 {
    public static final ss00 CollaboratorRemoved;
    public static final ss00 InviteError;
    public static final ss00 ListDeleted;
    public static final /* synthetic */ ss00[] b;
    public static final /* synthetic */ yra c;

    static {
        ss00 ss00Var = new ss00("ListDeleted", 0);
        ListDeleted = ss00Var;
        ss00 ss00Var2 = new ss00("InviteError", 1);
        InviteError = ss00Var2;
        ss00 ss00Var3 = new ss00("CollaboratorRemoved", 2);
        CollaboratorRemoved = ss00Var3;
        ss00[] ss00VarArr = {ss00Var, ss00Var2, ss00Var3};
        b = ss00VarArr;
        c = new yra(ss00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ss00 valueOf(String str) {
        return (ss00) Enum.valueOf(ss00.class, str);
    }

    public static ss00[] values() {
        return (ss00[]) b.clone();
    }
}
