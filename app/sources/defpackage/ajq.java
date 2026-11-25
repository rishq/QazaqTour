package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.SurfaceView;
import android.window.SurfaceSyncGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ajq extends SurfaceView {
    public final /* synthetic */ uhl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajq(Context context, uhl uhlVar) {
        super(context);
        this.b = uhlVar;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT == 34) {
            uhl uhlVar = this.b;
            SurfaceSyncGroup surfaceSyncGroup = (SurfaceSyncGroup) uhlVar.getValue();
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
            }
            uhlVar.setValue(null);
        }
    }
}
