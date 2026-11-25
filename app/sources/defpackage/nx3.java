package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nx3 extends gx3 implements wi3 {
    public final boolean f;
    public final Object g;

    /* JADX WARN: Illegal instructions before constructor call */
    public nx3(Method method, boolean z, Object obj) {
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : t52.k(1, genericParameterTypes.length, genericParameterTypes)));
        this.f = z;
        this.g = obj;
    }

    @Override // defpackage.gx3, defpackage.yw3
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr.length);
        lb1 lb1Var = new lb1(2);
        lb1Var.c(this.g);
        lb1Var.g(objArr);
        ArrayList arrayList = lb1Var.b;
        return g(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
