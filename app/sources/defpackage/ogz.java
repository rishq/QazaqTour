package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ogz implements ki00, hi00 {
    public final lgz a;
    public final kgz b;
    public final tfj c;

    public ogz(lgz lgzVar, kgz kgzVar, tfj tfjVar) {
        lgzVar.getClass();
        kgzVar.getClass();
        tfjVar.getClass();
        this.a = lgzVar;
        this.b = kgzVar;
        this.c = tfjVar;
    }

    @Override // defpackage.ki00
    public final Object a(b80 b80Var, oi00 oi00Var) {
        Object fctVar;
        jc00 jc00Var = (jc00) b80Var;
        Long canonicalId = jc00Var.a.getCanonicalId();
        if (canonicalId == null) {
            k530.f("TrailAttributes Component Writer - Trail Canonical Id MUST NOT be null.");
            return null;
        }
        long jLongValue = canonicalId.longValue();
        ec00.c attributes = jc00Var.a.getAttributes();
        if (attributes != null) {
            tfj tfjVar = this.c;
            tfjVar.getClass();
            try {
                ect ectVar = gct.c;
                List activities = attributes.getActivities();
                if (activities == null) {
                    throw new IllegalStateException("trail page Attributes activities is a required field");
                }
                ArrayList arrayListE = lc00.e(activities, tfjVar);
                List features = attributes.getFeatures();
                Iterable iterableE = features != null ? lc00.e(features, tfjVar) : y9a.b;
                List obstacles = attributes.getObstacles();
                Iterable iterableE2 = obstacles != null ? lc00.e(obstacles, tfjVar) : y9a.b;
                List conditionOptions = attributes.getConditionOptions();
                fctVar = new mgz(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(arrayListE, iterableE), iterableE2), conditionOptions != null ? lc00.e(conditionOptions, tfjVar) : y9a.b));
                mgz mgzVar = (mgz) (fctVar instanceof fct ? null : fctVar);
                if (mgzVar != null) {
                    lgz lgzVar = this.a;
                    lgzVar.checkTrailAttributesExist(mgzVar);
                    lgzVar.insertAttributesForTrailCanonicalId(jLongValue, mgzVar);
                }
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
        }
        return Unit.a;
    }

    @Override // defpackage.hi00
    public final Object b(long j, Continuation continuation) {
        ArrayList arrayListA = this.b.a(j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            if (((ggz) obj).getAttributeType() == ggz.b.Activity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((z60) k6i.b((ggz) it.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayListA) {
            if (((ggz) obj2).getAttributeType() == ggz.b.Feature) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add((b70) k6i.b((ggz) it2.next()));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayListA) {
            if (((ggz) obj3).getAttributeType() == ggz.b.Obstacle) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            arrayList6.add((c70) k6i.b((ggz) it3.next()));
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : arrayListA) {
            if (((ggz) obj4).getAttributeType() == ggz.b.RatingReason) {
                arrayList7.add(obj4);
            }
        }
        ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList7));
        Iterator it4 = arrayList7.iterator();
        while (it4.hasNext()) {
            arrayList8.add((d70) k6i.b((ggz) it4.next()));
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj5 : arrayListA) {
            if (((ggz) obj5).getAttributeType() == ggz.b.TrailInfo) {
                arrayList9.add(obj5);
            }
        }
        ArrayList arrayList10 = new ArrayList(jz4.q(10, arrayList9));
        Iterator it5 = arrayList9.iterator();
        while (it5.hasNext()) {
            arrayList10.add((e70) k6i.b((ggz) it5.next()));
        }
        ArrayList arrayList11 = new ArrayList();
        for (Object obj6 : arrayListA) {
            if (((ggz) obj6).getAttributeType() == ggz.b.ConditionOption) {
                arrayList11.add(obj6);
            }
        }
        ArrayList arrayList12 = new ArrayList(jz4.q(10, arrayList11));
        Iterator it6 = arrayList11.iterator();
        while (it6.hasNext()) {
            arrayList12.add((a70) k6i.b((ggz) it6.next()));
        }
        return new ngz(new a80(arrayList2, arrayList4, arrayList6, arrayList8, arrayList10, arrayList12));
    }

    @Override // defpackage.ki00
    public final String getName() {
        return "TrailAttributesTrailComponent";
    }
}
