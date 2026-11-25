package defpackage;

import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bx3 extends px3 implements wi3 {
    public final Object e;

    /* JADX WARN: Illegal instructions before constructor call */
    public bx3(Constructor constructor, Object obj) {
        Class declaringClass = constructor.getDeclaringClass();
        declaringClass.getClass();
        super(constructor, declaringClass, c8j.N(constructor));
        this.e = obj;
    }

    @Override // defpackage.yw3
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr.length + 1);
        Constructor constructor = (Constructor) this.c;
        lb1 lb1Var = new lb1(2);
        lb1Var.c(this.e);
        lb1Var.g(objArr);
        ArrayList arrayList = lb1Var.b;
        return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
    }
}
