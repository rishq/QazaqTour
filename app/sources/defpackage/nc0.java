package defpackage;

import android.animation.ValueAnimator;
import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.plugins.AnalyticsConnectorPlugin;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.threading.AnimationThreadController;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nc0 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nc0(Object obj, Object obj2, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList;
        civ civVarB;
        bvh bvhVar;
        byte b = 0;
        switch (this.h) {
            case 0:
                jc0 jc0Var = ((AnalyticsConnectorPlugin) this.i).d;
                if (jc0Var == null) {
                    Intrinsics.l("connector");
                    throw null;
                }
                rt60 rt60Var = jc0Var.b;
                mc0 mc0Var = new mc0((WeakReference) this.j, b);
                synchronized (rt60Var.b) {
                    rt60Var.c = mc0Var;
                    arrayList = new ArrayList();
                    ((ArrayBlockingQueue) rt60Var.d).drainTo(arrayList);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    mc0Var.invoke((ry0) it.next());
                }
                return Unit.a;
            case 1:
                g41 g41Var = (g41) this.j;
                oyu oyuVar = (oyu) this.i;
                byu byuVar = oyuVar.f;
                byu byuVar2 = oyuVar.g;
                Float f = oyuVar.d;
                Float f2 = oyuVar.e;
                float fFloatValue = (byuVar == null || f == null) ? 0.0f : ((Number) byuVar.a.invoke()).floatValue() - f.floatValue();
                float fFloatValue2 = (byuVar2 == null || f2 == null) ? 0.0f : ((Number) byuVar2.a.invoke()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iA = g41Var.A(oyuVar.b);
                    eiv eivVar = (eiv) g41Var.s().b(g41Var.l);
                    if (eivVar != null) {
                        try {
                            b8 b8Var = g41Var.n;
                            if (b8Var != null) {
                                b8Var.a.setBoundsInScreen(g41Var.k(eivVar));
                                Unit unit = Unit.a;
                            }
                        } catch (IllegalStateException unused) {
                            Unit unit2 = Unit.a;
                        }
                    }
                    eiv eivVar2 = (eiv) g41Var.s().b(g41Var.m);
                    if (eivVar2 != null) {
                        try {
                            b8 b8Var2 = g41Var.o;
                            if (b8Var2 != null) {
                                b8Var2.a.setBoundsInScreen(g41Var.k(eivVar2));
                                Unit unit3 = Unit.a;
                            }
                        } catch (IllegalStateException unused2) {
                            Unit unit4 = Unit.a;
                        }
                    }
                    g41Var.e.invalidate();
                    eiv eivVar3 = (eiv) g41Var.s().b(iA);
                    if (eivVar3 != null && (civVarB = eivVar3.b()) != null && (bvhVar = civVarB.c) != null) {
                        if (byuVar != null) {
                            g41Var.q.i(iA, byuVar);
                        }
                        if (byuVar2 != null) {
                            g41Var.r.i(iA, byuVar2);
                        }
                        g41Var.w(bvhVar);
                    }
                    break;
                }
                if (byuVar != null) {
                    oyuVar.d = (Float) byuVar.a.invoke();
                }
                if (byuVar2 != null) {
                    oyuVar.e = (Float) byuVar2.a.invoke();
                }
                return Unit.a;
            case 2:
                ((gt3) this.i).s.invoke((jt3) this.j);
                return Unit.a;
            case 3:
                z04 z04Var = (z04) this.j;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.i;
                for (ValueAnimator valueAnimator : valueAnimatorArr) {
                    if (!(valueAnimator instanceof e14)) {
                        MapboxLogger.logW("Mbgl-CameraManager", "All animators must be CameraAnimator's to be registered!");
                        return Unit.a;
                    }
                    AnimationThreadController.INSTANCE.postOnAnimatorThread(new nc0((e14) valueAnimator, z04Var, (byte) 4));
                }
                HashSet hashSet = z04Var.b;
                ArrayList arrayList2 = new ArrayList(valueAnimatorArr.length);
                int length = valueAnimatorArr.length;
                while (b < length) {
                    ValueAnimator valueAnimator2 = valueAnimatorArr[b];
                    valueAnimator2.getClass();
                    arrayList2.add((e14) valueAnimator2);
                    b++;
                }
                hashSet.addAll(arrayList2);
                return Unit.a;
            case 4:
                ((e14) this.i).i(new t04((z04) this.j, b));
                return Unit.a;
            case 5:
                r86 r86Var = ((n76) this.i).a;
                m76 m76Var = (m76) this.j;
                synchronized (r86Var.c) {
                    if (r86Var.d.remove(m76Var) && r86Var.d.isEmpty()) {
                        r86Var.d();
                    }
                    break;
                }
                return Unit.a;
            case 6:
                StringBuilder sb = new StringBuilder("Evaluating flags ");
                ArrayList arrayList3 = (ArrayList) this.i;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((sva) it2.next()).a);
                }
                sb.append(arrayList4);
                sb.append(" with context ");
                sb.append((jva) this.j);
                sb.append(CoreConstants.DOT);
                return sb.toString();
            case 7:
                return "Evaluating flag " + ((sva) this.i) + " with target " + ((nva) this.j) + CoreConstants.DOT;
            case 8:
                return "Flag evaluation returned result " + ((els) this.i).b + " on segment " + ((vva) this.j) + CoreConstants.DOT;
            case 9:
                return (String) doy.d(((MapboxStyleManager) this.i).getStyleLayerProperty((String) this.j, "source"));
            case 10:
                Function1 function1 = (Function1) this.i;
                rdt rdtVar = w4n.O;
                function1.invoke(rdtVar);
                w4n w4nVar = (w4n) this.j;
                boolean zF = Intrinsics.f(w4nVar.E, rdtVar.p);
                boolean z = w4nVar.F;
                boolean z2 = rdtVar.q;
                boolean z3 = z != z2;
                if (!zF || z3) {
                    w4nVar.E = rdtVar.p;
                    w4nVar.F = z2;
                    if (w4nVar.G && (z3 || (z2 && !zF))) {
                        w4nVar.p.G();
                    }
                }
                w4nVar.G = true;
                rdtVar.x = rdtVar.p.a(rdtVar.s, rdtVar.u, rdtVar.t);
                return Unit.a;
            case 11:
                ValueAnimator valueAnimator3 = (ValueAnimator) this.i;
                Object animatedValue = valueAnimator3.getAnimatedValue();
                npr nprVar = (npr) this.j;
                nprVar.c(animatedValue, valueAnimator3.getAnimatedFraction());
                Function1 function2 = nprVar.b;
                if (function2 != null) {
                    function2.invoke(animatedValue);
                }
                return Unit.a;
            case 12:
                ((b2) this.i).removeOnAttachStateChangeListener((wj20) this.j);
                return Unit.a;
            default:
                ((m7i) this.i).c((yj20) this.j);
                return Unit.a;
        }
    }
}
