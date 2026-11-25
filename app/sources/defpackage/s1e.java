package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.amplitude.core.platform.InterfaceSignalProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s1e extends yv2 {
    public final u61 i;
    public final x1e j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1e(Window.Callback callback, View view, String str, y61 y61Var, List list, zgj zgjVar, u61 u61Var, x1e x1eVar) {
        super(callback, view, str, y61Var, list, zgjVar, u61Var);
        list.getClass();
        zgjVar.getClass();
        this.i = u61Var;
        this.j = x1eVar;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x016d A[Catch: all -> 0x0145, TryCatch #1 {all -> 0x0145, blocks: (B:40:0x00ff, B:42:0x0109, B:44:0x0137, B:46:0x013d, B:56:0x0163, B:58:0x016d, B:60:0x01e5, B:59:0x019f, B:50:0x014a), top: B:108:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:59:0x019f A[Catch: all -> 0x0145, TryCatch #1 {all -> 0x0145, blocks: (B:40:0x00ff, B:42:0x0109, B:44:0x0137, B:46:0x013d, B:56:0x0163, B:58:0x016d, B:60:0x01e5, B:59:0x019f, B:50:0x014a), top: B:108:0x00ff }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [u7h] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [v1e] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5, types: [x1e] */
    /* JADX WARN: Type inference failed for: r7v7, types: [x1e] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.yv2, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ?? r7;
        ?? r10;
        String str;
        y1x y1xVar;
        ?? r2;
        v1e v1eVar;
        y1x y1xVarE0;
        ?? r0;
        ?? r11;
        ?? r8;
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent != null && this.j != null && motionEvent.getAction() == 1) {
            xv2 xv2VarH = this.i.i.h();
            List list = xv2VarH.e;
            ivg ivgVar = ivg.a;
            ?? r12 = 0;
            y1x y1xVar2 = null;
            r12 = 0;
            if (!list.contains(ivgVar) && !xv2VarH.e.contains(gvg.a)) {
                this.h = null;
                return zDispatchTouchEvent;
            }
            View view = (View) this.g.get();
            if (view == null) {
                this.e.error("DecorView is null in handleFrustrationInteraction()");
                return zDispatchTouchEvent;
            }
            fn20 fn20VarS = this.h;
            if (fn20VarS != null) {
                this.h = null;
            } else {
                fn20VarS = f9j.s(this.e, en20.Clickable, view, this.d, new Pair(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY())));
                if (fn20VarS == null) {
                    this.e.debug("Unable to find click target for frustration interaction");
                    return zDispatchTouchEvent;
                }
            }
            fn20 fn20Var = fn20VarS;
            if (fn20Var.i && fn20Var.j) {
                this.e.debug("Ignoring all frustration interactions for target: " + fn20Var.b);
                return zDispatchTouchEvent;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            System.currentTimeMillis();
            String str2 = fn20Var.b;
            w1e w1eVar = new w1e(str2, fn20Var.c, fn20Var.d, fn20Var.e, fn20Var.g, fn20Var.h);
            x1e x1eVar = this.j;
            if (x1eVar != null) {
                String str3 = this.c;
                long jCurrentTimeMillis = System.currentTimeMillis();
                System.currentTimeMillis();
                if (!x1eVar.c.i.h().e.contains(ivgVar)) {
                    zDispatchTouchEvent = zDispatchTouchEvent;
                    r7 = x1eVar;
                } else if (fn20Var.i) {
                    zDispatchTouchEvent = zDispatchTouchEvent;
                    x1eVar.b.debug("Skipping rage click processing for ignored target: " + str2);
                    r7 = x1eVar;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append('_');
                    float f = x1eVar.d;
                    sb.append((int) (x / f));
                    sb.append('_');
                    sb.append((int) (y / f));
                    String string = sb.toString();
                    synchronized (x1eVar.f) {
                        try {
                            v1e v1eVar2 = (v1e) x1eVar.i.get(string);
                            if (v1eVar2 != null) {
                                t1e t1eVar = (t1e) CollectionsKt.d0(v1eVar2.g);
                                float f2 = t1eVar.a;
                                float f3 = t1eVar.b;
                                PointF pointF = new PointF(x, y);
                                str = str3;
                                PointF pointF2 = new PointF(f2, f3);
                                if (PointF.length(pointF.x - pointF2.x, pointF.y - pointF2.y) <= x1eVar.d) {
                                    v1e v1eVarA = x1eVar.a(string, v1eVar2, jCurrentTimeMillis);
                                    if (v1eVarA != null) {
                                        y1xVar = v1eVarA.j;
                                        v1eVarA.j = null;
                                        r2 = v1eVarA;
                                        y1xVar2 = null;
                                    } else {
                                        y1xVar2 = null;
                                    }
                                } else {
                                    x1eVar.i.remove(string);
                                    y1xVar = v1eVar2.j;
                                    y1xVar2 = null;
                                    y1xVar2 = null;
                                    v1eVar2.j = null;
                                    r2 = v1eVar2.c >= 4 ? v1eVar2 : 0;
                                }
                                v1eVar = (v1e) x1eVar.i.get(string);
                                if (v1eVar != null) {
                                    v1eVar.c++;
                                    v1eVar.b = jCurrentTimeMillis;
                                    v1eVar.g.add(new t1e(x, y, jCurrentTimeMillis));
                                    y1x y1xVar3 = v1eVar.j;
                                    va0 va0Var = x1eVar.a;
                                    y1xVarE0 = ln1.e0(va0Var.c, va0Var.d, yo6.LAZY, new z1c((Object) x1eVar, (Object) string, (Object) v1eVar, (Continuation) y1xVar2, (byte) 11));
                                    v1eVar.j = y1xVarE0;
                                    r11 = y1xVar2;
                                    r0 = y1xVar3;
                                    r8 = x1eVar;
                                } else {
                                    y1x y1xVar4 = y1xVar;
                                    v1e v1eVar3 = new v1e(jCurrentTimeMillis, jCurrentTimeMillis, x, y, w1eVar, iz4.l(new t1e(x, y, jCurrentTimeMillis)), fn20Var, str);
                                    x1eVar.i.put(string, v1eVar3);
                                    va0 va0Var2 = x1eVar.a;
                                    x1e x1eVar2 = x1eVar;
                                    y1x y1xVar5 = y1xVar2;
                                    y1x y1xVarE1 = ln1.e0(va0Var2.c, va0Var2.d, yo6.LAZY, new z1c((Object) x1eVar2, (Object) string, (Object) v1eVar3, (Continuation) y1xVar5, (byte) 11));
                                    v1eVar3.j = y1xVarE1;
                                    y1xVarE0 = y1xVarE1;
                                    r0 = y1xVar4;
                                    r8 = x1eVar2;
                                    r11 = y1xVar5;
                                }
                                Unit unit = Unit.a;
                            } else {
                                str = str3;
                            }
                            y1xVar = y1xVar2;
                            r2 = y1xVar;
                            v1eVar = (v1e) x1eVar.i.get(string);
                            if (v1eVar != null) {
                                v1eVar.c++;
                                v1eVar.b = jCurrentTimeMillis;
                                v1eVar.g.add(new t1e(x, y, jCurrentTimeMillis));
                                y1x y1xVar6 = v1eVar.j;
                                va0 va0Var3 = x1eVar.a;
                                y1xVarE0 = ln1.e0(va0Var3.c, va0Var3.d, yo6.LAZY, new z1c((Object) x1eVar, (Object) string, (Object) v1eVar, (Continuation) y1xVar2, (byte) 11));
                                v1eVar.j = y1xVarE0;
                                r11 = y1xVar2;
                                r0 = y1xVar6;
                                r8 = x1eVar;
                            } else {
                                y1x y1xVar7 = y1xVar;
                                v1e v1eVar4 = new v1e(jCurrentTimeMillis, jCurrentTimeMillis, x, y, w1eVar, iz4.l(new t1e(x, y, jCurrentTimeMillis)), fn20Var, str);
                                x1eVar.i.put(string, v1eVar4);
                                va0 va0Var4 = x1eVar.a;
                                x1e x1eVar3 = x1eVar;
                                y1x y1xVar8 = y1xVar2;
                                y1x y1xVarE2 = ln1.e0(va0Var4.c, va0Var4.d, yo6.LAZY, new z1c((Object) x1eVar3, (Object) string, (Object) v1eVar4, (Continuation) y1xVar8, (byte) 11));
                                v1eVar4.j = y1xVarE2;
                                y1xVarE0 = y1xVarE2;
                                r0 = y1xVar7;
                                r8 = x1eVar3;
                                r11 = y1xVar8;
                            }
                            Unit unit2 = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (r0 != 0) {
                        r0.a(r11);
                    }
                    y1xVarE0.start();
                    r7 = r8;
                    r12 = r11;
                    if (r2 != 0) {
                        r8.d(r2);
                        r7 = r8;
                        r12 = r11;
                    }
                }
                if (!r7.c.i.h().e.contains(gvg.a)) {
                    return zDispatchTouchEvent;
                }
                if (fn20Var.j) {
                    r7.b.debug("Skipping dead click processing for ignored target: " + str2);
                    return zDispatchTouchEvent;
                }
                synchronized (r7.f) {
                    Long lValueOf = Long.valueOf(r7.g);
                    r10 = r12;
                    if (r7.e) {
                        r10 = lValueOf;
                    }
                }
                if (r10 == 0) {
                    r7.b.error("Dead click detection is disabled - call start() to enable.");
                    return zDispatchTouchEvent;
                }
                ArrayList arrayListK = r7.a.k(InterfaceSignalProvider.class);
                if (!arrayListK.isEmpty()) {
                    Iterator it = arrayListK.iterator();
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            rbc.f();
                            break;
                        }
                        try {
                            ect ectVar = gct.c;
                            throw null;
                        } catch (Throwable unused) {
                            ect ectVar2 = gct.c;
                        }
                    }
                }
                r7.b.error("Dead click detection is disabled - no UI change signal provider is active.");
                return zDispatchTouchEvent;
            }
        }
        return zDispatchTouchEvent;
    }
}
