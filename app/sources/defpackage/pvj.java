package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface pvj {
    ycd getMapBoundsChangeFlow();

    List getOverlays();

    /* JADX INFO: renamed from: pixelForCoordinate-x-9fifI */
    z1o mo56pixelForCoordinatex9fifI(vie vieVar);

    void setLayerPositionedContent(Function2 function2);

    void setMapContent(Function2 function2);

    void setOverlays(List list, MapPageContext mapPageContext);

    void setPanGestureEnabled(boolean z);

    Object waitForMapCameraIdle(Continuation continuation);
}
