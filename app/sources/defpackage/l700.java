package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l700 {
    public final yza a;
    public final wnv b;
    public final n030 c;
    public final ofy d;
    public final f2w e;
    public final hqe f;
    public final k3l g;
    public final qf4 h;

    public l700(yza yzaVar, wnv wnvVar, n030 n030Var, ofy ofyVar, f2w f2wVar, hqe hqeVar, k3l k3lVar, qf4 qf4Var) {
        yzaVar.getClass();
        wnvVar.getClass();
        ofyVar.getClass();
        this.a = yzaVar;
        this.b = wnvVar;
        this.c = n030Var;
        this.d = ofyVar;
        this.e = f2wVar;
        this.f = hqeVar;
        this.g = k3lVar;
        this.h = qf4Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(long j, u9p u9pVar, kvf kvfVar, yk6 yk6Var) {
        c700 c700Var;
        Exception exc;
        mcp mcpVar;
        ofy ofyVar;
        els elsVar;
        laz lazVar;
        laz lazVar2;
        els elsVar2;
        if (yk6Var instanceof c700) {
            c700Var = (c700) yk6Var;
            int i = c700Var.q;
            if ((i & Level.ALL_INT) != 0) {
                c700Var.q = i - Level.ALL_INT;
            } else {
                c700Var = new c700(this, yk6Var);
            }
        } else {
            c700Var = new c700(this, yk6Var);
        }
        c700 c700Var2 = c700Var;
        Object obj = c700Var2.o;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = c700Var2.q;
        if (i2 == 0) {
            els elsVarC = d6e.c(obj);
            mcp mcpVar2 = mcp.TrailsDownload;
            ofy ofyVar2 = this.d;
            ofyVar2.f(mcpVar2);
            try {
                laz lazVar3 = new laz(ofyVar2, mcpVar2);
                c700Var2.i = elsVarC;
                c700Var2.j = ofyVar2;
                c700Var2.k = mcpVar2;
                c700Var2.l = lazVar3;
                c700Var2.m = lazVar3;
                c700Var2.n = elsVarC;
                c700Var2.h = j;
                c700Var2.q = 1;
                Object objB = b(lazVar3, j, null, true, u9pVar, kvfVar, c700Var2);
                if (objB == obj2) {
                    return obj2;
                }
                elsVar = elsVarC;
                lazVar = lazVar3;
                lazVar2 = lazVar;
                mcpVar = mcpVar2;
                ofyVar = ofyVar2;
                obj = objB;
                elsVar2 = elsVar;
            } catch (Exception e) {
                exc = e;
                mcpVar = mcpVar2;
                ofyVar = ofyVar2;
                ofyVar.e(mcpVar);
                throw exc;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c700Var2.h;
            elsVar2 = c700Var2.n;
            lazVar = c700Var2.m;
            lazVar2 = c700Var2.l;
            mcpVar = c700Var2.k;
            ofyVar = c700Var2.j;
            elsVar = c700Var2.i;
            try {
                hzg.W(obj);
            } catch (Exception e2) {
                exc = e2;
                ofyVar.e(mcpVar);
                throw exc;
            }
        }
        elsVar2.b = obj;
        lazVar.g(new Long(j), mcp.ParkIdAttributeKey);
        lazVar2.getClass();
        ofyVar.c(mcpVar);
        a700 a700Var = (a700) elsVar.b;
        return a700Var == null ? w600.a : a700Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0264 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x0268  */
    /* JADX WARN: Code duplicated, block: B:105:0x0287  */
    /* JADX WARN: Code duplicated, block: B:108:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[LOOP:0: B:60:0x0194->B:110:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0050 A[PHI: r0 r1 r2 r3 r5 r6 r10 r12
  0x0050: PHI (r0v11 l700) = (r0v15 l700), (r0v16 l700) binds: [B:88:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r1v18 kvf) = (r1v16 kvf), (r1v20 kvf) binds: [B:88:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r2v19 boolean) = (r2v17 boolean), (r2v22 boolean) binds: [B:88:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r3v13 long) = (r3v11 long), (r3v14 long) binds: [B:88:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r5v29 nea$a$b) = (r5v27 nea$a$b), (r5v38 nea$a$b) binds: [B:88:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r6v16 nea$a) = (r6v13 nea$a), (r6v19 nea$a) binds: [B:88:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r10v17 v600) = (r10v19 v600), (r10v20 v600) binds: [B:88:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r12v17 lvw) = (r12v15 lvw), (r12v18 lvw) binds: [B:88:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:38:0x0103  */
    /* JADX WARN: Code duplicated, block: B:40:0x010b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0127  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0160  */
    /* JADX WARN: Code duplicated, block: B:55:0x0166  */
    /* JADX WARN: Code duplicated, block: B:59:0x0174  */
    /* JADX WARN: Code duplicated, block: B:62:0x019a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0208  */
    /* JADX WARN: Code duplicated, block: B:85:0x020d A[PHI: r0 r1 r2 r3 r6 r8 r12
  0x020d: PHI (r0v9 l700) = (r0v8 l700), (r0v0 l700) binds: [B:83:0x020a, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r1v16 kvf) = (r1v14 kvf), (r1v17 kvf) binds: [B:83:0x020a, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r2v17 boolean) = (r2v15 boolean), (r2v18 boolean) binds: [B:83:0x020a, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r3v11 long) = (r3v9 long), (r3v12 long) binds: [B:83:0x020a, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r6v13 nea$a) = (r6v11 nea$a), (r6v15 nea$a) binds: [B:83:0x020a, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r8v7 v600) = (r8v4 v600), (r8v9 v600) binds: [B:83:0x020a, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r12v15 lvw) = (r12v13 lvw), (r12v16 lvw) binds: [B:83:0x020a, B:17:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0213  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x023a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0240  */
    /* JADX WARN: Code duplicated, block: B:96:0x0246  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [y9a] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v19, types: [sm3, yiv] */
    public final Object b(lvw lvwVar, long j, String str, boolean z, v600 v600Var, kvf kvfVar, yk6 yk6Var) {
        d700 d700Var;
        kvf kvfVar2;
        lvw lvwVar2;
        Object obj;
        boolean z2;
        v600 v600Var2;
        long j2;
        l700 l700Var;
        Throwable thB;
        nea.a aVar;
        List<Integer> trailIds;
        ArrayList arrayList;
        Object objK0;
        lvw lvwVar3;
        v600 v600Var3;
        kvf kvfVar3;
        nea.a aVar2;
        Long l;
        l700 l700Var2;
        List trails;
        nea.a aVar3;
        kvf kvfVar4;
        Iterator o1dVar;
        v600 v600Var4;
        l700 l700Var3;
        List<ec00> trails2;
        ?? arrayList2;
        Object objSend;
        Long canonicalId;
        ec00 ec00Var;
        nea.a.b pageInfo;
        Object objA;
        v600 v600Var5;
        l700 l700Var4;
        kvf kvfVar5;
        lvw lvwVar4;
        nea.a.b pageInfo2;
        String nextCursor;
        Object objB;
        l700 l700Var5 = this;
        if (yk6Var instanceof d700) {
            d700Var = (d700) yk6Var;
            int i = d700Var.q;
            if ((i & Level.ALL_INT) != 0) {
                d700Var.q = i - Level.ALL_INT;
            } else {
                d700Var = new d700(l700Var5, yk6Var);
            }
        } else {
            d700Var = new d700(l700Var5, yk6Var);
        }
        d700 d700Var2 = d700Var;
        Object obj2 = d700Var2.o;
        Object obj3 = vo6.COROUTINE_SUSPENDED;
        int i2 = d700Var2.q;
        w600 w600Var = w600.a;
        switch (i2) {
            case 0:
                hzg.W(obj2);
                if (str != null || z) {
                    h700 h700Var = new h700(this, j, str, null);
                    l700 l700Var6 = this;
                    d700Var2.h = lvwVar;
                    d700Var2.i = v600Var;
                    d700Var2.j = kvfVar;
                    d700Var2.m = j;
                    d700Var2.n = z;
                    d700Var2.q = 1;
                    Object objB2 = l700Var6.a.b(h700Var, d700Var2);
                    if (objB2 != obj3) {
                        kvfVar2 = kvfVar;
                        lvwVar2 = lvwVar;
                        obj = objB2;
                        z2 = z;
                        v600Var2 = v600Var;
                        j2 = j;
                        l700Var = l700Var6;
                        thB = gct.b(obj);
                        if (thB == null) {
                            tfj.k(lvwVar2.d, "TrailDownloader", d6e.i(j2, "Failed to download trails for area "), thB, null, null, 24);
                            return w600Var;
                        }
                        aVar = (nea.a) obj;
                        l700Var2 = l700Var;
                        if (z2) {
                            trailIds = aVar.getTrailIds();
                            if (trailIds != null) {
                                arrayList = new ArrayList();
                                for (Integer num : trailIds) {
                                    if (num != null) {
                                        l = new Long(num.intValue());
                                    } else {
                                        l = null;
                                    }
                                    if (l != null) {
                                        arrayList.add(l);
                                    }
                                    lvwVar2 = lvwVar2;
                                }
                            } else {
                                arrayList = null;
                            }
                            lvwVar2 = lvwVar2;
                            l700Var2 = l700Var;
                            if (arrayList != null) {
                                d700Var2.h = lvwVar2;
                                d700Var2.i = v600Var2;
                                d700Var2.j = kvfVar2;
                                d700Var2.k = aVar;
                                d700Var2.m = j2;
                                d700Var2.n = z2;
                                d700Var2.q = 2;
                                hqe hqeVar = l700Var.f;
                                objK0 = ln1.K0(hqeVar.b, new b22((Object) arrayList, (Object) hqeVar, j2, (Continuation) null, (byte) 3), d700Var2);
                                if (objK0 != vo6.COROUTINE_SUSPENDED) {
                                    objK0 = Unit.a;
                                }
                                if (objK0 != obj3) {
                                    lvwVar3 = lvwVar2;
                                    v600Var3 = v600Var2;
                                    kvfVar3 = kvfVar2;
                                    aVar2 = aVar;
                                    l700Var3 = l700Var;
                                    aVar = aVar2;
                                    kvfVar2 = kvfVar3;
                                    v600Var2 = v600Var3;
                                    lvwVar2 = lvwVar3;
                                    l700Var2 = l700Var3;
                                }
                            }
                        }
                        trails = aVar.getTrails();
                        if (trails == null) {
                            tfj.k(lvwVar2.d, "TrailDownloader", d6e.i(j2, "Failed to download trails for area "), null, null, null, 28);
                            return w600Var;
                        }
                        v600 v600Var6 = v600Var2;
                        aVar3 = aVar;
                        kvfVar4 = kvfVar2;
                        o1dVar = new o1d(new p1d(new rz4(trails, (byte) 0), false, new ftu((byte) 14)));
                        v600Var4 = v600Var6;
                        l700Var5 = l700Var2;
                        while (o1dVar.hasNext()) {
                            ec00Var = (ec00) o1dVar.next();
                            d700Var2.h = lvwVar2;
                            d700Var2.i = v600Var4;
                            d700Var2.j = kvfVar4;
                            d700Var2.k = aVar3;
                            d700Var2.l = o1dVar;
                            d700Var2.m = j2;
                            d700Var2.n = z2;
                            d700Var2.q = 3;
                            if (l700Var5.c(lvwVar2, ec00Var, d700Var2) == obj3) {
                            }
                        }
                        trails2 = aVar3.getTrails();
                        if (trails2 != null) {
                            arrayList2 = new ArrayList();
                            for (ec00 ec00Var2 : trails2) {
                                if (ec00Var2 != null) {
                                    canonicalId = ec00Var2.getCanonicalId();
                                } else {
                                    canonicalId = null;
                                }
                                if (canonicalId != null) {
                                    arrayList2.add(canonicalId);
                                }
                            }
                        } else {
                            arrayList2 = 0;
                        }
                        if (arrayList2 == 0) {
                            arrayList2 = y9a.b;
                        }
                        d700Var2.h = lvwVar2;
                        d700Var2.i = v600Var4;
                        d700Var2.j = kvfVar4;
                        d700Var2.k = aVar3;
                        d700Var2.l = null;
                        d700Var2.m = j2;
                        d700Var2.n = z2;
                        d700Var2.q = 4;
                        objSend = ((sm3) kvfVar4.b).send(arrayList2, d700Var2);
                        if (objSend != vo6.COROUTINE_SUSPENDED) {
                            objSend = Unit.a;
                        }
                        if (objSend != obj3) {
                            pageInfo = aVar3.getPageInfo();
                            if (pageInfo != null) {
                                d700Var2.h = lvwVar2;
                                d700Var2.i = v600Var4;
                                d700Var2.j = kvfVar4;
                                d700Var2.k = aVar3;
                                d700Var2.l = pageInfo;
                                d700Var2.m = j2;
                                d700Var2.n = z2;
                                d700Var2.q = 5;
                                u9p u9pVar = (u9p) v600Var4;
                                objA = u9pVar.a(pageInfo, d700Var2);
                                l700Var4 = l700Var5;
                                v600Var5 = u9pVar;
                                if (objA != obj3) {
                                    kvfVar5 = kvfVar4;
                                    lvwVar4 = lvwVar2;
                                    if (Intrinsics.f(pageInfo.getHasNextPage(), Boolean.TRUE)) {
                                        pageInfo2 = aVar3.getPageInfo();
                                        if (pageInfo2 != null) {
                                            nextCursor = pageInfo2.getNextCursor();
                                        } else {
                                            nextCursor = null;
                                        }
                                        d700Var2.h = null;
                                        d700Var2.i = null;
                                        d700Var2.j = null;
                                        d700Var2.k = null;
                                        d700Var2.l = null;
                                        d700Var2.m = j2;
                                        d700Var2.n = z2;
                                        d700Var2.q = 6;
                                        objB = l700Var4.b(lvwVar4, j2, nextCursor, false, v600Var5, kvfVar5, d700Var2);
                                        if (objB != obj3) {
                                            return objB;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return obj3;
                }
                return y600.a;
            case 1:
                z2 = d700Var2.n;
                j2 = d700Var2.m;
                kvfVar2 = d700Var2.j;
                v600Var2 = d700Var2.i;
                lvwVar2 = d700Var2.h;
                hzg.W(obj2);
                obj = ((gct) obj2).b;
                l700Var = l700Var5;
                thB = gct.b(obj);
                if (thB == null) {
                    tfj.k(lvwVar2.d, "TrailDownloader", d6e.i(j2, "Failed to download trails for area "), thB, null, null, 24);
                    return w600Var;
                }
                aVar = (nea.a) obj;
                l700Var2 = l700Var;
                if (z2) {
                    trailIds = aVar.getTrailIds();
                    if (trailIds != null) {
                        arrayList = new ArrayList();
                        while (r13.hasNext()) {
                            if (num != null) {
                                l = new Long(num.intValue());
                            } else {
                                l = null;
                            }
                            if (l != null) {
                                arrayList.add(l);
                            }
                            lvwVar2 = lvwVar2;
                        }
                    } else {
                        arrayList = null;
                    }
                    lvwVar2 = lvwVar2;
                    l700Var2 = l700Var;
                    if (arrayList != null) {
                        d700Var2.h = lvwVar2;
                        d700Var2.i = v600Var2;
                        d700Var2.j = kvfVar2;
                        d700Var2.k = aVar;
                        d700Var2.m = j2;
                        d700Var2.n = z2;
                        d700Var2.q = 2;
                        hqe hqeVar2 = l700Var.f;
                        objK0 = ln1.K0(hqeVar2.b, new b22((Object) arrayList, (Object) hqeVar2, j2, (Continuation) null, (byte) 3), d700Var2);
                        if (objK0 != vo6.COROUTINE_SUSPENDED) {
                            objK0 = Unit.a;
                        }
                        if (objK0 != obj3) {
                            lvwVar3 = lvwVar2;
                            v600Var3 = v600Var2;
                            kvfVar3 = kvfVar2;
                            aVar2 = aVar;
                            l700Var3 = l700Var;
                            aVar = aVar2;
                            kvfVar2 = kvfVar3;
                            v600Var2 = v600Var3;
                            lvwVar2 = lvwVar3;
                            l700Var2 = l700Var3;
                        }
                    }
                    return obj3;
                }
                trails = aVar.getTrails();
                if (trails == null) {
                    tfj.k(lvwVar2.d, "TrailDownloader", d6e.i(j2, "Failed to download trails for area "), null, null, null, 28);
                    return w600Var;
                }
                v600 v600Var7 = v600Var2;
                aVar3 = aVar;
                kvfVar4 = kvfVar2;
                o1dVar = new o1d(new p1d(new rz4(trails, (byte) 0), false, new ftu((byte) 14)));
                v600Var4 = v600Var7;
                l700Var5 = l700Var2;
                while (o1dVar.hasNext()) {
                    ec00Var = (ec00) o1dVar.next();
                    d700Var2.h = lvwVar2;
                    d700Var2.i = v600Var4;
                    d700Var2.j = kvfVar4;
                    d700Var2.k = aVar3;
                    d700Var2.l = o1dVar;
                    d700Var2.m = j2;
                    d700Var2.n = z2;
                    d700Var2.q = 3;
                    if (l700Var5.c(lvwVar2, ec00Var, d700Var2) == obj3) {
                        return obj3;
                    }
                }
                trails2 = aVar3.getTrails();
                if (trails2 != null) {
                    arrayList2 = new ArrayList();
                    while (r5.hasNext()) {
                        if (ec00Var2 != null) {
                            canonicalId = ec00Var2.getCanonicalId();
                        } else {
                            canonicalId = null;
                        }
                        if (canonicalId != null) {
                            arrayList2.add(canonicalId);
                        }
                    }
                } else {
                    arrayList2 = 0;
                }
                if (arrayList2 == 0) {
                    arrayList2 = y9a.b;
                }
                d700Var2.h = lvwVar2;
                d700Var2.i = v600Var4;
                d700Var2.j = kvfVar4;
                d700Var2.k = aVar3;
                d700Var2.l = null;
                d700Var2.m = j2;
                d700Var2.n = z2;
                d700Var2.q = 4;
                objSend = ((sm3) kvfVar4.b).send(arrayList2, d700Var2);
                if (objSend != vo6.COROUTINE_SUSPENDED) {
                    objSend = Unit.a;
                }
                if (objSend != obj3) {
                    pageInfo = aVar3.getPageInfo();
                    if (pageInfo != null) {
                        d700Var2.h = lvwVar2;
                        d700Var2.i = v600Var4;
                        d700Var2.j = kvfVar4;
                        d700Var2.k = aVar3;
                        d700Var2.l = pageInfo;
                        d700Var2.m = j2;
                        d700Var2.n = z2;
                        d700Var2.q = 5;
                        u9p u9pVar2 = (u9p) v600Var4;
                        objA = u9pVar2.a(pageInfo, d700Var2);
                        l700Var4 = l700Var5;
                        v600Var5 = u9pVar2;
                        if (objA != obj3) {
                            kvfVar5 = kvfVar4;
                            lvwVar4 = lvwVar2;
                            if (Intrinsics.f(pageInfo.getHasNextPage(), Boolean.TRUE)) {
                                pageInfo2 = aVar3.getPageInfo();
                                if (pageInfo2 != null) {
                                    nextCursor = pageInfo2.getNextCursor();
                                } else {
                                    nextCursor = null;
                                }
                                d700Var2.h = null;
                                d700Var2.i = null;
                                d700Var2.j = null;
                                d700Var2.k = null;
                                d700Var2.l = null;
                                d700Var2.m = j2;
                                d700Var2.n = z2;
                                d700Var2.q = 6;
                                objB = l700Var4.b(lvwVar4, j2, nextCursor, false, v600Var5, kvfVar5, d700Var2);
                                if (objB != obj3) {
                                    return objB;
                                }
                            }
                        }
                    }
                    return y600.a;
                }
                return obj3;
            case 2:
                z2 = d700Var2.n;
                j2 = d700Var2.m;
                aVar2 = d700Var2.k;
                kvfVar3 = d700Var2.j;
                v600Var3 = d700Var2.i;
                lvwVar3 = d700Var2.h;
                hzg.W(obj2);
                l700Var3 = l700Var5;
                aVar = aVar2;
                kvfVar2 = kvfVar3;
                v600Var2 = v600Var3;
                lvwVar2 = lvwVar3;
                l700Var2 = l700Var3;
                trails = aVar.getTrails();
                if (trails == null) {
                    tfj.k(lvwVar2.d, "TrailDownloader", d6e.i(j2, "Failed to download trails for area "), null, null, null, 28);
                    return w600Var;
                }
                v600 v600Var8 = v600Var2;
                aVar3 = aVar;
                kvfVar4 = kvfVar2;
                o1dVar = new o1d(new p1d(new rz4(trails, (byte) 0), false, new ftu((byte) 14)));
                v600Var4 = v600Var8;
                l700Var5 = l700Var2;
                while (o1dVar.hasNext()) {
                    ec00Var = (ec00) o1dVar.next();
                    d700Var2.h = lvwVar2;
                    d700Var2.i = v600Var4;
                    d700Var2.j = kvfVar4;
                    d700Var2.k = aVar3;
                    d700Var2.l = o1dVar;
                    d700Var2.m = j2;
                    d700Var2.n = z2;
                    d700Var2.q = 3;
                    if (l700Var5.c(lvwVar2, ec00Var, d700Var2) == obj3) {
                        return obj3;
                    }
                }
                trails2 = aVar3.getTrails();
                if (trails2 != null) {
                    arrayList2 = new ArrayList();
                    while (r5.hasNext()) {
                        if (ec00Var2 != null) {
                            canonicalId = ec00Var2.getCanonicalId();
                        } else {
                            canonicalId = null;
                        }
                        if (canonicalId != null) {
                            arrayList2.add(canonicalId);
                        }
                    }
                } else {
                    arrayList2 = 0;
                }
                if (arrayList2 == 0) {
                    arrayList2 = y9a.b;
                }
                d700Var2.h = lvwVar2;
                d700Var2.i = v600Var4;
                d700Var2.j = kvfVar4;
                d700Var2.k = aVar3;
                d700Var2.l = null;
                d700Var2.m = j2;
                d700Var2.n = z2;
                d700Var2.q = 4;
                objSend = ((sm3) kvfVar4.b).send(arrayList2, d700Var2);
                if (objSend != vo6.COROUTINE_SUSPENDED) {
                    objSend = Unit.a;
                }
                if (objSend != obj3) {
                    pageInfo = aVar3.getPageInfo();
                    if (pageInfo != null) {
                        d700Var2.h = lvwVar2;
                        d700Var2.i = v600Var4;
                        d700Var2.j = kvfVar4;
                        d700Var2.k = aVar3;
                        d700Var2.l = pageInfo;
                        d700Var2.m = j2;
                        d700Var2.n = z2;
                        d700Var2.q = 5;
                        u9p u9pVar3 = (u9p) v600Var4;
                        objA = u9pVar3.a(pageInfo, d700Var2);
                        l700Var4 = l700Var5;
                        v600Var5 = u9pVar3;
                        if (objA != obj3) {
                            kvfVar5 = kvfVar4;
                            lvwVar4 = lvwVar2;
                            if (Intrinsics.f(pageInfo.getHasNextPage(), Boolean.TRUE)) {
                                pageInfo2 = aVar3.getPageInfo();
                                if (pageInfo2 != null) {
                                    nextCursor = pageInfo2.getNextCursor();
                                } else {
                                    nextCursor = null;
                                }
                                d700Var2.h = null;
                                d700Var2.i = null;
                                d700Var2.j = null;
                                d700Var2.k = null;
                                d700Var2.l = null;
                                d700Var2.m = j2;
                                d700Var2.n = z2;
                                d700Var2.q = 6;
                                objB = l700Var4.b(lvwVar4, j2, nextCursor, false, v600Var5, kvfVar5, d700Var2);
                                if (objB != obj3) {
                                    return objB;
                                }
                            }
                        }
                    }
                    return y600.a;
                }
                return obj3;
            case 3:
                z2 = d700Var2.n;
                j2 = d700Var2.m;
                o1dVar = (Iterator) d700Var2.l;
                aVar3 = d700Var2.k;
                kvf kvfVar6 = d700Var2.j;
                v600 v600Var9 = d700Var2.i;
                lvwVar2 = d700Var2.h;
                hzg.W(obj2);
                kvfVar4 = kvfVar6;
                v600Var4 = v600Var9;
                l700Var5 = l700Var5;
                while (o1dVar.hasNext()) {
                    ec00Var = (ec00) o1dVar.next();
                    d700Var2.h = lvwVar2;
                    d700Var2.i = v600Var4;
                    d700Var2.j = kvfVar4;
                    d700Var2.k = aVar3;
                    d700Var2.l = o1dVar;
                    d700Var2.m = j2;
                    d700Var2.n = z2;
                    d700Var2.q = 3;
                    if (l700Var5.c(lvwVar2, ec00Var, d700Var2) == obj3) {
                        return obj3;
                    }
                }
                trails2 = aVar3.getTrails();
                if (trails2 != null) {
                    arrayList2 = new ArrayList();
                    while (r5.hasNext()) {
                        if (ec00Var2 != null) {
                            canonicalId = ec00Var2.getCanonicalId();
                        } else {
                            canonicalId = null;
                        }
                        if (canonicalId != null) {
                            arrayList2.add(canonicalId);
                        }
                    }
                } else {
                    arrayList2 = 0;
                }
                if (arrayList2 == 0) {
                    arrayList2 = y9a.b;
                }
                d700Var2.h = lvwVar2;
                d700Var2.i = v600Var4;
                d700Var2.j = kvfVar4;
                d700Var2.k = aVar3;
                d700Var2.l = null;
                d700Var2.m = j2;
                d700Var2.n = z2;
                d700Var2.q = 4;
                objSend = ((sm3) kvfVar4.b).send(arrayList2, d700Var2);
                if (objSend != vo6.COROUTINE_SUSPENDED) {
                    objSend = Unit.a;
                }
                if (objSend != obj3) {
                    pageInfo = aVar3.getPageInfo();
                    if (pageInfo != null) {
                        d700Var2.h = lvwVar2;
                        d700Var2.i = v600Var4;
                        d700Var2.j = kvfVar4;
                        d700Var2.k = aVar3;
                        d700Var2.l = pageInfo;
                        d700Var2.m = j2;
                        d700Var2.n = z2;
                        d700Var2.q = 5;
                        u9p u9pVar4 = (u9p) v600Var4;
                        objA = u9pVar4.a(pageInfo, d700Var2);
                        l700Var4 = l700Var5;
                        v600Var5 = u9pVar4;
                        if (objA != obj3) {
                            kvfVar5 = kvfVar4;
                            lvwVar4 = lvwVar2;
                            if (Intrinsics.f(pageInfo.getHasNextPage(), Boolean.TRUE)) {
                                pageInfo2 = aVar3.getPageInfo();
                                if (pageInfo2 != null) {
                                    nextCursor = pageInfo2.getNextCursor();
                                } else {
                                    nextCursor = null;
                                }
                                d700Var2.h = null;
                                d700Var2.i = null;
                                d700Var2.j = null;
                                d700Var2.k = null;
                                d700Var2.l = null;
                                d700Var2.m = j2;
                                d700Var2.n = z2;
                                d700Var2.q = 6;
                                objB = l700Var4.b(lvwVar4, j2, nextCursor, false, v600Var5, kvfVar5, d700Var2);
                                if (objB != obj3) {
                                    return objB;
                                }
                            }
                        }
                    }
                    return y600.a;
                }
                return obj3;
            case 4:
                z2 = d700Var2.n;
                j2 = d700Var2.m;
                nea.a aVar4 = d700Var2.k;
                kvf kvfVar7 = d700Var2.j;
                v600Var4 = d700Var2.i;
                lvw lvwVar5 = d700Var2.h;
                hzg.W(obj2);
                kvfVar4 = kvfVar7;
                lvwVar2 = lvwVar5;
                aVar3 = aVar4;
                pageInfo = aVar3.getPageInfo();
                if (pageInfo != null) {
                    d700Var2.h = lvwVar2;
                    d700Var2.i = v600Var4;
                    d700Var2.j = kvfVar4;
                    d700Var2.k = aVar3;
                    d700Var2.l = pageInfo;
                    d700Var2.m = j2;
                    d700Var2.n = z2;
                    d700Var2.q = 5;
                    u9p u9pVar5 = (u9p) v600Var4;
                    objA = u9pVar5.a(pageInfo, d700Var2);
                    l700Var4 = l700Var5;
                    v600Var5 = u9pVar5;
                    if (objA != obj3) {
                        kvfVar5 = kvfVar4;
                        lvwVar4 = lvwVar2;
                        if (Intrinsics.f(pageInfo.getHasNextPage(), Boolean.TRUE)) {
                            pageInfo2 = aVar3.getPageInfo();
                            if (pageInfo2 != null) {
                                nextCursor = pageInfo2.getNextCursor();
                            } else {
                                nextCursor = null;
                            }
                            d700Var2.h = null;
                            d700Var2.i = null;
                            d700Var2.j = null;
                            d700Var2.k = null;
                            d700Var2.l = null;
                            d700Var2.m = j2;
                            d700Var2.n = z2;
                            d700Var2.q = 6;
                            objB = l700Var4.b(lvwVar4, j2, nextCursor, false, v600Var5, kvfVar5, d700Var2);
                            if (objB != obj3) {
                                return objB;
                            }
                        }
                    }
                    return obj3;
                }
                return y600.a;
            case 5:
                z2 = d700Var2.n;
                j2 = d700Var2.m;
                pageInfo = (nea.a.b) d700Var2.l;
                aVar3 = d700Var2.k;
                kvf kvfVar8 = d700Var2.j;
                v600 v600Var10 = d700Var2.i;
                lvwVar2 = d700Var2.h;
                hzg.W(obj2);
                kvfVar4 = kvfVar8;
                l700Var4 = l700Var5;
                v600Var5 = v600Var10;
                kvfVar5 = kvfVar4;
                lvwVar4 = lvwVar2;
                if (Intrinsics.f(pageInfo.getHasNextPage(), Boolean.TRUE)) {
                    pageInfo2 = aVar3.getPageInfo();
                    if (pageInfo2 != null) {
                        nextCursor = pageInfo2.getNextCursor();
                    } else {
                        nextCursor = null;
                    }
                    d700Var2.h = null;
                    d700Var2.i = null;
                    d700Var2.j = null;
                    d700Var2.k = null;
                    d700Var2.l = null;
                    d700Var2.m = j2;
                    d700Var2.n = z2;
                    d700Var2.q = 6;
                    objB = l700Var4.b(lvwVar4, j2, nextCursor, false, v600Var5, kvfVar5, d700Var2);
                    if (objB != obj3) {
                        return obj3;
                    }
                    return objB;
                }
                return y600.a;
            case 6:
                hzg.W(obj2);
                return obj2;
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0090 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #1 {all -> 0x00a7, blocks: (B:29:0x008a, B:31:0x0090), top: B:51:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00bd, please report this as an issue */
    public final Object c(lvw lvwVar, ec00 ec00Var, yk6 yk6Var) {
        j700 j700Var;
        ec00 ec00Var2;
        Long canonicalId;
        ec00 ec00Var3;
        long jLongValue;
        k3l k3lVar;
        Throwable thB;
        if (yk6Var instanceof j700) {
            j700Var = (j700) yk6Var;
            int i = j700Var.l;
            if ((i & Level.ALL_INT) != 0) {
                j700Var.l = i - Level.ALL_INT;
            } else {
                j700Var = new j700(this, yk6Var);
            }
        } else {
            j700Var = new j700(this, yk6Var);
        }
        Object obj = j700Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = j700Var.l;
        Object fctVar = null;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                ect ectVar = gct.c;
                tfj.b(lvwVar.d, "TrailDownloader", "Downloaded trail " + ec00Var.getName() + ", attempting to write to UserDatabase", null, 12);
                f2w f2wVar = this.e;
                Set setB = luv.b(new jc00(ec00Var, ii00.b));
                j700Var.h = lvwVar;
                j700Var.i = ec00Var;
                j700Var.l = 1;
                if (f2wVar.G(lvwVar, setB, j700Var) != vo6Var) {
                    ec00Var2 = ec00Var;
                    canonicalId = ec00Var2.getCanonicalId();
                    if (canonicalId != null) {
                        jLongValue = canonicalId.longValue();
                        k3lVar = this.g;
                        j700Var.h = lvwVar;
                        j700Var.i = ec00Var2;
                        j700Var.l = 2;
                        if (k3lVar.p(jLongValue, j700Var) != vo6Var) {
                            ec00Var3 = ec00Var2;
                            fctVar = Unit.a;
                        }
                    } else {
                        ec00Var3 = ec00Var2;
                    }
                    ect ectVar2 = gct.c;
                }
                return vo6Var;
            } catch (Throwable th) {
                th = th;
                ec00Var2 = ec00Var;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
                ec00Var3 = ec00Var2;
                thB = gct.b(fctVar);
                if (thB != null) {
                    tfj.h(lvwVar.d, "TrailDownloader", "Problem storing trail " + ec00Var3.getCanonicalId(), thB, null, null, 24);
                }
                return Unit.a;
            }
        }
        if (i2 == 1) {
            ec00 ec00Var4 = j700Var.i;
            lvw lvwVar2 = j700Var.h;
            try {
                hzg.W(obj);
                ec00Var2 = ec00Var4;
                lvwVar = lvwVar2;
                try {
                    canonicalId = ec00Var2.getCanonicalId();
                    if (canonicalId != null) {
                        jLongValue = canonicalId.longValue();
                        k3lVar = this.g;
                        j700Var.h = lvwVar;
                        j700Var.i = ec00Var2;
                        j700Var.l = 2;
                        if (k3lVar.p(jLongValue, j700Var) != vo6Var) {
                            ec00Var3 = ec00Var2;
                            fctVar = Unit.a;
                        }
                        return vo6Var;
                    }
                    ec00Var3 = ec00Var2;
                    ect ectVar4 = gct.c;
                } catch (Throwable th2) {
                    th = th2;
                    ect ectVar5 = gct.c;
                    fctVar = new fct(th);
                    ec00Var3 = ec00Var2;
                }
            } catch (Throwable th3) {
                th = th3;
                ec00Var2 = ec00Var4;
                lvwVar = lvwVar2;
                ect ectVar6 = gct.c;
                fctVar = new fct(th);
                ec00Var3 = ec00Var2;
                thB = gct.b(fctVar);
                if (thB != null) {
                    tfj.h(lvwVar.d, "TrailDownloader", "Problem storing trail " + ec00Var3.getCanonicalId(), thB, null, null, 24);
                }
                return Unit.a;
            }
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ec00Var3 = j700Var.i;
            lvwVar = j700Var.h;
            try {
                hzg.W(obj);
                fctVar = Unit.a;
                ect ectVar7 = gct.c;
            } catch (Throwable th4) {
                th = th4;
                ec00Var2 = ec00Var3;
                ect ectVar8 = gct.c;
                fctVar = new fct(th);
                ec00Var3 = ec00Var2;
            }
        }
        thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h(lvwVar.d, "TrailDownloader", "Problem storing trail " + ec00Var3.getCanonicalId(), thB, null, null, 24);
        }
        return Unit.a;
    }
}
