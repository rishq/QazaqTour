package defpackage;

import androidx.compose.foundation.b;
import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bw9 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bw9(Object obj, int i, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        String strC = null;
        Object obj4 = this.d;
        int i = this.c;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                cpy cpyVar = (cpy) obj4;
                cpy cpyVar2 = (cpy) obj5;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    a0t a0tVar = a0t.g;
                    zfx.b.getClass();
                    o7l o7lVarT = e78.T(ut3.H0(l7lVar, y29.C, 0.0f, 2), "DynamicButton.TextContent");
                    if (cpyVar == null) {
                        wceVar.F0(-1732341174);
                    } else {
                        wceVar.F0(359760023);
                        strC = cpyVar.c(wceVar, 0);
                    }
                    wceVar.w(false);
                    if (strC != null && strC.length() != 0 && i > 2) {
                        i = 2;
                    }
                    a0tVar.R(i, 24576, wceVar, o7lVarT, cpyVar2, cpyVar);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                y8p y8pVar = (y8p) obj4;
                ahz ahzVar = (ahz) obj5;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    yiz yizVar = (yiz) y8pVar.f.b.get(i);
                    boolean z = ((yiz) y8pVar.f.b.get(i)).o;
                    zfx.b.getClass();
                    float f = y29.G;
                    shz.e(yizVar, z, ahzVar, ut3.J0(l7l.b, f, 0.0f, f, y29.H, 2), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                jsn jsnVar = (jsn) obj4;
                ufx ufxVar = (ufx) obj5;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    o7l o7lVarG = phw.g(ut3.F0(phw.e(l7lVar, 1.0f), 10.0f), 32.0f);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarG);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    ka3 ka3Var = jy9.f;
                    fk3 fk3Var = fk3.a;
                    o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
                    Object objO0 = wceVar3.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new v3q(HttpConstants.CR);
                        wceVar3.R0(objO0);
                    }
                    o7l o7lVarZ = ln1.Z(o7lVarA, (Function1) objO0);
                    String strD0 = uq50.d0(wceVar3, R.string.button_back_on_click_label);
                    boolean zH = wceVar3.h(jsnVar);
                    Object objO1 = wceVar3.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new qyn(jsnVar, (byte) 23);
                        wceVar3.R0(objO1);
                    }
                    oo3.h(cn3.o0(R.drawable.ic_denali_arrow_sq, wceVar3, 0), uq50.d0(wceVar3, R.string.button_back_content_description), b.c(o7lVarZ, false, strD0, null, (Function0) objO1, 13), null, null, 0.0f, new ee3(ufxVar.a(wceVar3, 0).a, 5), wceVar3, 8, 56);
                    vlf.u.y(new bpy(i), fk3Var.a(l7lVar, jy9.g), null, ufxVar, riy.Size200, null, null, 0, 0, null, wceVar3, 24576, 0, 996);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                m1i m1iVar = (m1i) obj4;
                y3e y3eVar = (y3e) obj5;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    Object objB = m1iVar.b(i);
                    Object obj6 = objB instanceof w9v ? (w9v) objB : null;
                    if (obj6 == null) {
                        wceVar4.F0(731387536);
                    } else {
                        wceVar4.F0(731387537);
                        y3eVar.invoke(obj6, wceVar4, 0);
                    }
                    wceVar4.w(false);
                } else {
                    wceVar4.w0();
                }
                break;
            default:
                gh5 gh5Var = (gh5) obj5;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    syi.j(this.d, null, false, gh5Var, wceVar5, (i >> 3) & 8, 6);
                } else {
                    wceVar5.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bw9(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }
}
