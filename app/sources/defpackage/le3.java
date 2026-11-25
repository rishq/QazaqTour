package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.community.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import com.alltrails.alltrails.community.page.CommunityActivity;
import com.alltrails.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.alltrails.shared.device.integration.ui.settings.ConnectedDeviceSettingsFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class le3 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ le3(ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                le3 le3Var = new le3((ftg) obj2, continuation, (byte) 0);
                le3Var.j = obj;
                return le3Var;
            case 1:
                return new le3(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new le3(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new le3(this.j, obj2, continuation, (byte) 3);
            case 4:
                le3 le3Var2 = new le3((xs4) obj2, continuation, (byte) 4);
                le3Var2.j = obj;
                return le3Var2;
            case 5:
                return new le3(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new le3(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new le3(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new le3(this.j, obj2, continuation, (byte) 8);
            case 9:
                le3 le3Var3 = new le3((jh4) obj2, continuation, (byte) 9);
                le3Var3.j = obj;
                return le3Var3;
            case 10:
                return new le3(this.j, obj2, continuation, (byte) 10);
            case 11:
                return new le3((ycd) this.j, continuation, obj2, (byte) 11);
            case 12:
                return new le3(this.j, obj2, continuation, (byte) 12);
            case 13:
                return new le3((ycd) this.j, continuation, (CollaboratorsDrawerFragment) obj2, HttpConstants.CR);
            case 14:
                return new le3(this.j, obj2, continuation, (byte) 14);
            case 15:
                return new le3((ycd) this.j, continuation, obj2, (byte) 15);
            case 16:
                return new le3((ycd) this.j, continuation, obj2, (byte) 16);
            case 17:
                return new le3((ycd) this.j, continuation, obj2, (byte) 17);
            case 18:
                return new le3(this.j, obj2, continuation, (byte) 18);
            case 19:
                return new le3((wj5) obj2, continuation, (byte) 19);
            case 20:
                return new le3(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new le3(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new le3((ycd) this.j, continuation, obj2, (byte) 22);
            case 23:
                return new le3((ycd) this.j, continuation, obj2, (byte) 23);
            case 24:
                return new le3((ycd) this.j, continuation, obj2, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new le3((ycd) this.j, continuation, obj2, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new le3((ycd) this.j, continuation, obj2, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new le3((ycd) this.j, continuation, obj2, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new le3((ycd) this.j, continuation, obj2, (byte) 28);
            default:
                return new le3(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((le3) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((le3) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((le3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:149:0x02df  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e9  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        lj1 lj1Var;
        Object obj2;
        dl20 dl20Var;
        Object y95Var;
        qxa qxaVar;
        zks zksVar;
        xd5 xd5VarK;
        byte b = this.h;
        byte b2 = 24;
        byte b3 = 29;
        byte b4 = 2;
        byte b5 = 0;
        Object obj3 = this.k;
        byte b6 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                ftg ftgVar = (ftg) obj3;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    gri griVar = new gri((no6) ftgVar.c, ((to6) this.j).getCoroutineContext());
                    lfc lfcVar = (lfc) ftgVar.d;
                    this.i = true;
                    if (lfcVar.invoke(griVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((in3) ftgVar.f).invoke();
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    td8 td8Var = ((rk3) this.j).d;
                    this.i = true;
                    ln1.f0(td8Var.c, null, null, new sd8(td8Var, continuation, b5), 3);
                    Object objEmit = td8Var.e.emit((xgg) obj3, this);
                    if (objEmit != vo6Var2) {
                        objEmit = Unit.a;
                    }
                    if (objEmit == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    hl3 hl3Var = (hl3) this.j;
                    hw hwVar = new hw((zis) obj3, (byte) 10);
                    this.i = true;
                    if (cb60.v(hl3Var, hwVar, this) == vo6Var3) {
                        return vo6Var3;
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
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    if (cb60.v((ol3) this.j, (ga) obj3, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    add addVar = (add) this.j;
                    cls clsVar = new cls();
                    clsVar.b = Level.ALL_INT;
                    oed oedVar = new oed((whx) ((xs4) obj3).f, new tr1(b4, continuation, b4), b5);
                    yu3 yu3Var = new yu3(clsVar, addVar);
                    this.i = true;
                    if (oedVar.collect(yu3Var, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.j;
                    w8 w8Var = new w8((xs4) obj3, (byte) 17);
                    this.i = true;
                    Object objCollect = ycdVar.collect(new yu3(w8Var, new cls()), this);
                    if (objCollect != vo6Var6) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                String str = (String) obj3;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    mq50 mq50Var = (mq50) this.j;
                    this.i = true;
                    obj = mq50Var.l(str, this);
                    if (obj == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                File file = (File) obj;
                if (file != null) {
                    file.delete();
                } else {
                    y.h("CameraFileManager", "File not found: " + str);
                }
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    lg4 lg4Var = (lg4) this.j;
                    m4w m4wVar = lg4Var.h;
                    kg4 kg4Var = lg4Var.c;
                    ws10 ws10Var = lg4Var.f.a.k;
                    ws10Var.getClass();
                    kg4Var.getClass();
                    i5o i5oVar = new i5o(ws10Var.p(), (ngv) obj3, kg4Var.a);
                    this.i = true;
                    if (m4wVar.emit(i5oVar, this) == vo6Var8) {
                        return vo6Var8;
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
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    lg4 lg4Var2 = (lg4) this.j;
                    m4w m4wVar2 = lg4Var2.h;
                    kg4 kg4Var2 = lg4Var2.c;
                    kg4Var2.getClass();
                    q6o q6oVar = new q6o((z8v) obj3, kg4Var2.a);
                    this.i = true;
                    if (m4wVar2.emit(q6oVar, this) == vo6Var9) {
                        return vo6Var9;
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
                add addVar2 = (add) this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (((jh4) obj3).k(addVar2, this) == vo6Var10) {
                        return vo6Var10;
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
                j2t j2tVar = (j2t) obj3;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    hja hjaVar = (hja) ((i550) this.j).c;
                    i2t i2tVar = j2tVar.a;
                    i2tVar.getClass();
                    int i = k2t.d[i2tVar.ordinal()];
                    if (i == 1) {
                        lj1Var = lj1.Retention30;
                    } else if (i == 2) {
                        lj1Var = lj1.Rei;
                    } else {
                        k530.a();
                    }
                    dja djaVar = new dja(lj1Var, qri.X(j2tVar.b));
                    this.i = true;
                    Object objA = hjaVar.a(djaVar, this);
                    return objA == vo6Var11 ? vo6Var11 : objA;
                }
                if (z11) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    ycd ycdVar2 = (ycd) this.j;
                    fl flVar = new fl(continuation, obj3, (byte) 20);
                    this.i = true;
                    if (uq50.r(ycdVar2, flVar, this) == vo6Var12) {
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
                j020 j020Var = (j020) obj3;
                bw4 bw4Var = (bw4) this.j;
                dl20 dl20Var2 = bw4Var.c;
                e6x e6xVar = bw4Var.C;
                e6x e6xVar2 = bw4Var.u;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    e6xVar2.getClass();
                    e6xVar2.m(null, iu4.a);
                    e6xVar.getClass();
                    e6xVar.m(null, lu4.a);
                    long jB = j020Var.b();
                    m0h m0hVar = bw4Var.j;
                    this.i = true;
                    obj = m0hVar.b(jB, this);
                    if (obj == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                i0h i0hVar = (i0h) obj;
                if (i0hVar instanceof h0h) {
                    String name = j020Var.getName();
                    String str2 = ((h0h) i0hVar).a;
                    name.getClass();
                    c4w c4wVar = new c4w(name, str2);
                    dl20Var2.getClass();
                    hv4 hv4Var = new hv4(c4wVar, j020Var.b());
                    qxa qxaVar2 = dl20Var2.c;
                    if (qxaVar2 != null) {
                        ((p8b) qxaVar2).b(hv4Var);
                    }
                    ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, hv4Var, continuation, b3), 3);
                } else {
                    if (!Intrinsics.f(i0hVar, g0h.a)) {
                        k530.a();
                        return null;
                    }
                    dl20Var2.getClass();
                    iv4 iv4Var = new iv4(ss00.InviteError);
                    qxa qxaVar3 = dl20Var2.c;
                    if (qxaVar3 != null) {
                        ((p8b) qxaVar3).b(iv4Var);
                    }
                    ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, iv4Var, continuation, b3), 3);
                }
                e6xVar2.getClass();
                e6xVar2.m(null, ju4.a);
                e6xVar.getClass();
                e6xVar.m(null, mu4.a);
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (!z14) {
                    hzg.W(obj);
                    ycd ycdVar3 = (ycd) this.j;
                    fl flVar2 = new fl(continuation, obj3, (byte) 22);
                    this.i = true;
                    if (uq50.r(ycdVar3, flVar2, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (z15) {
                    if (z15) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                m45 m45Var = (m45) this.j;
                bvt bvtVar = (bvt) m45Var.e;
                p1 p1Var = new p1(m45Var, (r1p) obj3, continuation, b2);
                this.i = true;
                Object objY = bvtVar.y(true, p1Var, this);
                return objY == vo6Var15 ? vo6Var15 : objY;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    ycd ycdVar4 = (ycd) this.j;
                    fl flVar3 = new fl(continuation, (CommunityActivity) obj3, b2);
                    this.i = true;
                    if (uq50.r(ycdVar4, flVar3, this) == vo6Var16) {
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
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    ycd ycdVar5 = (ycd) this.j;
                    x65 x65Var = new x65(b5, (CommunityFeedPagesFragment) obj3, continuation);
                    this.i = true;
                    if (uq50.r(ycdVar5, x65Var, this) == vo6Var17) {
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
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    cgu cguVar = (cgu) this.j;
                    x65 x65Var2 = new x65(b6, (CommunityFeedPagesFragment) obj3, continuation);
                    this.i = true;
                    if (uq50.r(cguVar, x65Var2, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                la5 la5Var = (la5) obj3;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    String string = StringsKt.r0((String) this.j).toString();
                    boolean zT = StringsKt.T(string);
                    obj2 = kwq.a;
                    if (!zT) {
                        this.i = true;
                        String str3 = (String) la5Var.k.getValue();
                        obj = str3 == null ? obj2 : la5Var.f.v(str3, string, this);
                        if (obj == vo6Var19) {
                            return vo6Var19;
                        }
                    }
                    la5Var.c.I4(new nb4(obj2, (Object) la5Var, (byte) 7));
                    dl20Var = la5Var.d;
                    dl20Var.getClass();
                    if (obj2 != null) {
                        if (obj2 instanceof lwq) {
                            y95Var = new y95(((lwq) obj2).a);
                        } else if (obj2 instanceof kwq) {
                            y95Var = x95.a;
                        }
                        qxaVar = dl20Var.c;
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(y95Var);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, y95Var, continuation, b3), 3);
                        return Unit.a;
                    }
                    k530.a();
                    return null;
                }
                if (!z19) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                obj2 = (mwq) obj;
                la5Var.c.I4(new nb4(obj2, (Object) la5Var, (byte) 7));
                dl20Var = la5Var.d;
                dl20Var.getClass();
                if (obj2 != null) {
                    if (obj2 instanceof lwq) {
                        y95Var = new y95(((lwq) obj2).a);
                    } else if (obj2 instanceof kwq) {
                        y95Var = x95.a;
                    }
                    qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(y95Var);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, y95Var, continuation, b3), 3);
                    return Unit.a;
                }
                k530.a();
                return null;
            case 19:
                wj5 wj5Var = (wj5) obj3;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    if (wj5Var.q()) {
                        zks zksVar2 = new zks();
                        Function2 function2 = wj5Var.d;
                        sm3 sm3Var = wj5Var.e;
                        sm3Var.getClass();
                        xdd xddVar = new xdd(j740.t(sm3Var), new vj5(zksVar2, continuation, b5), (byte) 0);
                        this.j = zksVar2;
                        this.i = true;
                        if (function2.invoke(xddVar, this) == vo6Var20) {
                            return vo6Var20;
                        }
                        zksVar = zksVar2;
                    }
                    return Unit.a;
                }
                if (!z20) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zksVar = (zks) this.j;
                hzg.W(obj);
                if (!zksVar.b) {
                    k530.f("You must collect the progress flow");
                    return null;
                }
                return Unit.a;
            case 20:
                yj5 yj5Var = (yj5) this.j;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    q0g q0gVar = yj5Var.f;
                    this.i = true;
                    Object objB = q0gVar.b(0.0f - q0gVar.b, this);
                    if (objB != vo6Var21) {
                        objB = Unit.a;
                    }
                    if (objB == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (!z21) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ((nqw) ((uhl) yj5Var.c.b)).setValue(Boolean.FALSE);
                ((Runnable) obj3).run();
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    kn5 kn5Var = (kn5) this.j;
                    e6x e6xVar3 = kn5Var.c;
                    z8 z8Var = new z8(kn5Var, (mr4) obj3, (byte) 19);
                    this.i = true;
                    if (e6xVar3.collect(z8Var, this) == vo6Var22) {
                        return vo6Var22;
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
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    ycd ycdVar6 = (ycd) this.j;
                    fl flVar4 = new fl(continuation, obj3, (byte) 27);
                    this.i = true;
                    if (uq50.r(ycdVar6, flVar4, this) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    ycd ycdVar7 = (ycd) this.j;
                    fl flVar5 = new fl(continuation, obj3, (byte) 28);
                    this.i = true;
                    if (uq50.r(ycdVar7, flVar5, this) == vo6Var24) {
                        return vo6Var24;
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
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    ycd ycdVar8 = (ycd) this.j;
                    yw5 yw5Var = new yw5(continuation, (s0f) obj3, b5);
                    this.i = true;
                    if (uq50.r(ycdVar8, yw5Var, this) == vo6Var25) {
                        return vo6Var25;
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
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    ku5 ku5Var = (ku5) this.j;
                    yw5 yw5Var2 = new yw5(continuation, (s0f) obj3, b6);
                    this.i = true;
                    if (uq50.r(ku5Var, yw5Var2, this) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    nw3 nw3Var = (nw3) this.j;
                    yw5 yw5Var3 = new yw5(continuation, (s0f) obj3, b4);
                    this.i = true;
                    if (uq50.r(nw3Var, yw5Var3, this) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    ycd ycdVar9 = (ycd) this.j;
                    qx5 qx5Var = new qx5(continuation, (ConnectSuggestionsFragment) obj3, b5);
                    this.i = true;
                    if (uq50.r(ycdVar9, qx5Var, this) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                boolean z29 = this.i;
                if (!z29) {
                    hzg.W(obj);
                    m4w m4wVar3 = (m4w) this.j;
                    qx5 qx5Var2 = new qx5(continuation, (ConnectedDeviceSettingsFragment) obj3, b4);
                    this.i = true;
                    if (uq50.r(m4wVar3, qx5Var2, this) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (!z29) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    o16 o16Var = (o16) this.j;
                    u96 u96Var = (u96) obj3;
                    o16Var.getClass();
                    u96Var.getClass();
                    if (u96Var.getContacts().isEmpty() && u96Var.getPersonal().getUris().isEmpty()) {
                        xd5VarK = new ie5(new q2((byte) 9, false), b5);
                    } else {
                        o16Var.f.g(z36.c);
                        xd5VarK = o16Var.a.putContactBook(o16Var.b(), u96Var).f(new l16(o16Var, (byte) 0)).k(o16Var.c);
                    }
                    this.i = true;
                    if (p45.m(xd5VarK, this) == vo6Var30) {
                        return vo6Var30;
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
    public /* synthetic */ le3(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ le3(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
