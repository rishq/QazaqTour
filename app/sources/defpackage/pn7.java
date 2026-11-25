package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pn7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ yq7 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn7(yq7 yq7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        yq7 yq7Var = this.i;
        switch (b) {
            case 0:
                return new pn7(yq7Var, continuation, (byte) 0);
            case 1:
                return new pn7(yq7Var, continuation, (byte) 1);
            case 2:
                return new pn7(yq7Var, continuation, (byte) 2);
            default:
                return new pn7(yq7Var, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((pn7) create((kf7) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((pn7) create((ep7) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((pn7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((pn7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        yq7 yq7Var = this.i;
        wks wksVar = null;
        ta10 ta10Var = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yq7Var.t.c(new w((byte) 4));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yq7 yq7Var2 = this.i;
                wgw wgwVar = yq7Var2.D;
                mr4 mr4VarG = a930.G(yq7Var2);
                io6 io6Var = yq7Var2.y;
                String strC7 = yq7Var2.c7();
                ux4 ux4Var = new ux4(1, yq7Var2, yq7.class, "buildDraft", "buildDraft()Lcom/qazaqtour/byot/domain/draft/CustomRouteDraft;", 4, (byte) 2);
                wgwVar.getClass();
                io6Var.getClass();
                if (!wgwVar.c) {
                    y1x y1xVar = (y1x) wgwVar.e;
                    Continuation continuation = null;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    wgwVar.e = ln1.f0(mr4VarG, io6Var, null, new ia(wgwVar, strC7, ux4Var, continuation, (byte) 17), 2);
                }
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                sa10 sa10Var = yq7Var.u;
                x42 x42Var = sa10Var.b;
                ra10 ra10Var = (ra10) (x42Var.isEmpty() ? null : x42Var.removeLast());
                if (ra10Var != null) {
                    wksVar = ra10Var.b;
                    wksVar.invoke();
                    sa10Var.a.addLast(ra10Var.a);
                    sa10Var.b();
                }
                if (!(wksVar instanceof ol7)) {
                    yq7Var.P7();
                }
                break;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yq7 yq7Var3 = this.i;
                sa10 sa10Var2 = yq7Var3.u;
                vi7 vi7Var = new vi7(1, yq7Var3, yq7.class, "captureRedoSnapshot", "captureRedoSnapshot(Z)Lcom/qazaqtour/byot/domain/undo/Redoable;", 0, (byte) 11);
                x42 x42Var2 = sa10Var2.a;
                ta10 ta10Var2 = (ta10) (x42Var2.isEmpty() ? null : x42Var2.removeLast());
                if (ta10Var2 != null) {
                    sa10Var2.b.addLast(new ra10(ta10Var2, (wks) vi7Var.invoke(Boolean.valueOf(ta10Var2 instanceof ar7))));
                    ta10Var2.invoke();
                    sa10Var2.b();
                    ta10Var = ta10Var2;
                }
                if (!(ta10Var instanceof ar7)) {
                    yq7Var3.P7();
                }
                i77 i77Var = yq7Var3.t;
                i77Var.getClass();
                i77Var.a(new je7(i77Var, (byte) 0));
                break;
        }
        return Unit.a;
    }
}
