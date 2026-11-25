package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.maps.MapboxLogger;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ziq implements h4e, qdr, f7c, x3e, Expected.Action, ga3 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ziq(byte b) {
        this.b = b;
    }

    public static /* synthetic */ void d() {
        throw new Error();
    }

    public static /* synthetic */ void e(int i, int i2, Object obj, String str) {
        throw new IllegalStateException(str + i + obj + i2);
    }

    public static /* synthetic */ void h(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString().toString());
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        q2t q2tVar = (q2t) obj;
        t2t t2tVar = (t2t) obj2;
        q2tVar.getClass();
        t2tVar.getClass();
        if (t2tVar instanceof s2t) {
            if (q2tVar instanceof o2t) {
                s2t s2tVar = (s2t) t2tVar;
                return new o2t(CollectionsKt.t0(((o2t) q2tVar).a, new Pair(Integer.valueOf(s2tVar.a), Integer.valueOf(s2tVar.b))));
            }
            if (q2tVar instanceof p2t) {
                s2t s2tVar2 = (s2t) t2tVar;
                return new o2t(a.c(new Pair(Integer.valueOf(s2tVar2.a), Integer.valueOf(s2tVar2.b))));
            }
            k530.a();
            return null;
        }
        if (!(t2tVar instanceof r2t)) {
            return new o2t(y9a.b);
        }
        if (q2tVar instanceof o2t) {
            return new p2t(((o2t) q2tVar).a);
        }
        if (q2tVar instanceof p2t) {
            return new p2t(y9a.b);
        }
        k530.a();
        return null;
    }

    @Override // defpackage.qdr
    public String b(String str) {
        str.getClass();
        return null;
    }

    @Override // defpackage.f7c
    public c7c[] c() {
        return new c7c[]{new oor()};
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        String str = (String) obj;
        str.getClass();
        MapboxLogger.logE("RainStateApplier", "Failed to add rain: ".concat(str));
    }

    public /* synthetic */ ziq(Function1 function1, byte b) {
        this.b = b;
    }

    @Override // defpackage.h4e
    public Object apply(Object obj) {
        switch (this.b) {
            case 8:
                return iar.b;
            case 16:
                obj.getClass();
                return (ddw) obj;
            default:
                return obj;
        }
    }
}
