package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u5m extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ s6m j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u5m(Continuation continuation, s6m s6mVar, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = s6mVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        s6m s6mVar = this.j;
        switch (b) {
            case 0:
                u5m u5mVar = new u5m(continuation, s6mVar, (byte) 0);
                u5mVar.i = obj;
                return u5mVar;
            case 1:
                u5m u5mVar2 = new u5m(continuation, s6mVar, (byte) 1);
                u5mVar2.i = obj;
                return u5mVar2;
            case 2:
                u5m u5mVar3 = new u5m(continuation, s6mVar, (byte) 2);
                u5mVar3.i = obj;
                return u5mVar3;
            default:
                u5m u5mVar4 = new u5m(continuation, s6mVar, (byte) 3);
                u5mVar4.i = obj;
                return u5mVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((u5m) create(obj, continuation)).invokeSuspend(Unit.a);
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
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object[] objArr = 0;
        s6m s6mVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ddk ddkVar = (ddk) obj2;
                a aVar = s6mVar.e;
                aVar.getClass();
                ddkVar.getClass();
                if (ddkVar instanceof bdk) {
                    tfj.b(aVar.W.a(), "NavigatorFragmentViewModel", "onMapLoadError: " + ddkVar, null, 12);
                    vo5 vo5Var = aVar.A;
                    ej3 ej3Var = aVar.e2;
                    qbw qbwVar = ((bdk) ddkVar).a;
                    vo5Var.getClass();
                    if (ej3Var != null ? bb20.E0(qbwVar).intersects(s7j.O(ej3Var), false) : false) {
                        ln1.f0(a930.G(aVar), null, null, new ddm(aVar, objArr == true ? 1 : 0, (byte) 21), 3);
                    }
                }
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                gp5 gp5Var = (gp5) obj2;
                s6mVar.B.l(gp5Var != null ? gp5Var.e : null);
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                s6mVar.f.R(new qkm((ukm) obj2));
                break;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i43 i43Var = (i43) obj2;
                if (((ypm) s6mVar.e.E6().getValue()).b.q) {
                    k50 k50Var = y50.Companion;
                    String layerUid = i43Var.getLayerUid();
                    k50Var.getClass();
                    y50 y50VarB = k50.b(layerUid);
                    if (y50VarB != null) {
                        chm chmVar = s6mVar.o;
                        chmVar.getClass();
                        chmVar.b.setValue(chmVar, chm.c[0], y50VarB.getLayerUid());
                    }
                }
                break;
        }
        return Unit.a;
    }
}
