package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class o1v implements qaz {
    public static final qaz d = rr8.a().get();
    public static final boolean e;
    public final xaz a;
    public final ut2 b;
    public volatile boolean c;

    static {
        boolean z;
        try {
            Class.forName("io.opentelemetry.api.incubator.trace.ExtendedDefaultTracerProvider");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        e = z;
    }

    public o1v(xaz xazVar, ut2 ut2Var, pv2 pv2Var) {
        this.a = xazVar;
        this.b = ut2Var;
        this.c = pv2Var.b();
    }

    @Override // defpackage.qaz
    public ztw a(String str) {
        if (!this.c) {
            return d.a(str);
        }
        if (str.trim().isEmpty()) {
            str = "<unspecified span name>";
        }
        if (this.a.j != null) {
            return d.a(str);
        }
        if (e) {
            ut2 ut2Var = this.b;
            xaz xazVar = this.a;
            return doj.A(str, ut2Var, xazVar, (wu2) xazVar.f.get());
        }
        ut2 ut2Var2 = this.b;
        xaz xazVar2 = this.a;
        return new m1v(str, ut2Var2, xazVar2, (wu2) xazVar2.f.get());
    }
}
