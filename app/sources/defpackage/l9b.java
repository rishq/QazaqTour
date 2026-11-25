package defpackage;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9b extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ opv i;
    public final /* synthetic */ double j;
    public final /* synthetic */ double k;
    public final /* synthetic */ lb10 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9b(opv opvVar, double d, double d2, lb10 lb10Var, Continuation continuation) {
        super(2, continuation);
        this.i = opvVar;
        this.j = d;
        this.k = d2;
        this.l = lb10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        l9b l9bVar = new l9b(this.i, this.j, this.k, this.l, continuation);
        l9bVar.h = obj;
        return l9bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((l9b) create((JsonObject) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        nje.a aVar;
        nje.b geometry;
        Object fctVar;
        JsonObject jsonObject = (JsonObject) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        String string = jsonObject.get(ContentType.Message.TYPE).toString();
        string.getClass();
        List features = ((nje) ((Gson) this.i.d).fromJson(string, nje.class)).getFeatures();
        if (features != null && (aVar = (nje.a) CollectionsKt.firstOrNull(features)) != null && (geometry = aVar.getGeometry()) != null) {
            try {
                ect ectVar = gct.c;
                nje.b.a aVar2 = geometry.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
                int i = aVar2 == null ? -1 : pje.a[aVar2.ordinal()];
                if (i == -1) {
                    fctVar = y9a.b;
                } else if (i == 1) {
                    List coordinates = geometry.getCoordinates();
                    if (coordinates == null || (fctVar = a.c(new oje(qje.c(coordinates)))) == null) {
                        throw new IllegalStateException("Polygon parsed with no coordinate set");
                    }
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    List coordinates2 = geometry.getCoordinates();
                    if (coordinates2 == null) {
                        throw new IllegalStateException("MultiPolygon parsed with no coordinate sets");
                    }
                    fctVar = qje.b(coordinates2);
                }
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            hzg.W(fctVar);
            List list = (List) fctVar;
            if (list != null) {
                List<List> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (List list3 : list2) {
                    list3.getClass();
                    arrayList.add(new fje(list3));
                }
                return new Pair(string, arrayList);
            }
        }
        ziq.h(rr4.w("No coordinates for isochrone at {", qt8.c(this.j), ",", qt8.c(this.k), "} at "), n3l.k(this.l.f()), " meters");
        return null;
    }
}
