package defpackage;

import androidx.compose.ui.node.Owner;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class km5 extends unh implements Function2 {
    public final /* synthetic */ Owner h;
    public final /* synthetic */ ea1 i;
    public final /* synthetic */ gh5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km5(Owner owner, ea1 ea1Var, gh5 gh5Var, int i) {
        super(2);
        this.h = owner;
        this.i = ea1Var;
        this.j = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iI0 = p45.i0(1);
        lm5.a(this.h, this.i, this.j, (rk5) obj, iI0);
        return Unit.a;
    }
}
