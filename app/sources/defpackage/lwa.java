package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.ScreenCoordinate;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lwa implements f54 {
    public static final lwa b = new lwa(0);
    public static final lwa c = new lwa(1);
    public static final lwa d = new lwa(2);
    public static final lwa e = new lwa(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ lwa(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.f54
    public final boolean a(Serializable serializable, Object obj, Object[] objArr) {
        switch (this.a) {
            case 0:
                return sao.C(serializable, obj, objArr);
            case 1:
                return sao.C(serializable, obj, objArr);
            case 2:
                return sao.C(serializable, obj, objArr);
            case 3:
                return sao.C(serializable, obj, objArr);
            default:
                serializable.getClass();
                obj.getClass();
                objArr.getClass();
                return false;
        }
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Double d2 = (Double) obj;
                Double d3 = (Double) obj2;
                if (f == 1.0f) {
                    return d3;
                }
                if (f == 0.0f) {
                    return d2;
                }
                double dDoubleValue = d3.doubleValue();
                d2.getClass();
                double dDoubleValue2 = dDoubleValue - d2.doubleValue();
                if (dDoubleValue2 == 0.0d) {
                    return d2;
                }
                return Double.valueOf((((double) f) * dDoubleValue2) + d2.doubleValue());
            case 1:
                EdgeInsets edgeInsets = (EdgeInsets) obj;
                EdgeInsets edgeInsets2 = (EdgeInsets) obj2;
                if (edgeInsets2 == null) {
                    MapboxLogger.logW("Mbgl-CameraManager", "End edge insets are null (fraction: " + f + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                    edgeInsets2 = mwa.a;
                }
                if (f == 1.0f) {
                    return edgeInsets2;
                }
                if (edgeInsets == null) {
                    MapboxLogger.logW("Mbgl-CameraManager", "Start edge insets are null (fraction: " + f + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                    edgeInsets = mwa.a;
                }
                if (f != 0.0f) {
                    double top = edgeInsets2.getTop() - edgeInsets.getTop();
                    double left = edgeInsets2.getLeft() - edgeInsets.getLeft();
                    double bottom = edgeInsets2.getBottom() - edgeInsets.getBottom();
                    double right = edgeInsets2.getRight() - edgeInsets.getRight();
                    if (top != 0.0d || left != 0.0d || bottom != 0.0d || right != 0.0d) {
                        double d4 = f;
                        return new EdgeInsets((top * d4) + edgeInsets.getTop(), (left * d4) + edgeInsets.getLeft(), (bottom * d4) + edgeInsets.getBottom(), (d4 * right) + edgeInsets.getRight());
                    }
                }
                return edgeInsets;
            case 2:
                Point point = (Point) obj;
                Point point2 = (Point) obj2;
                if (f == 1.0f) {
                    return point2;
                }
                if (f == 0.0f) {
                    return point;
                }
                double dLongitude = point2.longitude() - point.longitude();
                double dLatitude = point2.latitude() - point.latitude();
                if (dLongitude == 0.0d && dLatitude == 0.0d) {
                    return point;
                }
                double d5 = f;
                return Point.fromLngLat((dLongitude * d5) + point.longitude(), (d5 * dLatitude) + point.latitude());
            case 3:
                ScreenCoordinate screenCoordinate = (ScreenCoordinate) obj;
                ScreenCoordinate screenCoordinate2 = (ScreenCoordinate) obj2;
                if (f == 1.0f) {
                    return screenCoordinate2;
                }
                if (f == 0.0f) {
                    return screenCoordinate;
                }
                double x = screenCoordinate2.getX() - screenCoordinate.getX();
                double y = screenCoordinate2.getY() - screenCoordinate.getY();
                if (x == 0.0d && y == 0.0d) {
                    return screenCoordinate;
                }
                double d6 = f;
                return new ScreenCoordinate((x * d6) + screenCoordinate.getX(), (d6 * y) + screenCoordinate.getY());
            default:
                return (ScreenCoordinate) mwa.c.evaluate(f, (ScreenCoordinate) obj, (ScreenCoordinate) obj2);
        }
    }
}
