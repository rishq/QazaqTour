package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Date;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vim implements hhm, uo6 {
    public final skd b;
    public final zct c;
    public final ene d;
    public final dg10 e;
    public final s9 f;
    public final hz0 g;
    public final ype h;
    public final zd8 i;
    public final aa9 j;
    public final e6x k;
    public final g1s l;
    public mr4 m;
    public ukm n;
    public final v2y o;

    public vim(skd skdVar, zct zctVar, ene eneVar, dg10 dg10Var, s9 s9Var, hz0 hz0Var, ype ypeVar, zd8 zd8Var, aa9 aa9Var) {
        zctVar.getClass();
        eneVar.getClass();
        s9Var.getClass();
        hz0Var.getClass();
        ypeVar.getClass();
        zd8Var.getClass();
        this.b = skdVar;
        this.c = zctVar;
        this.d = eneVar;
        this.e = dg10Var;
        this.f = s9Var;
        this.g = hz0Var;
        this.h = ypeVar;
        this.i = zd8Var;
        this.j = aa9Var;
        e6x e6xVarO = al6.O(new wim(false, false, new u1o(false, false), false, false, false));
        this.k = e6xVarO;
        this.l = oo3.s(e6xVarO);
        this.n = skm.a;
        this.o = myh.b(new tck(this, (byte) 16));
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        Object value;
        Object value2;
        fhmVar.getClass();
        byte b = 3;
        Continuation continuation = null;
        if (fhmVar instanceof w53) {
            mr4 mr4Var = this.m;
            if (mr4Var != null) {
                ln1.f0(mr4Var, null, null, new sim(this, continuation, (byte) 2), 3);
                return;
            }
            return;
        }
        if (fhmVar instanceof x53) {
            mr4 mr4Var2 = this.m;
            if (mr4Var2 != null) {
                ln1.f0(mr4Var2, null, null, new sim(this, continuation, (byte) 4), 3);
                return;
            }
            return;
        }
        boolean z = fhmVar instanceof s53;
        e6x e6xVar = this.k;
        if (z) {
            do {
                value2 = e6xVar.getValue();
            } while (!e6xVar.k(value2, wim.a((wim) value2, false, false, null, false, false, false, 55)));
            this.g.b(new ays(((s53) fhmVar).b ? gh0.NotNow : gh0.ScrimClick, ko0.Navigator));
            return;
        }
        if (fhmVar instanceof v53) {
            mr4 mr4Var3 = this.m;
            if (mr4Var3 != null) {
                ln1.f0(mr4Var3, null, null, new sim(this, continuation, b), 3);
                return;
            }
            return;
        }
        if (fhmVar instanceof u53) {
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, wim.a((wim) value, false, false, null, false, false, false, 31)));
        } else if (!(fhmVar instanceof t53)) {
            if (fhmVar instanceof qkm) {
                this.n = ((qkm) fhmVar).b;
            }
        } else {
            boolean z2 = ((t53) fhmVar).b;
            ko0 ko0Var = ko0.Navigator;
            ko0Var.getClass();
            this.j.a.b(new m1o(Boolean.valueOf(z2), ko0Var, io0.Unknown));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        uim uimVar;
        e6x e6xVar;
        Object value;
        if (yk6Var instanceof uim) {
            uimVar = (uim) yk6Var;
            int i = uimVar.j;
            if ((i & Level.ALL_INT) != 0) {
                uimVar.j = i - Level.ALL_INT;
            } else {
                uimVar = new uim(this, yk6Var);
            }
        } else {
            uimVar = new uim(this, yk6Var);
        }
        Object obj = uimVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uimVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            ((Number) this.o.getValue()).longValue();
            uimVar.j = 1;
            if (this.e.b(true, uimVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        mx0 mx0Var = mx0.RemindMeLater;
        boolean zP = nh60.p(this.h.a);
        Date date = new Date();
        oud oudVar = oud.Rfc3339;
        this.i.getClass();
        bar barVar = new bar(Boolean.valueOf(zP), zd8.a(date, oudVar), mx0Var);
        hz0 hz0Var = this.g;
        hz0Var.b(barVar);
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, wim.a((wim) value, false, false, null, false, true, true, 7)));
        hz0Var.b(new ays(gh0.Cta, ko0.Navigator));
        return Unit.a;
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        this.m = mr4Var;
        Continuation continuation = null;
        byte b = 0;
        ln1.f0(mr4Var, null, null, new sim(this, continuation, b), 3);
        ln1.f0(mr4Var, null, null, new tim(this, mr4Var, continuation, b), 3);
        ln1.f0(mr4Var, null, null, new sim(this, continuation, (byte) 1), 3);
    }
}
