package defpackage;

import android.graphics.Rect;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vld extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ wld i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vld(wld wldVar, byte b) {
        super(1);
        this.h = b;
        this.i = wldVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        wld wldVar = this.i;
        switch (b) {
            case 0:
                o64 o64Var = (o64) obj;
                View viewO = sao.O(wldVar);
                if (!viewO.isFocused() && !viewO.hasFocus()) {
                    kmd focusOwner = ((a41) ln1.z0(wldVar)).getFocusOwner();
                    View viewK = dl5.K(wldVar);
                    Integer numC = bmd.c(o64Var.a);
                    int[] iArr = new int[2];
                    viewK.getLocationOnScreen(iArr);
                    int[] iArr2 = new int[2];
                    viewO.getLocationOnScreen(iArr2);
                    gnd gndVarA = yg8.A(((omd) focusOwner).c);
                    Rect rect = null;
                    zis zisVarB = gndVarA != null ? yg8.B(gndVarA) : null;
                    if (zisVarB != null) {
                        int i = (int) zisVarB.a;
                        int i2 = iArr[0];
                        int i3 = iArr2[0];
                        int i4 = (int) zisVarB.b;
                        int i5 = iArr[1];
                        int i6 = iArr2[1];
                        rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) zisVarB.c) + i2) - i3, (((int) zisVarB.d) + i5) - i6);
                    }
                    if (!bmd.b(viewO, numC, rect)) {
                        o64Var.b = true;
                    }
                }
                break;
            default:
                sao.O(wldVar);
                break;
        }
        return Unit.a;
    }
}
