package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w4t implements hhm, eum {
    public final z3t b;
    public final vi c;
    public final zt9 d;
    public final xme e;
    public final anc f;
    public final ofy g;
    public final mr4 h;
    public final swf i;
    public final e6x j;
    public final g1s k;
    public y1x l;
    public int m;

    public w4t(z3t z3tVar, vi viVar, zt9 zt9Var, xme xmeVar, anc ancVar, ofy ofyVar, mr4 mr4Var, swf swfVar) {
        z3tVar.getClass();
        ofyVar.getClass();
        this.b = z3tVar;
        this.c = viVar;
        this.d = zt9Var;
        this.e = xmeVar;
        this.f = ancVar;
        this.g = ofyVar;
        this.h = mr4Var;
        this.i = swfVar;
        e6x e6xVarO = al6.O(x4t.a);
        this.j = e6xVarO;
        this.k = oo3.s(e6xVarO);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        Object value;
        Object objA;
        Object value2;
        Object objA2;
        fhmVar.getClass();
        if (fhmVar instanceof s4t) {
            s4t s4tVar = (s4t) fhmVar;
            boolean z = s4tVar instanceof r4t;
            mr4 mr4Var = this.h;
            e6x e6xVar = this.j;
            Continuation continuation = null;
            if (z) {
                r4t r4tVar = (r4t) fhmVar;
                u3t u3tVar = r4tVar.b;
                Long l = r4tVar.c;
                v30 v30Var = l != null ? new v30(l.longValue()) : null;
                y1x y1xVar = this.l;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                this.m++;
                e6xVar.m(null, new y4t(u3tVar, v30Var, new tfg(), null, false, false));
                this.l = ln1.f0(mr4Var, null, null, new zz0((Object) this, (Object) u3tVar, (Object) v30Var, continuation, (byte) 17), 3);
                return;
            }
            if (s4tVar instanceof n4t) {
                do {
                    value2 = e6xVar.getValue();
                    objA2 = (z4t) value2;
                    y4t y4tVar = objA2 instanceof y4t ? (y4t) objA2 : null;
                    if (y4tVar != null) {
                        objA2 = y4t.a(y4tVar, null, ((n4t) fhmVar).b, false, false, 55);
                    }
                } while (!e6xVar.k(value2, objA2));
                return;
            }
            if (!s4tVar.equals(q4t.b)) {
                if (s4tVar.equals(o4t.b)) {
                    y1x y1xVar2 = this.l;
                    if (y1xVar2 != null) {
                        y1xVar2.a(null);
                    }
                    this.m++;
                    e6xVar.m(null, x4t.a);
                    return;
                }
                if (!s4tVar.equals(p4t.b)) {
                    k530.a();
                    return;
                }
                do {
                    value = e6xVar.getValue();
                    objA = (z4t) value;
                    y4t y4tVar2 = objA instanceof y4t ? (y4t) objA : null;
                    if (y4tVar2 != null) {
                        objA = y4t.a(y4tVar2, null, null, false, false, 31);
                    }
                } while (!e6xVar.k(value, objA));
                return;
            }
            Object value3 = e6xVar.getValue();
            y4t y4tVar3 = value3 instanceof y4t ? (y4t) value3 : null;
            to5 to5Var = y4tVar3 != null ? y4tVar3.d : null;
            if (y4tVar3 != null && to5Var != null && !y4tVar3.e) {
                int i = this.m;
                e6xVar.m(null, y4t.a(y4tVar3, null, null, true, false, 15));
                ln1.f0(mr4Var, null, null, new uv4(this, to5Var, y4tVar3, i, (Continuation) null), 3);
                return;
            }
            tfj.h(this.g.a(), "ReportConditionsSheetStateContainer", "Ignoring save: isShown=" + (y4tVar3 != null) + ", selectedType=" + to5Var, null, null, null, 28);
        }
    }

    @Override // defpackage.eum
    public final bum a(bum bumVar, Object obj) {
        z4t z4tVar = (z4t) obj;
        z4tVar.getClass();
        return bum.a(bumVar, null, null, null, false, z4tVar, 15);
    }

    @Override // defpackage.eum
    public final ycd b() {
        return this.k;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(u3t u3tVar, v30 v30Var, List list, yk6 yk6Var) {
        t4t t4tVar;
        u3t u3tVar2;
        v30 v30Var2;
        Object objW;
        List list2;
        oo5 oo5Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        yf0 yf0Var;
        if (yk6Var instanceof t4t) {
            t4tVar = (t4t) yk6Var;
            int i = t4tVar.m;
            if ((i & Level.ALL_INT) != 0) {
                t4tVar.m = i - Level.ALL_INT;
            } else {
                t4tVar = new t4t(this, yk6Var);
            }
        } else {
            t4tVar = new t4t(this, yk6Var);
        }
        Object obj = t4tVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t4tVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            u3tVar2 = u3tVar;
            t4tVar.h = u3tVar2;
            v30Var2 = v30Var;
            t4tVar.i = v30Var2;
            t4tVar.j = list;
            t4tVar.m = 1;
            objW = this.e.w(t4tVar);
            if (objW == vo6Var) {
                return vo6Var;
            }
            list2 = list;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = t4tVar.j;
            v30Var2 = t4tVar.i;
            u3t u3tVar3 = t4tVar.h;
            hzg.W(obj);
            objW = obj;
            u3tVar2 = u3tVar3;
        }
        po5 po5Var = (po5) objW;
        if (Intrinsics.f(u3tVar2, s3t.a)) {
            oo5Var = oo5.MapButton;
        } else {
            if (!(u3tVar2 instanceof t3t)) {
                k530.a();
                return null;
            }
            oo5Var = oo5.TapAnywhereMenu;
        }
        if (list2 != null) {
            List list3 = list2;
            arrayList = new ArrayList(jz4.q(10, list3));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((qo5) it.next()).a);
            }
        } else {
            arrayList = null;
        }
        Long l = v30Var2 != null ? new Long(v30Var2.a) : po5Var.e;
        oo5Var.getClass();
        po5Var.getClass();
        hz0 hz0Var = this.c.a;
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(vi.e((to5) it2.next()));
            }
            arrayList2 = arrayList3;
        } else {
            arrayList2 = null;
        }
        int i3 = n3t.a[oo5Var.ordinal()];
        if (i3 == 1) {
            yf0Var = yf0.MapButton;
        } else {
            if (i3 != 2) {
                k530.a();
                return null;
            }
            yf0Var = yf0.TapAnywhereMenu;
        }
        hz0Var.b(new o3t(arrayList2, yf0Var, Boolean.valueOf(po5Var.a), Boolean.valueOf(po5Var.b), po5Var.d, Boolean.valueOf(po5Var.c), l));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2 A[PHI: r3
  0x00a2: PHI (r3v2 v30) = (r3v1 v30), (r3v14 v30) binds: [B:28:0x0093, B:31:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd A[LOOP:0: B:42:0x00d7->B:44:0x00dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:52:0x0103  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(y4t y4tVar, to5 to5Var, no5 no5Var, yk6 yk6Var) {
        u4t u4tVar;
        y4t y4tVar2;
        to5 to5Var2;
        no5 no5Var2;
        Object objW;
        y4t y4tVar3;
        to5 to5Var3;
        po5 po5Var;
        no5 no5Var3;
        vie vieVar;
        vie vieVar2;
        v30 v30Var;
        v30 v30Var2;
        u3t u3tVar;
        oo5 oo5Var;
        ArrayList arrayList;
        Iterator it;
        n3l n3lVar;
        n3l n3lVar2;
        Long l;
        if (yk6Var instanceof u4t) {
            u4tVar = (u4t) yk6Var;
            int i = u4tVar.n;
            if ((i & Level.ALL_INT) != 0) {
                u4tVar.n = i - Level.ALL_INT;
            } else {
                u4tVar = new u4t(this, yk6Var);
            }
        } else {
            u4tVar = new u4t(this, yk6Var);
        }
        Object obj = u4tVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u4tVar.n;
        if (i2 == 0) {
            hzg.W(obj);
            y4tVar2 = y4tVar;
            u4tVar.h = y4tVar2;
            to5Var2 = to5Var;
            u4tVar.i = to5Var2;
            no5Var2 = no5Var;
            u4tVar.j = no5Var2;
            u4tVar.n = 1;
            objW = this.e.w(u4tVar);
            if (objW != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            no5 no5Var4 = u4tVar.j;
            to5 to5Var4 = u4tVar.i;
            y4t y4tVar4 = u4tVar.h;
            hzg.W(obj);
            objW = obj;
            y4tVar2 = y4tVar4;
            no5Var2 = no5Var4;
            to5Var2 = to5Var4;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            po5 po5Var2 = u4tVar.k;
            no5Var3 = u4tVar.j;
            to5Var3 = u4tVar.i;
            y4tVar3 = u4tVar.h;
            hzg.W(obj);
            po5Var = po5Var2;
        }
        vieVar = (vie) obj;
        if (no5Var3 != null) {
            vieVar2 = no5Var3.b;
        } else {
            vieVar2 = null;
        }
        v30Var = y4tVar3.b;
        tfg tfgVar = y4tVar3.c;
        List list = tfgVar.b;
        if (v30Var != null) {
            v30Var2 = v30Var;
        } else {
            l = po5Var.e;
            if (l != null) {
                v30Var = new v30(l.longValue());
                v30Var2 = v30Var;
            } else {
                v30Var2 = null;
            }
        }
        List listC = a.c(to5Var3);
        int size = list.size();
        u3tVar = y4tVar3.a;
        if (Intrinsics.f(u3tVar, s3t.a)) {
            oo5Var = oo5.MapButton;
        } else {
            if (u3tVar instanceof t3t) {
                k530.a();
                return null;
            }
            oo5Var = oo5.TapAnywhereMenu;
        }
        oo5 oo5Var2 = oo5Var;
        arrayList = new ArrayList(jz4.q(10, tfgVar));
        it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((qo5) it.next()).a);
        }
        if (vieVar2 != null) {
            if (vieVar != null) {
                n3lVar2 = new n3l(vieVar.b(vieVar2) / 0.001d);
            } else {
                n3lVar2 = null;
            }
            n3lVar = n3lVar2;
        } else {
            n3lVar = null;
        }
        this.c.a(v30Var2, listC, size, 1, new alu(oo5Var2, arrayList, vieVar2, n3lVar, no5Var3 != null ? no5Var3.f : null, po5Var));
        return Unit.a;
        po5 po5Var3 = (po5) objW;
        u4tVar.h = y4tVar2;
        u4tVar.i = to5Var2;
        u4tVar.j = no5Var2;
        u4tVar.k = po5Var3;
        u4tVar.n = 2;
        Object objT = this.f.t(u4tVar);
        if (objT != vo6Var) {
            y4tVar3 = y4tVar2;
            obj = objT;
            to5Var3 = to5Var2;
            po5Var = po5Var3;
            no5Var3 = no5Var2;
            vieVar = (vie) obj;
            if (no5Var3 != null) {
                vieVar2 = no5Var3.b;
            } else {
                vieVar2 = null;
            }
            v30Var = y4tVar3.b;
            tfg tfgVar2 = y4tVar3.c;
            List list2 = tfgVar2.b;
            if (v30Var != null) {
                v30Var2 = v30Var;
            } else {
                l = po5Var.e;
                if (l != null) {
                    v30Var = new v30(l.longValue());
                    v30Var2 = v30Var;
                } else {
                    v30Var2 = null;
                }
            }
            List listC2 = a.c(to5Var3);
            int size2 = list2.size();
            u3tVar = y4tVar3.a;
            if (Intrinsics.f(u3tVar, s3t.a)) {
                oo5Var = oo5.MapButton;
            } else {
                if (u3tVar instanceof t3t) {
                    k530.a();
                    return null;
                }
                oo5Var = oo5.TapAnywhereMenu;
            }
            oo5 oo5Var3 = oo5Var;
            arrayList = new ArrayList(jz4.q(10, tfgVar2));
            it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((qo5) it.next()).a);
            }
            if (vieVar2 != null) {
                if (vieVar != null) {
                    n3lVar2 = new n3l(vieVar.b(vieVar2) / 0.001d);
                } else {
                    n3lVar2 = null;
                }
                n3lVar = n3lVar2;
            } else {
                n3lVar = null;
            }
            this.c.a(v30Var2, listC2, size2, 1, new alu(oo5Var3, arrayList, vieVar2, n3lVar, no5Var3 != null ? no5Var3.f : null, po5Var));
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r7 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.yk6 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.v4t
            if (r0 == 0) goto L13
            r0 = r7
            v4t r0 = (defpackage.v4t) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            v4t r0 = new v4t
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            zt9 r6 = r6.d
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            defpackage.hzg.W(r7)
            goto L62
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L33:
            defpackage.hzg.W(r7)
            goto L47
        L37:
            defpackage.hzg.W(r7)
            ycd r7 = r6.u()
            r0.j = r5
            java.lang.Object r7 = defpackage.cn3.M(r7, r0)
            if (r7 != r1) goto L47
            goto L61
        L47:
            eez r7 = (defpackage.eez) r7
            boolean r7 = r7.isRecording()
            if (r7 == 0) goto L6e
            java.lang.Object r6 = r6.g
            v2y r6 = (defpackage.v2y) r6
            java.lang.Object r6 = r6.getValue()
            ycd r6 = (defpackage.ycd) r6
            r0.j = r4
            java.lang.Object r7 = defpackage.cn3.M(r6, r0)
            if (r7 != r1) goto L62
        L61:
            return r1
        L62:
            h40 r7 = (defpackage.h40) r7
            if (r7 == 0) goto L6e
            long r6 = r7.b
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r6)
            return r0
        L6e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4t.e(yk6):java.lang.Object");
    }
}
