package defpackage;

import android.view.MotionEvent;
import androidx.compose.ui.node.Owner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class la1 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ik20 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ la1(ik20 ik20Var, byte b) {
        super(1);
        this.h = b;
        this.i = ik20Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zDispatchTouchEvent;
        byte b = this.h;
        ik20 ik20Var = this.i;
        switch (b) {
            case 0:
                Owner owner = (Owner) obj;
                a41 a41Var = owner instanceof a41 ? (a41) owner : null;
                if (a41Var != null) {
                    a41Var.getAndroidViewsHandler$ui().removeViewInLayout(ik20Var);
                    p310.c(a41Var.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(a41Var.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(ik20Var));
                    ik20Var.setImportantForAccessibility(0);
                }
                ik20Var.removeAllViewsInLayout();
                return Unit.a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = ik20Var.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = ik20Var.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
