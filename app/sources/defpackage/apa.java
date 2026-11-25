package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class apa extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ apa(Function1 function1, byte b) {
        super(1);
        this.h = b;
        this.i = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        Function1 function1 = this.i;
        switch (b) {
            case 0:
                return new mug(((long) ((Number) function1.invoke(Integer.valueOf((int) (((uug) obj).a >> 32)))).intValue()) << 32);
            case 1:
                return new mug(((long) ((Number) function1.invoke(Integer.valueOf((int) (((uug) obj).a & 4294967295L)))).intValue()) & 4294967295L);
            case 2:
                return new mug(((long) ((Number) function1.invoke(Integer.valueOf((int) (((uug) obj).a >> 32)))).intValue()) << 32);
            default:
                return new mug(((long) ((Number) function1.invoke(Integer.valueOf((int) (((uug) obj).a & 4294967295L)))).intValue()) & 4294967295L);
        }
    }
}
