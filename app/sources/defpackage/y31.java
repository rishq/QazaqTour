package defpackage;

import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.ScreenCoordinate;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y31 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y31(Object obj, byte b) {
        super(1);
        this.h = b;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        screenCoordinate = null;
        ScreenCoordinate screenCoordinate = null;
        switch (this.h) {
            case 0:
                Function0 function0 = (Function0) obj;
                a41 a41Var = (a41) this.i;
                a41Var.getUncaughtExceptionHandler$ui();
                Handler handler = a41Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = a41Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new x31(function0, (byte) 0));
                    }
                }
                return Unit.a;
            case 1:
                ((bvh) this.i).c0((j39) obj);
                return Unit.a;
            case 2:
                idq idqVar = (idq) obj;
                ArrayList arrayList = (ArrayList) this.i;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    idqVar.h((jdq) arrayList.get(i), 0, 0, 0.0f);
                }
                return Unit.a;
            case 3:
                ze1 ze1Var = (ze1) obj;
                float f = ze1Var.b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = ze1Var.c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = ze1Var.d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = ze1Var.a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new vz4(vz4.b(uq50.a(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, j05.x), (h05) this.i));
            case 4:
                kag kagVar = (kag) obj;
                kagVar.getClass();
                fzq fzqVar = (fzq) this.i;
                lcj lcjVar = new lcj(kagVar);
                synchronized (fzqVar.c) {
                    fzqVar.d = lcjVar;
                    fzqVar.c.notifyAll();
                }
                return Unit.a;
            case 5:
                ((IOException) obj).getClass();
                yh9 yh9Var = (yh9) this.i;
                byte[] bArr = ua20.a;
                yh9Var.k = true;
                return Unit.a;
            case 6:
                gle gleVar = (gle) obj;
                gleVar.getClass();
                TypedArray typedArray = (TypedArray) this.i;
                gleVar.a = typedArray.getBoolean(43, true);
                gleVar.b = typedArray.getBoolean(39, true);
                gleVar.c = typedArray.getBoolean(45, true);
                gleVar.d = typedArray.getBoolean(47, true);
                gleVar.e = typedArray.getBoolean(40, true);
                lyu lyuVar = lyu.values()[typedArray.getInt(46, lyu.HORIZONTAL_AND_VERTICAL.ordinal())];
                lyuVar.getClass();
                gleVar.f = lyuVar;
                gleVar.g = typedArray.getBoolean(31, true);
                gleVar.h = typedArray.getBoolean(32, true);
                gleVar.i = typedArray.getBoolean(41, true);
                if (typedArray.hasValue(33) && typedArray.hasValue(34)) {
                    screenCoordinate = new ScreenCoordinate(typedArray.getFloat(33, 0.0f), typedArray.getFloat(34, 0.0f));
                }
                gleVar.j = screenCoordinate;
                gleVar.k = typedArray.getBoolean(38, true);
                gleVar.l = typedArray.getBoolean(42, true);
                gleVar.m = typedArray.getBoolean(44, true);
                gleVar.n = typedArray.getBoolean(36, true);
                gleVar.o = typedArray.getBoolean(35, true);
                gleVar.p = typedArray.getFloat(48, 1.0f);
                gleVar.q = typedArray.getBoolean(37, true);
                return Unit.a;
            case 7:
                MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) obj;
                mapboxStyleManager.getClass();
                ((fle) this.i).g = mapboxStyleManager;
                return Unit.a;
            case 8:
                tke tkeVar = (tke) obj;
                tkeVar.getClass();
                o5o o5oVar = (o5o) this.i;
                o5oVar.getClass();
                ((fle) tkeVar).n.add(o5oVar);
                return Unit.a;
            case 9:
                tke tkeVar2 = (tke) obj;
                tkeVar2.getClass();
                u5o u5oVar = (u5o) this.i;
                u5oVar.getClass();
                ((fle) tkeVar2).q.add(u5oVar);
                return Unit.a;
            case 10:
                tke tkeVar3 = (tke) obj;
                tkeVar3.getClass();
                l6o l6oVar = (l6o) this.i;
                l6oVar.getClass();
                ((fle) tkeVar3).r.add(l6oVar);
                return Unit.a;
            case 11:
                tke tkeVar4 = (tke) obj;
                tkeVar4.getClass();
                n6o n6oVar = (n6o) this.i;
                n6oVar.getClass();
                ((fle) tkeVar4).s.add(n6oVar);
                return Unit.a;
            case 12:
                tke tkeVar5 = (tke) obj;
                tkeVar5.getClass();
                p6o p6oVar = (p6o) this.i;
                p6oVar.getClass();
                ((fle) tkeVar5).t.add(p6oVar);
                return Unit.a;
            case 13:
                if (b1f.b.compareAndSet(false, true)) {
                    ((sm3) this.i).mo44trySendJP2dKIU(Unit.a);
                }
                return Unit.a;
            case 14:
                sb20 sb20Var = (sb20) obj;
                x7f x7fVar = (x7f) this.i;
                x7fVar.g(sb20Var);
                Function1 function1 = x7fVar.i;
                if (function1 != null) {
                    function1.invoke(sb20Var);
                }
                return Unit.a;
            case 15:
                ((dmj) obj).getClass();
                return this.i;
            case 16:
                ((cil) this.i).c((m7l) obj);
                return Boolean.TRUE;
            case 17:
                jiv.k((miv) obj, ((put) this.i).a);
                return Unit.a;
            case 18:
                rdt rdtVar = (rdt) obj;
                hcw hcwVar = (hcw) this.i;
                rdtVar.s(hcwVar.p);
                rdtVar.v(hcwVar.q);
                rdtVar.c(hcwVar.r);
                rdtVar.B(0.0f);
                rdtVar.C(0.0f);
                rdtVar.w(hcwVar.s);
                rdtVar.i(0.0f);
                rdtVar.n(0.0f);
                rdtVar.r(hcwVar.t);
                float f8 = hcwVar.u;
                if (rdtVar.n != f8) {
                    rdtVar.b |= 2048;
                    rdtVar.n = f8;
                }
                rdtVar.A(hcwVar.v);
                rdtVar.x(hcwVar.w);
                rdtVar.f(hcwVar.x);
                rdtVar.h(null);
                rdtVar.d(hcwVar.y);
                rdtVar.y(hcwVar.z);
                rdtVar.g(hcwVar.A);
                byte b = hcwVar.B;
                if (rdtVar.w != b) {
                    rdtVar.b |= 524288;
                    rdtVar.w = b;
                }
                return Unit.a;
            default:
                Throwable th = (Throwable) obj;
                swx swxVar = (swx) this.i;
                d74 d74Var = swxVar.d;
                if (d74Var != null) {
                    d74Var.cancel(th);
                }
                swxVar.d = null;
                return Unit.a;
        }
    }
}
