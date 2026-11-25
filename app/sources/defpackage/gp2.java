package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gp2 extends lwx implements a4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp2(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = 4;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                gp2 gp2Var = new gp2(i, (Continuation) obj4, (byte) 0);
                gp2Var.i = zBooleanValue;
                gp2Var.j = zBooleanValue2;
                gp2Var.k = (eez) obj3;
                return gp2Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj3).booleanValue();
                gp2 gp2Var2 = new gp2(i, (Continuation) obj4, (byte) 1);
                gp2Var2.k = (pm9) obj;
                gp2Var2.i = zBooleanValue3;
                gp2Var2.j = zBooleanValue4;
                return gp2Var2.invokeSuspend(Unit.a);
            case 2:
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj3).booleanValue();
                gp2 gp2Var3 = new gp2(i, (Continuation) obj4, (byte) 2);
                gp2Var3.k = (egi) obj;
                gp2Var3.i = zBooleanValue5;
                gp2Var3.j = zBooleanValue6;
                return gp2Var3.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue7 = ((Boolean) obj).booleanValue();
                boolean zBooleanValue8 = ((Boolean) obj2).booleanValue();
                gp2 gp2Var4 = new gp2(i, (Continuation) obj4, (byte) 3);
                gp2Var4.i = zBooleanValue7;
                gp2Var4.j = zBooleanValue8;
                gp2Var4.k = (t60) obj3;
                return gp2Var4.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        vn9 rn9Var;
        switch (this.h) {
            case 0:
                boolean z = this.i;
                boolean z2 = this.j;
                eez eezVar = (eez) this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new dp2(z, z2, eezVar);
            case 1:
                pm9 pm9Var = (pm9) this.k;
                boolean z3 = this.i;
                boolean z4 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new tz00(pm9Var, Boolean.valueOf(z3), Boolean.valueOf(z4));
            case 2:
                egi egiVar = (egi) this.k;
                boolean z5 = this.i;
                boolean z6 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if ((egiVar instanceof dgi) || Intrinsics.f(egiVar, bgi.a)) {
                    pair = new Pair(new Integer(R.string.trail_details_button_text_download), new Float(0.0f));
                } else if (egiVar instanceof agi) {
                    pair = new Pair(new Integer(R.string.trail_details_button_text_downloaded), new Float(1.0f));
                } else {
                    if (!(egiVar instanceof cgi)) {
                        k530.a();
                        return null;
                    }
                    pair = new Pair(new Integer(R.string.downloading), new Float((float) ((cgi) egiVar).a));
                }
                int iIntValue = ((Number) pair.b).intValue();
                float fFloatValue = ((Number) pair.c).floatValue();
                efr efrVar = new efr(new bpy(iIntValue), fFloatValue, null, 28);
                bpy bpyVar = new bpy(iIntValue);
                egiVar.getClass();
                if ((egiVar instanceof dgi) || (egiVar instanceof bgi)) {
                    rn9Var = tn9.a;
                } else if (egiVar instanceof agi) {
                    rn9Var = pn9.a;
                } else {
                    if (!(egiVar instanceof cgi)) {
                        k530.a();
                        return null;
                    }
                    rn9Var = new rn9((float) ((cgi) egiVar).a);
                }
                return new wm9(efrVar, bpyVar, fFloatValue, rn9Var, true, (z6 && !z5 && egiVar.equals(dgi.a)) ? false : true);
            default:
                boolean z7 = this.i;
                boolean z8 = this.j;
                t60 t60Var = (t60) this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new tz00(Boolean.valueOf(z7), Boolean.valueOf(z8), new v30(t60Var.f.b));
        }
    }
}
