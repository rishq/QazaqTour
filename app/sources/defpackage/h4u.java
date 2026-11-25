package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h4u extends lwx implements Function2 {
    public i4u h;
    public z2u i;
    public Object j;
    public quq k;
    public double l;
    public double m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ i4u p;
    public final /* synthetic */ z2u q;
    public final /* synthetic */ double r;
    public final /* synthetic */ double s;
    public final /* synthetic */ kvw t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4u(i4u i4uVar, z2u z2uVar, double d, double d2, kvw kvwVar, Continuation continuation) {
        super(2, continuation);
        this.p = i4uVar;
        this.q = z2uVar;
        this.r = d;
        this.s = d2;
        this.t = kvwVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        h4u h4uVar = new h4u(this.p, this.q, this.r, this.s, this.t, continuation);
        h4uVar.o = obj;
        return h4uVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h4u) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object fctVar;
        Object objD;
        double d;
        double d2;
        quq quqVar;
        i4u i4uVar;
        b40 b40Var;
        long j;
        i4u i4uVar2;
        quq quqVar2;
        Object objY;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.n;
        z2u z2uVar = this.q;
        i4u i4uVar3 = this.p;
        try {
            if (b == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                tqg tqgVar = new tqg(i4uVar3, z2uVar, null, (byte) 27);
                this.o = null;
                this.h = null;
                this.n = (byte) 1;
                objY = isi.Y(30000L, tqgVar, this);
                if (objY == vo6Var) {
                }
                return vo6Var;
            }
            if (b == 1) {
                hzg.W(obj);
                objY = obj;
            } else {
                if (b == 2) {
                    double d3 = this.m;
                    double d4 = this.l;
                    quq quqVar3 = this.k;
                    b40 b40Var2 = (b40) this.j;
                    z2u z2uVar2 = this.i;
                    i4u i4uVar4 = this.h;
                    hzg.W(obj);
                    d2 = d3;
                    quqVar = quqVar3;
                    z2uVar = z2uVar2;
                    d = d4;
                    i4uVar = i4uVar4;
                    b40Var = b40Var2;
                    objD = obj;
                    if (((dez) objD).getTrackRecorderStatus() == eez.OFF) {
                        j = z2uVar.a;
                        this.o = null;
                        this.h = i4uVar;
                        this.i = null;
                        this.j = quqVar;
                        this.k = null;
                        this.n = (byte) 3;
                        if (i4uVar.b(z2uVar, j, b40Var, this) != vo6Var) {
                            i4uVar2 = i4uVar;
                            quqVar2 = quqVar;
                        }
                        return vo6Var;
                    }
                    i4uVar.j.m(null, new y3u(z2uVar, b40Var, null, quqVar, new u3u(z2uVar.a, d, d2)));
                    return Unit.a;
                }
                if (b != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                quqVar2 = (quq) this.j;
                i4uVar2 = this.h;
                hzg.W(obj);
            }
            i4uVar2.j.m(null, x3u.a);
            i4uVar2.p.invoke(new g68(quqVar2, quqVar2, null));
            return Unit.a;
            fctVar = (Pair) objY;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            Pair pair = (Pair) fctVar;
            b40 b40Var3 = (b40) pair.b;
            quq quqVar4 = (quq) pair.c;
            zt9 zt9Var = i4uVar3.f;
            this.o = null;
            this.h = i4uVar3;
            this.i = z2uVar;
            this.j = b40Var3;
            this.k = quqVar4;
            double d5 = this.r;
            this.l = d5;
            double d6 = this.s;
            this.m = d6;
            this.n = (byte) 2;
            objD = zt9Var.D(this);
            if (objD != vo6Var) {
                d = d5;
                d2 = d6;
                quqVar = quqVar4;
                i4uVar = i4uVar3;
                b40Var = b40Var3;
                if (((dez) objD).getTrackRecorderStatus() == eez.OFF) {
                    j = z2uVar.a;
                    this.o = null;
                    this.h = i4uVar;
                    this.i = null;
                    this.j = quqVar;
                    this.k = null;
                    this.n = (byte) 3;
                    if (i4uVar.b(z2uVar, j, b40Var, this) != vo6Var) {
                        i4uVar2 = i4uVar;
                        quqVar2 = quqVar;
                        i4uVar2.j.m(null, x3u.a);
                        i4uVar2.p.invoke(new g68(quqVar2, quqVar2, null));
                    }
                } else {
                    i4uVar.j.m(null, new y3u(z2uVar, b40Var, null, quqVar, new u3u(z2uVar.a, d, d2)));
                }
            }
            return vo6Var;
        }
        i4uVar3.c(thB, z2uVar, this.t);
        return Unit.a;
    }
}
