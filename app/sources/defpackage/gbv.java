package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gbv extends df1 {
    public static final we1 u = new we1(0.0f);
    public static final we1 v = new we1(1.0f);
    public final uhl d;
    public final uhl e;
    public Object f;
    public pp00 g;
    public long h;
    public final lju i;
    public vqw j;
    public final fqw k;
    public d74 l;
    public final oil m;
    public final lil n;
    public long o;
    public final ygl p;
    public zav q;
    public final yav r;
    public float s;
    public final yav t;

    /* JADX WARN: Type inference failed for: r3v7, types: [yav] */
    /* JADX WARN: Type inference failed for: r3v8, types: [yav] */
    public gbv(Object obj) {
        super((byte) 6);
        vlf vlfVar = vlf.t;
        this.d = b.d(obj, vlfVar);
        this.e = b.d(obj, vlfVar);
        this.f = obj;
        this.i = new lju(this, (byte) 18);
        this.k = b.a(0.0f);
        this.m = uq50.f();
        this.n = new lil();
        this.o = Long.MIN_VALUE;
        this.p = new ygl();
        final byte b = 0;
        this.r = new Function1(this) { // from class: yav
            public final /* synthetic */ gbv c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                byte b2 = b;
                gbv gbvVar = this.c;
                Long l = (Long) obj2;
                switch (b2) {
                    case 0:
                        gbvVar.o = l.longValue();
                        break;
                    default:
                        long jLongValue = l.longValue();
                        long j = jLongValue - gbvVar.o;
                        gbvVar.o = jLongValue;
                        long jC = gmk.c(j / ((double) gbvVar.s));
                        ygl yglVar = gbvVar.p;
                        if (yglVar.k()) {
                            Object[] objArr = yglVar.a;
                            int i = yglVar.b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                zav zavVar = (zav) objArr[i3];
                                gbv.u0(zavVar, jC);
                                zavVar.c = true;
                            }
                            pp00 pp00Var = gbvVar.g;
                            if (pp00Var != null) {
                                pp00Var.q();
                            }
                            int i4 = yglVar.b;
                            Object[] objArr2 = yglVar.a;
                            IntRange intRangeL = ixr.l(0, i4);
                            int i5 = intRangeL.b;
                            int i6 = intRangeL.c;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((zav) objArr2[i5]).c) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            t52.l(i4 - i2, i4, null, objArr2);
                            yglVar.b -= i2;
                        }
                        zav zavVar2 = gbvVar.q;
                        if (zavVar2 != null) {
                            zavVar2.g = gbvVar.h;
                            gbv.u0(zavVar2, jC);
                            gbvVar.y0(zavVar2.d);
                            if (zavVar2.d == 1.0f) {
                                gbvVar.q = null;
                            }
                            gbvVar.x0();
                        }
                        break;
                }
                return Unit.a;
            }
        };
        final byte b2 = 1;
        this.t = new Function1(this) { // from class: yav
            public final /* synthetic */ gbv c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                byte b3 = b2;
                gbv gbvVar = this.c;
                Long l = (Long) obj2;
                switch (b3) {
                    case 0:
                        gbvVar.o = l.longValue();
                        break;
                    default:
                        long jLongValue = l.longValue();
                        long j = jLongValue - gbvVar.o;
                        gbvVar.o = jLongValue;
                        long jC = gmk.c(j / ((double) gbvVar.s));
                        ygl yglVar = gbvVar.p;
                        if (yglVar.k()) {
                            Object[] objArr = yglVar.a;
                            int i = yglVar.b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                zav zavVar = (zav) objArr[i3];
                                gbv.u0(zavVar, jC);
                                zavVar.c = true;
                            }
                            pp00 pp00Var = gbvVar.g;
                            if (pp00Var != null) {
                                pp00Var.q();
                            }
                            int i4 = yglVar.b;
                            Object[] objArr2 = yglVar.a;
                            IntRange intRangeL = ixr.l(0, i4);
                            int i5 = intRangeL.b;
                            int i6 = intRangeL.c;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((zav) objArr2[i5]).c) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            t52.l(i4 - i2, i4, null, objArr2);
                            yglVar.b -= i2;
                        }
                        zav zavVar2 = gbvVar.q;
                        if (zavVar2 != null) {
                            zavVar2.g = gbvVar.h;
                            gbv.u0(zavVar2, jC);
                            gbvVar.y0(zavVar2.d);
                            if (zavVar2.d == 1.0f) {
                                gbvVar.q = null;
                            }
                            gbvVar.x0();
                        }
                        break;
                }
                return Unit.a;
            }
        };
    }

    public static Object q0(gbv gbvVar, Object obj, lwx lwxVar) {
        pp00 pp00Var = gbvVar.g;
        if (pp00Var == null) {
            return Unit.a;
        }
        Object objA = lil.a(gbvVar.n, new abv(pp00Var, gbvVar, obj, (Continuation) null), lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    public static void u0(zav zavVar, long j) {
        long j2 = zavVar.a + j;
        zavVar.a = j2;
        long j3 = zavVar.h;
        if (j2 >= j3) {
            zavVar.d = 1.0f;
            return;
        }
        zd20 zd20Var = zavVar.b;
        we1 we1Var = zavVar.e;
        if (zd20Var == null) {
            float f = j2 / j3;
            zavVar.d = (f * 1.0f) + ((1.0f - f) * we1Var.a(0));
            return;
        }
        we1 we1Var2 = zavVar.f;
        if (we1Var2 == null) {
            we1Var2 = u;
        }
        zavVar.d = ixr.c(((we1) zd20Var.u(j2, we1Var, v, we1Var2)).a(0), 0.0f, 1.0f);
    }

    public final Object A0(Object obj, lwx lwxVar) {
        pp00 pp00Var = this.g;
        if (pp00Var == null) {
            return Unit.a;
        }
        if (Intrinsics.f(((nqw) this.e).getValue(), obj) && Intrinsics.f(((nqw) this.d).getValue(), obj)) {
            return Unit.a;
        }
        Object objA = lil.a(this.n, new abv(this, obj, pp00Var, (Continuation) null), lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B0(yk6 yk6Var) {
        ebv ebvVar;
        Object value;
        Object obj;
        if (yk6Var instanceof ebv) {
            ebvVar = (ebv) yk6Var;
            int i = ebvVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ebvVar.k = i - Level.ALL_INT;
            } else {
                ebvVar = new ebv(this, yk6Var);
            }
        } else {
            ebvVar = new ebv(this, yk6Var);
        }
        Object obj2 = ebvVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ebvVar.k;
        oil oilVar = this.m;
        if (i2 == 0) {
            hzg.W(obj2);
            value = ((nqw) this.d).getValue();
            ebvVar.h = value;
            ebvVar.k = 1;
            if (oilVar.a(ebvVar) != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            Object obj3 = ebvVar.h;
            hzg.W(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = ebvVar.h;
            hzg.W(obj2);
        }
        if (Intrinsics.f(obj2, obj)) {
            return Unit.a;
        }
        this.o = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        ebvVar.h = value;
        ebvVar.k = 2;
        d74 d74Var = new d74(1, ozg.b(ebvVar));
        d74Var.q();
        this.l = d74Var;
        oilVar.c(null);
        Object objO = d74Var.o();
        if (objO != vo6Var) {
            obj = value;
            obj2 = objO;
            if (Intrinsics.f(obj2, obj)) {
                return Unit.a;
            }
            this.o = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0086, please report this as an issue */
    public final Object C0(yk6 yk6Var) {
        fbv fbvVar;
        Object value;
        Object obj;
        if (yk6Var instanceof fbv) {
            fbvVar = (fbv) yk6Var;
            int i = fbvVar.k;
            if ((i & Level.ALL_INT) != 0) {
                fbvVar.k = i - Level.ALL_INT;
            } else {
                fbvVar = new fbv(this, yk6Var);
            }
        } else {
            fbvVar = new fbv(this, yk6Var);
        }
        Object obj2 = fbvVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fbvVar.k;
        oil oilVar = this.m;
        if (i2 == 0) {
            hzg.W(obj2);
            value = ((nqw) this.d).getValue();
            fbvVar.h = value;
            fbvVar.k = 1;
            if (oilVar.a(fbvVar) != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            Object obj3 = fbvVar.h;
            hzg.W(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = fbvVar.h;
            hzg.W(obj2);
        }
        if (!Intrinsics.f(obj2, obj)) {
            this.o = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return Unit.a;
        if (!Intrinsics.f(value, this.f)) {
            fbvVar.h = value;
            fbvVar.k = 2;
            d74 d74Var = new d74(1, ozg.b(fbvVar));
            d74Var.q();
            this.l = d74Var;
            oilVar.c(null);
            Object objO = d74Var.o();
            if (objO != vo6Var) {
                obj = value;
                obj2 = objO;
                if (!Intrinsics.f(obj2, obj)) {
                    this.o = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return vo6Var;
        }
        oilVar.c(null);
        return Unit.a;
    }

    @Override // defpackage.df1
    public final Object j0() {
        return ((nqw) this.e).getValue();
    }

    @Override // defpackage.df1
    public final Object k0() {
        return ((nqw) this.d).getValue();
    }

    @Override // defpackage.df1
    public final void l0(Object obj) {
        ((nqw) this.e).setValue(obj);
    }

    @Override // defpackage.df1
    public final void m0(pp00 pp00Var) {
        pp00 pp00Var2 = this.g;
        if (pp00Var2 != null && pp00Var != pp00Var2) {
            hyq.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.g + ", new instance: " + pp00Var);
        }
        this.g = pp00Var;
    }

    @Override // defpackage.df1
    public final void n0() {
        this.g = null;
        vqw vqwVar = this.j;
        if (vqwVar != null) {
            vqwVar.b(this);
        }
    }

    public final Object p0(yk6 yk6Var) {
        float fS = cn3.S(yk6Var.getContext());
        if (fS <= 0.0f) {
            r0();
            return Unit.a;
        }
        this.s = fS;
        Object objJ = isg.F(yk6Var.getContext()).j(this.t, yk6Var);
        return objJ == vo6.COROUTINE_SUSPENDED ? objJ : Unit.a;
    }

    public final void r0() {
        pp00 pp00Var = this.g;
        if (pp00Var != null) {
            pp00Var.c();
        }
        this.p.d();
        if (this.q != null) {
            this.q = null;
            y0(1.0f);
            x0();
        }
    }

    public final float s0() {
        return this.k.g();
    }

    public final void t0() {
        pp00 pp00Var = this.g;
        if (pp00Var == null) {
            return;
        }
        zav zavVar = this.q;
        if (zavVar == null) {
            if (this.h <= 0 || s0() == 1.0f || Intrinsics.f(((nqw) this.e).getValue(), ((nqw) this.d).getValue())) {
                zavVar = null;
            } else {
                zavVar = new zav();
                zavVar.d = s0();
                long j = this.h;
                zavVar.g = j;
                zavVar.h = gmk.c((1.0d - ((double) s0())) * j);
                zavVar.e.e(0, s0());
            }
        }
        if (zavVar != null) {
            zavVar.g = this.h;
            this.p.a(zavVar);
            pp00Var.o(zavVar);
        }
        this.q = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v0(yk6 yk6Var) {
        bbv bbvVar;
        if (yk6Var instanceof bbv) {
            bbvVar = (bbv) yk6Var;
            int i = bbvVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bbvVar.j = i - Level.ALL_INT;
            } else {
                bbvVar = new bbv(this, yk6Var);
            }
        } else {
            bbvVar = new bbv(this, yk6Var);
        }
        Object obj = bbvVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = bbvVar.j;
        ygl yglVar = this.p;
        if (i2 == 0) {
            hzg.W(obj);
            if (yglVar.j() && this.q == null) {
                return Unit.a;
            }
            if (cn3.S(bbvVar.getContext()) == 0.0f) {
                r0();
                this.o = Long.MIN_VALUE;
                return Unit.a;
            }
            if (this.o == Long.MIN_VALUE) {
                bbvVar.j = 1;
                if (isg.F(bbvVar.getContext()).j(this.r, bbvVar) != obj2) {
                }
            }
            return obj2;
        }
        if (i2 != 1 && i2 != 2) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        do {
            if (!yglVar.k() && this.q == null) {
                this.o = Long.MIN_VALUE;
                return Unit.a;
            }
            bbvVar.j = 2;
        } while (p0(bbvVar) != obj2);
        return obj2;
    }

    public final Object w0(float f, Object obj, lwx lwxVar) {
        if (0.0f > f || f > 1.0f) {
            hyq.a("Expecting fraction between 0 and 1. Got " + f);
        }
        pp00 pp00Var = this.g;
        if (pp00Var == null) {
            return Unit.a;
        }
        Object objA = lil.a(this.n, new dbv(obj, ((nqw) this.d).getValue(), this, pp00Var, f, null), lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    public final void x0() {
        pp00 pp00Var = this.g;
        if (pp00Var == null) {
            return;
        }
        pp00Var.n(gmk.c(((double) s0()) * pp00Var.g()));
    }

    public final void y0(float f) {
        this.k.h(f);
    }

    public final void z0(vqw vqwVar) {
        o6s o6sVar;
        if (Intrinsics.f(this.j, vqwVar)) {
            return;
        }
        vqw vqwVar2 = this.j;
        if (vqwVar2 != null) {
            vqwVar2.b(this);
        }
        vqw vqwVar3 = this.j;
        if (vqwVar3 != null && (o6sVar = vqwVar3.h) != null) {
            o6sVar.d();
        }
        this.j = vqwVar;
        if (vqwVar != null) {
            vqwVar.e();
        }
        vqw vqwVar4 = this.j;
        if (vqwVar4 != null) {
            vqwVar4.d(this, hzg.g, this.i);
        }
    }
}
