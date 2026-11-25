package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bnm implements hhm {
    public final /* synthetic */ byte b = 0;
    public final Object c;
    public final Object d;
    public final Object e;
    public final ycd f;

    public bnm(io6 io6Var, enm enmVar, und undVar, mr4 mr4Var, swf swfVar) {
        io6Var.getClass();
        enmVar.getClass();
        undVar.getClass();
        this.c = enmVar;
        this.d = undVar;
        this.e = swfVar;
        this.f = al6.O(null);
        ln1.f0(mr4Var, io6Var, null, new wdj((Object) this, (Continuation) null, (byte) 22), 2);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        switch (this.b) {
            case 0:
                fhmVar.getClass();
                if (fhmVar instanceof e68) {
                    e6x e6xVar = (e6x) this.f;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, ((e68) fhmVar).b));
                }
                break;
            default:
                w110 w110Var = (w110) this.d;
                r110 r110Var = (r110) this.c;
                fhmVar.getClass();
                if (fhmVar instanceof c110) {
                    c110 c110Var = (c110) fhmVar;
                    if (c110Var instanceof d68) {
                        p0u p0uVar = ((d68) fhmVar).b;
                        e6x e6xVar2 = r110Var.s;
                        do {
                            value7 = e6xVar2.getValue();
                        } while (!e6xVar2.k(value7, p0uVar));
                    } else if (c110Var instanceof c68) {
                        e6x e6xVar3 = r110Var.s;
                        do {
                            value6 = e6xVar3.getValue();
                        } while (!e6xVar3.k(value6, null));
                    } else if (c110Var instanceof v010) {
                        n03 n03Var = ((v010) fhmVar).b;
                        r110Var.getClass();
                        r110Var.a(n03Var);
                        r110Var.b();
                    } else if (c110Var instanceof x010) {
                        x010 x010Var = (x010) fhmVar;
                        n03 n03Var2 = x010Var.b;
                        n03 n03Var3 = x010Var.c;
                        r110Var.getClass();
                        r110Var.a(n03Var3);
                        r110Var.a(n03Var2);
                        r110Var.b();
                    } else if (c110Var instanceof u010) {
                        e6x e6xVar4 = r110Var.q;
                        do {
                            value5 = e6xVar4.getValue();
                        } while (!e6xVar4.k(value5, ei9.a((ei9) value5, false, null, null, 3)));
                    } else if (c110Var instanceof y010) {
                        ((ozq) r110Var.f.b).f(qrm.b, Boolean.FALSE, kzq.Apply);
                        e6x e6xVar5 = r110Var.j;
                        do {
                            value4 = e6xVar5.getValue();
                        } while (!e6xVar5.k(value4, g210.a((g210) value4, null, null, false, false, null, 23)));
                    } else if (c110Var instanceof z010) {
                        e6x e6xVar6 = r110Var.j;
                        do {
                            value3 = e6xVar6.getValue();
                        } while (!e6xVar6.k(value3, g210.a((g210) value3, null, null, false, false, null, 23)));
                    } else if (c110Var instanceof w010) {
                        e6x e6xVar7 = r110Var.j;
                        do {
                            value2 = e6xVar7.getValue();
                        } while (!e6xVar7.k(value2, g210.a((g210) value2, null, null, false, false, null, 15)));
                    } else if (c110Var instanceof b110) {
                        w110Var.a(true);
                        w110Var.b(false);
                    } else if (!(c110Var instanceof a110)) {
                        k530.a();
                    } else {
                        w110Var.a(true);
                        w110Var.b(true);
                    }
                }
                break;
        }
    }

    public bnm(r110 r110Var, w110 w110Var, hys hysVar) {
        r110Var.getClass();
        this.c = r110Var;
        this.d = w110Var;
        this.e = r110Var.k;
        this.f = new nfd(r110Var.o, hysVar.n(), new x00(3, null, (byte) 16));
    }
}
