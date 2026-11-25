package defpackage;

import android.view.AttachedSurfaceControl;
import android.view.SurfaceView;
import android.window.SurfaceSyncGroup;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bjq extends lwx implements Function2 {
    public final /* synthetic */ SurfaceView h;
    public final /* synthetic */ uhl i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bjq(SurfaceView surfaceView, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.h = surfaceView;
        this.i = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new bjq(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((bjq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        SurfaceView surfaceView = this.h;
        AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
        if (rootSurfaceControl != null) {
            SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("exo-sync-b-334901521");
            if (!surfaceSyncGroup.add(rootSurfaceControl, new n((byte) 6))) {
                k530.f("Failed to add rootSurfaceControl to SurfaceSyncGroup");
                return null;
            }
            this.i.setValue(surfaceSyncGroup);
            surfaceView.invalidate();
            rootSurfaceControl.applyTransactionOnDraw(lpk.e());
        }
        return Unit.a;
    }
}
