package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jx3 extends kx3 {
    public final /* synthetic */ byte g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx3(Field field, boolean z) {
        super(field, z, true);
        this.g = (byte) 0;
        field.getClass();
    }

    @Override // defpackage.kx3, defpackage.px3
    public void e(Object[] objArr) {
        switch (this.g) {
            case 1:
                objArr.getClass();
                super.e(objArr);
                f(w52.x(objArr));
                break;
            default:
                super.e(objArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jx3(Field field, boolean z, boolean z2, byte b) {
        super(field, z, z2);
        this.g = b;
    }
}
