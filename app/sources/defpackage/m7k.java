package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m7k {
    public static final d0r c = new d0r("MapOverlayStackDatastoreRepository.Order");
    public static final d0r d = new d0r("MapOverlayStackDatastoreRepository.Opacities");
    public final k98 a;
    public final ofy b;

    public m7k(k98 k98Var, ofy ofyVar) {
        k98Var.getClass();
        ofyVar.getClass();
        this.a = k98Var;
        this.b = ofyVar;
    }

    public static j7k c(ghl ghlVar) {
        Double dF;
        String str = (String) ghlVar.c(c);
        List listSplit$default = str != null ? StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null) : null;
        if (listSplit$default == null) {
            listSplit$default = y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String str2 = (String) ghlVar.c(d);
        List listSplit$default2 = str2 != null ? StringsKt__StringsKt.split$default(str2, new String[]{","}, false, 0, 6, null) : null;
        if (listSplit$default2 == null) {
            listSplit$default2 = y9a.b;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listSplit$default2.iterator();
        while (it.hasNext()) {
            List listSplit$default3 = StringsKt__StringsKt.split$default((String) it.next(), new String[]{"="}, false, 0, 6, null);
            Pair pair = (listSplit$default3.size() == 2 && (dF = b.f((String) listSplit$default3.get(1))) != null) ? new Pair(listSplit$default3.get(0), Double.valueOf(dF.doubleValue())) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return new j7k(arrayList, sjk.l(arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) throws Throwable {
        k7k k7kVar;
        Object fctVar;
        m7k m7kVar;
        if (yk6Var instanceof k7k) {
            k7kVar = (k7k) yk6Var;
            int i = k7kVar.k;
            if ((i & Level.ALL_INT) != 0) {
                k7kVar.k = i - Level.ALL_INT;
            } else {
                k7kVar = new k7k(this, yk6Var);
            }
        } else {
            k7kVar = new k7k(this, yk6Var);
        }
        Object objM = k7kVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k7kVar.k;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ect ectVar = gct.c;
                ycd data = this.a.getData();
                k7kVar.h = this;
                k7kVar.k = 1;
                objM = cn3.M(data, k7kVar);
                if (objM == vo6Var) {
                    return vo6Var;
                }
                m7kVar = this;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m7kVar = k7kVar.h;
                hzg.W(objM);
            }
            m7kVar.getClass();
            fctVar = c((ghl) objM);
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null && (thB instanceof CancellationException)) {
            throw thB;
        }
        Throwable thB2 = gct.b(fctVar);
        if (thB2 != null) {
            tfj.k(this.b.a(), "MapOverlayStackDatastoreRepository", "Error reading overlay stack from DataStore", thB2, null, null, 24);
        }
        y9a y9aVar = y9a.b;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        return fctVar instanceof fct ? new j7k(y9aVar, aaaVar) : fctVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(j7k j7kVar, yk6 yk6Var) throws Throwable {
        l7k l7kVar;
        Object fctVar;
        if (yk6Var instanceof l7k) {
            l7kVar = (l7k) yk6Var;
            int i = l7kVar.j;
            if ((i & Level.ALL_INT) != 0) {
                l7kVar.j = i - Level.ALL_INT;
            } else {
                l7kVar = new l7k(this, yk6Var);
            }
        } else {
            l7kVar = new l7k(this, yk6Var);
        }
        Object objX = l7kVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l7kVar.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objX);
                ect ectVar = gct.c;
                k98 k98Var = this.a;
                snc sncVar = new snc((Object) this, (Object) j7kVar, continuation, (byte) 25);
                l7kVar.j = 1;
                objX = jq6.x(k98Var, sncVar, l7kVar);
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objX);
            }
            fctVar = (ghl) objX;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null && (thB instanceof CancellationException)) {
            throw thB;
        }
        Throwable thB2 = gct.b(fctVar);
        if (thB2 != null) {
            tfj.k(this.b.a(), "MapOverlayStackDatastoreRepository", "Error writing overlay stack to DataStore", thB2, null, null, 24);
        }
        return Unit.a;
    }
}
