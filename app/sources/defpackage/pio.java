package defpackage;

import com.mapbox.geojson.Feature;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pio extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public /* synthetic */ List i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pio(List list, Continuation continuation) {
        super(2, continuation);
        this.i = list;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                pio pioVar = new pio(2, continuation);
                pioVar.i = ((kqo) obj).a;
                return pioVar;
            default:
                return new pio(this.i, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                kqo kqoVar = (kqo) obj;
                List list = kqoVar.a;
                return ((pio) create(kqoVar, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((pio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        rho qhoVar;
        qlo qloVarD0;
        cqo cqoVar;
        c0f n3fVar;
        switch (this.h) {
            case 0:
                List<gqo> list = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (gqo gqoVar : list) {
                    gqoVar.getClass();
                    List list2 = gqoVar.a;
                    fqo fqoVar = gqoVar.b;
                    zpo zpoVar = (zpo) CollectionsKt.firstOrNull(list2);
                    if (zpoVar == null) {
                        qhoVar = null;
                    } else if (zpoVar instanceof upo) {
                        upo upoVar = (upo) zpoVar;
                        qlo qloVarD1 = egj.d0(fqoVar);
                        if (qloVarD1 != null) {
                            List<r3f> list3 = upoVar.b;
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                            for (r3f r3fVar : list3) {
                                arrayList2.add(new d05(r3fVar.b, r3fVar.a));
                            }
                            List list4 = upoVar.c;
                            if (list4 != null) {
                                n3fVar = new m3f(list4);
                            } else {
                                cqo cqoVar2 = upoVar.d;
                                if (cqoVar2 == null || (cqoVar = upoVar.e) == null) {
                                    k530.f("Invalid legend");
                                    return null;
                                }
                                n3fVar = new n3f(egj.e0(cqoVar2), egj.e0(cqoVar));
                            }
                            qhoVar = new pho(qloVarD1, arrayList2, n3fVar, 1426063359);
                        } else {
                            qhoVar = null;
                        }
                    } else {
                        if (!(zpoVar instanceof ypo)) {
                            k530.a();
                            return null;
                        }
                        ypo ypoVar = (ypo) zpoVar;
                        if (fqoVar == null || (qloVarD0 = egj.d0(fqoVar)) == null) {
                            qhoVar = null;
                        } else {
                            List<jqo> list5 = ypoVar.b;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list5));
                            for (jqo jqoVar : list5) {
                                arrayList3.add(new gc20(jqoVar.a, jqoVar.b));
                            }
                            qhoVar = new qho(qloVarD0, arrayList3);
                        }
                    }
                    if (qhoVar != null) {
                        arrayList.add(qhoVar);
                    }
                }
                return arrayList;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List<Feature> list6 = this.i;
                ArrayList arrayList4 = new ArrayList();
                for (Feature feature : list6) {
                    p9d p9dVar = p9d.Id;
                    if (!feature.hasProperty(p9dVar.getKey())) {
                        feature = null;
                    }
                    String stringProperty = feature != null ? feature.getStringProperty(p9dVar.getKey()) : null;
                    if (stringProperty != null) {
                        arrayList4.add(stringProperty);
                    }
                }
                return CollectionsKt.Q0(arrayList4);
        }
    }

    public /* synthetic */ pio(int i, Continuation continuation) {
        super(i, continuation);
    }
}
