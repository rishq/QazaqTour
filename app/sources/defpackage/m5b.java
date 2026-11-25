package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m5b {
    public static final m5b Local;
    public static final m5b Remote;
    public static final /* synthetic */ m5b[] b;
    public static final /* synthetic */ yra c;

    static {
        m5b m5bVar = new m5b("Local", 0);
        Local = m5bVar;
        m5b m5bVar2 = new m5b("Remote", 1);
        Remote = m5bVar2;
        m5b[] m5bVarArr = {m5bVar, m5bVar2};
        b = m5bVarArr;
        c = new yra(m5bVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static m5b valueOf(String str) {
        return (m5b) Enum.valueOf(m5b.class, str);
    }

    public static m5b[] values() {
        return (m5b[]) b.clone();
    }
}
