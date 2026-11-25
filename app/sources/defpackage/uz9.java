package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Pair;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uz9 {
    public static final /* synthetic */ int e = 0;
    public final sd5 a;
    public final xp30 b;
    public final yif c;
    public final v2y d;

    static {
        Regex regex = vua.a;
    }

    public uz9(sd5 sd5Var, xp30 xp30Var, yif yifVar, vua vuaVar, n030 n030Var) {
        yifVar.getClass();
        this.a = sd5Var;
        this.b = xp30Var;
        this.c = yifVar;
        this.d = myh.b(new p77(n030Var, (byte) 2));
    }

    public final tfg a(rz9 rz9Var) {
        Pair pair;
        st7 rt7Var;
        String value;
        int i = sz9.a[((vok) this.d.getValue()).ordinal()];
        if (i == 1) {
            pair = new Pair(Integer.valueOf(R.string.distance_kilometers_unit_only_ultra_short), Integer.valueOf(R.string.elevation_meters_unit_only_ultra_short));
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            pair = new Pair(Integer.valueOf(R.string.distance_miles_unit_only_ultra_short), Integer.valueOf(R.string.elevation_feet_unit_only_ultra_short));
        }
        int iIntValue = ((Number) pair.b).intValue();
        int iIntValue2 = ((Number) pair.c).intValue();
        uj7 uj7Var = new uj7(new bpy(R.string.length_label_ultra_short), new rt7(rz9Var.a), new bpy(iIntValue));
        uj7 uj7Var2 = new uj7(new bpy(R.string.elevation_gain_label_ultra_short), new rt7(rz9Var.b), new bpy(iIntValue2));
        bpy bpyVar = new bpy(R.string.estimated_time_label_ultra_short);
        String str = rz9Var.c;
        str.getClass();
        Regex regex = (Regex) this.b.b;
        if (regex.a(str)) {
            alk alkVarB = Regex.b(regex, str);
            char cG = (alkVarB == null || (value = alkVarB.getValue()) == null) ? (char) 8211 : sdx.G(value);
            List listB0 = StringsKt.b0(str, new char[]{cG});
            rt7Var = new qt7(dpy.f((CharSequence) (listB0.size() > 0 ? listB0.get(0) : "")), dpy.f((CharSequence) (1 < listB0.size() ? listB0.get(1) : "")), cG);
        } else {
            rt7Var = new rt7(new apy(str));
        }
        return isg.H(uj7Var, uj7Var2, new uj7(bpyVar, rt7Var, rz9Var.d));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(se7 se7Var, t1u t1uVar, String str, cr7 cr7Var, f3a f3aVar, boolean z, yk6 yk6Var) {
        tz9 tz9Var;
        rz9 rz9Var;
        String strB;
        String str2;
        cr7 cr7Var2;
        boolean z2;
        se7 se7Var2;
        rz9 rz9Var2;
        f3a f3aVar2;
        t1u t1uVar2;
        String strB2;
        String str3;
        if (yk6Var instanceof tz9) {
            tz9Var = (tz9) yk6Var;
            int i = tz9Var.q;
            if ((i & Level.ALL_INT) != 0) {
                tz9Var.q = i - Level.ALL_INT;
            } else {
                tz9Var = new tz9(this, yk6Var);
            }
        } else {
            tz9Var = new tz9(this, yk6Var);
        }
        Object objB = tz9Var.o;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tz9Var.q;
        v2y v2yVar = this.d;
        if (i2 == 0) {
            hzg.W(objB);
            q1u q1uVar = t1uVar.g;
            double d = t1uVar.b;
            double d2 = t1uVar.f;
            String str4 = q1uVar != null ? q1uVar.a : null;
            if (str4 == null) {
                str4 = "";
            }
            String strA = vua.a(str4, false);
            q1u q1uVar2 = t1uVar.g;
            String str5 = q1uVar2 != null ? q1uVar2.b : null;
            if (str5 == null) {
                str5 = "";
            }
            String string = StringsKt.r0(c.q(str5, Marker.ANY_NON_NULL_MARKER, "", false)).toString();
            int i3 = sz9.a[((vok) v2yVar.getValue()).ordinal()];
            if (i3 == 1) {
                double dI = n3l.i(d2);
                if (dI >= 1000.0d) {
                    strB = ec10.c(dI);
                    strB.getClass();
                } else {
                    strB = ec10.b(dI);
                    strB.getClass();
                }
                apy apyVar = new apy(strB);
                String strC = ec10.c(d);
                rz9Var = new rz9(apyVar, yjx.g(strC, strC), strA, dpy.f(string));
            } else {
                if (i3 != 2) {
                    k530.a();
                    return null;
                }
                double dJ = n3l.j(d2);
                if (dJ >= 1000.0d) {
                    strB2 = ec10.c(dJ);
                    strB2.getClass();
                } else {
                    strB2 = ec10.b(dJ);
                    strB2.getClass();
                }
                apy apyVar2 = new apy(strB2);
                String strC2 = ec10.c(n3l.h(d));
                strC2.getClass();
                rz9Var = new rz9(apyVar2, new apy(strC2), strA, dpy.f(string));
            }
            tee teeVar = tee.b;
            tz9Var.h = se7Var;
            tz9Var.i = t1uVar;
            str2 = str;
            tz9Var.j = str2;
            cr7Var2 = cr7Var;
            tz9Var.k = cr7Var2;
            tz9Var.l = f3aVar;
            tz9Var.m = rz9Var;
            z2 = z;
            tz9Var.n = z2;
            tz9Var.q = 1;
            objB = ((zif) this.c).b(teeVar, tz9Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
            se7Var2 = se7Var;
            rz9Var2 = rz9Var;
            f3aVar2 = f3aVar;
            t1uVar2 = t1uVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = tz9Var.n;
            rz9Var2 = tz9Var.m;
            f3aVar2 = tz9Var.l;
            cr7 cr7Var3 = tz9Var.k;
            String str6 = tz9Var.j;
            t1uVar2 = tz9Var.i;
            se7Var2 = tz9Var.h;
            hzg.W(objB);
            cr7Var2 = cr7Var3;
            str2 = str6;
            z2 = z3;
        }
        boolean z4 = z2 && ((Boolean) objB).booleanValue();
        String str7 = se7Var2.a;
        m57 m57Var = se7Var2.c;
        ag7 ag7Var = new ag7(new apy(str7), str2, m57Var.b, a(rz9Var2), m57Var.c);
        yf7 yf7Var = new yf7(new o1a((vok) v2yVar.getValue(), null, cr7Var2.a, new b3a(), cr7Var2.b), f3aVar2);
        int i4 = (str2 == null || StringsKt.T(str2)) ? 390 : 420;
        r1u r1uVar = t1uVar2.h;
        return new rj7(ag7Var, yf7Var, i4, z4, t1uVar2.f, ((r1uVar == null || (str3 = r1uVar.c) == null) && (str3 = se7Var2.b) == null) ? "" : str3, cr7Var2.c, cr7Var2.d, 4);
    }

    public final tfg c() {
        return a(new rz9(new bpy(R.string.map_stat_default_distance), new bpy(R.string.map_stat_default_elevation_gain), "0", new bpy(R.string.time_hours_unit_only_ultra_short)));
    }
}
