package defpackage;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import com.userleap.internal.data.ReplayRequest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w5u implements n2o, gw6, sg30, nup, uh60, b260, c660, a350 {
    public final /* synthetic */ byte b;

    public /* synthetic */ w5u(byte b) {
        this.b = b;
    }

    public static double[] g(List list) {
        list.getClass();
        if (list.size() < 2) {
            return new double[list.size()];
        }
        double[] dArr = new double[list.size()];
        int size = list.size();
        for (int i = 1; i < size; i++) {
            int i2 = i - 1;
            dArr[i] = dArr[i2] + (((vie) list.get(i2)).b((vie) list.get(i)) / 0.001d);
        }
        return dArr;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        int i;
        switch (this.b) {
            case 20:
                ((y050) obj).n();
                return;
            case 21:
                jj50 jj50Var = (jj50) obj;
                synchronized (jj50Var) {
                    try {
                        if (!jj50Var.c.d()) {
                            ao50 ao50Var = jj50Var.c;
                            u250 u250Var = ao50Var.j;
                            c250 c250Var = ao50Var.h;
                            synchronized (u250Var) {
                                i = u250Var.b;
                            }
                            c250Var.V1(i);
                            return;
                        }
                        cq50 cq50Var = jj50Var.g;
                        zzr zzrVarA = cq50Var.b;
                        cy40 cy40Var = jj50Var.j;
                        if (cy40Var != null && cq50Var.q) {
                            zzrVarA = fq50.a(jj50Var.b, Collections.singletonList(cy40Var.m));
                        }
                        synchronized (jj50Var) {
                            cq50 cq50Var2 = jj50Var.g;
                            cq50Var2.b = zzrVarA;
                            cq50Var2.q = jj50Var.f.o;
                            cq50Var2.p = true;
                            try {
                                jj50Var.b4(cq50Var2.a);
                            } catch (RemoteException unused) {
                                zvz.W("Failed to refresh the banner ad.");
                            }
                            jj50Var.g.p = false;
                            break;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
            case 22:
                ((b450) obj).d();
                return;
            default:
                ((yf40) obj).p();
                return;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 14:
                pz60.c.get();
                Boolean bool = (Boolean) rz60.h.a();
                bool.getClass();
                return bool;
            case 15:
                pz60.c.get();
                Boolean bool2 = (Boolean) rz60.e.a();
                bool2.getClass();
                return bool2;
            case 16:
                pw60.c.get();
                Boolean bool3 = (Boolean) uw60.c.a();
                bool3.getClass();
                return bool3;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            default:
                ex60.c.get();
                Boolean bool4 = (Boolean) vx60.b.a();
                bool4.getClass();
                return bool4;
            case 18:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.V.a()).longValue());
            case 24:
                cw60.c.get();
                Long l = (Long) fw60.b0.a();
                l.getClass();
                return l;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.o.a()).longValue());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                return (String) fw60.G.a();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                cw60.c.get();
                Boolean bool5 = (Boolean) fw60.c.a();
                bool5.getClass();
                return bool5;
        }
    }

    @Override // defpackage.c660
    public /* synthetic */ void c(Object obj) {
        ((cz40) obj).q();
    }

    @Override // defpackage.n2o
    public long d(d7c d7cVar) {
        return -1L;
    }

    @Override // defpackage.sg30
    public ti30 e(ReplayRequest replayRequest) {
        return new gk30(replayRequest, new ej30(8));
    }

    public void f(zg1 zg1Var, zg1 zg1Var2) {
        HashSet hashSet = new HashSet();
        Iterator it = zg1Var.iterator();
        while (it.hasNext()) {
            hashSet.add(((hg1) it.next()).e());
        }
        Iterator it2 = zg1Var2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(((hg1) it2.next()).e());
        }
    }

    @Override // defpackage.n2o
    public vav h() {
        return new yw2(-9223372036854775807L);
    }

    public vcw i(euw euwVar, t210 t210Var) {
        t210Var.getClass();
        return j(euwVar, t210Var, false, 0, true);
    }

    public vcw j(euw euwVar, t210 t210Var, boolean z, int i, boolean z2) {
        t210 t210VarI;
        ch1 ch1VarA;
        sc20 sc20Var = sc20.INVARIANT;
        b89 b89Var = (b89) euwVar.d;
        c410 c410VarL = l(new d410(b89Var.s0(), sc20Var), euwVar, null, i);
        vmh vmhVarB = c410VarL.b();
        vmhVarB.getClass();
        vcw vcwVarD = f6j.D(vmhVarB);
        if (hzg.D(vcwVarD)) {
            return vcwVarD;
        }
        c410VarL.a();
        f(vcwVarD.getAnnotations(), dh1.a(t210Var));
        if (!hzg.D(vcwVarD)) {
            if (hzg.D(vcwVarD)) {
                t210VarI = vcwVarD.a0();
            } else {
                t210 t210VarA0 = vcwVarD.a0();
                z930 z930Var = t210.c;
                t210VarA0.getClass();
                if (t210Var.isEmpty() && t210VarA0.isEmpty()) {
                    t210VarI = t210Var;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection collectionValues = ((ConcurrentHashMap) z930Var.c).values();
                    collectionValues.getClass();
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        ch1 ch1Var = (ch1) t210Var.b.get(iIntValue);
                        ch1 ch1Var2 = (ch1) t210VarA0.b.get(iIntValue);
                        if (ch1Var == null) {
                            ch1VarA = ch1Var2 != null ? ch1Var2.a(ch1Var) : null;
                        } else {
                            ch1VarA = ch1Var.a(ch1Var2);
                        }
                        if (ch1VarA != null) {
                            arrayList.add(ch1VarA);
                        }
                    }
                    t210VarI = z930.i(arrayList);
                }
            }
            vcwVarD = f6j.X(vcwVarD, null, t210VarI, 1);
        }
        vcw vcwVarJ = t410.j(vcwVarD, z);
        if (!z2) {
            return vcwVarJ;
        }
        c6 c6Var = b89Var.j;
        c6Var.getClass();
        return isg.h0(vcwVarJ, isg.a0(juk.b, t210Var, c6Var, (List) euwVar.e, z));
    }

    public c410 l(c410 c410Var, euw euwVar, t310 t310Var, int i) {
        sc20 sc20VarS;
        sc20 sc20Var;
        sc20 sc20Var2;
        b89 b89Var = (b89) euwVar.d;
        if (i > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + b89Var.getName());
        }
        if (c410Var.c()) {
            t310Var.getClass();
            return t410.k(t310Var);
        }
        vmh vmhVarB = c410Var.b();
        vmhVarB.getClass();
        y210 y210VarC0 = vmhVarB.c0();
        y210VarC0.getClass();
        do4 do4VarC = y210VarC0.C();
        c410 c410Var2 = do4VarC instanceof t310 ? (c410) ((Map) euwVar.f).get(do4VarC) : null;
        if (c410Var2 != null) {
            if (c410Var2.c()) {
                t310Var.getClass();
                return t410.k(t310Var);
            }
            od10 od10VarG0 = c410Var2.b().g0();
            sc20 sc20VarA = c410Var2.a();
            sc20VarA.getClass();
            sc20 sc20VarA2 = c410Var.a();
            sc20VarA2.getClass();
            if (sc20VarA2 != sc20VarA && sc20VarA2 != (sc20Var2 = sc20.INVARIANT) && sc20VarA == sc20Var2) {
                sc20VarA = sc20VarA2;
            }
            if (t310Var == null || (sc20VarS = t310Var.s()) == null) {
                sc20VarS = sc20.INVARIANT;
            }
            if (sc20VarS != sc20VarA && sc20VarS != (sc20Var = sc20.INVARIANT) && sc20VarA == sc20Var) {
                sc20VarA = sc20Var;
            }
            f(vmhVarB.getAnnotations(), od10VarG0.getAnnotations());
            vcw vcwVarJ = t410.j(f6j.D(od10VarG0), vmhVarB.d0());
            t210 t210VarA0 = vmhVarB.a0();
            if (!hzg.D(vcwVarJ)) {
                if (hzg.D(vcwVarJ)) {
                    t210VarA0 = vcwVarJ.a0();
                } else {
                    t210 t210VarA1 = vcwVarJ.a0();
                    t210VarA0.getClass();
                    z930 z930Var = t210.c;
                    t210VarA1.getClass();
                    if (!t210VarA0.isEmpty() || !t210VarA1.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        Collection collectionValues = ((ConcurrentHashMap) z930Var.c).values();
                        collectionValues.getClass();
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            ch1 ch1Var = (ch1) t210VarA0.b.get(iIntValue);
                            ch1 ch1Var2 = (ch1) t210VarA1.b.get(iIntValue);
                            ch1 ch1VarA = ch1Var == null ? ch1Var2 != null ? ch1Var2.a(ch1Var) : null : ch1Var.a(ch1Var2);
                            if (ch1VarA != null) {
                                arrayList.add(ch1VarA);
                            }
                        }
                        t210VarA0 = z930.i(arrayList);
                    }
                }
                vcwVarJ = f6j.X(vcwVarJ, null, t210VarA0, 1);
            }
            return new d410(vcwVarJ, sc20VarA);
        }
        vcw vcwVarD = f6j.D(c410Var.b().g0());
        if (!hzg.D(vcwVarD) && t410.c(vcwVarD, hbw.x, null)) {
            y210 y210VarC1 = vcwVarD.c0();
            do4 do4VarC2 = y210VarC1.C();
            y210VarC1.getParameters().size();
            vcwVarD.R().size();
            if (!(do4VarC2 instanceof t310)) {
                int i2 = 0;
                if (!(do4VarC2 instanceof b89)) {
                    vcw vcwVarM = m(vcwVarD, euwVar, i);
                    m410.d(vcwVarM);
                    for (Object obj : vcwVarM.R()) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            iz4.p();
                            throw null;
                        }
                        c410 c410Var3 = (c410) obj;
                        if (!c410Var3.c()) {
                            vmh vmhVarB2 = c410Var3.b();
                            vmhVarB2.getClass();
                            if (!t410.c(vmhVarB2, hbw.w, null)) {
                            }
                        }
                        i2 = i3;
                    }
                    return new d410(vcwVarM, c410Var.a());
                }
                b89 b89Var2 = (b89) do4VarC2;
                if (euwVar.r(b89Var2)) {
                    sc20 sc20Var3 = sc20.INVARIANT;
                    mua muaVar = mua.RECURSIVE_TYPE_ALIAS;
                    String str = b89Var2.getName().b;
                    str.getClass();
                    return new d410(oua.c(muaVar, str), sc20Var3);
                }
                List listR = vcwVarD.R();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listR));
                for (Object obj2 : listR) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    arrayList2.add(l((c410) obj2, euwVar, (t310) y210VarC1.getParameters().get(i2), i + 1));
                    i2 = i4;
                }
                List parameters = b89Var2.j.getParameters();
                ArrayList arrayList3 = new ArrayList(jz4.q(10, parameters));
                Iterator it2 = parameters.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((t310) it2.next()).q0());
                }
                vcw vcwVarJ2 = j(new euw((Object) euwVar, (Object) b89Var2, (Object) arrayList2, (Object) sjk.l(CollectionsKt.U0(arrayList3, arrayList2)), (byte) 16), vcwVarD.a0(), vcwVarD.d0(), i + 1, false);
                vcw vcwVarM2 = m(vcwVarD, euwVar, i);
                mwr.K(vcwVarJ2);
                return new d410(isg.h0(vcwVarJ2, vcwVarM2), c410Var.a());
            }
        }
        return c410Var;
    }

    public vcw m(vcw vcwVar, euw euwVar, int i) {
        y210 y210VarC0 = vcwVar.c0();
        List listR = vcwVar.R();
        ArrayList arrayList = new ArrayList(jz4.q(10, listR));
        int i2 = 0;
        for (Object obj : listR) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            c410 c410Var = (c410) obj;
            c410 c410VarL = l(c410Var, euwVar, (t310) y210VarC0.getParameters().get(i2), i + 1);
            if (!c410VarL.c()) {
                c410VarL = new d410(t410.i(c410VarL.b(), c410Var.b().d0()), c410VarL.a());
            }
            arrayList.add(c410VarL);
            i2 = i3;
        }
        return f6j.X(vcwVar, arrayList, null, 2);
    }

    @Override // defpackage.nup
    public /* bridge */ /* synthetic */ Object v(ict ictVar) {
        return null;
    }

    @Override // defpackage.n2o
    public void k(long j) {
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
    }
}
