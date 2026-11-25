package defpackage;

import com.alltrails.shared.tooltips.domain.Tooltip;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p5z extends lwx implements d4e {
    public boolean h;
    public /* synthetic */ Tooltip i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Tooltip k;
    public /* synthetic */ Map l;
    public /* synthetic */ int m;
    public final /* synthetic */ q5z n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5z(q5z q5zVar, Continuation continuation) {
        super(6, continuation);
        this.n = q5zVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Tooltip tooltip = this.i;
        boolean z = this.j;
        Tooltip tooltip2 = this.k;
        Map map = this.l;
        int i = this.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.h;
        if (!z2) {
            hzg.W(obj);
            if (z) {
                if (tooltip2 != null) {
                    tooltip = tooltip2;
                }
                if (tooltip != null) {
                    this.i = null;
                    this.k = null;
                    this.l = null;
                    this.j = z;
                    this.m = i;
                    this.h = true;
                    int i2 = q5z.q;
                    obj = this.n.D6(tooltip, map, i, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                }
            }
            return null;
        }
        if (!z2) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        return (i5z) obj;
    }

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj5).intValue();
        p5z p5zVar = new p5z(this.n, (Continuation) obj6);
        p5zVar.i = (Tooltip) obj;
        p5zVar.j = zBooleanValue;
        p5zVar.k = (Tooltip) obj3;
        p5zVar.l = (Map) obj4;
        p5zVar.m = iIntValue;
        return p5zVar.invokeSuspend(Unit.a);
    }
}
