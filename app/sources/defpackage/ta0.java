package defpackage;

import com.amplitude.android.plugins.AndroidLifecyclePlugin;
import com.amplitude.core.platform.Plugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ta0 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ els i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ta0(els elsVar, byte b) {
        super(1);
        this.h = b;
        this.i = elsVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        byte b = this.h;
        els elsVar = this.i;
        switch (b) {
            case 0:
                Plugin plugin = (Plugin) obj;
                plugin.getClass();
                if (elsVar.b == null && (plugin instanceof AndroidLifecyclePlugin)) {
                    elsVar.b = plugin;
                }
                return Unit.a;
            case 1:
                elsVar.b = (gnd) obj;
                return Boolean.TRUE;
            case 2:
                p1g p1gVar = (p1g) obj;
                Object obj2 = elsVar.b;
                if (obj2 == null && p1gVar.r) {
                    elsVar.b = p1gVar;
                } else if (obj2 != null) {
                    p1gVar.getClass();
                }
                return Boolean.TRUE;
            default:
                Object obj3 = (fr00) obj;
                if (((n7l) obj3).b.o) {
                    elsVar.b = obj3;
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
