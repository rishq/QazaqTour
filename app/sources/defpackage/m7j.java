package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.db.database.user.UserDatabase;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m7j {
    public final xgt a;
    public final iht b;
    public final qht c;
    public final ynt d;
    public final vnt e;
    public final nht f;
    public final rnt g;
    public final eot h;
    public final ygt i;
    public final zgt j;
    public final wgt k;
    public final gqt l;
    public final gqt m;
    public final ab5 n;
    public final UserDatabase o;

    public m7j(xgt xgtVar, iht ihtVar, qht qhtVar, ynt yntVar, vnt vntVar, nht nhtVar, rnt rntVar, eot eotVar, ygt ygtVar, zgt zgtVar, wgt wgtVar, gqt gqtVar, gqt gqtVar2, ab5 ab5Var, UserDatabase userDatabase) {
        xgtVar.getClass();
        ihtVar.getClass();
        qhtVar.getClass();
        yntVar.getClass();
        vntVar.getClass();
        nhtVar.getClass();
        rntVar.getClass();
        eotVar.getClass();
        ygtVar.getClass();
        zgtVar.getClass();
        wgtVar.getClass();
        gqtVar.getClass();
        gqtVar2.getClass();
        ab5Var.getClass();
        userDatabase.getClass();
        this.a = xgtVar;
        this.b = ihtVar;
        this.c = qhtVar;
        this.d = yntVar;
        this.e = vntVar;
        this.f = nhtVar;
        this.g = rntVar;
        this.h = eotVar;
        this.i = ygtVar;
        this.j = zgtVar;
        this.k = wgtVar;
        this.l = gqtVar;
        this.m = gqtVar2;
        this.n = ab5Var;
        this.o = userDatabase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (r8 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r6, defpackage.yk6 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.c7j
            if (r0 == 0) goto L13
            r0 = r8
            c7j r0 = (defpackage.c7j) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            c7j r0 = new c7j
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r8)
            goto L5a
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L31:
            long r6 = r0.h
            defpackage.hzg.W(r8)
            goto L47
        L37:
            defpackage.hzg.W(r8)
            r0.h = r6
            r0.k = r4
            ygt r8 = r5.i
            java.lang.Object r8 = r8.c(r6, r0)
            if (r8 != r1) goto L47
            goto L59
        L47:
            h8h r8 = (defpackage.h8h) r8
            if (r8 == 0) goto L61
            hht r8 = r8.a
            r0.h = r6
            r0.k = r3
            wgt r5 = r5.k
            java.lang.Object r8 = r5.g(r8, r0)
            if (r8 != r1) goto L5a
        L59:
            return r1
        L5a:
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            goto L62
        L61:
            r5 = 0
        L62:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7j.a(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(het hetVar, yk6 yk6Var) {
        d7j d7jVar;
        long jLongValue;
        long j;
        if (yk6Var instanceof d7j) {
            d7jVar = (d7j) yk6Var;
            int i = d7jVar.l;
            if ((i & Level.ALL_INT) != 0) {
                d7jVar.l = i - Level.ALL_INT;
            } else {
                d7jVar = new d7j(this, yk6Var);
            }
        } else {
            d7jVar = new d7j(this, yk6Var);
        }
        Object objG = d7jVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d7jVar.l;
        qht qhtVar = this.c;
        byte b = 1;
        Continuation continuation = null;
        if (i2 != 0) {
            if (i2 == 1) {
                hetVar = d7jVar.h;
                hzg.W(objG);
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = d7jVar.i;
                hzg.W(objG);
            }
            o41.f(((Number) objG).longValue());
            jLongValue = j;
            return new Long(jLongValue);
        }
        hzg.W(objG);
        qhtVar.getClass();
        hetVar.getClass();
        vgt vgtVar = hetVar.c;
        long j2 = hetVar.a;
        bot botVar = hetVar.b;
        hht hhtVarQ = r9j.Q(vgtVar, j2, botVar != null ? Long.valueOf(botVar.a) : null);
        d7jVar.h = hetVar;
        d7jVar.l = 1;
        l7j l7jVar = new l7j(this, hhtVarQ, vgtVar, null);
        UserDatabase userDatabase = this.o;
        objG = cvt.G(userDatabase, new ax7(b, userDatabase, continuation, l7jVar), d7jVar);
        if (objG != vo6Var) {
        }
        return vo6Var;
        jLongValue = ((Number) objG).longValue();
        dqt dqtVar = hetVar.d;
        if (dqtVar != null) {
            bot botVar2 = hetVar.b;
            Long l = botVar2 != null ? new Long(botVar2.a) : null;
            qhtVar.getClass();
            hqt hqtVar = new hqt(jLongValue, l, dqtVar.b, dqtVar.a);
            d7jVar.h = null;
            d7jVar.i = jLongValue;
            d7jVar.l = 2;
            gqt gqtVar = this.m;
            objG = khg.z0(gqtVar.a, false, true, new lgt(gqtVar, hqtVar, HttpConstants.CR), d7jVar);
            if (objG != vo6Var) {
                j = jLongValue;
                o41.f(((Number) objG).longValue());
                jLongValue = j;
            }
            return vo6Var;
        }
        return new Long(jLongValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var, vgt vgtVar) {
        e7j e7jVar;
        if (yk6Var instanceof e7j) {
            e7jVar = (e7j) yk6Var;
            int i = e7jVar.l;
            if ((i & Level.ALL_INT) != 0) {
                e7jVar.l = i - Level.ALL_INT;
            } else {
                e7jVar = new e7j(this, yk6Var);
            }
        } else {
            e7jVar = new e7j(this, yk6Var);
        }
        Object obj = e7jVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = e7jVar.l;
        nht nhtVar = this.f;
        if (i2 == 0) {
            hzg.W(obj);
            e7jVar.h = vgtVar;
            e7jVar.i = j;
            e7jVar.l = 1;
            Object objZ0 = khg.z0(nhtVar.a, false, true, new f9s(j, (byte) 6), e7jVar);
            if (objZ0 != obj2) {
                objZ0 = Unit.a;
            }
            if (objZ0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = e7jVar.i;
            vgtVar = e7jVar.h;
            hzg.W(obj);
        }
        long j2 = j;
        List list = vgtVar.q;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new hra(0L, j2, ((uf9) it.next()).a));
        }
        nhtVar.getClass();
        khg.x0(nhtVar.a, false, true, new lgt(nhtVar, arrayList, (byte) 2));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(long j, yk6 yk6Var, vgt vgtVar) {
        f7j f7jVar;
        vgt vgtVar2;
        long j2 = j;
        if (yk6Var instanceof f7j) {
            f7jVar = (f7j) yk6Var;
            int i = f7jVar.l;
            if ((i & Level.ALL_INT) != 0) {
                f7jVar.l = i - Level.ALL_INT;
            } else {
                f7jVar = new f7j(this, yk6Var);
            }
        } else {
            f7jVar = new f7j(this, yk6Var);
        }
        Object obj = f7jVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = f7jVar.l;
        byte b = 8;
        vnt vntVar = this.e;
        if (i2 == 0) {
            hzg.W(obj);
            vgtVar2 = vgtVar;
            f7jVar.h = vgtVar2;
            f7jVar.i = j2;
            f7jVar.l = 1;
            Object objZ0 = khg.z0(vntVar.a, false, true, new f9s(j2, b), f7jVar);
            if (objZ0 != obj2) {
                objZ0 = Unit.a;
            }
            if (objZ0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = f7jVar.i;
            vgt vgtVar3 = f7jVar.h;
            hzg.W(obj);
            vgtVar2 = vgtVar3;
        }
        long j3 = j2;
        List list = vgtVar2.p;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new unt(0L, j3, ((rnp) it.next()).a));
        }
        vntVar.getClass();
        khg.x0(vntVar.a, false, true, new lgt(vntVar, arrayList, b));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(long j, yk6 yk6Var, vgt vgtVar) {
        g7j g7jVar;
        vgt vgtVar2;
        long j2 = j;
        if (yk6Var instanceof g7j) {
            g7jVar = (g7j) yk6Var;
            int i = g7jVar.l;
            if ((i & Level.ALL_INT) != 0) {
                g7jVar.l = i - Level.ALL_INT;
            } else {
                g7jVar = new g7j(this, yk6Var);
            }
        } else {
            g7jVar = new g7j(this, yk6Var);
        }
        Object obj = g7jVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = g7jVar.l;
        byte b = 10;
        ynt yntVar = this.d;
        if (i2 == 0) {
            hzg.W(obj);
            vgtVar2 = vgtVar;
            g7jVar.h = vgtVar2;
            g7jVar.i = j2;
            g7jVar.l = 1;
            Object objZ0 = khg.z0(yntVar.a, false, true, new f9s(j2, b), g7jVar);
            if (objZ0 != obj2) {
                objZ0 = Unit.a;
            }
            if (objZ0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = g7jVar.i;
            vgt vgtVar3 = g7jVar.h;
            hzg.W(obj);
            vgtVar2 = vgtVar3;
        }
        long j3 = j2;
        List list = vgtVar2.o;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new xnt(0L, j3, ((iyr) it.next()).a));
        }
        yntVar.getClass();
        khg.x0(yntVar.a, false, true, new lgt(yntVar, arrayList, b));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (a(r1, r4) == r5) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e8, code lost:
    
        if (defpackage.khg.z0(r0.a, false, true, new defpackage.lgt(r0, r13, io.netty.handler.codec.http.HttpConstants.CR), r4) == r5) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(long r21, defpackage.yk6 r23) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7j.f(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object g(long j, qa5 qa5Var, yk6 yk6Var) {
        i7j i7jVar;
        if (yk6Var instanceof i7j) {
            i7jVar = (i7j) yk6Var;
            int i = i7jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                i7jVar.j = i - Level.ALL_INT;
            } else {
                i7jVar = new i7j(this, yk6Var);
            }
        } else {
            i7jVar = new i7j(this, yk6Var);
        }
        Object obj = i7jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i7jVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            this.c.getClass();
            qa5Var.getClass();
            String strA = hyg.a();
            String strA2 = hyg.a();
            String str = qa5Var.a;
            double d = qa5Var.b;
            af9 af9Var = qa5Var.c;
            we9 we9Var = af9Var.a;
            bb5 bb5Var = new bb5(we9Var.b, we9Var.a);
            we9 we9Var2 = af9Var.b;
            bb5 bb5Var2 = new bb5(we9Var2.b, we9Var2.a);
            we9 we9Var3 = af9Var.c;
            bb5 bb5Var3 = new bb5(we9Var3.b, we9Var3.a);
            we9 we9Var4 = af9Var.d;
            db5 db5Var = new db5(0L, j, strA, strA2, str, d, new cb5(bb5Var, bb5Var2, bb5Var3, new bb5(we9Var4.b, we9Var4.a)));
            i7jVar.j = 1;
            ab5 ab5Var = this.n;
            if (khg.z0(ab5Var.a, false, true, new nb4((Object) ab5Var, (Object) db5Var, (byte) 9), i7jVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041 A[PHI: r2 r5 r10
  0x0041: PHI (r2v9 vgt) = (r2v7 vgt), (r2v11 vgt) binds: [B:51:0x013a, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x0041: PHI (r5v11 vgt) = (r5v9 vgt), (r5v12 vgt) binds: [B:51:0x013a, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x0041: PHI (r10v9 long) = (r10v7 long), (r10v11 long) binds: [B:51:0x013a, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[PHI: r2 r5 r10
  0x00cb: PHI (r2v3 vgt) = (r2v1 vgt), (r2v4 vgt) binds: [B:32:0x00c7, B:18:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r5v5 vgt) = (r5v3 vgt), (r5v6 vgt) binds: [B:32:0x00c7, B:18:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r10v3 long) = (r10v1 long), (r10v4 long) binds: [B:32:0x00c7, B:18:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc A[PHI: r2 r5 r10
  0x00dc: PHI (r2v5 vgt) = (r2v3 vgt), (r2v6 vgt) binds: [B:35:0x00d8, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00dc: PHI (r5v7 vgt) = (r5v5 vgt), (r5v8 vgt) binds: [B:35:0x00d8, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]
  0x00dc: PHI (r10v5 long) = (r10v3 long), (r10v6 long) binds: [B:35:0x00d8, B:17:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed A[PHI: r2 r5 r10
  0x00ed: PHI (r2v7 vgt) = (r2v5 vgt), (r2v8 vgt) binds: [B:38:0x00e9, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x00ed: PHI (r5v9 vgt) = (r5v7 vgt), (r5v10 vgt) binds: [B:38:0x00e9, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x00ed: PHI (r10v7 long) = (r10v5 long), (r10v8 long) binds: [B:38:0x00e9, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x010d A[LOOP:1: B:41:0x0107->B:43:0x010d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0133  */
    /* JADX WARN: Code duplicated, block: B:50:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d A[LOOP:0: B:54:0x0157->B:56:0x015d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0192  */
    /* JADX WARN: Code duplicated, block: B:63:0x0197  */
    /* JADX WARN: Code duplicated, block: B:66:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object h(long j, yk6 yk6Var, vgt vgtVar) {
        j7j j7jVar;
        long j2;
        Object obj;
        vgt vgtVar2;
        ArrayList arrayList;
        Object objZ0;
        Object obj2;
        long j3;
        ArrayList arrayList2;
        Object objZ1;
        Object obj3;
        vgt vgtVar3 = vgtVar;
        if (yk6Var instanceof j7j) {
            j7jVar = (j7j) yk6Var;
            int i = j7jVar.m;
            if ((i & Level.ALL_INT) != 0) {
                j7jVar.m = i - Level.ALL_INT;
            } else {
                j7jVar = new j7j(this, yk6Var);
            }
        } else {
            j7jVar = new j7j(this, yk6Var);
        }
        Object obj4 = j7jVar.k;
        Object obj5 = vo6.COROUTINE_SUSPENDED;
        switch (j7jVar.m) {
            case 0:
                hzg.W(obj4);
                j7jVar.i = vgtVar3;
                j7jVar.j = vgtVar3;
                j2 = j;
                j7jVar.h = j2;
                j7jVar.m = 1;
                vq10 vq10Var = vgtVar3.m;
                if (vq10Var != null) {
                    iht ihtVar = this.b;
                    ihtVar.getClass();
                    wq10 wq10Var = new wq10();
                    wq10Var.setRemoteId(vq10Var.a);
                    wq10Var.setUsername(vq10Var.b);
                    wq10Var.setFirstName(vq10Var.c);
                    wq10Var.setLastName(vq10Var.d);
                    mb20 mb20Var = vq10Var.e;
                    wq10Var.setUuid(mb20Var != null ? mb20Var.toString() : null);
                    ((v78) ihtVar.a).K(wq10Var);
                    obj = Unit.a;
                } else {
                    obj = null;
                }
                if (obj != obj5) {
                    vgtVar2 = vgtVar3;
                    j7jVar.i = vgtVar2;
                    j7jVar.j = vgtVar3;
                    j7jVar.h = j2;
                    j7jVar.m = 2;
                    if (e(j2, j7jVar, vgtVar3) != obj5) {
                        j7jVar.i = vgtVar2;
                        j7jVar.j = vgtVar3;
                        j7jVar.h = j2;
                        j7jVar.m = 3;
                        if (d(j2, j7jVar, vgtVar3) != obj5) {
                            j7jVar.i = vgtVar2;
                            j7jVar.j = vgtVar3;
                            j7jVar.h = j2;
                            j7jVar.m = 4;
                            if (c(j2, j7jVar, vgtVar3) != obj5) {
                                j7jVar.i = vgtVar2;
                                j7jVar.j = vgtVar3;
                                j7jVar.h = j2;
                                j7jVar.m = 5;
                                List<rzn> list = vgtVar3.j;
                                arrayList = new ArrayList(jz4.q(10, list));
                                for (rzn rznVar : list) {
                                    arrayList.add(new snt(j2, rznVar.b, rznVar.a));
                                }
                                rnt rntVar = this.g;
                                objZ0 = khg.z0(rntVar.a, false, true, new lgt(rntVar, arrayList, (byte) 7), j7jVar);
                                obj2 = vo6.COROUTINE_SUSPENDED;
                                if (objZ0 != obj2) {
                                    objZ0 = Unit.a;
                                }
                                if (objZ0 != obj2) {
                                    objZ0 = Unit.a;
                                }
                                if (objZ0 != obj5) {
                                    j3 = j2;
                                    j7jVar.i = vgtVar2;
                                    j7jVar.j = null;
                                    j7jVar.h = j3;
                                    j7jVar.m = 6;
                                    List<dot> list2 = vgtVar3.k;
                                    arrayList2 = new ArrayList(jz4.q(10, list2));
                                    for (dot dotVar : list2) {
                                        arrayList2.add(new fot(j3, dotVar.a, dotVar.b, dotVar.d, dotVar.c, dotVar.e));
                                    }
                                    eot eotVar = this.h;
                                    objZ1 = khg.z0(eotVar.a, false, true, new lgt(eotVar, arrayList2, (byte) 12), j7jVar);
                                    obj3 = vo6.COROUTINE_SUSPENDED;
                                    if (objZ1 != obj3) {
                                        objZ1 = Unit.a;
                                    }
                                    if (objZ1 != obj3) {
                                        objZ1 = Unit.a;
                                    }
                                    if (objZ1 != obj5) {
                                        return vgtVar2;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj5;
            case 1:
                j2 = j7jVar.h;
                vgtVar3 = j7jVar.j;
                vgtVar2 = j7jVar.i;
                hzg.W(obj4);
                j7jVar.i = vgtVar2;
                j7jVar.j = vgtVar3;
                j7jVar.h = j2;
                j7jVar.m = 2;
                if (e(j2, j7jVar, vgtVar3) != obj5) {
                    j7jVar.i = vgtVar2;
                    j7jVar.j = vgtVar3;
                    j7jVar.h = j2;
                    j7jVar.m = 3;
                    if (d(j2, j7jVar, vgtVar3) != obj5) {
                        j7jVar.i = vgtVar2;
                        j7jVar.j = vgtVar3;
                        j7jVar.h = j2;
                        j7jVar.m = 4;
                        if (c(j2, j7jVar, vgtVar3) != obj5) {
                            j7jVar.i = vgtVar2;
                            j7jVar.j = vgtVar3;
                            j7jVar.h = j2;
                            j7jVar.m = 5;
                            List<rzn> list3 = vgtVar3.j;
                            arrayList = new ArrayList(jz4.q(10, list3));
                            while (r1.hasNext()) {
                                arrayList.add(new snt(j2, rznVar.b, rznVar.a));
                            }
                            rnt rntVar2 = this.g;
                            objZ0 = khg.z0(rntVar2.a, false, true, new lgt(rntVar2, arrayList, (byte) 7), j7jVar);
                            obj2 = vo6.COROUTINE_SUSPENDED;
                            if (objZ0 != obj2) {
                                objZ0 = Unit.a;
                            }
                            if (objZ0 != obj2) {
                                objZ0 = Unit.a;
                            }
                            if (objZ0 != obj5) {
                                j3 = j2;
                                j7jVar.i = vgtVar2;
                                j7jVar.j = null;
                                j7jVar.h = j3;
                                j7jVar.m = 6;
                                List<dot> list4 = vgtVar3.k;
                                arrayList2 = new ArrayList(jz4.q(10, list4));
                                while (r1.hasNext()) {
                                    arrayList2.add(new fot(j3, dotVar.a, dotVar.b, dotVar.d, dotVar.c, dotVar.e));
                                }
                                eot eotVar2 = this.h;
                                objZ1 = khg.z0(eotVar2.a, false, true, new lgt(eotVar2, arrayList2, (byte) 12), j7jVar);
                                obj3 = vo6.COROUTINE_SUSPENDED;
                                if (objZ1 != obj3) {
                                    objZ1 = Unit.a;
                                }
                                if (objZ1 != obj3) {
                                    objZ1 = Unit.a;
                                }
                                if (objZ1 != obj5) {
                                    return vgtVar2;
                                }
                            }
                        }
                    }
                }
                return obj5;
            case 2:
                j2 = j7jVar.h;
                vgtVar3 = j7jVar.j;
                vgtVar2 = j7jVar.i;
                hzg.W(obj4);
                j7jVar.i = vgtVar2;
                j7jVar.j = vgtVar3;
                j7jVar.h = j2;
                j7jVar.m = 3;
                if (d(j2, j7jVar, vgtVar3) != obj5) {
                    j7jVar.i = vgtVar2;
                    j7jVar.j = vgtVar3;
                    j7jVar.h = j2;
                    j7jVar.m = 4;
                    if (c(j2, j7jVar, vgtVar3) != obj5) {
                        j7jVar.i = vgtVar2;
                        j7jVar.j = vgtVar3;
                        j7jVar.h = j2;
                        j7jVar.m = 5;
                        List<rzn> list5 = vgtVar3.j;
                        arrayList = new ArrayList(jz4.q(10, list5));
                        while (r1.hasNext()) {
                            arrayList.add(new snt(j2, rznVar.b, rznVar.a));
                        }
                        rnt rntVar3 = this.g;
                        objZ0 = khg.z0(rntVar3.a, false, true, new lgt(rntVar3, arrayList, (byte) 7), j7jVar);
                        obj2 = vo6.COROUTINE_SUSPENDED;
                        if (objZ0 != obj2) {
                            objZ0 = Unit.a;
                        }
                        if (objZ0 != obj2) {
                            objZ0 = Unit.a;
                        }
                        if (objZ0 != obj5) {
                            j3 = j2;
                            j7jVar.i = vgtVar2;
                            j7jVar.j = null;
                            j7jVar.h = j3;
                            j7jVar.m = 6;
                            List<dot> list6 = vgtVar3.k;
                            arrayList2 = new ArrayList(jz4.q(10, list6));
                            while (r1.hasNext()) {
                                arrayList2.add(new fot(j3, dotVar.a, dotVar.b, dotVar.d, dotVar.c, dotVar.e));
                            }
                            eot eotVar3 = this.h;
                            objZ1 = khg.z0(eotVar3.a, false, true, new lgt(eotVar3, arrayList2, (byte) 12), j7jVar);
                            obj3 = vo6.COROUTINE_SUSPENDED;
                            if (objZ1 != obj3) {
                                objZ1 = Unit.a;
                            }
                            if (objZ1 != obj3) {
                                objZ1 = Unit.a;
                            }
                            if (objZ1 != obj5) {
                                return vgtVar2;
                            }
                        }
                    }
                }
                return obj5;
            case 3:
                j2 = j7jVar.h;
                vgtVar3 = j7jVar.j;
                vgtVar2 = j7jVar.i;
                hzg.W(obj4);
                j7jVar.i = vgtVar2;
                j7jVar.j = vgtVar3;
                j7jVar.h = j2;
                j7jVar.m = 4;
                if (c(j2, j7jVar, vgtVar3) != obj5) {
                    j7jVar.i = vgtVar2;
                    j7jVar.j = vgtVar3;
                    j7jVar.h = j2;
                    j7jVar.m = 5;
                    List<rzn> list7 = vgtVar3.j;
                    arrayList = new ArrayList(jz4.q(10, list7));
                    while (r1.hasNext()) {
                        arrayList.add(new snt(j2, rznVar.b, rznVar.a));
                    }
                    rnt rntVar4 = this.g;
                    objZ0 = khg.z0(rntVar4.a, false, true, new lgt(rntVar4, arrayList, (byte) 7), j7jVar);
                    obj2 = vo6.COROUTINE_SUSPENDED;
                    if (objZ0 != obj2) {
                        objZ0 = Unit.a;
                    }
                    if (objZ0 != obj2) {
                        objZ0 = Unit.a;
                    }
                    if (objZ0 != obj5) {
                        j3 = j2;
                        j7jVar.i = vgtVar2;
                        j7jVar.j = null;
                        j7jVar.h = j3;
                        j7jVar.m = 6;
                        List<dot> list8 = vgtVar3.k;
                        arrayList2 = new ArrayList(jz4.q(10, list8));
                        while (r1.hasNext()) {
                            arrayList2.add(new fot(j3, dotVar.a, dotVar.b, dotVar.d, dotVar.c, dotVar.e));
                        }
                        eot eotVar4 = this.h;
                        objZ1 = khg.z0(eotVar4.a, false, true, new lgt(eotVar4, arrayList2, (byte) 12), j7jVar);
                        obj3 = vo6.COROUTINE_SUSPENDED;
                        if (objZ1 != obj3) {
                            objZ1 = Unit.a;
                        }
                        if (objZ1 != obj3) {
                            objZ1 = Unit.a;
                        }
                        if (objZ1 != obj5) {
                            return vgtVar2;
                        }
                    }
                }
                return obj5;
            case 4:
                j2 = j7jVar.h;
                vgtVar3 = j7jVar.j;
                vgtVar2 = j7jVar.i;
                hzg.W(obj4);
                j7jVar.i = vgtVar2;
                j7jVar.j = vgtVar3;
                j7jVar.h = j2;
                j7jVar.m = 5;
                List<rzn> list9 = vgtVar3.j;
                arrayList = new ArrayList(jz4.q(10, list9));
                while (r1.hasNext()) {
                    arrayList.add(new snt(j2, rznVar.b, rznVar.a));
                }
                rnt rntVar5 = this.g;
                objZ0 = khg.z0(rntVar5.a, false, true, new lgt(rntVar5, arrayList, (byte) 7), j7jVar);
                obj2 = vo6.COROUTINE_SUSPENDED;
                if (objZ0 != obj2) {
                    objZ0 = Unit.a;
                }
                if (objZ0 != obj2) {
                    objZ0 = Unit.a;
                }
                if (objZ0 != obj5) {
                    j3 = j2;
                    j7jVar.i = vgtVar2;
                    j7jVar.j = null;
                    j7jVar.h = j3;
                    j7jVar.m = 6;
                    List<dot> list10 = vgtVar3.k;
                    arrayList2 = new ArrayList(jz4.q(10, list10));
                    while (r1.hasNext()) {
                        arrayList2.add(new fot(j3, dotVar.a, dotVar.b, dotVar.d, dotVar.c, dotVar.e));
                    }
                    eot eotVar5 = this.h;
                    objZ1 = khg.z0(eotVar5.a, false, true, new lgt(eotVar5, arrayList2, (byte) 12), j7jVar);
                    obj3 = vo6.COROUTINE_SUSPENDED;
                    if (objZ1 != obj3) {
                        objZ1 = Unit.a;
                    }
                    if (objZ1 != obj3) {
                        objZ1 = Unit.a;
                    }
                    if (objZ1 != obj5) {
                        return vgtVar2;
                    }
                }
                return obj5;
            case 5:
                j2 = j7jVar.h;
                vgtVar3 = j7jVar.j;
                vgtVar2 = j7jVar.i;
                hzg.W(obj4);
                j3 = j2;
                j7jVar.i = vgtVar2;
                j7jVar.j = null;
                j7jVar.h = j3;
                j7jVar.m = 6;
                List<dot> list11 = vgtVar3.k;
                arrayList2 = new ArrayList(jz4.q(10, list11));
                while (r1.hasNext()) {
                    arrayList2.add(new fot(j3, dotVar.a, dotVar.b, dotVar.d, dotVar.c, dotVar.e));
                }
                eot eotVar6 = this.h;
                objZ1 = khg.z0(eotVar6.a, false, true, new lgt(eotVar6, arrayList2, (byte) 12), j7jVar);
                obj3 = vo6.COROUTINE_SUSPENDED;
                if (objZ1 != obj3) {
                    objZ1 = Unit.a;
                }
                if (objZ1 != obj3) {
                    objZ1 = Unit.a;
                }
                if (objZ1 != obj5) {
                    return obj5;
                }
                return vgtVar2;
            case 6:
                vgt vgtVar4 = j7jVar.i;
                hzg.W(obj4);
                return vgtVar4;
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(List list, yk6 yk6Var) {
        k7j k7jVar;
        Iterator it;
        if (yk6Var instanceof k7j) {
            k7jVar = (k7j) yk6Var;
            int i = k7jVar.k;
            if ((i & Level.ALL_INT) != 0) {
                k7jVar.k = i - Level.ALL_INT;
            } else {
                k7jVar = new k7j(this, yk6Var);
            }
        } else {
            k7jVar = new k7j(this, yk6Var);
        }
        Object obj = k7jVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k7jVar.k;
        Continuation continuation = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            it = list.iterator();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = k7jVar.h;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            wzs wzsVar = (wzs) it.next();
            this.c.getClass();
            wzsVar.getClass();
            vgt vgtVar = wzsVar.b;
            hht hhtVarQ = r9j.Q(vgtVar, 0L, Long.valueOf(wzsVar.a));
            k7jVar.h = it;
            k7jVar.k = 1;
            l7j l7jVar = new l7j(this, hhtVarQ, vgtVar, null);
            UserDatabase userDatabase = this.o;
            if (cvt.G(userDatabase, new ax7(b, userDatabase, continuation, l7jVar), k7jVar) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }
}
