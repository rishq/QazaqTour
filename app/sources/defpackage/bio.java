package defpackage;

import android.media.AudioAttributes;
import android.speech.tts.TextToSpeech;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.alltrails.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.alltrails.snackbar.SnackbarView;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bio extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bio(ei20 ei20Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.j = ei20Var;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new bio(obj2, continuation, (byte) 0);
            case 1:
                bio bioVar = new bio(obj2, continuation, (byte) 1);
                bioVar.i = ((Boolean) obj).booleanValue();
                return bioVar;
            case 2:
                return new bio(obj2, continuation, (byte) 2);
            case 3:
                return new bio(obj2, continuation, (byte) 3);
            case 4:
                return new bio(obj2, continuation, (byte) 4);
            case 5:
                return new bio(obj2, continuation, (byte) 5);
            case 6:
                return new bio(obj2, continuation, (byte) 6);
            case 7:
                return new bio((ei20) obj2, this.i, continuation);
            case 8:
                return new bio(obj2, continuation, (byte) 8);
            case 9:
                return new bio(obj2, continuation, (byte) 9);
            case 10:
                return new bio(obj2, continuation, (byte) 10);
            case 11:
                return new bio(obj2, continuation, (byte) 11);
            case 12:
                return new bio(obj2, continuation, (byte) 12);
            case 13:
                return new bio((t6r) obj2, continuation, HttpConstants.CR);
            case 14:
                return new bio(obj2, continuation, (byte) 14);
            case 15:
                return new bio(obj2, continuation, (byte) 15);
            case 16:
                return new bio(obj2, continuation, (byte) 16);
            case 17:
                return new bio(obj2, continuation, (byte) 17);
            case 18:
                return new bio(obj2, continuation, (byte) 18);
            case 19:
                return new bio(obj2, continuation, (byte) 19);
            case 20:
                return new bio(obj2, continuation, (byte) 20);
            case 21:
                return new bio(obj2, continuation, (byte) 21);
            case 22:
                bio bioVar2 = new bio(obj2, continuation, (byte) 22);
                bioVar2.i = ((Boolean) obj).booleanValue();
                return bioVar2;
            case 23:
                return new bio(obj2, continuation, (byte) 23);
            case 24:
                return new bio(obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new bio(obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                bio bioVar3 = new bio(obj2, continuation, (byte) 26);
                bioVar3.i = ((Boolean) obj).booleanValue();
                return bioVar3;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new bio(obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new bio(obj2, continuation, (byte) 28);
            default:
                return new bio(obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((bio) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((bio) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((bio) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return ((bio) create(bool3, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((bio) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM;
        Object objB;
        Object objB2;
        Object objM2;
        tfg tfgVarH;
        byte b = this.h;
        byte b2 = HttpConstants.CR;
        byte b3 = 15;
        byte b4 = 14;
        byte b5 = 10;
        byte b6 = 2;
        byte b7 = 1;
        boolean z = true;
        boolean z2 = true;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    cio cioVar = (cio) this.j;
                    ycd ycdVar = cioVar.e;
                    aio aioVar = new aio(cioVar);
                    this.i = true;
                    if (ycdVar.collect(aioVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                boolean z4 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lp3 lp3Var = (lp3) this.j;
                lp3Var.b = z4;
                lp3Var.p();
                return Unit.a;
            case 2:
                k6p k6pVar = (k6p) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    d1o d1oVar = new d1o(new vpn(new gv6(k6pVar.g.z(), (byte) 2), b6), k6pVar, (byte) 8);
                    pi9 pi9Var = pi9.a;
                    ycd ycdVarG = p45.G(d1oVar, yn8.b);
                    this.i = true;
                    if (uq50.q(ycdVarG, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                x8p x8pVar = (x8p) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    oh4 oh4VarA = ((zif) x8pVar.l).a(ffe.b);
                    w8p w8pVar = new w8p(x8pVar, z ? 1 : 0);
                    this.i = true;
                    if (oh4VarA.collect(w8pVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                ov9 ov9Var = (ov9) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                try {
                    if (!z7) {
                        hzg.W(obj);
                        yza yzaVar = (yza) ov9Var.c;
                        sxn sxnVar = new sxn(1, (qha) ov9Var.b, qha.class, "getParkStamps", "getParkStamps(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 20);
                        xko xkoVar = new xko(ov9Var, continuation, b3);
                        this.i = true;
                        Object objA = yzaVar.a(sxnVar, xkoVar, this);
                        ov9Var = objA;
                        if (objA == vo6Var5) {
                            return vo6Var5;
                        }
                    } else {
                        if (!z7) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        Object obj2 = ((gct) obj).b;
                        ov9Var = ov9Var;
                    }
                    break;
                } catch (IllegalStateException e) {
                    tfj.k(((ofy) ov9Var.g).a(), "ParkPassportRepositoryImpl", "error occurred while fetching network park stamps", e, null, null, 24);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    bqp bqpVar = (bqp) this.j;
                    this.i = true;
                    Object objCollect = ued.c(bqpVar.h, new k1g(continuation, (Object) bqpVar, (byte) 18)).collect(new vkm(bqpVar, b5), this);
                    if (objCollect != vo6Var6) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    dzp dzpVar = (dzp) this.j;
                    this.i = true;
                    if (dzpVar.J6(this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ei20) this.j).b(this.i);
                return Unit.a;
            case 8:
                skq skqVar = (skq) this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    xdd xddVarB = skqVar.f.b();
                    this.i = true;
                    objM = cn3.M(xddVarB, this);
                    if (objM == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM = obj;
                }
                hz0 hz0Var = skqVar.g;
                List list = (List) objM;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(wgj.K((ikq) it.next()));
                }
                hz0Var.b(new aar(arrayList));
                return Unit.a;
            case 9:
                PlusWelcomeFragment plusWelcomeFragment = (PlusWelcomeFragment) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    m4w m4wVar = ((hlq) plusWelcomeFragment.b.getValue()).m;
                    vkm vkmVar = new vkm(plusWelcomeFragment, (byte) 11);
                    this.i = true;
                    m4wVar.getClass();
                    if (m4w.m(m4wVar, vkmVar, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 10:
                boq boqVar = (boq) this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    sm3 sm3Var = boqVar.o;
                    unq unqVar = unq.a;
                    this.i = true;
                    if (sm3Var.send(unqVar, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                boqVar.l.a.b(new i6q(so0.PoiPage));
                return Unit.a;
            case 11:
                erq erqVar = (erq) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    els elsVarC = d6e.c(obj);
                    oh4 oh4VarC = ued.c(j740.v(((pom) erqVar.h).d), new k1g(continuation, (Object) erqVar, (byte) 20));
                    zjp zjpVar = new zjp(elsVarC, erqVar, (byte) 3);
                    this.i = true;
                    if (oh4VarC.collect(zjpVar, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = (PrivacyPreferenceChooserBottomSheetFragment) this.j;
                    us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
                    SnackbarView snackbarView = privacyPreferenceChooserBottomSheetFragment.c0().s;
                    snackbarView.getClass();
                    long j = cpw.a;
                    this.i = true;
                    if (cpw.a(snackbarView, j, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                t6r t6rVar = (t6r) this.j;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    a6r a6rVar = new a6r(t6rVar.b, t6rVar.c);
                    r6r r6rVar = t6rVar.a;
                    PrivacyPreferenceType privacyPreferenceType = r6rVar.d;
                    a aVar = r6rVar.b;
                    a aVar2 = r6rVar.c;
                    Long l = t6rVar.e;
                    this.i = true;
                    if (a6rVar.b(privacyPreferenceType, aVar, aVar2, l, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    de5 de5VarT = ((z6r) this.j).e.t(p2y.PrivacyPreferenceChanged);
                    this.i = true;
                    if (p45.m(de5VarT, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    m9r m9rVar = (m9r) this.j;
                    this.i = true;
                    Object objK0 = ln1.K0(pi9.b, new a10(z2 ? 1 : 0, m9rVar, continuation, b2), this);
                    Object obj3 = objK0;
                    if (objK0 != vo6Var16) {
                        obj3 = Unit.a;
                    }
                    if (obj3 == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    ProUpgradeActivity proUpgradeActivity = (ProUpgradeActivity) this.j;
                    jar jarVar = proUpgradeActivity.e;
                    if (jarVar == null) {
                        Intrinsics.l("processCooloff");
                        throw null;
                    }
                    UpsellTrigger upsellTrigger = (UpsellTrigger) proUpgradeActivity.h.getValue();
                    this.i = true;
                    mar marVar = (mar) jarVar;
                    if (upsellTrigger != null) {
                        if (upsellTrigger instanceof UpsellTrigger.Feature) {
                            objB = Unit.a;
                        } else if ((upsellTrigger instanceof UpsellTrigger.Generic) || (upsellTrigger instanceof UpsellTrigger.GenericWithParams)) {
                            objB = marVar.b(this);
                            if (objB != vo6Var17) {
                                objB = Unit.a;
                            }
                        } else if (upsellTrigger instanceof UpsellTrigger.Unknown) {
                            objB = marVar.b(this);
                            if (objB != vo6Var17) {
                                objB = Unit.a;
                            }
                        } else if (upsellTrigger instanceof UpsellTrigger.Behavioral) {
                            objB = marVar.a((UpsellTrigger.Behavioral) upsellTrigger, this);
                            if (objB != vo6Var17) {
                                objB = Unit.a;
                            }
                        } else if (upsellTrigger instanceof UpsellTrigger.BehavioralWithParams) {
                            objB = marVar.a(((UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap) ((UpsellTrigger.BehavioralWithParams) upsellTrigger)).c, this);
                            if (objB != vo6Var17) {
                                objB = Unit.a;
                            }
                        }
                        if (objB == vo6Var17) {
                            return vo6Var17;
                        }
                    }
                    k530.a();
                    return null;
                }
                if (!z18) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    mgq mgqVar = ((zrr) this.j).c;
                    this.i = true;
                    if (mgqVar.b(this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    fzr fzrVar = (fzr) this.j;
                    this.i = true;
                    Object objR = uq50.r(j740.v(new ycn(fzrVar.h, b2)), new a10(fzrVar, continuation, b4), this);
                    Object obj4 = objR;
                    if (objR != vo6Var19) {
                        obj4 = Unit.a;
                    }
                    if (obj4 == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                x3s x3sVar = (x3s) this.j;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    Long l2 = x3sVar.d;
                    if (l2 != null) {
                        xst xstVar = x3sVar.e;
                        long jLongValue = l2.longValue();
                        this.i = true;
                        objB2 = ((gtt) xstVar).b(jLongValue, ttt.AllTrailsSort.getRequestParam(), 1, 30, this);
                        if (objB2 == vo6Var20) {
                            return vo6Var20;
                        }
                    }
                    return Unit.a;
                }
                if (!z21) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objB2 = obj;
                pyi pyiVar = (pyi) objB2;
                ucr ucrVar = new ucr(x3sVar, (byte) 6);
                pyiVar.getClass();
                if (pyiVar instanceof oyi) {
                    ucrVar.invoke(((oyi) pyiVar).a);
                } else {
                    if (!(pyiVar instanceof lyi)) {
                        k530.a();
                        return null;
                    }
                    Unit unit = Unit.a;
                }
                return Unit.a;
            case 20:
                k5s k5sVar = (k5s) this.j;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    phm phmVar = k5sVar.a;
                    this.i = true;
                    objM2 = phmVar.M(this);
                    if (objM2 == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM2 = obj;
                }
                q5s q5sVar = (q5s) objM2;
                if (q5sVar instanceof p5s) {
                    List<g5s> list2 = ((p5s) q5sVar).a;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                    for (g5s g5sVar : list2) {
                        int i = k5s.e;
                        apy apyVar = new apy(g5sVar.a);
                        String str = g5sVar.b;
                        if (str == null) {
                            str = "";
                        }
                        arrayList2.add(new lli(apyVar, new apy(str), new apy(g5sVar.a), g5sVar.c, g5sVar.d, g5sVar.e));
                    }
                    tfgVarH = isg.c0(arrayList2);
                } else {
                    if (!Intrinsics.f(q5sVar, o5s.a)) {
                        k530.a();
                        return null;
                    }
                    tfgVarH = isg.H(new lli[0]);
                }
                k5sVar.c.m(null, new wz9(tfgVarH, tfgVarH.b.size() > 4, 4));
                return Unit.a;
            case 21:
                r7s r7sVar = (r7s) this.j;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    xdd xddVar = new xdd(p45.G(c0s.a(r7sVar.f.getVerifiedMapFlowable()), r7sVar.g), new e6m((Object) r7sVar, continuation, (byte) 16), (byte) 1);
                    gx1 gx1Var = new gx1(r7sVar, (byte) 5);
                    this.i = true;
                    if (xddVar.collect(gx1Var, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 22:
                boolean z24 = this.i;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v2y v2yVar = ((b9s) this.j).m;
                if (z24) {
                    final p4m p4mVar = (p4m) v2yVar.getValue();
                    if (p4mVar.e == null) {
                        p4mVar.e = new TextToSpeech(p4mVar.a, new TextToSpeech.OnInitListener() { // from class: n4m
                            @Override // android.speech.tts.TextToSpeech.OnInitListener
                            public final void onInit(int i2) {
                                Object fctVar;
                                p4m p4mVar2 = p4mVar;
                                if (i2 == 0) {
                                    TextToSpeech textToSpeech = p4mVar2.e;
                                    if (textToSpeech == null) {
                                        tfj.h(p4mVar2.b, "NavigatorAudioAlertPlayer", "initialize: engine was released before initialization completes", null, null, null, 28);
                                        return;
                                    }
                                    Object value = p4mVar2.g.getValue();
                                    value.getClass();
                                    textToSpeech.setAudioAttributes((AudioAttributes) value);
                                    Locale locale = Locale.getDefault();
                                    locale.getClass();
                                    textToSpeech.setLanguage(locale);
                                    textToSpeech.setOnUtteranceProgressListener(p4mVar2.i);
                                    return;
                                }
                                tfj.h(p4mVar2.b, "NavigatorAudioAlertPlayer", fbu.f(i2, "initialize: TextToSpeech init failed, status="), null, null, null, 28);
                                TextToSpeech textToSpeech2 = p4mVar2.e;
                                if (textToSpeech2 != null) {
                                    try {
                                        ect ectVar = gct.c;
                                        textToSpeech2.shutdown();
                                        fctVar = Unit.a;
                                    } catch (Throwable th) {
                                        ect ectVar2 = gct.c;
                                        fctVar = new fct(th);
                                    }
                                    Throwable thB = gct.b(fctVar);
                                    if (thB != null) {
                                        tfj.h(p4mVar2.b, "NavigatorAudioAlertPlayer", "initialize: failed to shut down engine on failure", thB, null, null, 24);
                                    }
                                }
                                p4mVar2.e = null;
                            }
                        });
                    }
                } else {
                    ((p4m) v2yVar.getValue()).a();
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    pyx pyxVar = ((RecordingEditActivity) this.j).u;
                    if (pyxVar == null) {
                        Intrinsics.l("syncDelegate");
                        throw null;
                    }
                    p2y p2yVar = p2y.PhotoDeleted;
                    this.i = true;
                    Object objK1 = ln1.K0(pyxVar.d, new oyx(pyxVar, p2yVar, continuation, b7), this);
                    Object obj5 = objK1;
                    if (objK1 != vo6Var24) {
                        obj5 = Unit.a;
                    }
                    if (obj5 == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                ihs ihsVar = (ihs) this.j;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    ged gedVarQ = eo1.q(p9q.q(ihsVar.f), 2);
                    vkm vkmVar2 = new vkm(ihsVar, b3);
                    this.i = true;
                    if (gedVarQ.collect(vkmVar2, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    zxm zxmVar = (zxm) this.j;
                    l8i l8iVar = (l8i) zxmVar.c;
                    k7i k7iVar = k7i.DESTROYED;
                    sno snoVar = new sno(zxmVar, continuation, b4);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, snoVar, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                boolean z28 = this.i;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                qss qssVar = (qss) this.j;
                dgh[] dghVarArr = qss.c;
                qssVar.b.setValue(qssVar, qss.c[0], Boolean.valueOf(z28));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    m4w m4wVar2 = ((fvs) this.j).o;
                    Unit unit2 = Unit.a;
                    this.i = true;
                    if (m4wVar2.emit(unit2, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    szs szsVar = (szs) this.j;
                    j3h j3hVar = szsVar.d;
                    f4k f4kVar = new f4k(szsVar, null);
                    this.i = true;
                    if (j3hVar.z(1, f4kVar, this) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    sm3 sm3Var2 = ((h5t) this.j).f;
                    e5t e5tVar = e5t.a;
                    this.i = true;
                    if (sm3Var2.send(e5tVar, this) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bio(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
