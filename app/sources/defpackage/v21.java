package defpackage;

import android.graphics.Rect;
import android.view.autofill.AutofillManager;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v21 extends unh implements a4e {
    public final /* synthetic */ x21 h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v21(x21 x21Var, int i) {
        super(4);
        this.h = x21Var;
        this.i = i;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue();
        x21 x21Var = this.h;
        ymg ymgVar = x21Var.b;
        ((AutofillManager) ymgVar.c).notifyViewEntered(x21Var.d, this.i, new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
        return Unit.a;
    }
}
