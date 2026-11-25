package defpackage;

import com.mapbox.common.location.Location;
import com.mapbox.geojson.Point;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class to8 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b9j c;

    public to8(b9j b9jVar, ap8 ap8Var) {
        this.b = (byte) 0;
        this.c = b9jVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        b9j b9jVar = this.c;
        switch (b) {
            case 0:
                Point point = (Point) obj;
                point.getClass();
                b9jVar.k(new Point[]{point}, null);
                break;
            case 1:
                e9j.L(b9jVar, new double[]{((Number) obj).doubleValue()});
                break;
            default:
                Double horizontalAccuracy = ((Location) obj).getHorizontalAccuracy();
                if (horizontalAccuracy != null) {
                    double[] dArr = {horizontalAccuracy.doubleValue()};
                    saj sajVar = b9jVar.d;
                    if (sajVar != null) {
                        sajVar.f(Arrays.copyOf(dArr, 1));
                    }
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ to8(b9j b9jVar, byte b) {
        this.b = b;
        this.c = b9jVar;
    }
}
