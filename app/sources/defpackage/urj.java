package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class urj implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cpy d;

    public /* synthetic */ urj(boolean z, cpy cpyVar) {
        this.b = (byte) 0;
        this.c = z;
        this.d = cpyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        cpy cpyVarE;
        byte b = this.b;
        cpy cpyVar = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    viy viyVar = viy.Size100;
                    mx8 mx8Var = zfx.a;
                    m29 m29Var = m29.d;
                    if (z) {
                        cpyVarE = new bpy(R.string.custom_route_details_created_by_you);
                    } else {
                        cpyVarE = cpyVar != null ? dpy.e(R.string.custom_route_details_created_by, cpyVar) : new bpy(R.string.empty);
                    }
                    vlfVar.J(cpyVarE, null, null, m29Var, viyVar, 2, 1, null, null, null, wceVar, 1794048, 902);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                u2j.e(p45.i0(1), (rk5) obj, cpyVar, z);
                break;
            default:
                ((Integer) obj2).getClass();
                q2j.x(p45.i0(7), (rk5) obj, cpyVar, z);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ urj(boolean z, cpy cpyVar, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = cpyVar;
    }
}
