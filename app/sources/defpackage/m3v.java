package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m3v implements e5j {
    public final mpv a;
    public final ofy b;
    public final io6 c;

    public m3v(mpv mpvVar, ofy ofyVar, io6 io6Var) {
        mpvVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = mpvVar;
        this.b = ofyVar;
        this.c = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(y3v y3vVar, yk6 yk6Var) {
        j3v j3vVar;
        if (yk6Var instanceof j3v) {
            j3vVar = (j3v) yk6Var;
            int i = j3vVar.j;
            if ((i & Level.ALL_INT) != 0) {
                j3vVar.j = i - Level.ALL_INT;
            } else {
                j3vVar = new j3v(this, yk6Var);
            }
        } else {
            j3vVar = new j3v(this, yk6Var);
        }
        Object objK0 = j3vVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j3vVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            k3v k3vVar = new k3v((Object) y3vVar, (Object) this, continuation, (byte) 0);
            j3vVar.j = 1;
            objK0 = ln1.K0(this.c, k3vVar, j3vVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8 A[Catch: Exception -> 0x00ee, TryCatch #1 {Exception -> 0x00ee, blocks: (B:39:0x00e2, B:41:0x00e8, B:44:0x00ed, B:47:0x00f2, B:49:0x00f8, B:50:0x0111, B:53:0x0116, B:38:0x00da), top: B:70:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8 A[Catch: Exception -> 0x00ee, TryCatch #1 {Exception -> 0x00ee, blocks: (B:39:0x00e2, B:41:0x00e8, B:44:0x00ed, B:47:0x00f2, B:49:0x00f8, B:50:0x0111, B:53:0x0116, B:38:0x00da), top: B:70:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0133  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00f8, please report this as an issue */
    public final Object b(s3v s3vVar, yk6 yk6Var) throws Exception {
        l3v l3vVar;
        els elsVar;
        caz cazVar;
        ofy ofyVar;
        caz cazVar2;
        long j;
        laz lazVar;
        laz lazVar2;
        els elsVar2;
        Object objD;
        Object fctVar;
        Throwable thB;
        Throwable thB2;
        nfa.a.b bVar;
        Integer downloadTrailsCount;
        nfa.a aVar;
        nfa.a.C0074a metadata;
        s3v s3vVar2 = s3vVar;
        if (yk6Var instanceof l3v) {
            l3vVar = (l3v) yk6Var;
            int i = l3vVar.r;
            if ((i & Level.ALL_INT) != 0) {
                l3vVar.r = i - Level.ALL_INT;
            } else {
                l3vVar = new l3v(this, yk6Var);
            }
        } else {
            l3vVar = new l3v(this, yk6Var);
        }
        Object obj = l3vVar.p;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l3vVar.r;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = l3vVar.o;
            els elsVar3 = l3vVar.n;
            lazVar = l3vVar.m;
            lazVar2 = l3vVar.l;
            cazVar2 = l3vVar.k;
            ofyVar = l3vVar.j;
            elsVar2 = l3vVar.i;
            s3v s3vVar3 = l3vVar.h;
            try {
                hzg.W(obj);
                objD = obj;
                elsVar = elsVar3;
                s3vVar2 = s3vVar3;
                try {
                    aVar = (nfa.a) ((lbt) objD).b;
                    if (aVar != null || (metadata = aVar.getMetadata()) == null) {
                        fctVar = null;
                    } else {
                        fctVar = metadata.getParkDownloadInfo();
                    }
                    ect ectVar = gct.c;
                } catch (Throwable th) {
                    th = th;
                    try {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    } catch (Exception e) {
                        e = e;
                        cazVar = cazVar2;
                        ofyVar.e(cazVar);
                        throw e;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                elsVar = elsVar3;
                s3vVar2 = s3vVar3;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
                thB = gct.b(fctVar);
                if (thB != null) {
                    throw thB;
                }
                thB2 = gct.b(fctVar);
                if (thB2 != null) {
                    tfj.k(lazVar.d, "SearchItemDetailsRepository", "fetchParkDetails error for parkId: " + j, thB2, null, null, 24);
                }
                if (fctVar instanceof fct) {
                    fctVar = null;
                }
                elsVar.b = fctVar;
                lazVar2.getClass();
                ofyVar.c(cazVar2);
                bVar = (nfa.a.b) elsVar2.b;
                if (bVar != null) {
                    downloadTrailsCount = bVar.getDownloadTrailsCount();
                } else {
                    downloadTrailsCount = null;
                }
                nfa.a.b bVar2 = (nfa.a.b) elsVar2.b;
                Boolean isInteractive = bVar2 != null ? bVar2.getIsInteractive() : null;
                s3vVar2.getClass();
                String str = s3vVar2.a;
                dpb dpbVar = dpb.PARK;
                String str2 = s3vVar2.c;
                return new yob(str, dpbVar, str2, null, new veb(Long.valueOf(j), str, null, null, 0.0d, str2, s3vVar2.f, null, dpbVar, null, null, null, isInteractive, downloadTrailsCount, 47712), s3vVar2.b, null, null, s3vVar2.d, null, s3vVar2.i, s3vVar2.g, s3vVar2.h, null, null, null, null, false, 0.0d, null, null, null, s3vVar2.j, null, null, 125814216);
            }
            thB = gct.b(fctVar);
            if (thB != null && (thB instanceof CancellationException)) {
                throw thB;
            }
            thB2 = gct.b(fctVar);
            if (thB2 != null) {
                tfj.k(lazVar.d, "SearchItemDetailsRepository", "fetchParkDetails error for parkId: " + j, thB2, null, null, 24);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            elsVar.b = fctVar;
            lazVar2.getClass();
            ofyVar.c(cazVar2);
            bVar = (nfa.a.b) elsVar2.b;
            if (bVar != null) {
                downloadTrailsCount = bVar.getDownloadTrailsCount();
            } else {
                downloadTrailsCount = null;
            }
            nfa.a.b bVar3 = (nfa.a.b) elsVar2.b;
            Boolean isInteractive2 = bVar3 != null ? bVar3.getIsInteractive() : null;
            s3vVar2.getClass();
            String str3 = s3vVar2.a;
            dpb dpbVar2 = dpb.PARK;
            String str4 = s3vVar2.c;
            return new yob(str3, dpbVar2, str4, null, new veb(Long.valueOf(j), str3, null, null, 0.0d, str4, s3vVar2.f, null, dpbVar2, null, null, null, isInteractive2, downloadTrailsCount, 47712), s3vVar2.b, null, null, s3vVar2.d, null, s3vVar2.i, s3vVar2.g, s3vVar2.h, null, null, null, null, false, 0.0d, null, null, null, s3vVar2.j, null, null, 125814216);
        }
        hzg.W(obj);
        Long l = s3vVar2.e;
        if (l == null) {
            ktg.k("Park subtype is missing a numeric id (objectId=", s3vVar2.c, ")");
            return null;
        }
        long jLongValue = l.longValue();
        elsVar = new els();
        daz dazVar = eaz.V0;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(e3o.t);
        linkedHashSet.add(evg.u);
        linkedHashSet.add(w2l.t);
        linkedHashSet.add(fb20.r);
        linkedHashSet.add(s2l.u);
        dazVar.getClass();
        cazVar = new caz("FetchParkDetails", linkedHashSet);
        ofyVar = this.b;
        ofyVar.f(cazVar);
        try {
            laz lazVar3 = new laz(ofyVar, cazVar);
            try {
                ect ectVar4 = gct.c;
                mpv mpvVar = this.a;
                l3vVar.h = s3vVar2;
                l3vVar.i = elsVar;
                l3vVar.j = ofyVar;
                l3vVar.k = cazVar;
                l3vVar.l = lazVar3;
                l3vVar.m = lazVar3;
                l3vVar.n = elsVar;
                l3vVar.o = jLongValue;
                l3vVar.r = 1;
                objD = mpvVar.d(jLongValue, l3vVar);
                if (objD == vo6Var) {
                    return vo6Var;
                }
                cazVar2 = cazVar;
                j = jLongValue;
                lazVar = lazVar3;
                lazVar2 = lazVar;
                elsVar2 = elsVar;
                aVar = (nfa.a) ((lbt) objD).b;
                if (aVar != null) {
                    fctVar = null;
                } else {
                    fctVar = null;
                }
                ect ectVar5 = gct.c;
                thB = gct.b(fctVar);
                if (thB != null) {
                    throw thB;
                }
                thB2 = gct.b(fctVar);
                if (thB2 != null) {
                    tfj.k(lazVar.d, "SearchItemDetailsRepository", "fetchParkDetails error for parkId: " + j, thB2, null, null, 24);
                }
                if (fctVar instanceof fct) {
                    fctVar = null;
                }
                elsVar.b = fctVar;
                lazVar2.getClass();
                ofyVar.c(cazVar2);
                bVar = (nfa.a.b) elsVar2.b;
                if (bVar != null) {
                    downloadTrailsCount = bVar.getDownloadTrailsCount();
                } else {
                    downloadTrailsCount = null;
                }
                nfa.a.b bVar4 = (nfa.a.b) elsVar2.b;
                Boolean isInteractive3 = bVar4 != null ? bVar4.getIsInteractive() : null;
                s3vVar2.getClass();
                String str5 = s3vVar2.a;
                dpb dpbVar3 = dpb.PARK;
                String str6 = s3vVar2.c;
                return new yob(str5, dpbVar3, str6, null, new veb(Long.valueOf(j), str5, null, null, 0.0d, str6, s3vVar2.f, null, dpbVar3, null, null, null, isInteractive3, downloadTrailsCount, 47712), s3vVar2.b, null, null, s3vVar2.d, null, s3vVar2.i, s3vVar2.g, s3vVar2.h, null, null, null, null, false, 0.0d, null, null, null, s3vVar2.j, null, null, 125814216);
            } catch (Throwable th3) {
                th = th3;
                cazVar2 = cazVar;
                j = jLongValue;
                lazVar = lazVar3;
                lazVar2 = lazVar;
                elsVar2 = elsVar;
                ect ectVar6 = gct.c;
                fctVar = new fct(th);
                thB = gct.b(fctVar);
                if (thB != null) {
                    throw thB;
                }
                thB2 = gct.b(fctVar);
                if (thB2 != null) {
                    tfj.k(lazVar.d, "SearchItemDetailsRepository", "fetchParkDetails error for parkId: " + j, thB2, null, null, 24);
                }
                if (fctVar instanceof fct) {
                    fctVar = null;
                }
                elsVar.b = fctVar;
                lazVar2.getClass();
                ofyVar.c(cazVar2);
                bVar = (nfa.a.b) elsVar2.b;
                if (bVar != null) {
                    downloadTrailsCount = bVar.getDownloadTrailsCount();
                } else {
                    downloadTrailsCount = null;
                }
                nfa.a.b bVar5 = (nfa.a.b) elsVar2.b;
                Boolean isInteractive4 = bVar5 != null ? bVar5.getIsInteractive() : null;
                s3vVar2.getClass();
                String str7 = s3vVar2.a;
                dpb dpbVar4 = dpb.PARK;
                String str8 = s3vVar2.c;
                return new yob(str7, dpbVar4, str8, null, new veb(Long.valueOf(j), str7, null, null, 0.0d, str8, s3vVar2.f, null, dpbVar4, null, null, null, isInteractive4, downloadTrailsCount, 47712), s3vVar2.b, null, null, s3vVar2.d, null, s3vVar2.i, s3vVar2.g, s3vVar2.h, null, null, null, null, false, 0.0d, null, null, null, s3vVar2.j, null, null, 125814216);
            }
        } catch (Exception e2) {
            e = e2;
            ofyVar.e(cazVar);
            throw e;
        }
    }
}
