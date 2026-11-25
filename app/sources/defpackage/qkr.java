package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qkr {
    public static final qkr PERMANENT;
    public static final qkr PROCESS;
    public static final qkr USER_SESSION;
    public static final /* synthetic */ qkr[] b;
    public static final /* synthetic */ yra c;

    static {
        qkr qkrVar = new qkr("USER_SESSION", 0);
        USER_SESSION = qkrVar;
        qkr qkrVar2 = new qkr("PROCESS", 1);
        PROCESS = qkrVar2;
        qkr qkrVar3 = new qkr("PERMANENT", 2);
        PERMANENT = qkrVar3;
        qkr[] qkrVarArr = {qkrVar, qkrVar2, qkrVar3};
        b = qkrVarArr;
        c = new yra(qkrVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qkr valueOf(String str) {
        return (qkr) Enum.valueOf(qkr.class, str);
    }

    public static qkr[] values() {
        return (qkr[]) b.clone();
    }
}
