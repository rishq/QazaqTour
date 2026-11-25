package defpackage;

import com.mapbox.maps.MapboxMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b2o implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ b2o(float f, float f2, byte b) {
        this.b = b;
        this.c = f;
        this.d = f2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        float f = this.d;
        float f2 = this.c;
        log logVar = (log) obj;
        switch (b) {
            case 0:
                logVar.c(MapboxMap.QFE_OFFSET);
                logVar.b().c(new fp9(f2), "x");
                logVar.b().c(new fp9(f), "y");
                break;
            default:
                logVar.c("padding");
                logVar.b().c(new fp9(f2), "horizontal");
                logVar.b().c(new fp9(f), "vertical");
                break;
        }
        return Unit.a;
    }
}
