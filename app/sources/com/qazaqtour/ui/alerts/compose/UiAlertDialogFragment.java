package com.qazaqtour.ui.alerts.compose;

import android.os.Bundle;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import com.qazaqtour.ui.alerts.compose.UiAlertDialogFragment;
import defpackage.apy;
import defpackage.f6s;
import defpackage.g810;
import defpackage.gct;
import defpackage.gh5;
import defpackage.h0x;
import defpackage.iaj;
import defpackage.kjy;
import defpackage.m710;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.szr;
import defpackage.wce;
import defpackage.xj00;
import defpackage.y;
import defpackage.z710;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/ui/alerts/compose/UiAlertDialogFragment;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "g810", "ui-alerts-compose"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UiAlertDialogFragment extends ComposeHostDialogFragment {
    public static final g810 t = new g810();
    public Function1 s = new m710(5);

    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, final int i) {
        Function2 function2;
        f6s f6sVarE;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-590797099);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                Object objO0 = iaj.o0(arguments);
                Throwable thB = gct.b(objO0);
                if (thB == null) {
                    z710 z710Var = (z710) objO0;
                    ss4 ss4Var = ss4.i;
                    apy apyVar = new apy(z710Var.b());
                    apy apyVar2 = new apy(z710Var.a());
                    gh5 gh5VarK = szr.K(926360982, wceVar, new xj00(z710Var, (byte) 5));
                    gh5 gh5VarK2 = szr.K(653924695, wceVar, new kjy(z710Var, this, (byte) 15));
                    boolean zJ = wceVar.j(this);
                    Object objO1 = wceVar.o0();
                    if (zJ || objO1 == qk5.a) {
                        objO1 = new h0x(this, (byte) 27);
                        wceVar.R0(objO1);
                    }
                    ss4Var.e(apyVar, null, apyVar2, gh5VarK, gh5VarK2, null, null, (Function0) objO1, null, null, wceVar, 27648, 0, 866);
                } else {
                    y.b("UiAlertDialogFragment", "Missing dialog arguments", thB);
                    f6sVarE = wceVar.E();
                    if (f6sVarE == null) {
                        return;
                    } else {
                        function2 = new Function2(this, i, b) { // from class: f810
                            public final /* synthetic */ byte b;
                            public final /* synthetic */ UiAlertDialogFragment c;

                            {
                                this.b = b;
                                this.c = this;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                byte b3 = this.b;
                                UiAlertDialogFragment uiAlertDialogFragment = this.c;
                                rk5 rk5Var2 = (rk5) obj;
                                ((Integer) obj2).getClass();
                                switch (b3) {
                                    case 0:
                                        uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                                        break;
                                    case 1:
                                        uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                                        break;
                                    default:
                                        uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    }
                }
            } else {
                y.c("UiAlertDialogFragment", "Dialog arguments not provided", true);
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(this, i, b2) { // from class: f810
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ UiAlertDialogFragment c;

                        {
                            this.b = b2;
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.b;
                            UiAlertDialogFragment uiAlertDialogFragment = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                                    break;
                                case 1:
                                    uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 2;
            function2 = new Function2(this, i, b3) { // from class: f810
                public final /* synthetic */ byte b;
                public final /* synthetic */ UiAlertDialogFragment c;

                {
                    this.b = b3;
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    UiAlertDialogFragment uiAlertDialogFragment = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                            break;
                        case 1:
                            uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                            break;
                        default:
                            uiAlertDialogFragment.d0(rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.s = new m710((byte) 6);
    }
}
