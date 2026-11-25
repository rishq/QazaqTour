package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class ixh implements Function0 {
    public final /* synthetic */ byte b;
    public final kxh c;

    public /* synthetic */ ixh(kxh kxhVar, byte b) {
        this.b = b;
        this.c = kxhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        kxh kxhVar = this.c;
        switch (b) {
            case 0:
                if (y69.f(kxhVar) == null) {
                    return null;
                }
                Object obj = kxhVar.h.b;
                return null;
            case 1:
                kns knsVar = kxhVar.i;
                ArrayList<zns> typeParameters = knsVar.getTypeParameters();
                ArrayList arrayList = new ArrayList(jz4.q(10, typeParameters));
                for (zns znsVar : typeParameters) {
                    t310 t310VarO = ((z310) kxhVar.k.c).o(znsVar);
                    if (t310VarO == null) {
                        throw new AssertionError("Parameter " + znsVar + " surely belongs to class " + knsVar + ", so it must be resolved");
                    }
                    arrayList.add(t310VarO);
                }
                return arrayList;
            default:
                return pny.b(kxhVar);
        }
    }
}
