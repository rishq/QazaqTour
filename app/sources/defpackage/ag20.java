package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ag20 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ s0g[] i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ag20(s0g[] s0gVarArr, byte b) {
        super(2);
        this.h = b;
        this.i = s0gVarArr;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        s0g[] s0gVarArr = this.i;
        switch (b) {
            case 0:
                return Float.valueOf(mri.O((idq) obj, true, s0gVarArr, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(mri.O((idq) obj, false, s0gVarArr, ((Number) obj2).floatValue()));
        }
    }
}
