package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r7h extends p7h {
    public final u7h h;
    public final s7h i;
    public final tk4 j;
    public final Object k;

    public r7h(u7h u7hVar, s7h s7hVar, tk4 tk4Var, Object obj) {
        this.h = u7hVar;
        this.i = s7hVar;
        this.j = tk4Var;
        this.k = obj;
    }

    @Override // defpackage.p7h
    public final boolean j() {
        return false;
    }

    @Override // defpackage.p7h
    public final void k(Throwable th) {
        tk4 tk4Var = this.j;
        tk4 tk4VarV = u7h.V(tk4Var);
        u7h u7hVar = this.h;
        s7h s7hVar = this.i;
        Object obj = this.k;
        if (tk4VarV == null || !u7hVar.e0(s7hVar, tk4VarV, obj)) {
            s7hVar.b.b(new dfi(2), 2);
            tk4 tk4VarV2 = u7h.V(tk4Var);
            if (tk4VarV2 == null || !u7hVar.e0(s7hVar, tk4VarV2, obj)) {
                u7hVar.o(u7hVar.F(s7hVar, obj));
            }
        }
    }
}
