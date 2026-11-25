package defpackage;

import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fyg extends px3 implements wi3 {
    public final Object e;

    public fyg(Method method, Object obj) {
        super(method, y9a.b);
        this.e = obj;
    }

    @Override // defpackage.yw3
    public final Object call(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (a().size() != length) {
            r82.h(a().size(), length);
            return null;
        }
        return ((Method) this.c).invoke(this.e, Arrays.copyOf(objArr, objArr.length));
    }
}
