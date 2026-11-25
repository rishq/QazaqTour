package defpackage;

import android.view.textclassifier.TextClassifier;
import com.qazaqtour.infra.deeplink.navtypes.ResultEntryPoint;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b85 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public long j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b85(htn htnVar, long j, File file, ResultEntryPoint resultEntryPoint, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.k = htnVar;
        this.j = j;
        this.l = file;
        this.m = resultEntryPoint;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new b85((lr10) this.k, (l85) this.l, (hr10) obj2, continuation);
            case 1:
                return new b85((usf) this.k, (ysf) this.l, this.j, (String) obj2, continuation, (byte) 1);
            case 2:
                return new b85((htn) this.k, this.j, (File) this.l, (ResultEntryPoint) obj2, continuation);
            case 3:
                b85 b85Var = new b85(this.l, obj2, this.j, continuation, (byte) 3);
                b85Var.k = obj;
                return b85Var;
            case 4:
                return new b85((b40) this.k, (dfs) this.l, this.j, (String) obj2, continuation, (byte) 4);
            case 5:
                b85 b85Var2 = new b85(this.l, obj2, this.j, continuation, (byte) 5);
                b85Var2.k = obj;
                return b85Var2;
            case 6:
                b85 b85Var3 = new b85(this.l, this.j, obj2, continuation, (byte) 6);
                b85Var3.k = obj;
                return b85Var3;
            case 7:
                return new b85(obj2, this.j, continuation, (byte) 7);
            case 8:
                b85 b85Var4 = new b85(this.l, this.j, obj2, continuation, (byte) 8);
                b85Var4.k = obj;
                return b85Var4;
            default:
                b85 b85Var5 = new b85(obj2, this.j, continuation, (byte) 9);
                b85Var5.l = obj;
                return b85Var5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((b85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((b85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((b85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((b85) create((TextClassifier) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((b85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((b85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((b85) create((szu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((b85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((b85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((b85) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01f3 -> B:78:0x01b7). Please report as a decompilation issue!!! */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long j;
        Object objA;
        Object objE;
        Object obj2;
        Iterator it;
        List<lci> lineTimedSegments;
        abz abzVar;
        List<abz> tracks;
        tbz tbzVar;
        Object fctVar;
        Object objK0;
        m020 m020Var;
        byte b = this.h;
        byte b2 = 4;
        int i = 3;
        Object obj3 = this.m;
        Continuation continuation = null;
        switch (b) {
            case 0:
                l85 l85Var = (l85) this.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    j = ((lr10) this.k).b.a;
                    e6x e6xVar = l85Var.g.b;
                    e6xVar.l(sjk.i((Map) e6xVar.getValue(), new Pair(Long.valueOf(j), Boolean.TRUE)));
                    this.j = j;
                    this.i = true;
                    objA = l85Var.f.a(j, (hr10) obj3, this);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j2 = this.j;
                    hzg.W(obj);
                    j = j2;
                    objA = obj;
                }
                if (((pr10) objA) instanceof nr10) {
                    l85Var.getClass();
                    dl20 dl20Var = l85Var.c;
                    dl20Var.getClass();
                    qxa qxaVar = dl20Var.c;
                    uoc uocVar = uoc.a;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(uocVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) uocVar, (Continuation) null, (byte) 29), 3);
                }
                e6x e6xVar2 = l85Var.g.b;
                e6xVar2.l(sjk.i((Map) e6xVar2.getValue(), new Pair(Long.valueOf(j), Boolean.FALSE)));
                return Unit.a;
            case 1:
                ysf ysfVar = (ysf) this.l;
                usf usfVar = (usf) this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    usfVar.g.m(null, ysf.a(ysfVar, true));
                    Integer num = new Integer(20);
                    this.i = true;
                    objE = usfVar.c.e(this.j, (String) obj3, num, this);
                    if (objE == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objE = ((gct) obj).b;
                }
                ect ectVar = gct.c;
                if (objE instanceof fct) {
                    obj2 = null;
                } else {
                    tsf tsfVar = (tsf) objE;
                    usfVar.i = new tsf(CollectionsKt.s0(usfVar.i.a, tsfVar.a), tsfVar.b, tsfVar.c);
                    obj2 = null;
                    usfVar.g.m(null, usfVar.B6());
                }
                if (gct.b(objE) != null) {
                    usfVar.g.m(obj2, ysf.a(ysfVar, false));
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    if (((htn) this.k).I6(this.j, (File) this.l, (ResultEntryPoint) obj3, null, this) == vo6Var3) {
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
                    TextClassifier textClassifier = (TextClassifier) this.k;
                    long j3 = this.j;
                    this.i = true;
                    if (((pfq) this.l).a((CharSequence) obj3, j3, textClassifier, this) == vo6Var4) {
                        return vo6Var4;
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
                b40 b40Var = (b40) this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    long trailId = this.j;
                    String str = (String) obj3;
                    if (b40Var.getTrailId() != 0) {
                        trailId = b40Var.getTrailId();
                    }
                    b40Var.setTrailId(trailId);
                    b40Var.setName(str);
                    b40Var.setMarkedForSync(true);
                    dfs dfsVar = (dfs) this.l;
                    io6 io6Var = dfsVar.f;
                    yz0 yz0Var = new yz0(dfsVar, b40Var, null, (byte) 22);
                    this.i = true;
                    if (ln1.K0(io6Var, yz0Var, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                to6 to6Var = (to6) this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (z6) {
                    if (z6) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                List list = (List) this.l;
                k4t k4tVar = (k4t) obj3;
                long j4 = this.j;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    long j5 = j4;
                    arrayList.add(ln1.i(to6Var, null, new ji1((Object) k4tVar, it2.next(), j5, (Continuation) null, (byte) 22), 3));
                    j4 = j5;
                }
                this.k = null;
                this.i = true;
                Object objB = gn1.B(arrayList, this);
                return objB == vo6Var6 ? vo6Var6 : objB;
            case 6:
                uzu uzuVar = (uzu) this.l;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    szu szuVar = (szu) this.k;
                    float fG = uzuVar.g(this.j);
                    zmu zmuVar = new zmu(b2, (bls) obj3, uzuVar, szuVar);
                    this.i = true;
                    if (cn3.r(0.0f, fG, null, zmuVar, this, 12) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                long j6 = this.j;
                pcz pczVar = (pcz) obj3;
                xdz xdzVar = pczVar.c;
                tfj tfjVar = pczVar.t;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    b40 b40VarS = ((v78) xdzVar).s(j6, true);
                    pczVar.Q = b40VarS;
                    abz abzVar2 = (b40VarS == null || (tracks = b40VarS.getTracks()) == null) ? null : (abz) CollectionsKt.firstOrNull(tracks);
                    pczVar.R = abzVar2;
                    if (pczVar.Q == null) {
                        tfj.b(tfjVar, "TrackRecorder", d6e.i(j6, "reloadMapWithLocalId - Failed to load map:"), null, 12);
                        return Boolean.FALSE;
                    }
                    if (abzVar2 == null) {
                        tfj.h(pczVar.t, "TrackRecorder", "reloadMapWithLocalId - No matching track in map.  Map not being reused", null, null, null, 28);
                        pczVar.Q = null;
                        return Boolean.FALSE;
                    }
                    List<lci> lineTimedSegments2 = abzVar2.getLineTimedSegments();
                    if (lineTimedSegments2 == null) {
                        lineTimedSegments2 = y9a.b;
                    }
                    for (lci lciVar : lineTimedSegments2) {
                        if (lciVar.getTrackPointLocationList().isEmpty() && (abzVar = pczVar.R) != null) {
                            lciVar.setTrackPointLocationList(((v78) xdzVar).getTrackPointLocationsByTrackAndSegmentIds(abzVar.getLocalId(), lciVar.getLocalId()));
                            StringBuilder sbN = yjx.n(lciVar.getLocalId(), "reloadMapWithLocalId - Segment ", " with ", lciVar.getTrackPointLocationList().size());
                            sbN.append(" points");
                            tfj.b(tfjVar, "TrackRecorder", sbN.toString(), null, 12);
                        }
                    }
                    abz abzVar3 = pczVar.R;
                    pczVar.S = (abzVar3 == null || (lineTimedSegments = abzVar3.getLineTimedSegments()) == null) ? null : (lci) CollectionsKt.f0(lineTimedSegments);
                    abz abzVar4 = pczVar.R;
                    if (abzVar4 != null) {
                        pczVar.l.initializeWithTrackData(abzVar4);
                    }
                    List list2 = pczVar.h;
                    if (list2 != null) {
                        it = list2.iterator();
                    }
                    tfj.b(tfjVar, "TrackRecorder", "reloadMapWithLocalId - complete", null, 12);
                    return Boolean.TRUE;
                }
                if (!z8) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tbzVar = (tbz) this.l;
                it = (Iterator) this.k;
                try {
                    hzg.W(obj);
                } catch (Exception e) {
                    tfj.k(pczVar.t, "TrackRecorder", "Error updating TrackRecorderPointListener:" + tbzVar, e, null, null, 24);
                }
                while (it.hasNext()) {
                    tbzVar = (tbz) it.next();
                    tfj.b(tfjVar, "TrackRecorder", "Updating TrackRecorderPointListener:" + tbzVar + ",", null, 12);
                    ddw ddwVarOnTrackUpdated = tbzVar.onTrackUpdated(pczVar.R, true);
                    this.k = it;
                    this.l = tbzVar;
                    this.i = true;
                    if (p45.n(ddwVarOnTrackUpdated, this) == vo6Var8) {
                        return vo6Var8;
                    }
                }
                tfj.b(tfjVar, "TrackRecorder", "reloadMapWithLocalId - complete", null, 12);
                return Boolean.TRUE;
            case 8:
                b020 b020Var = (b020) this.l;
                to6 to6Var2 = (to6) this.k;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    xdd xddVar = new xdd(new qm(((p320) b020Var.e).d(this.j), to6Var2, b020Var, (byte) 23), new dwk(i, continuation, b2), (byte) 1);
                    ywr ywrVar = new ywr((Set) obj3, b020Var, to6Var2, (byte) 8);
                    this.k = null;
                    this.i = true;
                    if (xddVar.collect(ywrVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                try {
                    if (!z10) {
                        hzg.W(obj);
                        p320 p320Var = (p320) obj3;
                        long j7 = this.j;
                        ect ectVar2 = gct.c;
                        m020 m020VarB = p320Var.d.b(j7);
                        if (m020VarB == null) {
                            throw new IllegalStateException("problem getting user list with items");
                        }
                        o120 o120Var = p320Var.b;
                        this.l = null;
                        this.k = m020VarB;
                        this.i = true;
                        objK0 = ln1.K0(o120Var.c, new b22(o120Var, j7, null, (byte) 12), this);
                        if (objK0 == vo6Var10) {
                            return vo6Var10;
                        }
                        m020Var = m020VarB;
                    } else {
                        if (!z10) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m020Var = (m020) this.k;
                        hzg.W(obj);
                        objK0 = obj;
                    }
                    fctVar = m020Var.b((List) objK0);
                    ect ectVar3 = gct.c;
                } catch (Throwable th) {
                    ect ectVar4 = gct.c;
                    fctVar = new fct(th);
                }
                return new gct(fctVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b85(lr10 lr10Var, l85 l85Var, hr10 hr10Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = lr10Var;
        this.l = l85Var;
        this.m = hr10Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b85(Object obj, long j, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.j = j;
        this.m = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b85(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b85(Object obj, Object obj2, long j, String str, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.j = j;
        this.m = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b85(Object obj, Object obj2, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
        this.j = j;
    }
}
