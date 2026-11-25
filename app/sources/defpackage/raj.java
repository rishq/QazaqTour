package defpackage;

import com.mapbox.geojson.Point;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class raj extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ saj i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ raj(saj sajVar, byte b) {
        super(1);
        this.h = b;
        this.i = sajVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        saj sajVar = this.i;
        switch (b) {
            case 0:
                sajVar.l = ((Number) obj).doubleValue();
                break;
            case 1:
                sajVar.i = ((Number) obj).doubleValue();
                break;
            default:
                Point point = (Point) obj;
                point.getClass();
                sajVar.g = point;
                break;
        }
        return Unit.a;
    }
}
