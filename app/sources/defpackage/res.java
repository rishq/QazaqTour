package defpackage;

import com.qazaqtour.qazaqtour.track.util.MapTrackUtil;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class res extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ dfs j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ res(dfs dfsVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = dfsVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        dfs dfsVar = this.j;
        switch (b) {
            case 0:
                return new res(dfsVar, continuation, (byte) 0);
            case 1:
                return new res(dfsVar, continuation, (byte) 1);
            case 2:
                return new res(dfsVar, continuation, (byte) 2);
            case 3:
                return new res(dfsVar, continuation, (byte) 3);
            case 4:
                return new res(dfsVar, continuation, (byte) 4);
            case 5:
                return new res(dfsVar, continuation, (byte) 5);
            case 6:
                return new res(dfsVar, continuation, (byte) 6);
            default:
                return new res(dfsVar, continuation, (byte) 7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((res) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01a1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v27 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ul0 ul0Var;
        Object objX;
        Object objM;
        Object objM2;
        byte b = this.h;
        dfs dfsVar = this.j;
        String str = 0;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    oh4 oh4VarC = ued.c(new ycn(dfsVar.H, (byte) 19), new k1g((Continuation) str, (Object) dfsVar, (byte) 23));
                    sno snoVar = new sno(dfsVar, str, (byte) 11);
                    this.i = true;
                    if (uq50.r(oh4VarC, snoVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    b40 b40Var = ((ecs) dfsVar.y.b.getValue()).c;
                    if (b40Var == null) {
                        return Unit.a;
                    }
                    io6 io6Var = dfsVar.f;
                    riq riqVar = new riq((Object) dfsVar, (Object) b40Var, (Continuation) str, (byte) 16);
                    this.i = true;
                    if (ln1.K0(io6Var, riqVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ln1.f0(a930.G(dfsVar), null, null, new res(dfsVar, str, (byte) 5), 3);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    m4w m4wVar = dfsVar.z;
                    this.i = true;
                    if (m4wVar.emit(dds.a, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ecs ecsVar = (ecs) dfsVar.y.b.getValue();
                    y.g("RecordingDetailViewModel", "handleScreenshotDetected: ownedByCurrentUser=" + ecsVar.i);
                    hz0 hz0Var = dfsVar.g;
                    boolean z5 = ecsVar.i;
                    if (z5) {
                        ul0Var = ul0.ActivityScreenFirstParty;
                    } else {
                        if (z5) {
                            k530.a();
                            return null;
                        }
                        ul0Var = ul0.ActivityScreenThirdParty;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z5);
                    Long l = ecsVar.g;
                    hz0Var.b(new w4l(ul0Var, boolValueOf, l != null ? String.valueOf(l.longValue()) : 0, 1));
                    if (ecsVar.C) {
                        m4w m4wVar2 = dfsVar.z;
                        cds cdsVar = new cds(jyk.ActivityDetailsShare);
                        this.i = true;
                        if (m4wVar2.emit(cdsVar, this) == vo6Var4) {
                            return vo6Var4;
                        }
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    o84 o84Var = dfsVar.u;
                    this.i = true;
                    rn rnVarB = ((kds) ((e6x) o84Var.n).getValue()).b();
                    o84Var.g();
                    if (rnVarB != null) {
                        ((ids) o84Var.k).a.b(new gh20(jds.a));
                        objX = o84Var.x(rnVarB, this);
                        if (objX != vo6.COROUTINE_SUSPENDED) {
                            objX = Unit.a;
                        }
                    } else {
                        objX = Unit.a;
                    }
                    if (objX == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    dfsVar.p.s(p2y.RecordingDeleted);
                    ln1.f0(a930.G(dfsVar), null, null, new res(dfsVar, str, (byte) 6), 3);
                    m4w m4wVar3 = dfsVar.z;
                    this.i = true;
                    if (m4wVar3.emit(zcs.a, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    w8b w8bVar = new w8b(new ycn(dfsVar.y, (byte) 21), (byte) 3);
                    this.i = true;
                    objM = cn3.M(w8bVar, this);
                    if (objM == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM = obj;
                }
                b40 b40Var2 = (b40) objM;
                abz firstTrackInMap = MapTrackUtil.INSTANCE.getFirstTrackInMap(b40Var2);
                kci lineTimedGeoStats = firstTrackInMap != null ? firstTrackInMap.getLineTimedGeoStats() : null;
                dfsVar.g.b(new efs(lineTimedGeoStats != null ? lineTimedGeoStats.getSpeedAverage() : 0.0d, lineTimedGeoStats != null ? (long) lineTimedGeoStats.getDistanceTotal() : 0L, String.valueOf(b40Var2.getRemoteId()), lineTimedGeoStats != null ? lineTimedGeoStats.getSpeedMax() : 0.0d, lineTimedGeoStats != null ? lineTimedGeoStats.getTimeMoving() : 0L, lineTimedGeoStats != null ? lineTimedGeoStats.getTimeTotal() : 0L, new Long(b40Var2.getTrailId())));
                return Unit.a;
            default:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    w8b w8bVar2 = new w8b(new ycn(dfsVar.y, (byte) 22), (byte) 3);
                    this.i = true;
                    objM2 = cn3.M(w8bVar2, this);
                    if (objM2 == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM2 = obj;
                }
                b40 b40Var3 = (b40) objM2;
                abz firstTrackInMap2 = MapTrackUtil.INSTANCE.getFirstTrackInMap(b40Var3);
                kci lineTimedGeoStats2 = firstTrackInMap2 != null ? firstTrackInMap2.getLineTimedGeoStats() : null;
                dfsVar.g.b(new ffs(lineTimedGeoStats2 != null ? lineTimedGeoStats2.getSpeedAverage() : 0.0d, lineTimedGeoStats2 != null ? (long) lineTimedGeoStats2.getDistanceTotal() : 0L, String.valueOf(b40Var3.getRemoteId()), lineTimedGeoStats2 != null ? lineTimedGeoStats2.getSpeedMax() : 0.0d, lineTimedGeoStats2 != null ? lineTimedGeoStats2.getTimeMoving() : 0L, lineTimedGeoStats2 != null ? lineTimedGeoStats2.getTimeTotal() : 0L, new Long(b40Var3.getTrailId())));
                return Unit.a;
        }
    }
}
