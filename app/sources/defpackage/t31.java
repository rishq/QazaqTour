package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t31 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t31(int i, byte b) {
        super(1);
        this.h = b;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        int i = this.i;
        switch (b) {
            case 0:
                return Boolean.valueOf(((gnd) obj).j1(i));
            case 1:
                return Boolean.valueOf(((gnd) obj).j1(i));
            case 2:
                return Boolean.valueOf(((gnd) obj).j1(i));
            case 3:
                return Boolean.valueOf(((gnd) obj).j1(i));
            default:
                return Boolean.valueOf(((gnd) obj).c1(i));
        }
    }
}
