package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class b1v implements ugj {
    public static final ugj f = ((jhj) yqk.x(fp8.b, "io.opentelemetry.api.incubator.logs.ExtendedDefaultLoggerProvider")).get();
    public static final boolean g;
    public final nhj a;
    public final ut2 b;
    public volatile boolean c;
    public volatile wvv d;
    public volatile boolean e = false;

    static {
        boolean z;
        try {
            Class.forName("io.opentelemetry.api.incubator.logs.ExtendedDefaultLoggerProvider");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        g = z;
    }

    public b1v(nhj nhjVar, ut2 ut2Var, bu2 bu2Var) {
        this.a = nhjVar;
        this.b = ut2Var;
        this.c = bu2Var.c();
        this.d = bu2Var.b();
    }

    @Override // defpackage.ugj
    public wej a() {
        if (!this.c) {
            return f.a();
        }
        boolean z = g;
        nhj nhjVar = this.a;
        ut2 ut2Var = this.b;
        return z ? coj.x(nhjVar, ut2Var, this) : new a1v(nhjVar, ut2Var, this);
    }
}
