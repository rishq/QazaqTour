package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m2f {
    public static final m2f Acquiring;
    public static final m2f NoGps;
    public static final m2f None;
    public static final m2f Strong;
    public static final m2f Weak;
    public static final /* synthetic */ m2f[] b;
    public static final /* synthetic */ yra c;

    static {
        m2f m2fVar = new m2f("None", 0);
        None = m2fVar;
        m2f m2fVar2 = new m2f("Acquiring", 1);
        Acquiring = m2fVar2;
        m2f m2fVar3 = new m2f("Strong", 2);
        Strong = m2fVar3;
        m2f m2fVar4 = new m2f("Weak", 3);
        Weak = m2fVar4;
        m2f m2fVar5 = new m2f("NoGps", 4);
        NoGps = m2fVar5;
        m2f[] m2fVarArr = {m2fVar, m2fVar2, m2fVar3, m2fVar4, m2fVar5};
        b = m2fVarArr;
        c = new yra(m2fVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static m2f valueOf(String str) {
        return (m2f) Enum.valueOf(m2f.class, str);
    }

    public static m2f[] values() {
        return (m2f[]) b.clone();
    }
}
