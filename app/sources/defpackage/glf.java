package defpackage;

import androidx.health.platform.client.proto.d;
import androidx.health.platform.client.proto.e;
import androidx.health.platform.client.proto.f;
import androidx.health.platform.client.proto.j;
import androidx.health.platform.client.proto.l;
import androidx.health.platform.client.proto.p;
import androidx.health.platform.client.request.UpsertDataRequest;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class glf implements dlf, xvp {
    public final xnv b;
    public final List c;

    public glf(xnv xnvVar) {
        Map map = ulf.a;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            oz4.w(arrayList, iz4.j("android.permission.health.WRITE_" + ((String) entry.getValue()), "android.permission.health.READ_" + ((String) entry.getValue())));
        }
        this.b = xnvVar;
        this.c = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xvp
    public final Object a(Continuation continuation) throws Throwable {
        elf elfVar;
        if (continuation instanceof elf) {
            elfVar = (elf) continuation;
            int i = elfVar.k;
            if ((i & Level.ALL_INT) != 0) {
                elfVar.k = i - Level.ALL_INT;
            } else {
                elfVar = new elf(this, (yk6) continuation);
            }
        } else {
            elfVar = new elf(this, (yk6) continuation);
        }
        Object objX = elfVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = elfVar.k;
        if (i2 == 0) {
            hzg.W(objX);
            List<String> list = this.c;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            for (String str : list) {
                dxp dxpVarQ = p.q();
                dxpVarQ.c();
                ((p) dxpVarQ.c).s(str);
                arrayList.add((p) dxpVarQ.b());
            }
            Set setQ0 = CollectionsKt.Q0(arrayList);
            setQ0.getClass();
            int iMin = Math.min(1, 5);
            xnv xnvVar = this.b;
            ouv ouvVarA = xnvVar.a(iMin, new qoi(xnvVar, setQ0, (byte) 24));
            elfVar.h = this;
            elfVar.k = 1;
            objX = eg4.x(ouvVarA, elfVar);
            if (objX == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = elfVar.h;
            hzg.W(objX);
        }
        Iterable iterable = (Iterable) objX;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(((p) it.next()).p());
        }
        Set setQ1 = CollectionsKt.Q0(arrayList2);
        wgj.B("HealthConnectClient", "Granted " + setQ1.size() + " out of " + this.c.size() + " permissions.");
        return setQ1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.dlf
    public final Object b(List list, yk6 yk6Var) throws Throwable {
        flf flfVar;
        l lVarB;
        j jVar;
        if (yk6Var instanceof flf) {
            flfVar = (flf) yk6Var;
            int i = flfVar.k;
            if ((i & Level.ALL_INT) != 0) {
                flfVar.k = i - Level.ALL_INT;
            } else {
                flfVar = new flf(this, yk6Var);
            }
        } else {
            flfVar = new flf(this, yk6Var);
        }
        Object objX = flfVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = flfVar.k;
        if (i2 == 0) {
            hzg.W(objX);
            List<r6s> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (r6s r6sVar : list2) {
                r6sVar.getClass();
                if (r6sVar instanceof s0b) {
                    k88 k88VarA = swi.A((xyg) r6sVar);
                    f fVarJ = swi.J("ActivitySession");
                    k88VarA.c();
                    ((e) k88VarA.c).s(fVarJ);
                    s0b s0bVar = (s0b) r6sVar;
                    List list3 = s0bVar.h;
                    List list4 = s0bVar.g;
                    r88 r88VarQ = j.q();
                    r88VarQ.c();
                    ((j) r88VarQ.c).r();
                    k88VarA.d("hasRoute", (j) r88VarQ.b());
                    int i3 = s0bVar.e;
                    LinkedHashMap linkedHashMap = s0b.j;
                    linkedHashMap.getClass();
                    String str = (String) linkedHashMap.get(Integer.valueOf(i3));
                    if (str != null) {
                        r88 r88VarQ2 = j.q();
                        r88VarQ2.c();
                        ((j) r88VarQ2.c).t(str);
                        jVar = (j) r88VarQ2.b();
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        r88 r88VarQ3 = j.q();
                        r88VarQ3.c();
                        ((j) r88VarQ3.c).t("workout");
                        jVar = (j) r88VarQ3.b();
                    }
                    k88VarA.d("activityType", jVar);
                    if (!list4.isEmpty()) {
                        l88 l88VarR = d.r();
                        List list5 = list4;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
                        Iterator it = list5.iterator();
                        if (it.hasNext()) {
                            throw u.e(it);
                        }
                        l88VarR.c();
                        ((d) l88VarR.c).p(arrayList2);
                        d dVar = (d) l88VarR.b();
                        k88VarA.c();
                        ((e) k88VarA.c).p().put("segments", dVar);
                    }
                    if (!list3.isEmpty()) {
                        l88 l88VarR2 = d.r();
                        List list6 = list3;
                        ArrayList arrayList3 = new ArrayList(jz4.q(10, list6));
                        Iterator it2 = list6.iterator();
                        if (it2.hasNext()) {
                            throw u.e(it2);
                        }
                        l88VarR2.c();
                        ((d) l88VarR2.c).p(arrayList3);
                        d dVar2 = (d) l88VarR2.b();
                        k88VarA.c();
                        ((e) k88VarA.c).p().put("laps", dVar2);
                    }
                    lVarB = k88VarA.b();
                } else if (r6sVar instanceof zj9) {
                    k88 k88VarA2 = swi.A((xyg) r6sVar);
                    f fVarJ2 = swi.J("Distance");
                    k88VarA2.c();
                    ((e) k88VarA2.c).s(fVarJ2);
                    double dA = ((zj9) r6sVar).e.a();
                    r88 r88VarQ4 = j.q();
                    r88VarQ4.c();
                    ((j) r88VarQ4.c).s(dA);
                    k88VarA2.d("distance", (j) r88VarQ4.b());
                    lVarB = k88VarA2.b();
                } else {
                    if (!(r6sVar instanceof l0a)) {
                        k530.m("Unsupported yet!");
                        return null;
                    }
                    k88 k88VarA3 = swi.A((xyg) r6sVar);
                    f fVarJ3 = swi.J("ElevationGained");
                    k88VarA3.c();
                    ((e) k88VarA3.c).s(fVarJ3);
                    double dA2 = ((l0a) r6sVar).e.a();
                    r88 r88VarQ5 = j.q();
                    r88VarQ5.c();
                    ((j) r88VarQ5.c).s(dA2);
                    k88VarA3.d("elevation", (j) r88VarQ5.b());
                    lVarB = k88VarA3.b();
                }
                arrayList.add((e) lVarB);
            }
            xnv xnvVar = this.b;
            ouv ouvVarA = xnvVar.a(1, new qoi(xnvVar, new UpsertDataRequest(arrayList), (byte) 25));
            flfVar.h = list;
            flfVar.k = 1;
            objX = eg4.x(ouvVarA, flfVar);
            if (objX == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = flfVar.h;
            hzg.W(objX);
        }
        wgj.B("HealthConnectClient", list.size() + " records inserted.");
        ((List) objX).getClass();
        return new xng();
    }

    @Override // defpackage.dlf
    public final xvp c() {
        return this;
    }
}
