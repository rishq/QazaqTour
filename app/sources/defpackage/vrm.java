package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vrm extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ dsm j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vrm(dsm dsmVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = dsmVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        dsm dsmVar = this.j;
        switch (b) {
            case 0:
                return new vrm(dsmVar, continuation, (byte) 0);
            case 1:
                return new vrm(dsmVar, continuation, (byte) 1);
            case 2:
                return new vrm(dsmVar, continuation, (byte) 2);
            case 3:
                return new vrm(dsmVar, continuation, (byte) 3);
            case 4:
                return new vrm(dsmVar, continuation, (byte) 4);
            case 5:
                return new vrm(dsmVar, continuation, (byte) 5);
            default:
                return new vrm(dsmVar, continuation, (byte) 6);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((vrm) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 3;
        dsm dsmVar = this.j;
        byte b3 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    a aVar = dsmVar.h;
                    ycd ycdVarV = j740.v(new nfd(new ubk(aVar.E6(), (byte) 18), aVar.E1.u(), new e6m(b2, continuation, b2)));
                    urm urmVar = new urm(dsmVar, (byte) 0);
                    this.i = true;
                    if (ycdVarV.collect(urmVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ycd ycdVar = dsmVar.h.S1;
                    urm urmVar2 = new urm(dsmVar, b3);
                    this.i = true;
                    if (ycdVar.collect(urmVar2, this) == vo6Var2) {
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
                if (z3) {
                    if (z3) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                w8b w8bVar = new w8b(dsmVar.h.a2, (byte) 3);
                this.i = true;
                Object objM = cn3.M(w8bVar, this);
                return objM == vo6Var3 ? vo6Var3 : objM;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vrm vrmVar = new vrm(dsmVar, continuation, (byte) 2);
                this.i = true;
                Object objZ = isi.Z(5000L, vrmVar, this);
                return objZ == vo6Var4 ? vo6Var4 : objZ;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    nhf nhfVar = dsmVar.l;
                    this.i = true;
                    if (nhfVar.a(this) == vo6Var5) {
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
                    ubk ubkVar = new ubk(dsmVar.h.E6(), (byte) 28);
                    this.i = true;
                    obj = cn3.O(ubkVar, this);
                    if (obj == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                ypm ypmVar = (ypm) obj;
                if (ypmVar != null) {
                    return Boolean.valueOf(ypmVar.e);
                }
                return null;
            default:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (z7) {
                    if (z7) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                vrm vrmVar2 = new vrm(dsmVar, continuation, (byte) 5);
                this.i = true;
                Object objZ2 = isi.Z(5000L, vrmVar2, this);
                return objZ2 == vo6Var7 ? vo6Var7 : objZ2;
        }
    }
}
