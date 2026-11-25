package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.coroutine.MapFeatureQueryDelegateExtKt;
import com.mapbox.maps.interactions.FeatureState;
import com.mapbox.maps.interactions.FeaturesetFeature;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class obk {
    public static final fzq c = new fzq(va1.x, zoa.F, 19);
    public final e6x a;
    public final uhl b;

    public obk(GesturesSettings gesturesSettings) {
        Continuation continuation = null;
        e6x e6xVarO = al6.O(null);
        this.a = e6xVarO;
        this.b = b.d(gesturesSettings, vlf.t);
        byte b = 3;
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 7));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 8));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 9));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 10));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 11));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 12));
        ued.c(e6xVarO, new n8d(b, continuation, HttpConstants.CR));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 14));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 15));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 1));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 2));
        ued.c(e6xVarO, new n8d(b, continuation, b));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 4));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 5));
        ued.c(e6xVarO, new n8d(b, continuation, (byte) 6));
    }

    public final void a(MapboxMap mapboxMap, rk5 rk5Var, int i) {
        mapboxMap.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-835881013);
        b(mapboxMap, wceVar, (i & SyslogConstants.LOG_ALERT) | 8);
        isg.f(Unit.a, new d81(this, mapboxMap, (byte) 12), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new kbk(this, mapboxMap, i, (byte) 0);
    }

    public final void b(MapboxMap mapboxMap, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2125675165);
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(this);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new mng(this, (byte) 7);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        mapboxMap.gesturesPlugin((Function1) objO0);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new kbk(this, mapboxMap, i, (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(Point point, yk6 yk6Var) {
        lbk lbkVar;
        if (yk6Var instanceof lbk) {
            lbkVar = (lbk) yk6Var;
            int i = lbkVar.k;
            if ((i & Level.ALL_INT) != 0) {
                lbkVar.k = i - Level.ALL_INT;
            } else {
                lbkVar = new lbk(this, yk6Var);
            }
        } else {
            lbkVar = new lbk(this, yk6Var);
        }
        Object objM = lbkVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lbkVar.k;
        if (i2 == 0) {
            hzg.W(objM);
            w8b w8bVar = new w8b(this.a, (byte) 3);
            lbkVar.h = point;
            lbkVar.k = 1;
            objM = cn3.M(w8bVar, lbkVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            point = lbkVar.h;
            hzg.W(objM);
        }
        return ((MapboxMap) objM).pixelForCoordinate(point);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(RenderedQueryGeometry renderedQueryGeometry, RenderedQueryOptions renderedQueryOptions, yk6 yk6Var) {
        mbk mbkVar;
        if (yk6Var instanceof mbk) {
            mbkVar = (mbk) yk6Var;
            int i = mbkVar.l;
            if ((i & Level.ALL_INT) != 0) {
                mbkVar.l = i - Level.ALL_INT;
            } else {
                mbkVar = new mbk(this, yk6Var);
            }
        } else {
            mbkVar = new mbk(this, yk6Var);
        }
        Object objM = mbkVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mbkVar.l;
        if (i2 == 0) {
            hzg.W(objM);
            w8b w8bVar = new w8b(this.a, (byte) 3);
            mbkVar.h = renderedQueryGeometry;
            mbkVar.i = renderedQueryOptions;
            mbkVar.l = 1;
            objM = cn3.M(w8bVar, mbkVar);
            if (objM != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objM);
                return objM;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        renderedQueryOptions = mbkVar.i;
        renderedQueryGeometry = mbkVar.h;
        hzg.W(objM);
        mbkVar.h = null;
        mbkVar.i = null;
        mbkVar.l = 2;
        Object objQueryRenderedFeatures = MapFeatureQueryDelegateExtKt.queryRenderedFeatures((uzj) objM, renderedQueryGeometry, renderedQueryOptions, mbkVar);
        return objQueryRenderedFeatures == vo6Var ? vo6Var : objQueryRenderedFeatures;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(FeaturesetFeature featuresetFeature, FeatureState featureState, yk6 yk6Var) {
        nbk nbkVar;
        if (yk6Var instanceof nbk) {
            nbkVar = (nbk) yk6Var;
            int i = nbkVar.l;
            if ((i & Level.ALL_INT) != 0) {
                nbkVar.l = i - Level.ALL_INT;
            } else {
                nbkVar = new nbk(this, yk6Var);
            }
        } else {
            nbkVar = new nbk(this, yk6Var);
        }
        Object objM = nbkVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nbkVar.l;
        if (i2 == 0) {
            hzg.W(objM);
            w8b w8bVar = new w8b(this.a, (byte) 3);
            nbkVar.h = featuresetFeature;
            nbkVar.i = featureState;
            nbkVar.l = 1;
            objM = cn3.M(w8bVar, nbkVar);
            if (objM != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objM);
                return objM;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        featureState = nbkVar.i;
        featuresetFeature = nbkVar.h;
        hzg.W(objM);
        nbkVar.h = featuresetFeature;
        nbkVar.i = featureState;
        nbkVar.l = 2;
        d74 d74Var = new d74(1, ozg.b(nbkVar));
        d74Var.q();
        byte b = 8;
        d74Var.i(new mng(((MapboxMap) objM).setFeatureState((FeaturesetFeature<FeatureState>) featuresetFeature, featureState, new ecf(d74Var, b)), b));
        Object objO = d74Var.o();
        return objO == vo6Var ? vo6Var : objO;
    }

    public obk() {
        gle gleVar = new gle();
        Unit unit = Unit.a;
        this(gleVar.a());
    }
}
