package defpackage;

import com.alltrails.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n5z extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ q5z i;
    public final /* synthetic */ Tooltip j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5z(q5z q5zVar, Tooltip tooltip, Continuation continuation) {
        super(2, continuation);
        this.i = q5zVar;
        this.j = tooltip;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new n5z(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((n5z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Tooltip tooltip;
        boolean zF;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            q5z q5zVar = this.i;
            i5z i5zVar = (i5z) q5zVar.p.b.getValue();
            Tooltip tooltip2 = this.j;
            if (i5zVar != null) {
                tooltip = i5zVar.a;
                tooltip2.getClass();
                if (tooltip instanceof Tooltip.TooltipSequence) {
                    tooltip.getClass();
                    zF = ((Tooltip.TooltipSequence) tooltip).getTooltips().contains(tooltip2);
                } else {
                    zF = Intrinsics.f(tooltip, tooltip2);
                }
                if (!zF) {
                    tooltip = tooltip2;
                }
                if (tooltip == 0) {
                    tooltip = tooltip2;
                }
            } else {
                tooltip = tooltip2;
            }
            if (tooltip2.getCompletionTrigger() == Tooltip.CompletionTrigger.Viewed) {
                kxe kxeVar = q5zVar.e;
                this.h = true;
                kxeVar.getClass();
                y4z screen = tooltip.getScreen();
                if (screen != null) {
                    kxeVar.c.put(screen, tooltip);
                }
                mxt mxtVar = kxeVar.a;
                bg8 bg8VarA = h4z.a(tooltip);
                if (bg8VarA != null) {
                    ((ozq) mxtVar.b).f(bg8VarA, Boolean.FALSE, kzq.Apply);
                }
                if (Unit.a == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
