package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qie extends io3 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;

    public qie(bte bteVar, c1e c1eVar) {
        bteVar.getClass();
        c1eVar.getClass();
        this.b = bteVar;
        this.c = c1eVar;
    }

    @Override // defpackage.io3, defpackage.cj10
    public Object a(sp10 sp10Var, y20 y20Var, v9l v9lVar) {
        switch (this.a) {
            case 1:
                sp10Var.getClass();
                y20Var.getClass();
                byte b = 2;
                sp10 sp10VarA0 = s2j.a0(sp10Var, new xrs(y20Var, b));
                if (sp10VarA0 instanceof qp10) {
                    qp10 qp10Var = (qp10) sp10VarA0;
                    cm10 cm10Var = qp10Var.c;
                    cm10Var.getClass();
                    sp10VarA0 = qp10.c(qp10Var, null, cm10.d(cm10Var, false, sz6.a(y20Var), new bpy(R.string.mod_upsell_sticky_subtitle_default), 121), null, 5);
                } else if (!(sp10VarA0 instanceof rp10)) {
                    k530.a();
                    return null;
                }
                return s2j.a0(s2j.b0(sp10VarA0, new knv(this, y20Var, b)), new knv(this, y20Var, (byte) 3));
            default:
                return super.a(sp10Var, y20Var, v9lVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0314  */
    /* JADX WARN: Code duplicated, block: B:120:0x0331  */
    /* JADX WARN: Code duplicated, block: B:129:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:62:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:95:0x0287  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.cj10
    public final Object b(List list, y20 y20Var, yk6 yk6Var) {
        pie pieVar;
        qm10 qm10Var;
        lm10 lm10Var;
        xl10 xl10Var;
        boolean z;
        vei veiVar;
        vei veiVar2;
        xl10 xl10Var2;
        Object next;
        y20 y20Var2;
        Iterator it;
        Object next2;
        cpy cpyVarQ0;
        lnv lnvVar;
        y20 y20Var3;
        y20 y20Var4 = y20Var;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                if (yk6Var instanceof pie) {
                    pieVar = (pie) yk6Var;
                    int i = pieVar.m;
                    if ((i & Level.ALL_INT) != 0) {
                        pieVar.m = i - Level.ALL_INT;
                    } else {
                        pieVar = new pie(this, yk6Var);
                    }
                } else {
                    pieVar = new pie(this, yk6Var);
                }
                Object objE = pieVar.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = pieVar.m;
                if (i2 != 0) {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    veiVar = pieVar.j;
                    veiVar2 = pieVar.i;
                    y20Var4 = pieVar.h;
                    hzg.W(objE);
                    veiVar.add((wl10) objE);
                    veiVar.add(new jm10());
                    veiVar.add(new wm10(dpy.g(R.string.privacy_and_terms_links, new bpy(R.string.link_privacy), new bpy(R.string.link_terms))));
                    tfg tfgVarC0 = isg.c0(a.a(veiVar2));
                    y20Var4.getClass();
                    return new qp10(tfgVarC0, new cm10(sz6.a(y20Var4), new bpy(R.string.mod_upsell_sticky_subtitle_default), SyslogConstants.LOG_CLOCK));
                }
                hzg.W(objE);
                boolean z2 = list.size() > 1;
                vei veiVarB = a.b();
                veiVarB.add(new tl10(sl10.Start));
                Object obj = this.c;
                if (!z2) {
                    Class<c1e> cls = c1e.class;
                    rud rudVar = new rud(1, (c1e) obj, cls, "getPricingText", "getPricingText(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 16);
                    rud rudVar2 = new rud(1, (c1e) obj, cls, "getTitle", "getTitle(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 17);
                    y20Var4.getClass();
                    y20.Companion.getClass();
                    nnx nnxVarC = b20.c(y20Var4.a());
                    if (Intrinsics.f(nnxVarC, mnx.INSTANCE) || Intrinsics.f(nnxVarC, lnx.INSTANCE)) {
                        qm10Var = new qm10(gjk.Q0(y20Var4, rudVar2), new nm10(chj.Z(b20.c(y20Var4.a()))), new sm10(qri.M(y20Var4, rudVar)), 8);
                    } else {
                        k530.a();
                    }
                    return null;
                }
                rud rudVar3 = new rud(1, (c1e) obj, c1e.class, "getTitle", "getTitle(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 15);
                List list2 = list;
                Iterator it2 = list2.iterator();
                do {
                    if (it2.hasNext()) {
                        next = it2.next();
                        y20.Companion.getClass();
                    } else {
                        next = null;
                    }
                    y20Var2 = (y20) next;
                    it = list2.iterator();
                    do {
                        if (it.hasNext()) {
                            next2 = it.next();
                            y20.Companion.getClass();
                        } else {
                            next2 = null;
                        }
                        y20 y20Var5 = (y20) next2;
                        if (y20Var2 != null || y20Var5 == null) {
                            cpyVarQ0 = gjk.Q0((y20) CollectionsKt.U(list), rudVar3);
                        } else {
                            y20.Companion.getClass();
                            boolean z3 = y20Var2 instanceof e20;
                            if (z3 && (y20Var5 instanceof e20)) {
                                cpyVarQ0 = new uoy(R.string.mod_upsell_title_promo_offer_dual_or_upgrade, (cpy[]) Arrays.copyOf(new cpy[]{new apy(mri.J((e20) y20Var5, false))}, 1));
                            } else if (z3) {
                                cpyVarQ0 = new uoy(R.string.mod_upsell_title_promo_offer_plus_only, (cpy[]) Arrays.copyOf(new cpy[]{new apy(mri.J((e20) y20Var2, false))}, 1));
                            } else if (y20Var5 instanceof e20) {
                                cpyVarQ0 = new uoy(R.string.mod_upsell_title_promo_offer_peak_only, (cpy[]) Arrays.copyOf(new cpy[]{new apy(mri.J((e20) y20Var5, false))}, 1));
                            } else if (y20Var5 instanceof x20) {
                                cpyVarQ0 = (cpy) rudVar3.invoke(y20Var5);
                            } else {
                                cpyVarQ0 = y20Var2 instanceof x20 ? (cpy) rudVar3.invoke(y20Var2) : new bpy(R.string.mod_upsell_title_standard_offer_peak);
                            }
                        }
                        qm10Var = new qm10(cpyVarQ0, (nm10) null, (tm10) null, 14);
                    } while (!Intrinsics.f(b20.a((y20) next2), lnx.INSTANCE));
                    y20 y20Var6 = (y20) next2;
                    if (y20Var2 != null) {
                        cpyVarQ0 = gjk.Q0((y20) CollectionsKt.U(list), rudVar3);
                    } else {
                        cpyVarQ0 = gjk.Q0((y20) CollectionsKt.U(list), rudVar3);
                    }
                    qm10Var = new qm10(cpyVarQ0, (nm10) null, (tm10) null, 14);
                } while (!Intrinsics.f(b20.a((y20) next), mnx.INSTANCE));
                y20Var2 = (y20) next;
                it = list2.iterator();
                do {
                    if (it.hasNext()) {
                        next2 = it.next();
                        y20.Companion.getClass();
                    } else {
                        next2 = null;
                    }
                    y20 y20Var7 = (y20) next2;
                    if (y20Var2 != null) {
                        cpyVarQ0 = gjk.Q0((y20) CollectionsKt.U(list), rudVar3);
                    } else {
                        cpyVarQ0 = gjk.Q0((y20) CollectionsKt.U(list), rudVar3);
                    }
                    qm10Var = new qm10(cpyVarQ0, (nm10) null, (tm10) null, 14);
                } while (!Intrinsics.f(b20.a((y20) next2), lnx.INSTANCE));
                y20 y20Var8 = (y20) next2;
                if (y20Var2 != null) {
                    cpyVarQ0 = gjk.Q0((y20) CollectionsKt.U(list), rudVar3);
                } else {
                    cpyVarQ0 = gjk.Q0((y20) CollectionsKt.U(list), rudVar3);
                }
                qm10Var = new qm10(cpyVarQ0, (nm10) null, (tm10) null, 14);
                veiVarB.add(qm10Var);
                if (z2) {
                    lm10Var = null;
                } else {
                    y20.Companion.getClass();
                    y20Var4.getClass();
                    if (y20Var4 instanceof x20) {
                        x20 x20Var = (x20) y20Var4;
                        nnx nnxVarC2 = b20.c(x20Var.a);
                        c1e c1eVar = (c1e) obj;
                        c1eVar.getClass();
                        l1e l1eVarA = c1eVar.b.a(x20Var);
                        nnxVarC2.getClass();
                        lm10Var = new lm10(new e5w(l1eVarA, nnxVarC2), new bpy(R.string.mod_upsell_timeline_title));
                    } else {
                        lm10Var = null;
                    }
                }
                if (lm10Var != null) {
                    veiVarB.add(lm10Var);
                }
                if (z2) {
                    veiVarB.add(gsv.s(24, y20Var4.a(), list, new rud(1, (c1e) obj, c1e.class, "getPricingText", "getPricingText(Lcom/alltrails/infra/purchases/domain/subscription/AllTrailsSubscription$TrialOffer;)Lcom/alltrails/denali/core/resourceful/TextUnresolved;", 0, (byte) 18)));
                }
                if (list.size() == 1) {
                    y20.Companion.getClass();
                    if (b20.a(y20Var4) instanceof mnx) {
                        nnx nnxVarC3 = b20.c(y20Var4.a());
                        nnxVarC3.getClass();
                        if (nnxVarC3.equals(lnx.INSTANCE)) {
                            xl10Var2 = new xl10(iz4.j(eic.RouteAssistant, eic.AdvancedMapLayers, eic.CustomRoutes, eic.UnlimitedDownloads));
                        } else {
                            if (!nnxVarC3.equals(mnx.INSTANCE)) {
                                k530.a();
                                return null;
                            }
                            xl10Var2 = new xl10(iz4.j(eic.MapDownload, eic.TrailFlyover, eic.WrongTurnAlerts, eic.LiveShare));
                        }
                        xl10Var = xl10Var2;
                    } else {
                        xl10Var = null;
                    }
                } else {
                    xl10Var = null;
                }
                if (xl10Var != null) {
                    veiVarB.add(xl10Var);
                }
                evg evgVar = evg.j;
                if (z2) {
                    z = false;
                } else {
                    y20.Companion.getClass();
                    if (Intrinsics.f(b20.a(y20Var4), mnx.INSTANCE)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                lfc lfcVar = new lfc((Object) this, (Continuation) null, (byte) 25);
                pieVar.h = y20Var4;
                pieVar.i = veiVarB;
                pieVar.j = veiVarB;
                pieVar.m = 1;
                objE = evgVar.E(y20Var4, z, lfcVar, pieVar);
                if (objE == vo6Var) {
                    return vo6Var;
                }
                veiVar = veiVarB;
                veiVar2 = veiVar;
                veiVar.add((wl10) objE);
                veiVar.add(new jm10());
                veiVar.add(new wm10(dpy.g(R.string.privacy_and_terms_links, new bpy(R.string.link_privacy), new bpy(R.string.link_terms))));
                tfg tfgVarC1 = isg.c0(a.a(veiVar2));
                y20Var4.getClass();
                return new qp10(tfgVarC1, new cm10(sz6.a(y20Var4), new bpy(R.string.mod_upsell_sticky_subtitle_default), SyslogConstants.LOG_CLOCK));
            default:
                if (yk6Var instanceof lnv) {
                    lnvVar = (lnv) yk6Var;
                    int i3 = lnvVar.k;
                    if ((i3 & Level.ALL_INT) != 0) {
                        lnvVar.k = i3 - Level.ALL_INT;
                    } else {
                        lnvVar = new lnv(this, yk6Var);
                    }
                } else {
                    lnvVar = new lnv(this, yk6Var);
                }
                Object objB = lnvVar.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = lnvVar.k;
                if (i4 == 0) {
                    hzg.W(objB);
                    cj10 cj10Var = (cj10) this.b;
                    lnvVar.h = y20Var4;
                    lnvVar.k = 1;
                    objB = cj10Var.b(list, y20Var4, lnvVar);
                    if (objB == vo6Var2) {
                        return vo6Var2;
                    }
                    y20Var3 = y20Var4;
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    y20Var3 = lnvVar.h;
                    hzg.W(objB);
                }
                tp10 tp10Var = (tp10) objB;
                sp10 sp10Var = tp10Var instanceof sp10 ? (sp10) tp10Var : null;
                return sp10Var != null ? s2j.a0(s2j.b0(sp10Var, new knv(this, y20Var3, b)), new knv(this, y20Var3, b2)) : tp10Var;
        }
    }

    public qie(io3 io3Var, rnv rnvVar) {
        io3Var.getClass();
        this.b = io3Var;
        this.c = rnvVar;
    }
}
