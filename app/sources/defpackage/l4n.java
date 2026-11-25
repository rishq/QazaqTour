package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.google.android.filament.Engine;
import com.google.android.filament.TransformManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l4n implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, GestureDetector.OnContextClickListener, ho00 {
    public final Engine b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final float f;
    public wkk g;
    public l4n h;
    public Set i;
    public uz4 j;
    public final Set k;
    public sz4 l;
    public final List m;
    public final ArrayList n;
    public final ArrayList o;
    public Long p;

    public l4n(Engine engine, int i) {
        engine.getClass();
        this.b = engine;
        this.c = i;
        this.d = true;
        this.e = true;
        new or4(0.1f, 10.0f);
        this.f = 5.0f;
        jaa jaaVar = jaa.b;
        this.i = jaaVar;
        this.k = jaaVar;
        this.m = a.c(Integer.valueOf(i));
        this.n = new ArrayList();
        this.o = new ArrayList();
        if (h().hasComponent(i)) {
            return;
        }
        h().create(i);
    }

    public static void A(l4n l4nVar, ubd ubdVar) {
        htr htrVarD = l4nVar.d();
        ubd ubdVarF = l4nVar.f();
        l4nVar.getClass();
        float f = l4nVar.f;
        l4nVar.getClass();
        wkk wkkVarA = x2j.A(ubdVar, htrVarD, ubdVarF);
        l4nVar.g = null;
        l4nVar.z(wkkVarA);
    }

    public void a() {
        int i = this.c;
        try {
            ect ectVar = gct.c;
            y(null);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
        Engine engine = this.b;
        engine.getClass();
        try {
            engine.getTransformManager().destroy(i);
            Unit unit2 = Unit.a;
        } catch (Throwable unused2) {
            ect ectVar3 = gct.c;
        }
        try {
            engine.destroyEntity(i);
            Unit unit3 = Unit.a;
        } catch (Throwable unused3) {
            ect ectVar4 = gct.c;
        }
    }

    public final Integer b() {
        TransformManager transformManagerH = h();
        int transformManager = h().getInstance(this.c);
        transformManagerH.getClass();
        int parent = transformManagerH.getParent(transformManager);
        Integer numValueOf = Integer.valueOf(parent);
        if (parent != 0) {
            return numValueOf;
        }
        return null;
    }

    public final ubd c() {
        vbd vbdVar = g().d;
        return new ubd(vbdVar.a, vbdVar.b, vbdVar.c);
    }

    public final htr d() {
        return x2j.W(g());
    }

    @Override // defpackage.ho00
    public final n030 e() {
        float[] fArrH0 = x2j.h0(j());
        n030 n030Var = new n030();
        n030Var.b = new float[16];
        n030Var.p(fArrH0);
        return n030Var;
    }

    public final ubd f() {
        wkk wkkVarG = g();
        vbd vbdVar = wkkVarG.a;
        float f = vbdVar.a;
        float f2 = vbdVar.b;
        float f3 = vbdVar.c;
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f));
        vbd vbdVar2 = wkkVarG.b;
        float f4 = vbdVar2.a;
        float f5 = vbdVar2.b;
        float f6 = vbdVar2.c;
        float fSqrt2 = (float) Math.sqrt((f6 * f6) + (f5 * f5) + (f4 * f4));
        vbd vbdVar3 = wkkVarG.c;
        float f7 = vbdVar3.a;
        float f8 = vbdVar3.b;
        float f9 = vbdVar3.c;
        return new ubd(fSqrt, fSqrt2, (float) Math.sqrt((f9 * f9) + (f8 * f8) + (f7 * f7)));
    }

    public final wkk g() {
        TransformManager transformManagerH = h();
        int transformManager = h().getInstance(this.c);
        transformManagerH.getClass();
        float[] fArr = new float[16];
        transformManagerH.getTransform(transformManager, fArr);
        return x2j.o0(fArr);
    }

    public final TransformManager h() {
        TransformManager transformManager = this.b.getTransformManager();
        transformManager.getClass();
        return transformManager;
    }

    public final ubd i() {
        vbd vbdVar = j().d;
        return new ubd(vbdVar.a, vbdVar.b, vbdVar.c);
    }

    public final wkk j() {
        TransformManager transformManagerH = h();
        int transformManager = h().getInstance(this.c);
        transformManagerH.getClass();
        float[] fArr = new float[16];
        transformManagerH.getWorldTransform(transformManager, fArr);
        return x2j.o0(fArr);
    }

    public boolean k() {
        return this.e;
    }

    public void l(long j) {
        htr htrVar;
        wkk wkkVar = this.g;
        if (wkkVar != null) {
            if (wkkVar.equals(g())) {
                this.g = null;
            } else {
                wkk wkkVarG = g();
                float fD = (float) (hvo.D(j, this.p) * ((double) this.f));
                if (fD < 0.0f) {
                    fD = 0.0f;
                } else if (fD > 1.0f) {
                    fD = 1.0f;
                }
                vbd vbdVar = wkkVarG.d;
                float f = vbdVar.a;
                float f2 = vbdVar.b;
                float f3 = vbdVar.c;
                vbd vbdVar2 = wkkVar.d;
                float f4 = 1.0f - fD;
                ubd ubdVar = new ubd((vbdVar2.a * fD) + (f * f4), (vbdVar2.b * fD) + (f2 * f4), (vbdVar2.c * fD) + (f3 * f4));
                htr htrVarW = x2j.W(wkkVarG);
                htr htrVarW2 = x2j.W(wkkVar);
                float f5 = htrVarW.a;
                float f6 = htrVarW2.a;
                float f7 = htrVarW.b;
                float f8 = htrVarW2.b;
                float f9 = htrVarW.c;
                float f10 = htrVarW2.c;
                float f11 = htrVarW.d;
                float f12 = htrVarW2.d;
                float f13 = fD;
                float f14 = (f11 * f12) + (f9 * f10) + (f7 * f8) + (f5 * f6);
                if (f14 < 0.0f) {
                    f14 = -f14;
                    htrVarW2 = new htr(-f6, -f8, -f10, -f12);
                }
                float f15 = htrVarW2.d;
                float f16 = htrVarW2.c;
                float f17 = htrVarW2.b;
                float f18 = htrVarW2.a;
                if (f14 < 0.9995f) {
                    float fAcos = (float) Math.acos(f14);
                    float fSin = (float) Math.sin(fAcos);
                    float fSin2 = (float) Math.sin(f4 * fAcos);
                    float f19 = (f5 * fSin2) / fSin;
                    float f20 = (f7 * fSin2) / fSin;
                    float f21 = (f9 * fSin2) / fSin;
                    float f22 = (f11 * fSin2) / fSin;
                    float fSin3 = (float) Math.sin(f13 * fAcos);
                    htrVar = new htr(f19 + ((f18 * fSin3) / fSin), f20 + ((f17 * fSin3) / fSin), f21 + ((f16 * fSin3) / fSin), f22 + ((fSin3 * f15) / fSin));
                } else {
                    float f23 = (f5 * f4) + (f13 * f18);
                    float f24 = (f7 * f4) + (f13 * f17);
                    float f25 = (f9 * f4) + (f13 * f16);
                    float f26 = (f11 * f4) + (f13 * f15);
                    float fSqrt = 1.0f / ((float) Math.sqrt((f26 * f26) + ((f25 * f25) + ((f24 * f24) + (f23 * f23)))));
                    htrVar = new htr(f23 * fSqrt, f24 * fSqrt, f25 * fSqrt, f26 * fSqrt);
                }
                vbd vbdVar3 = wkkVarG.a;
                float f27 = vbdVar3.a;
                float f28 = vbdVar3.b;
                float f29 = vbdVar3.c;
                float fSqrt2 = (float) Math.sqrt((f29 * f29) + (f28 * f28) + (f27 * f27));
                vbd vbdVar4 = wkkVarG.b;
                float f30 = vbdVar4.a;
                float f31 = vbdVar4.b;
                float f32 = vbdVar4.c;
                float fSqrt3 = (float) Math.sqrt((f32 * f32) + (f31 * f31) + (f30 * f30));
                vbd vbdVar5 = wkkVarG.c;
                float f33 = vbdVar5.a;
                float f34 = vbdVar5.b;
                float f35 = vbdVar5.c;
                float fSqrt4 = (float) Math.sqrt((f35 * f35) + (f34 * f34) + (f33 * f33));
                vbd vbdVar6 = wkkVar.a;
                float f36 = vbdVar6.a;
                float f37 = vbdVar6.b;
                float f38 = vbdVar6.c;
                float fSqrt5 = (float) Math.sqrt((f38 * f38) + (f37 * f37) + (f36 * f36));
                vbd vbdVar7 = wkkVar.b;
                float f39 = vbdVar7.a;
                float f40 = vbdVar7.b;
                float f41 = vbdVar7.c;
                float fSqrt6 = (float) Math.sqrt((f41 * f41) + (f40 * f40) + (f39 * f39));
                vbd vbdVar8 = wkkVar.c;
                float f42 = vbdVar8.a;
                float f43 = vbdVar8.b;
                float f44 = vbdVar8.c;
                wkk wkkVarA = x2j.A(ubdVar, htrVar, new ubd((fSqrt5 * f13) + (fSqrt2 * f4), (fSqrt6 * f13) + (fSqrt3 * f4), (((float) Math.sqrt((f44 * f44) + (f43 * f43) + (f42 * f42))) * f13) + (fSqrt4 * f4)));
                wkk wkkVarG2 = g();
                if (x2j.O(wkkVarA.a, wkkVarG2.a) && x2j.O(wkkVarA.b, wkkVarG2.b) && x2j.O(wkkVarA.c, wkkVarG2.c) && x2j.O(wkkVarA.d, wkkVarG2.d)) {
                    z(wkkVar);
                    this.g = null;
                } else {
                    z(wkkVarA);
                }
            }
        }
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((l4n) it.next()).l(j);
        }
        this.p = Long.valueOf(j);
    }

    public final boolean m(gcl gclVar, MotionEvent motionEvent) {
        gclVar.getClass();
        motionEvent.getClass();
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            return l4nVar.m(gclVar, motionEvent);
        }
        return false;
    }

    public final boolean n(gcl gclVar, MotionEvent motionEvent) {
        gclVar.getClass();
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            return l4nVar.n(gclVar, motionEvent);
        }
        return false;
    }

    public final void o(gcl gclVar, MotionEvent motionEvent) {
        gclVar.getClass();
        motionEvent.getClass();
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            l4nVar.o(gclVar, motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnContextClickListener
    public final boolean onContextClick(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    public final boolean p(fwt fwtVar, MotionEvent motionEvent) {
        fwtVar.getClass();
        motionEvent.getClass();
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            return l4nVar.p(fwtVar, motionEvent);
        }
        return false;
    }

    public final boolean q(fwt fwtVar, MotionEvent motionEvent) {
        fwtVar.getClass();
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            return l4nVar.q(fwtVar, motionEvent);
        }
        return false;
    }

    public final void r(fwt fwtVar, MotionEvent motionEvent) {
        fwtVar.getClass();
        motionEvent.getClass();
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            l4nVar.r(fwtVar, motionEvent);
        }
    }

    public final boolean s(guu guuVar, MotionEvent motionEvent) {
        motionEvent.getClass();
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            return l4nVar.s(guuVar, motionEvent);
        }
        return false;
    }

    public final boolean t(guu guuVar, MotionEvent motionEvent) {
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            return l4nVar.t(guuVar, motionEvent);
        }
        return false;
    }

    public final void u(guu guuVar, MotionEvent motionEvent) {
        motionEvent.getClass();
        l4n l4nVar = this.h;
        if (l4nVar != null) {
            l4nVar.u(guuVar, motionEvent);
        }
    }

    public final void v() {
        sz4 sz4Var = this.l;
        if (sz4Var != null) {
            sz4Var.e = true;
        }
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((l4n) it.next()).v();
        }
    }

    public final void w(LinkedHashSet linkedHashSet) {
        if (Intrinsics.f(this.i, linkedHashSet)) {
            return;
        }
        Set<l4n> setF = nuv.f(this.i, linkedHashSet);
        Set<l4n> setF2 = nuv.f(linkedHashSet, this.i);
        this.i = linkedHashSet;
        for (l4n l4nVar : setF) {
            if (Intrinsics.f(l4nVar.h, this)) {
                l4nVar.y(null);
            }
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(l4nVar);
            }
        }
        for (l4n l4nVar2 : setF2) {
            if (!Intrinsics.f(l4nVar2.h, this)) {
                l4nVar2.y(this);
            }
            Iterator it2 = this.n.iterator();
            while (it2.hasNext()) {
                ((Function1) it2.next()).invoke(l4nVar2);
            }
        }
        v();
    }

    public final void x(uz4 uz4Var) {
        if (Intrinsics.f(this.j, uz4Var)) {
            return;
        }
        this.j = uz4Var;
        sz4 sz4Var = this.l;
        if (sz4Var != null) {
            uz4 uz4Var2 = sz4Var.b;
            if (uz4Var2 != null) {
                uz4Var2.b.remove(sz4Var);
            }
            sz4Var.b = uz4Var;
            if (uz4Var != null) {
                uz4Var.b.add(sz4Var);
            }
        }
    }

    public final void y(l4n l4nVar) {
        Integer numValueOf;
        if (Intrinsics.f(this.h, l4nVar)) {
            return;
        }
        l4n l4nVar2 = this.h;
        this.h = l4nVar;
        if (l4nVar2 != null) {
            l4nVar2.w(nuv.e(this, l4nVar2.i));
        }
        if (l4nVar != null) {
            l4nVar.w(nuv.g(this, l4nVar.i));
        }
        Integer numValueOf2 = null;
        Integer numValueOf3 = l4nVar != null ? Integer.valueOf(l4nVar.c) : null;
        if (Intrinsics.f(b(), numValueOf3)) {
            return;
        }
        if (numValueOf3 != null) {
            numValueOf = Integer.valueOf(h().getInstance(numValueOf3.intValue()));
        } else {
            numValueOf = null;
        }
        Integer numB = b();
        if (numB != null) {
            numValueOf2 = Integer.valueOf(h().getInstance(numB.intValue()));
        }
        if (Intrinsics.f(numValueOf2, numValueOf)) {
            return;
        }
        h().setParent(h().getInstance(this.c), numValueOf != null ? numValueOf.intValue() : 0);
    }

    public final void z(wkk wkkVar) {
        wkkVar.getClass();
        TransformManager transformManagerH = h();
        int transformManager = h().getInstance(this.c);
        transformManagerH.getClass();
        transformManagerH.setTransform(transformManager, x2j.h0(wkkVar));
        v();
    }
}
