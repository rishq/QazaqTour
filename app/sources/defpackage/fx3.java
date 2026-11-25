package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fx3 extends gx3 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx3(Field field) {
        super(field, true);
        this.f = (byte) 0;
        field.getClass();
    }

    @Override // defpackage.px3
    public void e(Object[] objArr) {
        switch (this.f) {
            case 1:
                objArr.getClass();
                d(objArr.length);
                f(w52.x(objArr));
                break;
            default:
                super.e(objArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx3(Field field, boolean z, byte b) {
        super(field, z);
        this.f = b;
    }
}
