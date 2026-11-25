package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.work.impl.WorkDatabase_Impl;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.rpc.Error;
import com.qazaqtour.model.rpc.ErrorCollection;
import com.qazaqtour.model.rpc.response.BaseResponse;
import com.qazaqtour.multiuseravatar.MultiUserAvatar;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s9j {
    public static final bl20 A(ol20 ol20Var, ceh cehVar, String str, il20 il20Var, hw6 hw6Var) {
        s0f s0fVarE;
        if (il20Var != null) {
            ll20 viewModelStore = ol20Var.getViewModelStore();
            viewModelStore.getClass();
            hw6Var.getClass();
            s0fVarE = new s0f(viewModelStore, il20Var, hw6Var);
        } else if (ol20Var instanceof ijf) {
            ll20 viewModelStore2 = ol20Var.getViewModelStore();
            il20 defaultViewModelProviderFactory = ((ijf) ol20Var).getDefaultViewModelProviderFactory();
            viewModelStore2.getClass();
            defaultViewModelProviderFactory.getClass();
            hw6Var.getClass();
            s0fVarE = new s0f(viewModelStore2, defaultViewModelProviderFactory, hw6Var);
        } else {
            s0fVarE = dbu.e(ol20Var, null, 6);
        }
        if (str == null) {
            return s0fVarE.s(cehVar);
        }
        cehVar.getClass();
        return ((euw) s0fVarE.c).l(cehVar, str);
    }

    public static final mq0 B(r20 r20Var) {
        r20Var.getClass();
        int i = zpr.a[r20Var.ordinal()];
        if (i == 1) {
            return mq0.FreeTrial;
        }
        if (i == 2) {
            return mq0.Promo;
        }
        if (i == 3) {
            return mq0.NonTrial;
        }
        k530.a();
        return null;
    }

    public static final long C(eny enyVar, int i, boolean z, boolean z2) {
        tel telVar = enyVar.b;
        long j = enyVar.c;
        int iD = telVar.d(i);
        if (iD >= telVar.f) {
            return 9205357640488583168L;
        }
        boolean z3 = enyVar.a(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == enyVar.i(i);
        telVar.k(i);
        int length = ((vf1) telVar.a.b).c.length();
        ArrayList arrayList = telVar.h;
        j2p j2pVar = (j2p) arrayList.get(i == length ? arrayList.size() - 1 : vbh.w(i, arrayList));
        q71 q71Var = j2pVar.a;
        int iD2 = j2pVar.d(i);
        bny bnyVar = q71Var.d;
        return (((long) Float.floatToRawIntBits(ixr.c(z3 ? bnyVar.h(iD2, false) : bnyVar.i(iD2, false), 0.0f, (int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(ixr.c(telVar.b(iD), 0.0f, (int) (j & 4294967295L)))) & 4294967295L);
    }

    public static final ycd D(x930 x930Var, UUID uuid) {
        x930Var.getClass();
        uuid.getClass();
        List<String> listC = a.c(String.valueOf(uuid));
        StringBuilder sbN = coi.n("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = listC.size();
        p45.l(size, sbN);
        sbN.append(")");
        ivt ivtVarA = ivt.a(size, sbN.toString());
        byte b = 1;
        int i = 1;
        for (String str : listC) {
            if (str == null) {
                ivtVarA.t(i);
            } else {
                ivtVarA.r0(i, str);
            }
            i++;
        }
        return j740.v(new dbe(jq6.w((WorkDatabase_Impl) x930Var.a, new String[]{"WorkTag", "WorkProgress", "workspec"}, new w930(x930Var, ivtVarA, b)), (byte) 9));
    }

    public static final ycd E(x930 x930Var, io6 io6Var, String str) {
        x930Var.getClass();
        io6Var.getClass();
        str.getClass();
        ivt ivtVarA = ivt.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        ivtVarA.r0(1, str);
        return p45.G(j740.v(new dbe(jq6.w((WorkDatabase_Impl) x930Var.a, new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, new w930(x930Var, ivtVarA, (byte) 3)), (byte) 8)), io6Var);
    }

    public static boolean F(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && LinkHeader.Parameters.Media.equals(uri.getAuthority());
    }

    public static final j8j G(j8j j8jVar, double d) {
        j8jVar.getClass();
        double d2 = j8jVar.a;
        double dM = ghj.M(d2);
        double dM2 = ghj.M(j8jVar.b);
        double dM3 = ghj.M(d);
        double dU = 10.0d / nn1.u(d2);
        double dAsin = Math.asin((Math.cos(dM3) * Math.sin(dU) * Math.cos(dM)) + (Math.cos(dU) * Math.sin(dM)));
        return new j8j((dAsin * 180.0d) / 3.141592653589793d, ((Math.atan2(Math.cos(dM) * (Math.sin(dU) * Math.sin(dM3)), Math.cos(dU) - (Math.sin(dAsin) * Math.sin(dM))) + dM2) * 180.0d) / 3.141592653589793d, j8jVar.c);
    }

    public static final long H(long j) {
        float f = z1o.f(j);
        return (((long) Float.floatToRawIntBits(z1o.g(j))) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final String I(y20 y20Var) {
        String str;
        e20 e20Var = y20Var instanceof e20 ? (e20) y20Var : null;
        return (e20Var == null || (str = e20Var.e) == null) ? "" : str;
    }

    public static boolean J(od10 od10Var, od10 od10Var2) {
        od10Var.getClass();
        od10Var2.getClass();
        return coj.L(w2l.q, od10Var, od10Var2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final ArrayList K(List list) {
        ?? arrayList;
        list.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bit bitVar = (bit) it.next();
            if (!(bitVar instanceof uht)) {
                arrayList = y9a.b;
                break;
                break;
            }
            List list2 = ((uht) bitVar).c;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList = y9a.b;
                        break;
                    }
                    if (!((wht) it2.next()).c) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : list2) {
                            if (((wht) obj).c) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayList = new ArrayList(jz4.q(10, arrayList3));
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((wht) it3.next()).a);
                        }
                        break;
                    }
                }
            } else {
                arrayList = y9a.b;
                break;
                break;
            }
            oz4.w(arrayList2, (Iterable) arrayList);
        }
        return arrayList2;
    }

    public static final xz6 L(upa upaVar) {
        h17 e17Var;
        h17 f17Var;
        rwl rwlVar;
        xpa xpaVar = upaVar.a;
        vie vieVar = new vie(xpaVar.a, xpaVar.b, xpaVar.c);
        String str = upaVar.b;
        double d = upaVar.c;
        vpa vpaVar = upaVar.d;
        eqa eqaVar = vpaVar.a;
        Long l = vpaVar.b;
        if (eqaVar == null) {
            if (l != null) {
                f17Var = new f17(l.longValue());
            } else {
                e17Var = g17.a;
            }
            return new xz6(vieVar, str, d, f17Var);
        }
        switch (xzt.a[eqaVar.ordinal()]) {
            case 1:
                rwlVar = rwl.Start;
                break;
            case 2:
                rwlVar = rwl.End;
                break;
            case 3:
                rwlVar = rwl.Continue;
                break;
            case 4:
                rwlVar = rwl.SlightLeft;
                break;
            case 5:
                rwlVar = rwl.Left;
                break;
            case 6:
                rwlVar = rwl.SharpLeft;
                break;
            case 7:
                rwlVar = rwl.SlightRight;
                break;
            case 8:
                rwlVar = rwl.Right;
                break;
            case 9:
                rwlVar = rwl.SharpRight;
                break;
            case 10:
                rwlVar = rwl.UTurnLeft;
                break;
            case 11:
                rwlVar = rwl.UTurnRight;
                break;
            case 12:
                rwlVar = rwl.KeepLeft;
                break;
            case 13:
                rwlVar = rwl.KeepRight;
                break;
            case 14:
                rwlVar = rwl.RoundaboutLeft;
                break;
            case 15:
                rwlVar = rwl.RoundaboutRight;
                break;
            case 16:
                rwlVar = rwl.RoundaboutStraight;
                break;
            default:
                k530.a();
                return null;
        }
        e17Var = new e17(rwlVar);
        f17Var = e17Var;
        return new xz6(vieVar, str, d, f17Var);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v4 ??, still in use, count: 1, list:
          (r8v4 ?? I:??[OBJECT, ARRAY]) from 0x03a0: INVOKE (r3v12 ?? I:java.util.ArrayList), (r8v4 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: java.util.ArrayList.add(java.lang.Object):boolean A[MD:(E):boolean (c)] (LINE:929)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final defpackage.g800 M(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v4 ??, still in use, count: 1, list:
          (r8v4 ?? I:??[OBJECT, ARRAY]) from 0x03a0: INVOKE (r3v12 ?? I:java.util.ArrayList), (r8v4 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: java.util.ArrayList.add(java.lang.Object):boolean A[MD:(E):boolean (c)] (LINE:929)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r21v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final ArrayList N(List list) {
        ?? arrayList;
        list.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bit bitVar = (bit) it.next();
            if (!(bitVar instanceof vht)) {
                arrayList = y9a.b;
                break;
                break;
            }
            List list2 = ((vht) bitVar).c;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList = y9a.b;
                        break;
                    }
                    if (!((wht) it2.next()).c) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : list2) {
                            if (((wht) obj).c) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayList = new ArrayList(jz4.q(10, arrayList3));
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((wht) it3.next()).a);
                        }
                        break;
                    }
                }
            } else {
                arrayList = y9a.b;
                break;
                break;
            }
            oz4.w(arrayList2, (Iterable) arrayList);
        }
        return arrayList2;
    }

    public static final aq0 O(nnx nnxVar) {
        nnxVar.getClass();
        if (nnxVar.equals(jnx.INSTANCE)) {
            return aq0.Free;
        }
        if (nnxVar.equals(mnx.INSTANCE)) {
            return aq0.Plus;
        }
        if (nnxVar.equals(lnx.INSTANCE)) {
            return aq0.Peak;
        }
        k530.a();
        return null;
    }

    public static final vqr P(sqr sqrVar, long j, String str, oq0 oq0Var, mq0 mq0Var) {
        String str2;
        String str3;
        oq0Var.getClass();
        String strValueOf = "";
        if (sqrVar instanceof iqr) {
            str2 = "ClientError.PrePurchaseServerCheck.AlreadyPlus";
        } else if (sqrVar instanceof gqr) {
            str2 = "ClientError.PrePurchaseServerCheck.GenericError";
        } else if (sqrVar.equals(eqr.b)) {
            str2 = "ClientError.PrePurchaseServerCheck.AccountOnHold";
        } else if (sqrVar instanceof fqr) {
            str2 = "ClientError.PrePurchaseServerCheck.CrossPlatformError";
        } else if (sqrVar.equals(kqr.b)) {
            str2 = "ClientError.UpsellShownByError";
        } else if (sqrVar instanceof jqr) {
            str2 = "ClientError.UpdateUserOnClientFailed";
        } else if (sqrVar instanceof hqr) {
            str2 = "ClientError.PrePurchaseServerCheck.NoValidStoreSubToResume";
        } else if (sqrVar instanceof lqr) {
            str2 = "RegistrationError.AccountCollision";
        } else if (sqrVar instanceof mqr) {
            String str4 = ((mqr) sqrVar).b;
            strValueOf = str4 != null ? str4 : "";
            str2 = "RegistrationError.GenericServerError";
        } else {
            if (!(sqrVar instanceof nqr)) {
                if (sqrVar instanceof pqr) {
                    oqr oqrVarI = x9j.I((pqr) sqrVar);
                    String strConcat = "StoreError.PurchaseFailed: ".concat(oqrVarI.a);
                    strValueOf = String.valueOf(oqrVarI.b);
                    str3 = strConcat;
                } else if (sqrVar instanceof qqr) {
                    str2 = "StoreError.RestorePurchaseFailure";
                } else {
                    if (!(sqrVar instanceof rqr)) {
                        k530.a();
                        return null;
                    }
                    strValueOf = ((rqr) sqrVar).b;
                    str2 = "StoreError.StoreOpenFailed";
                }
                return new vqr(str, strValueOf, str3, oq0Var.getAnalyticsValue(), mq0Var, String.valueOf(j));
            }
            str2 = "RegistrationError.NotUpgradedToPlus";
        }
        str3 = str2;
        return new vqr(str, strValueOf, str3, oq0Var.getAnalyticsValue(), mq0Var, String.valueOf(j));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0052  */
    public static final ArrayList Q(List list) {
        Iterable iterableM0;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bit bitVar = (bit) it.next();
            if (bitVar instanceof ait) {
                pr4 pr4Var = ((ait) bitVar).b;
                if (pr4Var.equals(new or4(1.0f, 5.0f))) {
                    iterableM0 = y9a.b;
                } else {
                    iterableM0 = CollectionsKt.M0(new IntRange((int) ((Number) pr4Var.f()).floatValue(), (int) ((Number) pr4Var.l()).floatValue(), 1));
                }
            } else {
                iterableM0 = y9a.b;
            }
            oz4.w(arrayList, iterableM0);
        }
        return arrayList;
    }

    public static String R(double d) {
        return u.h("Popularity(value=", d, ")");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    public static final int S(List list) {
        int i;
        list.getClass();
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            bit bitVar = (bit) it.next();
            if (bitVar != null) {
                if (bitVar instanceof uht) {
                    List list2 = ((uht) bitVar).c;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it2 = list2.iterator();
                        i = 0;
                        while (it2.hasNext()) {
                            if (((wht) it2.next()).c && (i = i + 1) < 0) {
                                iz4.o();
                                throw null;
                            }
                        }
                    }
                } else if (bitVar instanceof vht) {
                    List list3 = ((vht) bitVar).c;
                    if ((list3 instanceof Collection) && list3.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it3 = list3.iterator();
                        i = 0;
                        while (it3.hasNext()) {
                            if (((wht) it3.next()).c && (i = i + 1) < 0) {
                                iz4.o();
                                throw null;
                            }
                        }
                    }
                } else {
                    if (bitVar instanceof ait) {
                        if (!((ait) bitVar).b.equals(new or4(1.0f, 5.0f))) {
                            i = 1;
                        }
                    } else if (!(bitVar instanceof zht)) {
                    }
                    i = 0;
                }
                i2 += i;
            }
            k530.a();
            return 0;
        }
        return i2;
    }

    public static final long T(long j) {
        return hzg.b(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static final bl20 U(ceh cehVar, ol20 ol20Var, String str, il20 il20Var, hw6 hw6Var, rk5 rk5Var) {
        return A(ol20Var, cehVar, str, il20Var, hw6Var);
    }

    public static b140 V(xx30 xx30Var, j240 j240Var, gi40 gi40Var, ArrayList arrayList) {
        String str = j240Var.b;
        if (xx30Var.t(str)) {
            b140 b140VarL = xx30Var.l(str);
            if (b140VarL instanceof sy30) {
                return ((sy30) b140VarL).a(gi40Var, arrayList);
            }
            k530.l(d6e.m(str, " is not a function"));
            return null;
        }
        if ("hasOwnProperty".equals(str)) {
            y450.e(1, "hasOwnProperty", arrayList);
            return xx30Var.t(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).d()) ? b140.u1 : b140.v1;
        }
        k530.l(rr4.l("Object has no function ", str));
        return null;
    }

    public static final void a(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        long jD;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1499956309);
        int i4 = i2 & 1;
        byte b = 4;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            if (i4 != 0) {
                o7lVar = l7lVar;
            }
            if (((Boolean) wceVar.n(b39.g)).booleanValue()) {
                wceVar.F0(-358528903);
                mx8 mx8Var = zfx.a;
                jD = b19.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-358461447);
                mx8 mx8Var2 = zfx.a;
                jD = n09.d.d(wceVar);
                wceVar.w(false);
            }
            o7l o7lVarN = yg8.n(o7lVar, jD, pwt.a(50));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hct.k.g(0, 0, wceVar, ut3.F0(fk3.a.a(l7lVar, jy9.g), 16.0f), l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51(b, i, i2, o7lVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0103  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void b(bs bsVar, npm npmVar, jom jomVar, p1a p1aVar, t6m t6mVar, Function1 function1, y3e y3eVar, rk5 rk5Var, int i, int i2) {
        int i3;
        Function1 function2;
        y3e y3eVar2;
        int i4;
        boolean z;
        wce wceVar;
        y3e y3eVar3;
        f6s f6sVarE;
        y3e y3eVar4;
        npmVar.getClass();
        jomVar.getClass();
        p1aVar.getClass();
        t6mVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(355401863);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar2.h(bsVar) : wceVar2.j(bsVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.h(npmVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.h(jomVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar2.h(p1aVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? wceVar2.h(t6mVar) : wceVar2.j(t6mVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function2 = function1;
            i3 |= wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function2 = function1;
        }
        int i5 = i2 & 32;
        if (i5 == 0) {
            if ((1572864 & i) == 0) {
                y3eVar2 = y3eVar;
                i3 |= wceVar2.j(y3eVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            i4 = i3;
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    y3eVar4 = gn1.c;
                } else {
                    y3eVar4 = y3eVar2;
                }
                wceVar = wceVar2;
                bsVar.d(null, null, null, null, szr.K(426235189, wceVar2, new fm(npmVar, jomVar, function2, y3eVar4, p1aVar, t6mVar, (byte) 18)), wceVar, 24576 | ((i4 << 15) & 458752), 15);
                y3eVar3 = y3eVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                y3eVar3 = y3eVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(bsVar, npmVar, jomVar, p1aVar, t6mVar, function1, y3eVar3, i, i2, (byte) 3);
            }
        }
        i3 |= 1572864;
        y3eVar2 = y3eVar;
        i4 = i3;
        if ((599187 & i4) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            if (i5 != 0) {
                y3eVar4 = gn1.c;
            } else {
                y3eVar4 = y3eVar2;
            }
            wceVar = wceVar2;
            bsVar.d(null, null, null, null, szr.K(426235189, wceVar2, new fm(npmVar, jomVar, function2, y3eVar4, p1aVar, t6mVar, (byte) 18)), wceVar, 24576 | ((i4 << 15) & 458752), 15);
            y3eVar3 = y3eVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            y3eVar3 = y3eVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a97(bsVar, npmVar, jomVar, p1aVar, t6mVar, function1, y3eVar3, i, i2, (byte) 3);
        }
    }

    public static final void c(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1644489473);
        byte b = 25;
        if (wceVar.t0(i & 1, i != 0)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            ja3 ja3Var = jy9.m;
            o7l o7lVarW = e78.w(ut3.G0(e78.p(l7lVar, new ti5(b)), y29.E, y29.D));
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarW);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf.u.J(new bpy(R.string.observation_image_disclaimer), null, new uhy(5), o29.d, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 994);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0101  */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01de  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void d(Function0 function0, Function0 function1, boolean z, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z2;
        f6s f6sVarE;
        l7l l7lVar;
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        wa1 wa1Var4;
        int i4;
        l7l l7lVar2;
        boolean z3;
        wce wceVar;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1284103054);
        if ((i & 6) == 0) {
            i3 = (wceVar2.j(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.i(z) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i3 & 1, z2)) {
                l7lVar = l7l.b;
                if (i5 != 0) {
                    o7lVar2 = l7lVar;
                }
                o7l o7lVarF0 = ut3.F0(phw.e(o7lVar2, 1.0f), y29.G);
                x05 x05VarA = v05.a(al6.f, jy9.p, wceVar2, 54);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar2, x05VarA, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar2, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1Var3 = ik5.j;
                h7z.b(wceVar2, numValueOf, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar2, qa0Var);
                wa1Var4 = ik5.d;
                h7z.f(wceVar2, o7lVarF, wa1Var4);
                if (z) {
                    wceVar2.F0(1953004449);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    i4 = i3;
                    idu iduVarA = hdu.a(al6.c, jy9.l, wceVar2, 6);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA, wa1Var);
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    vlf vlfVar = vlf.j;
                    mx8 mx8Var = mx8.a;
                    l7lVar2 = l7lVar;
                    z3 = true;
                    vlfVar.r(bx8.D, "Close overlay weather details", "Close overlay weather details", null, false, a8g.SMALL, null, null, function1, wceVar2, ((i4 << 21) & 234881024) | 197040, 216);
                    wceVar = wceVar2;
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    i4 = i3;
                    l7lVar2 = l7lVar;
                    z3 = true;
                    wceVar = wceVar2;
                    wceVar.F0(1953532038);
                    wceVar.w(false);
                }
                vlf vlfVar2 = vlf.u;
                wce wceVar3 = wceVar;
                vlfVar2.y(new bpy(R.string.trail_advanced_conditions_error_state_title), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.C, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar3, 24576, 0, 1004);
                vlfVar2.I(new bpy(R.string.trail_advanced_conditions_error_state_body), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.D, 7), new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar3, 24576, 0, 1000);
                wce wceVar4 = wceVar;
                jy9.r.y(new bpy(R.string.retry), null, function0, null, null, false, false, null, null, 0, 0, wceVar4, ((i4 << 6) & 896) | 48, 4088);
                wceVar2 = wceVar4;
                wceVar2.w(z3);
                o7lVar2 = o7lVar2;
            } else {
                wceVar2.w0();
            }
            f6sVarE = wceVar2.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3((byte) 5, i, i2, o7lVar2, (Object) function0, (Object) function1, z);
            }
        }
        i3 |= 3072;
        o7lVar2 = o7lVar;
        if ((i3 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar2.t0(i3 & 1, z2)) {
            l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar2 = l7lVar;
            }
            o7l o7lVarF1 = ut3.F0(phw.e(o7lVar2, 1.0f), y29.G);
            x05 x05VarA2 = v05.a(al6.f, jy9.p, wceVar2, 54);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarF1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA2, wa1Var);
            wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf2, wa1Var3);
            qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            if (z) {
                wceVar2.F0(1953004449);
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                i4 = i3;
                idu iduVarA2 = hdu.a(al6.c, jy9.l, wceVar2, 6);
                int iHashCode4 = Long.hashCode(wceVar2.T);
                q2q q2qVarP4 = wceVar2.p();
                o7l o7lVarF4 = e78.F(wceVar2, o7lVarE2);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA2, wa1Var);
                h7z.f(wceVar2, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF4, wa1Var4);
                vlf vlfVar3 = vlf.j;
                mx8 mx8Var2 = mx8.a;
                l7lVar2 = l7lVar;
                z3 = true;
                vlfVar3.r(bx8.D, "Close overlay weather details", "Close overlay weather details", null, false, a8g.SMALL, null, null, function1, wceVar2, ((i4 << 21) & 234881024) | 197040, 216);
                wceVar = wceVar2;
                wceVar.w(true);
                wceVar.w(false);
            } else {
                i4 = i3;
                l7lVar2 = l7lVar;
                z3 = true;
                wceVar = wceVar2;
                wceVar.F0(1953532038);
                wceVar.w(false);
            }
            vlf vlfVar4 = vlf.u;
            wce wceVar5 = wceVar;
            vlfVar4.y(new bpy(R.string.trail_advanced_conditions_error_state_title), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.C, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar5, 24576, 0, 1004);
            vlfVar4.I(new bpy(R.string.trail_advanced_conditions_error_state_body), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.D, 7), new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar5, 24576, 0, 1000);
            wce wceVar6 = wceVar;
            jy9.r.y(new bpy(R.string.retry), null, function0, null, null, false, false, null, null, 0, 0, wceVar6, ((i4 << 6) & 896) | 48, 4088);
            wceVar2 = wceVar6;
            wceVar2.w(z3);
            o7lVar2 = o7lVar2;
        } else {
            wceVar2.w0();
        }
        f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3((byte) 5, i, i2, o7lVar2, (Object) function0, (Object) function1, z);
        }
    }

    public static final void e(gkp gkpVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        gkpVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1472994526);
        int i2 = i | (wceVar.h(gkpVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            e0t e0tVar = e0t.u;
            o7l o7lVarC = b.c(l7l.b, false, null, new put(0), function0, 11);
            apy apyVarF = dpy.f(gkpVar.getTitle());
            apy apyVarF2 = dpy.f(gkpVar.a());
            x8g icon = gkpVar.getIcon();
            e9g e9gVarB = gkpVar.b();
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            e0tVar.i(apyVarF, o7lVarC, 0, icon, e9gVarB, apyVarF2, bx8.z, null, null, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) gkpVar, (Object) function0, (Object) o7lVar, i, (byte) 15);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1782730942);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(l7l.b) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-1674251539, wceVar, new wwp(b)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, (byte) 9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(int i, rk5 rk5Var, tfg tfgVar, o7l o7lVar, Function1 function1) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1991259128);
        int i2 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        int i3 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int i4 = i2 >> 3;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-413591851);
            int i5 = 0;
            while (i5 < 2) {
                uvh uvhVar = new uvh(1.0f, true);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, i3);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, uvhVar);
                jk5.j0.getClass();
                Function0 function2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(function2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                wceVar.F0(1513577483);
                for (int i6 = 0; i6 < 2; i6++) {
                    h((String) CollectionsKt.W((i5 * 2) + i6, tfgVar), function1, phw.d(new uvh(1.0f, true), 1.0f), wceVar, i4 & SyslogConstants.LOG_ALERT);
                }
                wceVar.w(false);
                wceVar.w(true);
                i5++;
                i3 = 0;
            }
            wceVar.w(i3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a4w(tfgVar, o7lVar, function1, i);
        }
    }

    public static final void h(String str, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(459159112);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str;
            pcgVar.e = new i35((byte) 1, str, function1);
            pcgVar.m = Boolean.FALSE;
            p45.c(pcgVar.a(), null, o7lVar, null, ofj.g, wceVar, (i2 & 896) | 1572912, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b4w(str, function1, o7lVar, i, (byte) 0);
        }
    }

    public static final void i(hrs hrsVar, Function1 function1, rk5 rk5Var, int i) {
        byte b;
        uhl uhlVar;
        Object n9eVar;
        uhl uhlVar2;
        w5x w5xVar;
        pk5 pk5Var;
        int i2;
        byte b2;
        hrs hrsVar2 = hrsVar;
        Function1 function2 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1418851187);
        byte b3 = 2;
        int i3 = i | (wceVar.h(hrsVar2) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            byte b4 = 5;
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = new kzr(b4);
                wceVar.R0(objO0);
            }
            uhl uhlVar3 = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
            Object[] objArr2 = new Object[0];
            Object objO1 = wceVar.o0();
            byte b5 = 6;
            if (objO1 == pk5Var2) {
                objO1 = new kzr(b5);
                wceVar.R0(objO1);
            }
            uhl uhlVar4 = (uhl) al6.M0(objArr2, (Function0) objO1, wceVar, 48);
            Object[] objArr3 = new Object[0];
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var2) {
                objO2 = new kzr((byte) 7);
                wceVar.R0(objO2);
            }
            uhl uhlVar5 = (uhl) al6.M0(objArr3, (Function0) objO2, wceVar, 48);
            Object objO3 = wceVar.o0();
            byte b6 = 14;
            if (objO3 == pk5Var2) {
                objO3 = pqw.b(new vyp(uhlVar5, b6));
                wceVar.R0(objO3);
            }
            w5x w5xVar2 = (w5x) objO3;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var2) {
                objO4 = pqw.b(new vyp(uhlVar5, (byte) 15));
                wceVar.R0(objO4);
            }
            w5x w5xVar3 = (w5x) objO4;
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var2) {
                objO5 = pqw.b(new wrr(uhlVar3, uhlVar4, w5xVar3, b3));
                wceVar.R0(objO5);
            }
            w5x w5xVar4 = (w5x) objO5;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean zH = (i4 == 32) | wceVar.h(uhlVar3) | wceVar.h(uhlVar4) | wceVar.h(uhlVar5);
            Object objO6 = wceVar.o0();
            if (zH || objO6 == pk5Var2) {
                uhlVar = uhlVar3;
                uhlVar2 = uhlVar4;
                w5xVar = w5xVar4;
                pk5Var = pk5Var2;
                i2 = i4;
                n9eVar = new n9e(function2, w5xVar, uhlVar, uhlVar2, uhlVar5, (byte) 7);
                wceVar.R0(n9eVar);
            } else {
                pk5Var = pk5Var2;
                uhlVar = uhlVar3;
                n9eVar = objO6;
                i2 = i4;
                uhlVar2 = uhlVar4;
                w5xVar = w5xVar4;
            }
            Function0 function0 = (Function0) n9eVar;
            Unit unit = Unit.a;
            boolean z = i2 == 32;
            Object objO7 = wceVar.o0();
            Continuation continuation = null;
            if (z || objO7 == pk5Var) {
                objO7 = new hv1(HttpConstants.CR, continuation, function2);
                wceVar.R0(objO7);
            }
            isg.k(wceVar, unit, (Function2) objO7);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = o41.I(o41.Z(phw.d(l7lVar, 1.0f)));
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarI, f, 0.0f, 2);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            w5x w5xVar5 = w5xVar;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            uhl uhlVar6 = uhlVar2;
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            uhl uhlVar7 = uhlVar;
            o7l o7lVarB = phd.b(1.0f, szr.V(l7lVar, szr.L(wceVar), 14), true);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            pk5 pk5Var3 = pk5Var;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarB);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            boolean z2 = i2 == 32;
            Object objO8 = wceVar.o0();
            if (z2 || objO8 == pk5Var3) {
                objO8 = new jrr(function2, (byte) 2);
                wceVar.R0(objO8);
            }
            l((Function0) objO8, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf vlfVar = vlf.v;
            String str = (String) uhlVar7.getValue();
            bpy bpyVar = new bpy(R.string.input_first_name);
            byte b7 = 6;
            fih fihVar = new fih(2, 1, 6, 114);
            boolean zH2 = wceVar.h(uhlVar7);
            Object objO9 = wceVar.o0();
            if (zH2 || objO9 == pk5Var3) {
                objO9 = new hip(uhlVar7, (byte) 9);
                wceVar.R0(objO9);
            }
            int i5 = i2;
            vlfVar.M(null, str, bpyVar, null, null, null, false, null, fihVar, null, null, (Function1) objO9, null, null, wceVar, 0, 0, 14073);
            float f2 = y29.E;
            e78.d(wceVar, phw.g(l7lVar, f2));
            String str2 = (String) uhlVar6.getValue();
            bpy bpyVar2 = new bpy(R.string.input_last_name);
            fih fihVar2 = new fih(2, 1, 6, 114);
            boolean zH3 = wceVar.h(uhlVar6);
            Object objO10 = wceVar.o0();
            if (zH3 || objO10 == pk5Var3) {
                objO10 = new hip(uhlVar6, (byte) 10);
                wceVar.R0(objO10);
            }
            vlfVar.M(null, str2, bpyVar2, null, null, null, false, null, fihVar2, null, null, (Function1) objO10, null, null, wceVar, 0, 0, 14073);
            e78.d(wceVar, phw.g(l7lVar, f2));
            String str3 = (String) uhlVar5.getValue();
            bpy bpyVar3 = new bpy(R.string.input_rei_member_number);
            mxt mxtVar = ((Boolean) w5xVar2.getValue()).booleanValue() ? new mxt(new bpy(R.string.input_rei_member_number_error_numbers_only), (cpy) null, b7) : null;
            fih fihVar3 = new fih(0, 3, 2, 115);
            boolean zH4 = wceVar.h(function0);
            Object objO11 = wceVar.o0();
            byte b8 = 11;
            if (zH4 || objO11 == pk5Var3) {
                objO11 = new zik(function0, b8);
                wceVar.R0(objO11);
            }
            dih dihVar = new dih(null, (Function1) objO11, null, null, 61);
            boolean zH5 = wceVar.h(uhlVar5);
            Object objO12 = wceVar.o0();
            if (zH5 || objO12 == pk5Var3) {
                objO12 = new hip(uhlVar5, b8);
                wceVar.R0(objO12);
            }
            vlfVar.k(null, bpyVar3, str3, mxtVar, null, true, 0, null, false, null, fihVar3, dihVar, null, (Function1) objO12, null, null, wceVar, 196608, 0, 54225);
            e78.d(wceVar, phw.g(l7lVar, f2));
            jy9 jy9Var = jy9.r;
            bpy bpyVar4 = new bpy(R.string.rei_find_member_number);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ax8 ax8Var = ax8.h;
            bpy bpyVar5 = new bpy(R.string.rei_find_member_number_click_label);
            boolean z3 = i5 == 32;
            Object objO13 = wceVar.o0();
            if (z3 || objO13 == pk5Var3) {
                b2 = 4;
                objO13 = new jrr(function2, b2);
                wceVar.R0(objO13);
            } else {
                b2 = 4;
            }
            b = b2;
            jy9Var.y(bpyVar4, bpyVar5, (Function0) objO13, null, null, false, false, null, ax8Var, 0, 0, wceVar, 0, 3832);
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf.u.I(new bpy(R.string.rei_connect_account_disclaimer), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            byte b9 = 5;
            j(((Boolean) w5xVar5.getValue()).booleanValue(), hrsVar instanceof grs, function0, function1, wceVar, (i3 << 6) & 7168);
            function2 = function1;
            frs frsVar = hrsVar instanceof frs ? (frs) hrsVar : null;
            if (frsVar == null) {
                wceVar.F0(-1409631576);
                wceVar.w(false);
                wceVar = wceVar;
                hrsVar2 = hrsVar;
            } else {
                ota otaVar = frsVar.a;
                wceVar.F0(-1409631575);
                ss4 ss4Var = ss4.i;
                bpy title = otaVar.getTitle();
                bpy message = otaVar.getMessage();
                bpy bpyVarA = otaVar.a();
                boolean z4 = i5 == 32;
                Object objO14 = wceVar.o0();
                if (z4 || objO14 == pk5Var3) {
                    objO14 = new jrr(function2, b9);
                    wceVar.R0(objO14);
                }
                tb60 tb60Var = new tb60(bpyVarA, (Function0) objO14);
                boolean z5 = i5 == 32;
                Object objO15 = wceVar.o0();
                if (z5 || objO15 == pk5Var3) {
                    objO15 = new jrr(function2, b7);
                    wceVar.R0(objO15);
                }
                hrsVar2 = hrsVar;
                ss4Var.k(title, tb60Var, null, message, null, (Function0) objO15, null, null, wceVar, 0, 212);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            b = 4;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(hrsVar2, function2, i, b);
        }
    }

    public static final void j(boolean z, boolean z2, Function0 function0, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-985433491);
        if ((i & 6) == 0) {
            i2 = (wceVar2.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            zfx.b.getClass();
            float f = y29.E;
            e78.d(wceVar2, phw.g(l7lVar, f));
            int i3 = i2 << 15;
            jy9.r.E(new bpy(R.string.rei_connect_account_cta), new bpy(R.string.rei_connect_account_cta_click_label), function0, phw.e(l7lVar, 1.0f), xp3.MEDIUM, z, z2, null, null, 0, 0, wceVar2, (i2 & 896) | 27648 | (i3 & 458752) | (i3 & 3670016), 3968);
            float f2 = y29.C;
            e78.d(wceVar2, phw.g(l7lVar, f2));
            vlf vlfVar = vlf.u;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, f2, 1);
            String strD0 = uq50.d0(wceVar2, R.string.rei_not_member_yet_click_label);
            boolean z3 = (i2 & 7168) == 2048;
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new jrr(function1, (byte) 3);
                wceVar2.R0(objO0);
            }
            vlfVar.I(new xoy(R.string.rei_not_member_yet), b.c(o7lVarH0, false, strD0, null, (Function0) objO0, 13), null, null, uiy.Size100, 0, 0, null, null, null, wceVar2, 24576, 0, 1004);
            wceVar = wceVar2;
            jwo.t(l7lVar, f, wceVar, true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dgj(z, z2, function0, function1, i);
        }
    }

    public static final void k(drs drsVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(725906243);
        int i2 = i | (wceVar.j(drsVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            uhl uhlVarU = hvo.u(drsVar.i, wceVar, 0);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            eh4 eh4Var = drsVar.g;
            boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(context) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new zx5(context, function0, function1, null);
                wceVar.R0(objO0);
            }
            v5g.i(eh4Var, (Function2) objO0, wceVar, 0);
            hrs hrsVar = (hrs) uhlVarU.getValue();
            if ((i2 & 14) != 4 && !wceVar.j(drsVar)) {
                z = false;
            }
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new sfs(1, drsVar, drs.class, "onAction", "onAction(Lcom/qazaqtour/feature/subscription/mgmt/ui/reimanagement/ReiConnectAccountAction;)V", 0, (byte) 6);
                wceVar.R0(objO1);
            }
            i(hrsVar, (Function1) ((dfh) objO1), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) drsVar, (Object) function0, (Object) function1, i, (byte) 16);
        }
    }

    public static final void l(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(195140059);
        int i2 = i | (wceVar.j(function0) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            String strD0 = uq50.d0(wceVar, R.string.button_back_on_click_label);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new zyp(function0, (byte) 14);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(l7lVar, false, strD0, null, (Function0) objO0, 13);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.l, uq50.d0(wceVar, R.string.button_back_content_description), o7lVarC, m8g.Large, null, wceVar, 3072, 16);
            zfx.b.getClass();
            float f = y29.C;
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.rei_connect_account_title), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.I(jwo.g(l7lVar, f, wceVar, R.string.rei_connect_account_subtitle), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            jwo.t(l7lVar, f, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, HttpConstants.CR);
        }
    }

    public static final void m(ubv ubvVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        bbt bbtVar;
        ufx ufxVar;
        x8g x8gVar;
        ubvVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(487443343);
        int i2 = (wceVar.h(ubvVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            rbv rbvVar = ubvVar.b;
            int[] iArr = tbv.a;
            int i3 = iArr[rbvVar.ordinal()];
            if (i3 == 1) {
                mx8 mx8Var = zfx.a;
                bbtVar = ly8.d;
            } else if (i3 != 2) {
                k530.a();
                return;
            } else {
                mx8 mx8Var2 = zfx.a;
                bbtVar = cy8.d;
            }
            int i4 = iArr[rbvVar.ordinal()];
            if (i4 == 1) {
                ufxVar = e29.d;
            } else {
                if (i4 != 2) {
                    k530.a();
                    return;
                }
                ufxVar = z19.d;
            }
            int i5 = iArr[rbvVar.ordinal()];
            if (i5 == 1) {
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                x8gVar = ex8.i;
            } else if (i5 != 2) {
                k530.a();
                return;
            } else {
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                x8gVar = bx8.r;
            }
            x8g x8gVar2 = x8gVar;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(hzg.i(o7lVarE, pwt.b(y29.l)), bbtVar.a(wceVar, 0).a, bb20.k);
            float f = y29.D;
            float f2 = y29.C;
            o7l o7lVarG0 = ut3.G0(o7lVarN, f, f2);
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ufx ufxVar2 = ufxVar;
            ofj.p.o(x8gVar2, null, null, m8g.Small, ufxVar2, wceVar, 3120, 4);
            vlf.u.J(ubvVar.a, null, null, ufxVar2, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 998);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(ubvVar, o7lVar2, i, (byte) 21);
        }
    }

    public static final void n(tfg tfgVar, o7l o7lVar, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(5047415);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            g((i2 & 14) | 48 | (i2 & 896), wceVar, tfgVar, phw.d(l7l.b, 1.0f), function1);
            gh5Var.invoke(fk3.a, wceVar, Integer.valueOf(((i2 >> 6) & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) tfgVar, o7lVar, (Object) function1, (Object) gh5Var, i, (byte) 12);
        }
    }

    public static final void o(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1212276857);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            o7l o7lVarG = phw.g(phw.e(o7lVar, 1.0f), 72.0f);
            zfx.b.getClass();
            jy9Var.F(o7lVarG, y29.p, false, wceVar, 0, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51((byte) 6, i, i2, o7lVar);
        }
    }

    public static final void p(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-549312783);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar = l7l.b;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            q(1.0f, 6, wceVar, null);
            q(1.0f, 6, wceVar, null);
            q(0.6f, 6, wceVar, null);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 17);
        }
    }

    public static final void q(float f, int i, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1868732883);
        int i2 = i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            o7lVar = l7l.b;
            o7l o7lVarE = phw.e(o7lVar, f);
            zfx.b.getClass();
            jy9Var.F(phw.g(o7lVarE, y29.E), y29.k, false, wceVar, 0, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h90(f, o7lVar, i, (byte) 4);
        }
    }

    public static final void r(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(206404845);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar = l7l.b;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            q(0.4f, 6, wceVar, null);
            wceVar.F0(1115959612);
            for (int i3 = 0; i3 < 4; i3++) {
                q(1.0f, 6, wceVar, null);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 16);
        }
    }

    public static final void s(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-796241904);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            o7lVarE.getClass();
            o7l o7lVarF0 = ut3.F0(yg8.n(hzg.i(isg.X(o7lVarE, 12.0f, owtVarB, false, 28), owtVarB), py8.d.d(wceVar), bb20.k), y29.E);
            byte b = 25;
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31(b)), jy9.l, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            int i3 = i2;
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31(b)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.J(new bpy(R.string.trip_assistant_result_beta_disclaimer_title), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            vlfVar.C(new bpy(R.string.trip_assistant_result_beta_disclaimer_description), tiy.Size100, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar = wceVar;
            wceVar.w(true);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar2.r(bx8.D, uq50.d0(wceVar, R.string.trip_assistant_result_beta_disclaimer_dismiss), uq50.d0(wceVar, R.string.trip_assistant_result_beta_disclaimer_dismiss), null, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 21) & 234881024) | 196608, 216);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(o7lVar, function0, i);
        }
    }

    public static void t(String str, StringBuilder sb) {
        str.getClass();
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
    }

    public static final void u(MultiUserAvatar multiUserAvatar, List list) {
        multiUserAvatar.getClass();
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                ri1 ri1Var = ri1.a;
                Context context = multiUserAvatar.getContext();
                context.getClass();
                ri1Var.getClass();
                arrayList.add(new oeg(ri1.a(context), d6e.j(jLongValue, "v3/profile_photos/", "/image"), heg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p);
            }
            multiUserAvatar.setUserProfileImages(arrayList);
        }
    }

    public static final id20 v(j8j j8jVar) {
        double d = j8jVar.a;
        double dM = ghj.M(d);
        double dM2 = ghj.M(j8jVar.b);
        double dU = nn1.u(d) + j8jVar.c;
        return new id20(Math.cos(dM2) * Math.cos(dM) * dU, Math.sin(dM2) * Math.cos(dM) * dU, Math.sin(dM) * dU);
    }

    public static final uoy w(lb10 lb10Var, vok vokVar) {
        int i = i800.a[vokVar.ordinal()];
        if (i == 1) {
            String str = h800.a.format(lb10Var.b());
            str.getClass();
            return dpy.e(R.string.distance_miles_label, new apy(str));
        }
        if (i != 2) {
            k530.a();
            return null;
        }
        String str2 = h800.a.format(lb10Var.e());
        str2.getClass();
        return dpy.e(R.string.distance_kilometers_label, new apy(str2));
    }

    public static final qgn x(i710 i710Var, eig eigVar, qgn qgnVar) {
        i710Var.getClass();
        return qgn.i(new ozz(new xj00(eigVar, (byte) 4), (byte) 8), cn1.j(i710Var.i, h.b), qgnVar);
    }

    public static final s0y y(BaseResponse baseResponse, gzx gzxVar) {
        String code;
        List<Error> errors;
        Error error;
        if (baseResponse != null) {
            if (gzxVar != null) {
                code = cn3.T(baseResponse.getErrors());
            } else {
                ErrorCollection errors2 = baseResponse.getErrors();
                code = (errors2 == null || (errors = errors2.getErrors()) == null || (error = (Error) CollectionsKt.firstOrNull(errors)) == null) ? null : error.getCode();
            }
            v2y v2yVar = s0y.a;
            if (code != null) {
                j0y j0yVar = (j0y) ((Map) s0y.b.getValue()).get(code);
                return j0yVar != null ? j0yVar : new q0y(code);
            }
        }
        return null;
    }

    public static wfz z(Intent intent) {
        intent.getClass();
        long longExtra = intent.getLongExtra("TRAIL_ID", 0L);
        long longExtra2 = intent.getLongExtra("TRAIL_REVIEW_LOCAL_ID", -1L);
        long longExtra3 = intent.getLongExtra("TRAIL_REVIEW_REMOTE_ID", -1L);
        njt njtVar = pjt.Companion;
        String stringExtra = intent.getStringExtra("TRAIL_REVIEW_SOURCE_NAME");
        njtVar.getClass();
        return new wfz(longExtra, longExtra2, longExtra3, njt.a(stringExtra));
    }
}
