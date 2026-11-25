package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class gbh implements Function0 {
    public final /* synthetic */ byte b;
    public final aal c;

    public /* synthetic */ gbh(aal aalVar, byte b) {
        this.b = b;
        this.c = aalVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        aal aalVar = this.c;
        switch (b) {
            case 0:
                return new ibh(aalVar);
            case 1:
                c9j c9jVar = aalVar.i;
                if (c9jVar == null) {
                    String str = aalVar.getName().b;
                    str.getClass();
                    ktg.q("Dependencies of module ", str, " were not set before querying module content");
                    return null;
                }
                List list = (List) c9jVar.c;
                if (!aalVar.k) {
                    cvt.A(aalVar);
                    throw null;
                }
                list.contains(aalVar);
                List list2 = list;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ((aal) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    qro qroVar = ((aal) it2.next()).j;
                    qroVar.getClass();
                    arrayList.add(qroVar);
                }
                return new ll5(arrayList, "CompositeProvider@ModuleDescriptor for " + aalVar.getName());
            default:
                return aalVar.I(k2x.i).i;
        }
    }
}
