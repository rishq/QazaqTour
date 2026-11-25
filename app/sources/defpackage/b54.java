package defpackage;

import com.alltrails.alltrails.ui.map.util.state.ManualCameraMode$Bounds;
import com.alltrails.alltrails.ui.map.util.state.ManualCameraMode$Location;
import com.mapbox.maps.CoordinateBounds;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b54 implements Function2 {
    public static final b54 c = new b54(0);
    public static final b54 d = new b54(1);
    public static final b54 e = new b54(2);
    public final /* synthetic */ byte b;

    public /* synthetic */ b54(byte b) {
        this.b = b;
    }

    public jrj a(jrj jrjVar, f44 f44Var) {
        Double dValueOf = Double.valueOf(11.0d);
        Double dValueOf2 = Double.valueOf(0.0d);
        jrjVar.getClass();
        Double d2 = jrjVar.g;
        f44Var.getClass();
        if (f44Var instanceof d44) {
            d44 d44Var = (d44) f44Var;
            return jrj.a(jrjVar, null, null, null, jrjVar.a, jrjVar.b, dValueOf, null, null, null, null, d44Var, d44Var, false, false, false, false, false, 520647);
        }
        if (f44Var instanceof e44) {
            e44 e44Var = (e44) f44Var;
            return jrj.a(jrjVar, null, null, null, jrjVar.a, jrjVar.b, dValueOf, jrjVar.c, null, null, null, e44Var, e44Var, false, false, false, false, false, 520583);
        }
        if (!(f44Var instanceof y34)) {
            if (f44Var instanceof z34) {
                z34 z34Var = (z34) f44Var;
                return jrj.a(jrjVar, null, null, null, null, null, null, null, null, null, z34Var.a, z34Var, null, false, false, false, false, false, 522631);
            }
            if (f44Var instanceof a44) {
                a44 a44Var = (a44) f44Var;
                double dC = a44Var.c();
                return jrj.a(jrjVar, null, null, null, null, null, null, Double.valueOf(dC), Double.valueOf(45.0d), null, a44Var.d(), a44Var, null, false, false, false, false, false, 522503);
            }
            if (f44Var instanceof b44) {
                return jrj.a(jrjVar, null, null, null, null, null, null, dValueOf2, null, null, null, (b44) f44Var, null, false, false, false, false, false, 522687);
            }
            if (f44Var instanceof x34) {
                return jrj.a(jrjVar, null, null, null, jrjVar.a, jrjVar.b, null, null, null, null, null, x34.a, null, false, false, false, false, false, 523239);
            }
            k530.a();
            return null;
        }
        y34 y34Var = (y34) f44Var;
        ooj oojVar = y34Var.a;
        if (Intrinsics.f(oojVar, moj.b) || Intrinsics.f(oojVar, noj.b)) {
            return jrj.a(jrjVar, null, null, null, null, null, null, null, null, null, null, f44Var, null, false, false, false, false, false, 523263);
        }
        if (!(oojVar instanceof ManualCameraMode$Location)) {
            if (!(oojVar instanceof ManualCameraMode$Bounds)) {
                k530.a();
                return null;
            }
            ManualCameraMode$Bounds manualCameraMode$Bounds = (ManualCameraMode$Bounds) oojVar;
            CoordinateBounds coordinateBounds = manualCameraMode$Bounds.b;
            if (!manualCameraMode$Bounds.c) {
                dValueOf2 = d2;
            }
            return jrj.a(jrjVar, null, null, null, null, null, null, dValueOf2, null, null, coordinateBounds, y34Var, null, false, false, false, false, false, 522631);
        }
        ManualCameraMode$Location manualCameraMode$Location = (ManualCameraMode$Location) oojVar;
        if (manualCameraMode$Location.c <= 0.0d) {
            double dLatitude = manualCameraMode$Location.b.latitude();
            double dLongitude = ((ManualCameraMode$Location) oojVar).b.longitude();
            if (!((ManualCameraMode$Location) oojVar).d) {
                dValueOf2 = d2;
            }
            return jrj.a(jrjVar, null, null, null, Double.valueOf(dLatitude), Double.valueOf(dLongitude), null, dValueOf2, null, null, null, y34Var, null, false, false, false, false, false, 522663);
        }
        double dLatitude2 = manualCameraMode$Location.b.latitude();
        double dLongitude2 = ((ManualCameraMode$Location) oojVar).b.longitude();
        ManualCameraMode$Location manualCameraMode$Location2 = (ManualCameraMode$Location) oojVar;
        double d3 = manualCameraMode$Location2.c;
        if (!manualCameraMode$Location2.d) {
            dValueOf2 = d2;
        }
        return jrj.a(jrjVar, null, null, null, Double.valueOf(dLatitude2), Double.valueOf(dLongitude2), Double.valueOf(d3), dValueOf2, null, null, null, y34Var, null, false, false, false, false, false, 522631);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                return a((jrj) obj, (f44) obj2);
            case 1:
                jrj jrjVar = (jrj) obj;
                f44 f44Var = (f44) obj2;
                Double dValueOf = Double.valueOf(17.0d);
                jrjVar.getClass();
                f44Var.getClass();
                switch (jg3.v(f44Var)) {
                    case 0:
                        d44 d44Var = (d44) f44Var;
                        return jrj.a(jrjVar, null, null, null, jrjVar.a, jrjVar.b, dValueOf, null, null, null, null, d44Var, d44Var, false, false, false, false, false, 520647);
                    case 1:
                        e44 e44Var = (e44) f44Var;
                        return jrj.a(jrjVar, null, null, null, jrjVar.a, jrjVar.b, dValueOf, jrjVar.c, Double.valueOf(jrjVar.q ? 45.0d : 0.0d), null, null, e44Var, e44Var, false, false, false, false, false, 520455);
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return c.a(jrjVar, f44Var);
                    default:
                        k530.a();
                        return null;
                }
            default:
                long j = ((vz4) obj2).a;
                return j == 16 ? Boolean.FALSE : Integer.valueOf(uq50.g0(j));
        }
    }
}
