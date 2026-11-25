package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hy10 {
    public final m4w a;
    public final m4w b;
    public m45 c;
    public final e1s d;
    public final e1s e;

    public hy10(w7i w7iVar) {
        Continuation continuation = null;
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        this.a = m4wVarC;
        m4w m4wVarC2 = cn1.c(1, 0, null, 6);
        this.b = m4wVarC2;
        int i = 3;
        oh4 oh4VarC = ued.c(m4wVarC, new n8d(i, continuation, (byte) 16));
        c66 c66Var = i5w.b;
        this.d = oo3.T(oh4VarC, w7iVar, c66Var);
        this.e = oo3.T(ued.c(m4wVarC2, new n8d(i, continuation, (byte) 17)), w7iVar, c66Var);
    }

    public final void a(m45 m45Var) {
        this.c = m45Var;
        this.a.a(m45Var.s());
        this.b.a(m45Var.r());
    }
}
