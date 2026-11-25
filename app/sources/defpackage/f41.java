package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f41 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ g41 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f41(g41 g41Var, byte b) {
        super(1);
        this.h = b;
        this.i = g41Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        g41 g41Var = this.i;
        switch (b) {
            case 0:
                View view = g41Var.e;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                oyu oyuVar = (oyu) obj;
                if (oyuVar.c.contains(oyuVar)) {
                    cro snapshotObserver = g41Var.e.getSnapshotObserver();
                    snapshotObserver.a.d(oyuVar, g41Var.N, new nc0(oyuVar, g41Var, (byte) 1));
                }
                return Unit.a;
        }
    }
}
