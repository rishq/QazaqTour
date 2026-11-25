package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yq9 extends du8 implements vsq, jjg, fm5, ike {
    public tp9 A;
    public wp9 B;
    public vp9 C;
    public up9 D;
    public khg E;
    public ke20 F;
    public edj H;
    public w4g I;
    public lbo r;
    public Function1 s;
    public boolean t;
    public lgl u;
    public nke v;
    public sm3 w;
    public ar9 x;
    public boolean y;
    public boolean z;
    public long G = 9205357640488583168L;
    public long J = 0;

    public yq9(Function1 function1, boolean z, lgl lglVar, lbo lboVar) {
        this.r = lboVar;
        this.s = function1;
        this.t = z;
        this.u = lglVar;
    }

    public static void m1(yq9 yq9Var, ssq ssqVar, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        vp9 vp9Var = yq9Var.C;
        if (vp9Var == null) {
            vp9Var = new vp9();
            vp9Var.l = null;
            vp9Var.m = Long.MAX_VALUE;
            vp9Var.n = false;
            yq9Var.C = vp9Var;
        }
        vp9Var.l = ssqVar;
        vp9Var.m = j;
        edj edjVar = yq9Var.H;
        lbo lboVar = yq9Var.r;
        if (edjVar == null) {
            yq9Var.H = new edj(lboVar, 2);
        } else {
            edjVar.c = lboVar;
            edjVar.b = j2;
        }
        vp9Var.n = false;
        yq9Var.E = vp9Var;
    }

    @Override // defpackage.jjg
    public final void F0(t040 t040Var, nsq nsqVar) {
        Object obj;
        Object obj2;
        long j;
        Object obj3;
        String str;
        Object obj4;
        Object obj5;
        int i = t040Var.d;
        ArrayList arrayList = (ArrayList) t040Var.c;
        j1();
        if (this.t) {
            w4g w4gVar = this.I;
            long j2 = 9205357640488583168L;
            if (w4gVar == null) {
                w4gVar = new w4g();
                w4gVar.c = this;
                w4gVar.a = 9205357640488583168L;
                kz2 kz2Var = new kz2((byte) 3, false);
                kz2Var.d = new ygl();
                w4gVar.k = kz2Var;
                kz2 kz2Var2 = new kz2((byte) 8, false);
                kz2Var2.d = new pgl();
                w4gVar.l = kz2Var2;
                w4gVar.b = 0L;
                this.I = w4gVar;
            }
            w4g w4gVar2 = w4gVar;
            yq9 yq9Var = (yq9) w4gVar2.c;
            o2o o2oVar = (o2o) w4gVar2.h;
            Object obj6 = o2oVar;
            if (o2oVar == null) {
                ejg ejgVar = (ejg) w4gVar2.d;
                ejg ejgVar2 = ejgVar;
                if (ejgVar == null) {
                    djg djgVar = djg.NotInitialized;
                    ejg ejgVar3 = new ejg();
                    ejgVar3.r = djgVar;
                    ejgVar3.s = false;
                    w4gVar2.d = ejgVar3;
                    ejgVar2 = ejgVar3;
                }
                w4gVar2.h = ejgVar2;
                obj6 = ejgVar2;
            }
            boolean z = true;
            if (obj6 instanceof ejg) {
                ejg ejgVar4 = (ejg) obj6;
                if (arrayList.isEmpty()) {
                    return;
                }
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (!u8o.x((cjg) arrayList.get(i2))) {
                        return;
                    }
                }
                cjg cjgVar = (cjg) CollectionsKt.U(arrayList);
                djg djgVar2 = ijg.a[ejgVar4.r.ordinal()] == 1 ? !yq9Var.x1() ? djg.Yes : djg.No : ejgVar4.r;
                ejgVar4.r = djgVar2;
                if (nsqVar == nsq.Initial && djgVar2 == djg.No) {
                    cjgVar.i = true;
                    ejgVar4.s = true;
                }
                if (nsqVar == nsq.Main) {
                    if (djgVar2 == djg.Yes) {
                        w4g.c(w4gVar2, cjgVar, cjgVar.a, 0L, 12);
                        return;
                    }
                    if (ejgVar4.s) {
                        w4gVar2.f(cjgVar, cjgVar, new bjg(i), 0L);
                        w4gVar2.e(cjgVar, new bjg(i), 0L);
                        long j3 = cjgVar.a;
                        hjg hjgVar = (hjg) w4gVar2.e;
                        if (hjgVar == null) {
                            hjgVar = new hjg();
                            hjgVar.r = Long.MAX_VALUE;
                            w4gVar2.e = hjgVar;
                        }
                        hjgVar.r = j3;
                        w4gVar2.h = hjgVar;
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(obj6 instanceof gjg)) {
                if (obj6 instanceof fjg) {
                    fjg fjgVar = (fjg) obj6;
                    if (nsqVar != nsq.Final) {
                        return;
                    }
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (((cjg) arrayList.get(i3)).i) {
                            z = false;
                            break;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        if (((cjg) arrayList.get(i4)).d) {
                            if (arrayList.isEmpty()) {
                                break;
                            }
                            if (z) {
                                long jM = u8o.M((cjg) CollectionsKt.U(arrayList), yq9Var.r, new bjg(i));
                                cjg cjgVar2 = fjgVar.r;
                                cjgVar2.getClass();
                                long jH = z1o.h(jM, u8o.M(cjgVar2, yq9Var.r, new bjg(i)));
                                cjg cjgVar3 = fjgVar.r;
                                if (cjgVar3 != null) {
                                    w4g.c(w4gVar2, cjgVar3, fjgVar.s, jH, 8);
                                    return;
                                } else {
                                    k530.l("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    w4gVar2.a();
                    return;
                }
                if (!(obj6 instanceof hjg)) {
                    k530.a();
                    return;
                }
                hjg hjgVar2 = (hjg) obj6;
                if (nsqVar != nsq.Main) {
                    return;
                }
                long j4 = hjgVar2.r;
                int size4 = arrayList.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i5);
                    if (uq50.D(((cjg) obj).a, j4)) {
                        break;
                    } else {
                        i5++;
                    }
                }
                cjg cjgVar4 = (cjg) obj;
                if (cjgVar4 == null) {
                    return;
                }
                boolean zY = u8o.y(cjgVar4);
                yp9 yp9Var = yp9.a;
                if (!zY) {
                    if (cjgVar4.i) {
                        yq9Var.n1(yp9Var);
                        return;
                    } else {
                        if (z1o.e(u8o.L(cjgVar4, yq9Var.r, new bjg(i), true)) == 0.0f) {
                            return;
                        }
                        w4gVar2.e(cjgVar4, new bjg(i), u8o.L(cjgVar4, yq9Var.r, new bjg(i), false));
                        cjgVar4.i = true;
                        return;
                    }
                }
                int size5 = arrayList.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj2 = null;
                        break;
                    }
                    Object obj7 = arrayList.get(i6);
                    if (((cjg) obj7).d) {
                        obj2 = obj7;
                        break;
                    }
                    i6++;
                }
                cjg cjgVar5 = (cjg) obj2;
                if (cjgVar5 != null) {
                    hjgVar2.r = cjgVar5.a;
                    return;
                }
                if (cjgVar4.i || !u8o.y(cjgVar4)) {
                    yq9Var.n1(yp9Var);
                } else {
                    u8o.t(w4gVar2.d(), cjgVar4, yq9Var.r, new bjg(i), (kz2) w4gVar2.k, w4gVar2.b);
                    float f = ((zj20) yg8.u(yq9Var, lm5.t)).f();
                    long jI = w4gVar2.d().a.i(p2j.D(f, f));
                    w4gVar2.d().a.j();
                    yq9Var.n1(new bq9(or9.c(jI), true));
                }
                w4gVar2.a();
                return;
            }
            gjg gjgVar = (gjg) obj6;
            if (nsqVar == nsq.Initial) {
                return;
            }
            int size6 = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size6) {
                    j = j2;
                    obj3 = null;
                    break;
                }
                obj3 = arrayList.get(i7);
                j = j2;
                int i8 = i7;
                if (uq50.D(((cjg) obj3).a, gjgVar.s)) {
                    break;
                }
                i7 = i8 + 1;
                j2 = j;
            }
            cjg cjgVar6 = (cjg) obj3;
            if (cjgVar6 == null) {
                int size7 = arrayList.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size7) {
                        obj5 = null;
                        break;
                    }
                    obj5 = arrayList.get(i9);
                    if (((cjg) obj5).d) {
                        break;
                    } else {
                        i9++;
                    }
                }
                cjgVar6 = (cjg) obj5;
                if (cjgVar6 == null) {
                    w4gVar2.a();
                    return;
                }
                gjgVar.s = cjgVar6.a;
            }
            cjg cjgVar7 = cjgVar6;
            if (nsqVar != nsq.Main) {
                str = "AwaitTouchSlop.initialDown was not initialized";
            } else if (cjgVar7.i) {
                str = "AwaitTouchSlop.initialDown was not initialized";
                cjg cjgVar8 = gjgVar.r;
                if (cjgVar8 == null) {
                    k530.l(str);
                    return;
                }
                long j5 = gjgVar.s;
                edj edjVar = (edj) w4gVar2.j;
                if (edjVar == null) {
                    k530.l("AwaitTouchSlop.touchSlopDetector was not initialized");
                    return;
                }
                w4gVar2.b(cjgVar8, j5, edjVar);
            } else if (u8o.y(cjgVar7)) {
                int size8 = arrayList.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size8) {
                        obj4 = null;
                        break;
                    }
                    Object obj8 = arrayList.get(i10);
                    if (((cjg) obj8).d) {
                        obj4 = obj8;
                        break;
                    }
                    i10++;
                }
                cjg cjgVar9 = (cjg) obj4;
                if (cjgVar9 == null) {
                    w4gVar2.a();
                } else {
                    gjgVar.s = cjgVar9.a;
                }
                str = "AwaitTouchSlop.initialDown was not initialized";
            } else {
                zj20 zj20Var = (zj20) yg8.u(yq9Var, lm5.t);
                float f2 = tq9.a;
                float fG = zj20Var.g();
                edj edjVar2 = (edj) w4gVar2.j;
                if (edjVar2 == null) {
                    k530.l("Touch slop detector not initialized.");
                    return;
                }
                str = "AwaitTouchSlop.initialDown was not initialized";
                long jL = edjVar2.L(fG, u8o.L(cjgVar7, yq9Var.r, new bjg(i), true), true);
                if ((9223372034707292159L & jL) != j) {
                    cjgVar7.i = true;
                    cjg cjgVar10 = gjgVar.r;
                    cjgVar10.getClass();
                    w4gVar2.f(cjgVar10, cjgVar7, new bjg(i), jL);
                    w4gVar2.e(cjgVar7, new bjg(i), jL);
                    long j6 = cjgVar7.a;
                    hjg hjgVar3 = (hjg) w4gVar2.e;
                    if (hjgVar3 == null) {
                        hjgVar3 = new hjg();
                        hjgVar3.r = Long.MAX_VALUE;
                        w4gVar2.e = hjgVar3;
                    }
                    hjgVar3.r = j6;
                    w4gVar2.h = hjgVar3;
                } else {
                    gjgVar.t = true;
                }
            }
            if (nsqVar == nsq.Final && gjgVar.t) {
                if (!cjgVar7.i) {
                    gjgVar.t = false;
                    return;
                }
                cjg cjgVar11 = gjgVar.r;
                if (cjgVar11 == null) {
                    k530.l(str);
                    return;
                }
                long j7 = gjgVar.s;
                edj edjVar3 = (edj) w4gVar2.j;
                if (edjVar3 != null) {
                    w4gVar2.b(cjgVar11, j7, edjVar3);
                } else {
                    k530.l("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
            }
        }
    }

    @Override // defpackage.n7l
    public final void V0() {
        this.y = false;
        f1();
        this.J = 0L;
        nke nkeVar = this.v;
        if (nkeVar != null) {
            d1(nkeVar);
        }
        this.v = null;
    }

    public final void f1() {
        ar9 ar9Var = this.x;
        if (ar9Var != null) {
            lgl lglVar = this.u;
            if (lglVar != null) {
                lglVar.b(new zq9(ar9Var));
            }
            this.x = null;
        }
    }

    public abstract Object g1(s36 s36Var, yz0 yz0Var);

    public final Function1 h1() {
        return this.s;
    }

    public final boolean i1() {
        return this.t;
    }

    public final void j1() {
        if (this.v == null) {
            nke nkeVar = new nke(this);
            c1(nkeVar);
            this.v = nkeVar;
        }
    }

    public final void k1() {
        tp9 tp9Var = this.A;
        if (tp9Var == null) {
            sp9 sp9Var = sp9.NotInitialized;
            tp9Var = new tp9();
            tp9Var.l = sp9Var;
            tp9Var.m = false;
            this.A = tp9Var;
        }
        tp9Var.l = sp9.NotInitialized;
        tp9Var.m = false;
        this.E = tp9Var;
    }

    public final void l1(ssq ssqVar, long j, edj edjVar) {
        up9 up9Var = this.D;
        if (up9Var == null) {
            up9Var = new up9();
            up9Var.l = null;
            up9Var.m = Long.MAX_VALUE;
            this.D = up9Var;
        }
        up9Var.l = ssqVar;
        up9Var.m = j;
        edjVar.b = 0L;
        this.E = up9Var;
    }

    @Override // defpackage.vsq
    public final void m0() {
        if (this.z) {
            k1();
            if (this.y) {
                t1().mo44trySendJP2dKIU(yp9.a);
            }
            this.F = null;
        }
        this.z = false;
    }

    public final void n1(cq9 cq9Var) {
        if ((cq9Var instanceof aq9) && !this.y) {
            this.y = true;
            y1();
        }
        t1().mo44trySendJP2dKIU(cq9Var);
    }

    public void p1(bq9 bq9Var) {
        if (this.o) {
            ln1.f0(Q0(), null, null, new gw(this, bq9Var, null, (byte) 3), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q1(yk6 yk6Var) {
        vq9 vq9Var;
        if (yk6Var instanceof vq9) {
            vq9Var = (vq9) yk6Var;
            int i = vq9Var.j;
            if ((i & Level.ALL_INT) != 0) {
                vq9Var.j = i - Level.ALL_INT;
            } else {
                vq9Var = new vq9(this, yk6Var);
            }
        } else {
            vq9Var = new vq9(this, yk6Var);
        }
        Object obj = vq9Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vq9Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            ar9 ar9Var = this.x;
            if (ar9Var != null) {
                lgl lglVar = this.u;
                if (lglVar != null) {
                    zq9 zq9Var = new zq9(ar9Var);
                    vq9Var.j = 1;
                    if (lglVar.a(zq9Var, vq9Var) == vo6Var) {
                        return vo6Var;
                    }
                }
            }
            p1(new bq9(0L, false));
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        this.x = null;
        p1(new bq9(0L, false));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r1(aq9 aq9Var, yk6 yk6Var) {
        wq9 wq9Var;
        lgl lglVar;
        ar9 ar9Var;
        aq9 aq9Var2;
        ar9 ar9Var2;
        if (yk6Var instanceof wq9) {
            wq9Var = (wq9) yk6Var;
            int i = wq9Var.l;
            if ((i & Level.ALL_INT) != 0) {
                wq9Var.l = i - Level.ALL_INT;
            } else {
                wq9Var = new wq9(this, yk6Var);
            }
        } else {
            wq9Var = new wq9(this, yk6Var);
        }
        Object obj = wq9Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wq9Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            ar9 ar9Var3 = this.x;
            if (ar9Var3 != null && (lglVar = this.u) != null) {
                zq9 zq9Var = new zq9(ar9Var3);
                wq9Var.h = aq9Var;
                wq9Var.l = 1;
                if (lglVar.a(zq9Var, wq9Var) != vo6Var) {
                }
                return vo6Var;
            }
            this.x = ar9Var;
            o1(aq9Var.a);
            return Unit.a;
        }
        if (i2 == 1) {
            aq9Var = wq9Var.h;
            hzg.W(obj);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ar9Var2 = wq9Var.i;
            aq9Var2 = wq9Var.h;
            hzg.W(obj);
        }
        ar9Var = ar9Var2;
        aq9Var = aq9Var2;
        this.x = ar9Var;
        o1(aq9Var.a);
        return Unit.a;
        ar9Var = new ar9();
        lgl lglVar2 = this.u;
        if (lglVar2 != null) {
            wq9Var.h = aq9Var;
            wq9Var.i = ar9Var;
            wq9Var.l = 2;
            if (lglVar2.a(ar9Var, wq9Var) != vo6Var) {
                aq9Var2 = aq9Var;
                ar9Var2 = ar9Var;
                ar9Var = ar9Var2;
                aq9Var = aq9Var2;
            }
            return vo6Var;
        }
        this.x = ar9Var;
        o1(aq9Var.a);
        return Unit.a;
    }

    public void s(msq msqVar, nsq nsqVar, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z = true;
        this.z = true;
        j1();
        if (this.t) {
            khg khgVar = this.E;
            Object obj6 = khgVar;
            if (khgVar == null) {
                tp9 tp9Var = this.A;
                tp9 tp9Var2 = tp9Var;
                if (tp9Var == null) {
                    sp9 sp9Var = sp9.NotInitialized;
                    tp9 tp9Var3 = new tp9();
                    tp9Var3.l = sp9Var;
                    tp9Var3.m = false;
                    this.A = tp9Var3;
                    tp9Var2 = tp9Var3;
                }
                this.E = tp9Var2;
                obj6 = tp9Var2;
            }
            if (obj6 instanceof tp9) {
                tp9 tp9Var4 = (tp9) obj6;
                if (!msqVar.a.isEmpty() && sdy.f(msqVar, false, false)) {
                    ssq ssqVar = (ssq) CollectionsKt.U(msqVar.a);
                    sp9 sp9Var2 = uq9.a[tp9Var4.l.ordinal()] == 1 ? !x1() ? sp9.Yes : sp9.No : tp9Var4.l;
                    tp9Var4.l = sp9Var2;
                    if (nsqVar == nsq.Initial && sp9Var2 == sp9.No) {
                        ssqVar.a();
                        tp9Var4.m = true;
                    }
                    if (nsqVar == nsq.Main) {
                        if (sp9Var2 == sp9.Yes) {
                            m1(this, ssqVar, ssqVar.a, 0L, 12);
                            return;
                        }
                        if (tp9Var4.m) {
                            w1(ssqVar, ssqVar, 0L);
                            v1(0L, ssqVar);
                            long j2 = ssqVar.a;
                            wp9 wp9Var = this.B;
                            if (wp9Var == null) {
                                wp9Var = new wp9();
                                wp9Var.l = Long.MAX_VALUE;
                                this.B = wp9Var;
                            }
                            wp9Var.l = j2;
                            this.E = wp9Var;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(obj6 instanceof vp9)) {
                if (obj6 instanceof up9) {
                    up9 up9Var = (up9) obj6;
                    if (nsqVar != nsq.Final) {
                        return;
                    }
                    List list = msqVar.a;
                    List list2 = list;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        if (((ssq) list.get(i)).b()) {
                            z = false;
                            break;
                        }
                    }
                    int size2 = list2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (((ssq) list.get(i2)).d) {
                            if (list.isEmpty()) {
                                break;
                            }
                            if (z) {
                                long j3 = ((ssq) CollectionsKt.U(list)).c;
                                ssq ssqVar2 = up9Var.l;
                                ssqVar2.getClass();
                                long jH = z1o.h(j3, ssqVar2.c);
                                ssq ssqVar3 = up9Var.l;
                                if (ssqVar3 != null) {
                                    m1(this, ssqVar3, up9Var.m, jH, 8);
                                    return;
                                } else {
                                    k530.l("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    k1();
                    return;
                }
                if (!(obj6 instanceof wp9)) {
                    k530.a();
                    return;
                }
                wp9 wp9Var2 = (wp9) obj6;
                if (nsqVar != nsq.Main) {
                    return;
                }
                long j4 = wp9Var2.l;
                List list3 = msqVar.a;
                int size3 = list3.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        obj = null;
                        break;
                    }
                    obj = list3.get(i3);
                    if (uq50.D(((ssq) obj).a, j4)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                ssq ssqVar4 = (ssq) obj;
                if (ssqVar4 == null) {
                    return;
                }
                boolean zU = a930.u(ssqVar4);
                yp9 yp9Var = yp9.a;
                if (!zU) {
                    if (ssqVar4.b()) {
                        t1().mo44trySendJP2dKIU(yp9Var);
                        return;
                    } else {
                        if (z1o.e(a930.N(ssqVar4, true)) == 0.0f) {
                            return;
                        }
                        v1(a930.N(ssqVar4, false), ssqVar4);
                        ssqVar4.a();
                        return;
                    }
                }
                List list4 = msqVar.a;
                int size4 = list4.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        obj2 = null;
                        break;
                    }
                    Object obj7 = list4.get(i4);
                    if (((ssq) obj7).d) {
                        obj2 = obj7;
                        break;
                    }
                    i4++;
                }
                ssq ssqVar5 = (ssq) obj2;
                if (ssqVar5 != null) {
                    wp9Var2.l = ssqVar5.a;
                    return;
                }
                if (ssqVar4.b() || !a930.u(ssqVar4)) {
                    t1().mo44trySendJP2dKIU(yp9Var);
                } else {
                    u1().a.f(0L, ssqVar4);
                    float f = ((zj20) yg8.u(this, lm5.t)).f();
                    long jI = u1().a.i(p2j.D(f, f));
                    u1().a.j();
                    t1().mo44trySendJP2dKIU(new bq9(or9.c(jI), false));
                    this.z = false;
                }
                k1();
                return;
            }
            vp9 vp9Var = (vp9) obj6;
            if (nsqVar == nsq.Initial) {
                return;
            }
            List list5 = msqVar.a;
            List list6 = list5;
            int size5 = list6.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    obj3 = null;
                    break;
                }
                Object obj8 = list5.get(i5);
                if (uq50.D(((ssq) obj8).a, vp9Var.m)) {
                    obj3 = obj8;
                    break;
                }
                i5++;
            }
            ssq ssqVar6 = (ssq) obj3;
            if (ssqVar6 == null) {
                int size6 = list6.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size6) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list5.get(i6);
                    if (((ssq) obj5).d) {
                        break;
                    } else {
                        i6++;
                    }
                }
                ssqVar6 = (ssq) obj5;
                if (ssqVar6 == null) {
                    k1();
                    return;
                }
                vp9Var.m = ssqVar6.a;
            }
            if (nsqVar == nsq.Main) {
                if (ssqVar6.b()) {
                    ssq ssqVar7 = vp9Var.l;
                    if (ssqVar7 == null) {
                        k530.l("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j5 = vp9Var.m;
                    edj edjVar = this.H;
                    if (edjVar == null) {
                        k530.l("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    l1(ssqVar7, j5, edjVar);
                } else if (a930.u(ssqVar6)) {
                    int size7 = list6.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size7) {
                            obj4 = null;
                            break;
                        }
                        obj4 = list5.get(i7);
                        if (((ssq) obj4).d) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    ssq ssqVar8 = (ssq) obj4;
                    if (ssqVar8 == null) {
                        k1();
                    } else {
                        vp9Var.m = ssqVar8.a;
                    }
                } else {
                    float fM = tq9.m((zj20) yg8.u(this, lm5.t), ssqVar6.i);
                    edj edjVar2 = this.H;
                    if (edjVar2 == null) {
                        k530.l("Touch slop detector not initialized.");
                        return;
                    }
                    long jL = edjVar2.L(fM, a930.N(ssqVar6, true), true);
                    if ((9223372034707292159L & jL) != 9205357640488583168L) {
                        boolean zS0 = s0(ssqVar6);
                        ike ikeVarL = e250.L(this);
                        boolean z2 = ikeVarL != null && ikeVarL.s0(ssqVar6);
                        if (zS0 || !z2) {
                            ssqVar6.a();
                            ssq ssqVar9 = vp9Var.l;
                            ssqVar9.getClass();
                            w1(ssqVar9, ssqVar6, jL);
                            v1(jL, ssqVar6);
                            long j6 = ssqVar6.a;
                            wp9 wp9Var3 = this.B;
                            if (wp9Var3 == null) {
                                wp9Var3 = new wp9();
                                wp9Var3.l = Long.MAX_VALUE;
                                this.B = wp9Var3;
                            }
                            wp9Var3.l = j6;
                            this.E = wp9Var3;
                        } else {
                            vp9Var.n = true;
                        }
                    } else {
                        vp9Var.n = true;
                    }
                }
            }
            if (nsqVar == nsq.Final && vp9Var.n) {
                if (!ssqVar6.b()) {
                    vp9Var.n = false;
                    return;
                }
                ssq ssqVar10 = vp9Var.l;
                if (ssqVar10 == null) {
                    k530.l("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j7 = vp9Var.m;
                edj edjVar3 = this.H;
                if (edjVar3 != null) {
                    l1(ssqVar10, j7, edjVar3);
                } else {
                    k530.l("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
            }
        }
    }

    @Override // defpackage.ike
    public final boolean s0(ssq ssqVar) {
        if (a930.s(ssqVar)) {
            return this.t;
        }
        if (!a930.u(ssqVar)) {
            if (this.H == null) {
                this.H = new edj(this.r, 2);
            }
            float fG = ((zj20) yg8.u(this, lm5.t)).g();
            long jN = a930.N(ssqVar, false);
            edj edjVar = this.H;
            if (edjVar == null) {
                k530.l("Touch slop detector not initialized.");
                return false;
            }
            if (!z1o.d(edjVar.L(fG, jN, false), 9205357640488583168L)) {
                long jI = z1o.i(edjVar.b, jN);
                double dAtan2 = ((double) (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (jI & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jI >> 32))))) * 180.0f)) / 3.141592653589793d;
                lbo lboVar = (lbo) edjVar.c;
                int i = lboVar == null ? -1 : n7z.a[lboVar.ordinal()];
                if (i == 1 ? dAtan2 < 30.0d : !(i != 2 || dAtan2 <= 30.0d)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s1(bq9 bq9Var, yk6 yk6Var) {
        xq9 xq9Var;
        if (yk6Var instanceof xq9) {
            xq9Var = (xq9) yk6Var;
            int i = xq9Var.k;
            if ((i & Level.ALL_INT) != 0) {
                xq9Var.k = i - Level.ALL_INT;
            } else {
                xq9Var = new xq9(this, yk6Var);
            }
        } else {
            xq9Var = new xq9(this, yk6Var);
        }
        Object obj = xq9Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xq9Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            ar9 ar9Var = this.x;
            if (ar9Var != null) {
                lgl lglVar = this.u;
                if (lglVar != null) {
                    br9 br9Var = new br9(ar9Var);
                    xq9Var.h = bq9Var;
                    xq9Var.k = 1;
                    if (lglVar.a(br9Var, xq9Var) == vo6Var) {
                        return vo6Var;
                    }
                }
            }
            p1(bq9Var);
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bq9Var = xq9Var.h;
        hzg.W(obj);
        this.x = null;
        p1(bq9Var);
        return Unit.a;
    }

    public final ch4 t1() {
        sm3 sm3Var = this.w;
        if (sm3Var != null) {
            return sm3Var;
        }
        k530.l("Events channel not initialized.");
        return null;
    }

    public final ke20 u1() {
        ke20 ke20Var = this.F;
        if (ke20Var != null) {
            return ke20Var;
        }
        k530.l("Velocity Tracker not initialized.");
        return null;
    }

    @Override // defpackage.ike
    public final boolean v(cjg cjgVar) {
        return u8o.x(cjgVar) && this.t;
    }

    public final void v1(long j, ssq ssqVar) {
        long jO = ln1.x0(this.b).O(0L);
        if (!z1o.d(this.G, 9205357640488583168L) && !z1o.d(jO, this.G)) {
            this.J = z1o.i(this.J, z1o.h(jO, this.G));
        }
        this.G = jO;
        ke20 ke20VarU1 = u1();
        ke20VarU1.a.f(this.J, ssqVar);
        t1().mo44trySendJP2dKIU(new zp9(j, false));
    }

    public final void w1(ssq ssqVar, ssq ssqVar2, long j) {
        if (this.F == null) {
            this.F = new ke20();
        }
        u1().a.f(0L, ssqVar);
        long jH = z1o.h(ssqVar2.c, j);
        this.J = 0L;
        if (((Boolean) this.s.invoke(new ctq(ssqVar.i))).booleanValue()) {
            if (!this.y) {
                if (this.w == null) {
                    this.w = ut3.I(Integer.MAX_VALUE, null, null, 6);
                }
                y1();
            }
            this.G = ln1.x0(this).O(0L);
            t1().mo44trySendJP2dKIU(new aq9(jH));
        }
    }

    public abstract boolean x1();

    @Override // defpackage.jjg
    public final void y0() {
        w4g w4gVar = this.I;
        if (w4gVar != null) {
            w4gVar.a();
            yq9 yq9Var = (yq9) w4gVar.c;
            if (yq9Var.y) {
                yq9Var.n1(yp9.a);
            }
            w4gVar.i = null;
            kz2 kz2Var = (kz2) w4gVar.l;
            kz2Var.c = 0;
            ((pgl) kz2Var.d).b = 0;
        }
    }

    public final void y1() {
        this.y = true;
        Continuation continuation = null;
        if (this.w == null) {
            this.w = ut3.I(Integer.MAX_VALUE, null, null, 6);
        }
        ln1.f0(Q0(), null, null, new yz0((Object) this, continuation, (byte) 2), 3);
    }

    public final void z1(Function1 function1, boolean z, lgl lglVar, lbo lboVar, boolean z2) {
        this.s = function1;
        boolean z3 = true;
        if (this.t != z) {
            this.t = z;
            if (!z) {
                f1();
                this.I = null;
            }
            z2 = true;
        }
        if (!Intrinsics.f(this.u, lglVar)) {
            f1();
            this.u = lglVar;
        }
        if (this.r != lboVar) {
            this.r = lboVar;
        } else {
            z3 = z2;
        }
        if (z3) {
            boolean z4 = this.z;
            yp9 yp9Var = yp9.a;
            if (z4) {
                k1();
                if (this.y) {
                    t1().mo44trySendJP2dKIU(yp9Var);
                }
                this.F = null;
            }
            w4g w4gVar = this.I;
            if (w4gVar != null) {
                w4gVar.a();
                yq9 yq9Var = (yq9) w4gVar.c;
                if (yq9Var.y) {
                    yq9Var.n1(yp9Var);
                }
                w4gVar.i = null;
                kz2 kz2Var = (kz2) w4gVar.l;
                kz2Var.c = 0;
                ((pgl) kz2Var.d).b = 0;
            }
        }
    }

    public void o1(long j) {
    }
}
