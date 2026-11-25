package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import com.alltrails.alltrails.R;
import com.alltrails.model.MapIdentifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ihz extends vb3 {
    public final l8i e;
    public final riz f;
    public final ygz g;
    public final z930 h;
    public final n0g i;
    public final i9p j;
    public final c6x k;
    public final e6x l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v1, types: [e6x] */
    /* JADX WARN: Type inference failed for: r1v2, types: [c6x] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public ihz(l8i l8iVar, riz rizVar, ygz ygzVar, z930 z930Var, osy osyVar, mlw mlwVar, n0g n0gVar, i9p i9pVar, int i) {
        MapIdentifier mapIdentifier;
        super(rizVar.a);
        ?? O = 0;
        O = 0;
        z930Var = (i & 8) != 0 ? null : z930Var;
        n0gVar = (i & 64) != 0 ? null : n0gVar;
        i9pVar = (i & 128) != 0 ? null : i9pVar;
        l8iVar.getClass();
        ygzVar.getClass();
        mlwVar.getClass();
        this.e = l8iVar;
        this.f = rizVar;
        this.g = ygzVar;
        this.h = z930Var;
        this.i = n0gVar;
        this.j = i9pVar;
        if (osyVar != null) {
            tc5 tc5Var = rizVar.f.b;
            if (tc5Var != null && (mapIdentifier = tc5Var.toMapIdentifier()) != null) {
                nw3 nw3VarI = cn1.i(osyVar.c(mapIdentifier));
                Long mapLocalId = mapIdentifier.getMapLocalId();
                O = oo3.U(ued.a(swi.D(ued.a(new nfd(nw3VarI, ((cmw) mlwVar).e(b40.c.m30constructorimpl(mapLocalId != null ? mapLocalId.longValue() : -1L)), new nti(3, O, (byte) 1)), new ya0((Object) this, (Continuation) O, (byte) 11)), un9.a), new lpn((byte) 19)), vbh.B(l8iVar.getLifecycle()), i5w.b, pm9.c);
            }
            O = O == 0 ? al6.O(pm9.c) : O;
        }
        this.k = O;
        this.l = al6.O(Boolean.FALSE);
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        dhz dhzVar = (dhz) dj20Var;
        dhzVar.getClass();
        riz rizVar = this.f;
        q(dhzVar, rizVar.b, rizVar.c, rizVar.d, rizVar.e, rizVar.f, i);
    }

    @Override // defpackage.ub3
    public final void c(dj20 dj20Var, int i, List list) {
        ihz ihzVar;
        int i2;
        dhz dhzVar = (dhz) dj20Var;
        dhzVar.getClass();
        list.getClass();
        if (list.isEmpty()) {
            b(dhzVar, i);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof List) {
                arrayList.add(obj);
            }
        }
        for (biz bizVar : jz4.r(arrayList)) {
            int iC = yjx.C(bizVar);
            if (iC == 0) {
                ihzVar = this;
                i2 = i;
                if (!(((zhz) bizVar).a instanceof xgz)) {
                    k530.a();
                    return;
                }
                Boolean bool = Boolean.TRUE;
                e6x e6xVar = ihzVar.l;
                e6xVar.getClass();
                e6xVar.m(null, bool);
            } else {
                if (iC != 1) {
                    k530.a();
                    return;
                }
                piz pizVar = ((aiz) bizVar).a;
                riz rizVar = this.f;
                piz pizVar2 = rizVar.b;
                if (pizVar instanceof liz) {
                    pizVar2 = pizVar;
                }
                liz lizVar = (liz) pizVar2;
                piz pizVar3 = rizVar.c;
                if (pizVar instanceof niz) {
                    pizVar3 = pizVar;
                }
                niz nizVar = (niz) pizVar3;
                piz pizVar4 = rizVar.d;
                if (pizVar instanceof miz) {
                    pizVar4 = pizVar;
                }
                miz mizVar = (miz) pizVar4;
                piz pizVar5 = rizVar.e;
                if (pizVar instanceof kiz) {
                    pizVar5 = pizVar;
                }
                kiz kizVar = (kiz) pizVar5;
                oiz oizVar = rizVar.f;
                if (!(pizVar instanceof oiz)) {
                    pizVar = oizVar;
                }
                ihzVar = this;
                i2 = i;
                ihzVar.q(dhzVar, lizVar, nizVar, mizVar, kizVar, (oiz) pizVar, i2);
            }
            this = ihzVar;
            i = i2;
        }
    }

    @Override // defpackage.ub3
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final o8f d(View view) {
        view.getClass();
        o8f o8fVar = new o8f(l(view));
        ((dhz) o8fVar.b).s.setViewCompositionStrategy(new fe20(this.e));
        return o8fVar;
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        if (ub3Var instanceof ihz) {
            ihz ihzVar = (ihz) ub3Var;
            riz rizVar = ihzVar.f;
            if (ihzVar.c == this.c) {
                riz rizVar2 = this.f;
                rizVar2.getClass();
                rizVar.getClass();
                List list = rizVar.i;
                List list2 = rizVar2.i;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    if (!Intrinsics.f((piz) obj, (piz) list2.get(i))) {
                        arrayList.add(obj);
                    }
                    i = i2;
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new aiz((piz) it.next()));
                }
                y9a y9aVar = y9a.b;
                lvp lvpVar = rizVar.c.a;
                lvp lvpVar2 = rizVar2.c.a;
                List listW = p45.w(y9aVar, (lvpVar instanceof kvp) && (lvpVar2 instanceof kvp) && ((Number) ((kvp) lvpVar).a).intValue() != ((Number) ((kvp) lvpVar2).a).intValue(), xgz.a);
                ArrayList arrayList3 = new ArrayList(jz4.q(10, listW));
                Iterator it2 = listW.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new zhz((xgz) it2.next()));
                }
                return jz4.r(iz4.j(arrayList2, arrayList3));
            }
        }
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.trail_card_composable_layout;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        ihz ihzVar = ub3Var instanceof ihz ? (ihz) ub3Var : null;
        return Intrinsics.f(ihzVar != null ? ihzVar.f : null, this.f);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        dhz dhzVarU = dhz.u(view);
        s7j.U(dhzVarU, this.e);
        return dhzVarU;
    }

    @Override // defpackage.ub3
    public final boolean m(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof ihz;
    }

    public final void q(dhz dhzVar, liz lizVar, niz nizVar, miz mizVar, kiz kizVar, oiz oizVar, int i) {
        boolean z;
        Context context = dhzVar.d.getContext();
        context.getClass();
        Integer numValueOf = Integer.valueOf(R.string.space);
        lizVar.getClass();
        nizVar.getClass();
        mizVar.getClass();
        kizVar.getClass();
        oizVar.getClass();
        ArrayList arrayList = lizVar.c;
        int i2 = lizVar.f;
        List listF0 = arrayList.size() >= 2 ? CollectionsKt.F0(2, arrayList) : arrayList;
        List listQ = arrayList.size() > 2 ? CollectionsKt.Q(2, arrayList) : y9a.b;
        String strC = null;
        SpannableString spannableStringU = ofj.u(listF0, context, null, new lox(numValueOf, 2), 12);
        SpannableString spannableStringU2 = ofj.u(listQ, context, null, new lox(numValueOf, 2), 12);
        Integer num = (Integer) yg8.i0(nizVar.a);
        byte b = 0;
        boolean z2 = (num != null ? num.intValue() : 0) > 0;
        tc5 tc5Var = oizVar.b;
        if (tc5Var != null) {
            z = x2j.d0(tc5Var.getMapLocalId()) || x2j.d0(tc5Var.getMapRemoteId());
        } else {
            z = false;
        }
        int i3 = i2 < 1 ? 1 : i2;
        tfg tfgVar = new tfg(i3, new um2(lizVar, context, (byte) 20));
        if (i2 > 0) {
            ydg ydgVar = rdg.a;
            ri1.a.getClass();
            strC = c0f.C(lizVar.a.b(), new ydg(250, 250), ri1.a(context), u2j.I());
        }
        dhzVar.s.setContent(new gh5(true, -1582053050, new hhz(this, lizVar, new jhz(i, lizVar.a, oizVar.b, lizVar.b, lizVar.d, spannableStringU, spannableStringU2, z2, mizVar.a, kizVar.a, z, tfgVar, strC, odg.m580constructorimpl(lizVar.g), i3, lizVar.j, lizVar.k), b)));
    }
}
