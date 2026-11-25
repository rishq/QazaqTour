package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t0k {
    public static final t0k Complete;
    public static final t0k Error;
    public static final t0k Pending;
    public static final /* synthetic */ t0k[] b;
    public static final /* synthetic */ yra c;

    static {
        t0k t0kVar = new t0k("Pending", 0);
        Pending = t0kVar;
        t0k t0kVar2 = new t0k("Complete", 1);
        Complete = t0kVar2;
        t0k t0kVar3 = new t0k("Error", 2);
        Error = t0kVar3;
        t0k[] t0kVarArr = {t0kVar, t0kVar2, t0kVar3};
        b = t0kVarArr;
        c = new yra(t0kVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static t0k valueOf(String str) {
        return (t0k) Enum.valueOf(t0k.class, str);
    }

    public static t0k[] values() {
        return (t0k[]) b.clone();
    }
}
