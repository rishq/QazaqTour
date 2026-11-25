package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.autofill.AutofillManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w21 extends unh implements a4e {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w21(x21 x21Var, bvh bvhVar) {
        super(4);
        this.i = x21Var;
        this.j = bvhVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        wb2 wb2Var;
        tf1 tf1Var;
        int i2;
        long jB;
        wly l05Var;
        int iH;
        byte b = this.h;
        Object obj5 = this.j;
        Object obj6 = this.i;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                int iIntValue3 = ((Number) obj3).intValue();
                int iIntValue4 = ((Number) obj4).intValue();
                x21 x21Var = (x21) obj6;
                Rect rect = x21Var.g;
                rect.set(iIntValue, iIntValue2, iIntValue3, iIntValue4);
                ((AutofillManager) x21Var.b.c).requestAutofill(x21Var.d, ((bvh) obj5).c, rect);
                return Unit.a;
            default:
                exh exhVar = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                exhVar.getClass();
                if ((iIntValue6 & 14) == 0) {
                    i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue6;
                } else {
                    i = iIntValue6;
                }
                if ((iIntValue6 & SyslogConstants.LOG_ALERT) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue5) ? 32 : 16;
                }
                if ((i & 731) == 146) {
                    wce wceVar = (wce) rk5Var;
                    if (wceVar.W()) {
                        wceVar.w0();
                    } else {
                        wb2Var = (wb2) ((List) obj6).get(iIntValue5);
                        wce wceVar2 = (wce) rk5Var;
                        wceVar2.G0(-506865988);
                        tf1Var = new tf1();
                        long jG = roy.g(13);
                        if (wb2Var.b.length() == 0) {
                            i2 = R.color.mapbox_gray;
                        } else {
                            i2 = R.color.mapbox_blue;
                        }
                        Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                        Resources resources = (Resources) wceVar2.n(AndroidCompositionLocals_androidKt.c);
                        Resources.Theme theme = context.getTheme();
                        ThreadLocal threadLocal = gbt.a;
                        jB = uq50.b(resources.getColor(i2, theme));
                        long j = qoy.c;
                        long j2 = vz4.j;
                        if (jB != 16) {
                            l05Var = new l05(jB);
                        } else {
                            l05Var = jy9.I;
                        }
                        iH = tf1Var.h(new nvw(l05Var, jG, null, null, null, null, null, j, null, null, null, j2, null, null, null, null));
                        try {
                            String upperCase = wb2Var.a.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            tf1Var.e(upperCase);
                            Unit unit = Unit.a;
                            tf1Var.g(iH);
                            vf1 vf1VarI = tf1Var.i();
                            wceVar2.w(false);
                            psg.c(vf1VarI, phw.v(exhVar.b(ut3.G0(l7l.b, 24.0f, 4.0f), 1.0f), 3), null, false, 0, 0, null, new d81((Function1) obj5, wb2Var, (byte) 11), rk5Var, 0);
                        } catch (Throwable th) {
                            tf1Var.g(iH);
                            throw th;
                        }
                    }
                } else {
                    wb2Var = (wb2) ((List) obj6).get(iIntValue5);
                    wce wceVar3 = (wce) rk5Var;
                    wceVar3.G0(-506865988);
                    tf1Var = new tf1();
                    long jG2 = roy.g(13);
                    if (wb2Var.b.length() == 0) {
                        i2 = R.color.mapbox_gray;
                    } else {
                        i2 = R.color.mapbox_blue;
                    }
                    Context context2 = (Context) wceVar3.n(AndroidCompositionLocals_androidKt.b);
                    Resources resources2 = (Resources) wceVar3.n(AndroidCompositionLocals_androidKt.c);
                    Resources.Theme theme2 = context2.getTheme();
                    ThreadLocal threadLocal2 = gbt.a;
                    jB = uq50.b(resources2.getColor(i2, theme2));
                    long j3 = qoy.c;
                    long j4 = vz4.j;
                    if (jB != 16) {
                        l05Var = new l05(jB);
                    } else {
                        l05Var = jy9.I;
                    }
                    iH = tf1Var.h(new nvw(l05Var, jG2, null, null, null, null, null, j3, null, null, null, j4, null, null, null, null));
                    String upperCase2 = wb2Var.a.toUpperCase(Locale.ROOT);
                    upperCase2.getClass();
                    tf1Var.e(upperCase2);
                    Unit unit2 = Unit.a;
                    tf1Var.g(iH);
                    vf1 vf1VarI2 = tf1Var.i();
                    wceVar3.w(false);
                    psg.c(vf1VarI2, phw.v(exhVar.b(ut3.G0(l7l.b, 24.0f, 4.0f), 1.0f), 3), null, false, 0, 0, null, new d81((Function1) obj5, wb2Var, (byte) 11), rk5Var, 0);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w21(List list, npj npjVar, int i, Function1 function1) {
        super(4);
        this.i = list;
        this.j = function1;
    }
}
