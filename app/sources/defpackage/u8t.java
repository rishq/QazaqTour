package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.MapIdentifier;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u8t {
    public final dc8 a;
    public final xyb b;
    public final io6 c;

    public u8t(dc8 dc8Var, xyb xybVar, io6 io6Var) {
        dc8Var.getClass();
        io6Var.getClass();
        this.a = dc8Var;
        this.b = xybVar;
        this.c = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        if (r12 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.Long r11, defpackage.yk6 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.p8t
            if (r0 == 0) goto L13
            r0 = r12
            p8t r0 = (defpackage.p8t) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            p8t r0 = new p8t
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2b
            defpackage.hzg.W(r12)
            goto L6c
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r5
        L31:
            defpackage.hzg.W(r12)
            goto L52
        L35:
            defpackage.hzg.W(r12)
            if (r11 == 0) goto L6f
            long r6 = r11.longValue()
            r8 = 0
            int r12 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r12 > 0) goto L45
            goto L6f
        L45:
            long r11 = r11.longValue()
            r0.j = r4
            java.lang.Object r12 = r10.d(r11, r0)
            if (r12 != r1) goto L52
            goto L6b
        L52:
            r11 = r12
            java.util.List r11 = (java.util.List) r11
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto L5e
            goto L5f
        L5e:
            r12 = r5
        L5f:
            java.util.List r12 = (java.util.List) r12
            if (r12 == 0) goto L6f
            r0.j = r3
            java.lang.Object r12 = r10.b(r12, r0)
            if (r12 != r1) goto L6c
        L6b:
            return r1
        L6c:
            java.lang.Long r12 = (java.lang.Long) r12
            return r12
        L6f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8t.a(java.lang.Long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(List list, yk6 yk6Var) {
        q8t q8tVar;
        if (yk6Var instanceof q8t) {
            q8tVar = (q8t) yk6Var;
            int i = q8tVar.k;
            if ((i & Level.ALL_INT) != 0) {
                q8tVar.k = i - Level.ALL_INT;
            } else {
                q8tVar = new q8t(this, yk6Var);
            }
        } else {
            q8tVar = new q8t(this, yk6Var);
        }
        Object objM = q8tVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q8tVar.k;
        if (i2 == 0) {
            hzg.W(objM);
            ycd ycdVarD = this.b.e().d();
            q8tVar.h = list;
            q8tVar.k = 1;
            objM = cn3.M(ycdVarD, q8tVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = q8tVar.h;
            hzg.W(objM);
        }
        Map map = (Map) objM;
        for (Object obj : list) {
            List list2 = (List) map.get(b40.c.m29boximpl(b40.c.m30constructorimpl(((Number) obj).longValue())));
            if (list2 != null && (!list2.isEmpty())) {
                return obj;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(x17 x17Var, yk6 yk6Var) {
        r8t r8tVar;
        if (yk6Var instanceof r8t) {
            r8tVar = (r8t) yk6Var;
            int i = r8tVar.k;
            if ((i & Level.ALL_INT) != 0) {
                r8tVar.k = i - Level.ALL_INT;
            } else {
                r8tVar = new r8t(this, yk6Var);
            }
        } else {
            r8tVar = new r8t(this, yk6Var);
        }
        Object objE = r8tVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = r8tVar.k;
        if (i2 == 0) {
            hzg.W(objE);
            if (x17Var == null || !(x17Var instanceof x17)) {
                k530.a();
                return null;
            }
            Long trailRemoteId = x17Var.a.getTrailRemoteId();
            r8tVar.h = x17Var;
            r8tVar.k = 1;
            objE = e(trailRemoteId, r8tVar);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x17Var = r8tVar.h;
            hzg.W(objE);
        }
        MapIdentifier mapIdentifier = (MapIdentifier) objE;
        return mapIdentifier == null ? x17Var.a : mapIdentifier;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(long j, yk6 yk6Var) {
        s8t s8tVar;
        List list;
        if (yk6Var instanceof s8t) {
            s8tVar = (s8t) yk6Var;
            int i = s8tVar.l;
            if ((i & Level.ALL_INT) != 0) {
                s8tVar.l = i - Level.ALL_INT;
            } else {
                s8tVar = new s8t(this, yk6Var);
            }
        } else {
            s8tVar = new s8t(this, yk6Var);
        }
        Object objO = s8tVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = s8tVar.l;
        dc8 dc8Var = this.a;
        if (i2 == 0) {
            hzg.W(objO);
            dgd dgdVarF = mwr.F(dc8Var.a, false, new String[]{"table_join_park_to_trail"}, new ub8(j, (byte) 6));
            s8tVar.h = j;
            s8tVar.l = 1;
            objO = cn3.O(dgdVarF, s8tVar);
            if (objO != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            j = s8tVar.h;
            hzg.W(objO);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = s8tVar.i;
            hzg.W(objO);
        }
        return CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.s0(list, (List) objO)));
        List list2 = (List) objO;
        if (list2 == null) {
            list2 = y9a.b;
        }
        s8tVar.i = list2;
        s8tVar.h = j;
        s8tVar.l = 2;
        Object objZ0 = khg.z0(dc8Var.a, true, false, new n9(j, (byte) 29), s8tVar);
        if (objZ0 != vo6Var) {
            List list3 = list2;
            objO = objZ0;
            list = list3;
            return CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.s0(list, (List) objO)));
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Long l, yk6 yk6Var) {
        t8t t8tVar;
        if (yk6Var instanceof t8t) {
            t8tVar = (t8t) yk6Var;
            int i = t8tVar.k;
            if ((i & Level.ALL_INT) != 0) {
                t8tVar.k = i - Level.ALL_INT;
            } else {
                t8tVar = new t8t(this, yk6Var);
            }
        } else {
            t8tVar = new t8t(this, yk6Var);
        }
        Object objK0 = t8tVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t8tVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            g5t g5tVar = new g5t((Object) this, (Object) l, continuation, (byte) 2);
            t8tVar.h = l;
            t8tVar.k = 1;
            objK0 = ln1.K0(this.c, g5tVar, t8tVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l = t8tVar.h;
            hzg.W(objK0);
        }
        Long l2 = (Long) objK0;
        if (l2 == null) {
            return null;
        }
        long jLongValue = l2.longValue();
        y.a("ResolveCurrentDownloadableIdentifier", "Resolved parent download identifier " + jLongValue + " for trail " + l);
        return new MapIdentifier(null, new Long(jLongValue), null, null, 8, null);
    }
}
