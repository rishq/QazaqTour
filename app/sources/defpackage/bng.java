package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.reviewedit.RecordingReviewEditBottomSheet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bng implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bng(float f, int i, Object obj) {
        this.b = (byte) 4;
        this.d = obj;
        this.c = f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        float f = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                gh5 gh5Var = (gh5) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gh5Var.invoke(new fp9(f), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = (RecordingReviewEditBottomSheet) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    a0t a0tVar = a0t.o;
                    boolean zJ = wceVar2.j(recordingReviewEditBottomSheet);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new ghs(recordingReviewEditBottomSheet, (byte) 2);
                        wceVar2.R0(objO0);
                    }
                    a0tVar.B(this.c, null, (Function1) objO0, wceVar2, 0, 2);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                RecordingSaveFlowFragment recordingSaveFlowFragment = (RecordingSaveFlowFragment) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    a0t a0tVar2 = a0t.o;
                    boolean zJ2 = wceVar3.j(recordingSaveFlowFragment);
                    Object objO1 = wceVar3.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new jhs(recordingSaveFlowFragment, (byte) 3);
                        wceVar3.R0(objO1);
                    }
                    a0tVar2.B(this.c, null, (Function1) objO1, wceVar3, 0, 2);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                rjt rjtVar = (rjt) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    Iterator it = rjtVar.b.b.iterator();
                    while (it.hasNext()) {
                        mbj.v(it.next(), f, wceVar4, 0);
                    }
                } else {
                    wceVar4.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                mbj.v(obj3, f, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bng(float f, BottomSheetDialogFragment bottomSheetDialogFragment, byte b) {
        this.b = b;
        this.c = f;
        this.d = bottomSheetDialogFragment;
    }

    public /* synthetic */ bng(Object obj, float f, byte b) {
        this.b = b;
        this.d = obj;
        this.c = f;
    }
}
