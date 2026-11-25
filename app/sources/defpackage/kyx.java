package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kyx implements myx {
    public static final kyx NoConnection;
    public static final kyx NoLoggedInUser;
    public static final kyx Unknown;
    public static final /* synthetic */ kyx[] b;
    public static final /* synthetic */ yra c;

    static {
        kyx kyxVar = new kyx("NoLoggedInUser", 0);
        NoLoggedInUser = kyxVar;
        kyx kyxVar2 = new kyx("NoConnection", 1);
        NoConnection = kyxVar2;
        kyx kyxVar3 = new kyx("Unknown", 2);
        Unknown = kyxVar3;
        kyx[] kyxVarArr = {kyxVar, kyxVar2, kyxVar3};
        b = kyxVarArr;
        c = new yra(kyxVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kyx valueOf(String str) {
        return (kyx) Enum.valueOf(kyx.class, str);
    }

    public static kyx[] values() {
        return (kyx[]) b.clone();
    }
}
