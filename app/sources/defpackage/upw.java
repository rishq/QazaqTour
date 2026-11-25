package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class upw implements nbd {
    public final x0i b;
    public final ch8 c;
    public final te1 d;
    public final y3e e;
    public final Function1 f;
    public final uhl g;

    public upw(x0i x0iVar, ch8 ch8Var, te1 te1Var, y3e y3eVar) {
        ch8Var.getClass();
        te1Var.getClass();
        vxr vxrVar = vpw.b;
        this.b = x0iVar;
        this.c = ch8Var;
        this.d = te1Var;
        this.e = y3eVar;
        this.f = vxrVar;
        this.g = b.d(null, vlf.t);
    }

    public final float a(float f) {
        x0i x0iVar = this.b;
        if ((f >= 0.0f || x0iVar.b()) && (f <= 0.0f || x0iVar.a())) {
            return 0.0f;
        }
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    @Override // defpackage.nbd
    public final Object b(xyu xyuVar, float f, Continuation continuation) {
        float f2;
        Object obj;
        int iD;
        int iD2;
        int i;
        int iIntValue;
        x0i x0iVar = this.b;
        e1i e1iVar = x0iVar.a;
        if (!x0iVar.b() || !x0iVar.a()) {
            return new Float(f);
        }
        float fFloatValue = ((Number) this.f.invoke(x0iVar)).floatValue();
        if (fFloatValue <= 0.0f) {
            k530.l("Distance returned by maximumFlingDistance should be greater than 0");
            return null;
        }
        y0i y0iVarE = x0iVar.e();
        if (y0iVarE == null) {
            return new Float(f);
        }
        ch8 ch8Var = this.c;
        ch8Var.getClass();
        y0i y0iVarE2 = x0iVar.e();
        if (y0iVarE2 != null) {
            t0i t0iVar = y0iVarE2.a;
            float fD = x0iVar.d();
            int i2 = t0iVar.a;
            if (fD <= 0.0f) {
                iD = i2;
                obj = null;
            } else {
                int iC = x0iVar.c(i2);
                int i3 = i2 + 1;
                int iC2 = x0iVar.c(i3);
                if (Math.abs(f) < 0.5f) {
                    if (Math.abs(iC) >= Math.abs(iC2)) {
                        i2 = i3;
                    }
                    iD2 = ixr.d(i2, 0, e1iVar.h().n - 1);
                } else {
                    float fC = ixr.c(uq50.o(ch8Var, 0.0f, f), -fFloatValue, fFloatValue);
                    if (f < 0.0f) {
                        f2 = fC + iC2;
                        if (f2 > 0.0f) {
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = fC + iC;
                        if (f2 < 0.0f) {
                            f2 = 0.0f;
                        }
                    }
                    double d = f2;
                    obj = null;
                    double d2 = fD;
                    iD = ixr.d(gmk.a((d / d2) - (((double) iC) / d2)) + i2, 0, e1iVar.h().n - 1);
                }
            }
            i = y0iVarE.a.a;
            if (f < 0.0f) {
                i++;
            }
            iIntValue = ((Number) this.e.invoke(x0iVar, new Integer(i), new Integer(iD))).intValue();
            if (iIntValue < 0 && iIntValue < e1iVar.h().n) {
                return c(xyuVar, iIntValue, f, (yk6) continuation);
            }
            k530.l("Failed requirement.");
            return obj;
        }
        iD2 = -1;
        iD = iD2;
        obj = null;
        i = y0iVarE.a.a;
        if (f < 0.0f) {
            i++;
        }
        iIntValue = ((Number) this.e.invoke(x0iVar, new Integer(i), new Integer(iD))).intValue();
        if (iIntValue < 0) {
        }
        k530.l("Failed requirement.");
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(xyu xyuVar, int i, float f, yk6 yk6Var) throws Throwable {
        ppw ppwVar;
        ppw ppwVar2;
        upw upwVar;
        xyu xyuVar2;
        int i2;
        float f2;
        upw upwVar2;
        xyu xyuVar3;
        int i3;
        float fFloatValue;
        y0i y0iVarE;
        upw upwVar3;
        if (yk6Var instanceof ppw) {
            ppwVar = (ppw) yk6Var;
            int i4 = ppwVar.n;
            if ((i4 & Level.ALL_INT) != 0) {
                ppwVar.n = i4 - Level.ALL_INT;
            } else {
                ppwVar = new ppw(this, yk6Var);
            }
        } else {
            ppwVar = new ppw(this, yk6Var);
        }
        ppw ppwVar3 = ppwVar;
        Object objD = ppwVar3.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i5 = ppwVar3.n;
        if (i5 != 0) {
            if (i5 == 1) {
                f2 = ppwVar3.k;
                i2 = ppwVar3.j;
                xyuVar2 = ppwVar3.i;
                upwVar = ppwVar3.h;
                hzg.W(objD);
                ppwVar2 = ppwVar3;
            } else {
                if (i5 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                upwVar3 = ppwVar3.h;
                hzg.W(objD);
            }
            fFloatValue = ((Number) objD).floatValue();
            upwVar2 = upwVar3;
            return new Float(upwVar2.a(fFloatValue));
        }
        hzg.W(objD);
        x0i x0iVar = this.b;
        y0i y0iVarE2 = x0iVar.e();
        if (y0iVarE2 == null) {
            return new Float(f);
        }
        int i6 = y0iVarE2.a.a;
        if (i6 == i && x0iVar.c(i6) == 0) {
            return new Float(a(f));
        }
        if (Math.abs(f) >= 0.5f) {
            float fO = uq50.o(this.c, 0.0f, f);
            if (f >= 0.0f ? fO >= x0iVar.c(i6 + 1) : fO <= x0iVar.c(i6)) {
                ppwVar3.h = this;
                ppwVar3.i = xyuVar;
                ppwVar3.j = i;
                ppwVar3.k = f;
                ppwVar3.n = 1;
                ppwVar2 = ppwVar3;
                objD = d(xyuVar, y0iVarE2, i, f, true, ppwVar2);
                if (objD != vo6Var) {
                    upwVar = this;
                    xyuVar2 = xyuVar;
                    i2 = i;
                    f2 = f;
                }
            }
            return vo6Var;
        }
        upwVar2 = this;
        xyuVar3 = xyuVar;
        i3 = i;
        fFloatValue = f;
        ppwVar2 = ppwVar3;
        f2 = fFloatValue;
        y0iVarE = upwVar2.b.e();
        if (y0iVarE == null) {
            return new Float(f2);
        }
        if (y0iVarE.a.a == i3 || upwVar2.b.c(i3) != 0) {
            ppwVar2.h = upwVar2;
            ppwVar2.i = null;
            ppwVar2.n = 2;
            objD = upwVar2.f(xyuVar3, y0iVarE, i3, fFloatValue, ppwVar2);
            if (objD != vo6Var) {
                upwVar3 = upwVar2;
                fFloatValue = ((Number) objD).floatValue();
                upwVar2 = upwVar3;
            }
            return vo6Var;
        }
        return new Float(upwVar2.a(fFloatValue));
        upwVar2 = upwVar;
        xyuVar3 = xyuVar2;
        i3 = i2;
        fFloatValue = ((Number) objD).floatValue();
        y0iVarE = upwVar2.b.e();
        if (y0iVarE == null) {
            return new Float(f2);
        }
        if (y0iVarE.a.a == i3) {
        }
        ppwVar2.h = upwVar2;
        ppwVar2.i = null;
        ppwVar2.n = 2;
        objD = upwVar2.f(xyuVar3, y0iVarE, i3, fFloatValue, ppwVar2);
        if (objD != vo6Var) {
            upwVar3 = upwVar2;
            fFloatValue = ((Number) objD).floatValue();
            upwVar2 = upwVar3;
            return new Float(upwVar2.a(fFloatValue));
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object d(xyu xyuVar, y0i y0iVar, int i, float f, boolean z, yk6 yk6Var) throws Throwable {
        qpw qpwVar;
        bls blsVar;
        upw upwVar;
        Throwable th;
        if (yk6Var instanceof qpw) {
            qpwVar = (qpw) yk6Var;
            int i2 = qpwVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                qpwVar.l = i2 - Level.ALL_INT;
            } else {
                qpwVar = new qpw(this, yk6Var);
            }
        } else {
            qpwVar = new qpw(this, yk6Var);
        }
        qpw qpwVar2 = qpwVar;
        Object obj = qpwVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = qpwVar2.l;
        if (i3 != 0) {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bls blsVar2 = qpwVar2.i;
            upw upwVar2 = qpwVar2.h;
            try {
                hzg.W(obj);
                blsVar = blsVar2;
                this = upwVar2;
                this.g(null);
                return new Float(blsVar.b);
            } catch (Throwable th2) {
                th = th2;
                upwVar = upwVar2;
                upwVar.g(null);
                throw th;
            }
        }
        hzg.W(obj);
        int i4 = y0iVar.a.a;
        if (i4 == i && this.b.c(i4) == 0) {
            return new Float(a(f));
        }
        blsVar = new bls();
        blsVar.b = f;
        bls blsVar3 = new bls();
        boolean z2 = z && Math.abs(i - y0iVar.a.a) >= 2;
        try {
            g(new Integer(i));
            ue1 ue1VarA = p45.a(28, 0.0f, f);
            ch8 ch8Var = this.c;
            rpw rpwVar = new rpw(blsVar3, xyuVar, blsVar, this, z2, i);
            qpwVar2.h = this;
            qpwVar2.i = blsVar;
            qpwVar2.l = 1;
            if (cn3.s(ue1VarA, ch8Var, false, rpwVar, qpwVar2) == vo6Var) {
                return vo6Var;
            }
            this.g(null);
            return new Float(blsVar.b);
        } catch (Throwable th3) {
            upwVar = this;
            th = th3;
            upwVar.g(null);
            throw th;
        }
    }

    public final boolean e(se1 se1Var, y0i y0iVar, int i, Function1 function1) {
        int iC;
        int i2;
        int i3;
        t0i t0iVar = y0iVar.a;
        float fFloatValue = ((Number) se1Var.b()).floatValue();
        x0i x0iVar = this.b;
        if (fFloatValue <= 0.0f || (i3 = t0iVar.a) < i) {
            iC = (fFloatValue >= 0.0f || (i2 = t0iVar.a) > i - 1) ? 0 : x0iVar.c(i2 + 1);
        } else {
            iC = x0iVar.c(i3);
        }
        if (iC == 0) {
            return false;
        }
        function1.invoke(Float.valueOf(iC));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object f(xyu xyuVar, y0i y0iVar, int i, float f, yk6 yk6Var) throws Throwable {
        spw spwVar;
        upw upwVar;
        Throwable th;
        bls blsVar;
        if (yk6Var instanceof spw) {
            spwVar = (spw) yk6Var;
            int i2 = spwVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                spwVar.l = i2 - Level.ALL_INT;
            } else {
                spwVar = new spw(this, yk6Var);
            }
        } else {
            spwVar = new spw(this, yk6Var);
        }
        spw spwVar2 = spwVar;
        Object obj = spwVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = spwVar2.l;
        if (i3 != 0) {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bls blsVar2 = spwVar2.i;
            upw upwVar2 = spwVar2.h;
            try {
                hzg.W(obj);
                blsVar = blsVar2;
                this = upwVar2;
                this.g(null);
                return new Float(blsVar.b);
            } catch (Throwable th2) {
                th = th2;
                upwVar = upwVar2;
                upwVar.g(null);
                throw th;
            }
        }
        hzg.W(obj);
        bls blsVar3 = new bls();
        int i4 = y0iVar.a.a;
        float f2 = 0.0f;
        if ((i > i4 && f > 0.0f) || (i <= i4 && f < 0.0f)) {
            f2 = f;
        }
        blsVar3.b = f2;
        bls blsVar4 = new bls();
        try {
            g(new Integer(i));
            ue1 ue1VarA = p45.a(28, blsVar4.b, blsVar3.b);
            Float f3 = new Float(this.b.c(i));
            te1 te1Var = this.d;
            tpw tpwVar = new tpw(blsVar4, xyuVar, blsVar3, this, i);
            blsVar = blsVar3;
            spwVar2.h = this;
            spwVar2.i = blsVar;
            spwVar2.l = 1;
            if (cn3.u(ue1VarA, f3, te1Var, false, tpwVar, spwVar2, 4) == vo6Var) {
                return vo6Var;
            }
            this.g(null);
            return new Float(blsVar.b);
        } catch (Throwable th3) {
            upwVar = this;
            th = th3;
            upwVar.g(null);
            throw th;
        }
    }

    public final void g(Integer num) {
        ((nqw) this.g).setValue(num);
    }
}
