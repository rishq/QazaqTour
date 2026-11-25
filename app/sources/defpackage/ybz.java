package defpackage;

import com.qazaqtour.qazaqtour.track.util.MapSmootherWorker;
import com.qazaqtour.qazaqtour.track.util.MapTrackUtil;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ybz extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ pcz j;
    public final /* synthetic */ b9m k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ybz(pcz pczVar, b9m b9mVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = pczVar;
        this.k = b9mVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b9m b9mVar = this.k;
        pcz pczVar = this.j;
        switch (b) {
            case 0:
                return new ybz(pczVar, b9mVar, continuation, (byte) 0);
            case 1:
                return new ybz(pczVar, b9mVar, continuation, (byte) 1);
            case 2:
                return new ybz(pczVar, b9mVar, continuation, (byte) 2);
            case 3:
                return new ybz(pczVar, b9mVar, continuation, (byte) 3);
            default:
                return new ybz(pczVar, b9mVar, continuation, (byte) 4);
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
        }
        return ((ybz) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long jQ;
        long j;
        List<lbz> trackPointLocationList;
        kci lineTimedGeoStats;
        byte b = this.h;
        byte b2 = 2;
        b9m b9mVar = this.k;
        pcz pczVar = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                long jQ2 = 0;
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    pczVar.q.a();
                    if (b9mVar != b9m.NavigatorScreen) {
                        abz firstTrackInMap = MapTrackUtil.INSTANCE.getFirstTrackInMap(pczVar.Q);
                        kci lineTimedGeoStats2 = firstTrackInMap != null ? firstTrackInMap.getLineTimedGeoStats() : null;
                        tcz tczVar = pczVar.x;
                        b40 b40Var = pczVar.Q;
                        Long lValueOf = b40Var != null ? Long.valueOf(b40Var.getRemoteId()) : null;
                        sdz sdzVarY = lineTimedGeoStats2 != null ? z7j.Y(lineTimedGeoStats2) : null;
                        b9mVar.getClass();
                        hz0 hz0Var = tczVar.a;
                        long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
                        long distanceTotal = sdzVarY != null ? (long) sdzVarY.getDistanceTotal() : 0L;
                        if (sdzVarY != null) {
                            long timeTotal = sdzVarY.getTimeTotal();
                            vu9 vu9Var = wu9.c;
                            jQ = wu9.q(timeTotal, cv9.SECONDS);
                        } else {
                            jQ = 0;
                        }
                        if (sdzVarY != null) {
                            long timeMoving = sdzVarY.getTimeMoving();
                            vu9 vu9Var2 = wu9.c;
                            jQ2 = wu9.q(timeMoving, cv9.SECONDS);
                        }
                        hz0Var.b(new qjm(sdzVarY != null ? sdzVarY.getSpeedAverage() : 0.0d, distanceTotal, Long.valueOf(jLongValue), sdzVarY != null ? sdzVarY.getSpeedMax() : 0.0d, jQ2, s7j.R(b9mVar), jQ));
                    }
                    Continuation continuation2 = null;
                    tfj.b(pczVar.t, "TrackRecorder", "Command - discardRecording", null, 12);
                    if (pczVar.W.isActivelyRecording()) {
                        this.i = true;
                        Object objK0 = ln1.K0(pczVar.y, new ybz(pczVar, b9mVar, continuation2, b2), this);
                        if (objK0 != obj2) {
                            objK0 = Unit.a;
                        }
                        if (objK0 == obj2) {
                            return obj2;
                        }
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                b40 b40Var2 = pczVar.Q;
                if (b40Var2 != null) {
                    ((v78) pczVar.c).h(b40Var2.getLocalId());
                }
                pczVar.C.e();
                ln1.f0(pczVar.k, null, null, new wbz(pczVar, null, b3), 3);
                return Unit.a;
            case 1:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Object objK1 = ln1.K0(pczVar.y, new ybz(pczVar, b9mVar, null, (byte) 0), this);
                    if (objK1 != obj3) {
                        objK1 = Unit.a;
                    }
                    if (objK1 == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                tfj tfjVar = pczVar.t;
                tcz tczVar2 = pczVar.x;
                MapSmootherWorker mapSmootherWorker = pczVar.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    abz abzVar = pczVar.R;
                    if (abzVar != null) {
                        mapSmootherWorker.updateTrackWithSystemTime(abzVar, System.currentTimeMillis());
                    }
                    lci lciVar = pczVar.S;
                    kci lineTimedGeoStats3 = lciVar != null ? lciVar.getLineTimedGeoStats() : null;
                    abz abzVar2 = pczVar.R;
                    kci lineTimedGeoStats4 = abzVar2 != null ? abzVar2.getLineTimedGeoStats() : null;
                    xdz xdzVar = pczVar.c;
                    j = 0;
                    b40 b40Var3 = pczVar.Q;
                    v78 v78Var = (v78) xdzVar;
                    v78Var.getClass();
                    v78Var.r.J(c88.n(lineTimedGeoStats3, b40Var3));
                    v78Var.r.J(c88.n(lineTimedGeoStats4, pczVar.Q));
                    if (b9mVar != b9m.NavigatorScreen) {
                        b9mVar.getClass();
                        tczVar2.a.b(new bjm(s7j.R(b9mVar)));
                    }
                    tfj.b(tfjVar, "TrackRecorder", "Command - pauseRecorder", null, 12);
                    ((m0) ((c0) pczVar.j.get())).a();
                    euw euwVar = pczVar.w;
                    this.i = true;
                    if (euwVar.b(this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    j = 0;
                }
                if (!pczVar.W.isActivelyRecording()) {
                    return Unit.a;
                }
                if (pczVar.M > j) {
                    pczVar.L = (System.currentTimeMillis() - pczVar.M) + pczVar.L;
                }
                long size = j;
                pczVar.M = size;
                pczVar.K = System.currentTimeMillis();
                s93 s93Var = pczVar.T;
                long j2 = s93Var != null ? (long) s93Var.a : size;
                Long lF = pczVar.f();
                long jLongValue2 = lF != null ? lF.longValue() : size;
                lci lciVar2 = pczVar.S;
                long timeTotal2 = (lciVar2 == null || (lineTimedGeoStats = lciVar2.getLineTimedGeoStats()) == null) ? size : lineTimedGeoStats.getTimeTotal();
                lci lciVar3 = pczVar.S;
                if (lciVar3 != null && (trackPointLocationList = lciVar3.getTrackPointLocationList()) != null) {
                    size = trackPointLocationList.size();
                }
                boolean zA = pczVar.e.a();
                boolean zC = pczVar.B.c();
                double d = timeTotal2;
                tczVar2.c.a().l("TrackRecorderAnalyticsLogger", "Navigator_Segment_Ended", sjk.f(new Pair("total_points", Long.valueOf(size)), new Pair("total_time", Long.valueOf(timeTotal2)), new Pair("average_points_per_hour", Double.valueOf(d > 3600.0d ? size / (d / 3600.0d) : size))), luv.b(pfj.a));
                tczVar2.a.b(new fnm(jLongValue2, j2, zC, Boolean.valueOf(zA), timeTotal2));
                y1x y1xVar = pczVar.N;
                if (y1xVar != null) {
                    y1xVar.a(null);
                    Unit unit = Unit.a;
                }
                tfj.b(tfjVar, "TrackRecorder", "recordingLocationObservable unsubscribed", null, 12);
                pczVar.N = null;
                wnh wnhVar = pczVar.V;
                if (wnhVar != null) {
                    zjx.cancel(wnhVar);
                }
                pczVar.V = null;
                mapSmootherWorker.endSession();
                pczVar.D(eez.PAUSED);
                pczVar.d.g(pczVar.W.ordinal());
                pczVar.B();
                pczVar.d();
                y1x y1xVar2 = pczVar.m0;
                if (y1xVar2 != null) {
                    y1xVar2.a(null);
                }
                return Unit.a;
            case 3:
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    Object objK2 = ln1.K0(pczVar.y, new ybz(pczVar, b9mVar, continuation, b2), this);
                    if (objK2 != obj4) {
                        objK2 = Unit.a;
                    }
                    if (objK2 == obj4) {
                        return obj4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                Object obj5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    this.i = true;
                    Object objK3 = ln1.K0(pczVar.y, new moq(pczVar, b9mVar, continuation, (byte) 20), this);
                    if (objK3 != obj5) {
                        objK3 = Unit.a;
                    }
                    if (objK3 == obj5) {
                        return obj5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
