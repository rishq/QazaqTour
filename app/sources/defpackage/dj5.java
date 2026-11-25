package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dj5 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dj5(zy zyVar, boolean z, fc3 fc3Var, oph ophVar, float f) {
        this.e = zyVar;
        this.c = z;
        this.f = fc3Var;
        this.g = ophVar;
        this.d = f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                jq6.c(this.c, (ufx) obj5, this.d, (gh5) obj4, (xi50) obj3, (rk5) obj, p45.i0(24577));
                break;
            default:
                zy zyVar = (zy) obj5;
                fc3 fc3Var = (fc3) obj4;
                oph ophVar = (oph) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    fk3 fk3Var = fk3.a;
                    l7l l7lVar = l7l.b;
                    o7l o7lVarA = fk3Var.a(l7lVar, zyVar);
                    ti5 ti5Var = new ti5((byte) 19);
                    boolean z = this.c;
                    o7l o7lVarV = u8o.v(yg8.Q(yg8.Q(o7lVarA, z, ti5Var, wceVar, 0), !z, new ti5((byte) 20), wceVar, 0), fc3Var);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarV);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    List listJ = iz4.j(new vz4(vz4.i), new vz4(vz4.c(vz4.b, 0.7f)));
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    boolean zF = wceVar.f(ophVar.ordinal());
                    Object objO0 = wceVar.o0();
                    if (zF || objO0 == qk5.a) {
                        objO0 = new uxd((Object) ophVar, (Object) listJ, (byte) 24);
                        wceVar.R0(objO0);
                    }
                    rj3.a(yg8.x(o7lVarD, (Function1) objO0), wceVar, 0);
                    oo3.h(cn3.o0(R.drawable.alltrails_wordmark_neon_24, wceVar, 0), null, a930.P(phw.g(fk3Var.a(l7lVar, jy9.g), 16.0f), this.d), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dj5(boolean z, ufx ufxVar, float f, gh5 gh5Var, xi50 xi50Var, int i) {
        this.c = z;
        this.e = ufxVar;
        this.d = f;
        this.f = gh5Var;
        this.g = xi50Var;
    }
}
