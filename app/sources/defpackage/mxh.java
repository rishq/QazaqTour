package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class mxh implements Function0 {
    public final /* synthetic */ byte b;
    public final oxh c;

    public /* synthetic */ mxh(oxh oxhVar, byte b) {
        this.b = b;
        this.c = oxhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        oxh oxhVar = this.c;
        switch (b) {
            case 0:
                Class<?>[] declaredClasses = ((kns) oxhVar.o).a.getDeclaredClasses();
                declaredClasses.getClass();
                return CollectionsKt.Q0(zlv.r(zlv.p(zlv.i(w52.s(declaredClasses), mxn.p), mxn.q)));
            case 1:
                Collection collectionC = ((kns) oxhVar.o).c();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionC) {
                    if (((rns) obj).a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                int iA = rjk.a(jz4.q(10, arrayList));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((rns) obj2).d(), obj2);
                }
                return linkedHashMap;
            default:
                return nuv.h(oxhVar.a(), oxhVar.g());
        }
    }
}
