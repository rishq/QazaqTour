package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ei8 implements fj9 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Set b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ uhl e;

    public ei8(Object obj, Set set, Set set2, uhl uhlVar, uhl uhlVar2) {
        this.a = obj;
        this.b = set;
        this.c = set2;
        this.d = uhlVar;
        this.e = uhlVar2;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        ArrayList arrayList;
        List list = (List) this.d.getValue();
        if (list instanceof RandomAccess) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(((nnl) list.get(i)).b);
            }
        } else {
            List list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((nnl) it.next()).b);
            }
        }
        Object obj = this.a;
        if (!(arrayList.contains(obj) ? false : this.b.remove(obj)) || this.c.contains(obj)) {
            return;
        }
        List list3 = (List) this.e.getValue();
        if (!(list3 instanceof RandomAccess)) {
            Iterator it2 = CollectionsKt.v0(list3).iterator();
            while (it2.hasNext()) {
                ((onl) it2.next()).a.invoke(obj);
            }
            return;
        }
        int size2 = list3.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i2 = size2 - 1;
            ((onl) list3.get(size2)).a.invoke(obj);
            if (i2 < 0) {
                return;
            } else {
                size2 = i2;
            }
        }
    }
}
