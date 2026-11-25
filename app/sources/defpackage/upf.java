package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class upf {
    public static final qpf d = new qpf(null);
    public static final upf e;
    public final boolean a;
    public final ppf b;
    public final tpf c;

    static {
        opf opfVar = ppf.a;
        opfVar.getClass();
        ppf ppfVar = ppf.b;
        spf spfVar = tpf.d;
        spfVar.getClass();
        tpf tpfVar = tpf.e;
        e = new upf(false, ppfVar, tpfVar);
        opfVar.getClass();
        spfVar.getClass();
        new upf(true, ppfVar, tpfVar);
    }

    public upf(boolean z, ppf ppfVar, tpf tpfVar) {
        ppfVar.getClass();
        tpfVar.getClass();
        this.a = z;
        this.b = ppfVar;
        this.c = tpfVar;
    }

    public final String toString() {
        StringBuilder sbN = coi.n("HexFormat(\n    upperCase = ");
        sbN.append(this.a);
        sbN.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a("        ", sbN);
        sbN.append('\n');
        sbN.append("    ),");
        sbN.append('\n');
        sbN.append("    number = NumberHexFormat(");
        sbN.append('\n');
        this.c.a("        ", sbN);
        sbN.append('\n');
        sbN.append("    )");
        sbN.append('\n');
        sbN.append(")");
        return sbN.toString();
    }
}
