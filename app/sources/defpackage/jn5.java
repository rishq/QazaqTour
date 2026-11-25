package defpackage;

import android.app.Activity;
import android.net.Uri;
import androidx.work.CoroutineWorker;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException;
import com.qazaqtour.shared.oauth.garmin.GarminOAuthWebActivity;
import com.qazaqtour.snackbar.SnackbarView;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jn5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn5(zhl zhlVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = HttpConstants.CR;
        this.j = zhlVar;
        this.i = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new jn5(obj2, continuation, (byte) 0);
            case 1:
                return new jn5(obj2, continuation, (byte) 1);
            case 2:
                return new jn5(obj2, continuation, (byte) 2);
            case 3:
                return new jn5(obj2, continuation, (byte) 3);
            case 4:
                return new jn5(obj2, continuation, (byte) 4);
            case 5:
                return new jn5(obj2, continuation, (byte) 5);
            case 6:
                jn5 jn5Var = new jn5(obj2, continuation, (byte) 6);
                jn5Var.i = ((Boolean) obj).booleanValue();
                return jn5Var;
            case 7:
                return new jn5(obj2, continuation, (byte) 7);
            case 8:
                return new jn5(obj2, continuation, (byte) 8);
            case 9:
                return new jn5(obj2, continuation, (byte) 9);
            case 10:
                return new jn5(obj2, continuation, (byte) 10);
            case 11:
                return new jn5(obj2, continuation, (byte) 11);
            case 12:
                return new jn5(obj2, continuation, (byte) 12);
            case 13:
                return new jn5((zhl) obj2, this.i, continuation);
            case 14:
                return new jn5(obj2, continuation, (byte) 14);
            case 15:
                return new jn5(obj2, continuation, (byte) 15);
            case 16:
                return new jn5(obj2, continuation, (byte) 16);
            case 17:
                return new jn5(obj2, continuation, (byte) 17);
            case 18:
                return new jn5(obj2, continuation, (byte) 18);
            case 19:
                return new jn5(obj2, continuation, (byte) 19);
            case 20:
                return new jn5(obj2, continuation, (byte) 20);
            case 21:
                return new jn5(obj2, continuation, (byte) 21);
            case 22:
                return new jn5(obj2, continuation, (byte) 22);
            case 23:
                return new jn5(obj2, continuation, (byte) 23);
            case 24:
                return new jn5(obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new jn5(obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new jn5(obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new jn5(obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new jn5(obj2, continuation, (byte) 28);
            default:
                return new jn5(obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((jn5) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((jn5) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((jn5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object objA;
        Object value;
        Object objX;
        String string;
        Object value2;
        Object objC2;
        brh brhVar;
        byte b = 3;
        byte b2 = 0;
        byte b3 = 1;
        Continuation continuation = null;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    long j = kn5.f;
                    this.i = true;
                    if (cn1.J(j, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                kn5 kn5Var = (kn5) this.j;
                int i = kn5.g;
                kn5Var.a();
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        o16 o16Var = (o16) this.j;
                        p56 p56Var = o16Var.a;
                        long jB = o16Var.b();
                        this.i = true;
                        obj = p56Var.deleteFacebookFriendsSync(jB, this);
                        if (obj == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    return new kyi(obj);
                } catch (Exception e) {
                    return new myi(e);
                }
            case 2:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ConnectionsFragment connectionsFragment = (ConnectionsFragment) this.j;
                    vs5 vs5Var = ConnectionsFragment.r;
                    SnackbarView snackbarView = connectionsFragment.a0().u;
                    snackbarView.getClass();
                    this.i = true;
                    int i2 = cpw.b;
                    Object objA2 = cpw.a(snackbarView, bb20.H0(2500L, cv9.MILLISECONDS), this);
                    if (objA2 != obj2) {
                        objA2 = Unit.a;
                    }
                    if (objA2 == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    if (cn1.I(500L, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ConnectionsListFragment connectionsListFragment = (ConnectionsListFragment) this.j;
                fv5 fv5Var = ConnectionsListFragment.o;
                connectionsListFragment.a0().t.setRefreshing(false);
                return Unit.a;
            case 4:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.j;
                puv puvVar = coroutineWorker.g;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                try {
                    if (!z5) {
                        hzg.W(obj);
                        this.i = true;
                        obj = coroutineWorker.a(this);
                        if (obj == vo6Var4) {
                            return vo6Var4;
                        }
                    } else {
                        if (!z5) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    puvVar.h((ppi) obj);
                    break;
                } catch (Throwable th) {
                    puvVar.i(th);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (z6) {
                    if (z6) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                x930 x930Var = (x930) this.j;
                this.i = true;
                Object objD = x930Var.d(this);
                return objD == vo6Var5 ? vo6Var5 : objD;
            case 6:
                boolean z7 = this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((fg7) this.j).c.m(null, Boolean.valueOf(z7));
                return Unit.a;
            case 7:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    m4w m4wVar = (m4w) ((n640) this.j).e;
                    iu7 iu7Var = iu7.a;
                    this.i = true;
                    if (m4wVar.emit(iu7Var, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    ca8 ca8Var = (ca8) this.j;
                    this.i = true;
                    if (ca8Var.e(this) == vo6Var8) {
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
            case 9:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    cls clsVar = new cls();
                    cls clsVar2 = new cls();
                    cls clsVar3 = new cls();
                    fm8 fm8Var = (fm8) this.j;
                    m4w m4wVar2 = fm8Var.p.a;
                    jn6 jn6Var = new jn6(clsVar, clsVar2, clsVar3, fm8Var, (byte) 1);
                    this.i = true;
                    if (m4w.m(m4wVar2, jn6Var, this) == vo6Var9) {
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
            case 10:
                eb9 eb9Var = (eb9) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    ced cedVar = new ced(eb9Var.h, new cb9(2, continuation, b2));
                    w8 w8Var = new w8(eb9Var, (byte) 25);
                    this.i = true;
                    if (cedVar.collect(w8Var, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    sm3 sm3Var = ((fc9) this.j).r;
                    this.i = true;
                    sm3Var.getClass();
                    objC = sm3.C(sm3Var, this);
                    if (objC == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC = ((sh4) obj).a;
                }
                return new sh4(objC);
            case 12:
                re9 re9Var = (re9) this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(new a90((e1s) re9Var.b.c.d, b));
                    w8 w8Var2 = new w8(re9Var, (byte) 26);
                    this.i = true;
                    if (ycdVarV.collect(w8Var2, this) == vo6Var12) {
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
            case 13:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((zhl) this.j).q0(Boolean.valueOf(this.i));
                return Unit.a;
            case 14:
                h6a h6aVar = (h6a) this.j;
                ey7 ey7Var = h6aVar.c;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    fwe fweVar = (fwe) ((xvh) ey7Var.l).getValue();
                    this.i = true;
                    objA = fweVar.a("gear_shop/multipass/member_deals_login", this);
                    if (objA == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                ect ectVar = gct.c;
                if (!(objA instanceof fct)) {
                    String str = (String) objA;
                    Activity activityB6 = h6aVar.B6();
                    if (activityB6 != null) {
                        l3j.M(activityB6, Uri.parse(str), 28);
                    }
                }
                Throwable thB = gct.b(objA);
                if (thB != null) {
                    tfj.h(((ofy) ey7Var.n).a(), "EmbeddedUpsellViewModel", "Failed to resolve shop login url for gear_shop/multipass/member_deals_login", thB, null, null, 24);
                }
                return Unit.a;
            case 15:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    dza dzaVar = (dza) this.j;
                    this.i = true;
                    ConcurrentHashMap concurrentHashMap = dza.l;
                    if (dzaVar.g(this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    zct zctVar = ((ekb) this.j).p;
                    this.i = true;
                    if (zctVar.invoke(ko0.Unknown, this) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    hxf hxfVar = ((oub) this.j).d;
                    this.i = true;
                    if (hxfVar.B6(this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                n8c n8cVar = (n8c) this.j;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    o16 o16Var2 = n8cVar.n;
                    this.i = true;
                    obj = ln1.K0(o16Var2.e, new jn5(o16Var2, continuation, b3), this);
                    if (obj == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                try {
                    ect ectVar2 = gct.c;
                    boolean z19 = ((qyi) obj) instanceof kyi;
                    bps bpsVar = n8cVar.u;
                    if (z19) {
                        bpsVar.g();
                        Unit unit = Unit.a;
                    } else {
                        bpsVar.g();
                        cl20 cl20Var = n8cVar.s;
                        n8cVar.d.getClass();
                        cl20Var.b(new a8c(b2));
                    }
                } catch (Throwable unused) {
                    ect ectVar3 = gct.c;
                }
                return Unit.a;
            case 19:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    qac qacVar = (qac) this.j;
                    this.i = true;
                    if (qacVar.a(this) == vo6Var19) {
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
            case 20:
                fac facVar = (fac) this.j;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    ycd ycdVarV2 = j740.v(new ucb(facVar.e, facVar, (byte) 6));
                    ofb ofbVar = new ofb(facVar, b3);
                    this.i = true;
                    Object objCollect = ycdVarV2.collect(new g96(ofbVar, (byte) 4), this);
                    if (objCollect != vo6Var20) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 21:
                mfc mfcVar = (mfc) this.j;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    b9t b9tVar = mfcVar.l;
                    ffc ffcVar = mfcVar.d;
                    this.i = true;
                    obj = b9tVar.a(ffcVar, this);
                    if (obj == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                aec aecVar = (aec) obj;
                if (aecVar == null) {
                    mfcVar.C6(null);
                } else {
                    b6x b6xVar = mfcVar.c;
                    b6xVar.getClass();
                    e6x e6xVar = b6xVar.c;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, aecVar));
                }
                return Unit.a;
            case 22:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    skd skdVar = (skd) this.j;
                    e1s e1sVar = (e1s) skdVar.e;
                    ofb ofbVar2 = new ofb(skdVar, (byte) 7);
                    this.i = true;
                    if (e1sVar.b.collect(ofbVar2, this) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 23:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    mnd mndVar = (mnd) this.j;
                    this.i = true;
                    if (cb60.v(mndVar, null, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    c72 c72Var = (c72) this.j;
                    this.i = true;
                    if (c72Var.c(this) == vo6Var24) {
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
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (z26) {
                    if (z26) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                owm owmVar = (owm) this.j;
                this.i = true;
                Object objG0 = owmVar.g0(this);
                return objG0 == vo6Var25 ? vo6Var25 : objG0;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rtd rtdVar = (rtd) this.j;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    xme xmeVar = rtdVar.d;
                    this.i = true;
                    objX = xmeVar.x(this);
                    if (objX == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objX = ((gct) obj).b;
                }
                Throwable thB2 = gct.b(objX);
                if (thB2 == null) {
                    string = "Dismissed sections reset";
                } else {
                    rtdVar.getClass();
                    if (thB2 instanceof ExecuteNetworkCall$ResponseFailureException) {
                        ExecuteNetworkCall$ResponseFailureException executeNetworkCall$ResponseFailureException = (ExecuteNetworkCall$ResponseFailureException) thB2;
                        string = coi.g("Reset failed (", executeNetworkCall$ResponseFailureException.b, "): ", executeNetworkCall$ResponseFailureException.c);
                    } else {
                        String strA = tos.a.b(thB2.getClass()).A();
                        String message = thB2.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        string = StringsKt.r0("Reset failed: " + strA + ServerSentEventKt.SPACE + message).toString();
                    }
                }
                String str2 = string;
                e6x e6xVar2 = rtdVar.e;
                do {
                    value2 = e6xVar2.getValue();
                    ((std) value2).getClass();
                } while (!e6xVar2.k(value2, new std(str2, false)));
                dl20 dl20Var = rtdVar.c;
                qtd qtdVar = new qtd(str2);
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(qtdVar);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) qtdVar, continuation, (byte) 29), 3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    wde wdeVar = (wde) this.j;
                    nde ndeVar = new nde(wdeVar, continuation, b3);
                    this.i = true;
                    objC2 = wdeVar.c(ndeVar, this);
                    if (objC2 == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objC2 = ((gct) obj).b;
                }
                return new gct(objC2);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                GarminOAuthWebActivity garminOAuthWebActivity = (GarminOAuthWebActivity) this.j;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                Continuation continuation2 = null;
                if (!z29) {
                    hzg.W(obj);
                    eee eeeVar = garminOAuthWebActivity.c;
                    if (eeeVar == null) {
                        Intrinsics.l("params");
                        throw null;
                    }
                    String str3 = eeeVar.a;
                    hfn hfnVar = eeeVar.b;
                    if (str3 == null || hfnVar == null) {
                        brhVar = null;
                    } else {
                        pv5 pv5Var = new pv5();
                        WeakReference weakReference = new WeakReference(garminOAuthWebActivity);
                        this.i = true;
                        pi9 pi9Var = pi9.a;
                        obj = ln1.K0(yn8.b, new snc(weakReference, pv5Var, str3, continuation2, (byte) 14), this);
                        if (obj == vo6Var28) {
                            return vo6Var28;
                        }
                    }
                    if (brhVar == null) {
                        int i3 = GarminOAuthWebActivity.e;
                        garminOAuthWebActivity.s(null);
                        Unit unit2 = Unit.a;
                    }
                    return Unit.a;
                }
                if (!z29) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                brhVar = (brh) obj;
                if (brhVar == null) {
                    int i4 = GarminOAuthWebActivity.e;
                    garminOAuthWebActivity.s(null);
                    Unit unit3 = Unit.a;
                }
                return Unit.a;
            default:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    d2f d2fVar = (d2f) this.j;
                    pbj pbjVar = d2fVar.g;
                    this.i = true;
                    if (d2fVar.c(pbjVar, this) == vo6Var29) {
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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn5(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
