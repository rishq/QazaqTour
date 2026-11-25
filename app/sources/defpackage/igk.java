package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapDebugOptions;
import com.mapbox.maps.QueriedFeature;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class igk {
    public static final List a = iz4.j(MapDebugOptions.COLLISION, MapDebugOptions.PARSE_STATUS, MapDebugOptions.TILE_BORDERS, MapDebugOptions.TIMESTAMPS);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(npj npjVar, l9d l9dVar, rk5 rk5Var, int i) {
        int i2;
        npj npjVar2;
        d9d d9dVar = l9dVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1030108829);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(npjVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(l9dVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean zH = wceVar.h(d9dVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = b.d(d9dVar, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            cso csoVarD0 = f6j.d0((d9d) uhlVar.getValue(), wceVar);
            boolean zH2 = wceVar.h(uhlVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new edc(uhlVar, (byte) 14);
                wceVar.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            function1.getClass();
            l9dVar.a = function1;
            long jC = vz4.c(l9dVar.c.c(wceVar), 0.6f);
            float f = csoVarD0.b;
            huh huhVar = huh.Ltr;
            npjVar2 = npjVar;
            npjVar2.a(null, new cso(ut3.Z(csoVarD0, huhVar) + 24.0f, f, ut3.Y(csoVarD0, huhVar), csoVarD0.d + 8.0f), null, jC, null, null, wceVar, (i2 << 18) & 3670016, 53);
        } else {
            npjVar2 = npjVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(npjVar2, l9dVar, i, HttpConstants.CR);
        }
    }

    public static final void b(l5k l5kVar, m9d m9dVar, rk5 rk5Var, int i) {
        int i2;
        l5k l5kVar2;
        d9d d9dVar = m9dVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1100723431);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l5kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 16;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(m9dVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean zH = wceVar.h(d9dVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = b.d(d9dVar, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            cso csoVarD0 = f6j.d0((d9d) uhlVar.getValue(), wceVar);
            boolean zH2 = wceVar.h(uhlVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new edc(uhlVar, b);
                wceVar.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            function1.getClass();
            m9dVar.a = function1;
            float f = csoVarD0.b;
            huh huhVar = huh.Ltr;
            l5kVar2 = l5kVar;
            l5kVar2.a(null, new cso(ut3.Z(csoVarD0, huhVar), f, ut3.Y(csoVarD0, huhVar), csoVarD0.d + 8.0f), null, wceVar, (i2 << 9) & 7168, 5);
        } else {
            l5kVar2 = l5kVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(l5kVar2, m9dVar, i, (byte) 15);
        }
    }

    public static final void c(x9k x9kVar, n9d n9dVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1371235501);
        if ((i & 6) == 0) {
            i2 = i | (wceVar2.h(x9kVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(n9dVar) ? 32 : 16;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(n9dVar.b, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new edc(uhlVar, (byte) 15);
                wceVar2.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            function1.getClass();
            n9dVar.a = function1;
            wceVar = wceVar2;
            x9kVar.a(null, f6j.d0((d9d) uhlVar.getValue(), wceVar2), null, 0L, 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0L, n9dVar.c, 0L, false, 0.0f, wceVar, 0, (i2 << 18) & 3670016, 63485);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(x9kVar, n9dVar, i, (byte) 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(obk obkVar, Point point, Function2 function2, yk6 yk6Var) {
        hgk hgkVar;
        if (yk6Var instanceof hgk) {
            hgkVar = (hgk) yk6Var;
            int i = hgkVar.k;
            if ((i & Level.ALL_INT) != 0) {
                hgkVar.k = i - Level.ALL_INT;
            } else {
                hgkVar = new hgk(yk6Var);
            }
        } else {
            hgkVar = new hgk(yk6Var);
        }
        Object objF = hgkVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = hgkVar.k;
        if (i2 == 0) {
            hzg.W(objF);
            hgkVar.h = point;
            hgkVar.i = function2;
            hgkVar.k = 1;
            objF = r6c.f(obkVar, point, null, hgkVar);
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function2 = hgkVar.i;
            point = hgkVar.h;
            hzg.W(objF);
        }
        QueriedFeature queriedFeature = (QueriedFeature) objF;
        Feature feature = queriedFeature != null ? queriedFeature.getFeature() : null;
        if (!r6c.d(feature) && !r6c.e(feature)) {
            function2.invoke(point, Boolean.valueOf(feature != null ? feature.hasProperty(p9d.Cluster.getKey()) : false));
        }
        return Unit.a;
    }
}
