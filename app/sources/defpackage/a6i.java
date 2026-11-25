package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a6i {
    public static final a6i AlreadyComplete;
    public static final a6i Failure;
    public static final a6i Success;
    public static final /* synthetic */ a6i[] b;
    public static final /* synthetic */ yra c;

    static {
        a6i a6iVar = new a6i("Success", 0);
        Success = a6iVar;
        a6i a6iVar2 = new a6i("Failure", 1);
        Failure = a6iVar2;
        a6i a6iVar3 = new a6i("AlreadyComplete", 2);
        AlreadyComplete = a6iVar3;
        a6i[] a6iVarArr = {a6iVar, a6iVar2, a6iVar3};
        b = a6iVarArr;
        c = new yra(a6iVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a6i valueOf(String str) {
        return (a6i) Enum.valueOf(a6i.class, str);
    }

    public static a6i[] values() {
        return (a6i[]) b.clone();
    }
}
