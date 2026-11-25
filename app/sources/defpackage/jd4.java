package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jd4 {
    public static final jd4 Completed;
    public static final jd4 Joined;
    public static final jd4 Left;
    public static final jd4 NotJoined;
    public static final /* synthetic */ jd4[] b;
    public static final /* synthetic */ yra c;

    static {
        jd4 jd4Var = new jd4("NotJoined", 0);
        NotJoined = jd4Var;
        jd4 jd4Var2 = new jd4("Joined", 1);
        Joined = jd4Var2;
        jd4 jd4Var3 = new jd4("Completed", 2);
        Completed = jd4Var3;
        jd4 jd4Var4 = new jd4("Left", 3);
        Left = jd4Var4;
        jd4[] jd4VarArr = {jd4Var, jd4Var2, jd4Var3, jd4Var4};
        b = jd4VarArr;
        c = new yra(jd4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jd4 valueOf(String str) {
        return (jd4) Enum.valueOf(jd4.class, str);
    }

    public static jd4[] values() {
        return (jd4[]) b.clone();
    }
}
