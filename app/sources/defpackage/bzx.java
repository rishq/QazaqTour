package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bzx {
    public static final bzx NETWORK_CONSTRAINED;
    public static final bzx NOT_AUTHENTICATED;
    public static final bzx NOT_CONNECTED;
    public static final bzx UNKNOWN;
    public static final /* synthetic */ bzx[] b;
    public static final /* synthetic */ yra c;

    static {
        bzx bzxVar = new bzx("NOT_AUTHENTICATED", 0);
        NOT_AUTHENTICATED = bzxVar;
        bzx bzxVar2 = new bzx("NOT_CONNECTED", 1);
        NOT_CONNECTED = bzxVar2;
        bzx bzxVar3 = new bzx("NETWORK_CONSTRAINED", 2);
        NETWORK_CONSTRAINED = bzxVar3;
        bzx bzxVar4 = new bzx("UNKNOWN", 3);
        UNKNOWN = bzxVar4;
        bzx[] bzxVarArr = {bzxVar, bzxVar2, bzxVar3, bzxVar4};
        b = bzxVarArr;
        c = new yra(bzxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bzx valueOf(String str) {
        return (bzx) Enum.valueOf(bzx.class, str);
    }

    public static bzx[] values() {
        return (bzx[]) b.clone();
    }
}
