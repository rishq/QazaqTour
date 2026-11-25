package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m9h extends v4e implements Function2 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m9h(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                emv emvVar = (emv) obj;
                int iIntValue = ((Number) obj2).intValue();
                emvVar.getClass();
                n9h n9hVar = (n9h) this.receiver;
                n9hVar.getClass();
                boolean z = !emvVar.j(iIntValue) && emvVar.h(iIntValue).c();
                n9hVar.b = z;
                return Boolean.valueOf(z);
            case 1:
                ogk ogkVar = (ogk) obj;
                on9 on9Var = (on9) obj2;
                ogkVar.getClass();
                on9Var.getClass();
                rgk rgkVar = (rgk) this.receiver;
                rgkVar.f.put(ogkVar, on9Var);
                rgkVar.g.a(new Pair(ogkVar, on9Var));
                return Unit.a;
            case 2:
                long j = ((h0t) obj).a;
                i710 i710Var = (i710) this.receiver;
                Object objK0 = ln1.K0(i710Var.f, new g710(i710Var, j, null, (byte) 0), (Continuation) obj2);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objK0 != vo6Var) {
                    objK0 = Unit.a;
                }
                return objK0 == vo6Var ? objK0 : Unit.a;
            default:
                long j2 = ((h0t) obj).a;
                i710 i710Var2 = (i710) this.receiver;
                Object objK1 = ln1.K0(i710Var2.f, new g710(i710Var2, j2, null, (byte) 1), (Continuation) obj2);
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                if (objK1 != vo6Var2) {
                    objK1 = Unit.a;
                }
                return objK1 == vo6Var2 ? objK1 : Unit.a;
        }
    }
}
