package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class phc extends io3 {
    public final UpsellTrigger a;
    public final ov9 b;
    public final h1e c;

    public phc(UpsellTrigger upsellTrigger, ov9 ov9Var, h1e h1eVar) {
        upsellTrigger.getClass();
        h1eVar.getClass();
        this.a = upsellTrigger;
        this.b = ov9Var;
        this.c = h1eVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x037c  */
    /* JADX WARN: Code duplicated, block: B:101:0x037f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0396  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b6 A[LOOP:0: B:118:0x03b0->B:120:0x03b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:128:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:130:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:131:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:133:0x0400  */
    /* JADX WARN: Code duplicated, block: B:135:0x040f  */
    /* JADX WARN: Code duplicated, block: B:139:0x042d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0435  */
    /* JADX WARN: Code duplicated, block: B:142:0x043d  */
    /* JADX WARN: Code duplicated, block: B:145:0x044f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0453  */
    /* JADX WARN: Code duplicated, block: B:155:0x039c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0270  */
    /* JADX WARN: Code duplicated, block: B:59:0x0281  */
    /* JADX WARN: Code duplicated, block: B:61:0x028a  */
    /* JADX WARN: Code duplicated, block: B:62:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x02db  */
    /* JADX WARN: Code duplicated, block: B:75:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0306  */
    /* JADX WARN: Code duplicated, block: B:79:0x0319  */
    /* JADX WARN: Code duplicated, block: B:81:0x031d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0330  */
    /* JADX WARN: Code duplicated, block: B:86:0x0353  */
    /* JADX WARN: Code duplicated, block: B:88:0x0360  */
    /* JADX WARN: Code duplicated, block: B:89:0x0363  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x0367  */
    /* JADX WARN: Code duplicated, block: B:92:0x036a  */
    /* JADX WARN: Code duplicated, block: B:94:0x036e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0371  */
    /* JADX WARN: Code duplicated, block: B:97:0x0375  */
    /* JADX WARN: Code duplicated, block: B:98:0x0378  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.cj10
    public final Object b(List list, y20 y20Var, yk6 yk6Var) {
        ohc ohcVar;
        Object next;
        Object objJ;
        nnx nnxVar;
        y20 y20Var2;
        y20 y20Var3;
        xk10 xk10Var;
        nnx nnxVarA;
        char c;
        lm10 lm10Var;
        pm10 om10Var;
        um10 um10Var;
        Object objN0;
        y20 y20Var4;
        xk10 xk10Var2;
        lm10 lm10Var2;
        Object obj;
        y20 y20Var5;
        boolean z;
        vei veiVarB;
        lnx lnxVar;
        List<bge> listJ;
        ArrayList arrayList;
        Iterable iterableA;
        eic eicVar;
        Iterator it;
        float f;
        cpy bpyVar;
        xl10 xl10Var;
        if (yk6Var instanceof ohc) {
            ohcVar = (ohc) yk6Var;
            int i = ohcVar.p;
            if ((i & Level.ALL_INT) != 0) {
                ohcVar.p = i - Level.ALL_INT;
            } else {
                ohcVar = new ohc(this, yk6Var);
            }
        } else {
            ohcVar = new ohc(this, yk6Var);
        }
        ohc ohcVar2 = ohcVar;
        Object obj2 = ohcVar2.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ohcVar2.p;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj2);
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                inx inxVar = onx.Companion;
                y20.Companion.getClass();
                nnxVarA = b20.a((y20) next);
                inxVar.getClass();
            } while (!inx.e(nnxVarA));
            y20 y20Var6 = (y20) next;
            y20.Companion.getClass();
            nnx nnxVarA2 = b20.a(y20Var);
            xk10 xk10VarD = yk10.d(this.a, nnxVarA2);
            ohcVar2.h = y20Var;
            ohcVar2.i = y20Var6;
            ohcVar2.j = nnxVarA2;
            ohcVar2.k = xk10VarD;
            ohcVar2.p = 1;
            objJ = iyi.J(this.b, nnxVarA2, ohcVar2);
            if (objJ != vo6Var) {
                nnxVar = nnxVarA2;
                y20Var2 = y20Var6;
                y20Var3 = y20Var;
                xk10Var = xk10VarD;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            xk10 xk10Var3 = ohcVar2.k;
            nnx nnxVar2 = ohcVar2.j;
            y20 y20Var7 = ohcVar2.i;
            y20 y20Var8 = ohcVar2.h;
            hzg.W(obj2);
            objJ = obj2;
            y20Var3 = y20Var8;
            nnxVar = nnxVar2;
            y20Var2 = y20Var7;
            xk10Var = xk10Var3;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = ohcVar2.m;
            lm10Var2 = ohcVar2.l;
            xk10Var2 = ohcVar2.k;
            Object obj3 = ohcVar2.j;
            y20Var5 = ohcVar2.i;
            y20Var4 = ohcVar2.h;
            hzg.W(obj2);
            obj = obj3;
        }
        veiVarB = a.b();
        veiVarB.add((um10) obj2);
        if (lm10Var2 != null) {
            veiVarB.add(lm10Var2);
        }
        xk10Var2.getClass();
        obj.getClass();
        lnxVar = lnx.INSTANCE;
        if (obj.equals(lnxVar)) {
            lnxVar.getClass();
            if (lnxVar.equals(lnxVar)) {
                xl10Var = new xl10(iz4.j(eic.RouteAssistant, eic.AdvancedMapLayers, eic.CustomRoutes, eic.UnlimitedDownloads));
            } else {
                if (lnxVar.equals(mnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                xl10Var = new xl10(iz4.j(eic.MapDownload, eic.TrailFlyover, eic.WrongTurnAlerts, eic.LiveShare));
            }
            iterableA = iz4.j(xl10Var, yk10.a());
        } else {
            if (obj.equals(mnx.INSTANCE)) {
                k530.a();
                return null;
            }
            vei veiVarB2 = a.b();
            if (!(xk10Var2 instanceof uj10) || (xk10Var2 instanceof gk10)) {
                listJ = iz4.j(afe.b, ffe.b, age.b);
            } else if (xk10Var2 instanceof sj10) {
                listJ = iz4.j(afe.b, ofe.b, age.b);
            } else if (xk10Var2 instanceof ak10) {
                listJ = iz4.j(afe.b, mee.b, age.b);
            } else {
                listJ = iz4.j(afe.b, mee.b, ofe.b);
            }
            arrayList = new ArrayList();
            for (bge bgeVar : listJ) {
                bgeVar.getClass();
                if (bgeVar instanceof afe) {
                    eicVar = eic.MapDownload;
                } else if (bgeVar instanceof ffe) {
                    eicVar = eic.ParkDownload;
                } else if (bgeVar instanceof age) {
                    eicVar = eic.WrongTurnAlerts;
                } else if (bgeVar instanceof mee) {
                    eicVar = eic.AdvancedConditions;
                } else if (bgeVar instanceof ufe) {
                    eicVar = eic.ThreeDMap;
                } else if (!(bgeVar instanceof uee) || (bgeVar instanceof dfe)) {
                    eicVar = eic.ClimbsAndSights;
                } else if ((bgeVar instanceof ofe) && !(bgeVar instanceof nfe)) {
                    eicVar = null;
                } else {
                    eicVar = eic.Wearables;
                }
                if (eicVar != null) {
                    arrayList.add(eicVar);
                }
            }
            veiVarB2.add(new xl10(arrayList));
            iterableA = a.a(veiVarB2);
        }
        it = iterableA.iterator();
        while (it.hasNext()) {
            veiVarB.add((xm10) it.next());
        }
        veiVarB.add(iyi.o());
        if (y20Var5 != null && xk10Var2.equals(ak10.h)) {
            if (y20Var5 instanceof x20) {
                bpyVar = new bpy(R.string.mod_upsell_primary_button_trial_offer_try_peak_free);
            } else if (y20Var5 instanceof e20) {
                bpyVar = new uoy(R.string.mod_upsell_primary_button_promo_peak, dpy.f(mri.J((e20) y20Var5, false)));
            } else {
                if (y20Var5 instanceof u20) {
                    k530.a();
                    return null;
                }
                bpyVar = new bpy(R.string.mod_upsell_primary_button_standard_peak);
            }
            veiVarB.add(new em10(bpyVar));
        }
        tfg tfgVarC0 = isg.c0(a.a(veiVarB));
        cm10 cm10VarW = d3j.w(y20Var4, z);
        mx8 mx8Var = zfx.a;
        py8 py8Var = py8.d;
        if (obj.equals(lnx.INSTANCE)) {
            zfx.b.getClass();
            f = y29.H;
        } else {
            if (obj.equals(mnx.INSTANCE)) {
                k530.a();
                return null;
            }
            zfx.b.getClass();
            f = y29.G;
        }
        return new qp10(tfgVarC0, cm10VarW, new np10(f, 7, false));
        boolean zBooleanValue = ((Boolean) objJ).booleanValue();
        y20.Companion.getClass();
        y20Var3.getClass();
        boolean z2 = y20Var3 instanceof x20;
        if (z2) {
            h1e h1eVar = this.c;
            h1eVar.getClass();
            l1e l1eVarA = h1eVar.b.a((x20) y20Var3);
            nnxVar.getClass();
            c = 0;
            lm10Var = new lm10(new e5w(l1eVarA, nnxVar), new bpy(R.string.mod_upsell_timeline_title));
        } else {
            c = 0;
            lm10Var = null;
        }
        gjk gjkVar = gjk.t;
        adb adbVar = new adb(1, this.c, h1e.class, "getPricingText", "getPricingText(Lcom/qazaqtour/infra/purchases/domain/subscription/QazaqTourSubscription$TrialOffer;)Lcom/qazaqtour/denali/core/resourceful/TextUnresolved;", 0, (byte) 23);
        qs qsVar = new qs((Object) this, (Object) xk10Var, continuation, (byte) 24);
        ohcVar2.h = y20Var3;
        ohcVar2.i = y20Var2;
        ohcVar2.j = nnxVar;
        ohcVar2.k = xk10Var;
        ohcVar2.l = lm10Var;
        ohcVar2.m = zBooleanValue;
        ohcVar2.p = 2;
        if (y20Var3 instanceof u20) {
            if (zBooleanValue) {
                xk10Var.getClass();
                u20 u20Var = (u20) y20Var3;
                mm10 mm10Var = new mm10(chj.Z(b20.c(u20Var.a())));
                bpy bpyVar2 = new bpy(xk10Var.c());
                cpy[] cpyVarArr = new cpy[1];
                cpyVarArr[c] = dpy.f(u20Var.b.b.c);
                objN0 = new um10(bpyVar2, mm10Var, new rm10(dpy.g(R.string.spotlight_upsell_upgrade_refund_subtitle, cpyVarArr)), xk10Var.b(), 40);
            } else {
                u20 u20Var2 = (u20) y20Var3;
                xk10Var.getClass();
                mm10 mm10VarT = rzi.T(b20.c(u20Var2.a()));
                bpy bpyVar3 = new bpy(xk10Var.c());
                m10 m10Var = u20Var2.b;
                apy apyVarF = dpy.f(m10Var.b.c);
                apy apyVar = new apy(mri.H(m10Var));
                cpy[] cpyVarArr2 = new cpy[2];
                cpyVarArr2[c] = apyVarF;
                cpyVarArr2[1] = apyVar;
                um10Var = new um10(bpyVar3, mm10VarT, new rm10(new uoy(R.string.spotlight_upsell_sticky_footer_standard_pricing_text, cpyVarArr2)), xk10Var.b(), 40);
                objN0 = um10Var;
            }
        } else if (z2) {
            objN0 = gjkVar.N0((x20) y20Var3, xk10Var, qsVar, adbVar, ohcVar2);
        } else {
            if (!(y20Var3 instanceof e20)) {
                k530.a();
                return null;
            }
            e20 e20Var = (e20) y20Var3;
            xk10Var.getClass();
            nnx nnxVarC = b20.c(e20Var.a());
            nnxVarC.getClass();
            if (nnxVarC instanceof lnx) {
                om10Var = new mm10(chj.Z(nnxVarC));
            } else {
                if (!(nnxVarC instanceof mnx)) {
                    k530.a();
                    return null;
                }
                om10Var = new om10(new c5w(new bpy(R.string.spotlight_upsell_offline_maps_discount_eyebrow_label)));
            }
            pm10 pm10Var = om10Var;
            int iA = xk10Var.a();
            boolean z3 = c;
            cpy[] cpyVarArr3 = new cpy[1];
            cpyVarArr3[z3 ? 1 : 0] = new apy(mri.J(e20Var, z3));
            um10Var = new um10(new uoy(iA, cpyVarArr3), pm10Var, new rm10(new uoy(R.string.spotlight_upsell_sticky_footer_discount_pricing_text, dpy.f(e20Var.c.c), dpy.f(e20Var.b.b.c))), xk10Var.b(), 40);
            objN0 = um10Var;
        }
        if (objN0 != vo6Var) {
            y20Var4 = y20Var3;
            xk10Var2 = xk10Var;
            lm10Var2 = lm10Var;
            obj = nnxVar;
            y20Var5 = y20Var2;
            obj2 = objN0;
            z = zBooleanValue;
            veiVarB = a.b();
            veiVarB.add((um10) obj2);
            if (lm10Var2 != null) {
                veiVarB.add(lm10Var2);
            }
            xk10Var2.getClass();
            obj.getClass();
            lnxVar = lnx.INSTANCE;
            if (obj.equals(lnxVar)) {
                lnxVar.getClass();
                if (lnxVar.equals(lnxVar)) {
                    xl10Var = new xl10(iz4.j(eic.RouteAssistant, eic.AdvancedMapLayers, eic.CustomRoutes, eic.UnlimitedDownloads));
                } else {
                    if (lnxVar.equals(mnx.INSTANCE)) {
                        k530.a();
                        return null;
                    }
                    xl10Var = new xl10(iz4.j(eic.MapDownload, eic.TrailFlyover, eic.WrongTurnAlerts, eic.LiveShare));
                }
                iterableA = iz4.j(xl10Var, yk10.a());
            } else {
                if (obj.equals(mnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                vei veiVarB3 = a.b();
                if (!(xk10Var2 instanceof uj10)) {
                    listJ = iz4.j(afe.b, ffe.b, age.b);
                } else if (xk10Var2 instanceof sj10) {
                    listJ = iz4.j(afe.b, ofe.b, age.b);
                } else if (xk10Var2 instanceof ak10) {
                    listJ = iz4.j(afe.b, mee.b, age.b);
                } else {
                    listJ = iz4.j(afe.b, mee.b, ofe.b);
                }
                arrayList = new ArrayList();
                while (r8.hasNext()) {
                    bgeVar.getClass();
                    if (bgeVar instanceof afe) {
                        eicVar = eic.MapDownload;
                    } else if (bgeVar instanceof ffe) {
                        eicVar = eic.ParkDownload;
                    } else if (bgeVar instanceof age) {
                        eicVar = eic.WrongTurnAlerts;
                    } else if (bgeVar instanceof mee) {
                        eicVar = eic.AdvancedConditions;
                    } else if (bgeVar instanceof ufe) {
                        eicVar = eic.ThreeDMap;
                    } else if (!(bgeVar instanceof uee)) {
                        eicVar = eic.ClimbsAndSights;
                    } else if (bgeVar instanceof ofe) {
                        eicVar = eic.Wearables;
                    } else {
                        eicVar = null;
                    }
                    if (eicVar != null) {
                        arrayList.add(eicVar);
                    }
                }
                veiVarB3.add(new xl10(arrayList));
                iterableA = a.a(veiVarB3);
            }
            it = iterableA.iterator();
            while (it.hasNext()) {
                veiVarB.add((xm10) it.next());
            }
            veiVarB.add(iyi.o());
            if (y20Var5 != null) {
                if (y20Var5 instanceof x20) {
                    bpyVar = new bpy(R.string.mod_upsell_primary_button_trial_offer_try_peak_free);
                } else if (y20Var5 instanceof e20) {
                    bpyVar = new uoy(R.string.mod_upsell_primary_button_promo_peak, dpy.f(mri.J((e20) y20Var5, false)));
                } else {
                    if (y20Var5 instanceof u20) {
                        k530.a();
                        return null;
                    }
                    bpyVar = new bpy(R.string.mod_upsell_primary_button_standard_peak);
                }
                veiVarB.add(new em10(bpyVar));
            }
            tfg tfgVarC1 = isg.c0(a.a(veiVarB));
            cm10 cm10VarW2 = d3j.w(y20Var4, z);
            mx8 mx8Var2 = zfx.a;
            py8 py8Var2 = py8.d;
            if (obj.equals(lnx.INSTANCE)) {
                zfx.b.getClass();
                f = y29.H;
            } else {
                if (obj.equals(mnx.INSTANCE)) {
                    k530.a();
                    return null;
                }
                zfx.b.getClass();
                f = y29.G;
            }
            return new qp10(tfgVarC1, cm10VarW2, new np10(f, 7, false));
        }
        return vo6Var;
    }
}
