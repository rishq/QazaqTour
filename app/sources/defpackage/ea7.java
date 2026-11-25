package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ea7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ka7 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea7(ka7 ka7Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ka7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ka7 ka7Var = this.j;
        switch (b) {
            case 0:
                ea7 ea7Var = new ea7(ka7Var, continuation, (byte) 0);
                ea7Var.i = obj;
                return ea7Var;
            default:
                ea7 ea7Var2 = new ea7(ka7Var, continuation, (byte) 1);
                ea7Var2.i = obj;
                return ea7Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ea7) create((tz00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ea7) create((i1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        iym p89Var;
        Object n89Var;
        Object value2;
        byte b = this.h;
        ka7 ka7Var = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                tz00 tz00Var = (tz00) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pm9 pm9Var = (pm9) tz00Var.b;
                boolean zBooleanValue = ((Boolean) tz00Var.c).booleanValue();
                boolean zBooleanValue2 = ((Boolean) tz00Var.d).booleanValue();
                h40 h40Var = ka7Var.H;
                vn9 vn9Var = pm9Var.b;
                h40Var.getClass();
                vn9Var.getClass();
                k77 k77Var = ka7Var.c;
                k77Var.getClass();
                dx8 dx8Var = dx8.r;
                e6x e6xVar = k77Var.a;
                do {
                    value = e6xVar.getValue();
                    if (vn9Var instanceof un9) {
                        n89Var = m89.a;
                    } else {
                        boolean z = vn9Var instanceof pn9;
                        a9g a9gVar = a9g.b;
                        if (z) {
                            mx8 mx8Var = mx8.a;
                            p89Var = new p89(R.string.downloaded, dx8Var, a9gVar, false, true);
                        } else if (vn9Var instanceof rn9) {
                            float f = ((rn9) vn9Var).a;
                            mx8 mx8Var2 = mx8.a;
                            p89Var = new q89(f);
                        } else if (vn9Var instanceof sn9) {
                            mx8 mx8Var3 = mx8.a;
                            p89Var = new q89(0.0f);
                        } else {
                            boolean z2 = zBooleanValue || !zBooleanValue2;
                            mx8 mx8Var4 = mx8.a;
                            p89Var = new p89(R.string.download_area_download, dx8Var, c9g.b, true, z2);
                        }
                        n89Var = new n89(new r89(p89Var, new p89(R.string.map, ex8.l, a9gVar, z, true), h40Var));
                    }
                } while (!e6xVar.k(value, n89Var));
                break;
            default:
                i1r i1rVar = (i1r) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = ka7Var.D;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, ra7.a((ra7) value2, false, null, null, i1rVar, null, null, 55)));
                break;
        }
        return Unit.a;
    }
}
