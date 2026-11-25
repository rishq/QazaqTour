package defpackage;

import android.content.Context;
import com.alltrails.alltrails.sync.task.SyncTaskWorker;
import com.alltrails.infra.map.area.download.AreaDownloadWorker;
import com.mapbox.geojson.Point;
import java.io.File;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b1w extends lwx implements Function2 {
    public final /* synthetic */ byte h = 3;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public boolean m;
    public Object n;
    public Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1w(n500 n500Var, Context context, uhl uhlVar, uhl uhlVar2, uhl uhlVar3, uhl uhlVar4, baw bawVar, foj fojVar, Continuation continuation) {
        super(2, continuation);
        this.i = n500Var;
        this.j = context;
        this.k = uhlVar;
        this.l = uhlVar2;
        this.n = uhlVar3;
        this.o = uhlVar4;
        this.p = bawVar;
        this.q = fojVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case 0:
                return new b1w((laz) this.j, (p1w) this.o, (vyv) obj3, (File) obj2, continuation);
            case 1:
                return new b1w((euw) obj3, (n12) obj2, continuation);
            case 2:
                return new b1w((m45) this.i, (s0k) this.j, (t3x) this.l, (olw) this.n, (fdk) this.o, (String) this.k, (Point) obj3, (cx0) obj2, continuation);
            case 3:
                return new b1w((SyncTaskWorker) this.o, (s1y) obj3, (xnk) obj2, continuation);
            default:
                return new b1w((n500) this.i, (Context) this.j, (uhl) this.k, (uhl) this.l, (uhl) this.n, (uhl) this.o, (baw) obj3, (foj) obj2, continuation);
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
        return ((b1w) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [vfy] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [eaz] */
    /* JADX WARN: Type inference failed for: r3v16, types: [caz, eaz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [eaz] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10, types: [ofy] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object, ofy] */
    /* JADX WARN: Type inference failed for: r6v13, types: [ofy] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        laz lazVar;
        String str;
        lvw lvwVar;
        Object dd3Var;
        AtomicReference atomicReference;
        ?? cazVar;
        lvw lvwVar2;
        laz lazVar2;
        String str2;
        laz lazVar3;
        ?? r5;
        ?? r6;
        Object objK0;
        els elsVarC;
        caz cazVar2;
        ofy ofyVar;
        laz lazVar4;
        Object objC;
        els elsVar;
        byte b = this.h;
        Object obj2 = this.q;
        Object obj3 = this.p;
        ?? r7 = "call to 'resume' before 'invoke' with coroutine";
        switch (b) {
            case 0:
                p1w p1wVar = (p1w) this.o;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.m;
                try {
                    if (!z) {
                        hzg.W(obj);
                        lazVar = (laz) this.j;
                        File file = (File) obj2;
                        ofy ofyVar2 = lazVar.a;
                        eaz eazVar = lazVar.b;
                        ruw ruwVar = new ruw("memory_createVideoEncoder", lazVar.c);
                        lvw lvwVar3 = new lvw(ofyVar2, eazVar, ruwVar);
                        lazVar.a.o().n(eazVar, ruwVar, new hvw("memory_createVideoEncoder"));
                        try {
                            AtomicReference atomicReference2 = p1wVar.I;
                            ed3 ed3Var = p1wVar.h;
                            jd3 jd3Var = jd3.Portrait;
                            jd3Var.getClass();
                            ld3 ld3Var = new ld3(kd3.HD_720, jd3Var);
                            this.i = lazVar;
                            this.k = "memory_createVideoEncoder";
                            this.l = lvwVar3;
                            this.n = atomicReference2;
                            this.m = true;
                            ed3Var.getClass();
                            dd3Var = new dd3(file, ld3Var);
                            if (dd3Var == vo6Var) {
                                return vo6Var;
                            }
                            str = "memory_createVideoEncoder";
                            lvwVar = lvwVar3;
                            atomicReference = atomicReference2;
                        } catch (Throwable th) {
                            th = th;
                            str = "memory_createVideoEncoder";
                            lvwVar = lvwVar3;
                            vfy vfyVarO = lazVar.a.o();
                            eaz eazVar2 = lazVar.b;
                            ruw ruwVar2 = lvwVar.c;
                            str.getClass();
                            vfyVarO.y(eazVar2, ruwVar2, new hvw(str));
                            throw th;
                        }
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        atomicReference = (AtomicReference) this.n;
                        lvwVar = (lvw) this.l;
                        str = (String) this.k;
                        lazVar = (laz) this.i;
                        try {
                            hzg.W(obj);
                            dd3Var = obj;
                        } catch (Throwable th2) {
                            th = th2;
                            vfy vfyVarO2 = lazVar.a.o();
                            eaz eazVar3 = lazVar.b;
                            ruw ruwVar3 = lvwVar.c;
                            str.getClass();
                            vfyVarO2.y(eazVar3, ruwVar3, new hvw(str));
                            throw th;
                        }
                    }
                    atomicReference.set(dd3Var);
                    Unit unit = Unit.a;
                    vfy vfyVarO3 = lazVar.a.o();
                    eaz eazVar4 = lazVar.b;
                    ruw ruwVar4 = lvwVar.c;
                    str.getClass();
                    vfyVarO3.y(eazVar4, ruwVar4, new hvw(str));
                    y.a("ShareMemoriesViewModel", "Created new BitmapVideoEncoder");
                    e6x e6xVar = p1wVar.x;
                    l27 l27Var = new l27((vyv) obj3);
                    e6xVar.getClass();
                    e6xVar.m(null, l27Var);
                } catch (Exception e) {
                    y.b("ShareMemoriesViewModel", "Error creating encoder", e);
                    p1wVar.C6();
                }
                return Unit.a;
            case 1:
                euw euwVar = (euw) obj3;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.m;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        r7 = (ofy) euwVar.e;
                        daz dazVar = eaz.V0;
                        Set setA0 = w52.a0(new nfy[]{w2l.t, s2l.u});
                        dazVar.getClass();
                        setA0.getClass();
                        cazVar = new caz("areaDownload_start", setA0);
                        n12 n12Var = (n12) obj2;
                        r7.f(cazVar);
                        try {
                            laz lazVar5 = new laz(r7, cazVar);
                            ruw ruwVar5 = new ruw("areaDownload_launchWorker", lazVar5.c);
                            lvw lvwVar4 = new lvw(r7, cazVar, ruwVar5);
                            r7.o().n(cazVar, ruwVar5, new hvw("areaDownload_launchWorker"));
                            try {
                                w2l w2lVar = AreaDownloadWorker.w;
                                y830 y830Var = (y830) euwVar.c;
                                ov9 ov9Var = (ov9) euwVar.d;
                                this.n = r7;
                                this.o = cazVar;
                                this.i = lazVar5;
                                this.j = lazVar5;
                                this.k = "areaDownload_launchWorker";
                                this.l = lvwVar4;
                                this.m = true;
                                if (w2lVar.Z0(y830Var, ov9Var, n12Var, this) == vo6Var2) {
                                    return vo6Var2;
                                }
                                lazVar3 = lazVar5;
                                r5 = cazVar;
                                lvwVar2 = lvwVar4;
                                lazVar2 = lazVar3;
                                str2 = "areaDownload_launchWorker";
                                r6 = r7;
                            } catch (Throwable th3) {
                                th = th3;
                                lvwVar2 = lvwVar4;
                                lazVar2 = lazVar5;
                                str2 = "areaDownload_launchWorker";
                                vfy vfyVarO4 = lazVar2.a.o();
                                eaz eazVar5 = lazVar2.b;
                                ruw ruwVar6 = lvwVar2.c;
                                str2.getClass();
                                vfyVarO4.y(eazVar5, ruwVar6, new hvw(str2));
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            r7.e(cazVar);
                            throw e;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        lvwVar2 = (lvw) this.l;
                        str2 = (String) this.k;
                        lazVar2 = (laz) this.j;
                        lazVar3 = (laz) this.i;
                        caz cazVar3 = (caz) this.o;
                        ofy ofyVar3 = (ofy) this.n;
                        try {
                            hzg.W(obj);
                            r5 = cazVar3;
                            r6 = ofyVar3;
                        } catch (Throwable th4) {
                            th = th4;
                            vfy vfyVarO5 = lazVar2.a.o();
                            eaz eazVar6 = lazVar2.b;
                            ruw ruwVar7 = lvwVar2.c;
                            str2.getClass();
                            vfyVarO5.y(eazVar6, ruwVar7, new hvw(str2));
                            throw th;
                        }
                    }
                    Unit unit2 = Unit.a;
                    vfy vfyVarO6 = lazVar2.a.o();
                    eaz eazVar7 = lazVar2.b;
                    ruw ruwVar8 = lvwVar2.c;
                    str2.getClass();
                    vfyVarO6.y(eazVar7, ruwVar8, new hvw(str2));
                    lazVar3.getClass();
                    r6.c(r5);
                    return Unit.a;
                } catch (Exception e3) {
                    e = e3;
                    cazVar = euwVar;
                }
                break;
            case 2:
                fdk fdkVar = (fdk) this.o;
                t3x t3xVar = (t3x) this.l;
                s0k s0kVar = (s0k) this.j;
                m45 m45Var = (m45) this.i;
                s9 s9Var = (s9) m45Var.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.m;
                if (!z3) {
                    hzg.W(obj);
                    mlw mlwVar = (mlw) ((wvh) m45Var.f).get();
                    long j = s0kVar.a;
                    this.m = true;
                    cmw cmwVar = (cmw) mlwVar;
                    objK0 = ln1.K0(cmwVar.b, new xlw(j, cmwVar, null), this);
                    if (objK0 == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                ykw ykwVar = (ykw) objK0;
                if (t3xVar.e) {
                    if (ykwVar != null) {
                        olw olwVar = (olw) this.n;
                        b40 b40Var = fdkVar.a;
                        ws10 ws10Var = s9Var.a.k;
                        ws10Var.getClass();
                        wq10 user = fdkVar.a.getUser();
                        ol0 ol0VarU = pgj.U(b40Var, ws10Var.r(user != null ? user.getRemoteId() : 0L));
                        kmw kmwVar = (kmw) m45Var.e;
                        long j2 = ykwVar.a;
                        Integer num = t3xVar.f;
                        Integer num2 = t3xVar.g;
                        nlw nlwVar = (nlw) kmwVar;
                        nlwVar.getClass();
                        s0kVar.getClass();
                        ol0VarU.getClass();
                        long j3 = s0kVar.a;
                        nlwVar.i.add(Long.valueOf(j3));
                        nlwVar.j.put(Long.valueOf(j3), new v30(j2));
                        if (num != null) {
                            nlwVar.g.put(Long.valueOf(j3), Integer.valueOf(num.intValue()));
                        }
                        if (num2 != null) {
                            nlwVar.h.put(Long.valueOf(j3), Integer.valueOf(num2.intValue()));
                        }
                        bdj.c(nlwVar.a, s0kVar, olwVar, ol0VarU, null, 8);
                        co9 co9Var = (co9) m45Var.d;
                        co9Var.getClass();
                        kmwVar.getClass();
                        co9Var.b.put(Long.valueOf(j3), kmwVar);
                    } else {
                        scn scnVar = (scn) m45Var.c;
                        String str3 = fdkVar.d;
                        b40 b40Var2 = fdkVar.a;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = str3;
                        ws10 ws10Var2 = s9Var.a.k;
                        ws10Var2.getClass();
                        wq10 user2 = b40Var2.getUser();
                        scnVar.d((s0k) this.j, str4, (String) this.k, (Point) obj3, (t3x) this.l, pgj.U(b40Var2, ws10Var2.r(user2 != null ? user2.getRemoteId() : 0L)), (cx0) obj2);
                    }
                } else {
                    y.c("StartMapDownload", "no eligible downloads for " + s0kVar, true);
                    ((qdf) m45Var.g).d((s0k) this.j, "ineligible download", t3xVar.toString(), "StartMapDownload", null);
                }
                return Unit.a;
            case 3:
                s1y s1yVar = (s1y) obj3;
                SyncTaskWorker syncTaskWorker = (SyncTaskWorker) this.o;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.m;
                if (!z4) {
                    elsVarC = d6e.c(obj);
                    ofy ofyVar4 = syncTaskWorker.i;
                    i1y i1yVar = s1yVar.b;
                    i1yVar.getClass();
                    daz dazVar2 = eaz.V0;
                    String strL = rr4.l("PerformSync.SyncTaskWorker.", i1yVar.getTaskName());
                    Set setA1 = w52.a0(new nfy[]{s2l.u, a0t.s});
                    dazVar2.getClass();
                    setA1.getClass();
                    cazVar2 = new caz(strL, setA1);
                    xnk xnkVar = (xnk) obj2;
                    ofyVar4.f(cazVar2);
                    try {
                        lazVar4 = new laz(ofyVar4, cazVar2);
                        this.j = elsVarC;
                        this.k = ofyVar4;
                        this.l = cazVar2;
                        this.i = lazVar4;
                        this.n = elsVarC;
                        this.m = true;
                        objC = syncTaskWorker.c(lazVar4, xnkVar, s1yVar, this);
                        if (objC == vo6Var4) {
                            return vo6Var4;
                        }
                        elsVar = elsVarC;
                        ofyVar = ofyVar4;
                    } catch (Exception e4) {
                        e = e4;
                        ofyVar = ofyVar4;
                        ofyVar.e(cazVar2);
                        throw e;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    elsVar = (els) this.n;
                    lazVar4 = (laz) this.i;
                    cazVar2 = (caz) this.l;
                    ofyVar = (ofy) this.k;
                    els elsVar2 = (els) this.j;
                    try {
                        hzg.W(obj);
                        elsVarC = elsVar2;
                        objC = obj;
                    } catch (Exception e5) {
                        e = e5;
                        ofyVar.e(cazVar2);
                        throw e;
                    }
                }
                elsVar.b = objC;
                lazVar4.getClass();
                ofyVar.c(cazVar2);
                ppi ppiVar = (ppi) elsVarC.b;
                return ppiVar == null ? new mpi() : ppiVar;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.m;
                if (!z5) {
                    hzg.W(obj);
                    e1s e1sVar = ((n500) this.i).e.b;
                    xwz xwzVar = new xwz((Context) this.j, (uhl) this.k, (uhl) this.l, (uhl) this.n, (uhl) this.o, (baw) obj3, (foj) obj2);
                    this.m = true;
                    if (e1sVar.b.collect(xwzVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1w(euw euwVar, n12 n12Var, Continuation continuation) {
        super(2, continuation);
        this.p = euwVar;
        this.q = n12Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1w(laz lazVar, p1w p1wVar, vyv vyvVar, File file, Continuation continuation) {
        super(2, continuation);
        this.j = lazVar;
        this.o = p1wVar;
        this.p = vyvVar;
        this.q = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1w(m45 m45Var, s0k s0kVar, t3x t3xVar, olw olwVar, fdk fdkVar, String str, Point point, cx0 cx0Var, Continuation continuation) {
        super(2, continuation);
        this.i = m45Var;
        this.j = s0kVar;
        this.l = t3xVar;
        this.n = olwVar;
        this.o = fdkVar;
        this.k = str;
        this.p = point;
        this.q = cx0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1w(SyncTaskWorker syncTaskWorker, s1y s1yVar, xnk xnkVar, Continuation continuation) {
        super(2, continuation);
        this.o = syncTaskWorker;
        this.p = s1yVar;
        this.q = xnkVar;
    }
}
