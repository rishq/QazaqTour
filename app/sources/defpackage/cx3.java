package defpackage;

import java.lang.reflect.Constructor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cx3 extends px3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public cx3(Constructor constructor) {
        Class declaringClass = constructor.getDeclaringClass();
        declaringClass.getClass();
        super(constructor, declaringClass, c8j.N(constructor));
    }

    @Override // defpackage.yw3
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr.length);
        return ((Constructor) this.c).newInstance(Arrays.copyOf(objArr, objArr.length));
    }
}
