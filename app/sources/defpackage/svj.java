package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.EdgeInsets;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class svj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ gxj j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ svj(gxj gxjVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = gxjVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        gxj gxjVar = this.j;
        switch (b) {
            case 0:
                svj svjVar = new svj(gxjVar, continuation, (byte) 0);
                svjVar.i = obj;
                return svjVar;
            case 1:
                svj svjVar2 = new svj(gxjVar, continuation, (byte) 1);
                svjVar2.i = obj;
                return svjVar2;
            default:
                svj svjVar3 = new svj(gxjVar, continuation, (byte) 2);
                svjVar3.i = obj;
                return svjVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((svj) create((jrj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((svj) create((arj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((svj) create((qvj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        Double d;
        Object value;
        Double pitch;
        byte b = this.h;
        gxj gxjVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                jrj jrjVar = (jrj) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dgh[] dghVarArr = gxj.M1;
                CoordinateBounds coordinateBounds = jrjVar.j;
                Double d2 = jrjVar.d;
                Double d3 = jrjVar.g;
                Double d4 = jrjVar.h;
                u7k u7kVar = jrjVar.i;
                if (coordinateBounds != null) {
                    CameraOptions.Builder builder = new CameraOptions.Builder();
                    if (u7kVar != null) {
                        builder.padding(new EdgeInsets(u7kVar.b, u7kVar.a, u7kVar.d, u7kVar.c));
                    }
                    if (d4 != null) {
                        builder.pitch(Double.valueOf(d4.doubleValue()));
                    }
                    if (d3 != null) {
                        builder.bearing(Double.valueOf(d3.doubleValue()));
                    }
                    pair = new Pair(builder.build(), jrjVar.j);
                } else {
                    CameraOptions.Builder builder2 = new CameraOptions.Builder();
                    if (d2 != null && (d = jrjVar.e) != null) {
                        builder2.center(Point.fromLngLat(d.doubleValue(), d2.doubleValue()));
                    }
                    Double d5 = jrjVar.f;
                    if (d5 != null) {
                        builder2.zoom(Double.valueOf(d5.doubleValue()));
                    }
                    if (d3 != null) {
                        builder2.bearing(Double.valueOf(d3.doubleValue()));
                    }
                    if (d4 != null) {
                        builder2.pitch(Double.valueOf(d4.doubleValue()));
                    }
                    if (u7kVar != null) {
                        builder2.padding(new EdgeInsets(u7kVar.b, u7kVar.a, u7kVar.d, u7kVar.c));
                    }
                    pair = new Pair(builder2.build(), null);
                }
                CameraOptions cameraOptions = (CameraOptions) pair.b;
                CoordinateBounds coordinateBounds2 = (CoordinateBounds) pair.c;
                e6x e6xVar = gxjVar.I;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, hxj.a((hxj) value, false, null, null, cameraOptions, coordinateBounds2, null, ((cameraOptions == null || (pitch = cameraOptions.getPitch()) == null) ? 0.0d : pitch.doubleValue()) == 0.0d, jrjVar.k.a(), null, 1575)));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dgh[] dghVarArr2 = gxj.M1;
                break;
            default:
                qvj qvjVar = (qvj) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                gxjVar.J6(new pqj(qvjVar.a, qvjVar.b));
                break;
        }
        return Unit.a;
    }
}
