package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zw3 extends px3 implements wi3 {
    public final Object e;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public zw3(Constructor constructor, Object obj, boolean z) {
        Class declaringClass = constructor.getDeclaringClass();
        declaringClass.getClass();
        Type[] genericParameterTypes = constructor.getGenericParameterTypes();
        genericParameterTypes.getClass();
        int i = z ? 2 : 1;
        super(constructor, declaringClass, (Type[]) (genericParameterTypes.length <= i + 1 ? new Type[0] : t52.k(1, genericParameterTypes.length - i, genericParameterTypes)));
        this.e = obj;
        this.f = z;
    }

    @Override // defpackage.yw3
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr.length);
        Object obj = this.e;
        boolean z = this.f;
        Member member = this.c;
        if (!z) {
            lb1 lb1Var = new lb1(3);
            lb1Var.c(obj);
            lb1Var.g(objArr);
            lb1Var.c(null);
            ArrayList arrayList = lb1Var.b;
            return ((Constructor) member).newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
        lb1 lb1Var2 = new lb1(4);
        lb1Var2.c(obj);
        lb1Var2.g(objArr);
        lb1Var2.c(null);
        lb1Var2.c(null);
        ArrayList arrayList2 = lb1Var2.b;
        return ((Constructor) member).newInstance(arrayList2.toArray(new Object[arrayList2.size()]));
    }
}
