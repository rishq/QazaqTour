package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.util.FileSize;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import com.alltrails.infra.parks.downloads.worker.ParkImagePreCacheWorker;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import com.google.android.gms.internal.ads.zzanr;
import com.mapbox.bindgen.Value;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.BreakIterator;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class iaj {
    public static xsr a;

    public static final void A(yss yssVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1586243545);
        int i2 = (wceVar.j(yssVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            chg.y.C(new apy("Mock REI Membership State"), null, 0.0f, 0.0f, null, null, false, null, szr.K(1864810954, wceVar, new ggm((Activity) wceVar.n(s3j.a), yssVar, ut3.d0(yssVar.d, wceVar, 0), (byte) 14)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(yssVar, i, (byte) 23);
        }
    }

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
    public static final void B(ReviewFlowConfig reviewFlowConfig, aqu aquVar, Function0 function0, Function0 function1, nrt nrtVar, myr myrVar, hb30 hb30Var, a8q a8qVar, rk5 rk5Var, int i) {
        nrt nrtVar2;
        myr myrVar2;
        Object obj;
        a8q a8qVar2;
        wce wceVar;
        final a8q a8qVar3;
        nrt nrtVar3;
        int i2;
        myr myrVar3;
        hb30 hb30Var2;
        Object obj2;
        Continuation continuation;
        Object obj3;
        Object obj4;
        Object vitVar;
        foj fojVar;
        uhl uhlVar;
        nrt nrtVar4;
        int i3;
        boolean z;
        Activity activity;
        a8q a8qVar4;
        Object obj5;
        Object obj6;
        uhl uhlVar2;
        Object obj7;
        nrt nrtVar5;
        a8q a8qVar5;
        Object obj8;
        nrt nrtVar6;
        wce wceVar2;
        Object obj9;
        final uhl uhlVar3;
        final byte b;
        Object obj10;
        vlf vlfVar = vlf.t;
        aquVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1989494734);
        int i4 = i | (wceVar3.h(reviewFlowConfig) ? 4 : 2) | (wceVar3.j(aquVar) ? 32 : 16) | (wceVar3.j(function0) ? 256 : 128) | (wceVar3.j(function1) ? 2048 : 1024) | 4792320;
        if (wceVar3.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            wceVar3.y0();
            if ((i & 1) == 0 || wceVar3.R()) {
                bor borVar = n7j.a;
                zpu zpuVarA = aquVar.a((iqu) wceVar3.n(borVar), R(reviewFlowConfig));
                ol20 ol20VarA = r7j.a(wceVar3);
                if (ol20VarA == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                hw6 defaultViewModelCreationExtras = ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b;
                uos uosVar = tos.a;
                nrt nrtVar7 = (nrt) s9j.A(ol20VarA, uosVar.b(nrt.class), null, zpuVarA, defaultViewModelCreationExtras);
                zpu zpuVarA2 = aquVar.a((iqu) wceVar3.n(borVar), R(reviewFlowConfig));
                ol20 ol20VarA2 = r7j.a(wceVar3);
                if (ol20VarA2 == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                myr myrVar4 = (myr) s9j.A(ol20VarA2, uosVar.b(myr.class), null, zpuVarA2, ol20VarA2 instanceof ijf ? ((ijf) ol20VarA2).getDefaultViewModelCreationExtras() : fw6.b);
                zpu zpuVarA3 = aquVar.a((iqu) wceVar3.n(borVar), R(reviewFlowConfig));
                ol20 ol20VarA3 = r7j.a(wceVar3);
                if (ol20VarA3 == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                hb30 hb30Var3 = (hb30) s9j.A(ol20VarA3, uosVar.b(hb30.class), null, zpuVarA3, ol20VarA3 instanceof ijf ? ((ijf) ol20VarA3).getDefaultViewModelCreationExtras() : fw6.b);
                zpu zpuVarA4 = aquVar.a((iqu) wceVar3.n(borVar), R(reviewFlowConfig));
                ol20 ol20VarA4 = r7j.a(wceVar3);
                if (ol20VarA4 == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                a8qVar3 = (a8q) s9j.A(ol20VarA4, uosVar.b(a8q.class), null, zpuVarA4, ol20VarA4 instanceof ijf ? ((ijf) ol20VarA4).getDefaultViewModelCreationExtras() : fw6.b);
                nrtVar3 = nrtVar7;
                i2 = i4 & (-33546241);
                myrVar3 = myrVar4;
                hb30Var2 = hb30Var3;
            } else {
                wceVar3.w0();
                nrtVar3 = nrtVar;
                myrVar3 = myrVar;
                a8qVar3 = a8qVar;
                i2 = i4 & (-33546241);
                hb30Var2 = hb30Var;
            }
            wceVar3.x();
            Activity activity2 = (Activity) wceVar3.n(s3j.a);
            uhl uhlVarU = hvo.u(nrtVar3.c.d, wceVar3, 0);
            uhl uhlVarU2 = hvo.u(myrVar3.c.d, wceVar3, 0);
            uhl uhlVarU3 = hvo.u(hb30Var2.c.d, wceVar3, 0);
            uhl uhlVarU4 = hvo.u(a8qVar3.c.d, wceVar3, 0);
            Unit unit = Unit.a;
            int i5 = i2 & 14;
            boolean zJ = (i5 == 4) | wceVar3.j(nrtVar3);
            Object objO0 = wceVar3.o0();
            myr myrVar5 = myrVar3;
            Object obj11 = qk5.a;
            if (zJ || objO0 == obj11) {
                Object jitVar = new jit(reviewFlowConfig, nrtVar3, null, (byte) 1);
                wceVar3.R0(jitVar);
                obj2 = jitVar;
            } else {
                obj2 = objO0;
            }
            isg.k(wceVar3, unit, (Function2) obj2);
            Set set = ((wbq) uhlVarU4.getValue()).b;
            Set set2 = ((wbq) uhlVarU4.getValue()).f;
            Long lValueOf = Long.valueOf(((wbq) uhlVarU4.getValue()).d);
            boolean zJ2 = wceVar3.j(nrtVar3) | wceVar3.h(uhlVarU4);
            Object objO1 = wceVar3.o0();
            if (zJ2 || objO1 == obj11) {
                continuation = null;
                Object jitVar2 = new jit(nrtVar3, uhlVarU4, continuation, (byte) 2);
                wceVar3.R0(jitVar2);
                obj3 = jitVar2;
            } else {
                continuation = null;
                obj3 = objO1;
            }
            isg.l(set, set2, lValueOf, (Function2) obj3, wceVar3);
            Object objO2 = wceVar3.o0();
            Object obj12 = objO2;
            if (objO2 == obj11) {
                Object objD = b.d(continuation, vlfVar);
                wceVar3.R0(objD);
                obj12 = objD;
            }
            uhl uhlVar4 = (uhl) obj12;
            Object[] objArr = new Object[0];
            Object objO3 = wceVar3.o0();
            Object obj13 = objO3;
            if (objO3 == obj11) {
                Object lwsVar = new lws((byte) 11);
                wceVar3.R0(lwsVar);
                obj13 = lwsVar;
            }
            uhl uhlVar5 = (uhl) al6.M0(objArr, (Function0) obj13, wceVar3, 48);
            wj wjVar = new wj((byte) 7);
            boolean zJ3 = wceVar3.j(a8qVar3);
            Object objO4 = wceVar3.o0();
            Object obj14 = objO4;
            if (zJ3 || objO4 == obj11) {
                final byte b2 = 2;
                Object obj15 = new Function1() { // from class: tit
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj16) {
                        byte b3 = b2;
                        a8q a8qVar6 = a8qVar3;
                        switch (b3) {
                            case 0:
                                if (((Boolean) obj16).booleanValue()) {
                                    a8qVar6.D6(b7q.a);
                                }
                                break;
                            case 1:
                                ((Boolean) obj16).getClass();
                                a8qVar6.D6(k7q.a);
                                break;
                            default:
                                List list = (List) obj16;
                                list.getClass();
                                a8qVar6.D6(new e7q(list));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar3.R0(obj15);
                obj14 = obj15;
            }
            foj fojVarT = nh60.t(wjVar, (Function1) obj14, wceVar3, 0);
            boolean zI = wceVar3.i(((wbq) uhlVarU4.getValue()).g);
            Object objO5 = wceVar3.o0();
            if (zI || objO5 == obj11) {
                objO5 = ((wbq) uhlVarU4.getValue()).g ? new mrh() : new crh(true);
                wceVar3.R0(objO5);
            }
            drh drhVar = (drh) objO5;
            boolean z2 = false;
            boolean z3 = false;
            wj wjVar2 = new wj(false);
            boolean zJ4 = wceVar3.j(a8qVar3);
            Object objO6 = wceVar3.o0();
            Object obj16 = objO6;
            if (zJ4 || objO6 == obj11) {
                final boolean z4 = z2 ? 1 : 0;
                Object obj17 = new Function1() { // from class: tit
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj18) {
                        byte b3 = z4;
                        a8q a8qVar6 = a8qVar3;
                        switch (b3) {
                            case 0:
                                if (((Boolean) obj18).booleanValue()) {
                                    a8qVar6.D6(b7q.a);
                                }
                                break;
                            case 1:
                                ((Boolean) obj18).getClass();
                                a8qVar6.D6(k7q.a);
                                break;
                            default:
                                List list = (List) obj18;
                                list.getClass();
                                a8qVar6.D6(new e7q(list));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar3.R0(obj17);
                obj16 = obj17;
            }
            foj fojVarT2 = nh60.t(wjVar2, (Function1) obj16, wceVar3, 0);
            wj wjVar3 = new wj(z3 ? 1 : 0);
            boolean zJ5 = wceVar3.j(a8qVar3);
            Object objO7 = wceVar3.o0();
            if (zJ5 || objO7 == obj11) {
                final byte b3 = 1;
                Object obj18 = new Function1() { // from class: tit
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj19) {
                        byte b4 = b3;
                        a8q a8qVar6 = a8qVar3;
                        switch (b4) {
                            case 0:
                                if (((Boolean) obj19).booleanValue()) {
                                    a8qVar6.D6(b7q.a);
                                }
                                break;
                            case 1:
                                ((Boolean) obj19).getClass();
                                a8qVar6.D6(k7q.a);
                                break;
                            default:
                                List list = (List) obj19;
                                list.getClass();
                                a8qVar6.D6(new e7q(list));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar3.R0(obj18);
                obj4 = obj18;
            } else {
                obj4 = objO7;
            }
            foj fojVarT3 = nh60.t(wjVar3, (Function1) obj4, wceVar3, 0);
            m4w m4wVar = nrtVar3.p;
            nrt nrtVar8 = nrtVar3;
            boolean zJ6 = wceVar3.j(nrtVar3) | ((i2 & 896) == 256) | wceVar3.h(uhlVarU) | ((i2 & 7168) == 2048) | wceVar3.j(activity2) | wceVar3.j(a8qVar3);
            Object objO8 = wceVar3.o0();
            if (zJ6 || objO8 == obj11) {
                fojVar = fojVarT3;
                a8q a8qVar6 = a8qVar3;
                uhlVar = uhlVarU;
                nrtVar4 = nrtVar8;
                i3 = 0;
                z = true;
                vitVar = new vit(nrtVar4, function0, function1, activity2, a8qVar6, uhlVar, uhlVar4, null, (byte) 0);
                activity = activity2;
                a8qVar4 = a8qVar6;
                wceVar3.R0(vitVar);
            } else {
                vitVar = objO8;
                fojVar = fojVarT3;
                uhlVar = uhlVarU;
                nrtVar4 = nrtVar8;
                i3 = 0;
                z = true;
                activity = activity2;
                a8qVar4 = a8qVar3;
            }
            v5g.i(m4wVar, (Function2) vitVar, wceVar3, i3);
            m4w m4wVar2 = nrtVar4.n;
            boolean zJ7 = (r44 != 4 ? false : z) | wceVar3.j(activity);
            Object objO9 = wceVar3.o0();
            if (zJ7 || objO9 == obj11) {
                Object n4lVar = new n4l((Object) activity, (Object) reviewFlowConfig, (Continuation) null, (byte) 23);
                wceVar3.R0(n4lVar);
                obj5 = n4lVar;
            } else {
                obj5 = objO9;
            }
            v5g.i(m4wVar2, (Function2) obj5, wceVar3, 0);
            eh4 eh4Var = a8qVar4.t;
            boolean zJ8 = wceVar3.j(activity) | wceVar3.j(a8qVar4) | wceVar3.j(nrtVar4) | wceVar3.j(fojVarT2) | wceVar3.j(fojVar) | wceVar3.j(fojVarT) | wceVar3.j(drhVar);
            Object objO10 = wceVar3.o0();
            if (zJ8 || objO10 == obj11) {
                objO10 = new mus(activity, a8qVar4, fojVarT2, fojVar, fojVarT, drhVar, nrtVar4, uhlVar4, (Continuation) null);
                obj6 = fojVarT;
                uhlVar2 = uhlVar4;
                wceVar3.R0(objO10);
            } else {
                obj6 = fojVarT;
                uhlVar2 = uhlVar4;
            }
            v5g.i(eh4Var, (Function2) objO10, wceVar3, 0);
            m4w m4wVar3 = a8qVar4.u;
            Object objO11 = wceVar3.o0();
            Object obj19 = objO11;
            if (objO11 == obj11) {
                Object fphVar = new fph(uhlVar2, null, (byte) 2);
                wceVar3.R0(fphVar);
                obj19 = fphVar;
            }
            v5g.i(m4wVar3, (Function2) obj19, wceVar3, 0);
            a7q a7qVar = (a7q) uhlVar2.getValue();
            Object objO12 = wceVar3.o0();
            Object obj20 = objO12;
            if (objO12 == obj11) {
                Object vypVar = new vyp(uhlVar2, (byte) 25);
                wceVar3.R0(vypVar);
                obj20 = vypVar;
            }
            Function0 function2 = (Function0) obj20;
            boolean zJ9 = wceVar3.j(nrtVar4) | wceVar3.j(activity);
            Object objO13 = wceVar3.o0();
            Object obj21 = objO13;
            if (zJ9 || objO13 == obj11) {
                Object wrrVar = new wrr(nrtVar4, activity, uhlVar2, (byte) 9);
                wceVar3.R0(wrrVar);
                obj21 = wrrVar;
            }
            Function0 function3 = (Function0) obj21;
            boolean zJ10 = wceVar3.j(nrtVar4) | wceVar3.j(obj6) | wceVar3.j(drhVar);
            Object objO14 = wceVar3.o0();
            if (zJ10 || objO14 == obj11) {
                nrt nrtVar9 = nrtVar4;
                objO14 = new sxs(nrtVar9, obj6, drhVar, uhlVar2, (byte) 2);
                wceVar3.R0(objO14);
            }
            Function0 function4 = (Function0) objO14;
            boolean zJ11 = wceVar3.j(obj6) | wceVar3.j(drhVar);
            Object objO15 = wceVar3.o0();
            Object obj22 = objO15;
            if (zJ11 || objO15 == obj11) {
                Object wrrVar2 = new wrr(obj6, drhVar, uhlVar2, (byte) 10);
                wceVar3.R0(wrrVar2);
                obj22 = wrrVar2;
            }
            Function0 function5 = (Function0) obj22;
            boolean zJ12 = wceVar3.j(a8qVar4);
            Object objO16 = wceVar3.o0();
            Object obj23 = objO16;
            if (zJ12 || objO16 == obj11) {
                Object ngrVar = new ngr(uhlVar2, a8qVar4, (byte) 12);
                wceVar3.R0(ngrVar);
                obj23 = ngrVar;
            }
            Function0 function6 = (Function0) obj23;
            Object objO17 = wceVar3.o0();
            Object obj24 = objO17;
            if (objO17 == obj11) {
                Object vypVar2 = new vyp(uhlVar2, (byte) 26);
                wceVar3.R0(vypVar2);
                obj24 = vypVar2;
            }
            Object obj25 = hb30Var2;
            fti.o(a7qVar, function2, function3, function4, function5, function6, (Function0) obj24, wceVar3, 1572912);
            Object objO18 = wceVar3.o0();
            Object obj26 = objO18;
            if (objO18 == obj11) {
                Object objD2 = b.d(f7w.Expanded, vlfVar);
                wceVar3.R0(objD2);
                obj26 = objD2;
            }
            uhl uhlVar6 = (uhl) obj26;
            f7w f7wVar = (f7w) uhlVar6.getValue();
            prt prtVar = (prt) uhlVar.getValue();
            ib30 ib30Var = (ib30) uhlVarU3.getValue();
            nyr nyrVar = (nyr) uhlVarU2.getValue();
            wbq wbqVar = (wbq) uhlVarU4.getValue();
            boolean zJ13 = wceVar3.j(obj25);
            Object objO19 = wceVar3.o0();
            if (zJ13 || objO19 == obj11) {
                objO19 = new sfs(1, obj25, hb30.class, "onWrittenReviewChange", "onWrittenReviewChange(Ljava/lang/String;)V", 0, (byte) 14);
                obj7 = obj25;
                wceVar3.R0(objO19);
            } else {
                obj7 = obj25;
            }
            dfh dfhVar = (dfh) objO19;
            boolean zJ14 = wceVar3.j(nrtVar4);
            Object objO20 = wceVar3.o0();
            if (zJ14 || objO20 == obj11) {
                objO20 = new sfs(1, nrtVar4, nrt.class, "onReviewEvent", "onReviewEvent(Lcom/alltrails/review/flow/ui/review/ReviewInputEvent;)V", 0, (byte) 15);
                wceVar3.R0(objO20);
            }
            dfh dfhVar2 = (dfh) objO20;
            boolean zJ15 = wceVar3.j(nrtVar4);
            Object objO21 = wceVar3.o0();
            if (zJ15 || objO21 == obj11) {
                nrt nrtVar10 = nrtVar4;
                objO21 = new sfs(1, nrtVar10, nrt.class, "onAnalyticsEvent", "onAnalyticsEvent(Lcom/alltrails/review/flow/ui/review/ReviewAnalyticsEvent;)V", 0, (byte) 16);
                nrtVar5 = nrtVar10;
                wceVar3.R0(objO21);
            } else {
                nrtVar5 = nrtVar4;
            }
            dfh dfhVar3 = (dfh) objO21;
            boolean zJ16 = wceVar3.j(a8qVar4);
            Object objO22 = wceVar3.o0();
            if (zJ16 || objO22 == obj11) {
                a8qVar5 = a8qVar4;
                objO22 = new sfs(1, a8qVar5, a8q.class, "handlePhotoGalleryEvent", "handlePhotoGalleryEvent(Lcom/alltrails/review/flow/ui/photo/PhotoGalleryEvent;)V", 0, (byte) 17);
                wceVar3.R0(objO22);
            } else {
                a8qVar5 = a8qVar4;
            }
            Function1 function7 = (Function1) ((dfh) objO22);
            Function1 function8 = (Function1) dfhVar;
            Function1 function9 = (Function1) dfhVar2;
            Function1 function10 = (Function1) dfhVar3;
            boolean zJ17 = wceVar3.j(nrtVar5) | (i5 != 4 ? false : z);
            Object objO23 = wceVar3.o0();
            Object obj27 = objO23;
            if (zJ17 || objO23 == obj11) {
                Object lgtVar = new lgt(nrtVar5, reviewFlowConfig, (byte) 5);
                wceVar3.R0(lgtVar);
                obj27 = lgtVar;
            }
            Function1 function11 = (Function1) obj27;
            boolean zJ18 = wceVar3.j(nrtVar5);
            Object objO24 = wceVar3.o0();
            Object obj28 = objO24;
            if (zJ18 || objO24 == obj11) {
                Object w8rVar = new w8r(nrtVar5, (byte) 21);
                wceVar3.R0(w8rVar);
                obj28 = w8rVar;
            }
            Function0 function12 = (Function0) obj28;
            boolean zH = wceVar3.h(uhlVar5);
            Object objO25 = wceVar3.o0();
            if (zH || objO25 == obj11) {
                Object vypVar3 = new vyp(uhlVar5, (byte) 27);
                wceVar3.R0(vypVar3);
                obj8 = vypVar3;
            } else {
                obj8 = objO25;
            }
            final nrt nrtVar11 = nrtVar5;
            baj.w(prtVar, ib30Var, nyrVar, myrVar5, wbqVar, function7, function8, function9, function10, function11, function12, (Function0) obj8, f7wVar, wceVar3, 4096);
            wce wceVar4 = wceVar3;
            c5q.e(((Boolean) uhlVar5.getValue()).booleanValue(), null, 0.0f, false, null, null, szr.K(-1909436314, wceVar4, new xjr((Object) aquVar, (Object) nrtVar11, (Object) uhlVar5, (Object) uhlVarU2, (byte) 7)), wceVar4, 1572864, 62);
            if (((prt) uhlVar.getValue()).n) {
                wceVar4.F0(1521428376);
                ss4 ss4Var = ss4.i;
                bpy bpyVar = new bpy(R.string.review_leave_without_posting);
                bpy bpyVar2 = new bpy(R.string.review_will_be_deleted);
                bpy bpyVar3 = new bpy(R.string.review_leave);
                boolean zJ19 = wceVar4.j(nrtVar11) | (i5 == 4);
                Object objO26 = wceVar4.o0();
                if (zJ19 || objO26 == obj11) {
                    Object ngrVar2 = new ngr(nrtVar11, reviewFlowConfig, HttpConstants.CR);
                    wceVar4.R0(ngrVar2);
                    obj9 = ngrVar2;
                } else {
                    obj9 = objO26;
                }
                tb60 tb60Var = new tb60(bpyVar3, (Function0) obj9);
                bpy bpyVar4 = new bpy(R.string.review_keep_editing);
                boolean zJ20 = wceVar4.j(nrtVar11);
                Object objO27 = wceVar4.o0();
                if (zJ20 || objO27 == obj11) {
                    uhlVar3 = uhlVar6;
                    b = 0;
                    Object obj29 = new Function0() { // from class: uit
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b;
                            uhl uhlVar7 = uhlVar3;
                            nrt nrtVar12 = nrtVar11;
                            switch (b4) {
                                case 0:
                                    nrtVar12.C6();
                                    uhlVar7.setValue(f7w.Expanded);
                                    break;
                                default:
                                    nrtVar12.C6();
                                    uhlVar7.setValue(f7w.Expanded);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar4.R0(obj29);
                    obj10 = obj29;
                } else {
                    uhlVar3 = uhlVar6;
                    b = 0;
                    obj10 = objO27;
                }
                tb60 tb60Var2 = new tb60(bpyVar4, (Function0) obj10);
                boolean zJ21 = wceVar4.j(nrtVar11);
                Object objO28 = wceVar4.o0();
                Object obj30 = objO28;
                if (zJ21 || objO28 == obj11) {
                    final byte b4 = 1;
                    Object obj31 = new Function0() { // from class: uit
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = b4;
                            uhl uhlVar7 = uhlVar3;
                            nrt nrtVar12 = nrtVar11;
                            switch (b5) {
                                case 0:
                                    nrtVar12.C6();
                                    uhlVar7.setValue(f7w.Expanded);
                                    break;
                                default:
                                    nrtVar12.C6();
                                    uhlVar7.setValue(f7w.Expanded);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar4.R0(obj31);
                    obj30 = obj31;
                }
                nrtVar6 = nrtVar11;
                ss4Var.a(bpyVar, tb60Var, tb60Var2, null, null, bpyVar2, null, (Function0) obj30, null, null, wceVar4, 0, 0, 856);
                wce wceVar5 = wceVar4;
                wceVar5.w(b);
                wceVar2 = wceVar5;
            } else {
                nrtVar6 = nrtVar11;
                wceVar4.F0(1522533712);
                wceVar4.w(false);
                wceVar2 = wceVar4;
            }
            myrVar2 = myrVar5;
            obj = obj7;
            a8qVar2 = a8qVar5;
            nrtVar2 = nrtVar6;
            wceVar = wceVar2;
        } else {
            wceVar3.w0();
            nrtVar2 = nrtVar;
            myrVar2 = myrVar;
            obj = hb30Var;
            a8qVar2 = a8qVar;
            wceVar = wceVar3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ff(reviewFlowConfig, aquVar, function0, function1, nrtVar2, myrVar2, obj, a8qVar2, i, (byte) 8);
        }
    }

    public static final void C(ccv ccvVar, lf7 lf7Var, o7l o7lVar, Function1 function1, rk5 rk5Var, int i) {
        ccvVar.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1652068501);
        int i2 = (wceVar.h(ccvVar) ? 4 : 2) | i | (wceVar.h(lf7Var) ? 32 : 16) | 384 | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            if (ccvVar instanceof acv) {
                wceVar.F0(742779328);
                zyu zyuVarL = szr.L(wceVar);
                w2l w2lVar = w2l.k;
                gh5 gh5VarK = szr.K(1606791169, wceVar, new ggm(ccvVar, lf7Var, zyuVarL));
                boolean z = (i2 & 7168) == 2048;
                Object objO0 = wceVar.o0();
                if (z || objO0 == qk5.a) {
                    objO0 = new dep(function1, (byte) 21);
                    wceVar.R0(objO0);
                }
                w2lVar.N0(gh5VarK, null, (Function1) objO0, 0L, wceVar, 24582);
                wceVar.w(false);
            } else {
                if (!(ccvVar instanceof bcv)) {
                    throw yjx.p(wceVar, -1500061867, false);
                }
                wceVar.F0(-1500030439);
                wceVar.w(false);
            }
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) ccvVar, (Object) lf7Var, (Object) o7lVar2, (Object) function1, i, (byte) 17);
        }
    }

    public static final void D(lf00 lf00Var, float f, boolean z, xje xjeVar, mf00 mf00Var, ofy ofyVar, rk5 rk5Var, int i) {
        int i2;
        float f2;
        wce wceVar;
        Object peyVar;
        wce wceVar2;
        uex uexVar;
        uex uexVar2;
        uex uexVar3;
        int i3;
        ofyVar.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1345698098);
        if ((i & 6) == 0) {
            i2 = (wceVar3.h(lf00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            f2 = f;
            i2 |= wceVar3.e(f2) ? 32 : 16;
        } else {
            f2 = f;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar3.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar3.h(xjeVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar3.h(mf00Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar3.h(ofyVar) : wceVar3.j(ofyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar3.t0(i2 & 1, (74899 & i2) != 74898)) {
            jf00 jf00Var = lf00Var.b;
            kg00 kg00Var = jf00Var.h;
            int i4 = (i2 << 3) & 896;
            uex uexVarR = wgj.R("trail_head_selected_image_id", kg00Var.a, Float.valueOf(f2), kg00Var.b, kg00Var.c, kg00Var.d, wceVar3, i4, 8);
            bg00 bg00Var = jf00Var.e;
            uex uexVarR2 = wgj.R("trail_head_completed_selected_image_id", bg00Var.a, Float.valueOf(f2), bg00Var.b, bg00Var.c, bg00Var.d, wceVar3, i4, 8);
            ig00 ig00Var = jf00Var.c;
            uex uexVarR3 = wgj.R("trail_head_saved_selected_image_id", ig00Var.a, Float.valueOf(f2), ig00Var.b, ig00Var.c, ig00Var.d, wceVar3, i4, 8);
            xf00 xf00Var = jf00Var.g;
            uex uexVarR4 = wgj.R("trail_head_closed_selected_image_id", xf00Var.a, Float.valueOf(f2), xf00Var.b, xf00Var.c, xf00Var.d, wceVar3, i4, 8);
            String strD0 = uq50.d0(wceVar3, R.string.trails);
            Float fValueOf = Float.valueOf(f2);
            boolean zH = ((i2 & 458752) == 131072 || ((i2 & 262144) != 0 && wceVar3.j(ofyVar))) | wceVar3.h(uexVarR) | wceVar3.h(uexVarR2) | wceVar3.h(uexVarR3) | wceVar3.h(uexVarR4);
            Object objO0 = wceVar3.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                wceVar2 = wceVar3;
                uexVar = uexVarR3;
                uexVar2 = uexVarR2;
                peyVar = new pey(uexVarR, uexVar2, uexVar, uexVarR4, ofyVar, null);
                uexVar3 = uexVarR;
                wceVar2.R0(peyVar);
            } else {
                wceVar2 = wceVar3;
                uexVar = uexVarR3;
                peyVar = objO0;
                uexVar2 = uexVarR2;
                uexVar3 = uexVarR;
            }
            f6j.c(lf00Var, fValueOf, (y3e) peyVar, wceVar2, i2 & 126);
            s2l s2lVar = s2l.t;
            String id = ssh.Selected.getId();
            x6d x6dVarC0 = c0(jf00Var.h, z, mf00Var);
            mad madVar = new mad(ipy.a, null, jf00Var.r, Boolean.TRUE, xhy.CENTER, 842);
            Set setB = luv.b(c9k.TrailHeadPin);
            boolean zH2 = ((i2 & 896) == 256) | wceVar2.h(strD0) | wceVar2.h(uexVar2) | wceVar2.h(uexVar) | wceVar2.h(uexVarR4) | wceVar2.h(uexVar3) | ((57344 & i2) == 16384);
            Object objO1 = wceVar2.o0();
            if (zH2 || objO1 == pk5Var) {
                uex uexVar4 = uexVar2;
                i3 = i2;
                fjw fjwVar = new fjw((byte) 1, strD0, mf00Var, uexVar4, uexVar, uexVarR4, uexVar3, z);
                wceVar2.R0(fjwVar);
                objO1 = fjwVar;
            } else {
                i3 = i2;
            }
            wce wceVar4 = wceVar2;
            s2lVar.w(xjeVar, id, x6dVarC0, madVar, setB, (Function1) objO1, wceVar4, ((i3 >> 9) & 14) | 24576);
            wceVar = wceVar4;
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i900(lf00Var, f, z, xjeVar, mf00Var, ofyVar, i, (byte) 0);
        }
    }

    public static final void E(final int i, final int i2, rk5 rk5Var, final o7l o7lVar, final boolean z) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1154151390);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && wceVar.i(z)) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                if (i4 != 0) {
                    o7lVar = l7l.b;
                }
                if ((i2 & 2) != 0) {
                    z = ((Boolean) wceVar.n(b39.g)).booleanValue();
                }
            } else {
                wceVar.w0();
            }
            wceVar.x();
            isg.b(AndroidCompositionLocals_androidKt.b.a(d8j.W(z, wceVar)), szr.K(-1808512866, wceVar, new cxt(o7lVar, (byte) 3)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: f4w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    iaj.E(p45.i0(i | 1), i2, (rk5) obj, o7lVar, z);
                    return Unit.a;
                }
            };
        }
    }

    public static final void F(int i, rk5 rk5Var, o7l o7lVar, cpy cpyVar, cpy cpyVar2) {
        cpy cpyVar3;
        int i2;
        wce wceVar;
        cpyVar.getClass();
        cpyVar2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1865990682);
        if ((i & 6) == 0) {
            cpyVar3 = cpyVar;
            i2 = (wceVar2.h(cpyVar3) ? 4 : 2) | i;
        } else {
            cpyVar3 = cpyVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(cpyVar3, null, null, null, riy.Size200, null, null, 2, 1, null, wceVar2, (i2 & 14) | 113270784, 0, 622);
            wceVar = wceVar2;
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7l.b, y29.A));
            vlfVar.I(cpyVar2, null, null, o29.d, uiy.Size50, 2, 2, null, null, null, wceVar2, ((i2 >> 3) & 14) | 1794048, 0, 902);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(cpyVar, cpyVar2, o7lVar, i, (byte) 10);
        }
    }

    public static final void G(cpy cpyVar, cpy cpyVar2, cpy cpyVar3, cpy cpyVar4, rk5 rk5Var, int i) {
        int i2;
        cpyVar.getClass();
        cpyVar2.getClass();
        cpyVar3.getClass();
        cpyVar4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(851677012);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(cpyVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(cpyVar3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(cpyVar4) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarU0 = ut3.u0(phw.e(l7lVar, 1.0f), czg.Min);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarU0);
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
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            F(i2 & 126, wceVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), cpyVar, cpyVar2);
            zfx.b.getClass();
            rj3.a(yg8.n(phw.c(phw.r(ut3.J0(l7lVar, y29.C, 0.0f, 0.0f, 0.0f, 14), 1.0f), 1.0f), hz8.d.d(wceVar), bb20.k), wceVar, 0);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            F((i2 >> 6) & 126, wceVar, ut3.J0(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), y29.E, 0.0f, 0.0f, 0.0f, 14), cpyVar3, cpyVar4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) cpyVar, (Object) cpyVar2, (Object) cpyVar3, (Object) cpyVar4, i, (byte) 24);
        }
    }

    public static final void H(boolean z, uw2 uw2Var, Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1485793114);
        byte b = 2;
        int i2 = (wceVar.i(z) ? 4 : 2) | i | (wceVar.h(uw2Var) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (z) {
            wceVar.F0(670434082);
            Unit unit = Unit.a;
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new gud(function0, null, b);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            dl5.j(function0, null, szr.K(-58918696, wceVar, new upy(uw2Var)), wceVar, ((i2 >> 6) & 14) | 384, 2);
            wceVar.w(false);
        } else {
            wceVar.F0(670674332);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q1r(z, (Object) uw2Var, (Object) function0, i, (byte) 7);
        }
    }

    public static final void I(viz vizVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        l29 l29Var = l29.d;
        ofj ofjVar = ofj.p;
        vizVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1298816978);
        int i2 = (wceVar.h(vizVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.l);
            long jD = fy8.d.d(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(yg8.n(l7lVar, jD, owtVarB), y29.C);
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wiz wizVar = vizVar.b;
            if (wgz.a[wizVar.ordinal()] == 1) {
                wceVar.F0(-34413586);
                ofjVar.h(k0(wizVar), null, null, m8g.ExtraSmall, l29Var, wceVar, 3120, 4);
                wceVar.w(false);
            } else {
                wceVar.F0(-34084242);
                ofjVar.o(k0(wizVar), null, null, m8g.ExtraSmall, l29Var, wceVar, 3120, 4);
                wceVar.w(false);
            }
            vlf.u.J(new apy(vizVar.a), null, null, l29Var, viy.Size50, 0, 0, null, null, null, wceVar, 24576, 998);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(vizVar, o7lVar2, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0222  */
    /* JADX WARN: Code duplicated, block: B:75:0x0290  */
    /* JADX WARN: Code duplicated, block: B:76:0x0293  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x02f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x02f7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void J(lf00 lf00Var, float f, final boolean z, xje xjeVar, final mf00 mf00Var, ofy ofyVar, rk5 rk5Var, int i) {
        int i2;
        float f2;
        ofy ofyVar2;
        boolean z2;
        boolean z3;
        Object l900Var;
        uex uexVar;
        wce wceVar;
        final uex uexVar2;
        final uex uexVar3;
        final uex uexVar4;
        final uex uexVar5;
        uex uexVar6;
        final String strD0;
        boolean z4;
        boolean zH;
        Object objO0;
        ofyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(727950832);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(lf00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            f2 = f;
            i2 |= wceVar2.e(f2) ? 32 : 16;
        } else {
            f2 = f;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(xjeVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(mf00Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar2.h(ofyVar) : wceVar2.j(ofyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            mx8 mx8Var = zfx.a;
            kz8 kz8Var = kz8.d;
            bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
            final String strU = cb60.u(g05.b(kz8Var.c((Context) wceVar2.n(bx9Var))));
            final String strU2 = cb60.u(g05.b(e19.d.c((Context) wceVar2.n(bx9Var))));
            final String strU3 = cb60.u(g05.b(x09.d.c((Context) wceVar2.n(bx9Var))));
            jf00 jf00Var = lf00Var.b;
            dg00 dg00Var = jf00Var.a;
            int i3 = (i2 << 3) & 896;
            uex uexVarR = wgj.R("trail_head_default_image_id", dg00Var.a, Float.valueOf(f2), dg00Var.b, dg00Var.c, dg00Var.d, wceVar2, i3, 8);
            zf00 zf00Var = jf00Var.d;
            uex uexVarR2 = wgj.R("trail_head_completed_image_id", zf00Var.a, Float.valueOf(f), zf00Var.b, zf00Var.c, zf00Var.d, wceVar2, i3, 8);
            gg00 gg00Var = jf00Var.b;
            int i4 = i2;
            uex uexVarR3 = wgj.R("trail_head_saved_image_id", gg00Var.a, Float.valueOf(f), gg00Var.b, gg00Var.c, gg00Var.d, wceVar2, i3, 8);
            vf00 vf00Var = jf00Var.f;
            uex uexVarR4 = wgj.R("trail_head_closed_image_id", vf00Var.a, Float.valueOf(f), vf00Var.b, vf00Var.c, vf00Var.d, wceVar2, i3, 8);
            fg00 fg00Var = jf00Var.i;
            uex uexVarR5 = wgj.R("trail_head_default_viewed_image_id", fg00Var.a, Float.valueOf(f), fg00Var.b, fg00Var.c, fg00Var.d, wceVar2, i3, 8);
            yf00 yf00Var = jf00Var.j;
            uex uexVarR6 = wgj.R("trail_head_closed_viewed_image_id", yf00Var.a, Float.valueOf(f), yf00Var.b, yf00Var.c, yf00Var.d, wceVar2, i3, 8);
            cg00 cg00Var = jf00Var.k;
            uex uexVar7 = uexVarR6;
            uex uexVarR7 = wgj.R("trail_head_completed_viewed_image_id", cg00Var.a, Float.valueOf(f), cg00Var.b, cg00Var.c, cg00Var.d, wceVar2, i3, 8);
            jg00 jg00Var = jf00Var.l;
            final uex uexVarR8 = wgj.R("trail_head_saved_viewed_image_id", jg00Var.a, Float.valueOf(f), jg00Var.b, jg00Var.c, jg00Var.d, wceVar2, i3, 8);
            Float fValueOf = Float.valueOf(f);
            boolean zH2 = wceVar2.h(uexVarR) | wceVar2.h(uexVarR2) | wceVar2.h(uexVarR3) | wceVar2.h(uexVarR4) | wceVar2.h(uexVarR5) | wceVar2.h(uexVar7) | wceVar2.h(uexVarR7) | wceVar2.h(uexVarR8);
            if ((i4 & 458752) != 131072) {
                if ((i4 & 262144) != 0) {
                    ofyVar2 = ofyVar;
                    if (wceVar2.j(ofyVar2)) {
                    }
                    z3 = zH2 | z2;
                    Object objO1 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (!z3 || objO1 == pk5Var) {
                        uexVar = uexVarR7;
                        wceVar = wceVar2;
                        l900Var = new l900(uexVarR, uexVarR2, uexVarR3, uexVarR4, uexVarR5, uexVar7, uexVar, uexVarR8, ofyVar2, null);
                        uexVar2 = uexVarR3;
                        uexVar3 = uexVarR5;
                        uexVar7 = uexVar7;
                        uexVar4 = uexVarR4;
                        uexVar5 = uexVarR2;
                        uexVar6 = uexVarR;
                        wceVar.R0(l900Var);
                    } else {
                        uexVar = uexVarR7;
                        uexVar3 = uexVarR5;
                        uexVar6 = uexVarR;
                        uexVar4 = uexVarR4;
                        wceVar = wceVar2;
                        l900Var = objO1;
                        uexVar5 = uexVarR2;
                        uexVar2 = uexVarR3;
                    }
                    f6j.c(lf00Var, fValueOf, (y3e) l900Var, wceVar, i4 & 126);
                    strD0 = uq50.d0(wceVar, R.string.trails);
                    s2l s2lVar = s2l.t;
                    String id = ssh.Default.getId();
                    x6d x6dVarC0 = c0(jf00Var.a, z, mf00Var);
                    mad madVar = new mad(ipy.a, null, jf00Var.r, Boolean.TRUE, xhy.CENTER, 842);
                    Set setB = luv.b(c9k.TrailHeadPin);
                    if ((i4 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zH = z4 | wceVar.h(strD0) | wceVar.h(uexVar) | wceVar.h(uexVarR8) | wceVar.h(uexVar7) | wceVar.h(uexVar3) | wceVar.h(uexVar5) | wceVar.h(uexVar2) | wceVar.h(uexVar4) | wceVar.h(uexVar6) | wceVar.h(strU3) | wceVar.h(strU) | wceVar.h(strU2) | ((i4 & 57344) == 16384);
                    objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        final uex uexVar8 = uexVar;
                        final uex uexVar9 = uexVar6;
                        final uex uexVar10 = uexVar7;
                        Function1 function1 = new Function1() { // from class: k900
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                cyx cyxVar = (cyx) obj;
                                cyxVar.getClass();
                                boolean z5 = z;
                                if (z5) {
                                    b5c[] b5cVarArr = {yg8.C(p9d.TrailCount.getKey())};
                                    y4c y4cVar = new y4c("to-string");
                                    y4cVar.a(b5cVarArr[0]);
                                    b5c[] b5cVarArr2 = {y4cVar.c(), new b5c(rr4.l(ServerSentEventKt.SPACE, strD0))};
                                    y4c y4cVar2 = new y4c("concat");
                                    for (int i5 = 0; i5 < 2; i5++) {
                                        y4cVar2.a(b5cVarArr2[i5]);
                                    }
                                    ((nqw) cyxVar.z).setValue(new sud((Value) y4cVar2.c()));
                                }
                                y4c y4cVar3 = new y4c("case");
                                y4cVar3.d(new ttz((byte) 20));
                                y4cVar3.m(new h900(uexVar8, uexVarR8, uexVar10, uexVar3, (byte) 0));
                                y4cVar3.m(new h900(uexVar5, uexVar2, uexVar4, uexVar9, (byte) 1));
                                Unit unit = Unit.a;
                                ((nqw) cyxVar.e).setValue(new peg(y4cVar3.c(), null));
                                ((nqw) cyxVar.x0).setValue(new s05((Value) yg8.b0(new u81((Object) strU, (Object) strU2, z5, (Object) strU3, (byte) 11))));
                                mf00 mf00Var2 = mf00Var;
                                if (mf00Var2 != null) {
                                    tfg tfgVar = mf00Var2.b;
                                    tfg tfgVar2 = mf00Var2.d;
                                    List listJ = iz4.j(Double.valueOf(((Number) tfgVar2.b.get(0)).doubleValue() + ((Number) tfgVar.b.get(0)).doubleValue()), Double.valueOf(((Number) tfgVar2.b.get(1)).doubleValue() + ((Number) tfgVar.b.get(1)).doubleValue()));
                                    y4c y4cVar4 = new y4c("case");
                                    y4cVar4.d(new ttz((byte) 21));
                                    y4cVar4.i(listJ);
                                    y4cVar4.d(new ttz((byte) 22));
                                    y4cVar4.i(listJ);
                                    y4cVar4.d(new ttz((byte) 23));
                                    y4cVar4.i(listJ);
                                    y4cVar4.i(tfgVar);
                                    Unit unit2 = Unit.a;
                                    ((nqw) cyxVar.I).setValue(new ml9(y4cVar4.c()));
                                    ((nqw) cyxVar.g).setValue(new ml9(yg8.N(mf00Var2.c)));
                                }
                                ((nqw) cyxVar.t).setValue(new rl9((Value) yg8.C(p9d.Priority.getKey())));
                                return Unit.a;
                            }
                        };
                        wceVar.R0(function1);
                        objO0 = function1;
                    }
                    wce wceVar3 = wceVar;
                    s2lVar.w(xjeVar, id, x6dVarC0, madVar, setB, (Function1) objO0, wceVar3, ((i4 >> 9) & 14) | 24576);
                    wceVar2 = wceVar3;
                } else {
                    ofyVar2 = ofyVar;
                }
                z2 = false;
                z3 = zH2 | z2;
                Object objO2 = wceVar2.o0();
                pk5 pk5Var2 = qk5.a;
                if (z3) {
                    uexVar = uexVarR7;
                    wceVar = wceVar2;
                    l900Var = new l900(uexVarR, uexVarR2, uexVarR3, uexVarR4, uexVarR5, uexVar7, uexVar, uexVarR8, ofyVar2, null);
                    uexVar2 = uexVarR3;
                    uexVar3 = uexVarR5;
                    uexVar7 = uexVar7;
                    uexVar4 = uexVarR4;
                    uexVar5 = uexVarR2;
                    uexVar6 = uexVarR;
                    wceVar.R0(l900Var);
                } else {
                    uexVar = uexVarR7;
                    wceVar = wceVar2;
                    l900Var = new l900(uexVarR, uexVarR2, uexVarR3, uexVarR4, uexVarR5, uexVar7, uexVar, uexVarR8, ofyVar2, null);
                    uexVar2 = uexVarR3;
                    uexVar3 = uexVarR5;
                    uexVar7 = uexVar7;
                    uexVar4 = uexVarR4;
                    uexVar5 = uexVarR2;
                    uexVar6 = uexVarR;
                    wceVar.R0(l900Var);
                }
                f6j.c(lf00Var, fValueOf, (y3e) l900Var, wceVar, i4 & 126);
                strD0 = uq50.d0(wceVar, R.string.trails);
                s2l s2lVar2 = s2l.t;
                String id2 = ssh.Default.getId();
                x6d x6dVarC1 = c0(jf00Var.a, z, mf00Var);
                mad madVar2 = new mad(ipy.a, null, jf00Var.r, Boolean.TRUE, xhy.CENTER, 842);
                Set setB2 = luv.b(c9k.TrailHeadPin);
                if ((i4 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zH = z4 | wceVar.h(strD0) | wceVar.h(uexVar) | wceVar.h(uexVarR8) | wceVar.h(uexVar7) | wceVar.h(uexVar3) | wceVar.h(uexVar5) | wceVar.h(uexVar2) | wceVar.h(uexVar4) | wceVar.h(uexVar6) | wceVar.h(strU3) | wceVar.h(strU) | wceVar.h(strU2) | ((i4 & 57344) == 16384);
                objO0 = wceVar.o0();
                if (zH) {
                    final uex uexVar11 = uexVar;
                    final uex uexVar12 = uexVar6;
                    final uex uexVar13 = uexVar7;
                    Function1 function2 = new Function1() { // from class: k900
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            cyx cyxVar = (cyx) obj;
                            cyxVar.getClass();
                            boolean z5 = z;
                            if (z5) {
                                b5c[] b5cVarArr = {yg8.C(p9d.TrailCount.getKey())};
                                y4c y4cVar = new y4c("to-string");
                                y4cVar.a(b5cVarArr[0]);
                                b5c[] b5cVarArr2 = {y4cVar.c(), new b5c(rr4.l(ServerSentEventKt.SPACE, strD0))};
                                y4c y4cVar2 = new y4c("concat");
                                for (int i5 = 0; i5 < 2; i5++) {
                                    y4cVar2.a(b5cVarArr2[i5]);
                                }
                                ((nqw) cyxVar.z).setValue(new sud((Value) y4cVar2.c()));
                            }
                            y4c y4cVar3 = new y4c("case");
                            y4cVar3.d(new ttz((byte) 20));
                            y4cVar3.m(new h900(uexVar11, uexVarR8, uexVar13, uexVar3, (byte) 0));
                            y4cVar3.m(new h900(uexVar5, uexVar2, uexVar4, uexVar12, (byte) 1));
                            Unit unit = Unit.a;
                            ((nqw) cyxVar.e).setValue(new peg(y4cVar3.c(), null));
                            ((nqw) cyxVar.x0).setValue(new s05((Value) yg8.b0(new u81((Object) strU, (Object) strU2, z5, (Object) strU3, (byte) 11))));
                            mf00 mf00Var2 = mf00Var;
                            if (mf00Var2 != null) {
                                tfg tfgVar = mf00Var2.b;
                                tfg tfgVar2 = mf00Var2.d;
                                List listJ = iz4.j(Double.valueOf(((Number) tfgVar2.b.get(0)).doubleValue() + ((Number) tfgVar.b.get(0)).doubleValue()), Double.valueOf(((Number) tfgVar2.b.get(1)).doubleValue() + ((Number) tfgVar.b.get(1)).doubleValue()));
                                y4c y4cVar4 = new y4c("case");
                                y4cVar4.d(new ttz((byte) 21));
                                y4cVar4.i(listJ);
                                y4cVar4.d(new ttz((byte) 22));
                                y4cVar4.i(listJ);
                                y4cVar4.d(new ttz((byte) 23));
                                y4cVar4.i(listJ);
                                y4cVar4.i(tfgVar);
                                Unit unit2 = Unit.a;
                                ((nqw) cyxVar.I).setValue(new ml9(y4cVar4.c()));
                                ((nqw) cyxVar.g).setValue(new ml9(yg8.N(mf00Var2.c)));
                            }
                            ((nqw) cyxVar.t).setValue(new rl9((Value) yg8.C(p9d.Priority.getKey())));
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function2);
                    objO0 = function2;
                } else {
                    final uex uexVar14 = uexVar;
                    final uex uexVar15 = uexVar6;
                    final uex uexVar16 = uexVar7;
                    Function1 function3 = new Function1() { // from class: k900
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            cyx cyxVar = (cyx) obj;
                            cyxVar.getClass();
                            boolean z5 = z;
                            if (z5) {
                                b5c[] b5cVarArr = {yg8.C(p9d.TrailCount.getKey())};
                                y4c y4cVar = new y4c("to-string");
                                y4cVar.a(b5cVarArr[0]);
                                b5c[] b5cVarArr2 = {y4cVar.c(), new b5c(rr4.l(ServerSentEventKt.SPACE, strD0))};
                                y4c y4cVar2 = new y4c("concat");
                                for (int i5 = 0; i5 < 2; i5++) {
                                    y4cVar2.a(b5cVarArr2[i5]);
                                }
                                ((nqw) cyxVar.z).setValue(new sud((Value) y4cVar2.c()));
                            }
                            y4c y4cVar3 = new y4c("case");
                            y4cVar3.d(new ttz((byte) 20));
                            y4cVar3.m(new h900(uexVar14, uexVarR8, uexVar16, uexVar3, (byte) 0));
                            y4cVar3.m(new h900(uexVar5, uexVar2, uexVar4, uexVar15, (byte) 1));
                            Unit unit = Unit.a;
                            ((nqw) cyxVar.e).setValue(new peg(y4cVar3.c(), null));
                            ((nqw) cyxVar.x0).setValue(new s05((Value) yg8.b0(new u81((Object) strU, (Object) strU2, z5, (Object) strU3, (byte) 11))));
                            mf00 mf00Var2 = mf00Var;
                            if (mf00Var2 != null) {
                                tfg tfgVar = mf00Var2.b;
                                tfg tfgVar2 = mf00Var2.d;
                                List listJ = iz4.j(Double.valueOf(((Number) tfgVar2.b.get(0)).doubleValue() + ((Number) tfgVar.b.get(0)).doubleValue()), Double.valueOf(((Number) tfgVar2.b.get(1)).doubleValue() + ((Number) tfgVar.b.get(1)).doubleValue()));
                                y4c y4cVar4 = new y4c("case");
                                y4cVar4.d(new ttz((byte) 21));
                                y4cVar4.i(listJ);
                                y4cVar4.d(new ttz((byte) 22));
                                y4cVar4.i(listJ);
                                y4cVar4.d(new ttz((byte) 23));
                                y4cVar4.i(listJ);
                                y4cVar4.i(tfgVar);
                                Unit unit2 = Unit.a;
                                ((nqw) cyxVar.I).setValue(new ml9(y4cVar4.c()));
                                ((nqw) cyxVar.g).setValue(new ml9(yg8.N(mf00Var2.c)));
                            }
                            ((nqw) cyxVar.t).setValue(new rl9((Value) yg8.C(p9d.Priority.getKey())));
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function3);
                    objO0 = function3;
                }
                wce wceVar4 = wceVar;
                s2lVar2.w(xjeVar, id2, x6dVarC1, madVar2, setB2, (Function1) objO0, wceVar4, ((i4 >> 9) & 14) | 24576);
                wceVar2 = wceVar4;
            } else {
                ofyVar2 = ofyVar;
            }
            z2 = true;
            z3 = zH2 | z2;
            Object objO3 = wceVar2.o0();
            pk5 pk5Var3 = qk5.a;
            if (z3) {
                uexVar = uexVarR7;
                wceVar = wceVar2;
                l900Var = new l900(uexVarR, uexVarR2, uexVarR3, uexVarR4, uexVarR5, uexVar7, uexVar, uexVarR8, ofyVar2, null);
                uexVar2 = uexVarR3;
                uexVar3 = uexVarR5;
                uexVar7 = uexVar7;
                uexVar4 = uexVarR4;
                uexVar5 = uexVarR2;
                uexVar6 = uexVarR;
                wceVar.R0(l900Var);
            } else {
                uexVar = uexVarR7;
                wceVar = wceVar2;
                l900Var = new l900(uexVarR, uexVarR2, uexVarR3, uexVarR4, uexVarR5, uexVar7, uexVar, uexVarR8, ofyVar2, null);
                uexVar2 = uexVarR3;
                uexVar3 = uexVarR5;
                uexVar7 = uexVar7;
                uexVar4 = uexVarR4;
                uexVar5 = uexVarR2;
                uexVar6 = uexVarR;
                wceVar.R0(l900Var);
            }
            f6j.c(lf00Var, fValueOf, (y3e) l900Var, wceVar, i4 & 126);
            strD0 = uq50.d0(wceVar, R.string.trails);
            s2l s2lVar3 = s2l.t;
            String id3 = ssh.Default.getId();
            x6d x6dVarC2 = c0(jf00Var.a, z, mf00Var);
            mad madVar3 = new mad(ipy.a, null, jf00Var.r, Boolean.TRUE, xhy.CENTER, 842);
            Set setB3 = luv.b(c9k.TrailHeadPin);
            if ((i4 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            zH = z4 | wceVar.h(strD0) | wceVar.h(uexVar) | wceVar.h(uexVarR8) | wceVar.h(uexVar7) | wceVar.h(uexVar3) | wceVar.h(uexVar5) | wceVar.h(uexVar2) | wceVar.h(uexVar4) | wceVar.h(uexVar6) | wceVar.h(strU3) | wceVar.h(strU) | wceVar.h(strU2) | ((i4 & 57344) == 16384);
            objO0 = wceVar.o0();
            if (zH) {
                final uex uexVar17 = uexVar;
                final uex uexVar18 = uexVar6;
                final uex uexVar19 = uexVar7;
                Function1 function4 = new Function1() { // from class: k900
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        cyx cyxVar = (cyx) obj;
                        cyxVar.getClass();
                        boolean z5 = z;
                        if (z5) {
                            b5c[] b5cVarArr = {yg8.C(p9d.TrailCount.getKey())};
                            y4c y4cVar = new y4c("to-string");
                            y4cVar.a(b5cVarArr[0]);
                            b5c[] b5cVarArr2 = {y4cVar.c(), new b5c(rr4.l(ServerSentEventKt.SPACE, strD0))};
                            y4c y4cVar2 = new y4c("concat");
                            for (int i5 = 0; i5 < 2; i5++) {
                                y4cVar2.a(b5cVarArr2[i5]);
                            }
                            ((nqw) cyxVar.z).setValue(new sud((Value) y4cVar2.c()));
                        }
                        y4c y4cVar3 = new y4c("case");
                        y4cVar3.d(new ttz((byte) 20));
                        y4cVar3.m(new h900(uexVar17, uexVarR8, uexVar19, uexVar3, (byte) 0));
                        y4cVar3.m(new h900(uexVar5, uexVar2, uexVar4, uexVar18, (byte) 1));
                        Unit unit = Unit.a;
                        ((nqw) cyxVar.e).setValue(new peg(y4cVar3.c(), null));
                        ((nqw) cyxVar.x0).setValue(new s05((Value) yg8.b0(new u81((Object) strU, (Object) strU2, z5, (Object) strU3, (byte) 11))));
                        mf00 mf00Var2 = mf00Var;
                        if (mf00Var2 != null) {
                            tfg tfgVar = mf00Var2.b;
                            tfg tfgVar2 = mf00Var2.d;
                            List listJ = iz4.j(Double.valueOf(((Number) tfgVar2.b.get(0)).doubleValue() + ((Number) tfgVar.b.get(0)).doubleValue()), Double.valueOf(((Number) tfgVar2.b.get(1)).doubleValue() + ((Number) tfgVar.b.get(1)).doubleValue()));
                            y4c y4cVar4 = new y4c("case");
                            y4cVar4.d(new ttz((byte) 21));
                            y4cVar4.i(listJ);
                            y4cVar4.d(new ttz((byte) 22));
                            y4cVar4.i(listJ);
                            y4cVar4.d(new ttz((byte) 23));
                            y4cVar4.i(listJ);
                            y4cVar4.i(tfgVar);
                            Unit unit2 = Unit.a;
                            ((nqw) cyxVar.I).setValue(new ml9(y4cVar4.c()));
                            ((nqw) cyxVar.g).setValue(new ml9(yg8.N(mf00Var2.c)));
                        }
                        ((nqw) cyxVar.t).setValue(new rl9((Value) yg8.C(p9d.Priority.getKey())));
                        return Unit.a;
                    }
                };
                wceVar.R0(function4);
                objO0 = function4;
            } else {
                final uex uexVar110 = uexVar;
                final uex uexVar111 = uexVar6;
                final uex uexVar112 = uexVar7;
                Function1 function5 = new Function1() { // from class: k900
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        cyx cyxVar = (cyx) obj;
                        cyxVar.getClass();
                        boolean z5 = z;
                        if (z5) {
                            b5c[] b5cVarArr = {yg8.C(p9d.TrailCount.getKey())};
                            y4c y4cVar = new y4c("to-string");
                            y4cVar.a(b5cVarArr[0]);
                            b5c[] b5cVarArr2 = {y4cVar.c(), new b5c(rr4.l(ServerSentEventKt.SPACE, strD0))};
                            y4c y4cVar2 = new y4c("concat");
                            for (int i5 = 0; i5 < 2; i5++) {
                                y4cVar2.a(b5cVarArr2[i5]);
                            }
                            ((nqw) cyxVar.z).setValue(new sud((Value) y4cVar2.c()));
                        }
                        y4c y4cVar3 = new y4c("case");
                        y4cVar3.d(new ttz((byte) 20));
                        y4cVar3.m(new h900(uexVar110, uexVarR8, uexVar112, uexVar3, (byte) 0));
                        y4cVar3.m(new h900(uexVar5, uexVar2, uexVar4, uexVar111, (byte) 1));
                        Unit unit = Unit.a;
                        ((nqw) cyxVar.e).setValue(new peg(y4cVar3.c(), null));
                        ((nqw) cyxVar.x0).setValue(new s05((Value) yg8.b0(new u81((Object) strU, (Object) strU2, z5, (Object) strU3, (byte) 11))));
                        mf00 mf00Var2 = mf00Var;
                        if (mf00Var2 != null) {
                            tfg tfgVar = mf00Var2.b;
                            tfg tfgVar2 = mf00Var2.d;
                            List listJ = iz4.j(Double.valueOf(((Number) tfgVar2.b.get(0)).doubleValue() + ((Number) tfgVar.b.get(0)).doubleValue()), Double.valueOf(((Number) tfgVar2.b.get(1)).doubleValue() + ((Number) tfgVar.b.get(1)).doubleValue()));
                            y4c y4cVar4 = new y4c("case");
                            y4cVar4.d(new ttz((byte) 21));
                            y4cVar4.i(listJ);
                            y4cVar4.d(new ttz((byte) 22));
                            y4cVar4.i(listJ);
                            y4cVar4.d(new ttz((byte) 23));
                            y4cVar4.i(listJ);
                            y4cVar4.i(tfgVar);
                            Unit unit2 = Unit.a;
                            ((nqw) cyxVar.I).setValue(new ml9(y4cVar4.c()));
                            ((nqw) cyxVar.g).setValue(new ml9(yg8.N(mf00Var2.c)));
                        }
                        ((nqw) cyxVar.t).setValue(new rl9((Value) yg8.C(p9d.Priority.getKey())));
                        return Unit.a;
                    }
                };
                wceVar.R0(function5);
                objO0 = function5;
            }
            wce wceVar5 = wceVar;
            s2lVar3.w(xjeVar, id3, x6dVarC2, madVar3, setB3, (Function1) objO0, wceVar5, ((i4 >> 9) & 14) | 24576);
            wceVar2 = wceVar5;
        } else {
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i900(lf00Var, f, z, xjeVar, mf00Var, ofyVar, i, (byte) 1);
        }
    }

    public static final void K(vie vieVar, vie vieVar2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-675222692);
        int i2 = i & 1;
        if (!wceVar.t0(i2, i2 != 0)) {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(vieVar, vieVar2, i, (byte) 6);
        }
    }

    public static final void L(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1383564189);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar = l7l.b;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar), pwt.b(y29.m));
            zfx.b.getClass();
            float f = y29.E;
            o7l o7lVarG0 = ut3.G0(o7lVarN, f, f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            chg chgVar = chg.v;
            chgVar.p(phw.g(phw.e(o7lVar, 0.5f), 16.0f), wceVar, 6);
            chgVar.p(phw.g(phw.e(o7lVar, 0.3f), 16.0f), wceVar, 6);
            wceVar.w(true);
            chgVar.f(phw.n(o7lVar, 24.0f), wceVar, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, HttpConstants.CR);
        }
    }

    public static final void M(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-109997330);
        int i2 = (i & 6) == 0 ? (wceVar.h(o7lVar) ? 4 : 2) | i : i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarD, y29.E, y29.G);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-704969272);
            for (int i3 = 0; i3 < 6; i3++) {
                L(null, wceVar, 0);
                if (i3 < 5) {
                    wceVar.F0(-1979610310);
                    jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1979548806);
                    wceVar.w(false);
                }
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, (byte) 14);
        }
    }

    public static final void N(cpy cpyVar, cpy cpyVar2, cpy cpyVar3, cpy cpyVar4, cpy cpyVar5, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        cpyVar.getClass();
        cpyVar2.getClass();
        cpyVar3.getClass();
        cpyVar4.getClass();
        cpyVar5.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1355080042);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16) | (wceVar.h(cpyVar3) ? 256 : 128) | (wceVar.h(cpyVar4) ? 2048 : 1024) | (wceVar.h(cpyVar5) ? 16384 : 8192) | (wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarC = androidx.compose.foundation.b.c(yg8.n(hzg.i(phw.e(o7lVar, 1.0f), owtVarB), ry8.d.d(wceVar), owtVarB), false, null, null, function0, 15);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            float f = y29.D;
            float f2 = y29.E;
            float f3 = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarI0 = ut3.I0(l7lVar, f2, f, f2, f3);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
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
            l(cpyVar, wceVar, i2 & 14);
            e78.d(wceVar, phw.g(l7lVar, f));
            G(cpyVar2, cpyVar3, cpyVar4, cpyVar5, wceVar, (i2 >> 3) & 8190);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) cpyVar, (Object) cpyVar2, (Object) cpyVar3, (Object) cpyVar4, (Object) cpyVar5, (b4e) function0, (Object) o7lVar, i, (byte) 26);
        }
    }

    public static final void O(tfg tfgVar, hai haiVar, o7l o7lVar, rk5 rk5Var, int i) {
        hai haiVar2;
        o7l o7lVar2;
        f6s f6sVarE;
        lb30 lb30Var;
        tfgVar.getClass();
        List<cpy> list = tfgVar.b;
        haiVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(130393664);
        int i2 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(haiVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (list.isEmpty()) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    lb30Var = new lb30(tfgVar, haiVar, o7lVar, i, (byte) 0);
                }
            } else {
                haiVar2 = haiVar;
                o7lVar2 = o7lVar;
                o7lVar2.getClass();
                o7l o7lVarP = e78.p(o7lVar2, new p7l(haiVar2, b));
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarP);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar, mokVarC, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                ofj ofjVar = al6.h;
                l7l l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                idu iduVarA = hdu.a(ofjVar, jy9.l, wceVar, 6);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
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
                wceVar.F0(-564315266);
                for (cpy cpyVar : list) {
                    ufx ufxVar = haiVar2.h;
                    uiy uiyVar = haiVar2.j;
                    aso asoVar = haiVar2.k;
                    nn1.c(cpyVar, ufxVar, uiyVar, asoVar != null ? ut3.E0(l7lVar, asoVar) : l7lVar, wceVar, 0);
                }
                jwo.r(wceVar, false, true, true);
            }
            f6sVarE.d = lb30Var;
        }
        haiVar2 = haiVar;
        o7lVar2 = o7lVar;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            lb30Var = new lb30(tfgVar, haiVar2, o7lVar2, i, (byte) 1);
            f6sVarE.d = lb30Var;
        }
    }

    public static void P(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        for (Object obj2 : spannableStringBuilder.getSpans(i, i2, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i && spannableStringBuilder.getSpanEnd(obj2) == i2 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i, i2, 33);
    }

    public static final ehd Q(egd egdVar, ofy ofyVar, String str) {
        return new ehd(new ehd(egdVar, new moi(new nwh((Object) ofyVar, (Object) str, (byte) 21), (byte) 10), cn1.e), cn1.f, new o63(ofyVar, str, (byte) 1));
    }

    public static final Bundle R(ReviewFlowConfig reviewFlowConfig) {
        return ut3.X(new Pair("REVIEW_CONFIG", reviewFlowConfig));
    }

    public static final c1j S(c1j c1jVar, c1j c1jVar2, c1j c1jVar3, c1j c1jVar4) {
        if (c1jVar4 == null) {
            return c1jVar3;
        }
        if (c1jVar instanceof a1j) {
            return (((c1jVar2 instanceof b1j) && (c1jVar4 instanceof b1j)) || (c1jVar4 instanceof z0j)) ? c1jVar4 : c1jVar;
        }
        return c1jVar4;
    }

    public static final j15 T(j15 j15Var, e1j e1jVar, e1j e1jVar2) {
        c1j c1jVar;
        c1j c1jVar2;
        c1j c1jVar3;
        e1jVar.getClass();
        c1j c1jVar4 = b1j.c;
        if (j15Var == null || (c1jVar = j15Var.a) == null) {
            c1jVar = c1jVar4;
        }
        c1j c1jVar5 = e1jVar.a;
        c1j c1jVarS = S(c1jVar, c1jVar5, c1jVar5, e1jVar2 != null ? e1jVar2.a : null);
        if (j15Var == null || (c1jVar2 = j15Var.b) == null) {
            c1jVar2 = c1jVar4;
        }
        c1j c1jVarS2 = S(c1jVar2, c1jVar5, e1jVar.b, e1jVar2 != null ? e1jVar2.b : null);
        if (j15Var != null && (c1jVar3 = j15Var.c) != null) {
            c1jVar4 = c1jVar3;
        }
        return new j15(c1jVarS, c1jVarS2, S(c1jVar4, c1jVar5, e1jVar.c, e1jVar2 != null ? e1jVar2.c : null), e1jVar, e1jVar2);
    }

    public static final boolean U(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj != obj2 && !Intrinsics.f(obj, obj2)) {
                if (obj != null && obj2 != null) {
                    if ((obj instanceof Bundle) && (obj2 instanceof Bundle)) {
                        if (!U((Bundle) obj, (Bundle) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                        if (!r52.b((Object[]) obj, (Object[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                        if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                        if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                        if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                        if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                        if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                        if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                        if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                        if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            return false;
                        }
                    } else if (!obj.equals(obj2)) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static final int V(Bundle bundle) {
        int iHashCode;
        Iterator<String> it = bundle.keySet().iterator();
        int i = 1;
        while (it.hasNext()) {
            Object obj = bundle.get(it.next());
            if (obj instanceof Bundle) {
                iHashCode = V((Bundle) obj);
            } else if (obj instanceof Object[]) {
                iHashCode = Arrays.deepHashCode((Object[]) obj);
            } else if (obj instanceof byte[]) {
                iHashCode = Arrays.hashCode((byte[]) obj);
            } else if (obj instanceof short[]) {
                iHashCode = Arrays.hashCode((short[]) obj);
            } else if (obj instanceof int[]) {
                iHashCode = Arrays.hashCode((int[]) obj);
            } else if (obj instanceof long[]) {
                iHashCode = Arrays.hashCode((long[]) obj);
            } else if (obj instanceof float[]) {
                iHashCode = Arrays.hashCode((float[]) obj);
            } else if (obj instanceof double[]) {
                iHashCode = Arrays.hashCode((double[]) obj);
            } else if (obj instanceof char[]) {
                iHashCode = Arrays.hashCode((char[]) obj);
            } else if (obj instanceof boolean[]) {
                iHashCode = Arrays.hashCode((boolean[]) obj);
            } else {
                iHashCode = obj != null ? obj.hashCode() : 0;
            }
            i = (i * 31) + iHashCode;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, rt60] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final int W(int i, String str) {
        ?? r5;
        ?? r6;
        int spanEnd;
        r8a r8aVarY = Y();
        Integer num = null;
        if (r8aVarY != null) {
            oo3.D("Not initialized yet", r8aVarY.c() == 1);
            oo3.C(str, "charSequence cannot be null");
            ?? r4 = (rt60) r8aVarY.e.a;
            r4.getClass();
            if (i < 0 || i >= str.length()) {
                r6 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                i510[] i510VarArr = (i510[]) spanned.getSpans(i, i + 1, i510.class);
                if (i510VarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(i510VarArr[0]);
                    r6 = str;
                } else {
                    ?? r7 = str;
                    spanEnd = ((d9a) r4.y(r7, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new d9a(i))).d;
                    r6 = r7;
                }
            } else {
                ?? r8 = str;
                spanEnd = ((d9a) r4.y(r8, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new d9a(i))).d;
                r6 = r8;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            r5 = r6;
            if (spanEnd != -1) {
                num = numValueOf;
                r5 = r6;
            }
        } else {
            r5 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r5);
        return characterInstance.following(i);
    }

    public static final int X(int i, String str) {
        r8a r8aVarY = Y();
        Integer num = null;
        if (r8aVarY != null) {
            Integer numValueOf = Integer.valueOf(r8aVarY.b(Math.max(0, i - 1), str));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final r8a Y() {
        if (!r8a.d()) {
            return null;
        }
        r8a r8aVarA = r8a.a();
        if (r8aVarA.c() == 1) {
            return r8aVarA;
        }
        return null;
    }

    public static final xsr Z() {
        return a;
    }

    public static final void a(uw2 uw2Var, rk5 rk5Var, int i) {
        tw2 sw2Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(541399925);
        byte b = 2;
        int i2 = (wceVar.h(uw2Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(new j42(-8.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            f(cn3.o0(2131230935, wceVar, 0), wceVar, 8);
            if (uw2Var == null || (sw2Var = uw2Var.c) == null) {
                sw2Var = new sw2("");
            }
            String str = uw2Var != null ? uw2Var.a : null;
            if (str == null) {
                str = "";
            }
            qw2 qw2Var = qw2.Large;
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(l7lVar, owtVar);
            mx8 mx8Var = zfx.a;
            cm60.b(sw2Var, str, qw2Var, uq50.m(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), 2.0f, py8.d.d(wceVar), owtVar), null, false, wceVar, 384, 48);
            f(cn3.o0(2131230936, wceVar, 0), wceVar, 8);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new upy(uw2Var, i, b);
        }
    }

    public static final boolean a0(izp izpVar) {
        izpVar.getClass();
        if (!(izpVar instanceof gzp)) {
            return false;
        }
        p0q p0qVar = ((gzp) izpVar).f;
        if (!(p0qVar instanceof o0q)) {
            return false;
        }
        List list = ((o0q) p0qVar).a.b;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((h0q) it.next()).d != null) {
                return true;
            }
        }
        return false;
    }

    public static final void b(int i, rk5 rk5Var, Function0 function0, Function0 function1, boolean z) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1613615879);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            c5q.g(phw.e(l7l.b, 1.0f), new j42(y29.C, true, new e42(jy9.q, b)), new j42(y29.D, true, new b31((byte) 25)), null, 0, 0, szr.K(732053378, wceVar, new ml((trw) wceVar.n(lm5.q), function0, function1, z)), wceVar, 1572870, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rz5(z, function0, function1, i, (byte) 2);
        }
    }

    public static final Object b0(Context context, String str) {
        Object fctVar;
        context.getClass();
        try {
            ect ectVar = gct.c;
            fctVar = context.getSystemService(str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            return null;
        }
        return fctVar;
    }

    public static final void c(wbv wbvVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        o7l o7lVarM;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-447793437);
        int i2 = i | (wceVar.f(wbvVar.ordinal()) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(l7lVar, 40.0f);
            if (z) {
                wceVar.F0(-45588326);
                mx8 mx8Var = zfx.a;
                o7lVarM = uq50.m(l7lVar, 2.0f, cz8.d.d(wceVar), pwt.a);
                wceVar.w(false);
            } else {
                wceVar.F0(-45330065);
                wceVar.w(false);
                o7lVarM = l7lVar;
            }
            rj3.a(androidx.compose.foundation.b.c(yg8.n(hzg.i(ut3.F0(o7lVarN.d(o7lVarM), 4.0f), pwt.a), ((tfx) x9j.e0(wbvVar)).a(wceVar, 0).a, bb20.k), false, null, null, function0, 15), wceVar, 0);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbv((Object) wbvVar, z, (Object) function0, (Object) o7lVar2, i, (byte) 0);
        }
    }

    public static final x6d c0(mg00 mg00Var, boolean z, mf00 mf00Var) {
        return new x6d(mg00Var.a(), mg00Var.b(), s7g.CENTER, Boolean.TRUE, mf00Var != null ? mf00Var.c : mf00.e.c, z ? f9g.BOTH : f9g.NONE, 384);
    }

    public static final void d(tfg tfgVar, wbv wbvVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1323812158);
        int i2 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.f(wbvVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-1139524129);
            for (wbv wbvVar2 : tfgVar.b) {
                boolean z = wbvVar2 == wbvVar;
                boolean zF = ((i3 & 896) == 256) | wceVar.f(wbvVar2.ordinal());
                Object objO0 = wceVar.o0();
                if (zF || objO0 == qk5.a) {
                    objO0 = new ngr(function1, wbvVar2, (byte) 27);
                    wceVar.R0(objO0);
                }
                c(wbvVar2, z, (Function0) objO0, null, wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) tfgVar, (Object) wbvVar, (Object) function1, (Object) o7lVar2, i, (byte) 6);
        }
    }

    public static void d0(y830 y830Var, php phpVar) throws Throwable {
        y830Var.getClass();
        oh9 oh9Var = new oh9(ParkImagePreCacheWorker.class);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        l0n l0nVar = l0n.UNMETERED;
        l0nVar.getClass();
        ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
        HashMap map = new HashMap();
        long j = phpVar.a;
        map.put("Keys.ParkImagePreCacheWorker.AreaId", Long.valueOf(j));
        map.put("Keys.ParkImagePreCacheWorker.ParkName", phpVar.b);
        map.put("Keys.ParkImagePreCacheWorker.EstimatedDownloadSize", Double.valueOf(phpVar.c.a));
        map.put("Keys.ParkImagePreCacheWorker.NumberOfTrails", Long.valueOf(phpVar.d));
        map.put("WORKER_CLASS_KEY", "ParkImagePreCacheWorker");
        z58 z58Var = new z58(map);
        z58.e(z58Var);
        ((t930) oh9Var.b).e = z58Var;
        oh9Var.i(new UUID(3L, j));
        String strI = d6e.i(j, "park_id:");
        Set set = (Set) oh9Var.d;
        set.add(strI);
        set.add("ParkImagePreCacheWorker");
        y830Var.c(new UUID(3L, j).toString(), v1b.REPLACE, oh9Var.b());
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01d6  */
    public static final void e(ovs ovsVar, rkx rkxVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        Object f32Var;
        pk5 pk5Var;
        boolean zH;
        Object objO0;
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(741672874);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(ovsVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(rkxVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO1 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO1 == pk5Var2) {
                objO1 = b.d(rkxVar.h, vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var2) {
                objO2 = b.d(rkxVar.b, vlfVar);
                wceVar.R0(objO2);
            }
            uhl uhlVar2 = (uhl) objO2;
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objO3 = wceVar.o0();
            if (z || objO3 == pk5Var2) {
                f32Var = new f32(function1, ovsVar, uhlVar2, uhlVar, (byte) 28);
                wceVar.R0(f32Var);
            } else {
                f32Var = objO3;
            }
            Function0 function0 = (Function0) f32Var;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf.u.I(new apy("Current sub:"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar = wceVar;
            uvh uvhVar = new uvh(1.0f, true);
            idu iduVarA2 = hdu.a(al6.g, jy9.l, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            wra entries = smx.getEntries();
            smx smxVar = (smx) uhlVar.getValue();
            boolean zH2 = wceVar.h(function0);
            Object objO4 = wceVar.o0();
            if (zH2) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO4 == pk5Var) {
                }
                syi.k(entries, smxVar, (Function1) objO4, null, null, cm60.f, wceVar, 196608, 24);
                nnx.Companion.getClass();
                List listA = knx.a();
                nnx nnxVar = (nnx) uhlVar2.getValue();
                zH = wceVar.h(function0);
                objO0 = wceVar.o0();
                if (zH || objO0 == pk5Var) {
                    objO0 = new cg1(function0, uhlVar2, (byte) 4);
                    wceVar.R0(objO0);
                }
                syi.k(listA, nnxVar, (Function1) objO0, null, null, cm60.g, wceVar, 196608, 24);
                wceVar.w(true);
                wceVar.w(true);
            }
            objO4 = new cg1(function0, uhlVar, (byte) 3);
            wceVar.R0(objO4);
            syi.k(entries, smxVar, (Function1) objO4, null, null, cm60.f, wceVar, 196608, 24);
            nnx.Companion.getClass();
            List listA2 = knx.a();
            nnx nnxVar2 = (nnx) uhlVar2.getValue();
            zH = wceVar.h(function0);
            objO0 = wceVar.o0();
            if (zH) {
                objO0 = new cg1(function0, uhlVar2, (byte) 4);
                wceVar.R0(objO0);
            } else {
                objO0 = new cg1(function0, uhlVar2, (byte) 4);
                wceVar.R0(objO0);
            }
            syi.k(listA2, nnxVar2, (Function1) objO0, null, null, cm60.g, wceVar, 196608, 24);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((byte) 27, i, (Object) ovsVar, (Object) rkxVar, function1);
        }
    }

    public static MapShareFragment e0(long j, long j2) {
        MapShareFragment mapShareFragment = new MapShareFragment();
        mapShareFragment.setArguments(ut3.X(new Pair("MAP_REMOTE_ID", Long.valueOf(j)), new Pair("PHOTO_LOCAL_ID", Long.valueOf(j2))));
        return mapShareFragment;
    }

    public static final void f(b2p b2pVar, rk5 rk5Var, int i) {
        b2p b2pVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(795516490);
        int i2 = (wceVar.j(b2pVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            yh6 yh6Var = ofj.g;
            o7l o7lVarN = phw.n(l7l.b, 36.0f);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            mx8 mx8Var = zfx.a;
            b2pVar2 = b2pVar;
            oo3.h(b2pVar2, null, ga20.m(uq50.m(o7lVarI, 2.0f, py8.d.d(wceVar), owtVar), -1.0f), null, yh6Var, 0.0f, null, wceVar, 24632 | (i2 & 14), SyslogConstants.LOG_AUDIT);
        } else {
            b2pVar2 = b2pVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(b2pVar2, i, (byte) 20);
        }
    }

    public static r0u f0(List list) {
        Long lValueOf;
        Object objPrevious;
        list.getClass();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((r0u) it.next()).a);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((r0u) it.next()).a);
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        long jMin = Math.min(0L, lValueOf != null ? lValueOf.longValue() : 0L) - 1;
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((r0u) objPrevious).f);
        r0u r0uVar = (r0u) objPrevious;
        wbv wbvVar = r0uVar != null ? r0uVar.e : null;
        vbv vbvVar = wbv.Companion;
        int size = list.size();
        vbvVar.getClass();
        return new r0u(jMin, null, null, y9a.b, vbv.a(size, wbvVar), false, false, 480);
    }

    public static final void g(uw2 uw2Var, rk5 rk5Var, int i) {
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(406000285);
        int i2 = (wceVar.h(uw2Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ia3 ia3Var = jy9.p;
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.n);
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(yg8.n(l7lVar, jD, owtVarB), y29.G, 32.0f);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            a(uw2Var, wceVar, i2 & 14);
            e78.d(wceVar, phw.n(l7lVar, y29.E));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.review_thanks_for_sharing_title), null, new uhy(3), l29.d, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.n(l7lVar, y29.C));
            vlfVar.I(new bpy(R.string.review_thanks_for_sharing_subtitle), null, new uhy(3), o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 994);
            b = 1;
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new upy(uw2Var, i, b);
        }
    }

    public static s0f g0(ConfirmationDialogFragment confirmationDialogFragment) {
        return new s0f(confirmationDialogFragment);
    }

    public static final void h(acv acvVar, Function1 function1, Function1 function2, Function1 function3, Function0 function0, Function0 function4, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1190974802);
        byte b = 4;
        int i2 = i | (wceVar.h(acvVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function3) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new vmd();
                wceVar.R0(objO0);
            }
            vmd vmdVar = (vmd) objO0;
            Unit unit = Unit.a;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new j32(vmdVar, null, b);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVar, f, 0.0f, 2);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            k(function4, wceVar, (i2 >> 15) & 14);
            zfx.b.getClass();
            float f2 = y29.E;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf vlfVar = vlf.v;
            bpy bpyVar = new bpy(R.string.custom_route_segment_title_label);
            String str = acvVar.b;
            bpy bpyVar2 = new bpy(R.string.custom_route_segment_title_hint);
            tiy tiyVar = tiy.Size200;
            vlfVar.M(p45.H(l7lVar, vmdVar), str, bpyVar, null, bpyVar2, tiyVar, false, null, new fih(0, 1, 6, 115), null, null, function1, null, null, wceVar, 196608, i2 & SyslogConstants.LOG_ALERT, 14024);
            int i3 = i2 >> 6;
            vlfVar.L(null, jwo.g(l7lVar, f, wceVar, R.string.custom_route_segment_description_label), acvVar.d, new bpy(R.string.custom_route_segment_description_hint), new fih(0, 1, 7, 115), null, 0, tiyVar, false, function2, null, null, wceVar, 100663296, i3 & 14, 6857);
            e78.d(wceVar, phw.g(l7lVar, f));
            vlf.u.I(new bpy(R.string.custom_route_segment_color_label), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            d(acvVar.f, acvVar.e, function3, null, wceVar, (i2 >> 3) & 896);
            e78.d(wceVar, phw.g(l7lVar, y29.H));
            b((i3 & 896) | ((i2 >> 12) & SyslogConstants.LOG_ALERT), wceVar, function4, function0, acvVar.g);
            jwo.t(l7lVar, y29.D, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) acvVar, (Object) function1, (Object) function2, (Object) function3, (Object) function0, (b4e) function4, (Object) o7lVar, i, (byte) 20);
        }
    }

    public static final rkx h0(boolean z, nnx nnxVar, smx smxVar) {
        y20 y20Var;
        if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
            y20Var = z ? z20.e : z20.d;
        } else {
            if (!Intrinsics.f(nnxVar, mnx.INSTANCE)) {
                k530.a();
                return null;
            }
            y20Var = z ? z20.c : z20.a;
        }
        return i0(y20Var, smxVar, null, 4);
    }

    public static final void i(vie vieVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1849272571);
        int i2 = i & 1;
        byte b = 1;
        if (!wceVar.t0(i2, i2 != 0)) {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g7f(vieVar, i, b);
        }
    }

    public static rkx i0(y20 y20Var, smx smxVar, kkx kkxVar, int i) {
        n20 n20Var;
        smx smxVar2 = (i & 2) != 0 ? smx.Android : smxVar;
        qkx qkxVar = (i & 4) != 0 ? okx.INSTANCE : kkxVar;
        y20Var.getClass();
        smxVar2.getClass();
        qkxVar.getClass();
        double d = y20Var.b().b.b / 1000000.0d;
        e20 e20Var = y20Var instanceof e20 ? (e20) y20Var : null;
        Double dValueOf = (e20Var == null || (n20Var = e20Var.c) == null) ? null : Double.valueOf(n20Var.b / 1000000.0d);
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
        ZonedDateTime zonedDateTimePlusMonths = zonedDateTimeNow.plusMonths(6L);
        zonedDateTimePlusMonths.getClass();
        y20.Companion.getClass();
        nnx nnxVarC = b20.c(y20Var.a());
        hkx hkxVar = new hkx(d, y20Var.b().b.d, d, y20Var.b().b.a, dValueOf, 16);
        String strA = smxVar2 == smx.Android ? y20Var.a() : null;
        ZonedDateTime zonedDateTimeMinusMonths = zonedDateTimeNow.minusMonths(6L);
        zonedDateTimeMinusMonths.getClass();
        return new rkx(zonedDateTimePlusMonths, nnxVarC, qkxVar, hkxVar, strA, (String) null, smxVar2, zonedDateTimeMinusMonths, (dkx) null, 608);
    }

    public static final void j(vie vieVar, vie vieVar2, boolean z, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(639101162);
        int i2 = i & 1;
        if (!wceVar.t0(i2, i2 != 0)) {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) vieVar, (Object) vieVar2, z, i, (byte) 23);
        }
    }

    public static /* synthetic */ rkx j0(boolean z) {
        return h0(z, mnx.INSTANCE, smx.Android);
    }

    public static final void k(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        byte b;
        Function0 function1 = function0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1206249980);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function1) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            trw trwVar = (trw) wceVar.n(lm5.q);
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            b = 14;
            vlf.u.y(new bpy(R.string.custom_route_edit_segment), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            String strD0 = uq50.d0(wceVar, R.string.close_button_content_description);
            String strD1 = uq50.d0(wceVar, R.string.close_button_content_description);
            a8g a8gVar = a8g.SMALL;
            boolean zH = wceVar.h(trwVar) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                function1 = function0;
                objO0 = new ybv(trwVar, function1, (byte) 2);
                wceVar.R0(objO0);
            } else {
                function1 = function0;
            }
            vlfVar.r(bx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) objO0, wceVar, 196608, 216);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            b = 14;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function1, i, b);
        }
    }

    public static final x8g k0(wiz wizVar) {
        switch (wgz.a[wizVar.ordinal()]) {
            case 1:
                mx8 mx8Var = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                return cx8.H;
            case 2:
                mx8 mx8Var3 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                return cx8.C;
            case 3:
                mx8 mx8Var5 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var6 = mx8.a;
                return cx8.k;
            case 4:
                mx8 mx8Var7 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var8 = mx8.a;
                return cx8.B;
            case 5:
                mx8 mx8Var9 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var10 = mx8.a;
                return cx8.m;
            case 6:
                mx8 mx8Var11 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var12 = mx8.a;
                return ax8.H;
            case 7:
                mx8 mx8Var13 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var14 = mx8.a;
                return cx8.f;
            case 8:
                mx8 mx8Var15 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var16 = mx8.a;
                return cx8.h;
            case 9:
                mx8 mx8Var17 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var18 = mx8.a;
                return cx8.n;
            case 10:
                mx8 mx8Var19 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var20 = mx8.a;
                return cx8.D;
            case 11:
                mx8 mx8Var21 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var22 = mx8.a;
                return cx8.A;
            case 12:
                mx8 mx8Var23 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var24 = mx8.a;
                return cx8.y;
            case 13:
                mx8 mx8Var25 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var26 = mx8.a;
                return cx8.o;
            case 14:
                mx8 mx8Var27 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var28 = mx8.a;
                return cx8.s;
            default:
                k530.a();
                return null;
        }
    }

    public static final void l(cpy cpyVar, rk5 rk5Var, int i) {
        int i2;
        byte b;
        wce wceVar;
        cpyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(174351905);
        if ((i & 6) == 0) {
            i2 = i | (wceVar2.h(cpyVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar2, 48);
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
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar = wceVar2;
            b = 1;
            vlf.u.y(cpyVar, new uvh(1.0f, true), null, null, riy.Size100, null, null, 2, 2, null, wceVar, (i2 & 14) | 113270784, 0, 620);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.r(bx8.z, null, null, m8g.Medium, wceVar, 3120, 20);
            wceVar.w(true);
        } else {
            b = 1;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iby(cpyVar, i, b);
        }
    }

    public static final r2r l0(nnx nnxVar) {
        if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
            return o2r.b(y2r.Companion, "com.alltrails.peak.int", "rei-member-discount-37");
        }
        if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
            return o2r.b(y2r.Companion, "com.alltrails.plus.int", "rei-member-discount-30");
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:39:0x015b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0165  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void m(cpy cpyVar, Function0 function0, gh5 gh5Var, Function2 function2, rk5 rk5Var, int i, int i2) {
        Function2 function3;
        boolean z;
        Function2 function4;
        f6s f6sVarE;
        Function2 function5;
        vuh vuhVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2119678276);
        int i3 = (wceVar.h(cpyVar) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                function3 = function2;
                i3 |= wceVar.j(function3) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i4 != 0) {
                    function5 = wq60.f;
                } else {
                    function5 = function3;
                }
                l7l l7lVar = l7l.b;
                o7l o7lVarH0 = ut3.H0(androidx.compose.foundation.b.c(phw.e(l7lVar, 1.0f), false, null, null, function0, 15), 0.0f, y29.D, 1);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarH0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                h7z.f(wceVar, o7lVarF, wa1Var4);
                gh5Var.invoke(wceVar, 6);
                o7l o7lVarJ0 = ut3.J0(new uvh(1.0f, true), y29.E, 0.0f, 0.0f, 0.0f, 14);
                int i5 = i3;
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
                function5.invoke(wceVar, Integer.valueOf((i5 >> 9) & 14));
                vlf.u.y(cpyVar, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, (i5 & 14) | 24576, 0, 1006);
                wceVar = wceVar;
                wceVar.w(true);
                ofj ofjVar = ofj.p;
                o7l o7lVarF0 = ut3.F0(l7lVar, y29.C);
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ofjVar.o(bx8.w, null, o7lVarF0, m8g.Small, null, wceVar, 3120, 16);
                wceVar.w(true);
                function4 = function5;
            } else {
                wceVar.w0();
                function4 = function3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gq5((Object) cpyVar, (Object) function0, (b4e) gh5Var, (Object) function4, i, i2, (byte) 4);
            }
        }
        i3 |= 3072;
        function3 = function2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i4 != 0) {
                function5 = wq60.f;
            } else {
                function5 = function3;
            }
            l7l l7lVar2 = l7l.b;
            o7l o7lVarH1 = ut3.H0(androidx.compose.foundation.b.c(phw.e(l7lVar2, 1.0f), false, null, null, function0, 15), 0.0f, y29.D, 1);
            idu iduVarA2 = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarH1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, iduVarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var8);
            gh5Var.invoke(wceVar, 6);
            o7l o7lVarJ1 = ut3.J0(new uvh(1.0f, true), y29.E, 0.0f, 0.0f, 0.0f, 14);
            int i6 = i3;
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarJ1);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            function5.invoke(wceVar, Integer.valueOf((i6 >> 9) & 14));
            vlf.u.y(cpyVar, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, (i6 & 14) | 24576, 0, 1006);
            wceVar = wceVar;
            wceVar.w(true);
            ofj ofjVar2 = ofj.p;
            o7l o7lVarF1 = ut3.F0(l7lVar2, y29.C);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar2.o(bx8.w, null, o7lVarF1, m8g.Small, null, wceVar, 3120, 16);
            wceVar.w(true);
            function4 = function5;
        } else {
            wceVar.w0();
            function4 = function3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((Object) cpyVar, (Object) function0, (b4e) gh5Var, (Object) function4, i, i2, (byte) 4);
        }
    }

    public static final zko m0(ejo ejoVar, Function1 function1, m8d m8dVar) {
        m8dVar.getClass();
        return new zko(ejoVar.d, ejoVar.e, ejoVar.b, ejoVar.c, ejoVar.f, ejoVar.g, null, null, function1, new w5l(m8dVar, (byte) 19));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final void n(vtk vtkVar, fgj fgjVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar;
        l7l l7lVar;
        ?? r9;
        wce wceVar2;
        onx onxVar = vtkVar.a;
        function1.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(1440595427);
        int i2 = (wceVar3.j(vtkVar) ? 4 : 2) | i | (wceVar3.h(fgjVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= wceVar3.j(function1) ? 256 : 128;
        }
        int i3 = i2;
        if (wceVar3.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zF = Intrinsics.f(onxVar, jnx.INSTANCE);
            nnx nnxVar = onxVar instanceof nnx ? (nnx) onxVar : null;
            if (nnxVar == null) {
                nnxVar = mnx.INSTANCE;
            }
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarE);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function0);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, ik5.g);
            h7z.f(wceVar3, q2qVarP, ik5.f);
            h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar3, ik5.k);
            h7z.f(wceVar3, o7lVarF, ik5.d);
            o(wceVar3, 0);
            apy apyVar = vtkVar.b;
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objO0 = wceVar3.o0();
            Object obj = qk5.a;
            if (z || objO0 == obj) {
                objO0 = new ksk(function1, (byte) 1);
                wceVar3.R0(objO0);
            }
            m(apyVar, (Function0) objO0, szr.K(-886240714, wceVar3, new pbf(nnxVar, (byte) 27)), szr.K(1277061495, wceVar3, new pbf(vtkVar, (byte) 28)), wceVar3, 3456, 0);
            if (zF) {
                wceVar3.F0(1496859349);
                wceVar3.w(false);
            } else {
                wceVar3.F0(1496351941);
                o(wceVar3, 0);
                bpy bpyVar = new bpy(R.string.profile_member_deals);
                boolean z2 = i4 == 256;
                Object objO1 = wceVar3.o0();
                if (z2 || objO1 == obj) {
                    objO1 = new ksk(function1, (byte) 2);
                    wceVar3.R0(objO1);
                }
                m(bpyVar, (Function0) objO1, wq60.d, null, wceVar3, 384, 8);
                wceVar3.w(false);
            }
            o(wceVar3, 0);
            bpy bpyVar2 = new bpy(R.string.observation_logbook_button_explore);
            boolean z3 = i4 == 256;
            Object objO2 = wceVar3.o0();
            byte b = 3;
            if (z3 || objO2 == obj) {
                objO2 = new ksk(function1, b);
                wceVar3.R0(objO2);
            }
            m(bpyVar2, (Function0) objO2, wq60.e, null, wceVar3, 384, 8);
            wceVar3.F0(-367338170);
            if (fgjVar.b.isEmpty()) {
                wce wceVar4 = wceVar3;
                l7lVar = l7lVar2;
                r9 = 0;
                wceVar4.F0(-815669026);
                wceVar4.w(false);
                wceVar2 = wceVar4;
            } else {
                wceVar3.F0(-815978468);
                wce wceVar5 = wceVar3;
                r9 = 0;
                egj.l(fgjVar.b, fgjVar.e, fgjVar.d, function1, wceVar5, (i3 << 3) & 7168);
                l7lVar = l7lVar2;
                jwo.t(l7lVar, y29.D, wceVar5, false);
                wceVar2 = wceVar5;
            }
            bpn bpnVar = fgjVar.c;
            if (bpnVar == null) {
                wceVar2.F0(-815638709);
                wceVar2.w(r9);
            } else {
                wceVar2.F0(-815638708);
                egj.m(bpnVar, wceVar2, r9);
                jwo.t(l7lVar, y29.D, wceVar2, r9);
            }
            wceVar2.w(r9);
            o(wceVar2, r9);
            wceVar2.w(true);
            wceVar = wceVar2;
        } else {
            wce wceVar6 = wceVar3;
            wceVar6.w0();
            wceVar = wceVar6;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gi7(vtkVar, fgjVar, function1, i, (byte) 3);
        }
    }

    public static final wrs n0(smx smxVar, nnx nnxVar) {
        int i = xss.b[smxVar.ordinal()];
        if (i == 1) {
            return new ors(l0(nnxVar));
        }
        if (i == 2) {
            return new srs(l0(nnxVar));
        }
        if (i == 3) {
            return new vrs(l0(nnxVar));
        }
        k530.a();
        return null;
    }

    public static final void o(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2097521630);
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarE = phw.e(phw.g(l7l.b, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            e78.d(wceVar, yg8.n(o7lVarE, hz8.d.d(wceVar), bb20.k));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 10);
        }
    }

    public static Object o0(Bundle bundle) {
        try {
            ect ectVar = gct.c;
            String string = bundle.getString("UiAlertParcel.Dialog.Args.Title");
            if (string == null) {
                throw new IllegalStateException("Dialog title required");
            }
            String string2 = bundle.getString("UiAlertParcel.Dialog.Args.Description");
            if (string2 == null) {
                throw new IllegalStateException("Dialog description required");
            }
            String string3 = bundle.getString("UiAlertParcel.Dialog.Args.CtaText");
            if (string3 == null) {
                throw new IllegalStateException("Dialog CTA text required");
            }
            if (bundle.containsKey("UiAlertParcel.Dialog.Args.ImageResId")) {
                return new z710(bundle.getInt("UiAlertParcel.Dialog.Args.ImageResId"), string, string2, string3, (UiAlert$Parameters) w7.l(bundle, "UiAlertParcel.Dialog.Args.Parameters", UiAlert$Parameters.class));
            }
            throw new IllegalStateException("Dialog image ID required");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final void p(Function1 function1, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(395973810);
        if (wceVar2.t0(i & 1, (i & 3) != 2)) {
            wceVar = wceVar2;
            vlf.v.M(null, null, null, null, new apy("Member ID"), null, false, null, null, null, null, function1, null, null, wceVar, 0, 48, 14319);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s5p(function1, i, (byte) 10);
        }
    }

    public static X509Certificate[][] p0(String str) {
        android.util.Pair pairQ0;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            if (randomAccessFile.length() < 22) {
                pairQ0 = null;
            } else {
                pairQ0 = waj.q0(randomAccessFile, 0);
                if (pairQ0 == null) {
                    pairQ0 = waj.q0(randomAccessFile, 65535);
                }
            }
            if (pairQ0 == null) {
                throw new zzanr("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
            }
            ByteBuffer byteBuffer = (ByteBuffer) pairQ0.first;
            long jLongValue = ((Long) pairQ0.second).longValue();
            long j = jLongValue - 20;
            if (j >= 0) {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new zzanr("ZIP64 APK not supported");
                }
            }
            waj.r0(byteBuffer);
            long j2 = ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
            if (j2 >= jLongValue) {
                throw new zzanr("ZIP Central Directory offset out of range: " + j2 + ". ZIP End of Central Directory offset: " + jLongValue);
            }
            waj.r0(byteBuffer);
            if ((((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L) + j2 != jLongValue) {
                throw new zzanr("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            if (j2 < 32) {
                throw new zzanr("APK too small for APK Signing Block. ZIP Central Directory offset: " + j2);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(j2 - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                throw new zzanr("No APK Signing Block before ZIP Central Directory");
            }
            long j3 = byteBufferAllocate.getLong(0);
            long j4 = j2;
            if (j3 < byteBufferAllocate.capacity() || j3 > 2147483639) {
                throw new zzanr("APK Signing Block size out of range: " + j3);
            }
            int i = (int) (8 + j3);
            long j5 = j4 - ((long) i);
            if (j5 < 0) {
                throw new zzanr("APK Signing Block offset out of range: " + j5);
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
            byteBufferAllocate2.order(byteOrder);
            randomAccessFile.seek(j5);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j6 = byteBufferAllocate2.getLong(0);
            if (j6 != j3) {
                throw new zzanr("APK Signing Block sizes in header and footer do not match: " + j6 + " vs " + j3);
            }
            android.util.Pair pairCreate = android.util.Pair.create(byteBufferAllocate2, Long.valueOf(j5));
            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
            long jLongValue2 = ((Long) pairCreate.second).longValue();
            if (byteBuffer2.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBuffer2.capacity() - 24;
            if (iCapacity < 8) {
                throw new IllegalArgumentException("end < start: " + iCapacity + " < 8");
            }
            int iCapacity2 = byteBuffer2.capacity();
            if (iCapacity > byteBuffer2.capacity()) {
                throw new IllegalArgumentException("end > capacity: " + iCapacity + " > " + iCapacity2);
            }
            int iLimit = byteBuffer2.limit();
            int iPosition = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(iCapacity);
                byteBuffer2.position(8);
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferSlice.order(byteBuffer2.order());
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                int i2 = 0;
                while (byteBufferSlice.hasRemaining()) {
                    i2++;
                    if (byteBufferSlice.remaining() < 8) {
                        throw new zzanr("Insufficient data to read size of APK Signing Block entry #" + i2);
                    }
                    long j7 = byteBufferSlice.getLong();
                    if (j7 < 4 || j7 > 2147483647L) {
                        throw new zzanr("APK Signing Block entry #" + i2 + " size out of range: " + j7);
                    }
                    int i3 = (int) j7;
                    int iPosition2 = byteBufferSlice.position() + i3;
                    if (i3 > byteBufferSlice.remaining()) {
                        throw new zzanr("APK Signing Block entry #" + i2 + " size out of range: " + i3 + ", available: " + byteBufferSlice.remaining());
                    }
                    if (byteBufferSlice.getInt() == 1896449818) {
                        X509Certificate[][] x509CertificateArrZ0 = z0(randomAccessFile.getChannel(), new yz30(t0(i3 - 4, byteBufferSlice), jLongValue2, j4, jLongValue, byteBuffer));
                        randomAccessFile.close();
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused) {
                        }
                        return x509CertificateArrZ0;
                    }
                    long j8 = jLongValue2;
                    long j9 = jLongValue;
                    long j10 = j4;
                    ByteBuffer byteBuffer3 = byteBuffer;
                    byteBufferSlice.position(iPosition2);
                    jLongValue = j9;
                    byteBuffer = byteBuffer3;
                    j4 = j10;
                    jLongValue2 = j8;
                }
                throw new zzanr("No APK Signature Scheme v2 block in APK Signing Block");
            } catch (Throwable th) {
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0325  */
    /* JADX WARN: Code duplicated, block: B:126:0x0327  */
    /* JADX WARN: Code duplicated, block: B:129:0x0333 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x0335  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(y05 y05Var, ovs ovsVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        byte b;
        Function0 function0;
        byte b2;
        byte b3;
        boolean z;
        Object objO0;
        vlf vlfVar = vlf.t;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-514541841);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(y05Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.f(ovsVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        byte b4 = 1;
        byte b5 = 0;
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            ovs.Companion.getClass();
            ovsVar.getClass();
            int i3 = mvs.a[ovsVar.ordinal()];
            byte b6 = 3;
            boolean z2 = i3 == 1 || i3 == 2 || i3 == 3;
            Object objO1 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO1 == pk5Var) {
                objO1 = b.d("", vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            Object objO2 = wceVar2.o0();
            byte b7 = 17;
            if (objO2 == pk5Var) {
                objO2 = new hip(uhlVar, b7);
                wceVar2.R0(objO2);
            }
            p((Function1) objO2, wceVar2, 6);
            switch (xss.a[ovsVar.ordinal()]) {
                case 1:
                    b = 1;
                    wceVar2.F0(22676735);
                    Object objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new kzr((byte) 14);
                        wceVar2.R0(objO3);
                    }
                    function0 = (Function0) objO3;
                    wceVar2.w(false);
                    Unit unit = Unit.a;
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarA = y05Var.a(l7l.b, jy9.p);
                    cpy apyVar = new apy("Save mocked state");
                    if ((i2 & 896) == 256) {
                        b3 = b;
                    } else {
                        b3 = 0;
                    }
                    z = (wceVar2.h(function0) ? 1 : 0) | b3;
                    objO0 = wceVar2.o0();
                    if (z == 0 || objO0 == pk5Var) {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    jy9Var.y(apyVar, null, (Function0) objO0, o7lVarA, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    break;
                case 2:
                    b = 1;
                    wceVar2.F0(22814871);
                    Object objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new vyp(uhlVar, (byte) 16);
                        wceVar2.R0(objO4);
                    }
                    function0 = (Function0) objO4;
                    wceVar2.w(false);
                    Unit unit2 = Unit.a;
                    jy9 jy9Var2 = jy9.r;
                    o7l o7lVarA2 = y05Var.a(l7l.b, jy9.p);
                    cpy apyVar2 = new apy("Save mocked state");
                    if ((i2 & 896) == 256) {
                        b3 = b;
                    } else {
                        b3 = 0;
                    }
                    z = (wceVar2.h(function0) ? 1 : 0) | b3;
                    objO0 = wceVar2.o0();
                    if (z == 0) {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    } else {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    jy9Var2.y(apyVar2, null, (Function0) objO0, o7lVarA2, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    break;
                case 3:
                    b = 1;
                    wceVar2.F0(22950837);
                    Object objO5 = wceVar2.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new vyp(uhlVar, (byte) 17);
                        wceVar2.R0(objO5);
                    }
                    function0 = (Function0) objO5;
                    wceVar2.w(false);
                    Unit unit3 = Unit.a;
                    jy9 jy9Var3 = jy9.r;
                    o7l o7lVarA3 = y05Var.a(l7l.b, jy9.p);
                    cpy apyVar3 = new apy("Save mocked state");
                    if ((i2 & 896) == 256) {
                        b3 = b;
                    } else {
                        b3 = 0;
                    }
                    z = (wceVar2.h(function0) ? 1 : 0) | b3;
                    objO0 = wceVar2.o0();
                    if (z == 0) {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    } else {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    jy9Var3.y(apyVar3, null, (Function0) objO0, o7lVarA3, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    break;
                case 4:
                    wceVar2.F0(23333191);
                    Object objO6 = wceVar2.o0();
                    if (objO6 == pk5Var) {
                        objO6 = b.d(j0(z2), vlfVar);
                        wceVar2.R0(objO6);
                    }
                    uhl uhlVar2 = (uhl) objO6;
                    Object objO7 = wceVar2.o0();
                    if (objO7 == pk5Var) {
                        b = 1;
                        objO7 = new b03(uhlVar, uhlVar2, b);
                        wceVar2.R0(objO7);
                    } else {
                        b = 1;
                    }
                    function0 = (Function0) objO7;
                    rkx rkxVar = (rkx) uhlVar2.getValue();
                    Object objO8 = wceVar2.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new hip(uhlVar2, HttpConstants.CR);
                        wceVar2.R0(objO8);
                    }
                    e(ovsVar, rkxVar, (Function1) objO8, wceVar2, 384 | ((i2 >> 3) & 14));
                    wceVar2.w(false);
                    Unit unit4 = Unit.a;
                    jy9 jy9Var4 = jy9.r;
                    o7l o7lVarA4 = y05Var.a(l7l.b, jy9.p);
                    cpy apyVar4 = new apy("Save mocked state");
                    if ((i2 & 896) == 256) {
                        b3 = b;
                    } else {
                        b3 = 0;
                    }
                    z = (wceVar2.h(function0) ? 1 : 0) | b3;
                    objO0 = wceVar2.o0();
                    if (z == 0) {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    } else {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    jy9Var4.y(apyVar4, null, (Function0) objO0, o7lVarA4, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    break;
                case 5:
                    wceVar2.F0(24003256);
                    Object objO9 = wceVar2.o0();
                    if (objO9 == pk5Var) {
                        objO9 = b.d(mnx.INSTANCE, vlfVar);
                        wceVar2.R0(objO9);
                    }
                    uhl uhlVar3 = (uhl) objO9;
                    Object objO10 = wceVar2.o0();
                    if (objO10 == pk5Var) {
                        objO10 = b.d(j0(z2), vlfVar);
                        wceVar2.R0(objO10);
                    }
                    uhl uhlVar4 = (uhl) objO10;
                    Object objO11 = wceVar2.o0();
                    if (objO11 == pk5Var) {
                        objO11 = new vss(uhlVar, uhlVar4, uhlVar3, b5);
                        wceVar2.R0(objO11);
                    }
                    function0 = (Function0) objO11;
                    rkx rkxVar2 = (rkx) uhlVar4.getValue();
                    Object objO12 = wceVar2.o0();
                    if (objO12 == pk5Var) {
                        b2 = 14;
                        objO12 = new hip(uhlVar4, b2);
                        wceVar2.R0(objO12);
                    } else {
                        b2 = 14;
                    }
                    e(ovsVar, rkxVar2, (Function1) objO12, wceVar2, ((i2 >> 3) & b2) | 384);
                    apy apyVar5 = new apy("Pending REI discount");
                    nnx nnxVar = (nnx) uhlVar3.getValue();
                    Object objO13 = wceVar2.o0();
                    if (objO13 == pk5Var) {
                        objO13 = new hip(uhlVar3, (byte) 15);
                        wceVar2.R0(objO13);
                    }
                    z(apyVar5, nnxVar, (Function1) objO13, wceVar2, 384);
                    wceVar2.w(false);
                    Unit unit5 = Unit.a;
                    b = 1;
                    jy9 jy9Var5 = jy9.r;
                    o7l o7lVarA5 = y05Var.a(l7l.b, jy9.p);
                    cpy apyVar6 = new apy("Save mocked state");
                    if ((i2 & 896) == 256) {
                        b3 = b;
                    } else {
                        b3 = 0;
                    }
                    z = (wceVar2.h(function0) ? 1 : 0) | b3;
                    objO0 = wceVar2.o0();
                    if (z == 0) {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    } else {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    jy9Var5.y(apyVar6, null, (Function0) objO0, o7lVarA5, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    break;
                case 6:
                    wceVar2.F0(25251843);
                    Object objO14 = wceVar2.o0();
                    if (objO14 == pk5Var) {
                        objO14 = b.d(j0(z2), vlfVar);
                        wceVar2.R0(objO14);
                    }
                    uhl uhlVar5 = (uhl) objO14;
                    Object objO15 = wceVar2.o0();
                    if (objO15 == pk5Var) {
                        objO15 = new b03(uhlVar, uhlVar5, (byte) 2);
                        wceVar2.R0(objO15);
                    }
                    function0 = (Function0) objO15;
                    rkx rkxVar3 = (rkx) uhlVar5.getValue();
                    Object objO16 = wceVar2.o0();
                    if (objO16 == pk5Var) {
                        objO16 = new hip(uhlVar5, (byte) 18);
                        wceVar2.R0(objO16);
                    }
                    e(ovsVar, rkxVar3, (Function1) objO16, wceVar2, 384 | ((i2 >> 3) & 14));
                    wceVar2.w(false);
                    Unit unit6 = Unit.a;
                    b = 1;
                    jy9 jy9Var6 = jy9.r;
                    o7l o7lVarA6 = y05Var.a(l7l.b, jy9.p);
                    cpy apyVar7 = new apy("Save mocked state");
                    if ((i2 & 896) == 256) {
                        b3 = b;
                    } else {
                        b3 = 0;
                    }
                    z = (wceVar2.h(function0) ? 1 : 0) | b3;
                    objO0 = wceVar2.o0();
                    if (z == 0) {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    } else {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    jy9Var6.y(apyVar7, null, (Function0) objO0, o7lVarA6, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    break;
                case 7:
                    wceVar2.F0(26149572);
                    Object objO17 = wceVar2.o0();
                    if (objO17 == pk5Var) {
                        objO17 = b.d(j0(z2), vlfVar);
                        wceVar2.R0(objO17);
                    }
                    uhl uhlVar6 = (uhl) objO17;
                    Object objO18 = wceVar2.o0();
                    if (objO18 == pk5Var) {
                        objO18 = new b03(uhlVar, uhlVar6, b6);
                        wceVar2.R0(objO18);
                    }
                    function0 = (Function0) objO18;
                    rkx rkxVar4 = (rkx) uhlVar6.getValue();
                    Object objO19 = wceVar2.o0();
                    if (objO19 == pk5Var) {
                        objO19 = new hip(uhlVar6, (byte) 19);
                        wceVar2.R0(objO19);
                    }
                    e(ovsVar, rkxVar4, (Function1) objO19, wceVar2, 384 | ((i2 >> 3) & 14));
                    wceVar2.w(false);
                    Unit unit7 = Unit.a;
                    b = 1;
                    jy9 jy9Var7 = jy9.r;
                    o7l o7lVarA7 = y05Var.a(l7l.b, jy9.p);
                    cpy apyVar8 = new apy("Save mocked state");
                    if ((i2 & 896) == 256) {
                        b3 = b;
                    } else {
                        b3 = 0;
                    }
                    z = (wceVar2.h(function0) ? 1 : 0) | b3;
                    objO0 = wceVar2.o0();
                    if (z == 0) {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    } else {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    jy9Var7.y(apyVar8, null, (Function0) objO0, o7lVarA7, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    break;
                case 8:
                    wceVar2.F0(27066490);
                    Object objO20 = wceVar2.o0();
                    if (objO20 == pk5Var) {
                        objO20 = b.d(mnx.INSTANCE, vlfVar);
                        wceVar2.R0(objO20);
                    }
                    uhl uhlVar7 = (uhl) objO20;
                    Object objO21 = wceVar2.o0();
                    if (objO21 == pk5Var) {
                        objO21 = b.d(j0(z2), vlfVar);
                        wceVar2.R0(objO21);
                    }
                    uhl uhlVar8 = (uhl) objO21;
                    Object objO22 = wceVar2.o0();
                    if (objO22 == pk5Var) {
                        objO22 = new vss(uhlVar, uhlVar8, uhlVar7, b4);
                        wceVar2.R0(objO22);
                    }
                    function0 = (Function0) objO22;
                    rkx rkxVar5 = (rkx) uhlVar8.getValue();
                    Object objO23 = wceVar2.o0();
                    if (objO23 == pk5Var) {
                        objO23 = new hip(uhlVar8, (byte) 20);
                        wceVar2.R0(objO23);
                    }
                    e(ovsVar, rkxVar5, (Function1) objO23, wceVar2, ((i2 >> 3) & 14) | 384);
                    apy apyVar9 = new apy("Pending REI discount");
                    nnx nnxVar2 = (nnx) uhlVar7.getValue();
                    Object objO24 = wceVar2.o0();
                    if (objO24 == pk5Var) {
                        objO24 = new hip(uhlVar7, (byte) 12);
                        wceVar2.R0(objO24);
                    }
                    z(apyVar9, nnxVar2, (Function1) objO24, wceVar2, 384);
                    wceVar2.w(false);
                    Unit unit8 = Unit.a;
                    b = 1;
                    jy9 jy9Var8 = jy9.r;
                    o7l o7lVarA8 = y05Var.a(l7l.b, jy9.p);
                    cpy apyVar10 = new apy("Save mocked state");
                    if ((i2 & 896) == 256) {
                        b3 = b;
                    } else {
                        b3 = 0;
                    }
                    z = (wceVar2.h(function0) ? 1 : 0) | b3;
                    objO0 = wceVar2.o0();
                    if (z == 0) {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    } else {
                        objO0 = new p07(function1, function0, (byte) 6);
                        wceVar2.R0(objO0);
                    }
                    wceVar = wceVar2;
                    jy9Var8.y(apyVar10, null, (Function0) objO0, o7lVarA8, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                    break;
                default:
                    throw yjx.p(wceVar2, -553454160, false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((byte) 26, i, (Object) y05Var, (Object) ovsVar, function1);
        }
    }

    public static int q0(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        k530.l(fbu.f(i, "Unknown content digest algorthm: "));
        return 0;
    }

    public static final void r(qlm qlmVar, rk5 rk5Var, int i) {
        qlmVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(842102680);
        int i2 = (wceVar.h(qlmVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            boolean zB = qlmVar.b(xkm.PlannedRoute);
            vie vieVar = qlmVar.g;
            ykm ykmVar = qlmVar.a;
            if (zB) {
                wceVar.F0(861511326);
                u(ykmVar.a, wceVar, 0);
            } else {
                wceVar.F0(937085772);
            }
            wceVar.w(false);
            if (qlmVar.b(xkm.RecordedTrack)) {
                wceVar.F0(861513855);
                y(ykmVar.b, wceVar, 0);
            } else {
                wceVar.F0(937165132);
            }
            wceVar.w(false);
            if (qlmVar.b(xkm.Endpoints)) {
                wceVar.F0(937203386);
                j(ykmVar.d, ykmVar.e, qlmVar.c, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(937312940);
                wceVar.w(false);
            }
            if (qlmVar.b(xkm.Photos)) {
                wceVar.F0(861520990);
                t(ykmVar.f, qlmVar.d, wceVar, 0);
            } else {
                wceVar.F0(937416108);
            }
            wceVar.w(false);
            if (qlmVar.b(xkm.TrailingLine)) {
                wceVar.F0(861524496);
                K((vie) CollectionsKt.d0(ykmVar.b), qlmVar.e, wceVar, 0);
            } else {
                wceVar.F0(937511340);
            }
            wceVar.w(false);
            if (qlmVar.b(xkm.ElevationScrubMarker)) {
                wceVar.F0(861527820);
                i(vieVar, wceVar, 0);
            } else {
                wceVar.F0(937610540);
            }
            wceVar.w(false);
            if (qlmVar.b(xkm.OverlayScrubPin)) {
                wceVar.F0(861530855);
                s(vieVar, wceVar, 0);
            } else {
                wceVar.F0(937699820);
            }
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(qlmVar, i, (byte) 7);
        }
    }

    public static int r0(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        switch (i) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                k530.l("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
                return 0;
        }
    }

    public static final void s(vie vieVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(365231753);
        int i2 = i & 1;
        if (!wceVar.t0(i2, i2 != 0)) {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g7f(vieVar, i, (byte) 2);
        }
    }

    public static String s0(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        k530.l(fbu.f(i, "Unknown content digest algorthm: "));
        return null;
    }

    public static final void t(tfg tfgVar, Integer num, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1145561718);
        int i2 = i & 1;
        if (!wceVar.t0(i2, i2 != 0)) {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(tfgVar, num, i, (byte) 7);
        }
    }

    public static ByteBuffer t0(int i, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (i2 < iPosition || i2 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static final void u(tfg tfgVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-627804533);
        int i2 = i & 1;
        if (!wceVar.t0(i2, i2 != 0)) {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, (byte) 9);
        }
    }

    public static ByteBuffer u0(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            k530.n(fbu.f(byteBuffer.remaining(), "Remaining buffer too short to contain length of length-prefixed field. Remaining: "));
            return null;
        }
        int i = byteBuffer.getInt();
        if (i < 0) {
            k530.l("Negative length");
            return null;
        }
        if (i <= byteBuffer.remaining()) {
            return t0(i, byteBuffer);
        }
        k530.n(d6e.l("Length-prefixed field longer than remaining buffer. Field length: ", i, byteBuffer.remaining(), ", remaining: "));
        return null;
    }

    public static final void v(zhq zhqVar, o7l o7lVar, rk5 rk5Var, int i) {
        zhq zhqVar2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(12998269);
        int i2 = (wceVar.j(zhqVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.F0(684642547);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new hip(uhlVar, (byte) 3);
                wceVar.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = isg.y(h.b, wceVar);
                wceVar.R0(objO2);
            }
            to6 to6Var = (to6) objO2;
            boolean zJ = wceVar.j(to6Var);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new agm((Object) to6Var, (Object) uhlVar, (byte) 26);
                wceVar.R0(objO3);
            }
            Function1 function2 = (Function1) objO3;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = xiq.b;
                wceVar.R0(objO4);
            }
            Function2 function3 = (Function2) ((dfh) objO4);
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = yiq.b;
                wceVar.R0(objO5);
            }
            zhqVar2 = zhqVar;
            o7lVar2 = o7lVar;
            w(zhqVar2, o7lVar2, function1, function3, (Function2) ((dfh) objO5), function2, wceVar, (i2 & 14) | 28032 | (i2 & SyslogConstants.LOG_ALERT), 0);
            wceVar.w(false);
        } else {
            zhqVar2 = zhqVar;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(zhqVar2, o7lVar2, i, (byte) 14);
        }
    }

    public static void v0(int i, byte[] bArr) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) (i >> 24);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0190  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126  */
    /* JADX WARN: Code duplicated, block: B:84:0x0132  */
    /* JADX WARN: Code duplicated, block: B:86:0x0141  */
    /* JADX WARN: Code duplicated, block: B:87:0x0144  */
    /* JADX WARN: Code duplicated, block: B:91:0x0153  */
    /* JADX WARN: Code duplicated, block: B:94:0x0173  */
    /* JADX WARN: Code duplicated, block: B:95:0x0176  */
    /* JADX WARN: Code duplicated, block: B:99:0x017f  */
    public static final void w(zhq zhqVar, o7l o7lVar, Function1 function1, Function2 function2, Function2 function3, Function1 function4, rk5 rk5Var, int i, int i2) {
        int i3;
        Function2 function5;
        Function1 function6;
        boolean z;
        Function1 function7;
        f6s f6sVarE;
        pk5 pk5Var;
        Function1 function8;
        Object objO0;
        uhl uhlVar;
        boolean z2;
        Object objO1;
        Object objO2;
        Object objO3;
        Function1 function9;
        View view;
        boolean z3;
        boolean zJ;
        Object objO4;
        boolean z4;
        boolean z5;
        Object objO5;
        View view2;
        boolean z6;
        Object objO6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(25948461);
        byte b = 4;
        if ((i & 6) == 0) {
            i3 = (wceVar.j(zhqVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function5 = function2;
            i3 |= wceVar.j(function5) ? 2048 : 1024;
        } else {
            function5 = function2;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(function3) ? 16384 : 8192;
        }
        int i4 = i2 & 32;
        if (i4 == 0) {
            if ((196608 & i) == 0) {
                function6 = function4;
                i3 |= wceVar.j(function6) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO6 = wceVar.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new v3q((byte) 11);
                        wceVar.R0(objO6);
                    }
                    function8 = (Function1) objO6;
                } else {
                    function8 = function6;
                }
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = b.d(null, vlf.t);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new dep(function1, b);
                    wceVar.R0(objO1);
                }
                Function1 function10 = (Function1) objO1;
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new v3q((byte) 12);
                    wceVar.R0(objO2);
                }
                Function1 function11 = (Function1) objO2;
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new hip(uhlVar, b);
                    wceVar.R0(objO3);
                }
                function9 = function8;
                szr.d(function10, o7lVar, function11, null, (Function1) objO3, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 24960, 8);
                view = (View) uhlVar.getValue();
                if (view == null) {
                    wceVar.F0(-63030198);
                    wceVar.w(false);
                    function9 = function9;
                } else {
                    wceVar.F0(-63030197);
                    boolean zJ2 = wceVar.j(zhqVar);
                    if ((458752 & i3) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zJ = z3 | zJ2 | wceVar.j(view);
                    objO4 = wceVar.o0();
                    if (zJ || objO4 == pk5Var) {
                        objO4 = new voi((Object) zhqVar, (Object) function9, (Object) view, (byte) 23);
                        wceVar.R0(objO4);
                    }
                    isg.e(view, zhqVar, (Function1) objO4, wceVar);
                    boolean zJ3 = wceVar.j(zhqVar) | wceVar.j(view);
                    if ((57344 & i3) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = zJ3 | z4 | ((i3 & 7168) == 2048);
                    objO5 = wceVar.o0();
                    if (!z5 || objO5 == pk5Var) {
                        view2 = view;
                        z6 = false;
                        djq djqVar = new djq((Object) zhqVar, (Object) view2, (Object) function5, (Object) function3, (Continuation) null, (byte) 0);
                        wceVar.R0(djqVar);
                        objO5 = djqVar;
                    } else {
                        view2 = view;
                        z6 = false;
                    }
                    isg.m(view2, zhqVar, (Function2) objO5, wceVar);
                    wceVar.w(z6);
                }
                function7 = function9;
            } else {
                wceVar.w0();
                function7 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(zhqVar, o7lVar, function1, function2, function3, function7, i, i2, (byte) 9);
            }
        }
        i3 |= 196608;
        function6 = function4;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            pk5Var = qk5.a;
            if (i4 != 0) {
                objO6 = wceVar.o0();
                if (objO6 == pk5Var) {
                    objO6 = new v3q((byte) 11);
                    wceVar.R0(objO6);
                }
                function8 = (Function1) objO6;
            } else {
                function8 = function6;
            }
            objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO1 = wceVar.o0();
            if (z2) {
                objO1 = new dep(function1, b);
                wceVar.R0(objO1);
            } else {
                objO1 = new dep(function1, b);
                wceVar.R0(objO1);
            }
            Function1 function12 = (Function1) objO1;
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new v3q((byte) 12);
                wceVar.R0(objO2);
            }
            Function1 function13 = (Function1) objO2;
            objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new hip(uhlVar, b);
                wceVar.R0(objO3);
            }
            function9 = function8;
            szr.d(function12, o7lVar, function13, null, (Function1) objO3, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 24960, 8);
            view = (View) uhlVar.getValue();
            if (view == null) {
                wceVar.F0(-63030198);
                wceVar.w(false);
                function9 = function9;
            } else {
                wceVar.F0(-63030197);
                boolean zJ4 = wceVar.j(zhqVar);
                if ((458752 & i3) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zJ = z3 | zJ4 | wceVar.j(view);
                objO4 = wceVar.o0();
                if (zJ) {
                    objO4 = new voi((Object) zhqVar, (Object) function9, (Object) view, (byte) 23);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new voi((Object) zhqVar, (Object) function9, (Object) view, (byte) 23);
                    wceVar.R0(objO4);
                }
                isg.e(view, zhqVar, (Function1) objO4, wceVar);
                boolean zJ5 = wceVar.j(zhqVar) | wceVar.j(view);
                if ((57344 & i3) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zJ5 | z4 | ((i3 & 7168) == 2048);
                objO5 = wceVar.o0();
                if (z5) {
                    view2 = view;
                    z6 = false;
                    djq djqVar2 = new djq((Object) zhqVar, (Object) view2, (Object) function5, (Object) function3, (Continuation) null, (byte) 0);
                    wceVar.R0(djqVar2);
                    objO5 = djqVar2;
                } else {
                    view2 = view;
                    z6 = false;
                    djq djqVar3 = new djq((Object) zhqVar, (Object) view2, (Object) function5, (Object) function3, (Continuation) null, (byte) 0);
                    wceVar.R0(djqVar3);
                    objO5 = djqVar3;
                }
                isg.m(view2, zhqVar, (Function2) objO5, wceVar);
                wceVar.w(z6);
            }
            function7 = function9;
        } else {
            wceVar.w0();
            function7 = function6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(zhqVar, o7lVar, function1, function2, function3, function7, i, i2, (byte) 9);
        }
    }

    public static byte[] w0(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i < 0) {
            k530.n("Negative length");
            return null;
        }
        if (i > byteBuffer.remaining()) {
            k530.n(d6e.l("Underflow while reading length-prefixed value. Length: ", i, byteBuffer.remaining(), ", available: "));
            return null;
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static final void x(long j, crn crnVar, yun yunVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1800035157);
        int i2 = i | (wceVar.g(j) ? 4 : 2) | (wceVar.f(crnVar.ordinal()) ? 32 : 16) | (wceVar.f(yunVar.ordinal()) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String string = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources().getString(R.string.observation_probability, Integer.valueOf((int) j));
            y8x.a.a(yjx.g(string, string), new q8x(crnVar.getColor(), yunVar.getColor()), null, null, m8x.Md, null, false, wceVar, 24576, 236);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new akn(j, crnVar, yunVar, i, (byte) 1);
        }
    }

    public static X509Certificate[] x0(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws IOException {
        String str;
        android.util.Pair pairCreate;
        ByteBuffer byteBufferU0 = u0(byteBuffer);
        ByteBuffer byteBufferU1 = u0(byteBuffer);
        byte[] bArrW0 = w0(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrW1 = null;
        byte[] bArrW2 = null;
        int i = -1;
        int i2 = 0;
        while (byteBufferU1.hasRemaining()) {
            i2++;
            try {
                ByteBuffer byteBufferU2 = u0(byteBufferU1);
                if (byteBufferU2.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i3 = byteBufferU2.getInt();
                arrayList.add(Integer.valueOf(i3));
                if (i3 != 513 && i3 != 514 && i3 != 769) {
                    switch (i3) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i != -1) {
                    int iR0 = r0(i3);
                    int iR1 = r0(i);
                    if (iR0 != 1 && iR1 == 1) {
                    }
                }
                bArrW2 = w0(byteBufferU2);
                i = i3;
            } catch (IOException e) {
                e = e;
                throw new SecurityException(fbu.f(i2, "Failed to parse signature record #"), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException(fbu.f(i2, "Failed to parse signature record #"), e);
            }
        }
        if (i == -1) {
            if (i2 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i == 513 || i == 514) {
            str = "EC";
        } else if (i != 769) {
            switch (i) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    k530.l("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
                    return null;
            }
        } else {
            str = "DSA";
        }
        if (i == 513) {
            pairCreate = android.util.Pair.create("SHA256withECDSA", null);
        } else if (i == 514) {
            pairCreate = android.util.Pair.create("SHA512withECDSA", null);
        } else if (i != 769) {
            switch (i) {
                case 257:
                    pairCreate = android.util.Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = android.util.Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = android.util.Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = android.util.Pair.create("SHA512withRSA", null);
                    break;
                default:
                    k530.l("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
                    return null;
            }
        } else {
            pairCreate = android.util.Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrW0));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferU0);
            if (!signature.verify(bArrW2)) {
                throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
            }
            byteBufferU0.clear();
            ByteBuffer byteBufferU3 = u0(byteBufferU0);
            ArrayList arrayList2 = new ArrayList();
            int i4 = 0;
            while (byteBufferU3.hasRemaining()) {
                i4++;
                try {
                    ByteBuffer byteBufferU4 = u0(byteBufferU3);
                    if (byteBufferU4.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i5 = byteBufferU4.getInt();
                    arrayList2.add(Integer.valueOf(i5));
                    if (i5 == i) {
                        bArrW1 = w0(byteBufferU4);
                    }
                } catch (IOException e3) {
                    e = e3;
                    throw new IOException(fbu.f(i4, "Failed to parse digest record #"), e);
                } catch (BufferUnderflowException e4) {
                    e = e4;
                    throw new IOException(fbu.f(i4, "Failed to parse digest record #"), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iR2 = r0(i);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iR2), bArrW1);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrW1)) {
                throw new SecurityException(s0(iR2).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferU5 = u0(byteBufferU0);
            ArrayList arrayList3 = new ArrayList();
            int i6 = 0;
            while (byteBufferU5.hasRemaining()) {
                i6++;
                byte[] bArrW3 = w0(byteBufferU5);
                try {
                    arrayList3.add(new zz30((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrW3)), bArrW3));
                } catch (CertificateException e5) {
                    throw new SecurityException(fbu.f(i6, "Failed to decode certificate #"), e5);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrW0, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException e6) {
            e = e6;
            throw new SecurityException(d6e.B("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeyException e7) {
            e = e7;
            throw new SecurityException(d6e.B("Failed to verify ", str2, " signature"), e);
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
            throw new SecurityException(d6e.B("Failed to verify ", str2, " signature"), e);
        } catch (SignatureException e9) {
            e = e9;
            throw new SecurityException(d6e.B("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeySpecException e10) {
            e = e10;
            throw new SecurityException(d6e.B("Failed to verify ", str2, " signature"), e);
        }
    }

    public static final void y(tfg tfgVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-84509819);
        int i2 = i & 1;
        if (!wceVar.t0(i2, i2 != 0)) {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, (byte) 8);
        }
    }

    public static byte[][] y0(int[] iArr, xz30[] xz30VarArr) throws DigestException {
        long j;
        int i;
        int length;
        char c;
        byte[][] bArr;
        String str;
        int i2 = 0;
        int i3 = 0;
        long jB = 0;
        while (true) {
            j = FileSize.MB_COEFFICIENT;
            if (i3 >= 3) {
                break;
            }
            jB += (xz30VarArr[i3].b() + 1048575) / FileSize.MB_COEFFICIENT;
            i3++;
        }
        if (jB >= 2097151) {
            throw new DigestException(d6e.i(jB, "Too many chunks: "));
        }
        byte[][] bArr2 = new byte[iArr.length][];
        int i4 = 0;
        while (true) {
            length = iArr.length;
            c = 5;
            if (i4 >= length) {
                break;
            }
            int i5 = (int) jB;
            byte[] bArr3 = new byte[(q0(iArr[i4]) * i5) + 5];
            bArr3[0] = 90;
            v0(i5, bArr3);
            bArr2[i4] = bArr3;
            i4++;
        }
        byte[] bArr4 = new byte[5];
        bArr4[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        int i6 = 0;
        while (true) {
            bArr = null;
            str = " digest not supported";
            if (i6 >= iArr.length) {
                break;
            }
            String strS0 = s0(iArr[i6]);
            try {
                messageDigestArr[i6] = MessageDigest.getInstance(strS0);
                i6++;
            } catch (NoSuchAlgorithmException e) {
                rbc.i(strS0.concat(" digest not supported"), e);
                return null;
            }
        }
        int i7 = 0;
        int i8 = 0;
        for (i = 3; i7 < i; i = 3) {
            xz30 xz30Var = xz30VarArr[i7];
            int i9 = i7;
            long jB2 = xz30Var.b();
            byte[][] bArr5 = bArr2;
            long j2 = 0;
            while (jB2 > 0) {
                byte[][] bArr6 = bArr;
                String str2 = str;
                int iMin = (int) Math.min(jB2, j);
                v0(iMin, bArr4);
                for (int i10 = 0; i10 < length; i10++) {
                    messageDigestArr[i10].update(bArr4);
                }
                try {
                    xz30Var.d(messageDigestArr, j2, iMin);
                    int i11 = 0;
                    while (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        byte[] bArr7 = bArr5[i11];
                        int iQ0 = q0(i12);
                        char c2 = c;
                        MessageDigest messageDigest = messageDigestArr[i11];
                        xz30 xz30Var2 = xz30Var;
                        int iDigest = messageDigest.digest(bArr7, (i8 * iQ0) + 5, iQ0);
                        if (iDigest != iQ0) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                        i11++;
                        c = c2;
                        xz30Var = xz30Var2;
                    }
                    long j3 = iMin;
                    j2 += j3;
                    jB2 -= j3;
                    i8++;
                    bArr = bArr6;
                    str = str2;
                    j = FileSize.MB_COEFFICIENT;
                } catch (IOException e2) {
                    throw new DigestException(d6e.l("Failed to digest chunk #", i8, i2, " of section #"), e2);
                }
            }
            i2++;
            i7 = i9 + 1;
            bArr2 = bArr5;
            j = FileSize.MB_COEFFICIENT;
        }
        byte[][] bArr8 = bArr2;
        byte[][] bArr9 = bArr;
        String str3 = str;
        byte[][] bArr10 = new byte[iArr.length][];
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            byte[] bArr11 = bArr8[i13];
            String strS1 = s0(i14);
            try {
                bArr10[i13] = MessageDigest.getInstance(strS1).digest(bArr11);
            } catch (NoSuchAlgorithmException e3) {
                rbc.i(strS1.concat(str3), e3);
                return bArr9;
            }
        }
        return bArr10;
    }

    public static final void z(apy apyVar, nnx nnxVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(886414077);
        int i2 = i | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(nnxVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.I(apyVar, null, null, null, null, 0, 0, null, null, null, wceVar, i2 & 14, 0, 1022);
            e78.d(wceVar, phw.r(l7lVar, y29.C));
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            nnx.Companion.getClass();
            syi.k(knx.a(), nnxVar, function1, o7lVarE, null, cm60.e, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 200064, 16);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) apyVar, (Object) nnxVar, (b4e) function1, i, (byte) 17);
        }
    }

    public static X509Certificate[][] z0(FileChannel fileChannel, yz30 yz30Var) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferU0 = u0((ByteBuffer) yz30Var.d);
                int i = 0;
                while (byteBufferU0.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(x0(u0(byteBufferU0), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException(d6e.h(i, "Failed to parse/verify signer #", " block"), e);
                    }
                }
                if (i <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                long j = yz30Var.a;
                long j2 = yz30Var.b;
                long j3 = yz30Var.c;
                ByteBuffer byteBuffer = (ByteBuffer) yz30Var.e;
                if (map.isEmpty()) {
                    throw new SecurityException("No digests provided");
                }
                yy3 yy3Var = new yy3(fileChannel, 0L, j);
                yy3 yy3Var2 = new yy3(fileChannel, j2, j3 - j2);
                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                waj.r0(byteBufferDuplicate);
                int iPosition = byteBufferDuplicate.position() + 16;
                if (j < 0 || j > 4294967295L) {
                    k530.l(d6e.i(j, "uint32 value of out range: "));
                    return null;
                }
                byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition, (int) j);
                w030 w030Var = new w030(byteBufferDuplicate);
                int size = map.size();
                int[] iArr = new int[size];
                Iterator it = map.keySet().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    iArr[i2] = ((Integer) it.next()).intValue();
                    i2++;
                }
                try {
                    byte[][] bArrY0 = y0(iArr, new xz30[]{yy3Var, yy3Var2, w030Var});
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = iArr[i3];
                        if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i4)), bArrY0[i3])) {
                            throw new SecurityException(s0(i4).concat(" digest of contents did not verify"));
                        }
                    }
                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                } catch (DigestException e2) {
                    throw new SecurityException("Failed to compute digest(s) of contents", e2);
                }
            } catch (IOException e3) {
                throw new SecurityException("Failed to read list of signers", e3);
            }
        } catch (CertificateException e4) {
            rbc.i("Failed to obtain X.509 CertificateFactory", e4);
            return null;
        }
    }
}
