package defpackage;

import java.lang.reflect.TypeVariable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class v5h implements Function0 {
    public final /* synthetic */ byte b;
    public final x5h c;

    public /* synthetic */ v5h(x5h x5hVar, byte b) {
        this.b = b;
        this.c = x5hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        x5h x5hVar = this.c;
        switch (b) {
            case 0:
                TypeVariable[] typeParameters = x5hVar.d.s().getTypeParameters();
                TypeVariable[] typeParameters2 = x5hVar.J().getTypeParameters();
                typeParameters2.getClass();
                return (TypeVariable[]) t52.p(typeParameters, typeParameters2);
            case 1:
                return ml6.z(x5hVar);
            default:
                return fos.H(x5hVar) ? new bx3(x5hVar.J(), fos.y(x5hVar)) : new cx3(x5hVar.J());
        }
    }
}
