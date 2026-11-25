package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ty9 extends bl20 {
    public final r6b c;
    public final osp d;
    public final thc e;
    public final io6 f;
    public final isp g;
    public final e6x h;
    public final g1s i;
    public final m4w j;
    public final e1s k;

    public ty9(r6b r6bVar, osp ospVar, thc thcVar, io6 io6Var) {
        Continuation continuation;
        Object next;
        Object value;
        r6bVar.getClass();
        ospVar.getClass();
        thcVar.getClass();
        io6Var.getClass();
        this.c = r6bVar;
        this.d = ospVar;
        this.e = thcVar;
        this.f = io6Var;
        Iterator it = f5b.a.iterator();
        do {
            continuation = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((x3b) next).a.equals(this.c.a));
        isp ispVar = next instanceof isp ? (isp) next : null;
        this.g = ispVar;
        String str = this.c.b;
        e6x e6xVarO = al6.O(new qy9("", "", null, null, str != null ? "Edit Custom Variant" : "Add Custom Variant", null, str != null));
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.j = m4wVarC;
        this.k = oo3.r(m4wVarC);
        String str2 = this.c.b;
        if (ispVar == null) {
            do {
                value = e6xVarO.getValue();
            } while (!e6xVarO.k(value, qy9.a((qy9) value, null, null, null, null, rr4.l("Experiment not found: ", this.c.a), 63)));
        } else if (str2 != null) {
            ln1.f0(a930.G(this), null, null, new t36((Object) this, (Object) ispVar, (Object) str2, continuation, (byte) 22), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:33:0x0091 A[LOOP:0: B:31:0x008b->B:33:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc A[LOOP:2: B:41:0x00d6->B:43:0x00dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(isp ispVar, yk6 yk6Var) {
        ry9 ry9Var;
        List list;
        jsp jspVar;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it2;
        d4b d4bVar;
        if (yk6Var instanceof ry9) {
            ry9Var = (ry9) yk6Var;
            int i = ry9Var.l;
            if ((i & Level.ALL_INT) != 0) {
                ry9Var.l = i - Level.ALL_INT;
            } else {
                ry9Var = new ry9(this, yk6Var);
            }
        } else {
            ry9Var = new ry9(this, yk6Var);
        }
        Object objM = ry9Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ry9Var.l;
        List list2 = null;
        osp ospVar = this.d;
        if (i2 == 0) {
            hzg.W(objM);
            ycd ycdVarF = ospVar.f(ispVar.a);
            ry9Var.h = ispVar;
            ry9Var.l = 1;
            objM = cn3.M(ycdVarF, ry9Var);
            if (objM != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            ispVar = ry9Var.h;
            hzg.W(objM);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = ry9Var.i;
            hzg.W(objM);
        }
        jspVar = (jsp) objM;
        if (jspVar != null && (d4bVar = jspVar.a) != null) {
            list2 = d4bVar.g;
        }
        if (list2 == null) {
            list2 = y9a.b;
        }
        List list3 = list2;
        arrayList = new ArrayList(jz4.q(10, list3));
        it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((xc20) it.next()).a);
        }
        Set setQ0 = CollectionsKt.Q0(arrayList);
        arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.f(((nsp) obj).a, this.c.b)) {
                arrayList2.add(obj);
            }
        }
        arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((nsp) it2.next()).a);
        }
        return new py9(setQ0, CollectionsKt.Q0(arrayList3));
        List list4 = (List) objM;
        ycd ycdVarE = ospVar.e(ispVar.a);
        ry9Var.h = null;
        ry9Var.i = list4;
        ry9Var.l = 2;
        Object objM2 = cn3.M(ycdVarE, ry9Var);
        if (objM2 != vo6Var) {
            objM = objM2;
            list = list4;
            jspVar = (jsp) objM;
            if (jspVar != null) {
                list2 = d4bVar.g;
            }
            if (list2 == null) {
                list2 = y9a.b;
            }
            List list5 = list2;
            arrayList = new ArrayList(jz4.q(10, list5));
            it = list5.iterator();
            while (it.hasNext()) {
                arrayList.add(((xc20) it.next()).a);
            }
            Set setQ1 = CollectionsKt.Q0(arrayList);
            arrayList2 = new ArrayList();
            while (r9.hasNext()) {
                if (!Intrinsics.f(((nsp) obj).a, this.c.b)) {
                    arrayList2.add(obj);
                }
            }
            arrayList3 = new ArrayList(jz4.q(10, arrayList2));
            it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((nsp) it2.next()).a);
            }
            return new py9(setQ1, CollectionsKt.Q0(arrayList3));
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
    
        if (r3.g(r8, r9, r10, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C6(defpackage.isp r8, java.lang.String r9, defpackage.bah r10, defpackage.yk6 r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof defpackage.sy9
            if (r0 == 0) goto L13
            r0 = r11
            sy9 r0 = (defpackage.sy9) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            sy9 r0 = new sy9
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            thc r3 = r7.e
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            defpackage.hzg.W(r11)
            goto L8c
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r6
        L33:
            java.lang.String r7 = r0.k
            bah r10 = r0.j
            java.lang.String r9 = r0.i
            isp r8 = r0.h
            defpackage.hzg.W(r11)
            goto L68
        L3f:
            defpackage.hzg.W(r11)
            r6b r7 = r7.c
            java.lang.String r7 = r7.b
            if (r7 == 0) goto L8f
            boolean r11 = r7.equals(r9)
            if (r11 == 0) goto L4f
            goto L8f
        L4f:
            r0.h = r8
            r0.i = r9
            r0.j = r10
            r0.k = r7
            r0.n = r5
            io6 r11 = r3.d
            shc r2 = new shc
            r5 = 0
            r2.<init>(r3, r8, r6, r5)
            java.lang.Object r11 = defpackage.ln1.K0(r11, r2, r0)
            if (r11 != r1) goto L68
            goto L8b
        L68:
            ptp r11 = (defpackage.ptp) r11
            if (r11 == 0) goto L71
            java.lang.String r11 = r11.getKey()
            goto L72
        L71:
            r11 = r6
        L72:
            boolean r7 = kotlin.jvm.internal.Intrinsics.f(r11, r7)
            if (r7 != 0) goto L7b
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L7b:
            r0.h = r6
            r0.i = r6
            r0.j = r6
            r0.k = r6
            r0.n = r4
            java.lang.Object r7 = r3.g(r8, r9, r10, r0)
            if (r7 != r1) goto L8c
        L8b:
            return r1
        L8c:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L8f:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty9.C6(isp, java.lang.String, bah, yk6):java.lang.Object");
    }
}
