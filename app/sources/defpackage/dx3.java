package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dx3 extends gx3 implements wi3 {
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx3(Field field, Object obj) {
        super(field, false);
        field.getClass();
        this.f = obj;
    }

    @Override // defpackage.gx3, defpackage.yw3
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr.length);
        return ((Field) this.c).get(this.f);
    }
}
