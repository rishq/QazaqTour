package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ky10 {
    public final io6 a;
    public j220 b;
    public final oil c = uq50.f();
    public diu d = aiu.a;
    public final oil e = uq50.f();

    public ky10(io6 io6Var) {
        this.a = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        iy10 iy10Var;
        oil oilVar;
        if (yk6Var instanceof iy10) {
            iy10Var = (iy10) yk6Var;
            int i = iy10Var.k;
            if ((i & Level.ALL_INT) != 0) {
                iy10Var.k = i - Level.ALL_INT;
            } else {
                iy10Var = new iy10(this, yk6Var);
            }
        } else {
            iy10Var = new iy10(this, yk6Var);
        }
        Object obj = iy10Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = iy10Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.e;
            iy10Var.h = oilVar2;
            iy10Var.k = 1;
            if (oilVar2.a(iy10Var) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = iy10Var.h;
            hzg.W(obj);
        }
        try {
            return this.d;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(diu diuVar, yk6 yk6Var) {
        jy10 jy10Var;
        oil oilVar;
        if (yk6Var instanceof jy10) {
            jy10Var = (jy10) yk6Var;
            int i = jy10Var.l;
            if ((i & Level.ALL_INT) != 0) {
                jy10Var.l = i - Level.ALL_INT;
            } else {
                jy10Var = new jy10(this, yk6Var);
            }
        } else {
            jy10Var = new jy10(this, yk6Var);
        }
        Object obj = jy10Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jy10Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            jy10Var.h = diuVar;
            oilVar = this.e;
            jy10Var.i = oilVar;
            jy10Var.l = 1;
            if (oilVar.a(jy10Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oil oilVar2 = jy10Var.i;
            diu diuVar2 = jy10Var.h;
            hzg.W(obj);
            oilVar = oilVar2;
            diuVar = diuVar2;
        }
        try {
            this.d = diuVar;
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }
}
