package defpackage;

import androidx.compose.ui.platform.ComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bc1 extends unh implements Function2 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc1(w1b w1bVar) {
        super(2);
        this.i = w1bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Object obj3 = this.i;
        switch (b) {
            case 0:
                roa roaVar = (roa) obj;
                roa roaVar2 = (roa) obj2;
                roa roaVar3 = roa.PostExit;
                return Boolean.valueOf(roaVar == roaVar3 && roaVar2 == roaVar3 && !((w1b) obj3).a.e);
            default:
                ((Number) obj2).intValue();
                ((ComposeView) obj3).a((rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc1(ComposeView composeView, int i) {
        super(2);
        this.i = composeView;
    }
}
