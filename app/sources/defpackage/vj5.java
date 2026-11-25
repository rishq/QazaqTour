package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vj5 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj5(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 3;
        switch (this.h) {
            case 0:
                return new vj5(this.i, (Continuation) obj3, (byte) 0).invokeSuspend(Unit.a);
            case 1:
                ((Boolean) obj).getClass();
                vj5 vj5Var = new vj5((int) b, (Continuation) obj3, (byte) 1);
                vj5Var.i = (s5w) obj2;
                return vj5Var.invokeSuspend(Unit.a);
            case 2:
                vj5 vj5Var2 = new vj5((int) b, (Continuation) obj3, (byte) 2);
                vj5Var2.i = (ujx) obj2;
                return vj5Var2.invokeSuspend(Unit.a);
            case 3:
                return new vj5((xzg) this.i, (Continuation) obj3, b).invokeSuspend(Unit.a);
            case 4:
                vj5 vj5Var3 = new vj5((int) b, (Continuation) obj3, (byte) 4);
                vj5Var3.i = (MapView) obj2;
                return vj5Var3.invokeSuspend(Unit.a);
            case 5:
                return new vj5(this.i, (Continuation) obj3, (byte) 5).invokeSuspend(Unit.a);
            case 6:
                ((Number) obj2).intValue();
                vj5 vj5Var4 = new vj5((int) b, (Continuation) obj3, (byte) 6);
                vj5Var4.i = (tz00) obj;
                return vj5Var4.invokeSuspend(Unit.a);
            case 7:
                ((Number) obj2).intValue();
                vj5 vj5Var5 = new vj5((int) b, (Continuation) obj3, (byte) 7);
                vj5Var5.i = (ino) obj;
                return vj5Var5.invokeSuspend(Unit.a);
            case 8:
                vj5 vj5Var6 = new vj5((int) b, (Continuation) obj3, (byte) 8);
                vj5Var6.i = (dez) obj;
                return vj5Var6.invokeSuspend(Unit.a);
            default:
                vj5 vj5Var7 = new vj5((int) b, (Continuation) obj3, (byte) 9);
                vj5Var7.i = (p0p) obj;
                return vj5Var7.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((zks) this.i).b = true;
                return Unit.a;
            case 1:
                s5w s5wVar = (s5w) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return qej.W(s5wVar.f);
            case 2:
                ujx ujxVar = (ujx) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ujxVar;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xzg) this.i).e.decrementAndGet();
                return Unit.a;
            case 4:
                MapView mapView = (MapView) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mapView.getMapboxMapDeprecated().setDebug(igk.a, true);
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 6:
                tz00 tz00Var = (tz00) this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return tz00Var;
            case 7:
                ino inoVar = (ino) this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return inoVar;
            case 8:
                dez dezVar = (dez) this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return dezVar;
            default:
                p0p p0pVar = (p0p) this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return p0pVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj5(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
