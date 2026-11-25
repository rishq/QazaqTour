package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9a {
    public static final l9a Caution;
    public static final l9a Error;
    public static final l9a Normal;
    public static final /* synthetic */ l9a[] b;
    public static final /* synthetic */ yra c;

    static {
        l9a l9aVar = new l9a("Normal", 0);
        Normal = l9aVar;
        l9a l9aVar2 = new l9a("Caution", 1);
        Caution = l9aVar2;
        l9a l9aVar3 = new l9a("Error", 2);
        Error = l9aVar3;
        l9a[] l9aVarArr = {l9aVar, l9aVar2, l9aVar3};
        b = l9aVarArr;
        c = new yra(l9aVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static l9a valueOf(String str) {
        return (l9a) Enum.valueOf(l9a.class, str);
    }

    public static l9a[] values() {
        return (l9a[]) b.clone();
    }
}
