package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class kx3 extends px3 {
    public final boolean e;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public kx3(Field field, boolean z, boolean z2) {
        Class cls = Void.TYPE;
        cls.getClass();
        super(field, cls, z2 ? new Type[]{field.getDeclaringClass(), field.getGenericType()} : new Type[]{field.getGenericType()});
        this.e = z;
        this.f = z2;
    }

    @Override // defpackage.yw3
    public Object call(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        e(objArr);
        ((Field) this.c).set(this.f ? w52.w(objArr) : null, w52.J(objArr));
        return Unit.a;
    }

    @Override // defpackage.px3
    public void e(Object[] objArr) {
        objArr.getClass();
        d(objArr.length);
        if (this.e && w52.J(objArr) == null) {
            k530.l("null is not allowed as a value for this property.");
        }
    }
}
