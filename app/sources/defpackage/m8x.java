package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m8x {
    public static final m8x Md;
    public static final m8x Sm;
    public static final /* synthetic */ m8x[] b;
    public static final /* synthetic */ yra c;

    static {
        m8x m8xVar = new m8x("Sm", 0);
        Sm = m8xVar;
        m8x m8xVar2 = new m8x("Md", 1);
        Md = m8xVar2;
        m8x[] m8xVarArr = {m8xVar, m8xVar2};
        b = m8xVarArr;
        c = new yra(m8xVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static m8x valueOf(String str) {
        return (m8x) Enum.valueOf(m8x.class, str);
    }

    public static m8x[] values() {
        return (m8x[]) b.clone();
    }
}
