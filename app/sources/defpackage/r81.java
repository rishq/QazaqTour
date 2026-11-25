package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r81 extends n7l implements fm5, xr9, euh {
    public iut A;
    public final lgl p;
    public final boolean q;
    public final float r;
    public final e05 s;
    public final Function0 t;
    public xs3 u;
    public float v;
    public boolean x;
    public hut z;
    public long w = 0;
    public final ygl y = new ygl();

    public r81(lgl lglVar, boolean z, float f, e05 e05Var, Function0 function0) {
        this.p = lglVar;
        this.q = z;
        this.r = f;
        this.s = e05Var;
        this.t = function0;
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.n7l
    public final void U0() {
        ln1.f0(Q0(), null, null, new g5t(this, null, (byte) 11), 3);
    }

    @Override // defpackage.n7l
    public final void V0() {
        hut hutVar = this.z;
        if (hutVar != null) {
            d1();
            k930 k930Var = hutVar.e;
            iut iutVar = (iut) ((LinkedHashMap) k930Var.c).get(this);
            if (iutVar != null) {
                iutVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) k930Var.c;
                iut iutVar2 = (iut) linkedHashMap.get(this);
                if (iutVar2 != null) {
                }
                linkedHashMap.remove(this);
                hutVar.d.add(iutVar);
            }
        }
    }

    @Override // defpackage.euh, defpackage.sok
    public final void a(long j) {
        float fX0;
        this.x = true;
        j39 j39Var = ln1.y0(this).z;
        this.w = bb20.K0(j);
        float f = this.r;
        if (Float.isNaN(f)) {
            long j2 = this.w;
            fX0 = z1o.e(hzg.b(bhw.e(j2), bhw.c(j2))) / 2.0f;
            if (this.q) {
                fX0 += j39Var.x0(10.0f);
            }
        } else {
            fX0 = j39Var.x0(f);
        }
        this.v = fX0;
        ygl yglVar = this.y;
        Object[] objArr = yglVar.a;
        int i = yglVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            c1((e4r) objArr[i2]);
        }
        yglVar.d();
    }

    public final void c1(e4r e4rVar) {
        iut iutVar;
        if (!(e4rVar instanceof c4r)) {
            if (e4rVar instanceof d4r) {
                iut iutVar2 = this.A;
                if (iutVar2 != null) {
                    iutVar2.d();
                    return;
                }
                return;
            }
            if (!(e4rVar instanceof b4r) || (iutVar = this.A) == null) {
                return;
            }
            iutVar.d();
            return;
        }
        c4r c4rVar = (c4r) e4rVar;
        long j = this.w;
        float f = this.v;
        hut hutVar = this.z;
        if (hutVar == null) {
            Object obj = (View) yg8.u(this, AndroidCompositionLocals_androidKt.f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    wg3.l(d6e.n("Couldn't find a valid parent for ", ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?", obj));
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    hut hutVar2 = new hut(viewGroup.getContext());
                    viewGroup.addView(hutVar2);
                    hutVar = hutVar2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof hut) {
                        hutVar = (hut) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.z = hutVar;
        }
        ArrayList arrayList = hutVar.c;
        k930 k930Var = hutVar.e;
        LinkedHashMap linkedHashMap = (LinkedHashMap) k930Var.c;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) k930Var.c;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) k930Var.d;
        iut iutVar3 = (iut) linkedHashMap.get(this);
        if (iutVar3 == null) {
            ArrayList arrayList2 = hutVar.d;
            arrayList2.getClass();
            iutVar3 = (iut) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (iutVar3 == null) {
                if (hutVar.f > iz4.i(arrayList)) {
                    iutVar3 = new iut(hutVar.getContext());
                    hutVar.addView(iutVar3);
                    arrayList.add(iutVar3);
                } else {
                    iutVar3 = (iut) arrayList.get(hutVar.f);
                    r81 r81Var = (r81) linkedHashMap3.get(iutVar3);
                    if (r81Var != null) {
                        r81Var.d1();
                        iut iutVar4 = (iut) linkedHashMap2.get(r81Var);
                        if (iutVar4 != null) {
                        }
                        linkedHashMap2.remove(r81Var);
                        iutVar3.c();
                    }
                }
                int i2 = hutVar.f;
                if (i2 < hutVar.b - 1) {
                    hutVar.f = i2 + 1;
                } else {
                    hutVar.f = 0;
                }
            }
            linkedHashMap2.put(this, iutVar3);
            linkedHashMap3.put(iutVar3, this);
        }
        iut iutVar5 = iutVar3;
        iutVar5.b(c4rVar, this.q, j, gmk.b(f), this.s.a(), ((fut) this.t.invoke()).d, new u8(this, HttpConstants.CR));
        this.A = iutVar5;
        hzg.y(this);
    }

    public final void d1() {
        this.A = null;
        hzg.y(this);
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        m74 m74Var = dvhVar.b;
        dvhVar.a();
        xs3 xs3Var = this.u;
        if (xs3Var != null) {
            float f = this.v;
            long jA = this.s.a();
            float fFloatValue = ((Number) ((hb1) xs3Var.d).e()).floatValue();
            if (fFloatValue > 0.0f) {
                long jC = vz4.c(jA, fFloatValue);
                if (xs3Var.b) {
                    float fE = bhw.e(m74Var.e());
                    float fC = bhw.c(m74Var.e());
                    rt60 rt60Var = m74Var.c;
                    long jO = rt60Var.o();
                    rt60Var.k().q();
                    try {
                        ((s0f) rt60Var.b).m(0.0f, 0.0f, fE, fC, 1);
                        yr9.J0(dvhVar, jC, f, 0L, 0.0f, null, 124);
                        u.D(rt60Var, jO);
                    } catch (Throwable th) {
                        u.D(rt60Var, jO);
                        throw th;
                    }
                } else {
                    yr9.J0(dvhVar, jC, f, 0L, 0.0f, null, 124);
                }
            }
        }
        k74 k74VarK = m74Var.c.k();
        iut iutVar = this.A;
        if (iutVar != null) {
            iutVar.e(this.w, gmk.b(this.v), this.s.a(), ((fut) this.t.invoke()).d);
            iutVar.draw(e31.b(k74VarK));
        }
    }
}
