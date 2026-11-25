package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.user.profile.photo.UserProfilePhotoFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vhi implements p61 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;

    public vhi(skd skdVar, thc thcVar, osp ospVar, io6 io6Var, mr4 mr4Var) {
        this.b = (byte) 5;
        thcVar.getClass();
        ospVar.getClass();
        io6Var.getClass();
        this.c = thcVar;
        this.d = ospVar;
        this.e = io6Var;
        this.f = mr4Var;
        this.i = al6.O("");
        this.j = al6.O(Boolean.FALSE);
        this.g = al6.O(e1d.b);
        thc thcVar2 = (thc) skdVar.c;
        List<x3b> listB0 = CollectionsKt.B0(f5b.a, new ms7(skdVar));
        ArrayList arrayList = new ArrayList(jz4.q(10, listB0));
        for (x3b x3bVar : listB0) {
            arrayList.add(new qm(x3bVar instanceof isp ? thcVar2.c((isp) x3bVar) : thcVar2.a(x3bVar), skdVar, x3bVar, (byte) 6));
        }
        wra entries = ggc.getEntries();
        ArrayList arrayList2 = new ArrayList(jz4.q(10, entries));
        Iterator<E> it = entries.iterator();
        while (true) {
            byte b = 7;
            if (!it.hasNext()) {
                ycd[] ycdVarArr = (ycd[]) CollectionsKt.M0(CollectionsKt.s0(arrayList, arrayList2)).toArray(new ycd[0]);
                byte b2 = 4;
                Continuation continuation = null;
                this.h = ut3.f0(ut3.g0(new vz2(ycdVarArr, b2), ((osp) this.d).c(), ((osp) this.d).a(), new m11(b2, continuation, (byte) 2)), (e6x) this.i, (e6x) this.j, (e6x) this.g, new l6b(this, continuation, (byte) 0));
                m4w m4wVarC = cn1.c(0, 0, null, 7);
                this.k = m4wVarC;
                this.l = oo3.r(m4wVarC);
                return;
            }
            ggc ggcVar = (ggc) it.next();
            arrayList2.add(new qm(thcVar2.b(ggcVar), skdVar, ggcVar, b));
        }
    }

    public static boolean h(d1d d1dVar, t5b t5bVar) {
        boolean zL;
        if (d1dVar.b()) {
            if (d1dVar instanceof v0d) {
                String lowerCase = t5bVar.a.b.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                zL = new Regex("core|cs").a(lowerCase);
            } else if (d1dVar instanceof w0d) {
                zL = StringsKt.L(t5bVar.a.b, "disco", true);
            } else if (d1dVar instanceof z0d) {
                zL = StringsKt.L(t5bVar.a.b, "grow", true);
            } else if (d1dVar instanceof c1d) {
                zL = StringsKt.L(t5bVar.a.b, "trex", true);
            } else if (d1dVar instanceof u0d) {
                zL = StringsKt.L(t5bVar.a.b, "-adv-", true);
            } else if (d1dVar instanceof a1d) {
                zL = StringsKt.L(t5bVar.a.b, "-plan-", true);
            } else if (d1dVar instanceof b1d) {
                zL = StringsKt.L(t5bVar.a.b, "-xplr-", true);
            } else if (d1dVar instanceof x0d) {
                zL = t5bVar.e instanceof q5b;
            } else if (d1dVar instanceof y0d) {
                zL = t5bVar.e instanceof r5b;
            } else {
                k530.a();
            }
            if (zL) {
                return true;
            }
        }
        return false;
    }

    public Object a(long j, lwx lwxVar) {
        Object objK0 = ln1.K0((io6) this.f, new pa1(this, j, null, (byte) 1), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(nhi nhiVar, yk6 yk6Var) {
        shi shiVar;
        zgi ygiVar;
        if (yk6Var instanceof shi) {
            shiVar = (shi) yk6Var;
            int i = shiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                shiVar.k = i - Level.ALL_INT;
            } else {
                shiVar = new shi(this, yk6Var);
            }
        } else {
            shiVar = new shi(this, yk6Var);
        }
        Object obj = shiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = shiVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            l220 l220Var = (l220) this.f;
            if (l220Var == null) {
                return Unit.a;
            }
            long j = l220Var.a;
            p9b p9bVar = (p9b) this.e;
            if (nhiVar != null) {
                if (nhiVar instanceof lhi) {
                    lhi lhiVar = (lhi) nhiVar;
                    ygiVar = new xgi(lhiVar.a, lhiVar.b, lhiVar.c);
                } else if (nhiVar instanceof mhi) {
                    mhi mhiVar = (mhi) nhiVar;
                    ygiVar = new ygi(mhiVar.a, mhiVar.b, mhiVar.c);
                }
                shiVar.h = nhiVar;
                shiVar.k = 1;
                if (p9bVar.b(j, ygiVar, shiVar) == vo6Var) {
                    return vo6Var;
                }
            }
            k530.a();
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        nhiVar = shiVar.h;
        hzg.W(obj);
        tfg tfgVar = (tfg) this.g;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : tfgVar.b) {
            if (((nhi) obj2).getClass() != nhiVar.getClass()) {
                arrayList.add(obj2);
            }
        }
        this.g = isg.c0(arrayList);
        l();
        return Unit.a;
    }

    public ycd c() {
        lc8 lc8Var = (lc8) this.d;
        byte b = 1;
        return p45.G(j740.v(new nfd(mwr.F(lc8Var.a, true, new String[]{"table_join_area_download_request_trails", "table_area_download_request"}, new kc8(lc8Var, b)), ((zif) ((yif) this.e)).a(nee.b), new a21(this, (Continuation) null, b))), (io6) this.f);
    }

    public ycd d(long j) {
        return p45.G(new f22(mwr.F(((dc8) this.c).a, false, new String[]{"table_join_area_to_trail"}, new n9(j, (byte) 19)), this, (byte) 2), (io6) this.f);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object e(List list, yk6 yk6Var) {
        thi thiVar;
        Object obj;
        dz2 dz2Var = (dz2) this.c;
        if (yk6Var instanceof thi) {
            thiVar = (thi) yk6Var;
            int i = thiVar.k;
            if ((i & Level.ALL_INT) != 0) {
                thiVar.k = i - Level.ALL_INT;
            } else {
                thiVar = new thi(this, yk6Var);
            }
        } else {
            thiVar = new thi(this, yk6Var);
        }
        Object objA = thiVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = thiVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            if (!list.isEmpty()) {
                thiVar.k = 1;
                objA = dz2Var.a(thiVar);
                if (objA != vo6Var) {
                }
                return vo6Var;
            }
            return Boolean.valueOf(z);
        }
        if (i2 == 1) {
            hzg.W(objA);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = thiVar.h;
            hzg.W(objA);
        }
        boolean z = ((Boolean) obj).booleanValue();
        return Boolean.valueOf(z);
        ((Boolean) objA).getClass();
        thiVar.h = objA;
        thiVar.k = 2;
        Object objI = dz2Var.b.i(phi.h, thiVar);
        if (objI != vo6Var) {
            objI = Unit.a;
        }
        if (objI != vo6Var) {
            obj = objA;
            if (((Boolean) obj).booleanValue()) {
            }
            return Boolean.valueOf(z);
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        if (r14 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00df, code lost:
    
        if (r14 == r1) goto L43;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00df -> B:44:0x00e2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(defpackage.l220 r13, defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vhi.f(l220, yk6):java.lang.Object");
    }

    public l22 g(long j, String str, int i, v30 v30Var, e12 e12Var) {
        String strD;
        nn9 in9Var;
        if (v30Var != null) {
            strD = ((ho3) this.i).d(v30Var.a);
        } else {
            strD = null;
        }
        k22 k22Var = new k22(j, str, strD, i);
        if (e12Var.equals(c12.a) || e12Var.equals(d12.a)) {
            in9Var = kn9.a;
        } else if (e12Var.equals(z02.a)) {
            in9Var = fn9.a;
        } else {
            boolean zEquals = e12Var.equals(a12.a);
            gn9 gn9Var = gn9.a;
            if (zEquals) {
                in9Var = gn9Var;
            } else {
                if (!(e12Var instanceof b12)) {
                    k530.a();
                    return null;
                }
                try {
                    in9Var = new in9(Integer.parseInt((String) StringsKt__StringsKt.split$default(((b12) e12Var).a(), new String[]{"-"}, false, 0, 6, null).get(1)) / 100.0f);
                } catch (Exception e) {
                    tfj.k(((ofy) this.j).a(), "AreaRepositoryImpl", "Failed to parse progress from InProgress download", e, null, null, 24);
                    in9Var = gn9Var;
                }
            }
        }
        return new l22(k22Var, in9Var);
    }

    public Object i(p5b p5bVar, t5b t5bVar, lwx lwxVar) {
        Object objK0 = ln1.K0((io6) this.e, new ia(t5bVar, p5bVar, this, null, (byte) 19), lwxVar);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }

    public void j(String str) {
        str.getClass();
        e6x e6xVar = (e6x) this.i;
        e6xVar.getClass();
        e6xVar.m(null, str);
    }

    public void k(d1d d1dVar) {
        Object value;
        ArrayList arrayList;
        e6x e6xVar = (e6x) this.g;
        do {
            value = e6xVar.getValue();
            List<d1d> list = ((e1d) value).a;
            arrayList = new ArrayList(jz4.q(10, list));
            for (d1d d1dVarC : list) {
                if (d1dVar.a() && d1dVarC.a() && !d1dVarC.equals(d1dVar)) {
                    d1dVarC = d1dVarC.c(false);
                } else if (Intrinsics.f(d1dVarC, d1dVar)) {
                    d1dVarC = d1dVarC.c(!d1dVarC.b());
                }
                arrayList.add(d1dVarC);
            }
        } while (!e6xVar.k(value, new e1d(arrayList)));
    }

    public void l() {
        e6x e6xVar = (e6x) this.i;
        tfg tfgVar = (tfg) this.g;
        ArrayList arrayList = new ArrayList();
        for (Object obj : tfgVar.b) {
            nhi nhiVar = (nhi) obj;
            if (!(nhiVar instanceof lhi) || !((Set) this.h).containsAll(((lhi) nhiVar).c)) {
                arrayList.add(obj);
            }
        }
        e6xVar.m(null, isg.c0(arrayList));
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.l;
        switch (b) {
            case 3:
                v23 v23Var = (v23) obj;
                p28 p28Var = (p28) this.c;
                v23Var.h = (ast) p28Var.n6.get();
                v23Var.k = (ofy) p28Var.c3.get();
                v23Var.l = (ConnectivityManager) p28Var.W2.get();
                v23Var.m = (s0o) p28Var.N3.get();
                v23Var.n = p28Var.N();
                il9.a(p28Var.Q7);
                v23Var.q = (hz0) p28Var.T2.get();
                v23Var.r = (xo1) p28Var.J9.get();
                il9.a(p28Var.K9);
                v23Var.s = (s9) p28Var.V2.get();
                v23Var.t = (io6) p28Var.x8.get();
                v23Var.u = (io6) p28Var.M2.get();
                v23Var.v = (u8h) p28Var.p4.get();
                v23Var.w = p28Var.P1();
                v23Var.x = p28Var.a0();
                v23Var.y = new p9b((dte) ((dor) this.f).get(), (j6b) p28Var.r3.get());
                v23Var.z = (fbr) ((dor) obj2).get();
                v23Var.A = il9.a(p28Var.S8);
                break;
            default:
                UserProfilePhotoFragment userProfilePhotoFragment = (UserProfilePhotoFragment) obj;
                q18 q18Var = (q18) this.e;
                userProfilePhotoFragment.b = q18Var.b();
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
                pl1VarA.g(s420.class, (k28) this.h);
                userProfilePhotoFragment.f = new el20(pl1VarA.d(true));
                userProfilePhotoFragment.g = (c8q) ((dor) obj2).get();
                break;
        }
    }

    public vhi(dz2 dz2Var, tab tabVar, p9b p9bVar) {
        this.b = (byte) 0;
        this.c = dz2Var;
        this.d = tabVar;
        this.e = p9bVar;
        this.g = isg.H(new nhi[0]);
        this.h = jaa.b;
        e6x e6xVarO = al6.O(isg.H(new nhi[0]));
        this.i = e6xVarO;
        this.k = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(gii.a);
        this.j = e6xVarO2;
        this.l = oo3.s(e6xVarO2);
    }

    public vhi(Context context, w56 w56Var, l8i l8iVar, ft4 ft4Var, wic wicVar, hz0 hz0Var, b06 b06Var, oy5 oy5Var, z85 z85Var, hn hnVar) {
        this.b = (byte) 2;
        this.c = context;
        this.d = w56Var;
        this.e = l8iVar;
        this.f = ft4Var;
        this.g = wicVar;
        this.h = hz0Var;
        this.i = b06Var;
        this.j = oy5Var;
        this.k = z85Var;
        this.l = hnVar;
    }

    public vhi(dc8 dc8Var, lc8 lc8Var, yif yifVar, io6 io6Var, ti00 ti00Var, sb60 sb60Var, ho3 ho3Var, ofy ofyVar, y830 y830Var, ov9 ov9Var) {
        this.b = (byte) 1;
        dc8Var.getClass();
        yifVar.getClass();
        io6Var.getClass();
        ti00Var.getClass();
        ofyVar.getClass();
        y830Var.getClass();
        this.c = dc8Var;
        this.d = lc8Var;
        this.e = yifVar;
        this.f = io6Var;
        this.g = ti00Var;
        this.h = sb60Var;
        this.i = ho3Var;
        this.j = ofyVar;
        this.k = y830Var;
        this.l = ov9Var;
    }

    public vhi(faj fajVar, zt9 zt9Var, ofy ofyVar, s9 s9Var, io6 io6Var, ntd ntdVar, g4y g4yVar) {
        this.b = (byte) 6;
        fajVar.getClass();
        ofyVar.getClass();
        s9Var.getClass();
        io6Var.getClass();
        g4yVar.getClass();
        this.c = fajVar;
        this.d = zt9Var;
        this.e = ofyVar;
        this.f = s9Var;
        this.g = io6Var;
        this.h = ntdVar;
        this.j = g4yVar;
        e6x e6xVarO = al6.O(Boolean.FALSE);
        this.i = e6xVarO;
        this.k = oo3.s(e6xVarO);
        daz dazVar = eaz.V0;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(e3o.t);
        linkedHashSet.add(evg.u);
        linkedHashSet.add(w2l.t);
        linkedHashSet.add(fb20.r);
        linkedHashSet.add(s2l.u);
        dazVar.getClass();
        this.l = new caz("GpsStatusStateContainer", linkedHashSet);
    }

    public vhi(m2b m2bVar, g2b g2bVar, h3y h3yVar, int i, int i2) {
        this.b = (byte) 7;
        this.c = m2bVar;
        this.e = g2bVar;
        this.f = h3yVar;
        this.g = new suy();
        this.h = h3yVar.a(m2bVar.t, new upi(this, (byte) 1));
        this.i = new dex(this);
        this.j = new eex(this, i);
        this.k = new fex(this, i2);
        this.l = new fvf(this);
        cex cexVar = new cex(this);
        this.d = cexVar;
        m2bVar.m.a(cexVar);
    }

    public vhi(p28 p28Var) {
        this.b = (byte) 3;
        this.c = p28Var;
        byte b = 7;
        this.d = gdw.a(new rx7(p28Var, this, 1, b));
        this.e = gdw.a(new rx7(p28Var, this, 2, b));
        this.f = gdw.a(new rx7(p28Var, this, 0, b));
        this.g = gdw.a(new rx7(p28Var, this, 6, b));
        this.h = gdw.a(new rx7(p28Var, this, 5, b));
        this.i = gdw.a(new rx7(p28Var, this, 7, b));
        this.j = gdw.a(new rx7(p28Var, this, 8, b));
        this.k = gdw.a(new rx7(p28Var, this, 4, b));
        this.l = gdw.a(new rx7(p28Var, this, 3, b));
    }

    public vhi(p28 p28Var, q18 q18Var, w5u w5uVar, ir5 ir5Var, UserProfilePhotoFragment userProfilePhotoFragment) {
        this.b = (byte) 4;
        this.d = p28Var;
        this.e = q18Var;
        this.c = userProfilePhotoFragment;
        byte b = 16;
        this.f = il9.b(new k28(p28Var, this, 1, b));
        this.g = il9.b(new k28(p28Var, this, 2, b));
        this.h = new k28(p28Var, this, 0, b);
        this.i = il9.b(new k28(p28Var, this, 4, b));
        this.j = new k28(p28Var, this, 6, b);
        this.k = il9.b(new k28(p28Var, this, 5, b));
        this.l = il9.b(new k28(p28Var, this, 3, b));
    }
}
