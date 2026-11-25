package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cw {
    public static final cw DeleteAccount;
    public static final cw IdentityService;
    public static final cw NONE;
    public static final /* synthetic */ cw[] b;
    public static final /* synthetic */ yra c;

    static {
        cw cwVar = new cw("NONE", 0);
        NONE = cwVar;
        cw cwVar2 = new cw("DeleteAccount", 1);
        DeleteAccount = cwVar2;
        cw cwVar3 = new cw("IdentityService", 2);
        IdentityService = cwVar3;
        cw[] cwVarArr = {cwVar, cwVar2, cwVar3};
        b = cwVarArr;
        c = new yra(cwVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static cw valueOf(String str) {
        return (cw) Enum.valueOf(cw.class, str);
    }

    public static cw[] values() {
        return (cw[]) b.clone();
    }
}
