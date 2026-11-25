package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h2 extends Exception {
    public final String b;

    public h2(o8t o8tVar) {
        super("was not possible to resolve");
        StringBuilder sb = new StringBuilder();
        for (i2 i2Var : o8tVar.d) {
            if (i2Var instanceof ts5) {
                sb.append(((ts5) i2Var).c.toString());
                sb.append(", ");
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 2);
        }
        this.b = sb.toString();
    }
}
