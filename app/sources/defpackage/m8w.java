package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m8w {
    public static final m8w DontRegister;
    public static final m8w IneligibleVersion;
    public static final m8w Register;
    public static final /* synthetic */ m8w[] b;
    public static final /* synthetic */ yra c;

    static {
        m8w m8wVar = new m8w("IneligibleVersion", 0);
        IneligibleVersion = m8wVar;
        m8w m8wVar2 = new m8w("Register", 1);
        Register = m8wVar2;
        m8w m8wVar3 = new m8w("DontRegister", 2);
        DontRegister = m8wVar3;
        m8w[] m8wVarArr = {m8wVar, m8wVar2, m8wVar3};
        b = m8wVarArr;
        c = new yra(m8wVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static m8w valueOf(String str) {
        return (m8w) Enum.valueOf(m8w.class, str);
    }

    public static m8w[] values() {
        return (m8w[]) b.clone();
    }
}
