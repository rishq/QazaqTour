package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.review.flow.ui.ReviewFlowConfig;
import com.alltrails.shared.premium.upsell.ui.embedded.j;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y3s implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y3s(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 11;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                tsi.o((f000) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                RecordingDetailActivity recordingDetailActivity = (RecordingDetailActivity) obj4;
                ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = RecordingDetailActivity.B1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uhl uhlVarU = hvo.u((e6x) recordingDetailActivity.O().t.d, wceVar, 0);
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new zhl(Boolean.FALSE);
                        wceVar.R0(objO0);
                    }
                    zhl zhlVar = (zhl) objO0;
                    zhlVar.q0(Boolean.valueOf(((kit) uhlVarU.getValue()).a));
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1762204864, wceVar, new xjr((Object) zhlVar, (Object) recordingDetailActivity, (Object) reviewFlowConfig, (Object) uhlVarU, (byte) 4)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                hds hdsVar = (hds) obj4;
                RecordingDetailActivity recordingDetailActivity2 = (RecordingDetailActivity) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    y2w y2wVar = ((ycs) hdsVar).a;
                    bpy bpyVar = new bpy(y2wVar.a);
                    bpy bpyVar2 = new bpy(y2wVar.b);
                    boolean zJ = wceVar2.j(recordingDetailActivity2);
                    Object objO1 = wceVar2.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new d9s(recordingDetailActivity2, (byte) 22);
                        wceVar2.R0(objO1);
                    }
                    p2j.s(bpyVar, bpyVar2, (Function0) objO1, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                cv5 cv5Var = RecordingDetailFragment.P;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean z = ((kds) uhlVar.getValue()).g;
                    List list = ((kds) uhlVar.getValue()).f;
                    boolean z2 = ((kds) uhlVar.getValue()).b;
                    dfs dfsVarE0 = recordingDetailFragment.e0();
                    boolean zJ2 = wceVar3.j(dfsVarE0);
                    Object objO2 = wceVar3.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        wyp wypVar = new wyp(1, dfsVarE0, dfs.class, "onRemoveVideoClick", "onRemoveVideoClick(Lcom/alltrails/recording/detail/ui/video/ActivityVideoItemViewState;)V", 0, (byte) 18);
                        wceVar3.R0(wypVar);
                        objO2 = wypVar;
                    }
                    dfh dfhVar = (dfh) objO2;
                    boolean zJ3 = wceVar3.j(recordingDetailFragment);
                    Object objO3 = wceVar3.o0();
                    if (zJ3 || objO3 == pk5Var) {
                        objO3 = new bbs(recordingDetailFragment, b2);
                        wceVar3.R0(objO3);
                    }
                    Function0 function0 = (Function0) objO3;
                    boolean zJ4 = wceVar3.j(recordingDetailFragment);
                    Object objO4 = wceVar3.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        objO4 = new zas(recordingDetailFragment, HttpConstants.CR);
                        wceVar3.R0(objO4);
                    }
                    dl5.a(z, function0, null, list, (Function1) objO4, z2, (Function1) dfhVar, wceVar3, 0);
                    if (((kds) uhlVar.getValue()).b() == null) {
                        wceVar3.F0(1308566148);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(1308566149);
                        dfs dfsVarE1 = recordingDetailFragment.e0();
                        boolean zJ5 = wceVar3.j(dfsVarE1);
                        Object objO5 = wceVar3.o0();
                        if (zJ5 || objO5 == pk5Var) {
                            xyp xypVar = new xyp(0, dfsVarE1, dfs.class, "onConfirmRemoveVideo", "onConfirmRemoveVideo()V", 0, (byte) 23);
                            wceVar3.R0(xypVar);
                            objO5 = xypVar;
                        }
                        Function0 function1 = (Function0) ((dfh) objO5);
                        dfs dfsVarE2 = recordingDetailFragment.e0();
                        boolean zJ6 = wceVar3.j(dfsVarE2);
                        Object objO6 = wceVar3.o0();
                        if (zJ6 || objO6 == pk5Var) {
                            xyp xypVar2 = new xyp(0, dfsVarE2, dfs.class, "onDismissRemoveVideo", "onDismissRemoveVideo()V", 0, (byte) 24);
                            wceVar3.R0(xypVar2);
                            objO6 = xypVar2;
                        }
                        aij.g(function1, (Function0) ((dfh) objO6), wceVar3, 0);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                s9j.i((hrs) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                baj.v((fm10) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                mbj.w((ivs) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                mri.l((f9v) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                m4t.b((u3t) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                syi.h((upt) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                c8j.k((jxt) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                c8j.i((jxt) obj4, (lf7) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                f9j.i((lj7) obj4, (lf7) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                cur curVar = (cur) obj4;
                Function2 function2 = (Function2) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    isg.b(rtu.a.a(curVar), function2, wceVar4, 8);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 14:
                gh5 gh5Var = (gh5) obj4;
                Object obj5 = (qtu) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    gh5Var.invoke(obj5, wceVar5, 6);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 15:
                y3e y3eVar = (y3e) obj4;
                ttu ttuVar = (ttu) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    y3eVar.invoke(ttuVar.a, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 16:
                bls blsVar = (bls) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                float f = blsVar.b;
                blsVar.b = ((xyu) obj3).a(fFloatValue - f) + f;
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                ((a0t) obj4).I((o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 18:
                r5v r5vVar = (r5v) obj4;
                c cVar = (c) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    oie.s(r5vVar, cVar.d.d, cVar.F, wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                q2j.t((v3v) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                s7j.t((c9e) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                s9j.m((ubv) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                mbj.J((hdv) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                cpy cpyVar = (cpy) obj4;
                uhl uhlVar2 = (uhl) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    s2l s2lVar = s2l.h;
                    Object objO7 = wceVar8.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new kmt(uhlVar2, (byte) 11);
                        wceVar8.R0(objO7);
                    }
                    s2lVar.n((Function0) objO7, cpyVar, null, cpyVar, fu9.Small, false, null, ((Boolean) uhlVar2.getValue()).booleanValue(), wceVar8, 196662);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                qej.y((ecv) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uhl uhlVar3 = (uhl) obj4;
                vjv vjvVar = (vjv) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    if (((wjv) uhlVar3.getValue()).a.equals(kjv.b)) {
                        wceVar9.F0(-987393388);
                        tsi.u(null, wceVar9, 0);
                    } else {
                        wceVar9.F0(-544393202);
                    }
                    wceVar9.w(false);
                    jk4 jk4Var = ((wjv) uhlVar3.getValue()).a;
                    ijv ijvVar = jk4Var instanceof ijv ? (ijv) jk4Var : null;
                    if (ijvVar == null) {
                        wceVar9.F0(-544308356);
                        wceVar9.w(false);
                    } else {
                        wceVar9.F0(-544308355);
                        kkv kkvVar = ijvVar.b;
                        boolean zJ7 = wceVar9.j(vjvVar);
                        Object objO8 = wceVar9.o0();
                        if (zJ7 || objO8 == pk5Var) {
                            fru fruVar = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 28);
                            wceVar9.R0(fruVar);
                            objO8 = fruVar;
                        }
                        dfh dfhVar2 = (dfh) objO8;
                        boolean zJ8 = wceVar9.j(ijvVar) | wceVar9.j(vjvVar);
                        Object objO9 = wceVar9.o0();
                        if (zJ8 || objO9 == pk5Var) {
                            objO9 = new ycv((Object) ijvVar, (Object) vjvVar, (byte) 3);
                            wceVar9.R0(objO9);
                        }
                        tsi.t(kkvVar, (Function0) objO9, (Function0) dfhVar2, wceVar9, 0);
                        wceVar9.w(false);
                    }
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                uhl uhlVar4 = (uhl) obj4;
                blv blvVar = (blv) obj3;
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    if (((clv) uhlVar4.getValue()).a.equals(rkv.b)) {
                        wceVar10.F0(144721006);
                        tsi.u(null, wceVar10, 0);
                    } else {
                        wceVar10.F0(191414644);
                    }
                    wceVar10.w(false);
                    jk4 jk4Var2 = ((clv) uhlVar4.getValue()).a;
                    pkv pkvVar = jk4Var2 instanceof pkv ? (pkv) jk4Var2 : null;
                    if (pkvVar == null) {
                        wceVar10.F0(191491585);
                        wceVar10.w(false);
                    } else {
                        wceVar10.F0(191491586);
                        kkv kkvVar2 = pkvVar.b;
                        boolean zJ9 = wceVar10.j(blvVar);
                        Object objO10 = wceVar10.o0();
                        if (zJ9 || objO10 == pk5Var) {
                            jsn jsnVar = new jsn(0, blvVar, blv.class, "onInitiateGarminAuth", "onInitiateGarminAuth-TOexAKM(Lcom/alltrails/base/ids/AlltrailsIdentity$Map$CanonicalId;Lcom/alltrails/base/ids/AlltrailsIdentity$Trail$CanonicalId;)V", 0, (byte) 12);
                            wceVar10.R0(jsnVar);
                            objO10 = jsnVar;
                        }
                        Function0 function3 = (Function0) objO10;
                        boolean zJ10 = wceVar10.j(blvVar);
                        Object objO11 = wceVar10.o0();
                        if (zJ10 || objO11 == pk5Var) {
                            djv djvVar = new djv(0, blvVar, blv.class, "onDismissBottomSheetClick", "onDismissBottomSheetClick()V", 0, (byte) 2);
                            wceVar10.R0(djvVar);
                            objO11 = djvVar;
                        }
                        tsi.t(kkvVar2, function3, (Function0) ((dfh) objO11), wceVar10, 0);
                        wceVar10.w(false);
                    }
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                opu opuVar = (opu) obj3;
                obj2.getClass();
                opuVar.getClass();
                aaa.b.getClass();
                Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                new rpu(bundleX, opuVar).v((whl) obj4, obj2);
                return bundleX;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                ((j) obj4).a(p45.i0(385), (rk5) obj, l7l.b, (Function1) obj3);
                return Unit.a;
            default:
                gh5 gh5Var2 = (gh5) obj4;
                q3w q3wVar = (q3w) obj3;
                rk5 rk5Var11 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    gh5Var2.invoke(q3wVar.b, wceVar11, 0);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ y3s(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
