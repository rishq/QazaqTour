package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class enm {
    public final gpv a;
    public final yza b;
    public final dc8 c;
    public final ofy d;
    public final ykg e;
    public final vwh f;

    public enm(gpv gpvVar, yza yzaVar, dc8 dc8Var, ofy ofyVar, ykg ykgVar, vwh vwhVar) {
        gpvVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = gpvVar;
        this.b = yzaVar;
        this.c = dc8Var;
        this.d = ofyVar;
        this.e = ykgVar;
        this.f = vwhVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object a(long j, b1l b1lVar, yk6 yk6Var) {
        cnm cnmVar;
        long j2;
        Object objA;
        b1l b1lVar2;
        wmm wmmVar;
        tmm tmmVar;
        enm enmVar = this;
        if (yk6Var instanceof cnm) {
            cnmVar = (cnm) yk6Var;
            int i = cnmVar.l;
            if ((i & Level.ALL_INT) != 0) {
                cnmVar.l = i - Level.ALL_INT;
            } else {
                cnmVar = new cnm(enmVar, yk6Var);
            }
        } else {
            cnmVar = new cnm(enmVar, yk6Var);
        }
        cnm cnmVar2 = cnmVar;
        Object obj = cnmVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cnmVar2.l;
        Object obj2 = null;
        ykg ykgVar = enmVar.e;
        Continuation continuation = null;
        int i3 = 1;
        if (i2 == 0) {
            hzg.W(obj);
            if (j == 0 || b1lVar.d == a1l.Track) {
                return ykgVar.b(b1lVar);
            }
            ii1 ii1Var = new ii1(enmVar, j, continuation, (byte) 20);
            qb6 qb6Var = new qb6(b1lVar, this, j, null);
            enmVar = this;
            j2 = j;
            cnmVar2.i = b1lVar;
            cnmVar2.h = j2;
            cnmVar2.l = 1;
            objA = enmVar.b.a(ii1Var, qb6Var, cnmVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            b1lVar2 = b1lVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = cnmVar2.h;
            b1lVar2 = cnmVar2.i;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Object obj3 = objA;
        if (gct.b(obj3) != null) {
            tfj.h(enmVar.d.a(), "NavigatorSectionsRepositoryImpl", d6e.i(j2, "Failed to get climbs for map "), null, null, null, 28);
            obj3 = null;
        }
        List list = (List) obj3;
        if (list == null) {
            dc8 dc8Var = enmVar.c;
            List list2 = (List) khg.x0(dc8Var.a, true, false, new ub8(j2, dc8Var));
            list2.getClass();
            b1lVar2.getClass();
            List list3 = list2;
            ArrayList arrayList = new ArrayList(jz4.q(10, list3));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                hqa hqaVar = (hqa) it.next();
                double dN = b1lVar2.n();
                double d = hqaVar.h;
                double d2 = hqaVar.i;
                double d3 = d * dN;
                double d4 = dN * d2;
                String str = hqaVar.b;
                str.getClass();
                int i4 = b7m.c[hqaVar.d.ordinal()];
                Object obj4 = obj2;
                if (i4 == i3) {
                    wmmVar = wmm.Ascent;
                } else {
                    if (i4 != 2) {
                        k530.a();
                        return obj4;
                    }
                    wmmVar = wmm.Descent;
                }
                wmm wmmVar2 = wmmVar;
                int i5 = b7m.d[hqaVar.e.ordinal()];
                if (i5 == i3) {
                    tmmVar = tmm.Moderate;
                } else if (i5 == 2) {
                    tmmVar = tmm.Steep;
                } else {
                    if (i5 != 3) {
                        k530.a();
                        return obj4;
                    }
                    tmmVar = tmm.VerySteep;
                }
                arrayList.add(new xmm(str, tmmVar, hqaVar.f, hqaVar.g, new umm((float) hqaVar.h, d3, b1l.k(b1lVar2, ta20.V(d3, b1lVar2))), new umm((float) d2, d4, b1l.k(b1lVar2, ta20.V(d4, b1lVar2))), wmmVar2));
                it = it;
                obj2 = obj4;
                i3 = 1;
            }
            boolean zIsEmpty = arrayList.isEmpty();
            list = arrayList;
            if (zIsEmpty) {
                list = null;
            }
            if (list == null) {
                return ykgVar.b(b1lVar2);
            }
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(b40 b40Var, yk6 yk6Var) {
        dnm dnmVar;
        b1l b1lVar;
        ArrayList arrayList;
        if (yk6Var instanceof dnm) {
            dnmVar = (dnm) yk6Var;
            int i = dnmVar.m;
            if ((i & Level.ALL_INT) != 0) {
                dnmVar.m = i - Level.ALL_INT;
            } else {
                dnmVar = new dnm(this, yk6Var);
            }
        } else {
            dnmVar = new dnm(this, yk6Var);
        }
        Object objC = dnmVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = dnmVar.m;
        if (i2 == 0) {
            hzg.W(objC);
            dnmVar.h = b40Var;
            dnmVar.m = 1;
            objC = this.f.C(b40Var, dnmVar);
            if (objC != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            b40Var = dnmVar.h;
            hzg.W(objC);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = dnmVar.j;
            b1lVar = dnmVar.i;
            hzg.W(objC);
        }
        this.getClass();
        arrayList = new ArrayList();
        for (Object obj : (List) objC) {
            if (((xmm) obj).g == wmm.Ascent) {
                arrayList.add(obj);
            }
        }
        return new quq(b1lVar, new ymm(CollectionsKt.B0(arrayList, new lff((byte) 28))));
        b1l b1lVar2 = (b1l) objC;
        long remoteId = b40Var.getRemoteId();
        dnmVar.h = null;
        dnmVar.i = b1lVar2;
        dnmVar.j = this;
        dnmVar.m = 2;
        Object objA = a(remoteId, b1lVar2, dnmVar);
        if (objA != vo6Var) {
            objC = objA;
            b1lVar = b1lVar2;
            this.getClass();
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                if (((xmm) obj).g == wmm.Ascent) {
                    arrayList.add(obj);
                }
            }
            return new quq(b1lVar, new ymm(CollectionsKt.B0(arrayList, new lff((byte) 28))));
        }
        return vo6Var;
    }
}
