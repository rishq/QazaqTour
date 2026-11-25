package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kz3 implements d72, vpi, x3o {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kz3(int i, Object obj) {
        this.c = obj;
        this.b = i;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        wcs wcsVar = (wcs) this.c;
        int i = RecordingDetailActivity.B1;
        view.getClass();
        f530 f530Var = i530Var.a;
        int i2 = f530Var.i(519).b;
        ConstraintLayout constraintLayout = wcsVar.s;
        constraintLayout.getClass();
        iym.Q(constraintLayout, this.b + i2);
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), f530Var.i(2).d);
        return i530Var;
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        nz3 nz3Var = (nz3) this.c;
        TotalCaptureResult totalCaptureResult = (TotalCaptureResult) obj;
        if (vz3.j(this.b, totalCaptureResult)) {
            nz3Var.d = 5000000000L;
        }
        return ((lz3) nz3Var.i).a(totalCaptureResult);
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        ((xhq) obj).v((hqk) this.c, this.b);
    }
}
