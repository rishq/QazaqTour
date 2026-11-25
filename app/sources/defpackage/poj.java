package defpackage;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.Style;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class poj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Style i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ poj(Style style, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = style;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Style style = this.i;
        switch (b) {
            case 0:
                return new poj(style, continuation, (byte) 0);
            default:
                return new poj(style, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((poj) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Style style = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                style.removeStyleSource("TERRAIN_SOURCE_ID");
                style.removeStyleLayer("SKY_LAYER");
                Value valueNullValue = Value.nullValue();
                valueNullValue.getClass();
                style.setStyleTerrain(valueNullValue);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (jq6.G(style, "TERRAIN_SOURCE_ID") == null) {
                    jq6.m(style, (kxr) qoj.c.getValue());
                }
                HashMap map = new HashMap();
                map.put("exaggeration", new skr("exaggeration", Double.valueOf(1.0d)));
                Unit unit = Unit.a;
                HashMap map2 = new HashMap();
                map2.put("source", new Value("TERRAIN_SOURCE_ID"));
                for (Map.Entry entry : map.entrySet()) {
                    map2.put(entry.getKey(), ((skr) entry.getValue()).c);
                }
                String error = style.setStyleTerrain(new Value((HashMap<String, Value>) map2)).getError();
                if (error != null) {
                    throw new MapboxStyleException("Set terrain failed: ".concat(error));
                }
                if (vbh.I(style, "SKY_LAYER") == null) {
                    py2 py2Var = new py2("SKY_LAYER", (byte) 8);
                    py2Var.g(new skr("sky-type", giw.a));
                    Unit unit2 = Unit.a;
                    py2Var.c(style, null);
                }
                return Unit.a;
        }
    }
}
