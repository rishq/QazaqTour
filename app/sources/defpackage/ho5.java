package defpackage;

import android.content.Context;
import android.os.LocaleList;
import android.text.format.DateFormat;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ho5 {
    public static final DateTimeFormatter e = DateTimeFormatter.ofPattern("HH:mm");
    public static final DateTimeFormatter f = DateTimeFormatter.ofPattern("h:mm a");
    public final Context a;
    public final s0o b;
    public final s9 c;
    public final kpe d;

    public ho5(Context context, s0o s0oVar, s9 s9Var, kpe kpeVar) {
        s0oVar.getClass();
        s9Var.getClass();
        kpeVar.getClass();
        this.a = context;
        this.b = s0oVar;
        this.c = s9Var;
        this.d = kpeVar;
    }

    public static tfg d(boolean z, boolean z2, py20 py20Var) {
        Object eb10Var = new eb10(z ? R.raw.conditions_unentitled_card_temperature_metric : R.raw.conditions_unentitled_card_temperature_imperial);
        bb10 bb10Var = new bb10(z2 ? R.raw.conditions_unentitled_card_ground_conditions_english : R.raw.conditions_unentitled_card_ground_conditions_non_english);
        cb10 cb10Var = new cb10(z ? R.raw.conditions_unentitled_card_precipitation_metric : R.raw.conditions_unentitled_card_precipitation_imperial);
        db10 db10Var = new db10(z ? R.raw.conditions_unentitled_card_snow_depth_metric : R.raw.conditions_unentitled_card_snow_depth_imperial);
        vei veiVarB = a.b();
        veiVarB.add(eb10Var);
        veiVarB.add(bb10Var);
        veiVarB.add(cb10Var);
        veiVarB.add(db10Var);
        tfg tfgVarC0 = isg.c0(a.a(veiVarB));
        if (py20Var == null) {
            return tfgVarC0;
        }
        int i = co5.b[py20Var.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                k530.a();
                return null;
            }
            eb10Var = cb10Var;
        }
        return isg.c0(CollectionsKt.s0(a.c(eb10Var), CollectionsKt.o0(eb10Var, tfgVarC0)));
    }

    public static uoy f(ub10 ub10Var) {
        return dpy.e(R.string.temperature_degree_symbol, dpy.f(String.valueOf(gmk.a(ub10Var.getValue()))));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    public static ln5 i(wx20 wx20Var) {
        bo5 bo5Var;
        x8g x8gVar;
        vx20 vx20Var = wx20Var.a;
        if (vx20Var != null) {
            ex8 ex8Var = ex8.A;
            ax8 ax8Var = ax8.g;
            switch (co5.c[vx20Var.ordinal()]) {
                case 1:
                    mx8 mx8Var = mx8.a;
                    bo5Var = new bo5(ex8Var, val.Moderate);
                    break;
                case 2:
                    mx8 mx8Var2 = mx8.a;
                    bo5Var = new bo5(ex8Var, val.High);
                    break;
                case 3:
                    mx8 mx8Var3 = mx8.a;
                    bo5Var = new bo5(ex8Var, val.VeryHigh);
                    break;
                case 4:
                    mx8 mx8Var4 = mx8.a;
                    bo5Var = new bo5(ax8Var, t.Poor);
                    break;
                case 5:
                    mx8 mx8Var5 = mx8.a;
                    bo5Var = new bo5(ax8Var, t.VeryPoor);
                    break;
                case 6:
                    mx8 mx8Var6 = mx8.a;
                    bo5Var = new bo5(ax8Var, t.ExtremelyPoor);
                    break;
                default:
                    bo5Var = null;
                    break;
            }
        } else {
            bo5Var = null;
        }
        woy woyVarH = dpy.h(wx20Var.c);
        jy20 jy20Var = wx20Var.b;
        if (jy20Var != null) {
            y8g y8gVar = (y8g) ky20.a.get(Integer.valueOf(jy20Var.a));
            if (y8gVar == null || (x8gVar = y8gVar.a) == null) {
                mx8 mx8Var7 = mx8.a;
                x8gVar = ex8.I;
            }
        } else {
            x8gVar = bo5Var != null ? bo5Var.a : null;
        }
        return new ln5(woyVarH, x8gVar, bo5Var != null ? bo5Var.b : null, wx20Var.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object a(qy20 qy20Var, gy20 gy20Var, yk6 yk6Var) {
        do5 do5Var;
        pn5 pn5Var;
        qlo qloVar;
        sn5 sn5Var;
        sn5 sn5Var2;
        lz20 lz20Var;
        tfg tfgVar;
        ln5 ln5Var;
        ny20 ny20Var;
        if (yk6Var instanceof do5) {
            do5Var = (do5) yk6Var;
            int i = do5Var.o;
            if ((i & Level.ALL_INT) != 0) {
                do5Var.o = i - Level.ALL_INT;
            } else {
                do5Var = new do5(this, yk6Var);
            }
        } else {
            do5Var = new do5(this, yk6Var);
        }
        Object obj = do5Var.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = do5Var.o;
        if (i2 == 0) {
            hzg.W(obj);
            lz20 lz20VarJ = j(qy20Var);
            py20 py20Var = qy20Var.e;
            wx20 wx20Var = qy20Var.k;
            ln5 ln5VarI = wx20Var != null ? i(wx20Var) : null;
            fy20 fy20Var = gy20Var.a;
            apy apyVarF = dpy.f(fy20Var.a);
            apy apyVarF2 = dpy.f(fy20Var.b);
            x8g x8gVarF = b0f.F(fy20Var.c);
            Integer num = fy20Var.e;
            int i3 = co5.a[fy20Var.d.ordinal()];
            if (i3 == 1) {
                pn5Var = pn5.Reviews;
            } else {
                if (i3 != 2) {
                    k530.a();
                    return null;
                }
                pn5Var = pn5.Weather;
            }
            qn5 qn5Var = new qn5(apyVarF, apyVarF2, x8gVarF, num, pn5Var, fy20Var.c);
            dy20 dy20Var = gy20Var.b;
            on5 on5Var = new on5(dpy.f(dy20Var.a), dpy.f(dy20Var.b), b0f.F(dy20Var.c));
            dy20 dy20Var2 = gy20Var.c;
            tfg tfgVarH = isg.H(qn5Var, on5Var, new on5(dpy.f(dy20Var2.a), dpy.f(dy20Var2.b), b0f.F(dy20Var2.c)));
            long j = qy20Var.a;
            int[] iArr = co5.b;
            int i4 = iArr[py20Var.ordinal()];
            if (i4 == 1 || i4 == 2) {
                qloVar = qlo.TemperatureOverlay;
            } else {
                if (i4 != 3 && i4 != 4) {
                    k530.a();
                    return null;
                }
                qloVar = qlo.PrecipitationOverlay;
            }
            ri1.a.getClass();
            ny20 ny20Var2 = new ny20(oie.w(ri1.a(this.a), j, false, null, false, 28), qloVar);
            int i5 = iArr[py20Var.ordinal()];
            if (i5 == 1) {
                sn5Var = sn5.NIGHT_CLEAR;
            } else if (i5 == 2) {
                sn5Var = sn5.DAY_CLEAR;
            } else if (i5 == 3) {
                sn5Var = sn5.DAY_RAINY;
            } else {
                if (i5 != 4) {
                    k530.a();
                    return null;
                }
                sn5Var = sn5.NIGHT_RAINY;
            }
            do5Var.h = lz20VarJ;
            do5Var.i = ln5VarI;
            do5Var.j = tfgVarH;
            do5Var.k = ny20Var2;
            do5Var.l = sn5Var;
            do5Var.o = 1;
            Enum enumA = this.d.a(mee.b, do5Var);
            if (enumA == vo6Var) {
                return vo6Var;
            }
            sn5Var2 = sn5Var;
            lz20Var = lz20VarJ;
            tfgVar = tfgVarH;
            ln5Var = ln5VarI;
            ny20Var = ny20Var2;
            obj = enumA;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sn5 sn5Var3 = do5Var.l;
            ny20 ny20Var3 = do5Var.k;
            tfg tfgVar2 = do5Var.j;
            ln5 ln5Var2 = do5Var.i;
            lz20 lz20Var2 = do5Var.h;
            hzg.W(obj);
            sn5Var2 = sn5Var3;
            ny20Var = ny20Var3;
            tfgVar = tfgVar2;
            lz20Var = lz20Var2;
            ln5Var = ln5Var2;
        }
        return new tn5(lz20Var, ln5Var, tfgVar, ny20Var, sn5Var2, (i1r) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, yk6 yk6Var) {
        eo5 eo5Var;
        vn5 vn5Var;
        tfg tfgVar;
        if (yk6Var instanceof eo5) {
            eo5Var = (eo5) yk6Var;
            int i = eo5Var.l;
            if ((i & Level.ALL_INT) != 0) {
                eo5Var.l = i - Level.ALL_INT;
            } else {
                eo5Var = new eo5(this, yk6Var);
            }
        } else {
            eo5Var = new eo5(this, yk6Var);
        }
        Object obj = eo5Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = eo5Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            gdt gdtVar = this.b.isConnected() ? gdt.Default : gdt.Offline;
            if (z) {
                return new mn5(gdtVar);
            }
            vn5Var = new vn5(gdtVar);
            ws10 ws10Var = this.c.a.k;
            ws10Var.getClass();
            tfg tfgVarD = d(ws10Var.u(), h(), null);
            eo5Var.h = vn5Var;
            eo5Var.i = tfgVarD;
            eo5Var.l = 1;
            Enum enumA = this.d.a(mee.b, eo5Var);
            if (enumA == vo6Var) {
                return vo6Var;
            }
            obj = enumA;
            tfgVar = tfgVarD;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tfgVar = eo5Var.i;
            vn5Var = eo5Var.h;
            hzg.W(obj);
        }
        return new zn5(vn5Var, tfgVar, null, (i1r) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(boolean z, yk6 yk6Var) {
        fo5 fo5Var;
        tfg tfgVar;
        wn5 wn5Var;
        if (yk6Var instanceof fo5) {
            fo5Var = (fo5) yk6Var;
            int i = fo5Var.l;
            if ((i & Level.ALL_INT) != 0) {
                fo5Var.l = i - Level.ALL_INT;
            } else {
                fo5Var = new fo5(this, yk6Var);
            }
        } else {
            fo5Var = new fo5(this, yk6Var);
        }
        Object obj = fo5Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fo5Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            if (z) {
                return nn5.a;
            }
            ws10 ws10Var = this.c.a.k;
            ws10Var.getClass();
            tfg tfgVarD = d(ws10Var.u(), h(), null);
            wn5 wn5Var2 = wn5.a;
            fo5Var.h = wn5Var2;
            fo5Var.i = tfgVarD;
            fo5Var.l = 1;
            Enum enumA = this.d.a(mee.b, fo5Var);
            if (enumA == vo6Var) {
                return vo6Var;
            }
            obj = enumA;
            tfgVar = tfgVarD;
            wn5Var = wn5Var2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tfgVar = fo5Var.i;
            wn5Var = fo5Var.h;
            hzg.W(obj);
        }
        return new zn5(wn5Var, tfgVar, "", (i1r) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(qy20 qy20Var, yk6 yk6Var) {
        go5 go5Var;
        xn5 xn5Var;
        tfg tfgVar;
        String str;
        if (yk6Var instanceof go5) {
            go5Var = (go5) yk6Var;
            int i = go5Var.m;
            if ((i & Level.ALL_INT) != 0) {
                go5Var.m = i - Level.ALL_INT;
            } else {
                go5Var = new go5(this, yk6Var);
            }
        } else {
            go5Var = new go5(this, yk6Var);
        }
        Object obj = go5Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = go5Var.m;
        if (i2 == 0) {
            hzg.W(obj);
            lz20 lz20VarJ = j(qy20Var);
            wx20 wx20Var = qy20Var.k;
            xn5 xn5Var2 = new xn5(lz20VarJ, wx20Var != null ? i(wx20Var) : null);
            ri1.a.getClass();
            String strW = oie.w(ri1.a(this.a), qy20Var.a, false, null, false, 28);
            ws10 ws10Var = this.c.a.k;
            ws10Var.getClass();
            tfg tfgVarD = d(ws10Var.u(), h(), qy20Var.e);
            go5Var.h = xn5Var2;
            go5Var.i = strW;
            go5Var.j = tfgVarD;
            go5Var.m = 1;
            Enum enumA = this.d.a(mee.b, go5Var);
            if (enumA == vo6Var) {
                return vo6Var;
            }
            xn5Var = xn5Var2;
            obj = enumA;
            tfgVar = tfgVarD;
            str = strW;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tfgVar = go5Var.j;
            str = go5Var.i;
            xn5Var = go5Var.h;
            hzg.W(obj);
        }
        return new zn5(xn5Var, tfgVar, str, (i1r) obj);
    }

    public final apy g(ZonedDateTime zonedDateTime) {
        String str = zonedDateTime.format((DateFormat.is24HourFormat(this.a) ? e : f).withLocale(Locale.getDefault()));
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return yjx.g(lowerCase, lowerCase);
    }

    public final boolean h() {
        LocaleList locales = this.a.getResources().getConfiguration().getLocales();
        locales.getClass();
        if (locales.isEmpty()) {
            return true;
        }
        Locale locale = locales.get(0);
        return Intrinsics.f(locale != null ? locale.getLanguage() : null, Locale.ENGLISH.getLanguage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final lz20 j(qy20 qy20Var) {
        x8g x8gVar;
        uoy uoyVarF;
        bgy bgyVar;
        vrx vrxVar;
        String str = qy20Var.d;
        ub10 ub10Var = qy20Var.g;
        ub10 ub10Var2 = qy20Var.f;
        apy apyVarF = dpy.f(str);
        y8g y8gVar = (y8g) ky20.a.get(Integer.valueOf(qy20Var.c));
        if (y8gVar == null || (x8gVar = y8gVar.a) == null) {
            mx8 mx8Var = mx8.a;
            x8gVar = ex8.I;
        }
        x8g x8gVar2 = x8gVar;
        ub10 ub10Var3 = qy20Var.h;
        uoy uoyVarF2 = ub10Var3 != null ? f(ub10Var3) : f(ub10Var2);
        ub10 ub10Var4 = ub10Var3 == null ? ub10Var : null;
        if (ub10Var4 != null) {
            uoyVarF = f(ub10Var4);
            bgyVar = null;
        } else {
            uoyVarF = null;
            bgyVar = null;
        }
        zfy zfyVar = new zfy(uoyVarF2, uoyVarF);
        bgy bgyVar2 = ub10Var3 == null ? bgyVar : new bgy(f(ub10Var2), f(ub10Var));
        Integer num = qy20Var.m;
        Object xxqVar = num != null ? new xxq(new apy(rr4.h(num.intValue(), "%"))) : bgyVar;
        ZonedDateTime zonedDateTime = qy20Var.i;
        if (zonedDateTime != null) {
            apy apyVarG = g(zonedDateTime);
            ZonedDateTime zonedDateTime2 = qy20Var.j;
            vrxVar = zonedDateTime2 != null ? new vrx(apyVarG, g(zonedDateTime2)) : bgyVar;
        } else {
            vrxVar = bgyVar;
        }
        return new lz20(apyVarF, x8gVar2, zfyVar, bgyVar2, xxqVar, vrxVar);
    }
}
