package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class h69 implements Function0 {
    public final /* synthetic */ byte b;
    public final i69 c;

    public /* synthetic */ h69(i69 i69Var, byte b) {
        this.b = b;
        this.c = i69Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        i69 i69Var = this.c;
        switch (b) {
            case 0:
                List listK = i69Var.c.K();
                listK.getClass();
                List<t310> list = listK;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (t310 t310Var : list) {
                    t310Var.getClass();
                    arrayList.add(new jgh(i69Var, t310Var));
                }
                return arrayList;
            default:
                Collection collectionC = i69Var.c.f().c();
                collectionC.getClass();
                Collection collection = collectionC;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, collection));
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new b69((vmh) it.next(), null));
                }
                return arrayList2;
        }
    }
}
