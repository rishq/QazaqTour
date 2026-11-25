package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q5z extends bl20 implements y3z {
    public static final /* synthetic */ int q = 0;
    public final kpe c;
    public final t5z d;
    public final kxe e;
    public final kvf f;
    public final ofy g;
    public final y4z h;
    public final String i;
    public final e6x j;
    public final e6x k;
    public final e6x l;
    public final e6x m;
    public final e6x n;
    public final e6x o;
    public final g1s p;

    public q5z(kpe kpeVar, t5z t5zVar, kxe kxeVar, kvf kvfVar, ofy ofyVar, y4z y4zVar, String str) {
        Tooltip tooltip;
        Object next;
        kpeVar.getClass();
        t5zVar.getClass();
        kxeVar.getClass();
        ofyVar.getClass();
        y4zVar.getClass();
        this.c = kpeVar;
        this.d = t5zVar;
        this.e = kxeVar;
        this.f = kvfVar;
        this.g = ofyVar;
        this.h = y4zVar;
        this.i = str;
        Continuation continuation = null;
        e6x e6xVarO = al6.O(null);
        this.j = e6xVarO;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO2 = al6.O(aaaVar);
        this.k = e6xVarO2;
        e6x e6xVarO3 = al6.O(null);
        this.l = e6xVarO3;
        e6x e6xVarO4 = al6.O(Boolean.TRUE);
        this.m = e6xVarO4;
        this.n = al6.O(jaa.b);
        byte b = 0;
        e6x e6xVarO5 = al6.O(0);
        this.o = e6xVarO5;
        this.p = oo3.U(ut3.e0(e6xVarO, e6xVarO4, e6xVarO3, e6xVarO2, e6xVarO5, new p5z(this, null)), a930.G(this), new t4x(0L, Long.MAX_VALUE), null);
        if (str != null) {
            Iterator<T> it = Tooltip.INSTANCE.allTooltips().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Tooltip tooltip2 = (Tooltip) next;
                if (tooltip2.getScreen() == this.h && c.n(tooltip2.getDeeplinkKey(), str, true)) {
                    break;
                }
            }
            tooltip = (Tooltip) next;
        } else {
            tooltip = null;
        }
        if (tooltip == null) {
            ln1.f0(a930.G(this), null, null, new j5z(this, continuation, b), 3);
            return;
        }
        tfj.b(this.g.a(), "TooltipViewModel-" + this.h, rr4.l("Deep linked to ", this.i), null, 12);
        ln1.f0(a930.G(this), null, null, new h7x(this, tooltip, continuation, (byte) 9), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(Tooltip tooltip, yk6 yk6Var) {
        l5z l5zVar;
        Integer num;
        if (yk6Var instanceof l5z) {
            l5zVar = (l5z) yk6Var;
            int i = l5zVar.k;
            if ((i & Level.ALL_INT) != 0) {
                l5zVar.k = i - Level.ALL_INT;
            } else {
                l5zVar = new l5z(this, yk6Var);
            }
        } else {
            l5zVar = new l5z(this, yk6Var);
        }
        Object objP = l5zVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = l5zVar.k;
        if (i2 == 0) {
            hzg.W(objP);
            if (Intrinsics.f(tooltip, Tooltip.Saved.ProfileMoved.INSTANCE) || Intrinsics.f(tooltip, Tooltip.ForYou.ProfileMoved.INSTANCE) || Intrinsics.f(tooltip, Tooltip.Activity.ProfileMoved.INSTANCE)) {
                Integer num2 = new Integer(R.string.profile_moved_tooltip_body_membership);
                l5zVar.h = num2;
                l5zVar.k = 1;
                p9b p9bVar = (p9b) this.f.b;
                objP = ((dte) p9bVar.c).c() instanceof b3r ? p9bVar.p(l5zVar) : Boolean.FALSE;
                if (objP == vo6Var) {
                    return vo6Var;
                }
                num = num2;
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        num = l5zVar.h;
        hzg.W(objP);
        if (((Boolean) objP).booleanValue()) {
            return num;
        }
        return null;
    }

    @Override // defpackage.y3z
    public final void C(List list) {
        e6x e6xVar;
        Object value;
        LinkedHashMap linkedHashMap;
        list.getClass();
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) value).entrySet()) {
                Tooltip tooltip = (Tooltip) entry.getKey();
                if (list.contains(tooltip)) {
                    tfj.i(this.g.a(), "TooltipViewModel-" + this.h, "Unregistered target: " + tooltip, null, 12);
                } else {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!e6xVar.k(value, linkedHashMap));
    }

    public final void C6() {
        e6x e6xVar;
        Object value;
        e6x e6xVar2;
        Object value2;
        do {
            e6xVar = this.l;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, null));
        do {
            e6xVar2 = this.j;
            value2 = e6xVar2.getValue();
        } while (!e6xVar2.k(value2, null));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.qazaqtour.shared.tooltips.domain.Tooltip, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.qazaqtour.shared.tooltips.domain.Tooltip] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [com.qazaqtour.shared.tooltips.domain.Tooltip] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r23v0, types: [q5z] */
    /* JADX WARN: Type inference failed for: r25v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.List] */
    public final Object D6(Tooltip tooltip, Map map, int i, yk6 yk6Var) {
        m5z m5zVar;
        ?? r12;
        k5z k5zVar;
        guh guhVar;
        boolean z;
        g4z g4zVar;
        int i2;
        i1r i1rVar;
        ?? r13;
        Object objB6;
        ?? r16;
        int i3;
        i1r i1rVar2;
        guh guhVar2;
        g4z g4zVar2;
        boolean z2;
        ?? r14;
        Object obj = tooltip;
        int i4 = i;
        if (yk6Var instanceof m5z) {
            m5zVar = (m5z) yk6Var;
            int i5 = m5zVar.r;
            if ((i5 & Level.ALL_INT) != 0) {
                m5zVar.r = i5 - Level.ALL_INT;
            } else {
                m5zVar = new m5z(this, yk6Var);
            }
        } else {
            m5zVar = new m5z(this, yk6Var);
        }
        Object objA = m5zVar.p;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i6 = m5zVar.r;
        if (i6 != 0) {
            if (i6 == 1) {
                int i7 = m5zVar.n;
                boolean z3 = m5zVar.o;
                i2 = m5zVar.m;
                Tooltip tooltip2 = (Tooltip) m5zVar.l;
                guhVar = (guh) m5zVar.k;
                g4zVar = (g4z) m5zVar.j;
                Tooltip tooltip3 = m5zVar.h;
                hzg.W(objA);
                z = z3;
                i4 = i7;
                obj = tooltip2;
                r14 = tooltip3;
            } else {
                if (i6 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i8 = m5zVar.n;
                boolean z4 = m5zVar.o;
                i1r i1rVar3 = (i1r) m5zVar.l;
                Tooltip tooltip4 = (Tooltip) m5zVar.k;
                guh guhVar3 = (guh) m5zVar.j;
                g4z g4zVar3 = m5zVar.i;
                hzg.W(objA);
                i3 = i8;
                z2 = z4;
                i1rVar2 = i1rVar3;
                g4zVar2 = g4zVar3;
                r16 = tooltip4;
                guhVar2 = guhVar3;
            }
            return new i5z(r16, i3, guhVar2, z2, g4zVar2, i1rVar2, (Integer) objA);
        }
        hzg.W(objA);
        if (obj instanceof Tooltip.TooltipSequence) {
            Tooltip.TooltipSequence tooltipSequence = (Tooltip.TooltipSequence) obj;
            if (map.keySet().containsAll(tooltipSequence.getTooltips())) {
                r12 = (Tooltip) CollectionsKt.W(i4, tooltipSequence.getTooltips());
            }
            return null;
        }
        r12 = obj;
        if (r12 != 0 && (k5zVar = (k5z) map.get(r12)) != null) {
            guhVar = k5zVar.a;
            Tooltip.TrailDetail.CustomRouteEditor customRouteEditor = Tooltip.TrailDetail.CustomRouteEditor.INSTANCE;
            Tooltip.Explore.TapPins tapPins = Tooltip.Explore.TapPins.INSTANCE;
            z = !iz4.j(customRouteEditor, Tooltip.ObservationsCamera.INSTANCE, tapPins).contains(r12);
            g4z e4zVar = k5zVar.b;
            if (e4zVar == null) {
                if (iz4.j(Tooltip.Explore.Fab.INSTANCE, Tooltip.Explore.OutdoorLens.INSTANCE, Tooltip.Explore.LiveShare.INSTANCE, Tooltip.ExploreList.MapCta.INSTANCE, customRouteEditor, Tooltip.TrailDetail.MapCta.INSTANCE, tapPins).contains(r12)) {
                    e4zVar = new d4z();
                } else {
                    e4zVar = r12.equals(Tooltip.Navigator.TakeMeThere.INSTANCE) ? new e4z() : new f4z();
                }
            }
            g4zVar = e4zVar;
            bge feature = r12.getFeature();
            if (feature != null) {
                m5zVar.h = r12;
                m5zVar.i = null;
                m5zVar.j = g4zVar;
                m5zVar.k = guhVar;
                m5zVar.l = obj;
                m5zVar.m = i4;
                m5zVar.o = z;
                m5zVar.n = i4;
                m5zVar.r = 1;
                objA = this.c.a(feature, m5zVar);
                if (objA != vo6Var) {
                    i2 = i4;
                    r14 = r12;
                }
            } else {
                i2 = i4;
                i1rVar = null;
                r13 = r12;
                m5zVar.h = null;
                m5zVar.i = g4zVar;
                m5zVar.j = guhVar;
                m5zVar.k = obj;
                m5zVar.l = i1rVar;
                m5zVar.m = i2;
                m5zVar.o = z;
                m5zVar.n = i4;
                m5zVar.r = 2;
                objB6 = B6(r13, m5zVar);
                if (objB6 != vo6Var) {
                    r16 = obj;
                    i3 = i4;
                    i1rVar2 = i1rVar;
                    guhVar2 = guhVar;
                    g4zVar2 = g4zVar;
                    z2 = z;
                    objA = objB6;
                    return new i5z(r16, i3, guhVar2, z2, g4zVar2, i1rVar2, (Integer) objA);
                }
            }
            return vo6Var;
        }
        return null;
        i1rVar = (i1r) objA;
        r13 = r14;
        m5zVar.h = null;
        m5zVar.i = g4zVar;
        m5zVar.j = guhVar;
        m5zVar.k = obj;
        m5zVar.l = i1rVar;
        m5zVar.m = i2;
        m5zVar.o = z;
        m5zVar.n = i4;
        m5zVar.r = 2;
        objB6 = B6(r13, m5zVar);
        if (objB6 != vo6Var) {
            r16 = obj;
            i3 = i4;
            i1rVar2 = i1rVar;
            guhVar2 = guhVar;
            g4zVar2 = g4zVar;
            z2 = z;
            objA = objB6;
            return new i5z(r16, i3, guhVar2, z2, g4zVar2, i1rVar2, (Integer) objA);
        }
        return vo6Var;
    }

    public final void E6(List list) {
        list.getClass();
        i5z i5zVar = (i5z) this.p.b.getValue();
        if (i5zVar != null) {
            Tooltip tooltip = i5zVar.i;
            if (list.contains(tooltip)) {
                this.d.a(tooltip, o3z.TooltipFeatureClicked);
                C6();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F6(yk6 yk6Var) {
        o5z o5zVar;
        e6x e6xVar;
        Object value;
        if (yk6Var instanceof o5z) {
            o5zVar = (o5z) yk6Var;
            int i = o5zVar.j;
            if ((i & Level.ALL_INT) != 0) {
                o5zVar.j = i - Level.ALL_INT;
            } else {
                o5zVar = new o5z(this, yk6Var);
            }
        } else {
            o5zVar = new o5z(this, yk6Var);
        }
        Object objA = o5zVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o5zVar.j;
        y4z y4zVar = this.h;
        if (i2 == 0) {
            hzg.W(objA);
            Set set = (Set) this.n.getValue();
            o5zVar.j = 1;
            objA = this.e.a(y4zVar, set, o5zVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        Tooltip tooltip = (Tooltip) objA;
        if (tooltip != null) {
            tfj.i(this.g.a(), "TooltipViewModel-" + y4zVar, "Resolved priority tooltip: " + tooltip, null, 12);
            do {
                e6xVar = this.j;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, tooltip));
        }
        return Unit.a;
    }

    public final void G6() {
        ln1.f0(a930.G(this), null, null, new sey(this, null, (byte) 6), 3);
    }

    public final void H6(boolean z) {
        Object value;
        e6x e6xVar = this.m;
        if (z != ((Boolean) e6xVar.getValue()).booleanValue()) {
            tfj.i(this.g.a(), "TooltipViewModel-" + this.h, d6e.p("Update - view allows tooltips: ", z), null, 12);
        }
        do {
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.valueOf(z)));
    }

    @Override // defpackage.y3z
    public final void Y4() {
        i5z i5zVar = (i5z) this.p.b.getValue();
        if (i5zVar != null) {
            this.d.a(i5zVar.i, o3z.CtaClicked);
            C6();
        }
    }

    @Override // defpackage.y3z
    public final c6x e3() {
        return this.p;
    }

    @Override // defpackage.y3z
    public final void l4(Tooltip tooltip) {
        tooltip.getClass();
        this.d.a(tooltip, o3z.ClosedTooltip);
        if (tooltip.getCompletionTrigger() == Tooltip.CompletionTrigger.Dismissed) {
            ln1.f0(a930.G(this), null, null, new sey((Object) this, (Object) tooltip, (Continuation) null, (byte) 5), 3);
        }
        C6();
    }

    @Override // defpackage.y3z
    public final void v2(Tooltip tooltip) {
        tooltip.getClass();
        tfj.i(this.g.a(), "TooltipViewModel", "Viewed " + tooltip, null, 12);
        this.d.b(tooltip);
        ln1.f0(a930.G(this), null, null, new n5z(this, tooltip, null), 3);
    }

    @Override // defpackage.y3z
    public final void y0() {
        e6x e6xVar;
        Object value;
        i5z i5zVar = (i5z) this.p.b.getValue();
        if (i5zVar == null || !(i5zVar.a instanceof Tooltip.TooltipSequence)) {
            return;
        }
        this.d.a(i5zVar.i, o3z.CtaClicked);
        int i = i5zVar.b + 1;
        if (i > i5zVar.h - 1) {
            C6();
            return;
        }
        do {
            e6xVar = this.o;
            value = e6xVar.getValue();
            ((Number) value).intValue();
        } while (!e6xVar.k(value, Integer.valueOf(i)));
    }

    @Override // defpackage.y3z
    public final void y6(List list, guh guhVar, g4z g4zVar) {
        e6x e6xVar;
        Object value;
        List list2;
        Map mapL;
        list.getClass();
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
            Map map = (Map) value;
            list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new Pair((Tooltip) it.next(), new k5z(guhVar, g4zVar)));
            }
            map.getClass();
            if (map.isEmpty()) {
                mapL = sjk.l(arrayList);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                sjk.k(linkedHashMap, arrayList);
                mapL = linkedHashMap;
            }
        } while (!e6xVar.k(value, mapL));
        Unit unit = Unit.a;
        tfj.i(this.g.a(), "TooltipViewModel-" + this.h, "Registered targets: ".concat(CollectionsKt.b0(list2, null, null, null, null, 63)), null, 12);
    }
}
