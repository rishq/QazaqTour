package defpackage;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class gyg extends px3 {
    public gyg(Method method) {
        super(method, a.c(method.getDeclaringClass()));
    }

    @Override // defpackage.yw3
    public final Object call(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (a().size() != length) {
            r82.h(a().size(), length);
            return null;
        }
        Object obj = objArr[0];
        Object[] objArrK = objArr.length <= 1 ? new Object[0] : t52.k(1, objArr.length, objArr);
        objArrK.getClass();
        return ((Method) this.c).invoke(obj, Arrays.copyOf(objArrK, objArrK.length));
    }
}
