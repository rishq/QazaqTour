package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eb9 implements hhm, uo6 {
    public final vu b;
    public final s0o c;
    public final e6x d;
    public final g1s e;
    public final m4w f;
    public final e1s g;
    public final m4w h;

    public eb9(vu vuVar, s0o s0oVar) {
        s0oVar.getClass();
        this.b = vuVar;
        this.c = s0oVar;
        e6x e6xVarO = al6.O(new ab9(new bb9(false, false)));
        this.d = e6xVarO;
        this.e = oo3.s(e6xVarO);
        im3 im3Var = im3.DROP_OLDEST;
        m4w m4wVarC = cn1.c(0, 1, im3Var, 1);
        this.f = m4wVarC;
        this.g = oo3.r(m4wVarC);
        this.h = cn1.c(0, 1, im3Var, 1);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        Object value;
        Object value2;
        Object value3;
        fhmVar.getClass();
        if (fhmVar instanceof za9) {
            za9 za9Var = (za9) fhmVar;
            boolean zEquals = za9Var.equals(ya9.b);
            e6x e6xVar = this.d;
            if (zEquals) {
                do {
                    value3 = e6xVar.getValue();
                } while (!e6xVar.k(value3, ab9.a((ab9) value3, null, false, true, 0L, 0L, 27)));
                return;
            }
            if (za9Var.equals(ta9.b)) {
                do {
                    value2 = e6xVar.getValue();
                } while (!e6xVar.k(value2, ab9.a((ab9) value2, null, false, false, 0L, 0L, 27)));
            } else if (za9Var.equals(sa9.b)) {
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, ab9.a((ab9) value, null, false, false, 0L, 0L, 27)));
                this.h.a(Unit.a);
            } else if (za9Var.equals(wa9.b) || za9Var.equals(xa9.b)) {
                this.f.a(Unit.a);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Continuation continuation) {
        db9 db9Var;
        boolean z;
        e6x e6xVar;
        Object value;
        if (continuation instanceof db9) {
            db9Var = (db9) continuation;
            int i = db9Var.k;
            if ((i & Level.ALL_INT) != 0) {
                db9Var.k = i - Level.ALL_INT;
            } else {
                db9Var = new db9(this, continuation);
            }
        } else {
            db9Var = new db9(this, continuation);
        }
        Object obj = db9Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = db9Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            boolean zIsConnected = this.c.isConnected();
            db9Var.h = zIsConnected;
            db9Var.k = 1;
            Object objD = vu.d(this.b, 3000L, db9Var);
            if (objD == vo6Var) {
                return vo6Var;
            }
            z = zIsConnected;
            obj = objD;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = db9Var.h;
            hzg.W(obj);
            z = z2;
        }
        bb9 bb9Var = (bb9) obj;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ab9.a((ab9) value, bb9Var, z, false, 0L, 0L, 28)));
        return Unit.a;
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, null, null, new jn5((Object) this, (Continuation) null, (byte) 10), 3);
    }
}
