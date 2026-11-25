package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vm8 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ xm8 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vm8(xm8 xm8Var, byte b) {
        super(1);
        this.h = b;
        this.i = xm8Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.h) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                xm8 xm8Var = this.i;
                synchronized (xm8Var.h) {
                    xm8Var.h.f.clear();
                    f1j f1jVar = xm8Var.h;
                    f1jVar.getClass();
                    f1jVar.f.putAll(map);
                    f1j.b(xm8Var.h);
                    xm8Var.g();
                }
                return Unit.a;
            default:
                ((kag) obj).getClass();
                xm8 xm8Var2 = this.i;
                xm8Var2.e = xm8Var2.e;
                xm8Var2.d.submit(new rm8(xm8Var2, (byte) 0)).getClass();
                return Unit.a;
        }
    }
}
