package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dp8 implements xej, nmg {
    public final skd a;
    public final List b;
    public final Function0 c;
    public final zk60 d;

    public dp8(skd skdVar, List list, eco ecoVar, zk60 zk60Var) {
        list.getClass();
        ecoVar.getClass();
        zk60Var.getClass();
        this.a = skdVar;
        this.b = list;
        this.c = ecoVar;
        this.d = zk60Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nmg
    public final qao a(List list) {
        wax waxVar;
        Object[] objArr;
        qao qaoVar = qao.b;
        list.getClass();
        if (!((Boolean) this.c.invoke()).booleanValue()) {
            return qaoVar;
        }
        List list2 = list;
        ArrayList<rcj> arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (true) {
            objArr = 0;
            if (!it.hasNext()) {
                break;
            }
            t0s t0sVar = (t0s) it.next();
            t0sVar.getClass();
            boolean zIsValid = t0sVar.a().isValid();
            String strD = zIsValid ? t0sVar.a().d() : null;
            String strF = zIsValid ? t0sVar.a().f() : null;
            Long lB = t0sVar.b();
            yvv yvvVarI = t0sVar.i();
            Integer numValueOf = yvvVarI != null ? Integer.valueOf(yvvVarI.ordinal()) : null;
            String strG = t0sVar.G();
            Object body = t0sVar.getBody();
            String string = body != null ? body.toString() : null;
            Map attributes = t0sVar.getAttributes();
            ArrayList arrayList2 = new ArrayList(attributes.size());
            for (Map.Entry entry : attributes.entrySet()) {
                arrayList2.add(new ka2((String) entry.getKey(), entry.getValue().toString()));
            }
            arrayList.add(new rcj(lB, numValueOf, strG, string, arrayList2, strD, strF));
        }
        skd skdVar = this.a;
        byte b = 0;
        try {
            for (rcj rcjVar : arrayList) {
                List list3 = rcjVar.e;
                String strA = list3 != null ? v6a.a("emb.private.send_mode", list3) : null;
                ajv.Companion.getClass();
                ajv ajvVarA = ziv.a(strA);
                if (ajvVarA != ajv.DEFAULT) {
                    ((ConcurrentLinkedQueue) skdVar.c).add(new efj(rcjVar, ajvVarA == ajv.DEFER));
                } else {
                    ((ConcurrentLinkedQueue) skdVar.b).add(rcjVar);
                }
            }
            u0v u0vVar = (u0v) skdVar.d;
            if (u0vVar != null) {
                u0vVar.invoke();
            }
            waxVar = wax.SUCCESS;
        } catch (Throwable unused) {
            waxVar = wax.FAILURE;
        }
        if (waxVar == wax.SUCCESS) {
            List list4 = this.b;
            if (!list4.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list2) {
                    if (!((t0s) obj).getAttributes().containsKey("emb.private")) {
                        arrayList3.add(obj);
                    }
                }
                this.d.e(list4, new cp8(arrayList3, objArr == true ? 1 : 0, b));
            }
        }
        int i = bp8.a[waxVar.ordinal()];
        if (i == 1) {
            return qaoVar;
        }
        if (i == 2) {
            return qao.a;
        }
        k530.a();
        return null;
    }
}
