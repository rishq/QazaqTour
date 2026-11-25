package defpackage;

import android.view.SurfaceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xiq extends v4e implements Function2 {
    public static final xiq b = new xiq(2, zhq.class, "setVideoSurfaceView", "setVideoSurfaceView(Landroid/view/SurfaceView;)V", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        zhq zhqVar = (zhq) obj;
        zhqVar.getClass();
        ((m2b) zhqVar).Q((SurfaceView) obj2);
        return Unit.a;
    }
}
