package defpackage;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zsq extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ atq i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zsq(atq atqVar, byte b) {
        super(1);
        this.h = b;
        this.i = atqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        atq atqVar = this.i;
        switch (b) {
            case 0:
                MotionEvent motionEvent = (MotionEvent) obj;
                la1 la1Var = atqVar.b;
                if (la1Var != null) {
                    la1Var.invoke(motionEvent);
                    return Unit.a;
                }
                Intrinsics.l("onTouchEvent");
                throw null;
            default:
                MotionEvent motionEvent2 = (MotionEvent) obj;
                la1 la1Var2 = atqVar.b;
                if (la1Var2 != null) {
                    la1Var2.invoke(motionEvent2);
                    return Unit.a;
                }
                Intrinsics.l("onTouchEvent");
                throw null;
        }
    }
}
