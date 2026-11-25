package defpackage;

import android.view.MotionEvent;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o1r implements y3e {
    public final /* synthetic */ byte b;

    public /* synthetic */ o1r(byte b) {
        this.b = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z = true;
        switch (this.b) {
            case 0:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                long j = ((b96) obj3).a;
                jdq jdqVarS = znkVar.S(b96.a(j, 0, b96.h(j) / 2, 0, 0, 13));
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 21));
            case 1:
                ook ookVar2 = (ook) obj;
                int iN = ookVar2.N(10.0f);
                long j2 = ((b96) obj3).a;
                int i = iN * 2;
                jdq jdqVarS2 = ((znk) obj2).S(e96.i(0, i, j2));
                return ook.w0(ookVar2, jdqVarS2.b, jdqVarS2.c - i, new ir(jdqVarS2, iN, (byte) 6));
            case 2:
                Boolean bool = (Boolean) obj2;
                Boolean bool2 = (Boolean) obj3;
                if (!((Boolean) obj).booleanValue() && !bool.booleanValue() && !bool2.booleanValue()) {
                    z = false;
                }
                return Integer.valueOf(doy.c(z));
            case 3:
                ((gcl) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 4:
                ((gcl) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 5:
                ((gcl) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 6:
                ((fwt) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 7:
                ((fwt) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 8:
                ((fwt) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 9:
                ((guu) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 10:
                ((guu) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 11:
                ((guu) obj).getClass();
                ((MotionEvent) obj2).getClass();
                return Unit.a;
            case 12:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(-115228227);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new gru((byte) 20);
                    wceVar.R0(objO0);
                }
                o7l o7lVarB = yhv.b(o7lVar, (Function1) objO0);
                wceVar.w(false);
                return o7lVarB;
            case 13:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b0f.e(fk3.a.a(phw.e(phw.g(l7l.b, 100.0f), 1.0f), jy9.i), 0.5f, null, false, wceVar2, 48, 12);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 14:
                o7l o7lVar2 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar2.getClass();
                wce wceVar3 = (wce) ((rk5) obj2);
                wceVar3.F0(1132649817);
                o7l o7lVarJ0 = ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, 2.0f, 7);
                wceVar3.w(false);
                return o7lVarJ0;
            case 15:
                o7l o7lVar3 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar3.getClass();
                wce wceVar4 = (wce) ((rk5) obj2);
                wceVar4.F0(-615774364);
                mx8 mx8Var = zfx.a;
                o7l o7lVarM = uq50.m(o7lVar3, 2.0f, cz8.d.d(wceVar4), pwt.a);
                wceVar4.w(false);
                return o7lVarM;
            case 16:
                o7l o7lVar4 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar4.getClass();
                wce wceVar5 = (wce) ((rk5) obj2);
                wceVar5.F0(1580617464);
                mx8 mx8Var2 = zfx.a;
                o7l o7lVarM2 = uq50.m(o7lVar4, 1.5f, cz8.d.d(wceVar5), pwt.a);
                wceVar5.w(false);
                return o7lVarM2;
            case 17:
                ((Integer) obj2).intValue();
                ((Integer) obj3).intValue();
                ((jdq) obj).getClass();
                return Unit.a;
            case 18:
                oeg oegVar = (oeg) obj;
                String str = (String) obj2;
                cdg cdgVar = (cdg) obj3;
                oegVar.getClass();
                str.getClass();
                cdgVar.getClass();
                StringBuilder sb = new StringBuilder("originalImageUrl: ");
                rr4.B(sb, oegVar.p, ", bucketedImageUrl: ", str, ", type: ");
                Class<?> cls = cdgVar.getClass();
                int i2 = cdgVar.b;
                int i3 = cdgVar.a;
                sb.append(cls.getSimpleName());
                if (cdgVar instanceof ycg) {
                    sb.append(", bucketedWidth: ");
                    sb.append(new bdg(i3));
                    sb.append(", bucketedHeight: ");
                    sb.append(new zcg(i2));
                } else if (cdgVar instanceof adg) {
                    sb.append(", realWidth: ");
                    sb.append(new bdg(i3));
                    sb.append(", realHeight: ");
                    sb.append(new zcg(i2));
                } else {
                    if (!(cdgVar instanceof xcg)) {
                        k530.a();
                        return null;
                    }
                    sb.append(", bestMatchWidth: ");
                    leg legVar = ((xcg) cdgVar).c;
                    sb.append(new f610(legVar.c()));
                    sb.append(", bestMatchHeight: ");
                    sb.append(new f610(legVar.b()));
                    sb.append(", size?: ");
                    sb.append(legVar);
                }
                y.a("BucketImage", sb.toString());
                return Unit.a;
            case 19:
                o7l o7lVar5 = (o7l) obj;
                ((Integer) obj3).intValue();
                o7lVar5.getClass();
                wce wceVar6 = (wce) ((rk5) obj2);
                wceVar6.F0(16124095);
                o7l o7lVarC = u84.C(wceVar6, o7lVar5);
                wceVar6.w(false);
                return o7lVarC;
            case 20:
                o7l o7lVar6 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar6.getClass();
                wce wceVar7 = (wce) ((rk5) obj2);
                wceVar7.F0(-1212882854);
                mx8 mx8Var3 = zfx.a;
                o7l o7lVarN = yg8.n(o7lVar6, cy8.d.d(wceVar7), bb20.k);
                wceVar7.w(false);
                return o7lVarN;
            case 21:
                o7l o7lVar7 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar7.getClass();
                wce wceVar8 = (wce) ((rk5) obj2);
                wceVar8.F0(-1821502046);
                zfx.b.getClass();
                o7l o7lVarJ1 = ut3.J0(o7lVar7, 0.0f, 0.0f, 0.0f, y29.I, 7);
                wceVar8.w(false);
                return o7lVarJ1;
            case 22:
                ook ookVar3 = (ook) obj;
                znk znkVar2 = (znk) obj2;
                ookVar3.getClass();
                znkVar2.getClass();
                long j3 = ((b96) obj3).a;
                jdq jdqVarS3 = znkVar2.S(b96.a(j3, 0, b96.h(j3) / 2, 0, 0, 13));
                return ook.w0(ookVar3, jdqVarS3.b, jdqVarS3.c, new c53(jdqVarS3, (byte) 29));
            case 23:
                o7l o7lVar8 = (o7l) obj;
                ((Integer) obj3).intValue();
                o7lVar8.getClass();
                wce wceVar9 = (wce) ((rk5) obj2);
                wceVar9.F0(443315537);
                o7l o7lVarZ = o41.Z(o7lVar8);
                wceVar9.w(false);
                return o7lVarZ;
            case 24:
                o7l o7lVar9 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar9.getClass();
                wce wceVar10 = (wce) ((rk5) obj2);
                wceVar10.F0(-1573366093);
                o7l o7lVarC2 = c4z.c(o7lVar9, a.c(Tooltip.TrailDetail.MapCta.INSTANCE), null, null, false, 14);
                wceVar10.w(false);
                return o7lVarC2;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                o7l o7lVar10 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar10.getClass();
                wce wceVar11 = (wce) ((rk5) obj2);
                wceVar11.F0(608568703);
                o7l o7lVarC3 = c4z.c(o7lVar10, a.c(Tooltip.TrailDetail.HikeTogetherGtm.INSTANCE), null, null, false, 14);
                wceVar11.w(false);
                return o7lVarC3;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                o7l o7lVar11 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar11.getClass();
                wce wceVar12 = (wce) ((rk5) obj2);
                wceVar12.F0(-1404344065);
                o7l o7lVarC4 = c4z.c(o7lVar11, a.c(Tooltip.TrailDetail.SendToGarmin.INSTANCE), null, null, false, 14);
                wceVar12.w(false);
                return o7lVarC4;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                o7l o7lVar12 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar12.getClass();
                wce wceVar13 = (wce) ((rk5) obj2);
                wceVar13.F0(-377362901);
                o7l o7lVarC5 = c4z.c(o7lVar12, a.c(Tooltip.TrailDetail.SendToCoros.INSTANCE), null, null, false, 14);
                wceVar13.w(false);
                return o7lVarC5;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                o7l o7lVar13 = (o7l) obj;
                ((Integer) obj3).intValue();
                o7lVar13.getClass();
                wce wceVar14 = (wce) ((rk5) obj2);
                wceVar14.F0(482142469);
                o7l o7lVarY = o41.Y(o7lVar13);
                wceVar14.w(false);
                return o7lVarY;
            default:
                o7l o7lVar14 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar14.getClass();
                wce wceVar15 = (wce) ((rk5) obj2);
                wceVar15.F0(-610721615);
                o7l o7lVarH0 = ut3.H0(o7lVar14, y29.G, 0.0f, 2);
                wceVar15.w(false);
                return o7lVarH0;
        }
    }
}
