package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cgm implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ cgm(int i, Function0 function0) {
        this.c = i;
        this.d = function0;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    evg.g.P(this.c, 0, wceVar, null, this.d);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                c8x c8xVar = (c8x) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                c8xVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(c8xVar) : ((wce) rk5Var2).j(c8xVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    switch (c8xVar.a) {
                        case 0:
                            i = R.string.achievements_error_retry_state_title;
                            break;
                        default:
                            i = R.string.network_connection_required_title;
                            break;
                    }
                    bpy bpyVar = new bpy(i);
                    switch (c8xVar.a) {
                        case 0:
                            i2 = R.string.achievements_error_retry_state_message;
                            break;
                        default:
                            i2 = R.string.network_connection_required_text;
                            break;
                    }
                    f6j.i(R.drawable.illustration_denali_tent, bpyVar, new bpy(i2), new bpy(R.string.trail_conditions_retry_button), ln1.q0(phw.e(fk3.a.a(l7l.b, jy9.g), 1.0f), 0.0f, -cn1.b0(wceVar2, this.c), 1), this.d, null, 0.0f, wceVar2, 0, 192);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ cgm(Function0 function0, int i) {
        this.d = function0;
        this.c = i;
    }
}
