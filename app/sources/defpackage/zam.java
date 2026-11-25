package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zam implements ghm, uo6 {
    public final io6 b;
    public final skd c;
    public Function1 d;
    public final e6x e;

    public zam(io6 io6Var, skd skdVar) {
        io6Var.getClass();
        this.b = io6Var;
        this.c = skdVar;
        this.d = new i1m((byte) 7);
        this.e = al6.O(null);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        e6x e6xVar;
        Object value;
        fhmVar.getClass();
        if (fhmVar instanceof e68) {
            do {
                e6xVar = this.e;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, ((e68) fhmVar).b));
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, this.b, null, new wdj((Object) this, (Continuation) null, (byte) 16), 2);
    }

    @Override // defpackage.ghm
    public final void g6(ijm ijmVar) {
        this.d = ijmVar;
    }
}
