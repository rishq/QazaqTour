package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dq7 extends lwx implements c4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dq7(Object obj, Continuation continuation, byte b) {
        super(5, continuation);
        this.h = b;
        this.m = obj;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.h;
        Object obj6 = this.m;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                dq7 dq7Var = new dq7((yq7) obj6, (Continuation) obj5, (byte) 0);
                dq7Var.i = zBooleanValue;
                dq7Var.k = (kbu) obj2;
                dq7Var.l = (gbu) obj3;
                dq7Var.j = zBooleanValue2;
                return dq7Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
                dq7 dq7Var2 = new dq7((dom) obj6, (Continuation) obj5, (byte) 1);
                dq7Var2.k = (b40) obj;
                dq7Var2.l = (qnd) obj2;
                dq7Var2.i = zBooleanValue3;
                dq7Var2.j = zBooleanValue4;
                return dq7Var2.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj4).booleanValue();
                dq7 dq7Var3 = new dq7((dfs) obj6, (Continuation) obj5, (byte) 2);
                dq7Var3.k = (Pair) obj;
                dq7Var3.i = zBooleanValue5;
                dq7Var3.l = (String) obj3;
                dq7Var3.j = zBooleanValue6;
                return dq7Var3.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0128  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        okm okmVar;
        wbv wbvVarB;
        byte b = this.h;
        int i = 0;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                boolean z = this.i;
                kbu kbuVar = (kbu) this.k;
                gbu gbuVar = (gbu) this.l;
                boolean z2 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z) {
                    return yau.a;
                }
                ((yq7) obj2).P.getClass();
                kbuVar.getClass();
                gbuVar.getClass();
                wra entries = vao.getEntries();
                ArrayList<vao> arrayList = new ArrayList();
                for (Object obj3 : entries) {
                    vao vaoVar = (vao) obj3;
                    if (vaoVar.getPreference() == null || gbuVar.a.contains(vaoVar.getPreference())) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (vao vaoVar2 : arrayList) {
                    arrayList2.add(new bbu(vaoVar2, kbuVar.a == vaoVar2.getPreference()));
                }
                tfg tfgVarC0 = isg.c0(arrayList2);
                wra entries2 = j0a.getEntries();
                ArrayList<j0a> arrayList3 = new ArrayList();
                for (Object obj4 : entries2) {
                    j0a j0aVar = (j0a) obj4;
                    if (j0aVar.getPreference() == null || gbuVar.b.contains(j0aVar.getPreference())) {
                        arrayList3.add(obj4);
                    }
                }
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                for (j0a j0aVar2 : arrayList3) {
                    arrayList4.add(new bbu(j0aVar2, kbuVar.b == j0aVar2.getPreference()));
                }
                tfg tfgVarC1 = isg.c0(arrayList4);
                wra entries3 = fux.getEntries();
                ArrayList<fux> arrayList5 = new ArrayList();
                for (Object obj5 : entries3) {
                    if (gbuVar.c.contains(((fux) obj5).getPreference())) {
                        arrayList5.add(obj5);
                    }
                }
                ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                for (fux fuxVar : arrayList5) {
                    arrayList6.add(new bbu(fuxVar, kbuVar.c.contains(fuxVar.getPreference())));
                }
                return new zau(new cbu(tfgVarC0, tfgVarC1, isg.c0(arrayList6), z2));
            case 1:
                b40 b40Var = (b40) this.k;
                qnd qndVar = (qnd) this.l;
                boolean z3 = this.i;
                boolean z4 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (b40Var == null) {
                    okmVar = null;
                } else {
                    if (!z4) {
                        b40Var = null;
                    }
                    if (b40Var != null) {
                        List<xwt> routes = b40Var.getRoutes();
                        if (routes.size() <= 1) {
                            okmVar = null;
                        } else {
                            String name = b40Var.getName();
                            if (name == null) {
                                name = "";
                            }
                            List<xwt> list = routes;
                            ArrayList arrayList7 = new ArrayList(jz4.q(10, list));
                            for (Object obj6 : list) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                xwt xwtVar = (xwt) obj6;
                                String name2 = xwtVar.getName();
                                if (name2 == null || StringsKt.T(name2)) {
                                    name2 = null;
                                }
                                v9i lineDisplayProperty = xwtVar.getLineDisplayProperty();
                                String color = lineDisplayProperty != null ? lineDisplayProperty.getColor() : null;
                                if (color != null) {
                                    wbv.Companion.getClass();
                                    wbvVarB = vbv.c(color);
                                    if (wbvVarB == null) {
                                        wbvVarB = vbv.b(wbv.Companion, i);
                                    }
                                } else {
                                    wbvVarB = vbv.b(wbv.Companion, i);
                                }
                                x9i lineGeoStats = xwtVar.getLineGeoStats();
                                arrayList7.add(new mkm(name2, wbvVarB, new nkm(lineGeoStats != null ? lineGeoStats.getDistanceTotal() : 0.0d, lineGeoStats != null ? lineGeoStats.getElevationGain() : 0L, lineGeoStats != null ? lineGeoStats.getElevationLoss() : 0L, lineGeoStats != null ? lineGeoStats.getElevationMin() : 0L, lineGeoStats != 0 ? lineGeoStats.getElevationMax() : 0L)));
                                i = i2;
                            }
                            okmVar = new okm(name, arrayList7);
                        }
                    } else {
                        okmVar = null;
                    }
                }
                return new aom(okmVar, qndVar, z3);
            default:
                Pair pair = (Pair) this.k;
                boolean z5 = this.i;
                String str = (String) this.l;
                boolean z6 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b40 b40Var2 = (b40) pair.b;
                t60 t60Var = (t60) pair.c;
                g0r g0rVar = ((dfs) obj2).e;
                boolean zE = g0rVar.e();
                boolean zA = g0rVar.a();
                str.getClass();
                return new ses(b40Var2, t60Var, z5, zE, zA, str, z6);
        }
    }
}
