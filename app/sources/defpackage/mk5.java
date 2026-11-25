package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mk5 {
    public final View a;
    public final wl5 b;
    public final l8i c;
    public final iqu d;
    public final ol20 e;
    public final ueg f;
    public final vat g;
    public final Configuration h;
    public final uhl i;
    public final l21 j;
    public final ea1 k;
    public final i31 l;
    public final h31 m;
    public final zpd n;
    public final uhl o;
    public final kif p;
    public final ha1 q;
    public final dvh r;
    public final i2i s;
    public final n74 t;
    public int u;
    public final hw v;
    public final lk5 w;

    public mk5(mk5 mk5Var, View view, wl5 wl5Var, l8i l8iVar, iqu iquVar, ol20 ol20Var) {
        ueg uegVar;
        Configuration configuration;
        uhl uhlVarD;
        l21 l21Var;
        ea1 ea1Var;
        i31 i31Var;
        h31 h31Var;
        zpd vlfVar;
        uhl uhlVarD2;
        ha1 ha1Var;
        n74 n74Var;
        dvh dvhVar;
        vat vatVar;
        View view2;
        boolean zF = Intrinsics.f((mk5Var == null || (view2 = mk5Var.a) == null) ? null : view2.getContext(), view.getContext());
        this.a = view;
        this.b = wl5Var;
        this.c = l8iVar;
        this.d = iquVar;
        this.e = ol20Var;
        if (zF) {
            mk5Var.getClass();
            uegVar = mk5Var.f;
        } else {
            uegVar = new ueg();
        }
        this.f = uegVar;
        this.g = (mk5Var == null || (vatVar = mk5Var.g) == null) ? new vat() : vatVar;
        if (zF) {
            mk5Var.getClass();
            configuration = mk5Var.h;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.h = configuration;
        if (zF) {
            mk5Var.getClass();
            uhlVarD = mk5Var.i;
        } else {
            uhlVarD = b.d(new Configuration(configuration), vlf.t);
        }
        this.i = uhlVarD;
        if (zF) {
            mk5Var.getClass();
            l21Var = mk5Var.j;
        } else {
            l21Var = new l21(view.getContext());
        }
        this.j = l21Var;
        if (zF) {
            mk5Var.getClass();
            ea1Var = mk5Var.k;
        } else {
            ea1Var = new ea1(view.getContext());
        }
        this.k = ea1Var;
        if (zF) {
            mk5Var.getClass();
            i31Var = mk5Var.l;
        } else {
            i31Var = new i31(view.getContext());
        }
        this.l = i31Var;
        if (zF) {
            mk5Var.getClass();
            h31Var = mk5Var.m;
        } else {
            h31Var = new h31(i31Var);
        }
        this.m = h31Var;
        if (zF) {
            mk5Var.getClass();
            vlfVar = mk5Var.n;
        } else {
            view.getContext();
            vlfVar = new vlf((byte) 23);
        }
        this.n = vlfVar;
        if (zF) {
            mk5Var.getClass();
            uhlVarD2 = mk5Var.o;
        } else {
            uhlVarD2 = b.d(isg.z(view.getContext()), ofj.w);
        }
        this.o = uhlVarD2;
        this.p = view == (mk5Var != null ? mk5Var.a : null) ? mk5Var.p : new dfq(view);
        if (zF) {
            mk5Var.getClass();
            ha1Var = mk5Var.q;
        } else {
            ha1Var = new ha1(ViewConfiguration.get(view.getContext()));
        }
        this.q = ha1Var;
        this.r = (mk5Var == null || (dvhVar = mk5Var.r) == null) ? new dvh() : dvhVar;
        this.s = new i2i();
        this.t = (mk5Var == null || (n74Var = mk5Var.t) == null) ? new n74() : n74Var;
        this.v = new hw(this, (byte) 16);
        this.w = new lk5(this);
    }

    public final void a(a41 a41Var, gh5 gh5Var, rk5 rk5Var, int i) {
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(123858079);
        int i2 = (wceVar.j(a41Var) ? 4 : 2) | i | (wceVar.j(gh5Var) ? 32 : 16) | (wceVar.j(this) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object tag = a41Var.getTag(R.id.inspection_slot_table_set);
            LinkedHashMap linkedHashMap = null;
            Set set = p310.g(tag) ? (Set) tag : null;
            if (set == null) {
                Object parent = a41Var.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                set = p310.g(tag2) ? (Set) tag2 : null;
            }
            if (set != null) {
                set.add(wceVar.O());
                wceVar.q = true;
                wceVar.C = true;
                wceVar.c.l();
                wceVar.H.l();
                ekw ekwVar = wceVar.I;
                bkw bkwVar = ekwVar.a;
                ekwVar.e = bkwVar.k;
                ekwVar.f = bkwVar.l;
            }
            Object objO0 = wceVar.o0();
            iqu iquVar = this.d;
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                Object parent2 = a41Var.getParent();
                parent2.getClass();
                View view2 = (View) parent2;
                Object tag3 = view2.getTag(R.id.compose_view_saveable_id_tag);
                String strValueOf = tag3 instanceof String ? (String) tag3 : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view2.getId());
                }
                String strL = rr4.l("SaveableStateRegistry:", strValueOf);
                fqu savedStateRegistry = iquVar.getSavedStateRegistry();
                savedStateRegistry.getClass();
                hqu hquVar = savedStateRegistry.a;
                Bundle bundleA = hquVar.a(strL);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str);
                        parcelableArrayList.getClass();
                        linkedHashMap.put(str, parcelableArrayList);
                    }
                }
                ja1 ja1Var = ja1.w;
                bx9 bx9Var = kju.a;
                jju jjuVar = new jju(linkedHashMap, ja1Var);
                if (hquVar.b(strL) != null) {
                    z = false;
                } else {
                    try {
                        hquVar.g(strL, new cg5(jjuVar, (byte) 1));
                        z = true;
                    } catch (IllegalArgumentException unused) {
                        z = false;
                    }
                }
                nj9 nj9Var = new nj9(jjuVar, new y04(z, savedStateRegistry, strL));
                wceVar.R0(nj9Var);
                objO0 = nj9Var;
            }
            nj9 nj9Var2 = (nj9) objO0;
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(nj9Var2);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new gp(nj9Var2, (byte) 12);
                wceVar.R0(objO1);
            }
            isg.f(unit, (Function1) objO1, wceVar);
            bx9 bx9Var2 = lm5.w;
            boolean zBooleanValue = ((Boolean) wceVar.n(bx9Var2)).booleanValue() | a41Var.getScrollCaptureInProgress$ui();
            boolean zH = wceVar.h(a41Var.getView());
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new pn20(a41Var.getView());
                wceVar.R0(objO2);
            }
            isg.c(new cor[]{s5j.a.a(this.c), n7j.a.a(iquVar), AndroidCompositionLocals_androidKt.d.a(this.f), AndroidCompositionLocals_androidKt.e.a(this.g), AndroidCompositionLocals_androidKt.b.a(a41Var.getContext()), kog.a.a(set), AndroidCompositionLocals_androidKt.a.a(a41Var.getConfiguration()), kju.a.a(nj9Var2), AndroidCompositionLocals_androidKt.f.a(a41Var.getView()), bx9Var2.a(Boolean.valueOf(zBooleanValue)), lm5.t.a(a41Var.getViewConfiguration()), z0g.a.a((pn20) objO2)}, szr.K(1317454175, wceVar, new kk5(a41Var, this, gh5Var)), wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk5(this, a41Var, gh5Var, i);
        }
    }

    public final mk5 b(View view, wl5 wl5Var, l8i l8iVar, iqu iquVar, ol20 ol20Var) {
        return new mk5(this, view, wl5Var, l8iVar, iquVar, ol20Var);
    }

    public final void c() {
        int i = this.u - 1;
        this.u = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            i = 0;
            this.u = 0;
        }
        if (i == 0) {
            View view = this.a;
            Context context = view.getContext();
            lk5 lk5Var = this.w;
            context.unregisterComponentCallbacks(lk5Var);
            i2i i2iVar = this.s;
            if (i2iVar.b == null) {
                i2iVar.a = null;
            }
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(lk5Var);
        }
    }

    public final l21 d() {
        return this.j;
    }

    public final n74 e() {
        return this.t;
    }

    public final h31 f() {
        return this.m;
    }

    public final i31 g() {
        return this.l;
    }

    public final wl5 h() {
        return this.b;
    }

    public final uhl i() {
        return this.o;
    }

    public final zpd j() {
        return this.n;
    }

    public final kif k() {
        return this.p;
    }

    public final l8i l() {
        return this.c;
    }

    public final iqu m() {
        return this.d;
    }

    public final dvh n() {
        return this.r;
    }

    public final View o() {
        return this.a;
    }

    public final ha1 p() {
        return this.q;
    }

    public final ol20 q() {
        return this.e;
    }

    public final i2i r() {
        return this.s;
    }

    public final void s() {
        int i = this.u + 1;
        this.u = i;
        if (i == 1) {
            View view = this.a;
            Context context = view.getContext();
            lk5 lk5Var = this.w;
            context.registerComponentCallbacks(lk5Var);
            t(view.getResources().getConfiguration());
            boolean zHasWindowFocus = view.hasWindowFocus();
            i2i i2iVar = this.s;
            ((nqw) i2iVar.c).setValue(Boolean.valueOf(zHasWindowFocus));
            uhl uhlVar = i2iVar.b;
            hw hwVar = this.v;
            if (uhlVar == null) {
                i2iVar.a = hwVar;
            }
            if (uhlVar != null) {
                ((nqw) uhlVar).setValue(hwVar.invoke());
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(lk5Var);
        }
    }

    public final void t(Configuration configuration) {
        uhl uhlVar;
        int iUpdateFrom = this.h.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.f.a.entrySet().iterator();
            while (it.hasNext()) {
                seg segVar = (seg) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (segVar == null || Configuration.needNewResources(iUpdateFrom, segVar.b)) {
                    it.remove();
                }
            }
            this.i.setValue(new Configuration(configuration));
            this.g.a();
            if ((268435456 & iUpdateFrom) != 0) {
                this.o.setValue(isg.z(this.a.getContext()));
            }
            if (((-1342235264) & iUpdateFrom) == 0 || (uhlVar = this.s.b) == null) {
                return;
            }
            ((nqw) uhlVar).setValue(this.v.invoke());
        }
    }

    public mk5(View view, wl5 wl5Var, l8i l8iVar, iqu iquVar, ol20 ol20Var) {
        this(nw4.v(nw4.t(view)), view, wl5Var, l8iVar, iquVar, ol20Var);
    }
}
