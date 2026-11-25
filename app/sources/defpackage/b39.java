package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class b39 {
    public static final bx9 a;
    public static final bx9 b;
    public static final bx9 c;
    public static final bx9 d;
    public static final bx9 e;
    public static final bx9 f;
    public static final bx9 g;
    public static final bx9 h;

    static {
        byte b2 = 1;
        a = new bx9(va6.d, b2);
        b = new bx9(new bk((byte) 6), b2);
        c = new bx9(new bk((byte) 7), b2);
        d = new bx9(new bk((byte) 8), b2);
        e = new bx9(new bk((byte) 9), b2);
        byte b3 = 10;
        byte b4 = 0;
        f = new bx9(new bk(b3), b4);
        g = new bx9(new bk(b3), b4);
        h = new bx9(new bk((byte) 11), b4);
    }

    public static final void a(k8 k8Var, boolean z, phy phyVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean zD;
        phy phyVar2;
        uxu uxuVar;
        k8Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1023666885);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(k8Var) : wceVar.j(k8Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                zD = z;
                int i4 = wceVar.i(zD) ? 32 : 16;
                i3 |= i4;
            } else {
                zD = z;
            }
            i3 |= i4;
        } else {
            zD = z;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                phyVar2 = phyVar;
                int i5 = wceVar.h(phyVar2) ? 256 : 128;
                i3 |= i5;
            } else {
                phyVar2 = phyVar;
            }
            i3 |= i5;
        } else {
            phyVar2 = phyVar;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        boolean z2 = true;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                if ((i2 & 2) != 0) {
                    zD = szr.D(wceVar);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    phyVar2 = new phy();
                    i3 &= -897;
                }
            } else {
                wceVar.w0();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            wceVar.x();
            if ((((i3 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 || !wceVar.i(zD)) && (i3 & 48) != 32) {
                z2 = false;
            }
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                hp8 hp8Var = zD ? tw8.c : tw8.b;
                hp8Var.getClass();
                sw8 sw8Var = new sw8(hp8Var);
                wceVar.R0(sw8Var);
                objO0 = sw8Var;
            }
            sw8 sw8Var2 = (sw8) objO0;
            hp8 hp8Var2 = sw8Var2.a;
            boolean zH = wceVar.h(hp8Var2);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                uat uatVar = h39.a;
                ioy ioyVar = new ioy(((vz4) hp8Var2.get("colorTextPrimary")).a, 0L, null, null, h39.d, 0L, null, 0, 0L, null, null, 0, 16777182);
                ioy ioyVar2 = new ioy(((vz4) hp8Var2.get("colorTextPrimary")).a, 0L, null, null, h39.e, 0L, null, 0, 0L, null, null, 0, 16777182);
                grd grdVar = grd.d;
                ioy ioyVarA = ioy.a(ioyVar2, 0L, y29.j, grdVar, null, e39.LetterSpacing700.m400getValueXSAIIZE(), f39.LineHeight700.m407getValueXSAIIZE(), null, null, 16646009);
                ioy ioyVarA2 = ioy.a(ioyVar2, 0L, y29.i, grdVar, null, e39.LetterSpacing600.m400getValueXSAIIZE(), f39.LineHeight600.m407getValueXSAIIZE(), null, null, 16646009);
                ioy ioyVarA3 = ioy.a(ioyVar2, 0L, y29.h, grdVar, null, e39.LetterSpacing500.m400getValueXSAIIZE(), f39.LineHeight500.m407getValueXSAIIZE(), null, null, 16646009);
                ioy ioyVarA4 = ioy.a(ioyVar2, 0L, y29.g, grdVar, null, e39.LetterSpacing400.m400getValueXSAIIZE(), f39.LineHeight400.m407getValueXSAIIZE(), null, null, 16646009);
                long j = y29.f;
                f39 f39Var = f39.LineHeightDefault;
                long jM407getValueXSAIIZE = f39Var.m407getValueXSAIIZE();
                e39 e39Var = e39.LetterSpacing300;
                ioy ioyVarA5 = ioy.a(ioyVar, 0L, j, grdVar, null, e39Var.m400getValueXSAIIZE(), jM407getValueXSAIIZE, null, null, 16645945);
                long j2 = y29.e;
                long jM407getValueXSAIIZE2 = f39Var.m407getValueXSAIIZE();
                e39 e39Var2 = e39.LetterSpacing200;
                ioy ioyVarA6 = ioy.a(ioyVar, 0L, j2, grdVar, null, e39Var2.m400getValueXSAIIZE(), jM407getValueXSAIIZE2, null, null, 16645945);
                long j3 = y29.c;
                long jM407getValueXSAIIZE3 = f39Var.m407getValueXSAIIZE();
                e39 e39Var3 = e39.LetterSpacing100;
                ioy ioyVarA7 = ioy.a(ioyVar, 0L, j3, grdVar, null, e39Var3.m400getValueXSAIIZE(), jM407getValueXSAIIZE3, null, null, 16645945);
                grd grdVar2 = grd.c;
                ioy ioyVarA8 = ioy.a(ioyVar, 0L, j, grdVar2, null, e39Var.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945);
                ioy ioyVarA9 = ioy.a(ioyVar, 0L, j2, grdVar2, null, e39Var2.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945);
                long j4 = y29.d;
                long jM407getValueXSAIIZE4 = f39Var.m407getValueXSAIIZE();
                e39 e39Var4 = e39.LetterSpacing150;
                ioy ioyVarA10 = ioy.a(ioyVar, 0L, j4, grdVar2, null, e39Var4.m400getValueXSAIIZE(), jM407getValueXSAIIZE4, null, null, 16645945);
                ioy ioyVarA11 = ioy.a(ioyVar, 0L, j3, grdVar2, null, e39Var3.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945);
                long j5 = y29.b;
                long jM407getValueXSAIIZE5 = f39Var.m407getValueXSAIIZE();
                e39 e39Var5 = e39.LetterSpacing50;
                ioy ioyVarA12 = ioy.a(ioyVar, 0L, j5, grdVar, null, e39Var5.m400getValueXSAIIZE(), jM407getValueXSAIIZE5, null, null, 16645945);
                ioy ioyVarA13 = ioy.a(ioyVar, 0L, j, grdVar, null, e39Var.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945);
                objO1 = new i39(ioyVarA7, ioyVarA6, ioyVarA5, ioyVarA4, ioyVarA3, ioyVarA2, ioyVarA, ioy.a(ioyVar, 0L, j3, grdVar2, null, e39Var3.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945), ioy.a(ioyVar, 0L, j2, grdVar2, null, e39Var2.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945), ioy.a(ioyVar, 0L, j, grdVar2, null, e39Var.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945), ioyVarA11, ioyVarA10, ioyVarA9, ioyVarA8, ioyVarA12, ioy.a(ioyVar, 0L, j3, grdVar, null, e39Var3.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945), ioy.a(ioyVar, 0L, j4, grdVar, null, e39Var4.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945), ioy.a(ioyVar, 0L, j2, grdVar, null, e39Var2.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945), ioyVarA13, ioy.a(ioyVar, 0L, j5, grd.e, null, e39Var5.m400getValueXSAIIZE(), f39Var.m407getValueXSAIIZE(), null, null, 16645945));
                wceVar.R0(objO1);
            }
            i39 i39Var = (i39) objO1;
            boolean zH2 = wceVar.h(hp8Var2);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                w7w w7wVar = new w7w(uq50.M(new j210(500, 500, wx9.d), y2t.Restart, 4), 3, 25.0f, iz4.j(new vz4(vz4.c(((vz4) hp8Var2.get("colorBackgroundPrimary")).a, 0.0f)), new vz4(vz4.c(((vz4) hp8Var2.get("colorBackgroundPrimary")).a, 1.0f)), new vz4(vz4.c(((vz4) hp8Var2.get("colorBackgroundPrimary")).a, 0.0f))), iz4.j(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)), 200.0f);
                wceVar.R0(w7wVar);
                objO2 = w7wVar;
            }
            uhl uhlVarD0 = ut3.d0(ox8.c, wceVar, 0);
            cor corVarA = a.a(sw8Var2);
            cor corVarA2 = c.a(i39Var);
            cor corVarA3 = x7w.b.a((w7w) objO2);
            uxu.Companion.getClass();
            Configuration configuration = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
            Iterator it = CollectionsKt.A0(uxu.getEntries()).iterator();
            do {
                if (!it.hasNext()) {
                    wg3.r("Collection contains no element matching the predicate.");
                    return;
                }
                uxuVar = (uxu) it.next();
            } while (fp9.a(configuration.screenWidthDp, uxuVar.m650getMaxWidthD9Ej5fM()) > 0);
            cor corVarA4 = e.a(uxuVar);
            Boolean bool = (Boolean) uhlVarD0.getValue();
            bool.getClass();
            isg.c(new cor[]{corVarA, corVarA2, corVarA3, corVarA4, f.a(bool), g.a(Boolean.valueOf(zD)), b.a(k8Var), h.a(phyVar2)}, szr.K(1513414533, wceVar, new ux(gh5Var, (byte) 6)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        boolean z3 = zD;
        phy phyVar3 = phyVar2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z29(k8Var, z3, phyVar3, gh5Var, i, i2, (byte) 0);
        }
    }

    public static final void b(k8 k8Var, boolean z, phy phyVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z2;
        phy phyVar2;
        boolean zD;
        int i4;
        boolean z3;
        phy phyVar3;
        k8Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1240525132);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(k8Var) : wceVar.j(k8Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && wceVar.i(z)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && wceVar.h(phyVar)) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                if ((i2 & 2) != 0) {
                    zD = szr.D(wceVar);
                    i3 &= -113;
                } else {
                    zD = z;
                }
                if ((i2 & 4) != 0) {
                    i4 = i3 & (-897);
                    z3 = zD;
                    phyVar3 = new phy();
                } else {
                    i4 = i3;
                    z3 = zD;
                    phyVar3 = phyVar;
                }
            } else {
                wceVar.w0();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                phyVar3 = phyVar;
                i4 = i3;
                z3 = z;
            }
            wceVar.x();
            a(k8Var, z3, phyVar3, szr.K(1445537238, wceVar, new ne7(z3, gh5Var, b2)), wceVar, (i4 & 896) | (i4 & 14) | 3072 | (i4 & SyslogConstants.LOG_ALERT), 0);
            phyVar2 = phyVar3;
            z2 = z3;
        } else {
            wceVar.w0();
            z2 = z;
            phyVar2 = phyVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z29(k8Var, z2, phyVar2, gh5Var, i, i2, (byte) 1);
        }
    }
}
