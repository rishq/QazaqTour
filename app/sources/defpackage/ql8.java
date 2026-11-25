package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageFragment;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ql8 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ql8(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                fvg fvgVar = (fvg) obj;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                if (fvgVar instanceof q1g) {
                    snapshotStateList.add(fvgVar);
                } else if (fvgVar instanceof r1g) {
                    snapshotStateList.remove(((r1g) fvgVar).a());
                } else if (fvgVar instanceof xld) {
                    snapshotStateList.add(fvgVar);
                } else if (fvgVar instanceof yld) {
                    snapshotStateList.remove(((yld) fvgVar).a);
                } else if (fvgVar instanceof c4r) {
                    snapshotStateList.add(fvgVar);
                } else if (fvgVar instanceof d4r) {
                    snapshotStateList.remove(((d4r) fvgVar).a);
                } else if (fvgVar instanceof b4r) {
                    snapshotStateList.remove(((b4r) fvgVar).a());
                }
                return Unit.a;
            case 1:
                htj htjVar = (htj) obj;
                int i = htjVar.a;
                int i2 = htjVar.b;
                dne dneVar = ((HomepageFragment) ((e42) obj2).c).o;
                if (dneVar == null) {
                    Intrinsics.l("getCurrentMapViewportContext");
                    throw null;
                }
                cne cneVar = new cne(i, i2);
                y.a("OverridableGetCurrentMapViewportContextUseCase", "Overriding map viewport size with " + cneVar);
                ((mqo) dneVar).c = cneVar;
                return Unit.a;
            case 2:
                ((MapDisplayFragment) obj2).adjustScaleBarTopPadding(((Number) obj).intValue());
                return Unit.a;
            case 3:
                ((ihn) obj2).c(obj);
                return Unit.a;
            default:
                tv20 tv20Var = (tv20) ((c9j) obj2).e;
                ek20 ek20Var = (ek20) tv20Var.get();
                if (ek20Var == null) {
                    tv20Var.a();
                }
                if (ek20Var != null) {
                    ek20Var.g(tv20Var.b, 0, tv20Var.c);
                }
                return Unit.a;
        }
    }
}
