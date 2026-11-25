package defpackage;

import java.lang.reflect.Field;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hx3 extends kx3 implements wi3 {
    public final Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx3(Field field, boolean z, Object obj) {
        super(field, z, false);
        field.getClass();
        this.g = obj;
    }

    @Override // defpackage.kx3, defpackage.yw3
    public final Object call(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        e(objArr);
        ((Field) this.c).set(this.g, w52.w(objArr));
        return Unit.a;
    }
}
