package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class umz extends lwx implements y3e {
    public wmz h;
    public boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ f3r k;
    public final /* synthetic */ vmz l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public umz(vmz vmzVar, Continuation continuation) {
        super(3, continuation);
        this.l = vmzVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        umz umzVar = new umz(this.l, (Continuation) obj3);
        umzVar.j = zBooleanValue;
        umzVar.k = (f3r) obj2;
        return umzVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        wmz wmzVar;
        boolean z = this.j;
        f3r f3rVar = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.i;
        if (!z2) {
            hzg.W(obj);
            if (!(f3rVar instanceof b3r) || !z) {
                return rmz.a;
            }
            y2r y2rVar = ((b3r) f3rVar).a;
            this.k = null;
            wmz wmzVar2 = wmz.a;
            this.h = wmzVar2;
            this.j = z;
            this.i = true;
            obj = nw4.A(y2rVar, this.l.b, new fmy((byte) 28), new ibc(wmz.c, wmz.b), this);
            if (obj == vo6Var) {
                return vo6Var;
            }
            wmzVar = wmzVar2;
        } else {
            if (!z2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wmzVar = this.h;
            hzg.W(obj);
        }
        cpy cpyVar = (cpy) obj;
        wmzVar.getClass();
        cpyVar.getClass();
        mnx mnxVar = mnx.INSTANCE;
        bpy bpyVar = new bpy(R.string.tdp_lite_benefits_card_badge);
        bpy bpyVar2 = new bpy(R.string.tdp_lite_benefits_card_title);
        bpy bpyVar3 = new bpy(R.string.tdp_lite_benefits_card_sub_copy);
        mx8 mx8Var = mx8.a;
        return new smz(new nix(mnxVar, bpyVar, bpyVar2, cpyVar, bpyVar3, isg.H(wmz.a(bx8.F, R.string.tdp_lite_benefits_card_feature_busy_times), wmz.a(kx8.i, R.string.tdp_lite_benefits_card_feature_trail_conditions), wmz.a(ex8.z, R.string.tdp_lite_benefits_card_feature_3d_maps), wmz.a(dx8.r, R.string.tdp_lite_benefits_card_feature_offline_maps), wmz.a(gx8.H, R.string.tdp_lite_benefits_card_feature_community_insights))));
    }
}
