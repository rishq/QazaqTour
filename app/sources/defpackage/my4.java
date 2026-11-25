package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class my4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ v6f d;

    public /* synthetic */ my4(List list, v6f v6fVar, int i, byte b) {
        this.b = b;
        this.c = list;
        this.d = v6fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                cvt.d(this.c, this.d, rk5Var, p45.i0(1));
                break;
            default:
                z6f.a(this.c, this.d, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
