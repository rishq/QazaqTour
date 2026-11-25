package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ox3 extends gx3 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox3(Method method) {
        super(method, false, 6);
        this.f = (byte) 0;
        method.getClass();
    }

    @Override // defpackage.gx3, defpackage.yw3
    public final Object call(Object[] objArr) {
        byte b = this.f;
        objArr.getClass();
        switch (b) {
            case 0:
                d(objArr.length);
                return g(objArr[0], objArr.length <= 1 ? new Object[0] : t52.k(1, objArr.length, objArr));
            case 1:
                d(objArr.length);
                f(w52.x(objArr));
                return g(null, objArr.length <= 1 ? new Object[0] : t52.k(1, objArr.length, objArr));
            default:
                d(objArr.length);
                return g(null, objArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ox3(byte b, int i, Method method, boolean z) {
        super(method, z, i);
        this.f = b;
    }
}
