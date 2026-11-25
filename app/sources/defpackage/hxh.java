package defpackage;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hxh implements zg1 {
    public final opv b;
    public final c5h c;
    public final boolean d;
    public final ccj e;

    public hxh(opv opvVar, c5h c5hVar, boolean z) {
        opvVar.getClass();
        c5hVar.getClass();
        this.b = opvVar;
        this.c = c5hVar;
        this.d = z;
        this.e = ((fcj) ((b00) opvVar.b).a).c(new c1(this, (byte) 17));
    }

    @Override // defpackage.zg1
    public final hg1 B0(evd evdVar) {
        hg1 hg1Var;
        evdVar.getClass();
        c5h c5hVar = this.c;
        ans ansVarA = c5hVar.a(evdVar);
        if (ansVarA != null && (hg1Var = (hg1) this.e.invoke(ansVarA)) != null) {
            return hg1Var;
        }
        ckl cklVar = b5h.a;
        return b5h.a(evdVar, c5hVar, this.b);
    }

    @Override // defpackage.zg1
    public final boolean isEmpty() {
        return this.c.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        c5h c5hVar = this.c;
        xo00 xo00VarO = zlv.o(CollectionsKt.J(c5hVar.getAnnotations()), this.e);
        ckl cklVar = b5h.a;
        Sequence sequenceS = w52.s(new Sequence[]{xo00VarO, new v52(b5h.a(j2x.m, c5hVar, this.b), (byte) 2)});
        sequenceS.getClass();
        return new o1d(new p1d(vlv.c(sequenceS, new qhv((byte) 5)), false, new ftu((byte) 14)));
    }

    @Override // defpackage.zg1
    public final /* bridge */ boolean u0(evd evdVar) {
        return nat.O(this, evdVar);
    }
}
