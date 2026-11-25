package defpackage;

import android.animation.TimeAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ProgressBar;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.FlyoverFragment;
import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.b;
import com.qazaqtour.qazaqtour.ui.user.reviews.FirstPartyReviewsFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.trails.ui.playpause.PlayPauseComponent;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mf9 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mf9(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                mf9 mf9Var = new mf9(obj2, continuation, (byte) 0);
                mf9Var.i = obj;
                return mf9Var;
            case 1:
                return new mf9((vmd) this.i, (w5x) obj2, continuation, (byte) 1);
            case 2:
                return new mf9((b40) this.i, (d1a) obj2, continuation, (byte) 2);
            case 3:
                mf9 mf9Var2 = new mf9(obj2, continuation, (byte) 3);
                mf9Var2.i = obj;
                return mf9Var2;
            case 4:
                return new mf9((vhi) this.i, (t5b) obj2, continuation, (byte) 4);
            case 5:
                mf9 mf9Var3 = new mf9(continuation, obj2, (byte) 5);
                mf9Var3.i = obj;
                return mf9Var3;
            case 6:
                mf9 mf9Var4 = new mf9(obj2, continuation, (byte) 6);
                mf9Var4.i = (v30) obj;
                return mf9Var4;
            case 7:
                return new mf9((qkb) this.i, (List) obj2, continuation, (byte) 7);
            case 8:
                return new mf9((k7w) this.i, (q3c) obj2, continuation, (byte) 8);
            case 9:
                mf9 mf9Var5 = new mf9(obj2, continuation, (byte) 9);
                mf9Var5.i = obj;
                return mf9Var5;
            case 10:
                mf9 mf9Var6 = new mf9(obj2, continuation, (byte) 10);
                mf9Var6.i = (v30) obj;
                return mf9Var6;
            case 11:
                mf9 mf9Var7 = new mf9(obj2, continuation, (byte) 11);
                mf9Var7.i = obj;
                return mf9Var7;
            case 12:
                mf9 mf9Var8 = new mf9(obj2, continuation, (byte) 12);
                mf9Var8.i = obj;
                return mf9Var8;
            case 13:
                mf9 mf9Var9 = new mf9((q3c) obj2, continuation, HttpConstants.CR);
                mf9Var9.i = (v30) obj;
                return mf9Var9;
            case 14:
                return new mf9((q3c) this.i, (String) obj2, continuation, (byte) 14);
            case 15:
                mf9 mf9Var10 = new mf9(obj2, continuation, (byte) 15);
                mf9Var10.i = obj;
                return mf9Var10;
            case 16:
                mf9 mf9Var11 = new mf9(obj2, continuation, (byte) 16);
                mf9Var11.i = obj;
                return mf9Var11;
            case 17:
                mf9 mf9Var12 = new mf9(obj2, continuation, (byte) 17);
                mf9Var12.i = obj;
                return mf9Var12;
            case 18:
                mf9 mf9Var13 = new mf9(obj2, continuation, (byte) 18);
                mf9Var13.i = obj;
                return mf9Var13;
            case 19:
                mf9 mf9Var14 = new mf9(obj2, continuation, (byte) 19);
                mf9Var14.i = obj;
                return mf9Var14;
            case 20:
                return new mf9((tnc) this.i, (npc) obj2, continuation, (byte) 20);
            case 21:
                return new mf9((dxc) this.i, (MatchResult) obj2, continuation, (byte) 21);
            case 22:
                return new mf9((yb1) this.i, (SnapshotStateList) obj2, continuation, (byte) 22);
            case 23:
                return new mf9((tfg) this.i, (SnapshotStateList) obj2, continuation, (byte) 23);
            case 24:
                mf9 mf9Var15 = new mf9(obj2, continuation, (byte) 24);
                mf9Var15.i = obj;
                return mf9Var15;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                mf9 mf9Var16 = new mf9(continuation, obj2, (byte) 25);
                mf9Var16.i = obj;
                return mf9Var16;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                mf9 mf9Var17 = new mf9(obj2, continuation, (byte) 26);
                mf9Var17.i = obj;
                return mf9Var17;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new mf9((xqi) this.i, (wfd) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new mf9((xqi) this.i, (nzn) obj2, continuation, (byte) 28);
            default:
                mf9 mf9Var18 = new mf9(continuation, obj2, (byte) 29);
                mf9Var18.i = obj;
                return mf9Var18;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((mf9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((mf9) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((mf9) create((v30) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((mf9) create((eub) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((mf9) create((v30) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((mf9) create((wvb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((mf9) create((ftb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((mf9) create((v30) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((mf9) create((v4c) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((mf9) create((sx10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((mf9) create((qda) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((mf9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((mf9) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((mf9) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((mf9) create((t2d) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((mf9) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((mf9) create((dr9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((mf9) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((mf9) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:265:0x0552  */
    /* JADX WARN: Code duplicated, block: B:300:0x0627  */
    /* JADX WARN: Code duplicated, block: B:480:0x0b34  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [ryk] */
    /* JADX WARN: Type inference failed for: r0v201 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [ryk] */
    /* JADX WARN: Type inference failed for: r4v79 */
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
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        tfg tfgVarH;
        nf1 mf1Var;
        Object value;
        k7w k7wVarB6;
        Object value2;
        ArrayList arrayListA0;
        List list;
        List list2;
        Object value3;
        a9b a9bVar;
        List listA;
        Object value4;
        d8c d8cVar;
        Object obj2;
        int iIntValue;
        Collection collectionValues;
        tac tacVar;
        Object value5;
        View view;
        ProgressBar progressBar;
        FlyoverAnimationView flyoverAnimationView;
        bfr bfrVar;
        FlyoverAnimationView flyoverAnimationView2;
        FlyoverAnimationView flyoverAnimationView3;
        FlyoverAnimationView flyoverAnimationView4;
        FlyoverAnimationView flyoverAnimationView5;
        FlyoverAnimationView flyoverAnimationView6;
        byte b = this.h;
        double dDoubleValue = 0.0d;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        ?? r12 = 0;
        listener = null;
        ViewPropertyAnimator listener = null;
        v30Var = null;
        v30 v30Var = null;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                ghl ghlVar = (ghl) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                d0r d0rVar = nf9.c;
                t8h t8hVar = u8h.d;
                ghlVar.e(d0rVar, t8hVar.c(jq6.i0(t8hVar.b, tos.b(if9.class)), (if9) obj3));
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) ((w5x) obj3).getValue()).booleanValue()) {
                    vmd.a((vmd) this.i);
                }
                return Unit.a;
            case 2:
                d1a d1aVar = (d1a) obj3;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                b40 b40Var = (b40) this.i;
                guq guqVar = wm.a;
                ArrayList<List> arrayList = wm.a(b40Var, cbz.Lenient).a;
                ArrayList arrayList2 = new ArrayList();
                double dB = 0.0d;
                for (List list3 : arrayList) {
                    ArrayList arrayList3 = new ArrayList();
                    int i = b3;
                    ?? r13 = r12;
                    for (Object obj4 : list3) {
                        int i2 = i + 1;
                        ?? r19 = r13;
                        if (i < 0) {
                            iz4.p();
                            throw r19;
                        }
                        vie vieVar = (vie) obj4;
                        vie vieVar2 = (vie) CollectionsKt.W(i - 1, list3);
                        if (vieVar2 != null) {
                            dB = (vieVar.b(vieVar2) / 0.001d) + dB;
                        }
                        n3l n3lVar = vieVar.d;
                        byte b5 = b4;
                        ?? yhVar = n3lVar != null ? new yh(dB, n3lVar.a) : r19;
                        if (yhVar != 0) {
                            arrayList3.add(yhVar);
                        }
                        b4 = b5;
                        i = i2;
                        r13 = r19;
                    }
                    oz4.w(arrayList2, arrayList3);
                    b3 = 0;
                    r12 = r13;
                }
                byte b6 = b4;
                ?? r110 = r12;
                yh yhVar2 = (yh) CollectionsKt.f0(arrayList2);
                double d = yhVar2 != null ? yhVar2.a : 0.0d;
                if (arrayList2.size() >= 2 && d > 0.0d) {
                    DecimalFormat decimalFormat = d1a.d;
                    d1aVar.getClass();
                    Iterator it = arrayList2.iterator();
                    if (it.hasNext()) {
                        double dMin = ((yh) it.next()).b;
                        while (it.hasNext()) {
                            dMin = Math.min(dMin, ((yh) it.next()).b);
                        }
                        Iterator it2 = arrayList2.iterator();
                        if (it2.hasNext()) {
                            double dMax = ((yh) it2.next()).b;
                            while (it2.hasNext()) {
                                dMax = Math.max(dMax, ((yh) it2.next()).b);
                                dMin = dMin;
                            }
                            if (dMin != dMax) {
                                int size = (arrayList2.size() + 119) / SyslogConstants.LOG_CLOCK;
                                ArrayList<yh> arrayList4 = new ArrayList();
                                int i3 = 0;
                                for (Object obj5 : arrayList2) {
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        iz4.p();
                                        throw r110;
                                    }
                                    if (i3 % size == 0 || i3 == arrayList2.size() - 1) {
                                        arrayList4.add(obj5);
                                    }
                                    i3 = i4;
                                }
                                ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                                for (yh yhVar3 : arrayList4) {
                                    arrayList5.add(new a1a((float) yhVar3.a, (float) yhVar3.b));
                                }
                                tfg tfgVarC0 = isg.c0(arrayList5);
                                Iterator it3 = arrayList2.iterator();
                                if (it3.hasNext()) {
                                    double dMin2 = ((yh) it3.next()).b;
                                    while (it3.hasNext()) {
                                        dMin2 = Math.min(dMin2, ((yh) it3.next()).b);
                                    }
                                    Iterator it4 = arrayList2.iterator();
                                    if (it4.hasNext()) {
                                        double dMax2 = ((yh) it4.next()).b;
                                        while (it4.hasNext()) {
                                            dMax2 = Math.max(dMax2, ((yh) it4.next()).b);
                                            d1aVar = d1aVar;
                                        }
                                        d1a d1aVar2 = d1aVar;
                                        double d2 = (dMax2 - dMin2) * 0.05d;
                                        zb30 zb30Var = new zb30((int) Math.floor(dMin2 - d2), (int) Math.ceil(dMax2 + d2));
                                        List listJ = iz4.j(new Double(0.0d), new Double(0.5d), new Double(1.0d));
                                        ArrayList arrayList6 = new ArrayList(jz4.q(10, listJ));
                                        Iterator it5 = listJ.iterator();
                                        while (it5.hasNext()) {
                                            double dDoubleValue2 = ((Number) it5.next()).doubleValue() * d;
                                            DecimalFormat decimalFormat2 = d1a.d;
                                            int i5 = c1a.a[d1aVar2.a.k().ordinal()];
                                            byte b7 = b6;
                                            if (i5 == b7) {
                                                String str = decimalFormat2.format(n3l.j(dDoubleValue2));
                                                str.getClass();
                                                mf1Var = new mf1(str);
                                            } else if (i5 == 2) {
                                                String str2 = decimalFormat2.format(n3l.i(dDoubleValue2));
                                                str2.getClass();
                                                mf1Var = new kf1(str2);
                                            } else {
                                                k530.a();
                                            }
                                            arrayList6.add(mf1Var);
                                            b6 = b7;
                                        }
                                        tfg tfgVarC1 = isg.c0(arrayList6);
                                        tyk tykVar = d1aVar2.b;
                                        tykVar.getClass();
                                        cck mapSummaryStats = b40Var.getMapSummaryStats();
                                        if (mapSummaryStats != null) {
                                            Double distanceTotal = mapSummaryStats.getDistanceTotal();
                                            ?? B = distanceTotal != null ? tykVar.b(distanceTotal.doubleValue()) : r110;
                                            Double elevationGain = mapSummaryStats.getElevationGain();
                                            tfgVarH = isg.c0(w52.v(new ryk[]{B, elevationGain != null ? tykVar.c(elevationGain.doubleValue()) : r110}));
                                        } else {
                                            tfgVarH = isg.H(new ryk[0]);
                                        }
                                        return new b1a(tfgVarC0, zb30Var, tfgVarC1, tfgVarH);
                                    }
                                    ea20.f();
                                } else {
                                    ea20.f();
                                }
                            }
                        } else {
                            ea20.f();
                        }
                    } else {
                        ea20.f();
                    }
                }
                return r110;
            case 3:
                to6 to6Var = (to6) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                w07 w07Var = (w07) obj3;
                io6 io6Var = (io6) w07Var.k;
                ln1.f0(to6Var, io6Var, null, new e1a(w07Var, r12, b3), 2);
                ln1.f0(to6Var, io6Var, null, new e1a(w07Var, r12, b4), 2);
                ln1.f0(to6Var, io6Var, null, new e1a(w07Var, r12, b2), 2);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vhi vhiVar = (vhi) this.i;
                t5b t5bVar = (t5b) obj3;
                vhiVar.getClass();
                t5bVar.getClass();
                s5b s5bVar = t5bVar.e;
                q5b q5bVar = s5bVar instanceof q5b ? (q5b) s5bVar : null;
                x3b x3bVar = q5bVar != null ? q5bVar.a : null;
                isp ispVar = x3bVar instanceof isp ? (isp) x3bVar : null;
                if (ispVar != null) {
                    ln1.f0((mr4) vhiVar.f, null, null, new ym7((Object) vhiVar, (Object) ispVar, (Continuation) r12, (byte) 29), 3);
                }
                return Unit.a;
            case 5:
                Object obj6 = this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int iIntValue2 = ((Number) obj6).intValue();
                hvb hvbVar = ((ghb) obj3).b;
                b6x b6xVar = hvbVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((k7w) b6xVar.U4()).getClass();
                    sx5 sx5Var = hvbVar.e;
                    k7wVarB6 = hvbVar.U4();
                    sx5Var.getClass();
                    k7wVarB6.getClass();
                } while (!e6xVar.k(value, k7w.c(k7wVarB6, null, null, 0, 0, iIntValue2, false, 95)));
                return Unit.a;
            case 6:
                v30 v30Var2 = (v30) this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = ((lgb) obj3).g;
                do {
                    value2 = e6xVar2.getValue();
                    jgb jgbVar = (jgb) value2;
                    List list4 = jgbVar.a;
                    arrayListA0 = v30Var2 != null ? rzi.a0(list4, v30Var2.a) : rzi.Y(list4);
                    list = jgbVar.b;
                    list2 = jgbVar.c;
                    list.getClass();
                    list2.getClass();
                } while (!e6xVar2.k(value2, new jgb(arrayListA0, list, list2)));
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                qkb qkbVar = (qkb) this.i;
                q3c q3cVar = qkbVar.a;
                List list5 = (List) obj3;
                List list6 = list5;
                q3cVar.getClass();
                list6.getClass();
                ln1.f0(a930.G(q3cVar), null, null, new v6b((Object) q3cVar, (Object) list6, (Continuation) r12, (byte) 25), 3);
                qkbVar.b.B6(list5);
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((k7w) this.i).h) {
                    q3c q3cVar2 = (q3c) obj3;
                    q3cVar2.getClass();
                    q3cVar2.n.b(new xhb(System.currentTimeMillis() / 1000.0d, q3cVar2.d2, q3cVar2.e2));
                }
                return Unit.a;
            case 9:
                eub eubVar = (eub) this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((nub) obj3).d.l(eubVar);
                return Unit.a;
            case 10:
                v30 v30Var3 = (v30) this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar3 = ((cwb) obj3).h;
                do {
                    value3 = e6xVar3.getValue();
                    a9b a9bVar2 = (a9b) value3;
                    if (v30Var3 != null) {
                        long j = v30Var3.a;
                        a9bVar = a9bVar2 != null ? new a9b(j, a9bVar2.b) : new a9b(j, j);
                    } else {
                        a9bVar = null;
                    }
                } while (!e6xVar3.k(value3, a9bVar));
                return Unit.a;
            case 11:
                wvb wvbVar = (wvb) this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((cwb) obj3).c.l(wvbVar);
                return Unit.a;
            case 12:
                ftb ftbVar = (ftb) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar4 = ((izb) obj3).c;
                etb etbVar = ftbVar instanceof etb ? (etb) ftbVar : null;
                if (etbVar != null && (listA = etbVar.a()) != null) {
                    v30Var = (v30) CollectionsKt.firstOrNull(listA);
                }
                e6xVar4.l(v30Var);
                return Unit.a;
            case 13:
                v30 v30Var4 = (v30) this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (v30Var4 != null) {
                    q3c q3cVar3 = (q3c) obj3;
                    e6x e6xVar5 = q3cVar3.k2;
                    int i6 = q3c.V2;
                    do {
                        value4 = e6xVar5.getValue();
                    } while (!e6xVar5.k(value4, nuv.g(v30Var4, (Set) value4)));
                    q3cVar3.k3(new ggb((Set) e6xVar5.getValue()));
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                z3s z3sVar = ((q3c) this.i).X;
                String str3 = (String) obj3;
                q3v q3vVar = new q3v(str3, str3, "");
                h3v h3vVar = (h3v) z3sVar;
                h3vVar.getClass();
                new de5(new qoi(h3vVar, q3vVar, (byte) 23), b4).e();
                return Unit.a;
            case 15:
                v4c v4cVar = (v4c) this.i;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                byte[] bArrDecode = Base64.getDecoder().decode(v4cVar.c);
                m4c m4cVar = (m4c) obj3;
                String str4 = v4cVar.a;
                String str5 = v4cVar.b;
                bArrDecode.getClass();
                m4cVar.d(bArrDecode, str4, str5);
                return m4cVar.c(m4cVar.c.d(), str4, bArrDecode);
            case 16:
                sx10 sx10Var = (sx10) this.i;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                n8c n8cVar = (n8c) obj3;
                e6x e6xVar6 = n8cVar.r;
                cv5 cv5Var = n8cVar.c;
                ArrayList arrayListL = iz4.l(sx10Var.a ? b8c.b : c8c.b);
                int i7 = l8c.a[sx10Var.b.ordinal()];
                if (i7 != 1) {
                    if (i7 != 2) {
                        e8c e8cVar = e8c.b;
                        obj2 = e8cVar;
                        if (i7 != 3) {
                            obj2 = e8cVar;
                            if (i7 != 4) {
                                k530.a();
                                return null;
                            }
                        }
                    } else {
                        String str6 = new SimpleDateFormat("MMM dd, yyyy", Locale.US).format(new Date());
                        str6.getClass();
                        d8cVar = new d8c(str6);
                    }
                    arrayListL.add(obj2);
                    cv5Var.getClass();
                    y7c y7cVar = new y7c(arrayListL);
                    e6xVar6.getClass();
                    e6xVar6.m(null, y7cVar);
                    if (sx10Var.c) {
                        cl20 cl20Var = n8cVar.s;
                        n8cVar.d.getClass();
                        cl20Var.b(new a8c(b4));
                    }
                    return Unit.a;
                }
                String str7 = new SimpleDateFormat("MMM dd, yyyy", Locale.US).format(new Date());
                str7.getClass();
                d8cVar = new d8c(str7);
                obj2 = d8cVar;
                arrayListL.add(obj2);
                cv5Var.getClass();
                y7c y7cVar2 = new y7c(arrayListL);
                e6xVar6.getClass();
                e6xVar6.m(null, y7cVar2);
                if (sx10Var.c) {
                    cl20 cl20Var2 = n8cVar.s;
                    n8cVar.d.getClass();
                    cl20Var2.b(new a8c(b4));
                }
                return Unit.a;
            case 17:
                qda qdaVar = (qda) this.i;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                sx5 sx5Var2 = ((sac) obj3).e;
                List<bah> list7 = qdaVar.a;
                bah bahVar = qdaVar.b;
                bah bahVar2 = qdaVar.c;
                List list8 = list7;
                if (list8 == null || list8.isEmpty()) {
                    return null;
                }
                ArrayList arrayList7 = new ArrayList();
                for (bah bahVar3 : list7) {
                    String strS = sx5.s(bahVar3, "id");
                    String strS2 = sx5.s(bahVar3, "source-layer");
                    String strS3 = sx5.s(bahVar3, LinkHeader.Parameters.Type);
                    if (strS3 == null || (!strS3.equals("fill") && !strS3.equals("line"))) {
                        strS3 = null;
                    }
                    if (strS == null || strS2 == null || strS3 == null) {
                        tacVar = null;
                    } else {
                        Long lP = sx5.p(bahVar3, "minzoom");
                        tacVar = new tac(strS, strS2, lP != null ? lP.longValue() : 0L, sx5.p(bahVar3, "maxzoom"), strS3.equals("line"));
                    }
                    if (tacVar != null) {
                        arrayList7.add(tacVar);
                    }
                }
                if (arrayList7.isEmpty()) {
                    return null;
                }
                k9h k9hVar = bahVar != null ? (k9h) bahVar.get("week") : null;
                bah bahVar4 = k9hVar instanceof bah ? (bah) k9hVar : null;
                k9h k9hVar2 = bahVar4 != null ? (k9h) bahVar4.get("values") : null;
                w8h w8hVar = k9hVar2 instanceof w8h ? (w8h) k9hVar2 : null;
                if (w8hVar != null) {
                    int size2 = w8hVar.b.size();
                    Integer numValueOf = Integer.valueOf(size2);
                    if (size2 < 1) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 12;
                    }
                } else {
                    iIntValue = 12;
                }
                t9c t9cVar = list7 != null ? (t9c) zlv.j(zlv.p(new p1d(new rz4(list7, (byte) 0), true, new rjb(sx5Var2, (byte) 18)), new rjb(sx5Var2, (byte) 19))) : null;
                k9h k9hVar3 = (bahVar2 == null || (collectionValues = bahVar2.b.values()) == null) ? null : (k9h) CollectionsKt.V(collectionValues);
                bah bahVar5 = k9hVar3 instanceof bah ? (bah) k9hVar3 : null;
                return new nac(arrayList7, iIntValue, t9cVar, bahVar5 != null ? sx5.p(bahVar5, "maxzoom") : null);
            case 18:
                ghl ghlVar2 = (ghl) this.i;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ghlVar2.d(new d0r(((x3b) obj3).a()));
                return Unit.a;
            case 19:
                ghl ghlVar3 = (ghl) this.i;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String overrideKey = ((ggc) obj3).getOverrideKey();
                overrideKey.getClass();
                ghlVar3.d(new d0r(overrideKey));
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((tnc) this.i).c.a(npc.a((npc) obj3, new nyi(), null, false, 247));
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                eza ezaVar = ((dxc) this.i).a;
                String str8 = (String) ((MatchResult) obj3).b().get(1);
                l91 l91Var = (l91) ezaVar;
                l91Var.getClass();
                str8.getClass();
                l91Var.e.remove(str8);
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yb1 yb1Var = (yb1) this.i;
                zhl zhlVar = yb1Var.c;
                if (!((Boolean) ((nqw) zhlVar.e).getValue()).booleanValue() && !((Boolean) ((nqw) zhlVar.d).getValue()).booleanValue()) {
                    oz4.A((SnapshotStateList) obj3, new oq9((Object) yb1Var, (byte) 27));
                }
                return Unit.a;
            case 23:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj3;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfg tfgVar = (tfg) this.i;
                int iQ = jz4.q(10, tfgVar);
                List<sq1> list9 = tfgVar.b;
                int iA = rjk.a(iQ);
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                for (Object obj7 : list9) {
                    linkedHashMap.put(((sq1) obj7).a, obj7);
                }
                int size3 = snapshotStateList.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    yb1 yb1Var2 = (yb1) snapshotStateList.get(i8);
                    String str9 = yb1Var2.a;
                    sq1 sq1Var = yb1Var2.b;
                    zhl zhlVar2 = yb1Var2.c;
                    sq1 sq1Var2 = (sq1) linkedHashMap.get(str9);
                    uhl uhlVar = zhlVar2.e;
                    if (sq1Var2 == null) {
                        if (((Boolean) ((nqw) uhlVar).getValue()).booleanValue()) {
                            zhlVar2.q0(Boolean.FALSE);
                        }
                    } else if (!((Boolean) ((nqw) uhlVar).getValue()).booleanValue()) {
                        zhlVar2.q0(Boolean.TRUE);
                        if (!sq1Var2.equals(sq1Var)) {
                            snapshotStateList.set(i8, yb1.a(yb1Var2, sq1Var2));
                        }
                    } else if (!sq1Var2.equals(sq1Var)) {
                        snapshotStateList.set(i8, yb1.a(yb1Var2, sq1Var2));
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ListIterator listIterator = snapshotStateList.listIterator();
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        for (sq1 sq1Var3 : list9) {
                            if (!linkedHashSet.contains(sq1Var3.a)) {
                                String str10 = sq1Var3.a;
                                zhl zhlVar3 = new zhl(Boolean.FALSE);
                                zhlVar3.q0(Boolean.TRUE);
                                Unit unit = Unit.a;
                                snapshotStateList.add(new yb1(str10, sq1Var3, zhlVar3));
                            }
                        }
                        return Unit.a;
                    }
                    linkedHashSet.add(((yb1) ueiVar.next()).a);
                }
                break;
            case 24:
                t2d t2dVar = (t2d) this.i;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar7 = ((s2d) obj3).r;
                do {
                    value5 = e6xVar7.getValue();
                } while (!e6xVar7.k(value5, t2dVar));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object obj8 = this.i;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj8).a((FirstPartyReviewsFragment) obj3);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dr9 dr9Var = (dr9) this.i;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                js1 js1Var = (js1) obj3;
                js1Var.getClass();
                dr9Var.getClass();
                js1Var.a = dr9Var;
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xqi) this.i).f((wfd) obj3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xqi) this.i).j((nzn) obj3);
                return Unit.a;
            default:
                Object obj9 = this.i;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                jld jldVar = (jld) obj9;
                FlyoverFragment flyoverFragment = (FlyoverFragment) obj3;
                if (jldVar instanceof ukd) {
                    nm00 nm00Var = flyoverFragment.i;
                    if (nm00Var != null && (flyoverAnimationView6 = nm00Var.t) != null) {
                        flyoverAnimationView6.b();
                        Unit unit2 = Unit.a;
                    }
                } else if (jldVar instanceof dld) {
                    flyoverFragment.d0(true);
                    nm00 nm00Var2 = flyoverFragment.i;
                    if (nm00Var2 != null && (flyoverAnimationView5 = nm00Var2.t) != null) {
                        int i9 = FlyoverAnimationView.l;
                        flyoverAnimationView5.i(0L);
                        Unit unit3 = Unit.a;
                    }
                } else if (jldVar instanceof ald) {
                    flyoverFragment.d0(false);
                    nm00 nm00Var3 = flyoverFragment.i;
                    if (nm00Var3 != null && (flyoverAnimationView4 = nm00Var3.t) != null) {
                        bfr bfrVar2 = flyoverAnimationView4.c;
                        if (bfrVar2 != null) {
                            TimeAnimator timeAnimator = bfrVar2.g;
                            if (timeAnimator != null) {
                                timeAnimator.pause();
                            }
                            bfrVar2.h = true;
                        }
                        Unit unit4 = Unit.a;
                    }
                } else if (jldVar instanceof xkd) {
                    ViewPropertyAnimator viewPropertyAnimator = flyoverFragment.j;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    nm00 nm00Var4 = flyoverFragment.i;
                    FlyoverFragment.b0(nm00Var4 != null ? nm00Var4.x : null);
                    nm00 nm00Var5 = flyoverFragment.i;
                    FlyoverFragment.b0(nm00Var5 != null ? nm00Var5.u : null);
                    Unit unit5 = Unit.a;
                } else if (jldVar instanceof ykd) {
                    nm00 nm00Var6 = flyoverFragment.i;
                    PlayPauseComponent playPauseComponent = nm00Var6 != null ? nm00Var6.x : null;
                    if (playPauseComponent != null && playPauseComponent.getAlpha() != 0.0f) {
                        listener = playPauseComponent.animate().alpha(0.0f).setDuration(800L).setListener(new rjd(playPauseComponent, (byte) 2));
                    }
                    flyoverFragment.j = listener;
                    Unit unit6 = Unit.a;
                } else if (jldVar instanceof gld) {
                    flyoverFragment.U(flyoverFragment.getString(R.string.route_unavailable_title), flyoverFragment.getString(R.string.route_unavailable_message), null);
                    Unit unit7 = Unit.a;
                } else if (jldVar instanceof fld) {
                    ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                    Bundle bundle = new Bundle(5);
                    bundle.putInt("KEY_CONFIRMATION_ACTION_CODE", Level.TRACE_INT);
                    confirmationDialogFragment.setArguments(bundle);
                    confirmationDialogFragment.g0(flyoverFragment.getResources().getString(R.string.retry_alert_title));
                    confirmationDialogFragment.c0(flyoverFragment.getResources().getString(R.string.retry_alert_message));
                    confirmationDialogFragment.f0(flyoverFragment.getResources().getString(R.string.retry));
                    confirmationDialogFragment.u = new pv8(flyoverFragment, b4);
                    confirmationDialogFragment.b0(flyoverFragment.getParentFragmentManager(), "FlyoverFragment");
                    Unit unit8 = Unit.a;
                } else if (jldVar instanceof bld) {
                    flyoverFragment.d0(false);
                    b bVarC0 = flyoverFragment.c0();
                    nm00 nm00Var7 = flyoverFragment.i;
                    if (nm00Var7 != null && (flyoverAnimationView3 = nm00Var7.t) != null) {
                        bfr bfrVar3 = flyoverAnimationView3.c;
                        Double dValueOf = bfrVar3 != null ? Double.valueOf(bfrVar3.i) : null;
                        if (dValueOf != null) {
                            dDoubleValue = dValueOf.doubleValue();
                        }
                    }
                    bVarC0.I6(new qgq(dDoubleValue));
                    Unit unit9 = Unit.a;
                } else if (jldVar instanceof cld) {
                    nm00 nm00Var8 = flyoverFragment.i;
                    if (nm00Var8 == null || (flyoverAnimationView = nm00Var8.t) == null || (bfrVar = flyoverAnimationView.c) == null || bfrVar.g == null || bfrVar.i <= 0.0d) {
                        flyoverFragment.c0().I6(rgq.a);
                    } else {
                        b bVarC1 = flyoverFragment.c0();
                        nm00 nm00Var9 = flyoverFragment.i;
                        if (nm00Var9 != null && (flyoverAnimationView2 = nm00Var9.t) != null) {
                            bfr bfrVar4 = flyoverAnimationView2.c;
                            Double dValueOf2 = bfrVar4 != null ? Double.valueOf(bfrVar4.i) : null;
                            if (dValueOf2 != null) {
                                dDoubleValue = dValueOf2.doubleValue();
                            }
                        }
                        bVarC1.I6(new sgq(dDoubleValue));
                    }
                    flyoverFragment.d0(true);
                    Unit unit10 = Unit.a;
                } else if (jldVar instanceof eld) {
                    flyoverFragment.d0(true);
                    flyoverFragment.c0().I6(rgq.b);
                    Unit unit11 = Unit.a;
                } else if (jldVar instanceof zkd) {
                    nm00 nm00Var10 = flyoverFragment.i;
                    if (nm00Var10 != null && (progressBar = nm00Var10.v) != null) {
                        progressBar.setVisibility(((zkd) jldVar).a ? 0 : 8);
                    }
                    nm00 nm00Var11 = flyoverFragment.i;
                    if (nm00Var11 != null && (view = nm00Var11.w) != null) {
                        view.setVisibility(((zkd) jldVar).a ? 0 : 8);
                    }
                    Unit unit12 = Unit.a;
                } else if (jldVar instanceof tkd) {
                    flyoverFragment.d0(false);
                    Unit unit13 = Unit.a;
                } else if (Intrinsics.f(jldVar, vkd.a)) {
                    q qVarRequireActivity = flyoverFragment.requireActivity();
                    qVarRequireActivity.getClass();
                    qVarRequireActivity.getWindow().setFlags(16, 16);
                    Unit unit14 = Unit.a;
                } else if (Intrinsics.f(jldVar, ild.a)) {
                    q qVarRequireActivity2 = flyoverFragment.requireActivity();
                    qVarRequireActivity2.getClass();
                    qVarRequireActivity2.getWindow().clearFlags(16);
                    Unit unit15 = Unit.a;
                } else if (Intrinsics.f(jldVar, hld.a)) {
                    baw bawVar = flyoverFragment.g;
                    if (bawVar == null) {
                        Intrinsics.l("showUpsell");
                        throw null;
                    }
                    q qVarRequireActivity3 = flyoverFragment.requireActivity();
                    qVarRequireActivity3.getClass();
                    ((car) bawVar).c(qVarRequireActivity3, UpsellTrigger.Feature.Paywall.FlyoversPreview, flyoverFragment.k);
                    flyoverFragment.c0().v = false;
                    Unit unit16 = Unit.a;
                } else {
                    if (!Intrinsics.f(jldVar, wkd.a)) {
                        k530.a();
                        return null;
                    }
                    flyoverFragment.a0();
                    Unit unit17 = Unit.a;
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mf9(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mf9(Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
