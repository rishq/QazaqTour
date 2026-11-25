package defpackage;

import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v61 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v61() {
        super(3, null);
        this.h = (byte) 3;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 3;
        switch (this.h) {
            case 0:
                return new v61(this.j, (Continuation) obj3, (byte) 0).invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                v61 v61Var = new v61((int) b, (Continuation) obj3, (byte) 1);
                v61Var.i = zBooleanValue;
                v61Var.j = (eg7) obj2;
                return v61Var.invokeSuspend(Unit.a);
            case 2:
                return new v61(this.j, (Continuation) obj3, (byte) 2).invokeSuspend(Unit.a);
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                v61 v61Var2 = new v61(b, (Continuation) obj3, b);
                v61Var2.j = (nsy) obj;
                v61Var2.i = zBooleanValue2;
                return v61Var2.invokeSuspend(Unit.a);
            case 4:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                v61 v61Var3 = new v61((int) b, (Continuation) obj3, (byte) 4);
                v61Var3.i = zBooleanValue3;
                v61Var3.j = (s5w) obj2;
                return v61Var3.invokeSuspend(Unit.a);
            case 5:
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                v61 v61Var4 = new v61((int) b, (Continuation) obj3, (byte) 5);
                v61Var4.j = (guj) obj;
                v61Var4.i = zBooleanValue4;
                return v61Var4.invokeSuspend(Unit.a);
            case 6:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                v61 v61Var5 = new v61((int) b, (Continuation) obj3, (byte) 6);
                v61Var5.i = zBooleanValue5;
                v61Var5.j = (aub) obj2;
                return v61Var5.invokeSuspend(Unit.a);
            case 7:
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                v61 v61Var6 = new v61((int) b, (Continuation) obj3, (byte) 7);
                v61Var6.j = (pyi) obj;
                v61Var6.i = zBooleanValue6;
                return v61Var6.invokeSuspend(Unit.a);
            case 8:
                boolean zBooleanValue7 = ((Boolean) obj2).booleanValue();
                v61 v61Var7 = new v61((int) b, (Continuation) obj3, (byte) 8);
                v61Var7.j = (ify) obj;
                v61Var7.i = zBooleanValue7;
                return v61Var7.invokeSuspend(Unit.a);
            case 9:
                boolean zBooleanValue8 = ((Boolean) obj2).booleanValue();
                v61 v61Var8 = new v61((int) b, (Continuation) obj3, (byte) 9);
                v61Var8.j = (hel) obj;
                v61Var8.i = zBooleanValue8;
                return v61Var8.invokeSuspend(Unit.a);
            case 10:
                boolean zBooleanValue9 = ((Boolean) obj).booleanValue();
                v61 v61Var9 = new v61((int) b, (Continuation) obj3, (byte) 10);
                v61Var9.i = zBooleanValue9;
                v61Var9.j = (t1m) obj2;
                return v61Var9.invokeSuspend(Unit.a);
            case 11:
                boolean zBooleanValue10 = ((Boolean) obj2).booleanValue();
                v61 v61Var10 = new v61((int) b, (Continuation) obj3, (byte) 11);
                v61Var10.j = (t60) obj;
                v61Var10.i = zBooleanValue10;
                return v61Var10.invokeSuspend(Unit.a);
            case 12:
                boolean zBooleanValue11 = ((Boolean) obj2).booleanValue();
                v61 v61Var11 = new v61((int) b, (Continuation) obj3, (byte) 12);
                v61Var11.j = (b1l) obj;
                v61Var11.i = zBooleanValue11;
                return v61Var11.invokeSuspend(Unit.a);
            case 13:
                boolean zBooleanValue12 = ((Boolean) obj2).booleanValue();
                v61 v61Var12 = new v61(b, (Continuation) obj3, HttpConstants.CR);
                v61Var12.j = (feo) obj;
                v61Var12.i = zBooleanValue12;
                return v61Var12.invokeSuspend(Unit.a);
            case 14:
                boolean zBooleanValue13 = ((Boolean) obj2).booleanValue();
                v61 v61Var13 = new v61((int) b, (Continuation) obj3, (byte) 14);
                v61Var13.j = (d4b) obj;
                v61Var13.i = zBooleanValue13;
                return v61Var13.invokeSuspend(Unit.a);
            case 15:
                boolean zBooleanValue14 = ((Boolean) obj2).booleanValue();
                v61 v61Var14 = new v61((int) b, (Continuation) obj3, (byte) 15);
                v61Var14.j = (e92) obj;
                v61Var14.i = zBooleanValue14;
                return v61Var14.invokeSuspend(Unit.a);
            case 16:
                boolean zBooleanValue15 = ((Boolean) obj).booleanValue();
                Object obj4 = ((gct) obj2).b;
                v61 v61Var15 = new v61((int) b, (Continuation) obj3, (byte) 16);
                v61Var15.i = zBooleanValue15;
                v61Var15.j = obj4;
                return v61Var15.invokeSuspend(Unit.a);
            case 17:
                boolean zBooleanValue16 = ((Boolean) obj2).booleanValue();
                v61 v61Var16 = new v61((int) b, (Continuation) obj3, (byte) 17);
                v61Var16.j = (String) obj;
                v61Var16.i = zBooleanValue16;
                return v61Var16.invokeSuspend(Unit.a);
            case 18:
                boolean zBooleanValue17 = ((Boolean) obj).booleanValue();
                v61 v61Var17 = new v61((int) b, (Continuation) obj3, (byte) 18);
                v61Var17.i = zBooleanValue17;
                v61Var17.j = (Map) obj2;
                return v61Var17.invokeSuspend(Unit.a);
            case 19:
                boolean zBooleanValue18 = ((Boolean) obj2).booleanValue();
                v61 v61Var18 = new v61((int) b, (Continuation) obj3, (byte) 19);
                v61Var18.j = (zm9) obj;
                v61Var18.i = zBooleanValue18;
                return v61Var18.invokeSuspend(Unit.a);
            case 20:
                boolean zBooleanValue19 = ((Boolean) obj2).booleanValue();
                v61 v61Var19 = new v61((int) b, (Continuation) obj3, (byte) 20);
                v61Var19.j = (h99) obj;
                v61Var19.i = zBooleanValue19;
                return v61Var19.invokeSuspend(Unit.a);
            case 21:
                ((Boolean) obj2).getClass();
                v61 v61Var20 = new v61((int) b, (Continuation) obj3, (byte) 21);
                v61Var20.j = (r0s) obj;
                return v61Var20.invokeSuspend(Unit.a);
            case 22:
                boolean zBooleanValue20 = ((Boolean) obj).booleanValue();
                v61 v61Var21 = new v61((int) b, (Continuation) obj3, (byte) 22);
                v61Var21.i = zBooleanValue20;
                v61Var21.j = (eez) obj2;
                return v61Var21.invokeSuspend(Unit.a);
            case 23:
                boolean zBooleanValue21 = ((Boolean) obj2).booleanValue();
                v61 v61Var22 = new v61((int) b, (Continuation) obj3, (byte) 23);
                v61Var22.j = (dez) obj;
                v61Var22.i = zBooleanValue21;
                return v61Var22.invokeSuspend(Unit.a);
            case 24:
                boolean zBooleanValue22 = ((Boolean) obj).booleanValue();
                v61 v61Var23 = new v61((int) b, (Continuation) obj3, (byte) 24);
                v61Var23.i = zBooleanValue22;
                v61Var23.j = (f3r) obj2;
                return v61Var23.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue23 = ((Boolean) obj).booleanValue();
                v61 v61Var24 = new v61((int) b, (Continuation) obj3, (byte) 25);
                v61Var24.i = zBooleanValue23;
                v61Var24.j = (p0u) obj2;
                return v61Var24.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v0, types: [gel] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ae0 ae0Var;
        String string;
        boolean z = false;
        byte b = 1;
        ?? r5 = 0;
        String str = null;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    tar tarVar = (tar) this.j;
                    this.i = true;
                    e5n e5nVar = e5n.b;
                    pi9 pi9Var = pi9.a;
                    Object objK0 = ln1.K0(e5nVar.plus(boj.a), new sar(tarVar, r5, b), this);
                    Object obj2 = objK0;
                    if (objK0 != vo6Var) {
                        obj2 = Unit.a;
                    }
                    if (obj2 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                boolean z3 = this.i;
                eg7 eg7Var = (eg7) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z3 || eg7Var == null) {
                    return null;
                }
                return eg7Var;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    ca8 ca8Var = (ca8) this.j;
                    this.i = true;
                    if (ca8Var.b(this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                nsy nsyVar = (nsy) this.j;
                boolean z5 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nsyVar.getClass();
                return nsy.a(nsyVar, z5);
            case 4:
                boolean z6 = this.i;
                s5w s5wVar = (s5w) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                char c = ecb.a[s5wVar.f.ordinal()] == 1 ? (char) 3 : (char) 4;
                ov0 ov0Var = c == 3 ? ov0.ExploreListView : ov0.ExploreMapView;
                if (c == 3 && z6) {
                    ae0Var = ae0.ExploreTabListViewParkMode;
                } else if (c != 3 || z6) {
                    ae0Var = z6 ? ae0.ExploreTabMapViewParkMode : ae0.ExploreTabMapView;
                } else {
                    ae0Var = ae0.ExploreTabListView;
                }
                return new da4(ov0Var, ae0Var);
            case 5:
                guj gujVar = (guj) this.j;
                boolean z7 = this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new y7k(z7, gujVar.b);
            case 6:
                boolean z8 = this.i;
                aub aubVar = (aub) this.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if ((aubVar instanceof vtb) && !z8 && !(aubVar instanceof cub) && !(aubVar instanceof bub)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                pyi pyiVar = (pyi) this.j;
                boolean z9 = this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(pyiVar, Boolean.valueOf(z9));
            case 8:
                ify ifyVar = (ify) this.j;
                boolean z10 = this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return z10 ? ifyVar : ify.CONTROL;
            case 9:
                hel helVar = (hel) this.j;
                boolean z11 = this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ?? r6 = helVar instanceof gel ? (gel) helVar : 0;
                return r6 != 0 ? gel.a(r6, null, null, null, z11, 63) : helVar;
            case 10:
                boolean z12 = this.i;
                t1m t1mVar = (t1m) this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z12 && (t1mVar == t1m.InProgress || t1mVar == t1m.Paused)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                t60 t60Var = (t60) this.j;
                boolean z13 = this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(t60Var != null || z13);
            case 12:
                b1l b1lVar = (b1l) this.j;
                boolean z14 = this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (b1lVar == null || !z14 || b1lVar.d() <= 1) {
                    return null;
                }
                return b1lVar;
            case 13:
                feo feoVar = (feo) this.j;
                boolean z15 = this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i = wdo.a[feoVar.ordinal()];
                if (i == 1) {
                    return null;
                }
                if (i == 2) {
                    return new vdo(new bpy(R.string.outdoor_lens_fab_title_outdoors), z15);
                }
                if (i == 3) {
                    return new vdo(new bpy(R.string.outdoor_lens_fab_title_surroundings), z15);
                }
                k530.a();
                return null;
            case 14:
                d4b d4bVar = (d4b) this.j;
                boolean z16 = this.i;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (d4bVar != null || z16) {
                    return new jsp(d4bVar, z16);
                }
                return null;
            case 15:
                e92 e92Var = (e92) this.j;
                boolean z17 = this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z17) {
                    return e92Var;
                }
                return null;
            case 16:
                boolean z18 = this.i;
                Object obj3 = this.j;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ect ectVar = gct.c;
                if (obj3 instanceof fct) {
                    obj3 = null;
                }
                dus dusVar = (dus) obj3;
                if (dusVar != null) {
                    if (dusVar instanceof hts) {
                        string = "Not Connected";
                    } else if (dusVar instanceof gts) {
                        string = "Ineligible for Rei Discounts";
                    } else if (dusVar instanceof dts) {
                        StringBuilder sb = new StringBuilder("Free User\nREI Offers:\n");
                        Iterator it = ((dts) dusVar).b.iterator();
                        while (it.hasNext()) {
                            sb.append(waj.P((wrs) it.next()));
                            sb.append('\n');
                        }
                        string = sb.toString();
                    } else if (dusVar instanceof wts) {
                        StringBuilder sb2 = new StringBuilder("Premium User | Discount Inactive | Claim Eligible\n");
                        wts wtsVar = (wts) dusVar;
                        rkx rkxVar = wtsVar.b;
                        sb2.append("Current Tier: ".concat(zvz.E(rkxVar.b)));
                        sb2.append('\n');
                        sb2.append("Current Platform: " + rkxVar.h);
                        sb2.append('\n');
                        sb2.append("Current Renewal Date: " + rkxVar.a.format(DateTimeFormatter.ISO_DATE));
                        sb2.append("\nREI Offers:\n");
                        Iterator it2 = wtsVar.c.iterator();
                        while (it2.hasNext()) {
                            sb2.append(waj.P((wrs) it2.next()));
                            sb2.append('\n');
                        }
                        string = sb2.toString();
                    } else if (dusVar instanceof aus) {
                        StringBuilder sb3 = new StringBuilder("Premium User | Discount Inactive | Pending Discount Claimed\n");
                        aus ausVar = (aus) dusVar;
                        rkx rkxVar2 = ausVar.b;
                        sb3.append("Current Tier: ".concat(zvz.E(rkxVar2.b)));
                        sb3.append('\n');
                        sb3.append("Current Platform: " + rkxVar2.h);
                        sb3.append('\n');
                        sb3.append("Current Renewal Date: " + rkxVar2.a.format(DateTimeFormatter.ISO_DATE));
                        sb3.append("\nPending REI Offer Claimed:\n");
                        sb3.append(waj.P(ausVar.c));
                        sb3.append('\n');
                        string = sb3.toString();
                    } else if (dusVar instanceof sts) {
                        StringBuilder sb4 = new StringBuilder("Premium User | Discount Active | Claim Ineligible\n");
                        sts stsVar = (sts) dusVar;
                        rkx rkxVar3 = stsVar.b;
                        sb4.append("Current Tier: ".concat(zvz.E(rkxVar3.b)));
                        sb4.append('\n');
                        sb4.append("Current Platform: " + rkxVar3.h);
                        sb4.append('\n');
                        sb4.append("Current Renewal Date: " + rkxVar3.a.format(DateTimeFormatter.ISO_DATE));
                        sb4.append('\n');
                        wrs wrsVar = stsVar.d;
                        if (wrsVar != null) {
                            sb4.append("REI Upgrade Offer:\n");
                            sb4.append(waj.P(wrsVar));
                            sb4.append('\n');
                        }
                        string = sb4.toString();
                    } else if (dusVar instanceof pts) {
                        StringBuilder sb5 = new StringBuilder("Premium User | Discount Active | Claim Eligible\n");
                        pts ptsVar = (pts) dusVar;
                        rkx rkxVar4 = ptsVar.b;
                        sb5.append("Current Tier: ".concat(zvz.E(rkxVar4.b)));
                        sb5.append('\n');
                        sb5.append("Current Platform: " + rkxVar4.h);
                        sb5.append('\n');
                        sb5.append("Current Renewal Date: " + rkxVar4.a.format(DateTimeFormatter.ISO_DATE));
                        sb5.append('\n');
                        sb5.append(waj.P(ptsVar.c));
                        sb5.append('\n');
                        string = sb5.toString();
                    } else {
                        if (!(dusVar instanceof mts)) {
                            k530.a();
                            return null;
                        }
                        StringBuilder sb6 = new StringBuilder("Premium User | Discount Active | Pending Discount Claimed\n");
                        mts mtsVar = (mts) dusVar;
                        rkx rkxVar5 = mtsVar.b;
                        sb6.append("Current Tier: ".concat(zvz.E(rkxVar5.b)));
                        sb6.append('\n');
                        sb6.append("Current Platform: " + rkxVar5.h);
                        sb6.append('\n');
                        sb6.append("Current Renewal Date: " + rkxVar5.a.format(DateTimeFormatter.ISO_DATE));
                        sb6.append("\nPending REI Offer Claimed:\n");
                        sb6.append(waj.P(mtsVar.c));
                        sb6.append('\n');
                        string = sb6.toString();
                    }
                    str = string;
                }
                return new zss(str, z18);
            case 17:
                String str2 = (String) this.j;
                boolean z19 = this.i;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!StringsKt.T(str2) || z19);
            case 18:
                boolean z20 = this.i;
                Map map = (Map) this.j;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z20) {
                    return map;
                }
                return null;
            case 19:
                zm9 zm9Var = (zm9) this.j;
                boolean z21 = this.i;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new zm9(zm9Var.a, zm9Var.b, z21);
            case 20:
                h99 h99Var = (h99) this.j;
                boolean z22 = this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new l200(h99Var, z22);
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (z23) {
                    if (z23) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                r0s r0sVar = (r0s) this.j;
                this.i = true;
                Object objA = r0sVar.a(this);
                return objA == vo6Var22 ? vo6Var22 : objA;
            case 22:
                boolean z24 = this.i;
                eez eezVar = (eez) this.j;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z24 && eezVar == eez.OFF) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 23:
                dez dezVar = (dez) this.j;
                boolean z25 = this.i;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(dezVar, Boolean.valueOf(z25));
            case 24:
                boolean z26 = this.i;
                f3r f3rVar = (f3r) this.j;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((f3rVar instanceof b3r) && z26) ? new qzz(tzz.b) : pzz.a;
            default:
                boolean z27 = this.i;
                p0u p0uVar = (p0u) this.j;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (z27 && p0uVar != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v61(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v61(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.j = obj;
    }
}
