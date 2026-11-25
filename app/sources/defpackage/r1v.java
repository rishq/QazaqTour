package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r1v {
    public static final o42 e;
    public static final o42 f;
    public static final o42 g;
    public static final o42 h;
    public static final o42 i;
    public static final o42 j;
    public static final o42 k;
    public static final o42 l;
    public static final o42 m;
    public static final o42 n;
    public static final o42 o;
    public final Object a = new Object();
    public d3l b;
    public volatile vij c;
    public volatile rjj d;

    static {
        iwg iwgVar = thv.a;
        iwg iwgVar2 = thv.b;
        ugu uguVar = ugu.DROP;
        e = pb2.c(iwgVar, "none", iwgVar2, uguVar.name());
        ugu uguVar2 = ugu.RECORD_ONLY;
        f = pb2.c(iwgVar, "none", iwgVar2, uguVar2.name());
        ugu uguVar3 = ugu.RECORD_AND_SAMPLE;
        g = pb2.c(iwgVar, "none", iwgVar2, uguVar3.name());
        h = pb2.c(iwgVar, "remote", iwgVar2, uguVar.name());
        i = pb2.c(iwgVar, "remote", iwgVar2, uguVar2.name());
        j = pb2.c(iwgVar, "remote", iwgVar2, uguVar3.name());
        k = pb2.c(iwgVar, "local", iwgVar2, uguVar.name());
        l = pb2.c(iwgVar, "local", iwgVar2, uguVar2.name());
        m = pb2.c(iwgVar, "local", iwgVar2, uguVar3.name());
        n = pb2.b(iwgVar2, uguVar2.name());
        o = pb2.b(iwgVar2, uguVar3.name());
    }

    public r1v(d1v d1vVar) {
    }

    public final rjj a() {
        rjj rjjVarBuild;
        rjj rjjVar = this.d;
        if (rjjVar != null) {
            return rjjVar;
        }
        synchronized (this.a) {
            try {
                rjjVarBuild = this.d;
                if (rjjVarBuild == null) {
                    d3l d3lVarBuild = this.b;
                    if (d3lVarBuild == null) {
                        d3lVarBuild = rp8.b().a("io.opentelemetry.sdk.trace").build();
                        this.b = d3lVarBuild;
                    }
                    rjjVarBuild = d3lVarBuild.a("otel.sdk.span.live").e().b().build();
                    this.d = rjjVarBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rjjVarBuild;
    }

    public final Runnable b(mt2 mt2Var, ugu uguVar) {
        boolean z = mt2Var.f;
        byte b = 6;
        final byte b2 = 0;
        o42 o42Var = n;
        o42 o42Var2 = o;
        final byte b3 = 1;
        if (!z) {
            int i2 = q1v.a[uguVar.ordinal()];
            if (i2 == 1) {
                c().a(1L, e);
                return new n(b);
            }
            if (i2 == 2) {
                c().a(1L, f);
                a().a(1L, o42Var);
                return new Runnable(this) { // from class: p1v
                    public final /* synthetic */ r1v c;

                    {
                        this.c = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        r1v r1vVar = this.c;
                        switch (b4) {
                            case 0:
                                r1vVar.a().a(-1L, r1v.n);
                                break;
                            default:
                                r1vVar.a().a(-1L, r1v.o);
                                break;
                        }
                    }
                };
            }
            if (i2 != 3) {
                i1f.i(uguVar, "Unrecognized sampling decision: ");
                return null;
            }
            c().a(1L, g);
            a().a(1L, o42Var2);
            return new Runnable(this) { // from class: p1v
                public final /* synthetic */ r1v c;

                {
                    this.c = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    r1v r1vVar = this.c;
                    switch (b4) {
                        case 0:
                            r1vVar.a().a(-1L, r1v.n);
                            break;
                        default:
                            r1vVar.a().a(-1L, r1v.o);
                            break;
                    }
                }
            };
        }
        if (mt2Var.e) {
            int i3 = q1v.a[uguVar.ordinal()];
            if (i3 == 1) {
                c().a(1L, h);
                return new n(b);
            }
            if (i3 == 2) {
                c().a(1L, i);
                a().a(1L, o42Var);
                return new Runnable(this) { // from class: p1v
                    public final /* synthetic */ r1v c;

                    {
                        this.c = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        r1v r1vVar = this.c;
                        switch (b4) {
                            case 0:
                                r1vVar.a().a(-1L, r1v.n);
                                break;
                            default:
                                r1vVar.a().a(-1L, r1v.o);
                                break;
                        }
                    }
                };
            }
            if (i3 != 3) {
                i1f.i(uguVar, "Unrecognized sampling decision: ");
                return null;
            }
            c().a(1L, j);
            a().a(1L, o42Var2);
            return new Runnable(this) { // from class: p1v
                public final /* synthetic */ r1v c;

                {
                    this.c = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    r1v r1vVar = this.c;
                    switch (b4) {
                        case 0:
                            r1vVar.a().a(-1L, r1v.n);
                            break;
                        default:
                            r1vVar.a().a(-1L, r1v.o);
                            break;
                    }
                }
            };
        }
        int i4 = q1v.a[uguVar.ordinal()];
        if (i4 == 1) {
            c().a(1L, k);
            return new n(b);
        }
        if (i4 == 2) {
            c().a(1L, l);
            a().a(1L, o42Var);
            return new Runnable(this) { // from class: p1v
                public final /* synthetic */ r1v c;

                {
                    this.c = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b2;
                    r1v r1vVar = this.c;
                    switch (b4) {
                        case 0:
                            r1vVar.a().a(-1L, r1v.n);
                            break;
                        default:
                            r1vVar.a().a(-1L, r1v.o);
                            break;
                    }
                }
            };
        }
        if (i4 != 3) {
            i1f.i(uguVar, "Unrecognized sampling decision: ");
            return null;
        }
        c().a(1L, m);
        a().a(1L, o42Var2);
        return new Runnable(this) { // from class: p1v
            public final /* synthetic */ r1v c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                r1v r1vVar = this.c;
                switch (b4) {
                    case 0:
                        r1vVar.a().a(-1L, r1v.n);
                        break;
                    default:
                        r1vVar.a().a(-1L, r1v.o);
                        break;
                }
            }
        };
    }

    public final vij c() {
        vij vijVarBuild;
        vij vijVar = this.c;
        if (vijVar != null) {
            return vijVar;
        }
        synchronized (this.a) {
            try {
                vijVarBuild = this.c;
                if (vijVarBuild == null) {
                    d3l d3lVarBuild = this.b;
                    if (d3lVarBuild == null) {
                        d3lVarBuild = rp8.b().a("io.opentelemetry.sdk.trace").build();
                        this.b = d3lVarBuild;
                    }
                    vijVarBuild = d3lVarBuild.b("otel.sdk.span.started").k("{span}").h("The number of created spans.").build();
                    this.c = vijVarBuild;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return vijVarBuild;
    }
}
