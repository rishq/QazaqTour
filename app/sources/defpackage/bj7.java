package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bj7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lf7 c;

    public /* synthetic */ bj7(lf7 lf7Var, byte b) {
        this.b = b;
        this.c = lf7Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        lf7 lf7Var = this.c;
        switch (b) {
            case 0:
                lf7Var.Y3(((Integer) obj2).intValue(), ((Long) obj).longValue());
                break;
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                lf7Var.S2(str, str2);
                break;
        }
        return Unit.a;
    }
}
