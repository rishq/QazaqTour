package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nff extends bl20 implements hxa {
    public final /* synthetic */ dl20 c = new dl20(null, 3);
    public final tuc d;
    public final skd e;
    public final qdf f;
    public final e6x g;
    public final g1s h;
    public final owm i;

    public nff(tuc tucVar, skd skdVar, qdf qdfVar) {
        this.d = tucVar;
        this.e = skdVar;
        this.f = qdfVar;
        e6x e6xVarO = al6.O(jnh.a);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        this.i = new owm((byte) 26, false);
        ln1.f0(a930.G(this), null, null, new h2f(this, null, (byte) 3), 3);
    }

    public final aef B6() {
        Object next;
        lnh lnhVar = (lnh) this.g.getValue();
        if (lnhVar instanceof knh) {
            Iterator it = ((dgf) ((knh) lnhVar).a).b.b.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((cgf) next).e);
            cgf cgfVar = (cgf) next;
            if (cgfVar != null) {
                return new aef(cgfVar.a);
            }
        }
        return null;
    }

    public final i4w C6() {
        return this.c.e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object D6(cef cefVar, yk6 yk6Var) throws Exception {
        jff jffVar;
        Object value;
        lnh knhVar;
        boolean z;
        Object obj;
        bgf agfVar;
        if (yk6Var instanceof jff) {
            jffVar = (jff) yk6Var;
            int i = jffVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jffVar.j = i - Level.ALL_INT;
            } else {
                jffVar = new jff(this, yk6Var);
            }
        } else {
            jffVar = new jff(this, yk6Var);
        }
        Object objY = jffVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jffVar.j;
        Object obj2 = null;
        if (i2 == 0) {
            hzg.W(objY);
            bef befVar = cefVar.b;
            jffVar.j = 1;
            objY = this.e.y(befVar, jffVar);
            if (objY == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objY);
        }
        rff rffVar = (rff) objY;
        if (rffVar != null) {
            boolean z2 = rffVar instanceof qff;
            wff wffVar = wff.a;
            e6x e6xVar = this.g;
            if (z2) {
                while (true) {
                    Object value2 = e6xVar.getValue();
                    Object knhVar2 = (lnh) value2;
                    if (knhVar2 instanceof knh) {
                        dgf dgfVar = (dgf) ((knh) knhVar2).a;
                        if (rffVar instanceof pff) {
                            z = z2;
                            obj = obj2;
                            agfVar = wffVar;
                        } else {
                            if (!z2) {
                                Object obj3 = obj2;
                                k530.a();
                                return obj3;
                            }
                            List list = ((qff) rffVar).a;
                            ArrayList arrayList = new ArrayList(jz4.q(10, list));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                nef nefVar = (nef) it.next();
                                nefVar.getClass();
                                long j = nefVar.a;
                                String str = nefVar.b;
                                String str2 = nefVar.c;
                                Object obj4 = obj2;
                                String str3 = nefVar.d;
                                String str4 = nefVar.e;
                                str4.getClass();
                                Iterator it2 = it;
                                double d = nefVar.f;
                                List list2 = nefVar.g;
                                boolean z3 = z2;
                                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    mef mefVar = (mef) it3.next();
                                    mefVar.getClass();
                                    Iterator it4 = it3;
                                    long j2 = mefVar.a;
                                    String str5 = mefVar.c;
                                    str5.getClass();
                                    arrayList2.add(new yff(mefVar.e, j2, str5, mefVar.d, mefVar.b));
                                    it3 = it4;
                                }
                                arrayList.add(new zff(j, str, str2, str3, d, str4, isg.c0(arrayList2)));
                                it = it2;
                                obj2 = obj4;
                                z2 = z3;
                            }
                            z = z2;
                            obj = obj2;
                            agfVar = new agf(isg.c0(arrayList));
                        }
                        knhVar2 = new knh(dgf.a(dgfVar, null, agfVar, null, null, 27));
                    } else {
                        z = z2;
                        obj = obj2;
                    }
                    if (e6xVar.k(value2, knhVar2)) {
                        break;
                    }
                    obj2 = obj;
                    z2 = z;
                }
            } else if (rffVar instanceof pff) {
                do {
                    value = e6xVar.getValue();
                    knhVar = (lnh) value;
                    if (knhVar instanceof knh) {
                        knhVar = new knh(dgf.a((dgf) ((knh) knhVar).a, null, wffVar, null, null, 27));
                    }
                } while (!e6xVar.k(value, knhVar));
            }
            return Unit.a;
        }
        k530.a();
        return 0;
    }

    public final void E6() {
        this.f.a.b(new w((byte) 15));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        if (I6((defpackage.qef) r10, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008f, code lost:
    
        if (r9 == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F6(defpackage.yk6 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.kff
            if (r0 == 0) goto L13
            r0 = r10
            kff r0 = (defpackage.kff) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            kff r0 = new kff
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            e6x r3 = r9.g
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L45
            if (r2 == r7) goto L41
            if (r2 == r6) goto L3d
            if (r2 == r5) goto L39
            if (r2 != r4) goto L33
            defpackage.hzg.W(r10)
            goto L92
        L33:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r8
        L39:
            defpackage.hzg.W(r10)
            goto L75
        L3d:
            defpackage.hzg.W(r10)
            goto L62
        L41:
            defpackage.hzg.W(r10)
            goto L57
        L45:
            defpackage.hzg.W(r10)
            r0.j = r7
            r3.getClass()
            jnh r10 = defpackage.jnh.a
            r3.m(r8, r10)
            kotlin.Unit r10 = kotlin.Unit.a
            if (r10 != r1) goto L57
            goto L91
        L57:
            r0.j = r6
            tuc r10 = r9.d
            java.lang.Object r10 = r10.N(r0)
            if (r10 != r1) goto L62
            goto L91
        L62:
            ref r10 = (defpackage.ref) r10
            if (r10 == 0) goto L95
            boolean r2 = r10 instanceof defpackage.qef
            if (r2 == 0) goto L78
            qef r10 = (defpackage.qef) r10
            r0.j = r5
            java.lang.Object r9 = r9.I6(r10, r0)
            if (r9 != r1) goto L75
            goto L91
        L75:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L78:
            boolean r10 = r10 instanceof defpackage.pef
            if (r10 == 0) goto L95
            owm r9 = r9.i
            r9.c = r8
            kotlin.Unit r9 = kotlin.Unit.a
            inh r10 = new inh
            r10.<init>(r9)
            r0.j = r4
            r3.getClass()
            r3.m(r8, r10)
            if (r9 != r1) goto L92
        L91:
            return r1
        L92:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L95:
            defpackage.k530.a()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nff.F6(yk6):java.lang.Object");
    }

    public final cef G6(aef aefVar) {
        List list;
        def defVar = (def) this.i.c;
        Object obj = null;
        if (defVar == null || (list = defVar.b) == null) {
            return null;
        }
        for (Object obj2 : list) {
            long j = ((cef) obj2).b.a;
            if (aefVar != null && j == aefVar.a) {
                obj = obj2;
                break;
            }
        }
        return (cef) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H6(long j) {
        cef cefVar;
        e6x e6xVar;
        Object value;
        lnh knhVar;
        List list;
        Object next;
        cef cefVarG6 = G6(B6());
        def defVar = (def) this.i.c;
        Object[] objArr = 0;
        if (defVar == null || (list = defVar.b) == null) {
            cefVar = null;
        } else {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((cef) next).b.a != j);
            cefVar = (cef) next;
        }
        if (cefVar != null) {
            do {
                e6xVar = this.g;
                value = e6xVar.getValue();
                knhVar = (lnh) value;
                if (knhVar instanceof knh) {
                    dgf dgfVar = (dgf) ((knh) knhVar).a;
                    long j2 = cefVar.b.a;
                    tfg tfgVar = dgfVar.b;
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                    for (cgf cgfVar : tfgVar.b) {
                        long j3 = cgfVar.a;
                        arrayList.add(new cgf(cgfVar.c, cgfVar.d, j3, cgfVar.b, j3 == j2));
                    }
                    knhVar = new knh(dgf.a(dgfVar, isg.c0(arrayList), xff.a, null, null, 25));
                }
            } while (!e6xVar.k(value, knhVar));
            ln1.f0(a930.G(this), null, null, new c2f((Object) this, (Object) cefVar, (Continuation) (objArr == true ? 1 : 0), (byte) 8), 3);
            String str = cefVar.a;
            String str2 = cefVarG6 != null ? cefVarG6.a : null;
            int i = cefVar.d;
            int i2 = cefVar.e;
            qdf qdfVar = this.f;
            qdfVar.getClass();
            hz0 hz0Var = qdfVar.a;
            if (str2 == null) {
                str2 = "";
            }
            hz0Var.b(new w9f(i2, i, str, str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        if (r0 == r3) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0141, code lost:
    
        if (D6(r4, r2) == r3) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object I6(defpackage.qef r27, defpackage.yk6 r28) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nff.I6(qef, yk6):java.lang.Object");
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
