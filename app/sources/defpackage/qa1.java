package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qa1 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ik20 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa1(ik20 ik20Var, byte b) {
        super(0);
        this.h = b;
        this.i = ik20Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        ik20 ik20Var = this.i;
        switch (b) {
            case 0:
                ik20Var.getLayoutNode().D();
                return Unit.a;
            case 1:
                if (ik20Var.f && ik20Var.isAttachedToWindow() && ik20Var.getView().getParent() == ik20Var) {
                    cro snapshotObserver = ik20Var.getSnapshotObserver();
                    snapshotObserver.a.d(ik20Var, ja1.i, ik20Var.getUpdate());
                }
                return Unit.a;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                ik20Var.B.saveHierarchyState(sparseArray);
                return sparseArray;
            case 3:
                ik20Var.getReleaseBlock().invoke(ik20Var.B);
                ik20Var.n();
                return Unit.a;
            default:
                ik20Var.getUpdateBlock().invoke(ik20Var.B);
                return Unit.a;
        }
    }
}
