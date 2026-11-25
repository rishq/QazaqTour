package defpackage;

import android.content.SharedPreferences;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.alltrails.invalid.localmunity.service.feed.models.a;
import com.alltrails.memories.ui.interop.ShareMemoriesFragment;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.StyleDataLoaded;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mtv extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mtv(boolean z, unm unmVar, v30 v30Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 10;
        this.i = z;
        this.j = unmVar;
        this.k = v30Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new mtv(this.j, obj2, continuation, (byte) 0);
            case 1:
                return new mtv((ycd) this.j, continuation, obj2, (byte) 1);
            case 2:
                return new mtv(this.j, obj2, continuation, (byte) 2);
            case 3:
                mtv mtvVar = new mtv((z4w) obj2, continuation, (byte) 3);
                mtvVar.j = obj;
                return mtvVar;
            case 4:
                return new mtv(this.j, obj2, continuation, (byte) 4);
            case 5:
                return new mtv(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new mtv(this.j, obj2, continuation, (byte) 6);
            case 7:
                mtv mtvVar2 = new mtv((Function2) obj2, continuation, (byte) 7);
                mtvVar2.j = obj;
                return mtvVar2;
            case 8:
                return new mtv((ycd) this.j, continuation, obj2, (byte) 8);
            case 9:
                mtv mtvVar3 = new mtv((oew) obj2, continuation, (byte) 9);
                mtvVar3.j = obj;
                return mtvVar3;
            case 10:
                return new mtv(this.i, (unm) this.j, (v30) obj2, continuation);
            case 11:
                return new mtv(this.j, obj2, continuation, (byte) 11);
            case 12:
                return new mtv(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new mtv((how) this.j, (t7) obj2, continuation, HttpConstants.CR);
            case 14:
                return new mtv(this.j, obj2, continuation, (byte) 14);
            case 15:
                return new mtv((ycd) this.j, continuation, obj2, (byte) 15);
            case 16:
                return new mtv(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new mtv(this.j, obj2, continuation, (byte) 17);
            case 18:
                mtv mtvVar4 = new mtv((ov9) obj2, continuation, (byte) 18);
                mtvVar4.j = obj;
                return mtvVar4;
            case 19:
                return new mtv(this.j, obj2, continuation, (byte) 19);
            case 20:
                return new mtv(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new mtv(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new mtv(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new mtv(this.j, obj2, continuation, (byte) 23);
            case 24:
                mtv mtvVar5 = new mtv((k3l) obj2, continuation, (byte) 24);
                mtvVar5.j = obj;
                return mtvVar5;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                mtv mtvVar6 = new mtv((f2w) obj2, continuation, (byte) 25);
                mtvVar6.j = obj;
                return mtvVar6;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new mtv(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new mtv(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new mtv(this.j, obj2, continuation, (byte) 28);
            default:
                mtv mtvVar7 = new mtv((xdy) obj2, continuation, (byte) 29);
                mtvVar7.j = obj;
                return mtvVar7;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((mtv) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((mtv) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((mtv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((mtv) create((wsq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:268:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:307:0x05bb  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        Object objD6;
        long j;
        Object fctVar;
        Object objG;
        Object objM;
        Object objM2;
        Object objO;
        Object fctVar2;
        Object fctVar3;
        Object objZ;
        Object value;
        ezx ezxVarA;
        Object objB;
        byte b = 5;
        byte b2 = 12;
        int i = 2;
        byte b3 = 19;
        boolean z = false;
        z = false;
        byte b4 = 1;
        Continuation continuation = null;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    thc thcVar = ((ntv) this.j).a;
                    ggc ggcVar = (ggc) this.k;
                    boolean clientDefaultValue = ggcVar.getClientDefaultValue();
                    this.i = true;
                    if (thcVar.f(ggcVar, clientDefaultValue, this) == vo6Var) {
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    w8b w8bVar = (w8b) this.j;
                    jit jitVar = new jit(continuation, (ShareMemoriesFragment) this.k, b3);
                    this.i = true;
                    if (uq50.r(w8bVar, jitVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                p1w p1wVar = (p1w) this.j;
                i0w i0wVar = (i0w) this.k;
                vyv vyvVar = i0wVar.a;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    w2h w2hVar = p1wVar.p;
                    vpn vpnVar = p1wVar.v;
                    this.i = true;
                    objA = w2hVar.a(vpnVar, vyvVar, this);
                    if (objA == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = obj;
                }
                if (((Boolean) objA).booleanValue()) {
                    File file = new File(p1wVar.k.a("/memories/"), p1wVar.F6().concat(".mp4"));
                    if (p1wVar.i.a(file)) {
                        y.a("ShareMemoriesViewModel", file + " exists and is a video file");
                        ln1.f0(a930.G(p1wVar), null, null, new k3v((Object) p1wVar, (Object) vyvVar, continuation, (byte) 10), 3);
                    } else {
                        y.a("ShareMemoriesViewModel", file + " does not exists");
                        e6x e6xVar = p1wVar.z;
                        Boolean bool = Boolean.FALSE;
                        e6xVar.getClass();
                        e6xVar.m(null, bool);
                        ln1.f0(a930.G(p1wVar), p1wVar.d, null, new b1w(p1wVar.o.f(np1.MemoryAssetEncoded), p1wVar, vyvVar, file, null), 2);
                    }
                } else {
                    e6x e6xVar2 = p1wVar.y;
                    e6xVar2.getClass();
                    e6xVar2.m(null, i0wVar);
                }
                return Unit.a;
            case 3:
                final z4w z4wVar = (z4w) this.k;
                SharedPreferences sharedPreferences = z4wVar.c;
                final acr acrVar = (acr) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener(z4wVar) { // from class: y4w
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                            sharedPreferences2.getClass();
                            this.a.mo44trySendJP2dKIU(z4w.B6(sharedPreferences2));
                        }
                    };
                    acrVar.mo44trySendJP2dKIU(z4w.B6(sharedPreferences));
                    sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    ycv ycvVar = new ycv(z4wVar, onSharedPreferenceChangeListener, b);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar, ycvVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                Function1 function1 = (Function1) this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                try {
                    if (!z6) {
                        hzg.W(obj);
                        this.i = true;
                        Object objInvoke = function1.invoke(this);
                        function1 = objInvoke;
                        if (objInvoke == vo6Var5) {
                            return vo6Var5;
                        }
                    } else {
                        if (!z6) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        function1 = function1;
                    }
                    break;
                } catch (CancellationException unused) {
                    ln1.f0(((s6w) this.k).a, null, null, new neb(b, continuation, function1), 3);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    e6x e6xVar3 = ((m7w) this.j).c;
                    vkm vkmVar = new vkm((o7w) this.k, b3);
                    this.i = true;
                    if (e6xVar3.collect(vkmVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 6:
                sm3 sm3Var = (sm3) this.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                try {
                    if (!z8) {
                        hzg.W(obj);
                        k3v k3vVar = new k3v(sm3Var, (Function2) this.k, continuation, b2);
                        this.i = true;
                        if (al6.a0(k3vVar, this) == vo6Var7) {
                            return vo6Var7;
                        }
                    } else {
                        if (!z8) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    sm3Var.close(null);
                    break;
                } catch (Throwable th) {
                    sm3Var.c(th, false);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    c1w c1wVar = new c1w((add) this.j, (Function2) this.k, continuation, b4);
                    this.i = true;
                    if (al6.a0(c1wVar, this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    t23 t23Var = (t23) this.j;
                    sdw sdwVar = new sdw(continuation, (SingleCommunityFeedPostFragment) this.k, z ? (byte) 1 : (byte) 0);
                    this.i = true;
                    if (uq50.r(t23Var, sdwVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                oew oewVar = (oew) this.k;
                e6x e6xVar4 = oewVar.j;
                to6 to6Var = (to6) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                try {
                    if (!z11) {
                        hzg.W(obj);
                        pew pewVar = new pew();
                        e6xVar4.getClass();
                        e6xVar4.m(null, pewVar);
                        this.j = to6Var;
                        this.i = true;
                        objD6 = oewVar.D6(this);
                        if (objD6 == vo6Var10) {
                            return vo6Var10;
                        }
                    } else {
                        if (!z11) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        objD6 = obj;
                    }
                    a aVar = (a) objD6;
                    if (aVar == null) {
                        throw new IllegalStateException("There was no feed post in the response!");
                    }
                    pew pewVar2 = new pew(new kyi(aVar));
                    e6xVar4.getClass();
                    e6xVar4.m(null, pewVar2);
                    return Unit.a;
                } catch (Throwable th2) {
                    y.b("SingleCommunityFeedPostViewModel", "There was a problem loading the feed post", th2);
                    pew pewVar3 = new pew(new myi(th2));
                    e6xVar4.getClass();
                    e6xVar4.m(null, pewVar3);
                }
                break;
            case 10:
                unm unmVar = (unm) this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (this.i) {
                    tfj.i((tfj) unmVar.c, "SkipReviewFlowUseCase", "Skipping review flow for custom route", null, 12);
                    z = true;
                } else {
                    v30 v30Var = (v30) this.k;
                    if ((v30Var != null ? new Long(v30Var.a) : null) != null) {
                        long j2 = v30Var.a;
                        if (j2 == 0) {
                            tfj.i((tfj) unmVar.c, "SkipReviewFlowUseCase", "Showing review flow for free recording", null, 12);
                        } else {
                            tfj.i((tfj) unmVar.c, "SkipReviewFlowUseCase", d6e.i(j2, "Showing review flow for trail "), null, 12);
                        }
                    } else {
                        tfj.i((tfj) unmVar.c, "SkipReviewFlowUseCase", "Showing review flow for free recording", null, 12);
                    }
                }
                return Boolean.valueOf(z);
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    m4w m4wVar = ((lgl) this.j).a;
                    jjw jjwVar = new jjw((SnapshotStateList) this.k, z ? (byte) 1 : (byte) 0);
                    this.i = true;
                    if (m4w.m(m4wVar, jjwVar, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    qr9 qr9Var = (qr9) this.j;
                    fil filVar = fil.UserInput;
                    lpn lpnVar = new lpn(i, continuation, (byte) 14);
                    this.i = true;
                    if (qr9Var.a(filVar, lpnVar, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((Function1) ((uhl) this.k).getValue()).invoke(new Float(0.0f));
                return Unit.a;
            case 13:
                how howVar = (how) this.j;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    if (howVar != null) {
                        now nowVar = (now) howVar;
                        iow iowVar = nowVar.c;
                        boolean z15 = nowVar.b != null;
                        t7 t7Var = (t7) this.k;
                        int i2 = mow.a[iowVar.ordinal()];
                        long j3 = Long.MAX_VALUE;
                        if (i2 == 1) {
                            j = Long.MAX_VALUE;
                        } else if (i2 == 2) {
                            j = 10000;
                        } else {
                            if (i2 != 3) {
                                k530.a();
                                return null;
                            }
                            j = 4000;
                        }
                        if (t7Var == null) {
                            j3 = j;
                        } else {
                            AccessibilityManager accessibilityManager = ((l21) t7Var).a;
                            if (j < 2147483647L) {
                                int i3 = z15 ? 7 : 3;
                                if (Build.VERSION.SDK_INT >= 29) {
                                    int iB0 = j61.b0(accessibilityManager, (int) j, i3);
                                    if (iB0 != Integer.MAX_VALUE) {
                                        j3 = iB0;
                                    }
                                } else if (!z15 || !accessibilityManager.isTouchExplorationEnabled()) {
                                    j3 = j;
                                }
                            } else {
                                j3 = j;
                            }
                        }
                        this.i = true;
                        if (cn1.I(j3, this) == vo6Var14) {
                            return vo6Var14;
                        }
                    }
                    return Unit.a;
                }
                if (!z14) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                ((now) howVar).a();
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    brw brwVar = (brw) this.j;
                    m4w m4wVar2 = brwVar.e;
                    zjp zjpVar = new zjp(brwVar, (MapboxMap) this.k, b3);
                    this.i = true;
                    m4wVar2.getClass();
                    if (m4w.m(m4wVar2, zjpVar, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    jit jitVar2 = new jit(continuation, this.k, (byte) 27);
                    this.i = true;
                    if (uq50.r(ycdVar, jitVar2, this) == vo6Var16) {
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
                    w8b w8bVar2 = new w8b(new ucb((c6x) this.j, tos.a.b(q0x.class), (byte) 9), (byte) 1);
                    vkm vkmVar2 = new vkm((w0x) this.k, (byte) 20);
                    this.i = true;
                    if (w8bVar2.collect(vkmVar2, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    hb1 hb1Var = (hb1) ((xs3) this.j).d;
                    Float f = new Float(0.0f);
                    te1 te1Var = (te1) this.k;
                    this.i = true;
                    if (hb1.b(hb1Var, f, te1Var, null, this, 12) == vo6Var18) {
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
                try {
                    if (!z20) {
                        hzg.W(obj);
                        ov9 ov9Var = (ov9) this.k;
                        ect ectVar = gct.c;
                        igu iguVar = (igu) ov9Var.h;
                        this.j = null;
                        this.i = true;
                        objG = iguVar.g(this);
                        if (objG == vo6Var19) {
                            return vo6Var19;
                        }
                    } else {
                        if (!z20) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        objG = obj;
                    }
                    fctVar = (List) objG;
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th3) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th3);
                }
                return new gct(fctVar);
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    w8b w8bVar3 = new w8b(((nex) this.j).f, (byte) 3);
                    this.i = true;
                    objM = cn3.M(w8bVar3, this);
                    if (objM == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM = obj;
                }
                ((d81) this.k).invoke(objM);
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    e1s e1sVar = ((ack) this.j).j;
                    vkm vkmVar3 = new vkm((nex) this.k, (byte) 22);
                    this.i = true;
                    if (e1sVar.b.collect(vkmVar3, this) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    w8b w8bVar4 = new w8b(((jfx) this.j).d, (byte) 3);
                    this.i = true;
                    objM2 = cn3.M(w8bVar4, this);
                    if (objM2 == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objM2 = obj;
                }
                ((Function1) this.k).invoke(objM2);
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    e1s e1sVar2 = ((gex) ((t5k) this.j)).h().j;
                    this.i = true;
                    objO = cn3.O(e1sVar2, this);
                    if (objO == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objO = obj;
                }
                if (((StyleDataLoaded) objO) != null) {
                    jfx jfxVar = (jfx) this.k;
                    jfxVar.d.l(jfxVar.b);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    sm3 sm3Var2 = ((nmx) this.j).o;
                    pnx pnxVar = (pnx) this.k;
                    this.i = true;
                    if (sm3Var2.send(pnxVar, this) == vo6Var24) {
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
                k3l k3lVar = (k3l) this.k;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                try {
                    if (!z26) {
                        hzg.W(obj);
                        ect ectVar4 = gct.c;
                        dsn dsnVar = (dsn) k3lVar.c;
                        this.j = null;
                        this.i = true;
                        if (((jnn) dsnVar).s(this) == vo6Var25) {
                            return vo6Var25;
                        }
                    } else {
                        if (!z26) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar2 = Unit.a;
                    ect ectVar5 = gct.c;
                    break;
                } catch (Throwable th4) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th4);
                }
                Throwable thB = gct.b(fctVar2);
                if (thB != null && (thB instanceof CancellationException)) {
                    throw thB;
                }
                Throwable thB2 = gct.b(fctVar2);
                if (thB2 != null) {
                    tfj.k(((ofy) k3lVar.e).a(), "SummaryLogbookDelegate", "Failed to refresh the logbook stats", thB2, null, null, 24);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                f2w f2wVar = (f2w) this.k;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                try {
                    if (!z27) {
                        hzg.W(obj);
                        ect ectVar7 = gct.c;
                        this.j = null;
                        this.i = true;
                        objZ = f2wVar.z(this);
                        if (objZ == vo6Var26) {
                            return vo6Var26;
                        }
                    } else {
                        if (!z27) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                        objZ = obj;
                    }
                    fctVar3 = (vqx) objZ;
                    ect ectVar8 = gct.c;
                    break;
                } catch (Throwable th5) {
                    ect ectVar9 = gct.c;
                    fctVar3 = new fct(th5);
                }
                Throwable thB3 = gct.b(fctVar3);
                if (thB3 != null && (thB3 instanceof CancellationException)) {
                    throw thB3;
                }
                if (!(fctVar3 instanceof fct)) {
                    ((e6x) f2wVar.f).l((vqx) fctVar3);
                }
                Throwable thB4 = gct.b(fctVar3);
                if (thB4 != null) {
                    tfj.k(((ofy) f2wVar.e).a(), "SummaryStatsDelegate", "Failed to load the year stats", thB4, null, null, 24);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    m4w m4wVar3 = ((lgl) this.j).a;
                    jjw jjwVar2 = new jjw((SnapshotStateList) this.k, b4);
                    this.i = true;
                    if (m4w.m(m4wVar3, jjwVar2, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    e1s e1sVar3 = ((lg4) this.j).i;
                    cg cgVar = new cg((Function1) this.k, (byte) 8);
                    this.i = true;
                    if (e1sVar3.b.collect(cgVar, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    fzx fzxVar = ((vyx) this.j).l;
                    i1y i1yVar = ((xnk) this.k).r;
                    synchronized (fzxVar) {
                        try {
                            i1yVar.getClass();
                            dzx dzxVar = (dzx) fzxVar.b.get(i1yVar);
                            if (dzxVar != null) {
                                fzxVar.b.put(i1yVar, dzx.a(dzxVar, czx.IN_PROGRESS, null, null, null, 29));
                                e6x e6xVar5 = fzxVar.e;
                                do {
                                    value = e6xVar5.getValue();
                                    ezx ezxVar = (ezx) value;
                                    if (ezxVar != null) {
                                        Collection collectionValues = fzxVar.b.values();
                                        collectionValues.getClass();
                                        ezxVarA = ezx.a(ezxVar, new yyx(CollectionsKt.M0(collectionValues)), null, 6);
                                    } else {
                                        ezxVarA = null;
                                    }
                                } while (!e6xVar5.k(value, ezxVarA));
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    vyx vyxVar = (vyx) this.j;
                    y1y y1yVar = vyxVar.r;
                    xnk xnkVar = (xnk) this.k;
                    ((duy) vyxVar.m).getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.i = true;
                    objB = y1yVar.b(xnkVar, jCurrentTimeMillis, this);
                    if (objB == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                v1y v1yVar = (v1y) objB;
                boolean z31 = v1yVar == v1y.SUCCEEDED;
                xnk xnkVar2 = (xnk) this.k;
                if (z31) {
                    return Unit.a;
                }
                throw new IllegalStateException((xnkVar2.r + " did not succeed on SyncTaskWorker: " + v1yVar).toString());
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (!z32) {
                    hzg.W(obj);
                    k3v k3vVar2 = new k3v(this.j, this.k, continuation, (byte) 28);
                    this.i = true;
                    if (al6.a0(k3vVar2, this) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (!z32) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mtv(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mtv(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mtv(ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = obj;
    }
}
