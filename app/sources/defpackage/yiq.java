package defpackage;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yiq extends v4e implements Function2 {
    public static final yiq b = new yiq(2, zhq.class, "clearVideoSurfaceView", "clearVideoSurfaceView(Landroid/view/SurfaceView;)V", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        zhq zhqVar = (zhq) obj;
        SurfaceView surfaceView = (SurfaceView) obj2;
        zhqVar.getClass();
        m2b m2bVar = (m2b) zhqVar;
        m2bVar.X();
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        m2bVar.X();
        if (holder != null && holder == m2bVar.U) {
            m2bVar.b();
        }
        return Unit.a;
    }
}
