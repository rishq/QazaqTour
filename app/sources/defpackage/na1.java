package defpackage;

import android.animation.Animator;
import android.graphics.Canvas;
import androidx.compose.ui.node.Owner;
import com.mapbox.maps.CameraOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class na1 extends unh implements Function1 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na1(ik20 ik20Var, bvh bvhVar, ik20 ik20Var2) {
        super(1);
        this.i = ik20Var;
        this.k = bvhVar;
        this.j = ik20Var2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (b) {
            case 0:
                ik20 ik20Var = (ik20) obj4;
                bvh bvhVar = (bvh) obj2;
                ik20 ik20Var2 = (ik20) obj3;
                k74 k74VarK = ((yr9) obj).B0().k();
                if (ik20Var.getView().getVisibility() != 8) {
                    ik20Var.z = true;
                    Owner owner = bvhVar.o;
                    a41 a41Var = owner instanceof a41 ? (a41) owner : null;
                    if (a41Var != null) {
                        Canvas canvasB = e31.b(k74VarK);
                        a41Var.getAndroidViewsHandler$ui().getClass();
                        ik20Var2.draw(canvasB);
                    }
                    ik20Var.z = false;
                }
                return Unit.a;
            default:
                m04 m04Var = (m04) obj;
                m04Var.getClass();
                return ((z04) m04Var).e((CameraOptions) obj4, (soj) obj3, (Animator.AnimatorListener) obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na1(CameraOptions cameraOptions, soj sojVar, Animator.AnimatorListener animatorListener) {
        super(1);
        this.i = cameraOptions;
        this.j = sojVar;
        this.k = animatorListener;
    }
}
