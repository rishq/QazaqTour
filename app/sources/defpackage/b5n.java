package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b5n {
    public static final b5n Height;
    public static final b5n Width;
    public static final /* synthetic */ b5n[] b;
    public static final /* synthetic */ yra c;

    static {
        b5n b5nVar = new b5n("Width", 0);
        Width = b5nVar;
        b5n b5nVar2 = new b5n("Height", 1);
        Height = b5nVar2;
        b5n[] b5nVarArr = {b5nVar, b5nVar2};
        b = b5nVarArr;
        c = new yra(b5nVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b5n valueOf(String str) {
        return (b5n) Enum.valueOf(b5n.class, str);
    }

    public static b5n[] values() {
        return (b5n[]) b.clone();
    }
}
