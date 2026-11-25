package defpackage;

import android.view.Surface;
import com.google.android.filament.Fence;
import com.google.android.filament.SwapChain;
import com.google.android.filament.Viewport;
import com.google.android.filament.android.UiHelper;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hvu implements UiHelper.RendererCallback {
    public final /* synthetic */ ivu a;

    public hvu(ivu ivuVar) {
        this.a = ivuVar;
    }

    @Override // com.google.android.filament.android.UiHelper.RendererCallback
    public final void onDetachedFromSurface() {
        ivu ivuVar = this.a;
        ivuVar.u.detach();
        SwapChain swapChain = ivuVar.v;
        if (swapChain != null) {
            try {
                ect ectVar = gct.c;
                ivuVar.getEngine().destroySwapChain(swapChain);
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
            ivuVar.getEngine().flushAndWait();
            ivuVar.v = null;
        }
    }

    @Override // com.google.android.filament.android.UiHelper.RendererCallback
    public final void onNativeWindowChanged(Surface surface) {
        surface.getClass();
        ivu ivuVar = this.a;
        SwapChain swapChain = ivuVar.v;
        if (swapChain != null) {
            try {
                ect ectVar = gct.c;
                ivuVar.getEngine().destroySwapChain(swapChain);
                Unit unit = Unit.a;
            } catch (Throwable unused) {
                ect ectVar2 = gct.c;
            }
        }
        ivuVar.v = ivuVar.getEngine().createSwapChain(surface);
        ivuVar.u.attach(ivuVar.getRenderer(), ivuVar.getDisplay());
    }

    @Override // com.google.android.filament.android.UiHelper.RendererCallback
    public final void onResized(int i, int i2) {
        ivu ivuVar = this.a;
        ivuVar.h.setViewport(new Viewport(0, 0, i, i2));
        if (ivuVar.getCameraManipulator() != null) {
            throw null;
        }
        w34.C(ivuVar.getCameraNode(), 15);
        Fence fenceCreateFence = ivuVar.getEngine().createFence();
        fenceCreateFence.wait(Fence.Mode.FLUSH, -1L);
        ivuVar.getEngine().destroyFence(fenceCreateFence);
    }
}
