package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class td1 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ td1(i5z i5zVar, zis zisVar, float f, uhl uhlVar) {
        this.b = (byte) 2;
        this.d = i5zVar;
        this.e = zisVar;
        this.c = f;
        this.f = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        wxs wxsVar;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        float f = this.c;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                wxs wxsVar2 = (wxs) obj6;
                acb acbVar = (acb) obj5;
                e1i e1iVar = (e1i) obj4;
                List list = (List) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                list.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(list) : ((wce) rk5Var).j(list) ? 4 : 2;
                }
                int i = iIntValue;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 19) != 18)) {
                    o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, cn1.a0(f, wceVar), 7);
                    boolean zJ = wceVar.j(wxsVar2);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        wxsVar = wxsVar2;
                        z0 z0Var = new z0(1, wxsVar, wxs.class, "onCardClick", "onCardClick(Lcom/qazaqtour/infra/trails/model/QazaqTourTrail$Identity;)V", 0, (byte) 7);
                        wceVar.R0(z0Var);
                        objO0 = z0Var;
                    } else {
                        wxsVar = wxsVar2;
                    }
                    dfh dfhVar = (dfh) objO0;
                    boolean zJ2 = wceVar.j(wxsVar);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new z0(1, wxsVar, wxs.class, "onFavoriteIconClick", "onFavoriteIconClick(Lcom/qazaqtour/infra/trails/model/QazaqTourTrail$Identity;)V", 0, (byte) 8);
                        wceVar.R0(objO1);
                    }
                    dfh dfhVar2 = (dfh) objO1;
                    boolean zJ3 = wceVar.j(wxsVar);
                    Object objO2 = wceVar.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        ha haVar = new ha(0, wxsVar, wxs.class, "onTrailMiniCardDismiss", "onTrailMiniCardDismiss()V", 0, (byte) 15);
                        wceVar.R0(haVar);
                        objO2 = haVar;
                    }
                    zfj.x(e1iVar, list, (Function1) dfhVar, (Function1) dfhVar2, (Function0) ((dfh) objO2), (osy) acbVar.invoke(), o7lVarJ0, wceVar, (i << 3) & SyslogConstants.LOG_ALERT);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                uy6 uy6Var = (uy6) obj6;
                hqw hqwVar = (hqw) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarJ1 = ut3.J0(ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2), 0.0f, 0.0f, 0.0f, this.c, 7);
                    Object objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new g32(hqwVar, (byte) 6);
                        wceVar2.R0(objO3);
                    }
                    o7l o7lVarN0 = cn3.n0(o7lVarJ1, (Function1) objO3);
                    boolean z = ((vy6) uhlVar.getValue()).n;
                    boolean z2 = ((vy6) uhlVar.getValue()).m;
                    boolean zJ4 = wceVar2.j(uy6Var);
                    Object objO4 = wceVar2.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        jy6 jy6Var = new jy6(0, uy6Var, uy6.class, "onSaveClick", "onSaveClick()V", 0, (byte) 1);
                        wceVar2.R0(jy6Var);
                        objO4 = jy6Var;
                    }
                    jy9Var.t(new bpy(R.string.button_save), new bpy(R.string.button_save), (Function0) ((dfh) objO4), o7lVarN0, null, z, z2, null, null, 0, 0, wceVar2, 0, 384, 3984);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new cs6(jdqVarS, (i5z) obj6, (zis) obj5, this.c, (uhl) obj4));
            default:
                List list2 = (List) obj6;
                h0p h0pVar = (h0p) obj5;
                hqw hqwVar2 = (hqw) obj4;
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(ik3Var) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    fp9 fp9Var = new fp9(0.0f);
                    float fC = ik3Var.c() - 24.0f;
                    float f2 = cl10.a;
                    ln1.c(h0pVar, phw.i(l7lVar, f, 0.0f, 2), ut3.M(2, 24.0f, 0.0f), new hwo(((fp9) fd5.c(fp9Var, new fp9((fC - f2) - cl10.b))).b), list2.size(), f2, jy9.l, null, false, null, null, null, null, szr.K(785214427, wceVar3, new fr(hqwVar2, list2, (byte) 27)), wceVar3, 1769472, 24576, 16256);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ td1(byte b, float f, Object obj, Object obj2, Object obj3) {
        this.b = b;
        this.c = f;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }
}
