package defpackage;

import android.app.Activity;
import android.content.Context;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.listmapview.ListMapViewComposeFragment;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o38 implements p61 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public final Object j;
    public final Object k;
    public Object l;
    public Object m;
    public final Object n;
    public Object o;
    public Object p;

    public o38(p28 p28Var, m18 m18Var, vo5 vo5Var) {
        this.b = (byte) 1;
        this.c = p28Var;
        this.k = m18Var;
        this.j = vo5Var;
        byte b = 28;
        this.d = gdw.a(new kx7(p28Var, m18Var, this, 1, b));
        this.l = new kx7(p28Var, m18Var, this, 0, b);
        this.e = gdw.a(new kx7(p28Var, m18Var, this, 2, b));
        this.f = gdw.a(new kx7(p28Var, m18Var, this, 3, b));
        this.g = gdw.a(new kx7(p28Var, m18Var, this, 4, b));
        this.m = new kx7(p28Var, m18Var, this, 5, b);
        this.n = new kx7(p28Var, m18Var, this, 8, b);
        this.h = gdw.a(new kx7(p28Var, m18Var, this, 7, b));
        this.i = il9.b(new kx7(p28Var, m18Var, this, 10, b));
        this.o = gdw.a(new kx7(p28Var, m18Var, this, 9, b));
        this.p = gdw.a(new kx7(p28Var, m18Var, this, 6, b));
    }

    public cu a() {
        m18 m18Var = (m18) this.k;
        pk5 pk5Var = m18Var.f;
        p28 p28Var = (p28) this.c;
        return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) m18Var.O1.get(), (u8h) p28Var.p4.get());
    }

    public iu b() {
        m18 m18Var = (m18) this.k;
        pk5 pk5Var = m18Var.f;
        mk1 mk1Var = (mk1) m18Var.O1.get();
        cu cuVarA = a();
        w9t w9tVarJ = m18Var.j();
        w120 w120VarK = k();
        p28 p28Var = (p28) this.c;
        return gzs.b(pk5Var, mk1Var, cuVarA, w9tVarJ, w120VarK, (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    public sb60 c() {
        p28 p28Var = (p28) this.c;
        dc8 dc8Var = (dc8) p28Var.D4.get();
        lc8 lc8VarD = p28Var.D();
        ofy ofyVar = (ofy) p28Var.c3.get();
        rgk rgkVar = (rgk) p28Var.o5.get();
        rgkVar.getClass();
        return new sb60(dc8Var, lc8VarD, ofyVar, rgkVar, (ya30) p28Var.Z4.get(), (es00) p28Var.N7.get());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0112  */
    /* JADX WARN: Code duplicated, block: B:35:0x012e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0163  */
    /* JADX WARN: Code duplicated, block: B:38:0x016f  */
    /* JADX WARN: Code duplicated, block: B:48:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01a6 -> B:44:0x01a9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x01c9 -> B:31:0x010c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object d(defpackage.qzi r37, defpackage.fy10 r38, defpackage.h220 r39, defpackage.l8i r40, defpackage.yk6 r41) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o38.d(qzi, fy10, h220, l8i, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public Object e(qzi qziVar, Activity activity, l8i l8iVar, yr0 yr0Var, yk6 yk6Var) {
        tm9 tm9Var;
        Activity activity2;
        l8i l8iVar2;
        yr0 yr0Var2;
        qzi qziVar2;
        fy10 fy10Var;
        Activity activity3;
        l8i l8iVar3;
        yr0 yr0Var3;
        io6 io6Var = (io6) this.f;
        if (yk6Var instanceof tm9) {
            tm9Var = (tm9) yk6Var;
            int i = tm9Var.o;
            if ((i & Level.ALL_INT) != 0) {
                tm9Var.o = i - Level.ALL_INT;
            } else {
                tm9Var = new tm9(this, yk6Var);
            }
        } else {
            tm9Var = new tm9(this, yk6Var);
        }
        tm9 tm9Var2 = tm9Var;
        Object objK0 = tm9Var2.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tm9Var2.o;
        byte b = 2;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            Long lN = szi.N(qziVar);
            if (lN == null || lN.longValue() > 0) {
                return Unit.a;
            }
            long jLongValue = lN.longValue();
            tm9Var2.h = qziVar;
            activity2 = activity;
            tm9Var2.i = activity2;
            l8iVar2 = l8iVar;
            tm9Var2.j = l8iVar2;
            yr0Var2 = yr0Var;
            tm9Var2.k = yr0Var2;
            tm9Var2.o = 1;
            objK0 = ln1.K0(io6Var, new pa1(this, jLongValue, continuation, (byte) 9), tm9Var2);
            if (objK0 != vo6Var) {
                qziVar2 = qziVar;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            yr0 yr0Var4 = tm9Var2.k;
            l8i l8iVar4 = tm9Var2.j;
            Activity activity4 = tm9Var2.i;
            qziVar2 = tm9Var2.h;
            hzg.W(objK0);
            yr0Var2 = yr0Var4;
            l8iVar2 = l8iVar4;
            activity2 = activity4;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy10 fy10Var2 = tm9Var2.l;
            yr0Var3 = tm9Var2.k;
            l8i l8iVar5 = tm9Var2.j;
            Activity activity5 = tm9Var2.i;
            qzi qziVar3 = tm9Var2.h;
            hzg.W(objK0);
            qziVar2 = qziVar3;
            l8iVar3 = l8iVar5;
            fy10Var = fy10Var2;
            activity3 = activity5;
        }
        h220 h220Var = (h220) objK0;
        fy10Var.getClass();
        h220Var.getClass();
        ((hz0) this.o).b(new kgi(yr0Var3, String.valueOf(fy10Var.getRemoteId()), Long.valueOf(h220Var.b.size())));
        uq50.O(new ced(j740.v(((zif) ((yif) this.i)).a(afe.b)), new vm9(this, activity3, qziVar2, fy10Var, h220Var, l8iVar3, null), b), szr.x(l8iVar3));
        return Unit.a;
        fy10 fy10Var3 = (fy10) objK0;
        fy10Var3.getClass();
        tm9Var2.h = qziVar2;
        tm9Var2.i = activity2;
        tm9Var2.j = l8iVar2;
        tm9Var2.k = yr0Var2;
        tm9Var2.l = fy10Var3;
        tm9Var2.o = 2;
        objK0 = ln1.K0(io6Var, new ym7((Object) this, (Object) fy10Var3, continuation, (byte) 21), tm9Var2);
        if (objK0 != vo6Var) {
            fy10Var = fy10Var3;
            activity3 = activity2;
            l8iVar3 = l8iVar2;
            yr0Var3 = yr0Var2;
            h220 h220Var2 = (h220) objK0;
            fy10Var.getClass();
            h220Var2.getClass();
            ((hz0) this.o).b(new kgi(yr0Var3, String.valueOf(fy10Var.getRemoteId()), Long.valueOf(h220Var2.b.size())));
            uq50.O(new ced(j740.v(((zif) ((yif) this.i)).a(afe.b)), new vm9(this, activity3, qziVar2, fy10Var, h220Var2, l8iVar3, null), b), szr.x(l8iVar3));
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    public Object f(n5u n5uVar, List list, pau pauVar, int i, yk6 yk6Var) {
        b5u b5uVar;
        n5u n5uVar2;
        int i2;
        Object value;
        o5u o5uVar;
        o38 o38Var = this;
        phm phmVar = (phm) o38Var.m;
        e6x e6xVar = (e6x) o38Var.g;
        if (yk6Var instanceof b5u) {
            b5uVar = (b5u) yk6Var;
            int i3 = b5uVar.l;
            if ((i3 & Level.ALL_INT) != 0) {
                b5uVar.l = i3 - Level.ALL_INT;
            } else {
                b5uVar = new b5u(o38Var, yk6Var);
            }
        } else {
            b5uVar = new b5u(o38Var, yk6Var);
        }
        b5u b5uVar2 = b5uVar;
        Object obj = b5uVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = b5uVar2.l;
        if (i4 == 0) {
            hzg.W(obj);
            int i5 = ((o5u) e6xVar.getValue()).b;
            while (true) {
                Object value2 = e6xVar.getValue();
                o5u o5uVar2 = (o5u) value2;
                o5uVar2.getClass();
                if (e6xVar.k(value2, o5u.a(o5uVar2, null, i, false, null, 29))) {
                    break;
                }
                o38Var = this;
            }
            b5uVar2.h = n5uVar;
            b5uVar2.i = i5;
            b5uVar2.l = 1;
            Object objI = o38Var.i(n5uVar, list, pauVar, i, b5uVar2);
            if (objI == vo6Var) {
                return vo6Var;
            }
            n5uVar2 = n5uVar;
            obj = objI;
            i2 = i5;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = b5uVar2.i;
            n5uVar2 = b5uVar2.h;
            hzg.W(obj);
        }
        i5u i5uVar = (i5u) obj;
        if (i5uVar != null) {
            if (i5uVar instanceof g5u) {
                while (true) {
                    Object value3 = e6xVar.getValue();
                    g5u g5uVar = (g5u) i5uVar;
                    n5u n5uVar3 = n5uVar2;
                    phm phmVar2 = phmVar;
                    if (e6xVar.k(value3, phmVar2.x(n5uVar3, g5uVar.b, g5uVar.a.size(), ((o5u) value3).e))) {
                        break;
                    }
                    phmVar = phmVar2;
                    n5uVar2 = n5uVar3;
                }
            } else {
                n5u n5uVar4 = n5uVar2;
                phm phmVar3 = phmVar;
                if (i5uVar instanceof h5u) {
                    while (true) {
                        Object value4 = e6xVar.getValue();
                        h5u h5uVar = (h5u) i5uVar;
                        phm phmVar4 = phmVar3;
                        n5u n5uVar5 = n5uVar4;
                        if (e6xVar.k(value4, phmVar4.x(n5uVar5, h5uVar.b, h5uVar.a, ((o5u) value4).e))) {
                            break;
                        }
                        n5uVar4 = n5uVar5;
                        phmVar3 = phmVar4;
                    }
                } else if (i5uVar instanceof e5u) {
                    while (true) {
                        Object value5 = e6xVar.getValue();
                        o5u o5uVar3 = (o5u) value5;
                        o5uVar3.getClass();
                        int i6 = i2;
                        if (e6xVar.k(value5, o5u.a(o5uVar3, null, i6, false, null, 21))) {
                            break;
                        }
                        i2 = i6;
                    }
                } else if (i5uVar instanceof f5u) {
                    do {
                        value = e6xVar.getValue();
                        o5uVar = (o5u) value;
                        o5uVar.getClass();
                    } while (!e6xVar.k(value, o5u.a(o5uVar, null, 0, false, null, 23)));
                }
            }
            return i5uVar;
        }
        k530.a();
        return null;
    }

    public Object g(List list, pau pauVar, int i, lwx lwxVar) {
        e6x e6xVar = (e6x) this.g;
        int iB = ((o5u) e6xVar.getValue()).a.b();
        ((o5u) e6xVar.getValue()).a.getClass();
        int iD = ixr.d(i, iB, 50);
        return iD == ((o5u) e6xVar.getValue()).b ? f5u.a : f(((o5u) e6xVar.getValue()).a, list, pauVar, iD, lwxVar);
    }

    public void h(v5u v5uVar) {
        if (!(v5uVar instanceof s5u) || !(((s5u) v5uVar).a instanceof dxt)) {
            ((uy2) this.d).k();
        }
        ((e6x) this.i).m(null, v5uVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public Object i(n5u n5uVar, List list, pau pauVar, int i, yk6 yk6Var) {
        c5u c5uVar;
        n5u n5uVar2;
        int i2;
        w9x w9xVar;
        Object u9xVar;
        List listC;
        boolean z;
        if (yk6Var instanceof c5u) {
            c5uVar = (c5u) yk6Var;
            int i3 = c5uVar.l;
            if ((i3 & Level.ALL_INT) != 0) {
                c5uVar.l = i3 - Level.ALL_INT;
            } else {
                c5uVar = new c5u(this, yk6Var);
            }
        } else {
            c5uVar = new c5u(this, yk6Var);
        }
        c5u c5uVar2 = c5uVar;
        Object obj = c5uVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = c5uVar2.l;
        w9x w9xVar2 = null;
        boolean z2 = true;
        if (i4 == 0) {
            hzg.W(obj);
            hpk hpkVar = (hpk) this.k;
            kbu kbuVar = (kbu) ((pbu) this.e).C2().getValue();
            n5uVar2 = n5uVar;
            c5uVar2.h = n5uVar2;
            i2 = i;
            c5uVar2.i = i2;
            c5uVar2.l = 1;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!((r0u) obj2).f) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List list2 = ((r0u) it.next()).d;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(x2j.j0((cci) it2.next()));
                }
                arrayList2.add(hpk.k(arrayList3));
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (((List) obj3).size() >= 2) {
                    arrayList4.add(obj3);
                }
            }
            List<Pair> listV0 = CollectionsKt.V0(CollectionsKt.T0(arrayList4));
            ArrayList arrayList5 = new ArrayList();
            for (Pair pair : listV0) {
                IndexedValue indexedValue = (IndexedValue) pair.b;
                IndexedValue indexedValue2 = (IndexedValue) pair.c;
                vie vieVar = (vie) CollectionsKt.d0((List) indexedValue.b);
                vie vieVar2 = (vie) CollectionsKt.U((List) indexedValue2.b);
                if (!Intrinsics.f(vieVar, vieVar2)) {
                    w9xVar2 = new w9x(indexedValue2.a, iz4.j(vieVar, vieVar2));
                }
                if (w9xVar2 != null) {
                    arrayList5.add(w9xVar2);
                }
                w9xVar2 = w9xVar2;
            }
            w9xVar = w9xVar2;
            u9xVar = arrayList4.isEmpty() ? new u9x(y9a.b) : arrayList5.isEmpty() ? new u9x(hpk.k(arrayList4)) : hpkVar.h(arrayList4, arrayList5, pauVar, kbuVar, c5uVar2);
            if (u9xVar == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = c5uVar2.i;
            n5u n5uVar3 = c5uVar2.h;
            hzg.W(obj);
            u9xVar = obj;
            n5uVar2 = n5uVar3;
            i2 = i5;
            w9xVar = null;
        }
        v9x v9xVar = (v9x) u9xVar;
        if (v9xVar != null) {
            if (v9xVar instanceof u9x) {
                cn3.K(c5uVar2.getContext());
                u9x u9xVar2 = (u9x) v9xVar;
                double d = u9xVar2.b;
                List list3 = u9xVar2.a;
                this.f = list3;
                if (n5uVar2.a()) {
                    return new h5u(d, i2);
                }
                list3.getClass();
                if (i2 <= 0 || list3.size() < 2) {
                    listC = y9a.b;
                } else {
                    double[] dArrG = w5u.g(list3);
                    double dI = w52.I(dArrG);
                    if (i2 == 1) {
                        listC = a.c(list3);
                    } else {
                        double d2 = 0.0d;
                        if (dI <= 0.0d) {
                            listC = y9a.b;
                        } else {
                            double d3 = dI / ((double) i2);
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayListL = iz4.l(CollectionsKt.U(list3));
                            int size = list3.size();
                            double size2 = d3;
                            int i6 = 1;
                            while (i6 < size) {
                                double d4 = d2;
                                int i7 = i6 - 1;
                                double d5 = dArrG[i7];
                                double d6 = dArrG[i6];
                                while (true) {
                                    z = z2;
                                    if (arrayList6.size() >= i2 - 1 || size2 > d6) {
                                        break;
                                    }
                                    vie vieVar3 = (vie) list3.get(i7);
                                    vie vieVar4 = (vie) list3.get(i6);
                                    double d7 = d6 - d5;
                                    if (d7 > d4) {
                                        double d8 = (size2 - d5) / d7;
                                        double d9 = vieVar3.b;
                                        double dA = phd.a(vieVar4.b, d9, d8, d9);
                                        double d10 = vieVar3.c;
                                        vieVar4 = new vie(dA, phd.a(vieVar4.c, d10, d8, d10), (n3l) null);
                                    }
                                    arrayListL.add(vieVar4);
                                    arrayList6.add(arrayListL);
                                    arrayListL = iz4.l(vieVar4);
                                    size2 = ((double) (arrayList6.size() + 1)) * d3;
                                    d3 = d3;
                                    z2 = z;
                                }
                                arrayListL.add(list3.get(i6));
                                i6++;
                                d2 = d4;
                                d3 = d3;
                                z2 = z;
                            }
                            arrayList6.add(arrayListL);
                            listC = arrayList6;
                        }
                    }
                }
                return listC.isEmpty() ? f5u.a : new g5u(((egc) this.l).K(listC), d);
            }
            if (v9xVar instanceof t9x) {
                return e5u.a;
            }
        }
        k530.a();
        return w9xVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public vo6 j(yk6 yk6Var) {
        d5u d5uVar;
        if (yk6Var instanceof d5u) {
            d5uVar = (d5u) yk6Var;
            int i = d5uVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d5uVar.j = i - Level.ALL_INT;
            } else {
                d5uVar = new d5u(this, yk6Var);
            }
        } else {
            d5uVar = new d5u(this, yk6Var);
        }
        Object obj = d5uVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d5uVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            g1s g1sVar = (g1s) ((uy2) this.d).e;
            vkm vkmVar = new vkm(this, (byte) 17);
            d5uVar.j = 1;
            if (g1sVar.b.collect(vkmVar, d5uVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    public w120 k() {
        pk5 pk5Var = ((m18) this.k).f;
        p28 p28Var = (p28) this.c;
        return gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    public el20 l() {
        pl1 pl1VarA = xfg.a(12);
        m18 m18Var = (m18) this.k;
        pl1VarA.g(g5q.class, m18Var.Y);
        pl1VarA.g(ihs.class, m18Var.y1);
        pl1VarA.g(iet.class, m18Var.z1);
        pl1VarA.g(mgt.class, m18Var.A1);
        pl1VarA.g(art.class, m18Var.B1);
        pl1VarA.g(net.class, m18Var.D1);
        pl1VarA.g(xcp.class, m18Var.E1);
        pl1VarA.g(b9y.class, m18Var.K1);
        pl1VarA.g(z9e.class, m18Var.L1);
        pl1VarA.g(glp.class, m18Var.M1);
        pl1VarA.g(b8z.class, m18Var.N1);
        pl1VarA.g(g0k.class, (kx7) this.l);
        return new el20(pl1VarA.d(true));
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        switch (this.b) {
            case 0:
                ConnectionsListFragment connectionsListFragment = (ConnectionsListFragment) obj;
                q18 q18Var = (q18) this.m;
                connectionsListFragment.b = q18Var.b();
                p28 p28Var = (p28) this.c;
                pl1 pl1VarA = xfg.a(11);
                pl1VarA.g(g5q.class, q18Var.P);
                pl1VarA.g(ihs.class, q18Var.S);
                pl1VarA.g(iet.class, q18Var.T);
                pl1VarA.g(mgt.class, q18Var.U);
                pl1VarA.g(art.class, q18Var.V);
                pl1VarA.g(net.class, q18Var.X);
                pl1VarA.g(xcp.class, q18Var.Y);
                pl1VarA.g(b9y.class, q18Var.B1);
                pl1VarA.g(dms.class, q18Var.D1);
                pl1VarA.g(mcr.class, q18Var.E1);
                pl1VarA.g(b56.class, (kx7) this.o);
                connectionsListFragment.f = new el20(pl1VarA.d(true));
                connectionsListFragment.g = (hz0) p28Var.T2.get();
                connectionsListFragment.h = (wic) p28Var.Ia.get();
                connectionsListFragment.i = il9.a((dor) this.h);
                connectionsListFragment.j = (b06) ((dor) this.i).get();
                io6 io6Var = (io6) p28Var.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                connectionsListFragment.k = new l75(io6Var, firebaseCrashlytics, (byte) 1);
                break;
            default:
                ListMapViewComposeFragment listMapViewComposeFragment = (ListMapViewComposeFragment) obj;
                dagger.android.support.a.a(listMapViewComposeFragment, ((m18) this.k).d());
                listMapViewComposeFragment.viewModelFactory = l();
                p28 p28Var2 = (p28) this.c;
                listMapViewComposeFragment.telemetry = (ofy) p28Var2.c3.get();
                listMapViewComposeFragment.b = new i60(new kho((nx7) ((dor) this.e).get(), (ox7) ((dor) this.f).get(), (px7) ((dor) this.g).get(), (kx7) this.m, p28Var2.e(), p28Var2.q1(), (ofy) p28Var2.c3.get(), (gmf) p28Var2.s9.get()), (xak) p28Var2.la.get(), (aqu) ((dor) this.p).get(), l(), il9.a(p28Var2.S8), (jiu) ((kx7) this.n).get(), (r7s) p28Var2.d7.get(), (g4y) p28Var2.I3.get(), (xyb) p28Var2.ea.get(), (io6) p28Var2.x8.get(), (ofy) p28Var2.c3.get());
                listMapViewComposeFragment.c = il9.a(p28Var2.qa);
                break;
        }
    }

    public o38(n030 n030Var, hpk hpkVar, onu onuVar, egc egcVar, zxm zxmVar, phm phmVar, xim ximVar, uy2 uy2Var, pbu pbuVar) {
        this.b = (byte) 4;
        pbuVar.getClass();
        this.j = n030Var;
        this.k = hpkVar;
        this.l = egcVar;
        this.c = zxmVar;
        this.m = phmVar;
        this.d = uy2Var;
        this.e = pbuVar;
        this.f = y9a.b;
        e6x e6xVarO = al6.O(o5u.i);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(r5u.a);
        this.i = e6xVarO2;
        this.n = oo3.s(e6xVarO2);
        this.p = ximVar.a(ggc.NigelAISummaries);
    }

    public o38(jpi jpiVar, sfk sfkVar, v1k v1kVar, ftg ftgVar, s9 s9Var, ti00 ti00Var, Context context, io6 io6Var, ofy ofyVar, igi igiVar, yif yifVar, ige igeVar, hz0 hz0Var, kx50 kx50Var) {
        this.b = (byte) 2;
        jpiVar.getClass();
        sfkVar.getClass();
        v1kVar.getClass();
        s9Var.getClass();
        ti00Var.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        igiVar.getClass();
        yifVar.getClass();
        hz0Var.getClass();
        this.j = jpiVar;
        this.k = sfkVar;
        this.l = v1kVar;
        this.c = ftgVar;
        this.m = s9Var;
        this.d = ti00Var;
        this.e = context;
        this.f = io6Var;
        this.g = ofyVar;
        this.h = igiVar;
        this.i = yifVar;
        this.n = igeVar;
        this.o = hz0Var;
        this.p = kx50Var;
    }

    public o38() {
        this.b = (byte) 3;
        this.j = new j52(0);
        this.k = new j0f((byte) 0);
        this.n = new ga6();
    }

    public o38(p28 p28Var, q18 q18Var, nv5 nv5Var, vo5 vo5Var, ConnectionsListFragment connectionsListFragment) {
        this.b = (byte) 0;
        this.c = p28Var;
        this.m = q18Var;
        this.j = nv5Var;
        this.k = vo5Var;
        this.l = connectionsListFragment;
        this.d = il9.b(new kx7(p28Var, q18Var, this, 1, (byte) 19));
        byte b = 19;
        this.e = gdw.a(new kx7(p28Var, q18Var, this, 2, b));
        this.f = il9.b(new kx7(p28Var, q18Var, this, 4, b));
        this.n = new kx7(p28Var, q18Var, this, 3, b);
        this.o = new kx7(p28Var, q18Var, this, 0, b);
        this.p = new kx7(p28Var, q18Var, this, 7, b);
        this.g = il9.b(new kx7(p28Var, q18Var, this, 6, b));
        this.h = il9.b(new kx7(p28Var, q18Var, this, 5, b));
        this.i = il9.b(new kx7(p28Var, q18Var, this, 8, b));
    }
}
