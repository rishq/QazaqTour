package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jkz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ qkz j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jkz(byte b, qkz qkzVar, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = qkzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        qkz qkzVar = this.j;
        switch (b) {
            case 0:
                return new jkz((byte) 0, qkzVar, continuation);
            default:
                return new jkz((byte) 1, qkzVar, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((jkz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        gy20 gy20Var;
        byte b = this.h;
        qkz qkzVar = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    akz akzVar = qkzVar.c;
                    qlo qloVar = qlo.SurfaceTypeOverlay;
                    this.i = true;
                    if (akzVar.a(qloVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                p8b p8bVar = qkzVar.j;
                long j = qkzVar.l;
                yv0 yv0Var = yv0.SurfaceType;
                aw0 aw0Var = aw0.SurfaceTypeShowAsMapTapped;
                p8bVar.getClass();
                yv0Var.getClass();
                aw0Var.getClass();
                p8bVar.a.b(new rlz(String.valueOf(j), aw0Var, yv0Var));
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((fko) qkzVar.k).a.l(qkzVar.B6(((Number) qkzVar.o.getValue()).intValue(), (Long) qkzVar.m.getValue()));
                    pyi pyiVar = (pyi) qkzVar.p.b.getValue();
                    cy20 cy20Var = (pyiVar == null || (gy20Var = (gy20) pyiVar.b()) == null) ? null : gy20Var.a.c;
                    int i = cy20Var == null ? -1 : bkz.a[cy20Var.ordinal()];
                    qlo qloVar2 = (i == 1 || i == 2 || i == 3 || i == 4) ? qlo.SnowDepthOverlay : qlo.GroundConditionsOverlay;
                    p8b p8bVar2 = qkzVar.j;
                    long j2 = qkzVar.l;
                    yv0 yv0Var2 = yv0.Conditions;
                    aw0 aw0Var2 = aw0.TerrainTrailConditionsTapped;
                    p8bVar2.getClass();
                    yv0Var2.getClass();
                    aw0Var2.getClass();
                    p8bVar2.a.b(new rlz(String.valueOf(j2), aw0Var2, yv0Var2));
                    p8bVar2.d(qkzVar.l, mjz.CtaTapped, qloVar2, uv0.GroundConditions, ((dp5) qkzVar.q.b.getValue()).b instanceof un5);
                    g830 g830Var = qkzVar.i;
                    mee meeVar = mee.b;
                    f4k f4kVar = new f4k(qkzVar, qloVar2, (Continuation) null, (byte) 18);
                    nkz nkzVar = new nkz((byte) 0, qkzVar, null);
                    sey seyVar = new sey((Object) qkzVar, (Object) qloVar2, continuation, (byte) 14);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.g(g830Var, meeVar, f4kVar, nkzVar, seyVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
