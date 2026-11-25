package defpackage;

import android.app.Activity;
import android.content.Intent;
import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import com.qazaqtour.inspiration.content.ui.InspirationalContentActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uqg extends bl20 implements pog {
    public final spu c;
    public final opg d;
    public final i550 e;
    public final wct f;
    public final vge g;
    public final dpg h;
    public final b08 i;
    public final zt9 j;
    public final tfj k;
    public final io6 l;
    public final e6x m;
    public final g1s n;
    public final g1s o;
    public final String p;
    public final bi6 q;
    public final ps00 r;

    public uqg(spu spuVar, opg opgVar, i550 i550Var, wct wctVar, vge vgeVar, dpg dpgVar, b08 b08Var, zt9 zt9Var, tfj tfjVar, io6 io6Var, ycd ycdVar) {
        Object next;
        am0 am0Var;
        opgVar.getClass();
        wctVar.getClass();
        dpgVar.getClass();
        b08Var.getClass();
        tfjVar.getClass();
        io6Var.getClass();
        ycdVar.getClass();
        this.c = spuVar;
        this.d = opgVar;
        this.e = i550Var;
        this.f = wctVar;
        this.g = vgeVar;
        this.h = dpgVar;
        this.i = b08Var;
        this.j = zt9Var;
        this.k = tfjVar;
        this.l = io6Var;
        e6x e6xVarO = al6.O(nrg.a);
        this.m = e6xVarO;
        this.n = oo3.s(e6xVarO);
        this.o = oo3.U(ycdVar, a930.G(this), new t4x(0L, Long.MAX_VALUE), jaa.b);
        zt9 zt9Var2 = spuVar.b;
        Object objH = zt9Var2.h("slug_extra_id");
        Continuation continuation = null;
        if (objH == null) {
            wg3.l(d6e.m(tos.a.b(InspirationalContentActivity.class).A(), " requires slug_extra_id"));
            throw null;
        }
        this.p = (String) objH;
        String str = (String) zt9Var2.h("source_key_extra_id");
        if (str != null) {
            Iterator<E> it = bi6.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((bi6) next).name(), str));
            bi6 bi6Var = (bi6) next;
            if (bi6Var != null) {
                this.q = bi6Var;
                spu spuVar2 = this.c;
                spuVar2.getClass();
                Integer num = (Integer) spuVar2.b.h("location_extra_id");
                bpg bpgVar = num != null ? bpg.values()[num.intValue()] : null;
                if (bpgVar == null) {
                    k530.f("valid location required for analytics");
                    throw null;
                }
                p28 p28Var = this.i.a.b;
                ofy ofyVar = (ofy) p28Var.c3.get();
                g4y g4yVar = (g4y) p28Var.I3.get();
                ofyVar.getClass();
                g4yVar.getClass();
                ps00 ps00Var = new ps00();
                ps00Var.b = bpgVar;
                ps00Var.c = ofyVar;
                ps00Var.d = g4yVar;
                daz dazVar = eaz.V0;
                byte b = 1;
                nfy[] nfyVarArr = {fb20.r};
                dazVar.getClass();
                ps00Var.e = new caz("InspirationContentAnalyticsLoggerImpl", nfyVarArr);
                ps00Var.h = jaa.b;
                ps00Var.f = new LinkedHashMap();
                ps00Var.i = new LinkedHashMap();
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                ps00Var.j = aaaVar;
                switch (nog.a[bpgVar.ordinal()]) {
                    case 1:
                        am0Var = am0.ForYou;
                        break;
                    case 2:
                        am0Var = am0.DeepLink;
                        break;
                    case 3:
                        am0Var = am0.Saved;
                        break;
                    case 4:
                        am0Var = am0.SearchResults;
                        break;
                    case 5:
                        am0Var = am0.Unknown;
                        break;
                    case 6:
                        am0Var = am0.Membership;
                        break;
                    default:
                        k530.a();
                        throw null;
                }
                ps00Var.k = am0Var;
                this.r = ps00Var;
                D6(bi6Var);
                ln1.f0(a930.G(this), null, null, new h2f(this, continuation, HttpConstants.CR), 3);
                ln1.f0(a930.G(this), null, null, new c2f((Object) this.n, (Object) new qqg(this, continuation, b), continuation, (byte) 21), 3);
                return;
            }
        }
        throw new IllegalStateException((tos.a.b(InspirationalContentActivity.class).A() + " requires source_key_extra_id matching a known ContentSource").toString());
    }

    public final void B6() {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.m;
            value = e6xVar.getValue();
            objA = (yrg) value;
            if (objA instanceof prg) {
                objA = prg.a((prg) objA, null, null, krg.a, null, false, false, null, null, null, 65503);
            }
        } while (!e6xVar.k(value, objA));
    }

    public final void C6() {
        yrg yrgVar = (yrg) this.n.b.getValue();
        if (yrgVar instanceof prg) {
            irg irgVar = ((prg) yrgVar).p;
            if (irgVar instanceof grg) {
                grg grgVar = (grg) irgVar;
                long j = grgVar.a;
                String str = grgVar.j;
                dpg dpgVar = this.h;
                dpgVar.getClass();
                str.getClass();
                Activity activity = dpgVar.a;
                int i = ShareActivity.I;
                Intent intent = new Intent(activity, (Class<?>) ShareActivity.class);
                intent.putExtra("CHALLENGE_SHAREABLE_ASSET_ID", j);
                intent.putExtra("CHALLENGE_SHAREABLE_ASSET_BADGE_URL", str);
                activity.startActivity(intent);
                Unit unit = Unit.a;
            }
        }
    }

    public final void D6(bi6 bi6Var) {
        bi6Var.getClass();
        e6x e6xVar = this.m;
        e6xVar.getClass();
        e6xVar.m(null, nrg.a);
        ln1.f0(a930.G(this), null, null, new c2f((Object) this, (Object) bi6Var, (Continuation) null, (byte) 20), 3);
    }

    public final String E6() {
        zog zogVar;
        String str;
        Object value = this.n.b.getValue();
        prg prgVar = value instanceof prg ? (prg) value : null;
        return (prgVar == null || (zogVar = prgVar.k) == null || (str = zogVar.a) == null) ? this.p : str;
    }

    public final String F6() {
        zog zogVar;
        Object value = this.n.b.getValue();
        prg prgVar = value instanceof prg ? (prg) value : null;
        if (prgVar == null || (zogVar = prgVar.k) == null) {
            return null;
        }
        return zogVar.b;
    }

    public final void G6() {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.m;
            value = e6xVar.getValue();
            objA = (yrg) value;
            if (objA instanceof prg) {
                objA = prg.a((prg) objA, null, wrg.a, null, null, false, false, null, null, null, 65519);
            }
        } while (!e6xVar.k(value, objA));
    }

    public final void H6() {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.m;
            value = e6xVar.getValue();
            objA = (yrg) value;
            if (objA instanceof prg) {
                objA = prg.a((prg) objA, null, null, null, null, true, false, null, null, null, 65407);
            }
        } while (!e6xVar.k(value, objA));
    }

    public final void I6(boolean z) {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.m;
            value = e6xVar.getValue();
            objA = (yrg) value;
            if (objA instanceof prg) {
                objA = prg.a((prg) objA, null, null, null, null, false, z, null, null, null, 65279);
            }
        } while (!e6xVar.k(value, objA));
    }

    public final void J6(int i) {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.m;
            value = e6xVar.getValue();
            objA = (yrg) value;
            if (objA instanceof prg) {
                objA = prg.a((prg) objA, null, new urg(i), null, null, false, false, null, null, null, 65135);
            }
        } while (!e6xVar.k(value, objA));
    }

    public final void K6(Function1 function1) {
        e6x e6xVar;
        Object value;
        yrg yrgVar;
        do {
            e6xVar = this.m;
            value = e6xVar.getValue();
            yrgVar = (yrg) value;
            if (yrgVar instanceof prg) {
                yrgVar = (yrg) function1.invoke(yrgVar);
            }
        } while (!e6xVar.k(value, yrgVar));
    }
}
