package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o9q {
    public static final o9q Denied;
    public static final o9q Granted;
    public static final /* synthetic */ o9q[] b;
    public static final /* synthetic */ yra c;

    static {
        o9q o9qVar = new o9q("Denied", 0);
        Denied = o9qVar;
        o9q o9qVar2 = new o9q("Granted", 1);
        Granted = o9qVar2;
        o9q[] o9qVarArr = {o9qVar, o9qVar2};
        b = o9qVarArr;
        c = new yra(o9qVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static o9q valueOf(String str) {
        return (o9q) Enum.valueOf(o9q.class, str);
    }

    public static o9q[] values() {
        return (o9q[]) b.clone();
    }
}
