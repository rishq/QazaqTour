package com.alltrails.infra.map.area.download;

import android.content.Context;
import android.system.ErrnoException;
import android.system.OsConstants;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import defpackage.b02;
import defpackage.b3x;
import defpackage.d6e;
import defpackage.e5n;
import defpackage.ect;
import defpackage.es00;
import defpackage.fct;
import defpackage.ff3;
import defpackage.g3x;
import defpackage.gct;
import defpackage.go4;
import defpackage.h02;
import defpackage.ho4;
import defpackage.hzg;
import defpackage.i02;
import defpackage.i12;
import defpackage.i6t;
import defpackage.ii0;
import defpackage.io6;
import defpackage.j12;
import defpackage.ju6;
import defpackage.jv1;
import defpackage.k02;
import defpackage.k530;
import defpackage.l0;
import defpackage.l02;
import defpackage.l12;
import defpackage.ln1;
import defpackage.luv;
import defpackage.m22;
import defpackage.m700;
import defpackage.mgm;
import defpackage.mpi;
import defpackage.mu6;
import defpackage.myh;
import defpackage.n12;
import defpackage.n640;
import defpackage.njk;
import defpackage.o02;
import defpackage.ofy;
import defpackage.ogk;
import defpackage.pfj;
import defpackage.rr4;
import defpackage.s0k;
import defpackage.sm3;
import defpackage.t2j;
import defpackage.tfj;
import defpackage.tmk;
import defpackage.to6;
import defpackage.tz1;
import defpackage.u8;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vo6;
import defpackage.w2l;
import defpackage.xs4;
import defpackage.xz1;
import defpackage.y;
import defpackage.y50;
import defpackage.yk6;
import defpackage.yo6;
import defpackage.yu1;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alltrails/infra/map/area/download/AreaDownloadWorker;", "Landroidx/work/CoroutineWorker;", "f12", "i12", "e12", "w2l", "infra-map-area-download"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AreaDownloadWorker extends CoroutineWorker {
    public static final w2l w = new w2l(25);
    public final i02 i;
    public final ofy j;
    public final to6 k;
    public final io6 l;
    public final mu6 m;
    public final i6t n;
    public final b3x o;
    public final tz1 p;
    public final es00 q;
    public final v2y r;
    public final sm3 s;
    public final xs4 t;
    public final h02 u;
    public final n640 v;

    public AreaDownloadWorker(Context context, WorkerParameters workerParameters, g3x g3xVar, i02 i02Var, ofy ofyVar, to6 to6Var, io6 io6Var, m700 m700Var, mu6 mu6Var, i6t i6tVar, b3x b3xVar, tz1 tz1Var, es00 es00Var, mgm mgmVar, DefaultConstructorMarker defaultConstructorMarker) {
        super(context, workerParameters);
        this.i = i02Var;
        this.j = ofyVar;
        this.k = to6Var;
        this.l = io6Var;
        this.m = mu6Var;
        this.n = i6tVar;
        this.o = b3xVar;
        this.p = tz1Var;
        this.q = es00Var;
        this.r = myh.b(new u8(this, (byte) 20));
        xs4 xs4Var = new xs4(this, ofyVar.a(), new jv1(2, this, AreaDownloadWorker.class, "updateWorkerProgress", "updateWorkerProgress(Lcom/alltrails/infra/map/area/download/AreaDownloadProgress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 1));
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.s = sm3VarI;
        this.t = new xs4(g3xVar, io6Var, xs4Var, this, ofyVar);
        this.u = new h02(m700Var, io6Var, xs4Var, this, ofyVar, sm3VarI);
        this.v = new n640(mgmVar, io6Var, this, sm3VarI);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0143, code lost:
    
        if (h(r1, r2) == r3) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x015f, code lost:
    
        if (r1 == r3) goto L30;
     */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alltrails.infra.map.area.download.AreaDownloadWorker.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(i12 i12Var, yk6 yk6Var) {
        j12 j12Var;
        if (yk6Var instanceof j12) {
            j12Var = (j12) yk6Var;
            int i = j12Var.j;
            if ((i & Level.ALL_INT) != 0) {
                j12Var.j = i - Level.ALL_INT;
            } else {
                j12Var = new j12(this, yk6Var);
            }
        } else {
            j12Var = new j12(this, yk6Var);
        }
        Object obj = j12Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j12Var.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                io6 io6Var = this.l;
                yu1 yu1Var = new yu1((Object) this, (Object) i12Var, continuation, (byte) 10);
                j12Var.j = 1;
                if (ln1.K0(io6Var, yu1Var, j12Var) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            Unit unit = Unit.a;
            ect ectVar2 = gct.c;
            return unit;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            return new fct(th);
        }
    }

    public final void c() {
        if (isStopped()) {
            tfj.b(this.j.a(), "AreaDownloadWorker", "Worker has been stopped - canceling download", null, 12);
            throw new CancellationException("Worker has been stopped - canceling download");
        }
    }

    public final i12 e() {
        return (i12) this.r.getValue();
    }

    public final ogk f(m22 m22Var) {
        String layerUid = m22Var.d.getLayerUid();
        String string = UUID.randomUUID().toString();
        string.getClass();
        tmk tmkVarB = this.m.b(m22Var, layerUid, string);
        ff3 ff3Var = new ff3(1);
        tmkVarB.c(ff3Var);
        ju6 ju6Var = (ju6) ff3Var.b();
        if (ju6Var == null) {
            return null;
        }
        s0k s0kVar = ju6Var.b;
        ogk ogkVar = new ogk(s0kVar.b, s0kVar.a, s0kVar.c, njk.Zoom0to16);
        y.e("AreaDownloadWorker", "search layer bundles for key: " + ogkVar);
        return ogkVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.String, kotlin.coroutines.Continuation] */
    public final Object g(Throwable th, i12 i12Var, yk6 yk6Var) {
        l12 l12Var;
        Object obj;
        Object obj2;
        Throwable th2;
        i12 i12Var2;
        ?? r13;
        Object obj3;
        Throwable th3 = th;
        pfj pfjVar = pfj.a;
        if (yk6Var instanceof l12) {
            l12Var = (l12) yk6Var;
            int i = l12Var.l;
            if ((i & Level.ALL_INT) != 0) {
                l12Var.l = i - Level.ALL_INT;
            } else {
                l12Var = new l12(this, yk6Var);
            }
        } else {
            l12Var = new l12(this, yk6Var);
        }
        l12 l12Var2 = l12Var;
        Object obj4 = l12Var2.j;
        Object obj5 = vo6.COROUTINE_SUSPENDED;
        int i2 = l12Var2.l;
        tz1 tz1Var = this.p;
        ofy ofyVar = this.j;
        if (i2 == 0) {
            hzg.W(obj4);
            if (th3 == null) {
                obj = null;
            } else if (th3 instanceof CancellationException) {
                tfj tfjVarA = ofyVar.a();
                n12 n12Var = i12Var.a;
                tfj.h(tfjVarA, "AreaDownloadWorker", d6e.B("Area download for ", n12Var.a, " cancelled"), th3, null, luv.b(pfjVar), 8);
                UUID uuidC = n12Var.c();
                long j = n12Var.d().a;
                tz1Var.getClass();
                tz1Var.a.b(new xz1(uuidC.toString(), String.valueOf(j), tz1Var.b.m().a.getAnalyticsValue()));
                i02 i02Var = this.i;
                i02Var.getClass();
                i02Var.b.d(i12Var.a.a.hashCode());
                th2 = th3;
                i12Var2 = i12Var;
                r13 = 0;
            } else {
                if (th3 instanceof IOException) {
                    Throwable cause = th3.getCause();
                    ErrnoException errnoException = cause instanceof ErrnoException ? (ErrnoException) cause : null;
                    Integer num = errnoException != null ? new Integer(errnoException.errno) : null;
                    int i3 = OsConstants.ENOSPC;
                    if (num != null && num.intValue() == i3) {
                        obj2 = null;
                        tfj.k(ofyVar.a(), "AreaDownloadWorker", "Area download failed due to insufficient storage", th3, null, null, 24);
                        o02 k02Var = new k02(i12Var);
                        l12Var2.h = th3;
                        l12Var2.i = i12Var;
                        l12Var2.l = 1;
                        if (h(k02Var, l12Var2) != obj5) {
                            th2 = th3;
                            i12Var2 = i12Var;
                            r13 = obj2;
                        }
                    } else {
                        r13 = 0;
                        tfj.k(ofyVar.a(), "AreaDownloadWorker", d6e.B("Area download failed for ", i12Var.a.a, " due to IO exception"), th3, null, null, 24);
                        o02 l02Var = new l02(i12Var);
                        l12Var2.h = th3;
                        l12Var2.i = i12Var;
                        l12Var2.l = 2;
                        if (h(l02Var, l12Var2) != obj5) {
                            th2 = th3;
                            i12Var2 = i12Var;
                        }
                    }
                    return obj5;
                }
                obj = null;
            }
            o02 l02Var2 = new l02(i12Var);
            l12Var2.h = th3;
            l12Var2.i = i12Var;
            l12Var2.l = 3;
            if (h(l02Var2, l12Var2) != obj5) {
                i12Var2 = i12Var;
                obj3 = obj;
                Throwable th4 = th3;
                tfj.k(ofyVar.a(), "AreaDownloadWorker", d6e.B("Area download failed for ", i12Var2.a.a, " due to an unknown error"), th4, null, null, 24);
                th2 = th4;
                r13 = obj3;
            }
            return obj5;
        }
        if (i2 == 1) {
            i12Var2 = l12Var2.i;
            th2 = l12Var2.h;
            hzg.W(obj4);
            obj2 = null;
            r13 = obj2;
        } else if (i2 == 2) {
            i12Var2 = l12Var2.i;
            th2 = l12Var2.h;
            hzg.W(obj4);
            r13 = 0;
        } else {
            if (i2 != 3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i12Var2 = l12Var2.i;
            th3 = l12Var2.h;
            hzg.W(obj4);
            obj3 = null;
            Throwable th5 = th3;
            tfj.k(ofyVar.a(), "AreaDownloadWorker", d6e.B("Area download failed for ", i12Var2.a.a, " due to an unknown error"), th5, null, null, 24);
            th2 = th5;
            r13 = obj3;
        }
        e5n e5nVar = e5n.b;
        l0 l0Var = new l0(this, r13, HttpConstants.CR);
        yo6 yo6Var = yo6.DEFAULT;
        e5nVar.getClass();
        ln1.e0(this.k, e5nVar, yo6Var, l0Var);
        if (!(th2 instanceof CancellationException)) {
            tfj.h(ofyVar.a(), "AreaDownloadWorker", rr4.l("Area download failed: ", th2.getMessage()), th2, null, luv.b(pfjVar), 8);
            n12 n12Var2 = i12Var2.a;
            UUID uuidC2 = n12Var2.c();
            long j2 = n12Var2.d().a;
            int i4 = n12Var2.d;
            boolean zB = n12Var2.b();
            y50 y50Var = n12Var2.c.d;
            tz1Var.getClass();
            y50Var.getClass();
            go4 go4VarA = ho4.a(r13, th2);
            tz1Var.a.b(new b02(uuidC2.toString(), String.valueOf(j2), Long.valueOf(i4), go4VarA.a, go4VarA.b, ii0.UserVisible, Boolean.valueOf(zB), t2j.d0(y50Var), tz1Var.b.m().a));
        }
        return new mpi();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0279, code lost:
    
        if (((defpackage.ov9) r5).t0(r8, r2, r3) == r4) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x029e, code lost:
    
        if (((defpackage.ov9) r5).t0(r1, defpackage.z02.a, r3) == r4) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x02c1, code lost:
    
        if (((defpackage.ov9) r5).t0(r1, defpackage.a12.a, r3) == r4) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.o02 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alltrails.infra.map.area.download.AreaDownloadWorker.h(o02, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
