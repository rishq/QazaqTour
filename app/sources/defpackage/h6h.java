package defpackage;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class h6h implements Function0 {
    public final /* synthetic */ byte b;
    public final l6h c;

    public /* synthetic */ h6h(l6h l6hVar, byte b) {
        this.b = b;
        this.c = l6hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        l6h l6hVar = this.c;
        switch (b) {
            case 0:
                return nie.u(l6hVar);
            case 1:
                return fos.H(l6hVar) ? nie.u(l6hVar) : l6hVar.a();
            case 2:
                Type genericType = l6hVar.H().getGenericType();
                genericType.getClass();
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return ml6.P(genericType, aaaVar, null, false, false, null, 30);
            default:
                return new k6h(l6hVar);
        }
    }
}
