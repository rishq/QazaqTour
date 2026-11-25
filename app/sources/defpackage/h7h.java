package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class h7h extends dp20 {
    public static final h7h c = new h7h("protected_and_package", true);

    @Override // defpackage.dp20
    public final Integer a(dp20 dp20Var) {
        dp20Var.getClass();
        if (this == dp20Var) {
            return 0;
        }
        if (dp20Var == ro20.c) {
            return null;
        }
        bqj bqjVar = zo20.a;
        return (dp20Var == uo20.c || dp20Var == vo20.c) ? 1 : -1;
    }

    @Override // defpackage.dp20
    public final String b() {
        return "protected/*protected and package*/";
    }

    @Override // defpackage.dp20
    public final dp20 c() {
        return wo20.c;
    }
}
