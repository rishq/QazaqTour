package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tnf implements a4e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tnf(m1i m1iVar, Function1 function1, boolean z, ket ketVar) {
        this.e = m1iVar;
        this.c = function1;
        this.d = z;
        this.f = ketVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ee  */
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String string;
        byte b = this.b;
        Object objA = null;
        boolean z = false;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                gpf gpfVar = (gpf) obj6;
                y3e y3eVar = (y3e) obj5;
                Integer num = (Integer) obj2;
                int iIntValue = num.intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    Function1 function1 = this.c;
                    boolean zH = wceVar.h(function1);
                    int i = iIntValue2 & SyslogConstants.LOG_ALERT;
                    boolean z2 = zH | (i == 32);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    Object obj7 = objO0;
                    if (z2 || objO0 == pk5Var) {
                        go3 go3Var = new go3(function1, iIntValue, z ? 1 : 0, (byte) 5);
                        wceVar.R0(go3Var);
                        obj7 = go3Var;
                    }
                    isg.k(wceVar, num, (Function2) obj7);
                    tfg tfgVar = gpfVar.c;
                    zof zofVar = (zof) CollectionsKt.W(iIntValue, tfgVar);
                    String str = zofVar != null ? zofVar.b : null;
                    zof zofVar2 = (zof) CollectionsKt.W(iIntValue, tfgVar);
                    String str2 = zofVar2 != null ? zofVar2.c : null;
                    if (iIntValue == 0) {
                        wceVar.F0(-219962385);
                        pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                        pcgVar.c = str;
                        pcgVar.g = str;
                        pcgVar.o = eu3.ENABLED;
                        objA = pcgVar.a();
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-219722042);
                        wceVar.w(false);
                        zof zofVar3 = (zof) CollectionsKt.W(iIntValue, tfgVar);
                        if (zofVar3 != null) {
                            objA = zofVar3.b;
                        }
                    }
                    boolean z3 = (iIntValue == tfgVar.size() - 1) && (tfgVar.b.size() > 1);
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    boolean z4 = gpfVar.e;
                    String strD0 = uq50.d0(wceVar, R.string.details_hero_photo_on_click_label);
                    boolean zH2 = wceVar.h(y3eVar) | (i == 32) | wceVar.h(str) | wceVar.h(str2);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        nbf nbfVar = new nbf((Object) y3eVar, iIntValue, (Object) str, (Object) str2, (byte) 2);
                        wceVar.R0(nbfVar);
                        objO1 = nbfVar;
                    }
                    doj.j(objA, z3, this.d, b.c(o7lVarD, z4, strD0, null, (Function0) objO1, 12), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                m1i m1iVar = (m1i) obj6;
                ket ketVar = (ket) obj5;
                int iIntValue3 = ((Integer) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    ykt yktVar = (ykt) m1iVar.b(iIntValue3);
                    if (yktVar == null) {
                        wceVar2.F0(-546731343);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-546731342);
                        mri.m(yktVar, false, this.c, pjt.EditViaTrailDetails, 0, wceVar2, 3120, 16);
                        jy9 jy9Var = jy9.t;
                        jy9Var.D(null, null, 0.0f, wceVar2, 0, 7);
                        if (this.d) {
                            int i2 = iIntValue3 + 1;
                            if (i2 % 3 == 0) {
                                wceVar2.F0(-1230998448);
                                Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                                context.getClass();
                                int i3 = ((i2 / 4) - 1) % 3;
                                if (i3 == 0) {
                                    string = context.getString(R.string.ad_unit_android_reviews1);
                                    string.getClass();
                                } else if (i3 == 1) {
                                    string = context.getString(R.string.ad_unit_android_reviews2);
                                    string.getClass();
                                } else if (i3 != 2) {
                                    string = context.getString(R.string.ad_unit_android_reviews1);
                                    string.getClass();
                                } else {
                                    string = context.getString(R.string.ad_unit_android_reviews3);
                                    string.getClass();
                                }
                                z7j.l(string, null, ketVar, wceVar2, 0);
                                jy9Var.D(null, null, 0.0f, wceVar2, 0, 7);
                                wceVar2.w(false);
                            } else {
                                wceVar2.F0(-1230644800);
                                wceVar2.w(false);
                            }
                        } else {
                            wceVar2.F0(-1230644800);
                            wceVar2.w(false);
                        }
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ tnf(Function1 function1, gpf gpfVar, boolean z, y3e y3eVar) {
        this.c = function1;
        this.e = gpfVar;
        this.d = z;
        this.f = y3eVar;
    }
}
