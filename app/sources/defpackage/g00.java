package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsFragment;
import com.qazaqtour.shared.premium.upsell.ui.embedded.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g00 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ QazaqTourSettingsFragment c;

    public /* synthetic */ g00(QazaqTourSettingsFragment qazaqtourSettingsFragment, byte b) {
        this.b = b;
        this.c = qazaqtourSettingsFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 4;
        pk5 pk5Var = qk5.a;
        QazaqTourSettingsFragment qazaqtourSettingsFragment = this.c;
        byte b3 = 3;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                ss4 ss4Var = QazaqTourSettingsFragment.J1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1354719041, wceVar, new g00(qazaqtourSettingsFragment, b3)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                ss4 ss4Var2 = QazaqTourSettingsFragment.J1;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-2037259993, wceVar2, new g00(qazaqtourSettingsFragment, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ss4 ss4Var3 = QazaqTourSettingsFragment.J1;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-368921216, wceVar3, new g00(qazaqtourSettingsFragment, (byte) 6)), wceVar3, 3072, 6);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                ss4 ss4Var4 = QazaqTourSettingsFragment.J1;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    t5a t5aVar = qazaqtourSettingsFragment.G1;
                    if (t5aVar == null) {
                        Intrinsics.l("embeddedUpsellDependencies");
                        throw null;
                    }
                    c6a.a(t5aVar, null, szr.K(-2128310792, wceVar4, new g00(qazaqtourSettingsFragment, (byte) 5)), wceVar4, 384, 2);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                ss4 ss4Var5 = QazaqTourSettingsFragment.J1;
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ss4 ss4Var6 = ss4.i;
                    bpy bpyVar = new bpy(R.string.manage_subscription_offline_dialog_title);
                    bpy bpyVar2 = new bpy(R.string.manage_subscription_offline_dialog_description);
                    bpy bpyVar3 = new bpy(R.string.got_it);
                    QazaqTourSettingsFragment qazaqtourSettingsFragment2 = this.c;
                    boolean zJ = wceVar5.j(qazaqtourSettingsFragment2);
                    Object objO0 = wceVar5.o0();
                    if (zJ || objO0 == pk5Var) {
                        ha haVar = new ha(0, qazaqtourSettingsFragment2, QazaqTourSettingsFragment.class, "dismissToast", "dismissToast()V", 0, (byte) 9);
                        wceVar5.R0(haVar);
                        objO0 = haVar;
                    }
                    tb60 tb60Var = new tb60(bpyVar3, (Function0) ((dfh) objO0));
                    boolean zJ2 = wceVar5.j(qazaqtourSettingsFragment2);
                    Object objO1 = wceVar5.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        ha haVar2 = new ha(0, qazaqtourSettingsFragment2, QazaqTourSettingsFragment.class, "dismissToast", "dismissToast()V", 0, (byte) 10);
                        wceVar5.R0(haVar2);
                        objO1 = haVar2;
                    }
                    ss4Var6.k(bpyVar, tb60Var, null, bpyVar2, null, (Function0) ((dfh) objO1), null, null, wceVar5, 0, 212);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ss4 ss4Var7 = QazaqTourSettingsFragment.J1;
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    boolean zJ3 = wceVar6.j(qazaqtourSettingsFragment);
                    Object objO2 = wceVar6.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new i00(qazaqtourSettingsFragment, b3);
                        wceVar6.R0(objO2);
                    }
                    j.a.a(384, wceVar6, null, (Function1) objO2);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                ss4 ss4Var8 = QazaqTourSettingsFragment.J1;
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    e3o e3oVar = e3o.u;
                    bpy bpyVar4 = new bpy(R.string.manage_subscription_load_failure_toast);
                    QazaqTourSettingsFragment qazaqtourSettingsFragment3 = this.c;
                    boolean zJ4 = wceVar7.j(qazaqtourSettingsFragment3);
                    Object objO3 = wceVar7.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        ha haVar3 = new ha(0, qazaqtourSettingsFragment3, QazaqTourSettingsFragment.class, "dismissToast", "dismissToast()V", 0, (byte) 12);
                        wceVar7.R0(haVar3);
                        objO3 = haVar3;
                    }
                    e3oVar.f(bpyVar4, (Function0) ((dfh) objO3), null, c39.SHORT, null, null, null, null, mwy.b, null, null, false, wceVar7, 100666368, 0, 3828);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ss4 ss4Var9 = QazaqTourSettingsFragment.J1;
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar8.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1790104412, wceVar8, new g00(qazaqtourSettingsFragment, (byte) 8)), wceVar8, 3072, 6);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                ss4 ss4Var10 = QazaqTourSettingsFragment.J1;
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    QazaqTourSettingsFragment qazaqtourSettingsFragment4 = this.c;
                    uhl uhlVarD0 = ut3.d0(qazaqtourSettingsFragment4.i0().r, wceVar9, 0);
                    boolean zJ5 = wceVar9.j(qazaqtourSettingsFragment4);
                    Object objO4 = wceVar9.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        ha haVar4 = new ha(0, qazaqtourSettingsFragment4, QazaqTourSettingsFragment.class, "dismissToast", "dismissToast()V", 0, (byte) 11);
                        wceVar9.R0(haVar4);
                        objO4 = haVar4;
                    }
                    Function0 function0 = (Function0) ((dfh) objO4);
                    i1r i1rVar = (i1r) uhlVarD0.getValue();
                    boolean zJ6 = wceVar9.j(qazaqtourSettingsFragment4);
                    Object objO5 = wceVar9.o0();
                    if (zJ6 || objO5 == pk5Var) {
                        objO5 = new i00(qazaqtourSettingsFragment4, b2);
                        wceVar9.R0(objO5);
                    }
                    tsi.h(true, function0, null, false, i1rVar, null, null, (Function1) objO5, wceVar9, 6, 108);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
        }
    }
}
