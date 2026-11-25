package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pkr {
    public static final pkr PERMANENT;
    public static final pkr PROCESS;
    public static final pkr USER_SESSION;
    public static final /* synthetic */ pkr[] b;
    public static final /* synthetic */ yra c;

    static {
        pkr pkrVar = new pkr("USER_SESSION", 0);
        USER_SESSION = pkrVar;
        pkr pkrVar2 = new pkr("PROCESS", 1);
        PROCESS = pkrVar2;
        pkr pkrVar3 = new pkr("PERMANENT", 2);
        PERMANENT = pkrVar3;
        pkr[] pkrVarArr = {pkrVar, pkrVar2, pkrVar3};
        b = pkrVarArr;
        c = new yra(pkrVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pkr valueOf(String str) {
        return (pkr) Enum.valueOf(pkr.class, str);
    }

    public static pkr[] values() {
        return (pkr[]) b.clone();
    }
}
