package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.location.Location;
import androidx.compose.runtime.snapshots.SnapshotStateSet;
import androidx.lifecycle.LifecycleDestroyedException;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(boolean z, File file, uhl uhlVar, uhl uhlVar2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 17;
        this.i = z;
        this.j = file;
        this.k = uhlVar;
        this.l = uhlVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new p1(this.j, this.k, obj2, continuation, (byte) 0);
            case 1:
                p1 p1Var = new p1((y3e) this.k, (d21) obj2, continuation, (byte) 1);
                p1Var.j = obj;
                return p1Var;
            case 2:
                p1 p1Var2 = new p1((y3e) this.k, (e21) obj2, continuation, (byte) 2);
                p1Var2.j = obj;
                return p1Var2;
            case 3:
                p1 p1Var3 = new p1((a4e) this.k, (d21) obj2, continuation, (byte) 3);
                p1Var3.j = obj;
                return p1Var3;
            case 4:
                p1 p1Var4 = new p1((a4e) this.k, (e21) obj2, continuation, (byte) 4);
                p1Var4.j = obj;
                return p1Var4;
            case 5:
                return new p1(this.j, this.k, obj2, continuation, (byte) 5);
            case 6:
                return new p1(this.j, this.k, obj2, continuation, (byte) 6);
            case 7:
                return new p1(this.j, this.k, obj2, continuation, (byte) 7);
            case 8:
                return new p1(this.j, this.k, obj2, continuation, (byte) 8);
            case 9:
                p1 p1Var5 = new p1((ycd) this.k, continuation, (y72) obj2);
                p1Var5.j = obj;
                return p1Var5;
            case 10:
                return new p1(this.j, this.k, obj2, continuation, (byte) 10);
            case 11:
                return new p1(this.j, this.k, obj2, continuation, (byte) 11);
            case 12:
                return new p1(this.j, this.k, obj2, continuation, (byte) 12);
            case 13:
                return new p1((g1s) this.j, continuation, (ExtendedFloatingActionButton) this.k, (ob3) obj2, HttpConstants.CR);
            case 14:
                return new p1(this.j, this.k, obj2, continuation, (byte) 14);
            case 15:
                return new p1(this.j, this.k, obj2, continuation, (byte) 15);
            case 16:
                return new p1(this.j, this.k, obj2, continuation, (byte) 16);
            case 17:
                return new p1(this.i, (File) this.j, (uhl) this.k, (uhl) obj2, continuation);
            case 18:
                p1 p1Var6 = new p1((n7h) this.k, (Function2) obj2, continuation, (byte) 18);
                p1Var6.j = obj;
                return p1Var6;
            case 19:
                return new p1(this.j, this.k, obj2, continuation, (byte) 19);
            case 20:
                p1 p1Var7 = new p1((yiv) this.k, obj2, continuation, (byte) 20);
                p1Var7.j = obj;
                return p1Var7;
            case 21:
                p1 p1Var8 = new p1((ContentListFragment) this.k, (tu4) obj2, continuation, (byte) 21);
                p1Var8.j = obj;
                return p1Var8;
            case 22:
                p1 p1Var9 = new p1((bw4) obj2, continuation);
                p1Var9.k = obj;
                return p1Var9;
            case 23:
                return new p1(this.j, this.k, obj2, continuation, (byte) 23);
            case 24:
                p1 p1Var10 = new p1((m45) this.k, (r1p) obj2, continuation, (byte) 24);
                p1Var10.j = obj;
                return p1Var10;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new p1(this.j, this.k, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new p1(this.j, this.k, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new p1((ycd) this.j, continuation, this.k, obj2, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new p1((ycd) this.j, continuation, this.k, obj2, (byte) 28);
            default:
                return new p1(this.j, this.k, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((p1) create((dzj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((p1) create((hm8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((p1) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((p1) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((p1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((p1) create((qcw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((p1) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((p1) create((un00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((p1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:185:0x0421  */
    /* JADX WARN: Code duplicated, block: B:190:0x043b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        Object objO;
        Object fctVar;
        e6 e6Var;
        Object objE6;
        v9 v9Var;
        boolean z;
        int i;
        boolean z2;
        wu5 uu5Var;
        boolean z3;
        wu5 vu5Var;
        byte b = this.h;
        byte b2 = 3;
        byte b3 = 6;
        byte b4 = 15;
        byte b5 = 10;
        byte b6 = 4;
        byte b7 = 0;
        Object obj2 = this.l;
        boolean z4 = true;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    lgl lglVar = (lgl) this.j;
                    b4r b4rVar = (b4r) this.k;
                    this.i = true;
                    if (lglVar.a(b4rVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ij9 ij9Var = (ij9) obj2;
                if (ij9Var != null) {
                    ij9Var.dispose();
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    dzj dzjVar = (dzj) this.j;
                    y3e y3eVar = (y3e) this.k;
                    y11 y11Var = ((d21) obj2).m;
                    this.i = true;
                    if (y3eVar.invoke(y11Var, dzjVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    hm8 hm8Var = (hm8) this.j;
                    y3e y3eVar2 = (y3e) this.k;
                    z11 z11Var = ((e21) obj2).n;
                    this.i = true;
                    if (y3eVar2.invoke(z11Var, hm8Var, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    Pair pair = (Pair) this.j;
                    dzj dzjVar2 = (dzj) pair.b;
                    Object obj3 = pair.c;
                    a4e a4eVar = (a4e) this.k;
                    y11 y11Var2 = ((d21) obj2).m;
                    this.i = true;
                    if (a4eVar.invoke(y11Var2, dzjVar2, obj3, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    Pair pair2 = (Pair) this.j;
                    hm8 hm8Var2 = (hm8) pair2.b;
                    Object obj4 = pair2.c;
                    a4e a4eVar2 = (a4e) this.k;
                    z11 z11Var2 = ((e21) obj2).n;
                    this.i = true;
                    if (a4eVar2.invoke(z11Var2, hm8Var2, obj4, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z9) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                uhl uhlVar = (uhl) this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                byte b8 = 1;
                if (!z10) {
                    hzg.W(obj);
                    dk9 dk9VarW = j740.w(new a9(new w8b(ut3.N0(new sd1((e1i) this.j, b8)), (byte) 3), uhlVar, b3), new wd1((byte) 0), j740.g);
                    z8 z8Var = new z8((wxs) obj2, uhlVar, (byte) 8);
                    this.i = true;
                    if (dk9VarW.collect(z8Var, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z10) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                zq1 zq1Var = (zq1) this.k;
                Object obj5 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    ycd ycdVarB0 = zq1Var.b0();
                    Continuation continuation2 = null;
                    v8 v8Var = new v8(zq1Var, (MapPageContext) obj2, continuation2, (byte) 7);
                    this.i = true;
                    Object objH = ln1.H(j6n.b, new ted(v8Var, continuation2, b6), this, va6.e, new ycd[]{ycdVar, ycdVarB0});
                    if (objH != obj5) {
                        objH = Unit.a;
                    }
                    if (objH != obj5) {
                        objH = Unit.a;
                    }
                    if (objH == obj5) {
                        return obj5;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    k0 k0Var = new k0(((yy1) this.j).m, b2);
                    qw1 qw1Var = new qw1((uhl) this.k, (Function1) obj2);
                    this.i = true;
                    if (k0Var.collect(qw1Var, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 8:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (z13) {
                    if (z13) {
                        hzg.W(obj);
                        objA = obj;
                    } else {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                hzg.W(obj);
                bs1 bs1Var = ((ky1) this.j).e;
                this.i = true;
                objA = bs1Var.a(this);
                if (objA == vo6Var8) {
                    return vo6Var8;
                }
                xr1 xr1Var = (xr1) objA;
                if (Intrinsics.f(xr1Var, vr1.a)) {
                    ((hrm) this.k).invoke();
                } else {
                    if (!Intrinsics.f(xr1Var, wr1.a)) {
                        k530.a();
                        return null;
                    }
                    ((hrm) obj2).invoke();
                }
                return Unit.a;
            case 9:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    add addVar = (add) this.j;
                    ycd ycdVar2 = (ycd) this.k;
                    z8 z8Var2 = new z8(addVar, (y72) obj2, HttpConstants.CR);
                    this.i = true;
                    if (ycdVar2.collect(z8Var2, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    e1s e1sVarR = oo3.r(((dol) this.j).b.r());
                    qw1 qw1Var2 = new qw1((Function1) this.k, (uhl) obj2);
                    this.i = true;
                    if (e1sVarR.b.collect(qw1Var2, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    pk2 pk2Var = (pk2) this.j;
                    Location location = (Location) this.k;
                    boolean z17 = ((ue2) obj2).b;
                    this.i = true;
                    if (pk2Var.L6(location, z17, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (z18) {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        hzg.W(obj);
                    }
                    return null;
                }
                hzg.W(obj);
                e6x e6xVar = (e6x) ((pk2) this.j).l.e;
                qs qsVar = new qs((ek2) this.k, (ek2) obj2, (Continuation) null, b6);
                this.i = true;
                if (uq50.r(e6xVar, qsVar, this) == vo6Var12) {
                    return vo6Var12;
                }
                k530.f("SharedFlow never completes, this call should never return.");
                return null;
            case 13:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    g1s g1sVar = (g1s) this.j;
                    qs qsVar2 = new qs((Continuation) null, this.k, obj2, (byte) 5);
                    this.i = true;
                    if (uq50.r(g1sVar, qsVar2, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (z20) {
                    if (z20) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                sb3 sb3Var = (sb3) this.j;
                Intent intent = (Intent) this.k;
                this.i = true;
                bgu bguVar = new bgu(ozg.b(this));
                tfj.c(sb3Var.a.a(), "BindToRunningServiceUseCase", "Trying to bind to service " + intent + ", timeout in 10000s", null, 12);
                ((Context) obj2).bindService(intent, new rb3(sb3Var, bguVar), 40);
                Object objA2 = bguVar.a();
                return objA2 == vo6Var14 ? vo6Var14 : objA2;
            case 15:
                Bitmap bitmap = (Bitmap) this.k;
                hc3 hc3Var = (hc3) this.j;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    Rect rect = cd3.a;
                    gc3 gc3Var = new gc3(bitmap, cd3.s(hc3Var.b, bitmap, hc3Var.r, hc3Var.s, hc3Var.t), null, ((kz2) obj2).c);
                    this.i = true;
                    if (hc3Var.a(gc3Var, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                ol3 ol3Var = (ol3) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    rb6 rb6Var = ol3Var.p;
                    nl3 nl3Var = new nl3(ol3Var, (w4n) this.k, (ge) obj2);
                    this.i = true;
                    rb6Var.getClass();
                    zis zisVar = (zis) nl3Var.invoke();
                    if (zisVar == null || rb6.e1(rb6Var, zisVar, 0L, 0L, 3)) {
                        objO = Unit.a;
                    } else {
                        d74 d74Var = new d74(1, ozg.b(this));
                        d74Var.q();
                        nb6 nb6Var = new nb6(nl3Var, d74Var);
                        il3 il3Var = rb6Var.u;
                        cil cilVar = il3Var.a;
                        zis zisVar2 = (zis) nl3Var.invoke();
                        if (zisVar2 == null) {
                            ect ectVar = gct.c;
                            d74Var.resumeWith(Unit.a);
                        } else {
                            d74Var.i(new o1(il3Var, nb6Var, (byte) 24));
                            IntRange intRangeL = ixr.l(0, cilVar.d);
                            int i2 = intRangeL.b;
                            int i3 = intRangeL.c;
                            if (i2 <= i3) {
                                while (true) {
                                    zis zisVar3 = (zis) ((nb6) cilVar.b[i3]).a.invoke();
                                    if (zisVar3 != null) {
                                        zis zisVarF = zisVar2.f(zisVar3);
                                        if (zisVarF.equals(zisVar2)) {
                                            cilVar.b(i3 + 1, nb6Var);
                                        } else if (!zisVarF.equals(zisVar3)) {
                                            CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                            int i4 = cilVar.d - 1;
                                            if (i4 <= i3) {
                                                while (true) {
                                                    ((nb6) cilVar.b[i3]).b.cancel(cancellationException);
                                                    if (i4 != i3) {
                                                        i4++;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (i3 != i2) {
                                        i3--;
                                    } else {
                                        cilVar.b(0, nb6Var);
                                    }
                                }
                            } else {
                                cilVar.b(0, nb6Var);
                            }
                            if (!rb6Var.x) {
                                rb6Var.f1(0L);
                            }
                        }
                        objO = d74Var.o();
                        if (objO != vo6.COROUTINE_SUSPENDED) {
                            objO = Unit.a;
                        }
                    }
                    if (objO == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 17:
                uhl uhlVar2 = (uhl) this.k;
                File file = (File) this.j;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!this.i) {
                    uhlVar2.setValue(file);
                } else if (!Intrinsics.f(file, (File) uhlVar2.getValue())) {
                    ((uhl) obj2).setValue(Boolean.TRUE);
                }
                return Unit.a;
            case 18:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    qcw qcwVar = (qcw) this.j;
                    ((n7h) this.k).m(new z64(qcwVar, (byte) 0));
                    this.i = true;
                    if (((Function2) obj2).invoke(qcwVar, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 19:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                byte b9 = 1;
                if (!z24) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(ut3.N0(new bg((h0p) this.j, b9)));
                    z8 z8Var3 = new z8((SnapshotStateSet) this.k, (Function1) obj2, b4);
                    this.i = true;
                    if (ycdVarV.collect(z8Var3, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 20:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                try {
                    if (!z25) {
                        hzg.W(obj);
                        yiv yivVar = (yiv) this.k;
                        ect ectVar2 = gct.c;
                        this.j = null;
                        this.i = true;
                        if (yivVar.send(obj2, this) == vo6Var20) {
                            return vo6Var20;
                        }
                    } else {
                        if (!z25) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    fctVar = Unit.a;
                    ect ectVar3 = gct.c;
                    break;
                } catch (Throwable th) {
                    ect ectVar4 = gct.c;
                    fctVar = new fct(th);
                }
                return new sh4(!(fctVar instanceof fct) ? Unit.a : new qh4(gct.b(fctVar)));
            case 21:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                try {
                    if (!z26) {
                        hzg.W(obj);
                        ContentListFragment contentListFragment = (ContentListFragment) this.k;
                        tu4 tu4Var = (tu4) obj2;
                        ect ectVar5 = gct.c;
                        m7i lifecycle = contentListFragment.getLifecycle();
                        lifecycle.getClass();
                        k7i k7iVar = k7i.RESUMED;
                        pi9 pi9Var = pi9.a;
                        zhf zhfVar = boj.a.e;
                        boolean zIsDispatchNeeded = zhfVar.isDispatchNeeded(getContext());
                        if (zIsDispatchNeeded) {
                            e6Var = new e6(tu4Var, b3);
                            this.j = null;
                            this.i = true;
                            if (e9j.O(lifecycle, k7iVar, zIsDispatchNeeded, zhfVar, e6Var, this) == vo6Var21) {
                                return vo6Var21;
                            }
                        } else {
                            if (lifecycle.b() == k7i.DESTROYED) {
                                throw new LifecycleDestroyedException();
                            }
                            if (lifecycle.b().compareTo(k7iVar) >= 0) {
                                tu4Var.invoke();
                                Unit unit = Unit.a;
                            } else {
                                e6Var = new e6(tu4Var, b3);
                                this.j = null;
                                this.i = true;
                                if (e9j.O(lifecycle, k7iVar, zIsDispatchNeeded, zhfVar, e6Var, this) == vo6Var21) {
                                    return vo6Var21;
                                }
                            }
                        }
                    } else {
                        if (!z26) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    Unit unit2 = Unit.a;
                    ect ectVar6 = gct.c;
                } catch (Throwable unused) {
                    ect ectVar7 = gct.c;
                }
                return Unit.a;
            case 22:
                bw4 bw4Var = (bw4) obj2;
                List list = (List) this.k;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    v9 v9Var2 = bw4Var.p;
                    this.k = list;
                    this.j = v9Var2;
                    this.i = true;
                    objE6 = bw4Var.E6(this);
                    if (objE6 == vo6Var22) {
                        return vo6Var22;
                    }
                    v9Var = v9Var2;
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    v9Var = (v9) this.j;
                    hzg.W(obj);
                    objE6 = obj;
                }
                h0t h0tVar = (h0t) objE6;
                hm2 hm2Var = v9Var.a;
                list.getClass();
                List<hw4> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (hw4 hw4Var : list2) {
                    long jP = hm2Var.k.p();
                    nx10 nx10Var = hw4Var.a;
                    long j = nx10Var.a;
                    arrayList.add(new ex4(nx10Var.b, nx10Var.c, hw4Var.c.a, j, nx10Var.d, jP == j ? z4 : b7, nx10Var.f));
                    b7 = 0;
                    z4 = true;
                }
                tfg tfgVarC0 = isg.c0(arrayList);
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                        } else if (((hw4) it.next()).a.a == hm2Var.k.p()) {
                            z = true;
                        }
                    }
                }
                du4 du4Var = new du4(tfgVarC0, z);
                int size = list.size();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                for (hw4 hw4Var2 : list2) {
                    long jP2 = hm2Var.k.p();
                    nx10 nx10Var2 = hw4Var2.a;
                    long j2 = nx10Var2.a;
                    boolean z28 = jP2 == j2;
                    if (h0tVar == null || h0tVar.a != j2) {
                        i = 1;
                        z2 = false;
                    } else {
                        i = 1;
                        z2 = true;
                    }
                    boolean z29 = size == i;
                    ex4 ex4Var = new ex4(nx10Var2.b, nx10Var2.c, hw4Var2.c.a, j2, nx10Var2.d, z28, nx10Var2.f);
                    lr10 lr10Var = hw4Var2.d;
                    if (lr10Var != null) {
                        hr10 hr10VarW = a3j.w(lr10Var);
                        gr10 gr10Var = hr10VarW != null ? hr10VarW.b : null;
                        switch (gr10Var == null ? -1 : c36.a[gr10Var.ordinal()]) {
                            case 1:
                                uu5Var = new uu5(new bpy(R.string.accept));
                                break;
                            case 2:
                                uu5Var = new uu5(new bpy(R.string.follow_member));
                                break;
                            case 3:
                                vu5Var = new vu5(new bpy(R.string.unfollow), new bpy(R.string.requested));
                                uu5Var = vu5Var;
                                break;
                            case 4:
                                vu5Var = new vu5(new bpy(R.string.unfollow), new bpy(R.string.following));
                                uu5Var = vu5Var;
                                break;
                            case 5:
                                uu5Var = new su5(new bpy(R.string.unblock), new bpy(R.string.blocked));
                                break;
                            case 6:
                                vu5Var = new su5(new bpy(R.string.block_member), new bpy(R.string.block_member));
                                uu5Var = vu5Var;
                                break;
                            default:
                                uu5Var = tu5.a;
                                break;
                        }
                    } else {
                        uu5Var = tu5.a;
                    }
                    wu5 wu5Var = uu5Var;
                    boolean z30 = lr10Var != null ? lr10Var.f : false;
                    if (!z28 || z29) {
                        List list3 = hw4Var2.b;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((ww4) it2.next()).a == vw4.Remove) {
                                        z3 = true;
                                    }
                                }
                            }
                        }
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    arrayList2.add(new qw4(ex4Var, z2, wu5Var, z30, z3));
                }
                tw4 tw4Var = new tw4(isg.c0(arrayList2), pw4.ViewCollaborators);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj6 : arrayList2) {
                    if (((qw4) obj6).a.d != hm2Var.k.p()) {
                        arrayList3.add(obj6);
                    }
                }
                tw4 tw4Var2 = new tw4(isg.c0(arrayList3), pw4.TransferOwnership);
                e6x e6xVar2 = bw4Var.w;
                e6xVar2.getClass();
                e6xVar2.m(null, du4Var);
                e6x e6xVar3 = bw4Var.y;
                e6xVar3.getClass();
                e6xVar3.m(null, tw4Var);
                e6x e6xVar4 = bw4Var.A;
                e6xVar4.getClass();
                e6xVar4.m(null, tw4Var2);
                return Unit.a;
            case 23:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    gw4 gw4Var = (gw4) this.j;
                    if (!gw4Var.f) {
                        gw4Var.f = true;
                        this.i = true;
                        if (gw4Var.D6((String) this.k, (String) obj2, this) == vo6Var23) {
                            return vo6Var23;
                        }
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 24:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (z32) {
                    if (z32) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                un00 un00Var = (un00) this.j;
                tn00 tn00Var = tn00.DEFERRED;
                gw gwVar = new gw((m45) this.k, (r1p) obj2, continuation, b4);
                this.i = true;
                Object objA3 = un00Var.a(tn00Var, gwVar, this);
                return objA3 == vo6Var24 ? vo6Var24 : objA3;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z33 = this.i;
                if (!z33) {
                    hzg.W(obj);
                    fbi fbiVar = (fbi) this.j;
                    nfd nfdVar = fbiVar.g;
                    ep5 ep5Var = new ep5((ip5) this.k, (hqw) obj2, fbiVar, (Continuation) null);
                    this.i = true;
                    if (uq50.r(nfdVar, ep5Var, this) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (!z33) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z34 = this.i;
                if (!z34) {
                    hzg.W(obj);
                    ycd ycdVarB = ((fbi) this.j).b();
                    fp5 fp5Var = new fp5((Function1) this.k, (hqw) obj2, b7);
                    this.i = true;
                    Object objCollect = ycdVarB.collect(new g96(fp5Var, b6), this);
                    if (objCollect != vo6Var26) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z34) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z35 = this.i;
                if (!z35) {
                    hzg.W(obj);
                    ycd ycdVar3 = (ycd) this.j;
                    qs qsVar3 = new qs(continuation, (q3c) this.k, (s0f) obj2, b5);
                    this.i = true;
                    if (uq50.r(ycdVar3, qsVar3, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z35) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z36 = this.i;
                if (!z36) {
                    hzg.W(obj);
                    g1s g1sVar2 = (g1s) this.j;
                    qs qsVar4 = new qs(continuation, this.k, obj2, (byte) 11);
                    this.i = true;
                    if (uq50.r(g1sVar2, qsVar4, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z36) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z37 = this.i;
                if (!z37) {
                    hzg.W(obj);
                    m4w m4wVar = ((nz5) this.j).v;
                    sy5 sy5Var = new sy5((hfn) obj2, (String) this.k);
                    this.i = true;
                    if (m4wVar.emit(sy5Var, this) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z37) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(ycd ycdVar, Continuation continuation, y72 y72Var) {
        super(2, continuation);
        this.h = (byte) 9;
        this.k = ycdVar;
        this.l = y72Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(ycd ycdVar, Continuation continuation, Object obj, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(bw4 bw4Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 22;
        this.l = bw4Var;
    }
}
