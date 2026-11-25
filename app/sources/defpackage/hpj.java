package defpackage;

import android.content.Context;
import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import com.mapbox.maps.MapView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hpj {
    public final e6x a = al6.O(null);
    public final uhl b;
    public final uhl c;

    public hpj() {
        y9a y9aVar = y9a.b;
        vlf vlfVar = vlf.t;
        this.b = b.d(y9aVar, vlfVar);
        this.c = b.d(null, vlfVar);
    }

    public final void a(MapView mapView, yb2 yb2Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(397109361);
        isg.k(wceVar, yb2Var, new snc(yb2Var, this, mapView, null, (byte) 24));
        b(mapView, yb2Var, wceVar, (i & 896) | 72);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new cpj(this, mapView, yb2Var, i, (byte) 0);
    }

    public final void b(MapView mapView, yb2 yb2Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(498499934);
        isg.k(wceVar, yb2Var, new tzf(yb2Var, this, null, (byte) 25));
        isg.f(yb2Var, new fpj(yb2Var, this, mapView), wceVar);
        isg.f(yb2Var, new fpj(yb2Var, mapView, this), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new cpj(this, mapView, yb2Var, i, (byte) 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(yk6 yk6Var) {
        gpj gpjVar;
        if (yk6Var instanceof gpj) {
            gpjVar = (gpj) yk6Var;
            int i = gpjVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gpjVar.j = i - Level.ALL_INT;
            } else {
                gpjVar = new gpj(this, yk6Var);
            }
        } else {
            gpjVar = new gpj(this, yk6Var);
        }
        Object objM = gpjVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gpjVar.j;
        if (i2 == 0) {
            hzg.W(objM);
            w8b w8bVar = new w8b(this.a, (byte) 3);
            gpjVar.j = 1;
            objM = cn3.M(w8bVar, gpjVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objM);
        }
        Pair pair = (Pair) objM;
        uoj uojVarA = ((yb2) pair.c).a();
        Context context = ((MapView) pair.b).getContext();
        context.getClass();
        return uojVarA.a(context);
    }

    public final void d(MapView mapView, yb2 yb2Var) {
        Object next;
        uoj uojVarA = yb2Var.a();
        Context context = mapView.getContext();
        context.getClass();
        ArrayList arrayListO0 = CollectionsKt.O0(uojVarA.b(context, new gc2(false, 63)));
        Iterator it = arrayListO0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!c5q.B((wb2) next));
        wb2 wb2Var = (wb2) next;
        if (wb2Var != null) {
            arrayListO0.remove(wb2Var);
            uoj uojVarA2 = yb2Var.a();
            Context context2 = mapView.getContext();
            context2.getClass();
            String strA = uojVarA2.a(context2);
            String str = wb2Var.a;
            str.getClass();
            strA.getClass();
            arrayListO0.add(new wb2(str, strA));
        }
        ((nqw) this.b).setValue(CollectionsKt.M0(arrayListO0));
    }
}
