package defpackage;

import com.alltrails.byot.ui.CustomRouteEditorActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rd7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ CustomRouteEditorActivity j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd7(CustomRouteEditorActivity customRouteEditorActivity, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.j = customRouteEditorActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        CustomRouteEditorActivity customRouteEditorActivity = this.j;
        switch (b) {
            case 0:
                rd7 rd7Var = new rd7((byte) 0, customRouteEditorActivity, continuation);
                rd7Var.i = obj;
                return rd7Var;
            case 1:
                rd7 rd7Var2 = new rd7((byte) 1, customRouteEditorActivity, continuation);
                rd7Var2.i = obj;
                return rd7Var2;
            case 2:
                rd7 rd7Var3 = new rd7((byte) 2, customRouteEditorActivity, continuation);
                rd7Var3.i = obj;
                return rd7Var3;
            case 3:
                rd7 rd7Var4 = new rd7(customRouteEditorActivity, continuation);
                rd7Var4.i = obj;
                return rd7Var4;
            default:
                rd7 rd7Var5 = new rd7((byte) 4, customRouteEditorActivity, continuation);
                rd7Var5.i = obj;
                return rd7Var5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((rd7) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((rd7) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((rd7) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((rd7) create((irj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((rd7) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        CustomRouteEditorActivity customRouteEditorActivity = this.j;
        Continuation continuation = null;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hho hhoVar = (hho) obj2;
                if (hhoVar != null) {
                    if (hhoVar instanceof gho) {
                        gho ghoVar = (gho) hhoVar;
                        int i = CustomRouteEditorActivity.z;
                        Object value2 = customRouteEditorActivity.s.getValue();
                        value2.getClass();
                        ((car) ((baw) value2)).c(customRouteEditorActivity, ghoVar.a, (yj) customRouteEditorActivity.r.get(ghoVar.b));
                    } else if (hhoVar instanceof eho) {
                        int i2 = CustomRouteEditorActivity.z;
                        customRouteEditorActivity.v().J6(CollectionsKt.p0(customRouteEditorActivity.v().i.R3(), CollectionsKt.Q0(((eho) hhoVar).a)));
                    } else if (hhoVar instanceof fho) {
                        int i3 = CustomRouteEditorActivity.z;
                        customRouteEditorActivity.v().J6(a.c(((fho) hhoVar).a));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                h0k h0kVar = (h0k) obj2;
                if (!(h0kVar instanceof h0k)) {
                    k530.a();
                    return null;
                }
                int i4 = CustomRouteEditorActivity.z;
                customRouteEditorActivity.v().J6(h0kVar.a);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                p5v p5vVar = (p5v) obj2;
                int i5 = CustomRouteEditorActivity.z;
                if (p5vVar != null) {
                    if (p5vVar instanceof n5v) {
                        customRouteEditorActivity.u().J4(t7d.a);
                        customRouteEditorActivity.v().R6();
                    } else if (p5vVar instanceof o5v) {
                        u5v u5vVar = ((o5v) p5vVar).a;
                        if (u5vVar instanceof s5v) {
                            customRouteEditorActivity.u().J4(new m7d(((s5v) u5vVar).a.a()));
                        } else {
                            if (!(u5vVar instanceof t5v)) {
                                k530.a();
                                return null;
                            }
                            t5v t5vVar = (t5v) u5vVar;
                            customRouteEditorActivity.u().J4(new n7d(t5vVar.b, null));
                            yq7 yq7VarV = customRouteEditorActivity.v();
                            long j = t5vVar.a;
                            rie rieVar = t5vVar.c;
                            yq7VarV.getClass();
                            ln1.f0(a930.G(yq7VarV), yq7VarV.y, null, new wc1((Object) yq7VarV, (Object) rieVar, j, (Continuation) null, (byte) 3), 2);
                        }
                        customRouteEditorActivity.v().R6();
                    } else if (p5vVar instanceof m5v) {
                        customRouteEditorActivity.v().R6();
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 3:
                irj irjVar = (irj) obj2;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                rie rieVar2 = irjVar.g;
                qt8 qt8Var = irjVar.d;
                if (rieVar2 != null && qt8Var != null) {
                    double d = qt8Var.a;
                    int i6 = CustomRouteEditorActivity.z;
                    yq7 yq7VarV2 = customRouteEditorActivity.v();
                    bg7 bg7Var = new bg7(rieVar2, d);
                    yq7VarV2.getClass();
                    yq7VarV2.o2 = bg7Var;
                    n640 n640Var = yq7VarV2.I;
                    n640Var.getClass();
                    e6x e6xVar = (e6x) n640Var.f;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, rieVar2));
                    ln1.f0(a930.G(yq7VarV2), null, null, new qx5(yq7VarV2, bg7Var, continuation, (byte) 23), 3);
                }
                return Unit.a;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                eg7 eg7Var = (eg7) obj2;
                if (eg7Var != null) {
                    if (eg7Var instanceof cg7) {
                        int i7 = CustomRouteEditorActivity.z;
                        uad uadVarU = customRouteEditorActivity.u();
                        List list = ((cg7) eg7Var).a;
                        uadVarU.J4(new m7d(list));
                        uad uadVarU2 = customRouteEditorActivity.u();
                        uadVarU2.k.c(new pc4(list), "FlexMap.center_point");
                    } else if (eg7Var instanceof dg7) {
                        int i8 = CustomRouteEditorActivity.z;
                        dg7 dg7Var = (dg7) eg7Var;
                        customRouteEditorActivity.u().J4(new n7d(dg7Var.a, dg7Var.b));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rd7(byte b, CustomRouteEditorActivity customRouteEditorActivity, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = customRouteEditorActivity;
    }
}
