package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ezf {
    public static final ezf Default;
    public static final ezf PostAuth;
    public static final ezf PostAutoLogin;
    public static final /* synthetic */ ezf[] b;
    public static final /* synthetic */ yra c;

    static {
        ezf ezfVar = new ezf("Default", 0);
        Default = ezfVar;
        ezf ezfVar2 = new ezf("PostAuth", 1);
        PostAuth = ezfVar2;
        ezf ezfVar3 = new ezf("PostAutoLogin", 2);
        PostAutoLogin = ezfVar3;
        ezf[] ezfVarArr = {ezfVar, ezfVar2, ezfVar3};
        b = ezfVarArr;
        c = new yra(ezfVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ezf valueOf(String str) {
        return (ezf) Enum.valueOf(ezf.class, str);
    }

    public static ezf[] values() {
        return (ezf[]) b.clone();
    }
}
