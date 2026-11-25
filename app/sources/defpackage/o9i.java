package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o9i {
    public static final o9i Lite;
    public static final o9i Peak;
    public static final o9i Plus;
    public static final /* synthetic */ o9i[] b;
    public static final /* synthetic */ yra c;

    static {
        o9i o9iVar = new o9i("Lite", 0);
        Lite = o9iVar;
        o9i o9iVar2 = new o9i("Plus", 1);
        Plus = o9iVar2;
        o9i o9iVar3 = new o9i("Peak", 2);
        Peak = o9iVar3;
        o9i[] o9iVarArr = {o9iVar, o9iVar2, o9iVar3};
        b = o9iVarArr;
        c = new yra(o9iVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static o9i valueOf(String str) {
        return (o9i) Enum.valueOf(o9i.class, str);
    }

    public static o9i[] values() {
        return (o9i[]) b.clone();
    }
}
