package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import java.util.List;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o4l extends io3 {
    public final UpsellTrigger a;
    public final ov9 b;
    public final h1e c;
    public final d1e d;

    public o4l(UpsellTrigger upsellTrigger, ov9 ov9Var, h1e h1eVar, d1e d1eVar) {
        upsellTrigger.getClass();
        h1eVar.getClass();
        d1eVar.getClass();
        this.a = upsellTrigger;
        this.b = ov9Var;
        this.c = h1eVar;
        this.d = d1eVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:31:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0103  */
    /* JADX WARN: Code duplicated, block: B:33:0x010c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0116  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // defpackage.cj10
    public final Object b(List list, y20 y20Var, yk6 yk6Var) {
        m4l m4lVar;
        xk10 xk10VarD;
        y20 y20Var2;
        nnx nnxVar;
        y20 y20Var3;
        boolean z;
        nnx nnxVar2;
        vei veiVar;
        vei veiVar2;
        boolean z2;
        cpy bpyVar;
        if (yk6Var instanceof m4l) {
            m4lVar = (m4l) yk6Var;
            int i = m4lVar.p;
            if ((i & Level.ALL_INT) != 0) {
                m4lVar.p = i - Level.ALL_INT;
            } else {
                m4lVar = new m4l(this, yk6Var);
            }
        } else {
            m4lVar = new m4l(this, yk6Var);
        }
        m4l m4lVar2 = m4lVar;
        Object obj = m4lVar2.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m4lVar2.p;
        byte b = 0;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            y20.Companion.getClass();
            nnx nnxVarA = b20.a(y20Var);
            xk10VarD = yk10.d(this.a, nnxVarA);
            y20Var2 = y20Var;
            m4lVar2.h = y20Var2;
            m4lVar2.i = nnxVarA;
            m4lVar2.j = xk10VarD;
            m4lVar2.p = 1;
            Object objJ = iyi.J(this.b, nnxVarA, m4lVar2);
            if (objJ != vo6Var) {
                nnxVar = nnxVarA;
                obj = objJ;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            xk10VarD = m4lVar2.j;
            nnx nnxVar3 = m4lVar2.i;
            y20Var2 = m4lVar2.h;
            hzg.W(obj);
            nnxVar = nnxVar3;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = m4lVar2.m;
            veiVar2 = m4lVar2.l;
            veiVar = m4lVar2.k;
            nnxVar2 = m4lVar2.i;
            y20Var3 = m4lVar2.h;
            hzg.W(obj);
        }
        veiVar2.add((qm10) obj);
        y20.Companion.getClass();
        y20Var3.getClass();
        z2 = y20Var3 instanceof x20;
        if (z2) {
            h1e h1eVar = this.c;
            h1eVar.getClass();
            l1e l1eVarA = h1eVar.b.a((x20) y20Var3);
            nnxVar2.getClass();
            veiVar2.add(new lm10(new e5w(l1eVarA, nnxVar2), new bpy(R.string.mod_upsell_timeline_title)));
        }
        tfg tfgVarC0 = isg.c0(a.a(veiVar));
        l29 l29Var = l29.d;
        if (!(y20Var3 instanceof u20)) {
            if (z) {
                bpyVar = new bpy(R.string.mod_upsell_primary_button_upgrade_to_peak);
            } else {
                bpyVar = new bpy(R.string.continue_cta);
            }
        } else {
            if (!z2 && !(y20Var3 instanceof e20)) {
                k530.a();
                return null;
            }
            bpyVar = d3j.w(y20Var3, false).b;
        }
        cpy cpyVar = bpyVar;
        bpy bpyVar2 = new bpy(R.string.mod_upsell_sticky_subtitle_default);
        mx8 mx8Var = zfx.a;
        return new rp10(tfgVarC0, new bm10(true, cpyVar, bpyVar2, l29Var, yl10.a, false), new np10(0.0f, 55, false));
        xk10 xk10Var = xk10VarD;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        vei veiVarB = a.b();
        gjk gjkVar = gjk.t;
        n4l n4lVar = new n4l(this, xk10Var, continuation, b);
        hsk hskVar = new hsk(1, this.d, d1e.class, "invoke", "invoke(Lcom/qazaqtour/infra/purchases/domain/subscription/QazaqTourSubscription$TrialOffer;)Lcom/qazaqtour/denali/core/resourceful/TextUnresolved;", 0, (byte) 1);
        m4lVar2.h = y20Var2;
        m4lVar2.i = nnxVar;
        m4lVar2.j = null;
        m4lVar2.k = veiVarB;
        m4lVar2.l = veiVarB;
        m4lVar2.m = zBooleanValue;
        m4lVar2.p = 2;
        y20 y20Var4 = y20Var2;
        Object objM0 = gjkVar.M0(y20Var4, xk10Var, n4lVar, hskVar, zBooleanValue, m4lVar2);
        if (objM0 != vo6Var) {
            y20Var3 = y20Var4;
            z = zBooleanValue;
            nnxVar2 = nnxVar;
            veiVar = veiVarB;
            obj = objM0;
            veiVar2 = veiVar;
            veiVar2.add((qm10) obj);
            y20.Companion.getClass();
            y20Var3.getClass();
            z2 = y20Var3 instanceof x20;
            if (z2) {
                h1e h1eVar2 = this.c;
                h1eVar2.getClass();
                l1e l1eVarA2 = h1eVar2.b.a((x20) y20Var3);
                nnxVar2.getClass();
                veiVar2.add(new lm10(new e5w(l1eVarA2, nnxVar2), new bpy(R.string.mod_upsell_timeline_title)));
            }
            tfg tfgVarC1 = isg.c0(a.a(veiVar));
            l29 l29Var2 = l29.d;
            if (!(y20Var3 instanceof u20)) {
                if (!z2) {
                    k530.a();
                    return null;
                }
                bpyVar = d3j.w(y20Var3, false).b;
            } else if (z) {
                bpyVar = new bpy(R.string.mod_upsell_primary_button_upgrade_to_peak);
            } else {
                bpyVar = new bpy(R.string.continue_cta);
            }
            cpy cpyVar2 = bpyVar;
            bpy bpyVar3 = new bpy(R.string.mod_upsell_sticky_subtitle_default);
            mx8 mx8Var2 = zfx.a;
            return new rp10(tfgVarC1, new bm10(true, cpyVar2, bpyVar3, l29Var2, yl10.a, false), new np10(0.0f, 55, false));
        }
        return vo6Var;
    }
}
