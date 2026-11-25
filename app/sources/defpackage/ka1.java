package defpackage;

import android.view.WindowInsets;
import androidx.compose.ui.node.Owner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ka1 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ik20 i;
    public final /* synthetic */ bvh j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ka1(ik20 ik20Var, bvh bvhVar, byte b) {
        super(1);
        this.h = b;
        this.i = ik20Var;
        this.j = bvhVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WindowInsets windowInsetsG;
        byte b = this.h;
        bvh bvhVar = this.j;
        ik20 ik20Var = this.i;
        switch (b) {
            case 0:
                Owner owner = (Owner) obj;
                a41 a41Var = owner instanceof a41 ? (a41) owner : null;
                if (a41Var != null) {
                    a41Var.getAndroidViewsHandler$ui().getHolderToLayoutNode().put(ik20Var, bvhVar);
                    a41Var.getAndroidViewsHandler$ui().addView(ik20Var);
                    a41Var.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(bvhVar, ik20Var);
                    ik20Var.setImportantForAccessibility(1);
                    tj20.o(ik20Var, new o31(a41Var, bvhVar, a41Var));
                }
                if (ik20Var.getView().getParent() != ik20Var) {
                    ik20Var.addView(ik20Var.getView());
                }
                break;
            case 1:
                eo1.A(ik20Var, bvhVar);
                break;
            default:
                eo1.A(ik20Var, bvhVar);
                ((a41) ik20Var.d).I = true;
                int[] iArr = ik20Var.o;
                int i = iArr[0];
                int i2 = iArr[1];
                ik20Var.getView().getLocationOnScreen(iArr);
                long j = ik20Var.p;
                long jG = ((guh) obj).g();
                ik20Var.p = jG;
                i530 i530Var = ik20Var.q;
                if (i530Var != null && ((i != iArr[0] || i2 != iArr[1] || !uug.a(j, jG)) && (windowInsetsG = ik20Var.l(i530Var).g()) != null)) {
                    ik20Var.getView().dispatchApplyWindowInsets(windowInsetsG);
                }
                break;
        }
        return Unit.a;
    }
}
