package defpackage;

import com.amplitude.core.platform.Plugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ua0 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ va0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ua0(va0 va0Var, byte b) {
        super(1);
        this.h = b;
        this.i = va0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.h) {
            case 0:
                Plugin plugin = (Plugin) obj;
                plugin.getClass();
                plugin.d(this.i.b.b);
                break;
            default:
                Plugin plugin2 = (Plugin) obj;
                plugin2.getClass();
                plugin2.f(this.i.b.a);
                break;
        }
        return Unit.a;
    }
}
