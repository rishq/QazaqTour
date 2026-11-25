package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cq5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ cq5(Function0 function0, boolean z, byte b) {
        this.b = b;
        this.d = function0;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ufx ufxVar;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        Function0 function0 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                coj.g(z, function0, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                hvo.i(z, function0, (rk5) obj, p45.i0(7));
                break;
            case 2:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.challenges_cta_leave);
                    bpy bpyVar2 = new bpy(R.string.challenges_cta_leave);
                    boolean z2 = this.c;
                    if (z2) {
                        mx8 mx8Var = zfx.a;
                        ufxVar = l29.d;
                    } else {
                        mx8 mx8Var2 = zfx.a;
                        ufxVar = d29.d;
                    }
                    zp3 zp3Var = new zp3(ufxVar, c29.d);
                    float f = bq3.a;
                    jy9Var.v(bpyVar, bpyVar2, this.d, zp3Var, bq3.a(d19.d.d(wceVar), 0L, 0L, 0L, wceVar, 14), xp3.MEDIUM, true, phw.e(l7lVar, 1.0f), null, z2, null, null, 0, 0, wceVar, 14352384, 0, 32000);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                zvz.p(z, function0, (rk5) obj, p45.i0(1));
                break;
            case 4:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    jy9 jy9Var2 = jy9.r;
                    bpy bpyVar3 = new bpy(R.string.challenges_cta_not_joined);
                    bpy bpyVar4 = new bpy(R.string.challenges_cta_not_joined);
                    o7l o7lVarO = o41.O(phw.e(fk3.a.a(l7lVar, jy9.j), 1.0f));
                    zfx.b.getClass();
                    jy9Var2.E(bpyVar3, bpyVar4, this.d, ut3.G0(o7lVarO, y29.G, y29.C), null, false, this.c, null, null, 0, 0, wceVar2, 0, 4016);
                } else {
                    wceVar2.w0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                eg4.q(z, function0, (rk5) obj, p45.i0(7));
                break;
            case 6:
                ((Integer) obj2).getClass();
                eg4.t(z, function0, (rk5) obj, p45.i0(7));
                break;
            case 7:
                ((Integer) obj2).getClass();
                iyi.h(z, function0, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                bxz.a(z, function0, (rk5) obj, p45.i0(7));
                break;
            case 9:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                jy9 jy9Var3 = jy9.r;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    bpy bpyVar5 = new bpy(R.string.spotty_service_dialog_maybe_later_cta);
                    Function0 function1 = this.d;
                    if (z) {
                        wceVar3.F0(1688148319);
                        jy9Var3.y(bpyVar5, null, function1, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar3, 3120, 4080);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(1688413090);
                        jy9Var3.B(bpyVar5, null, function1, phw.e(l7lVar, 1.0f), null, false, false, null, 0, 0, wceVar3, 3120, 4080);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    jy9.r.E(new bpy(R.string.contact_settings_turn_off), null, this.d, u2j.C(phw.e(l7lVar, 1.0f), "live_share_turn_off_confirm_button", wceVar4), null, false, this.c, null, null, 0, 0, wceVar4, 48, 4016);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ cq5(boolean z, Function0 function0, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
    }

    public /* synthetic */ cq5(boolean z, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
    }
}
