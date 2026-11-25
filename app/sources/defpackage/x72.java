package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.qazaqtour.qazaqtour.ui.parks.b;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x72 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public int j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x72(int i, Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = i;
        this.k = obj;
        this.l = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new x72(this.k, this.j, obj2, continuation, (byte) 0);
            case 1:
                x72 x72Var = new x72((m53) obj2, this.j, continuation);
                x72Var.k = obj;
                return x72Var;
            case 2:
                return new x72(this.k, obj2, this.j, continuation, (byte) 2);
            case 3:
                return new x72(this.k, obj2, this.j, continuation, (byte) 3);
            case 4:
                return new x72(this.j, this.k, obj2, continuation, (byte) 4);
            case 5:
                return new x72(this.j, this.k, obj2, continuation, (byte) 5);
            case 6:
                return new x72(this.k, obj2, this.j, continuation, (byte) 6);
            case 7:
                return new x72((gyi) obj2, continuation);
            case 8:
                return new x72(this.k, obj2, this.j, continuation, (byte) 8);
            case 9:
                return new x72(this.k, this.j, obj2, continuation, (byte) 9);
            case 10:
                return new x72(this.k, this.j, obj2, continuation, (byte) 10);
            default:
                return new x72(this.j, this.k, obj2, continuation, (byte) 11);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((x72) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((x72) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0365  */
    /* JADX WARN: Code duplicated, block: B:154:0x0399  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:174:0x03d3  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        hf7 hf7Var;
        r0u r0uVar;
        r0u r0uVar2;
        hz0 hz0Var;
        Object objM;
        int i;
        Object obj2;
        Object objValueOf;
        byte b = this.h;
        Object obj3 = this.l;
        byte b2 = 1;
        Unit unit = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                y72 y72Var = (y72) this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    if (y72Var.i.get() == this.j) {
                        this.i = true;
                        if (y72Var.h.a((p0p) obj3, this) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                m53 m53Var = (m53) obj3;
                acr acrVar = (acr) this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    l53 l53Var = new l53(acrVar, m53Var);
                    int i2 = this.j;
                    SensorManager sensorManager = m53Var.a;
                    Sensor sensor = m53Var.c;
                    if (sensor != null) {
                        sensorManager.registerListener(l53Var, sensor, i2);
                    } else {
                        Sensor sensor2 = m53Var.d;
                        if (sensor2 != null) {
                            sensorManager.registerListener(l53Var, sensor2, i2);
                        }
                        Sensor sensor3 = m53Var.e;
                        if (sensor3 != null) {
                            sensorManager.registerListener(l53Var, sensor3, i2);
                        }
                    }
                    pb pbVar = new pb(m53Var, l53Var, (byte) 19);
                    this.k = null;
                    this.i = true;
                    if (hzg.f(acrVar, pbVar, this) == vo6Var2) {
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
                    Float f = new Float(Intrinsics.f((Boolean) this.k, Boolean.TRUE) ? 0.0f : 1.0f);
                    j210 j210VarO0 = uq50.o0(this.j, 0, wx9.a, 2);
                    this.i = true;
                    if (hb1.b((hb1) obj3, f, j210VarO0, null, this, 12) == vo6Var3) {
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
                yq7 yq7Var = (yq7) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    bfl bflVar = (bfl) yq7Var.N.o.getValue();
                    Integer num = bflVar.g;
                    tfg tfgVar = bflVar.a;
                    int iIntValue = num != null ? num.intValue() : -1;
                    Object[] objArr3 = iIntValue >= 0 && bflVar.e;
                    b1u b1uVar = (b1u) obj3;
                    int i3 = this.j;
                    int size = yq7Var.Z6().a.b.size();
                    if (objArr3 == true) {
                        tfgVar.getClass();
                        r0u r0uVar3 = (r0u) CollectionsKt.W(iIntValue, tfgVar);
                        r0u r0uVar4 = (r0u) CollectionsKt.W(iIntValue + 1, tfgVar);
                        if (r0uVar3 == null || r0uVar4 == null || r0uVar3.g || r0uVar3.d.isEmpty() || r0uVar4.d.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    if (objArr3 == true) {
                        tfgVar.getClass();
                        r0u r0uVar5 = (r0u) CollectionsKt.W(iIntValue, tfgVar);
                        r0u r0uVar6 = (r0u) CollectionsKt.W(iIntValue - 1, tfgVar);
                        if (r0uVar5 == null || r0uVar6 == null || r0uVar6.g || r0uVar5.d.isEmpty() || r0uVar6.d.isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                    }
                    if (objArr3 == true) {
                        tfgVar.getClass();
                        if ((iIntValue < tfgVar.size() - 1 && (r0uVar2 = (r0u) CollectionsKt.W(iIntValue, tfgVar)) != null) ? r0uVar2.g : false) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    if (objArr3 == true) {
                        tfgVar.getClass();
                        if ((iIntValue > 0 && (r0uVar = (r0u) CollectionsKt.W(iIntValue - 1, tfgVar)) != null) ? r0uVar.g : false) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                    this.i = true;
                    e6x e6xVar = (e6x) yq7Var.c.i;
                    while (true) {
                        Object value = e6xVar.getValue();
                        if ((b1uVar instanceof w0u) || (b1uVar instanceof x0u)) {
                            hf7Var = hf7.Default;
                        } else if (b1uVar instanceof y0u) {
                            hf7Var = hf7.End;
                        } else if (b1uVar instanceof z0u) {
                            hf7Var = hf7.OutAndBack;
                        } else if (b1uVar instanceof a1u) {
                            hf7Var = hf7.Start;
                        } else {
                            k530.a();
                        }
                        if (e6xVar.k(value, new jf7(i3, hf7Var, size, b1uVar.c(), z, z2, z3, z4))) {
                            unit = Unit.a;
                        }
                    }
                    if (unit == vo6Var4) {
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
                int i4 = this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                if (!z9) {
                    hzg.W(obj);
                    y.a("DebugNotificationGroupManager", "Adding debug notification for " + i4 + " to update batcher");
                    uqh uqhVar = ((dg8) this.k).d;
                    this.i = true;
                    if (ln1.f0(uqhVar.e, null, null, new ov4((Object) uqhVar, (Object) new Integer(i4), obj3, (Continuation) null, (byte) 3), 3) == vo6Var5) {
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
                int i5 = this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z10 = this.i;
                if (!z10) {
                    hzg.W(obj);
                    y.a("DownloadNotificationGroupManager", "Adding notification for " + i5 + " to update batcher");
                    uqh uqhVar2 = ((ym9) this.k).d;
                    this.i = true;
                    if (ln1.f0(uqhVar2.e, null, null, new ov4((Object) uqhVar2, (Object) new Integer(i5), obj3, (Continuation) null, (byte) 3), 3) == vo6Var6) {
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
                String str = (String) obj3;
                uad uadVar = (uad) this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z11 = this.i;
                if (!z11) {
                    hzg.W(obj);
                    long j = uad.s;
                    this.i = true;
                    if (cn1.J(j, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z11) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Integer num2 = (Integer) uadVar.r.get(str);
                int i6 = this.j;
                if (num2 != null && num2.intValue() == i6) {
                    uadVar.J4(new k8d(str, false));
                }
                return Unit.a;
            case 7:
                gyi gyiVar = (gyi) obj3;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z12 = this.i;
                if (!z12) {
                    hzg.W(obj);
                    hz0Var = gyiVar.l;
                    int i7 = !(gyiVar.w.b.getValue() instanceof sfm) ? 1 : 0;
                    nfd nfdVarA = gyiVar.c.a();
                    this.k = hz0Var;
                    this.j = i7;
                    this.i = true;
                    objM = cn3.M(nfdVarA, this);
                    if (objM == vo6Var8) {
                        return vo6Var8;
                    }
                    i = i7;
                } else {
                    if (!z12) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = this.j;
                    hz0Var = (hz0) this.k;
                    hzg.W(obj);
                    objM = obj;
                }
                boolean zA = ((vfm) objM).a();
                axi axiVar = new axi(zA ? cd0.ActiveRecording : cd0.BeforeRecording, i != 0, sk0.Collapsed, ((Boolean) gyiVar.p.b.getValue()).booleanValue());
                hz0Var.getClass();
                hz0Var.b(axiVar);
                return Unit.a;
            case 8:
                j7v j7vVar = (j7v) obj3;
                y3v y3vVar = j7vVar.a;
                p5j p5jVar = (p5j) this.k;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z13 = this.i;
                if (!z13) {
                    hzg.W(obj);
                    e5j e5jVar = p5jVar.e;
                    this.i = true;
                    Object objA = ((m3v) e5jVar).a(y3vVar, this);
                    if (objA == vo6Var9) {
                        return vo6Var9;
                    }
                    obj2 = objA;
                } else {
                    if (!z13) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    obj2 = ((gct) obj).b;
                }
                int i8 = this.j;
                Throwable thB = gct.b(obj2);
                if (thB == null) {
                    yob yobVar = (yob) obj2;
                    boolean z14 = j7vVar.b;
                    x1v x1vVar = p5jVar.d;
                    String str2 = ((p2v) p5jVar.k.b.getValue()).b;
                    es0 es0Var = es0.LocationFeed;
                    ks0 ks0Var = z14 ? ks0.Recent : ks0.SearchSuggestion;
                    String objectId = yobVar.getObjectId();
                    w1v w1vVar = x1v.b;
                    x1vVar.b(str2, es0Var, ks0Var, i8, yobVar, objectId, null, null);
                    ln1.f0(a930.G(p5jVar), null, null, new lki((Object) p5jVar, (Object) y3vVar, (Continuation) (objArr2 == true ? 1 : 0), (byte) 11), 3);
                    dl20 dl20Var = p5jVar.c;
                    dl20Var.getClass();
                    b5j b5jVar = new b5j(yobVar.getObjectId());
                    qxa qxaVar = dl20Var.c;
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(b5jVar);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) b5jVar, (Continuation) (objArr == true ? 1 : 0), (byte) 29), 3);
                } else {
                    y.b("LocalFeedSearchViewModel", "Problem loading search result", thB);
                }
                return Unit.a;
            case 9:
                n6z n6zVar = (n6z) obj3;
                b bVar = (b) this.k;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    this.i = true;
                    objValueOf = Boolean.valueOf(bVar.l.isConnected());
                    if (objValueOf == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objValueOf = obj;
                }
                if (((Boolean) objValueOf).booleanValue()) {
                    ln1.f0(a930.G(bVar), null, null, new qcm((Object) bVar, (Continuation) null, (Object) bVar, (Object) n6zVar, (byte) 26), 3);
                    bVar.h.a.b(new a8p(new Long(this.j), ij0.ParkPage, String.valueOf(bVar.C6()), String.valueOf(n6zVar.b)));
                }
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    ycd ycdVarT = o41.t(ut3.N0(new bg((h0p) this.k, (byte) 12)), 100L);
                    hxx hxxVar = new hxx(this.j, (Function1) obj3, null);
                    this.i = true;
                    if (uq50.r(ycdVarT, hxxVar, this) == vo6Var11) {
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
            default:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    int i9 = this.j;
                    if (i9 == -1) {
                        return Unit.a;
                    }
                    zks zksVar = new zks();
                    cgu cguVarN0 = ut3.N0(new nxs((e1i) this.k, i9, b2));
                    il10 il10Var = new il10(zksVar, (Function1) obj3, (byte) 1);
                    this.i = true;
                    if (cguVarN0.collect(il10Var, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x72(m53 m53Var, int i, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.l = m53Var;
        this.j = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x72(gyi gyiVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 7;
        this.l = gyiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x72(Object obj, int i, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = i;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x72(Object obj, Object obj2, int i, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.j = i;
    }
}
