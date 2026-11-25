package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zte implements xte {
    public final nxe a;

    public zte(nxe nxeVar) {
        nxeVar.getClass();
        this.a = nxeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(List list, List list2, yk6 yk6Var) {
        yte yteVar;
        if (yk6Var instanceof yte) {
            yteVar = (yte) yk6Var;
            int i = yteVar.l;
            if ((i & Level.ALL_INT) != 0) {
                yteVar.l = i - Level.ALL_INT;
            } else {
                yteVar = new yte(this, yk6Var);
            }
        } else {
            yteVar = new yte(this, yk6Var);
        }
        Object objA0 = yteVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yteVar.l;
        if (i2 == 0) {
            hzg.W(objA0);
            yteVar.h = list;
            yteVar.i = list2;
            yteVar.l = 1;
            objA0 = ((ta2) this.a).a0(ggz.b.Obstacle);
            if (objA0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = yteVar.i;
            list = yteVar.h;
            hzg.W(objA0);
        }
        List list3 = (List) objA0;
        List list4 = list2;
        ArrayList arrayList = new ArrayList(jz4.q(10, list4));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(((ro5) it.next()).getUid());
        }
        List list5 = list;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list3) {
            if (arrayList.contains(((ggz) obj).getUid())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayListS0 = CollectionsKt.s0(list5, arrayList2);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayListS0) {
            if (hashSet.add(((ggz) obj2).getUid())) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }
}
