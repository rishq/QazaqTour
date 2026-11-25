package defpackage;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class w4h implements Function0 {
    public final /* synthetic */ byte b;
    public final y4h c;

    public /* synthetic */ w4h(y4h y4hVar, byte b) {
        this.b = b;
        this.c = y4hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        y4h y4hVar = this.c;
        switch (b) {
            case 0:
                return CollectionsKt.b0(y4hVar.getParameters(), "", "<init>(", ")V", x4h.c, 24);
            case 1:
                return cvt.t(y4hVar.d);
            case 2:
                u52 u52VarT0 = CollectionsKt.T0(y4hVar.e);
                ArrayList arrayList = new ArrayList(jz4.q(10, u52VarT0));
                Iterator it = u52VarT0.iterator();
                while (true) {
                    s3 s3Var = (s3) it;
                    if (!((Iterator) s3Var.d).hasNext()) {
                        return arrayList;
                    }
                    IndexedValue indexedValue = (IndexedValue) s3Var.next();
                    int i = indexedValue.a;
                    Method method = (Method) indexedValue.b;
                    method.getClass();
                    arrayList.add(new z4h(y4hVar, method, i));
                }
                break;
            case 3:
                Class clsE = vbh.E(y4hVar.d);
                List list = y4hVar.e;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new fg1(clsE, arrayList2, dg1.POSITIONAL_CALL, eg1.JAVA, y4hVar.e);
            default:
                Class clsE2 = vbh.E(y4hVar.d);
                List list2 = y4hVar.e;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Method) it3.next()).getName());
                }
                return new fg1(clsE2, arrayList3, dg1.CALL_BY_NAME, eg1.JAVA, y4hVar.e);
        }
    }
}
