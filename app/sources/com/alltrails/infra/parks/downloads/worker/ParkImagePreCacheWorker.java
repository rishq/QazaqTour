package com.alltrails.infra.parks.downloads.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.an1;
import defpackage.bsc;
import defpackage.d660;
import defpackage.d74;
import defpackage.eaz;
import defpackage.es3;
import defpackage.gn1;
import defpackage.hzg;
import defpackage.io6;
import defpackage.j6b;
import defpackage.jz4;
import defpackage.k530;
import defpackage.laz;
import defpackage.lg9;
import defpackage.ln1;
import defpackage.lpi;
import defpackage.mcp;
import defpackage.mng;
import defpackage.nep;
import defpackage.nt3;
import defpackage.oep;
import defpackage.ofy;
import defpackage.ozg;
import defpackage.pep;
import defpackage.php;
import defpackage.ppi;
import defpackage.q6p;
import defpackage.rep;
import defpackage.s9p;
import defpackage.sep;
import defpackage.siv;
import defpackage.tep;
import defpackage.tfj;
import defpackage.tiv;
import defpackage.to6;
import defpackage.uep;
import defpackage.uih;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.z58;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018BU\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/alltrails/infra/parks/downloads/worker/ParkImagePreCacheWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Lbsc;", "fetchParkPhotoUrls", "Lofy;", "telemetry", "Lnep;", "notification", "Lj6b;", "experimentWorker", "Lto6;", "coroutineScope", "Lio6;", "ioDispatcher", "Lnt3;", "cacheImageUseCase", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lbsc;Lofy;Lnep;Lj6b;Lto6;Lio6;Lnt3;)V", "jqn", "iaj", "s9p", "infra-parks-downloads"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ParkImagePreCacheWorker extends CoroutineWorker {
    public final bsc i;
    public final ofy j;
    public final nep k;
    public final to6 l;
    public final io6 m;
    public final nt3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParkImagePreCacheWorker(Context context, WorkerParameters workerParameters, bsc bscVar, ofy ofyVar, nep nepVar, j6b j6bVar, to6 to6Var, io6 io6Var, nt3 nt3Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        bscVar.getClass();
        ofyVar.getClass();
        nepVar.getClass();
        j6bVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        nt3Var.getClass();
        this.i = bscVar;
        this.j = ofyVar;
        this.k = nepVar;
        this.l = to6Var;
        this.m = io6Var;
        this.n = nt3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) throws Exception {
        rep repVar;
        eaz eazVar;
        s9p s9pVar;
        laz lazVar;
        laz lazVar2;
        ofy ofyVar;
        String str;
        List list;
        s9p s9pVar2;
        ofy ofyVar2;
        if (continuation instanceof rep) {
            repVar = (rep) continuation;
            int i = repVar.q;
            if ((i & Level.ALL_INT) != 0) {
                repVar.q = i - Level.ALL_INT;
            } else {
                repVar = new rep(this, (yk6) continuation);
            }
        } else {
            repVar = new rep(this, (yk6) continuation);
        }
        Object objB = repVar.o;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = repVar.q;
        ofy ofyVar3 = this.j;
        try {
            if (i2 == 0) {
                hzg.W(objB);
                eazVar = mcp.ImageDownload;
                ofyVar3.f(eazVar);
                try {
                    laz lazVar3 = new laz(ofyVar3, eazVar);
                    z58 inputData = getInputData();
                    inputData.getClass();
                    try {
                        long jC = inputData.c("Keys.ParkImagePreCacheWorker.AreaId", 0L);
                        String strD = inputData.d("Keys.ParkImagePreCacheWorker.ParkName");
                        if (strD == null) {
                            strD = "";
                        }
                        s9pVar = new s9p(new php(jC, strD, new es3(inputData.b(0.0d, "Keys.ParkImagePreCacheWorker.EstimatedDownloadSize")), inputData.c("Keys.ParkImagePreCacheWorker.NumberOfTrails", 0L)), (byte) 1);
                        long j = s9pVar.c;
                        String str2 = "{ " + s9pVar.d + " : " + j + " }";
                        tfj.i(ofyVar3.a(), "ParkImagePreCacheWorker", "doWork Pre-caching images for park " + str2 + " started", null, 12);
                        bsc bscVar = this.i;
                        repVar.h = ofyVar3;
                        repVar.i = eazVar;
                        repVar.j = lazVar3;
                        repVar.k = lazVar3;
                        repVar.l = str2;
                        repVar.m = s9pVar;
                        repVar.q = 1;
                        Object objA = bscVar.a(j, repVar);
                        if (objA != obj) {
                            lazVar = lazVar3;
                            lazVar2 = lazVar;
                            objB = objA;
                            ofyVar = ofyVar3;
                            str = str2;
                        }
                        return obj;
                    } catch (Exception e) {
                        e = e;
                        ofyVar3 = ofyVar3;
                        ofyVar3.e(eazVar);
                        throw e;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list = repVar.n;
                    s9pVar2 = repVar.m;
                    str = repVar.l;
                    lazVar = repVar.k;
                    lazVar2 = repVar.j;
                    eazVar = repVar.i;
                    ofyVar2 = repVar.h;
                    try {
                        hzg.W(objB);
                        es3 es3Var = (es3) objB;
                        tfj.i(ofyVar3.a(), "ParkImagePreCacheWorker", "doWork Pre-caching images for park " + str + " completed", null, 12);
                        this.k.a(new oep(s9pVar2.a));
                        lazVar.g(new q6p(s9pVar2.b), mcp.ParkIdAttributeKey);
                        es3Var.getClass();
                        lazVar.g(new uih(es3Var.a / 1024.0d), mcp.TotalSizeKbAttributeKey);
                        lazVar.g(new Integer(list.size()), mcp.NumImagesAttributeKey);
                        lazVar2.getClass();
                        ofyVar2.c(eazVar);
                        return ppi.a();
                    } catch (Exception e3) {
                        e = e3;
                        ofyVar3 = ofyVar2;
                        ofyVar3.e(eazVar);
                        throw e;
                    }
                }
                s9p s9pVar3 = repVar.m;
                str = repVar.l;
                laz lazVar4 = repVar.k;
                laz lazVar5 = repVar.j;
                eaz eazVar2 = repVar.i;
                ofyVar = repVar.h;
                try {
                    hzg.W(objB);
                    lazVar = lazVar4;
                    lazVar2 = lazVar5;
                    eazVar = eazVar2;
                    s9pVar = s9pVar3;
                } catch (Exception e4) {
                    e = e4;
                    eazVar = eazVar2;
                    ofyVar3 = ofyVar;
                    ofyVar3.e(eazVar);
                    throw e;
                }
            }
            list = (List) objB;
            tfj.i(ofyVar3.a(), "ParkImagePreCacheWorker", "doWork Pre-caching images for park " + str + " found " + list.size() + " images", null, 12);
            php phpVar = s9pVar.a;
            repVar.h = ofyVar;
            repVar.i = eazVar;
            repVar.j = lazVar2;
            repVar.k = lazVar;
            repVar.l = str;
            repVar.m = s9pVar;
            repVar.n = list;
            repVar.q = 2;
            objB = b(phpVar, list, repVar);
            if (objB != obj) {
                s9pVar2 = s9pVar;
                ofyVar2 = ofyVar;
                es3 es3Var2 = (es3) objB;
                tfj.i(ofyVar3.a(), "ParkImagePreCacheWorker", "doWork Pre-caching images for park " + str + " completed", null, 12);
                this.k.a(new oep(s9pVar2.a));
                lazVar.g(new q6p(s9pVar2.b), mcp.ParkIdAttributeKey);
                es3Var2.getClass();
                lazVar.g(new uih(es3Var2.a / 1024.0d), mcp.TotalSizeKbAttributeKey);
                lazVar.g(new Integer(list.size()), mcp.NumImagesAttributeKey);
                lazVar2.getClass();
                ofyVar2.c(eazVar);
                return ppi.a();
            }
            return obj;
        } catch (Exception e5) {
            e = e5;
            ofyVar3 = ofyVar;
            ofyVar3.e(eazVar);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(php phpVar, List list, yk6 yk6Var) {
        sep sepVar;
        AtomicInteger atomicInteger;
        if (yk6Var instanceof sep) {
            sepVar = (sep) yk6Var;
            int i = sepVar.k;
            if ((i & Level.ALL_INT) != 0) {
                sepVar.k = i - Level.ALL_INT;
            } else {
                sepVar = new sep(this, yk6Var);
            }
        } else {
            sepVar = new sep(this, yk6Var);
        }
        Object obj = sepVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = sepVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            AtomicInteger atomicInteger2 = new AtomicInteger(0);
            AtomicInteger atomicInteger3 = new AtomicInteger(0);
            siv sivVarA = tiv.a(4);
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(ln1.f0(this.l, this.m, null, new tep(sivVarA, this, (String) it.next(), atomicInteger3, atomicInteger2, list, phpVar, null), 2));
            }
            sepVar.h = atomicInteger3;
            sepVar.k = 1;
            if (gn1.K(arrayList, sepVar) == vo6Var) {
                return vo6Var;
            }
            atomicInteger = atomicInteger3;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            atomicInteger = sepVar.h;
            hzg.W(obj);
        }
        return new es3(atomicInteger.doubleValue());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(php phpVar, int i, yk6 yk6Var) throws Throwable {
        uep uepVar;
        Object objO;
        if (yk6Var instanceof uep) {
            uepVar = (uep) yk6Var;
            int i2 = uepVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                uepVar.l = i2 - Level.ALL_INT;
            } else {
                uepVar = new uep(this, yk6Var);
            }
        } else {
            uepVar = new uep(this, yk6Var);
        }
        Object obj = uepVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = uepVar.l;
        if (i3 == 0) {
            hzg.W(obj);
            Pair[] pairArr = {new Pair("Keys.ParkImagePreCacheWorker.Progress", new Integer(i))};
            an1 an1Var = new an1((byte) 1);
            Pair pair = pairArr[0];
            an1Var.e(pair.c, (String) pair.b);
            z58 z58VarB = an1Var.b();
            uepVar.h = phpVar;
            uepVar.i = i;
            uepVar.l = 1;
            lpi progressAsync = setProgressAsync(z58VarB);
            progressAsync.getClass();
            if (progressAsync.isDone()) {
                try {
                    progressAsync.get();
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause == null) {
                        throw e;
                    }
                    throw cause;
                }
            } else {
                d74 d74Var = new d74(1, ozg.b(uepVar));
                d74Var.q();
                progressAsync.k(new d660(d74Var, progressAsync, (byte) 7), lg9.INSTANCE);
                d74Var.i(new mng(progressAsync, (byte) 4));
                objO = d74Var.o();
                if (objO != vo6Var) {
                }
                if (objO == vo6Var) {
                    return vo6Var;
                }
            }
            objO = Unit.a;
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = uepVar.i;
            phpVar = uepVar.h;
            hzg.W(obj);
        }
        this.k.a(new pep(phpVar, i));
        return Unit.a;
    }
}
