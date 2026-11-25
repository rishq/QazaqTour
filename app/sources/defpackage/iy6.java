package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.R;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class iy6 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iy6(float f, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = f;
        this.d = obj;
        this.e = obj2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        float f = this.c;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                uy6 uy6Var = (uy6) obj5;
                hqw hqwVar = (hqw) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean zJ = wceVar.j(uy6Var);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        oy5 oy5Var = new oy5(0, uy6Var, uy6.class, "onQuitClick", "onQuitClick()V", 0, (byte) 28);
                        wceVar.R0(oy5Var);
                        objO0 = oy5Var;
                    }
                    Function0 function0 = (Function0) ((dfh) objO0);
                    o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, this.c, 0.0f, 0.0f, 13);
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new g32(hqwVar, (byte) 8);
                        wceVar.R0(objO1);
                    }
                    psg.e(0, wceVar, cn3.n0(o7lVarJ0, (Function1) objO1), function0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                List list = ((vyc) obj5).b;
                Function1 function1 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    int i = 0;
                    for (Object obj6 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        hzc hzcVar = (hzc) obj6;
                        boolean zH = wceVar2.h(hzcVar);
                        Object objO2 = wceVar2.o0();
                        if (zH || objO2 == pk5Var) {
                            objO2 = new x5(function1, hzcVar, (byte) 23);
                            wceVar2.R0(objO2);
                        }
                        khg.h(hzcVar, (Function0) objO2, phw.g(l7lVar, f), wceVar2, 0, 0);
                        if (i < list.size() - 1) {
                            wceVar2.F0(-1493126287);
                            e78.d(wceVar2, phw.n(l7lVar, y29.C));
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(-1493043641);
                            wceVar2.w(false);
                        }
                        i = i2;
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                vpm vpmVar = (vpm) obj5;
                uhl uhlVar = (uhl) obj4;
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(ik3Var) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    j39 j39Var = (j39) wceVar3.n(lm5.h);
                    float fC = ik3Var.c();
                    Object objO3 = wceVar3.o0();
                    if (objO3 == pk5Var) {
                        objO3 = b.b(0);
                        wceVar3.R0(objO3);
                    }
                    hqw hqwVar2 = (hqw) objO3;
                    gh5 gh5VarK = szr.K(809904899, wceVar3, new jq3(f, hqwVar2, vpmVar, (byte) 5));
                    uhlVar.setValue(Boolean.valueOf(fp9.a(fC, j39Var.p0(hqwVar2.g()) + f) >= 0));
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        wceVar3.F0(923121830);
                        gh5VarK.invoke(wceVar3, 6);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(923177258);
                        e78.d(wceVar3, phw.r(l7lVar, f));
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                hrq hrqVar = (hrq) obj5;
                ypq ypqVar = (ypq) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    Long l = hrqVar.a;
                    x8g x8gVar = hrqVar.b;
                    apy apyVar = new apy(hrqVar.c);
                    String strD0 = uq50.d0(wceVar4, R.string.trail_details_poi_overflow_click_label);
                    boolean zH2 = wceVar4.h(ypqVar);
                    Object objO4 = wceVar4.o0();
                    if (zH2 || objO4 == pk5Var) {
                        xyp xypVar = new xyp(0, ypqVar, ypq.class, "onOverflowClick", "onOverflowClick()V", 0, HttpConstants.CR);
                        wceVar4.R0(xypVar);
                        objO4 = xypVar;
                    }
                    thj.l(this.c, l, x8gVar, apyVar, null, strD0, (Function0) ((dfh) objO4), wceVar4, 24576);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            default:
                yp8 yp8Var = (yp8) obj5;
                gh5 gh5Var = (gh5) obj4;
                ik3 ik3Var2 = (ik3) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ik3Var2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var5).h(ik3Var2) ? 4 : 2;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    float f2 = ((fp9) fd5.c(new fp9(0.0f), new fp9(((ik3Var2.c() / 2.0f) - f) / 0.575f))).b;
                    ln1.c(yp8Var, phw.d(l7lVar, 1.0f), ut3.M(2, (ik3Var2.c() - f2) / 2.0f, 0.0f), new hwo(f2), yp8Var.m(), 0.0f, null, null, false, null, null, null, null, szr.K(-340744414, wceVar5, new fr(yp8Var, gh5Var, (byte) 26)), wceVar5, 48, 24576, 16352);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ iy6(Object obj, float f, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = f;
        this.e = obj2;
    }
}
