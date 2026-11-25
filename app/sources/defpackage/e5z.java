package defpackage;

import com.alltrails.shared.tooltips.domain.Tooltip;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e5z extends lwx implements Function2 {
    public final /* synthetic */ h5z h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5z(h5z h5zVar, Continuation continuation) {
        super(2, continuation);
        this.h = h5zVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new e5z(this.h, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Iterator<T> it = Tooltip.INSTANCE.allTooltips().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            h5z h5zVar = this.h;
            if (!zHasNext) {
                ok9 ok9Var = h5zVar.d;
                ok9Var.e.setValue(ok9Var, ok9.f[0], 0L);
                ln1.f0(a930.G(h5zVar), null, null, new f5z(h5zVar, null, (byte) 1), 3);
                ln1.f0(a930.G(h5zVar), null, null, new f5z(h5zVar, null, (byte) 0), 3);
                h5zVar.C6();
                return Unit.a;
            }
            h5zVar.B6((Tooltip) it.next(), false);
        }
    }
}
