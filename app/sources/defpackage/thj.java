package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.c;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class thj {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object A(ozu ozuVar, float f, te1 te1Var, yk6 yk6Var) {
        fyu fyuVar;
        bls blsVar;
        if (yk6Var instanceof fyu) {
            fyuVar = (fyu) yk6Var;
            int i = fyuVar.j;
            if ((i & Level.ALL_INT) != 0) {
                fyuVar.j = i - Level.ALL_INT;
            } else {
                fyuVar = new fyu(yk6Var);
            }
        } else {
            fyuVar = new fyu(yk6Var);
        }
        Object obj = fyuVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = fyuVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            bls blsVar2 = new bls();
            Function2 ow1Var = new ow1(f, te1Var, blsVar2, null);
            fyuVar.h = blsVar2;
            fyuVar.j = 1;
            if (ozuVar.a(fil.Default, ow1Var, fyuVar) == obj2) {
                return obj2;
            }
            blsVar = blsVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            blsVar = fyuVar.h;
            hzg.W(obj);
        }
        return new Float(blsVar.b);
    }

    public static yol B(TypedValue typedValue, yol yolVar, yol yolVar2, String str, String str2) throws XmlPullParserException {
        if (yolVar == null || yolVar == yolVar2) {
            return yolVar == null ? yolVar2 : yolVar;
        }
        StringBuilder sbW = rr4.w("Type is ", str, " but found ", str2, ": ");
        sbW.append(typedValue.data);
        throw new XmlPullParserException(sbW.toString());
    }

    public static final o7l C(o7l o7lVar, i1r i1rVar, owt owtVar, rk5 rk5Var) {
        List listJ;
        o7lVar.getClass();
        i1rVar.getClass();
        int i = a3r.a[i1rVar.ordinal()];
        if (i == 1) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(-264968942);
            mx8 mx8Var = zfx.a;
            listJ = iz4.j(new vz4(py8.d.d(wceVar)), new vz4(oy8.d.d(wceVar)));
            wceVar.w(false);
        } else {
            if (i != 2) {
                throw yjx.p((wce) rk5Var, -264970090, false);
            }
            wce wceVar2 = (wce) rk5Var;
            wceVar2.F0(-264963214);
            mx8 mx8Var2 = zfx.a;
            listJ = iz4.j(new vz4(py8.d.d(wceVar2)), new vz4(ny8.d.d(wceVar2)));
            wceVar2.w(false);
        }
        o7l o7lVarI = hzg.i(o7lVar, owtVar);
        wce wceVar3 = (wce) rk5Var;
        boolean zJ = wceVar3.j(listJ);
        Object objO0 = wceVar3.o0();
        if (zJ || objO0 == qk5.a) {
            objO0 = new w94(listJ, (byte) 8);
            wceVar3.R0(objO0);
        }
        return yg8.x(o7lVarI, (Function1) objO0);
    }

    public static final String D(lb10 lb10Var, bc10 bc10Var) {
        bc10Var.getClass();
        int i = dc10.a[bc10Var.ordinal()];
        if (i == 1) {
            String strA = ec10.a(lb10Var.getValue());
            strA.getClass();
            return strA;
        }
        if (i == 2) {
            String strB = ec10.b(lb10Var.getValue());
            strB.getClass();
            return strB;
        }
        if (i != 3) {
            k530.a();
            return null;
        }
        String strC = ec10.c(lb10Var.getValue());
        strC.getClass();
        return strC;
    }

    public static final String E(Resources resources, long j, String str) {
        resources.getClass();
        str.getClass();
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.HOURS;
        long jQ = wu9.q(j, cv9Var);
        long jM = wu9.m(j, bb20.H0(jQ, cv9Var));
        cv9 cv9Var2 = cv9.MINUTES;
        long jQ2 = wu9.q(jM, cv9Var2);
        long jQ3 = wu9.q(wu9.m(jM, bb20.H0(jQ2, cv9Var2)), cv9.SECONDS);
        if (jQ > 0) {
            String string = resources.getString(R.string.accessibility_navigator_time_in_hours_minutes, str, Long.valueOf(jQ), Long.valueOf(jQ2));
            string.getClass();
            return string;
        }
        String string2 = resources.getString(R.string.accessibility_navigator_time_in_minutes_seconds, str, Long.valueOf(jQ2), Long.valueOf(jQ3));
        string2.getClass();
        return string2;
    }

    public static final String F(long j) {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.HOURS;
        long jQ = wu9.q(j, cv9Var);
        long jM = wu9.m(j, bb20.H0(jQ, cv9Var));
        cv9 cv9Var2 = cv9.MINUTES;
        long jQ2 = wu9.q(jM, cv9Var2);
        long jQ3 = wu9.q(wu9.m(jM, bb20.H0(jQ2, cv9Var2)), cv9.SECONDS);
        StringBuilder sb = new StringBuilder();
        if (jQ > 0) {
            sb.append(jQ);
            sb.append(ServerSentEventKt.COLON);
        }
        sb.append(jQ2);
        sb.append(ServerSentEventKt.COLON);
        sb.append(StringsKt.X(String.valueOf(jQ3), 2, '0'));
        return sb.toString();
    }

    public static final boolean G(String str, Map map, boolean z) {
        Object obj = map.get(str);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        return bool != null ? bool.booleanValue() : z;
    }

    public static final String H(dkl dklVar, int i) {
        dklVar.getClass();
        String strB = dklVar.b(i);
        return dklVar.a(i) ? ".".concat(strB) : strB;
    }

    public static final rci I(m1r m1rVar, rk5 rk5Var) {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.18f);
        Float fValueOf3 = Float.valueOf(0.0f);
        if (m1rVar.equals(rjq.a)) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(512360329);
            mx8 mx8Var = zfx.a;
            o19 o19Var = o19.d;
            rci rciVarH = ofj.H(new Pair[]{new Pair(fValueOf3, new vz4(vz4.c(o19Var.d(wceVar), 0.2f))), new Pair(fValueOf2, new vz4(vz4.c(n19.d.d(wceVar), 0.15f))), new Pair(fValueOf, new vz4(vz4.c(o19Var.d(wceVar), 0.3f)))}, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), 8);
            wceVar.w(false);
            return rciVarH;
        }
        if (!m1rVar.equals(cup.a)) {
            throw yjx.p((wce) rk5Var, 512359366, false);
        }
        wce wceVar2 = (wce) rk5Var;
        wceVar2.F0(512373961);
        mx8 mx8Var2 = zfx.a;
        j19 j19Var = j19.d;
        rci rciVarH2 = ofj.H(new Pair[]{new Pair(fValueOf3, new vz4(vz4.c(j19Var.d(wceVar2), 0.2f))), new Pair(fValueOf2, new vz4(vz4.c(i19.d.d(wceVar2), 0.15f))), new Pair(fValueOf, new vz4(vz4.c(j19Var.d(wceVar2), 0.3f)))}, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), 8);
        wceVar2.w(false);
        return rciVarH2;
    }

    public static String J() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    public static Enum K(Class cls, String str) {
        return Enum.valueOf(cls, str);
    }

    public static Intent L(Context context, ywn ywnVar) {
        context.getClass();
        ywnVar.getClass();
        Intent intent = new Intent(context, (Class<?>) ObservationsActivity.class);
        t8h t8hVar = u8h.d;
        t8hVar.getClass();
        intent.putExtra("start_destination", t8hVar.c(ywn.Companion.serializer(), ywnVar));
        intent.addFlags(268435456);
        return intent;
    }

    public static ogk M(String str) {
        str.getClass();
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null);
        if (listSplit$default.size() == 4) {
            return new ogk(Long.parseLong((String) listSplit$default.get(0)), Long.parseLong((String) listSplit$default.get(1)), (String) listSplit$default.get(2), njk.valueOf((String) listSplit$default.get(3)));
        }
        k530.l("Invalid mapbox region name ".concat(str));
        return null;
    }

    public static final cjh N(clr clrVar, dkl dklVar) {
        clrVar.getClass();
        dklVar.getClass();
        String strH = H(dklVar, clrVar.d);
        List<alr> list = clrVar.e;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (alr alrVar : list) {
            zkr zkrVar = alrVar.e;
            zkrVar.getClass();
            wjh wjhVarO = O(zkrVar, dklVar);
            Pair pair = wjhVarO != null ? new Pair(dklVar.getString(alrVar.d), wjhVarO) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return new cjh(strH, sjk.l(arrayList));
    }

    public static final wjh O(zkr zkrVar, dkl dklVar) {
        zkrVar.getClass();
        dklVar.getClass();
        boolean zBooleanValue = m6d.U.d(zkrVar.n).booleanValue();
        ykr ykrVar = zkrVar.d;
        if (zBooleanValue) {
            int i = ykrVar != null ? s0s.a[ykrVar.ordinal()] : -1;
            if (i == 1) {
                byte b2 = (byte) zkrVar.e;
                u510 u510Var = v510.c;
                return new sjh(b2);
            }
            if (i == 2) {
                short s = (short) zkrVar.e;
                t610 t610Var = u610.c;
                return new vjh(s);
            }
            if (i == 3) {
                int i2 = (int) zkrVar.e;
                e610 e610Var = f610.c;
                return new tjh(i2);
            }
            if (i != 4) {
                bwm.v(zkrVar.d, "Cannot read value of unsigned type: ");
                return null;
            }
            long j = zkrVar.e;
            k610 k610Var = l610.c;
            return new ujh(j);
        }
        switch (ykrVar != null ? s0s.a[ykrVar.ordinal()] : -1) {
            case -1:
                return null;
            case 0:
            default:
                k530.a();
                return null;
            case 1:
                return new hjh((byte) zkrVar.e);
            case 2:
                return new qjh((short) zkrVar.e);
            case 3:
                return new mjh((int) zkrVar.e);
            case 4:
                return new pjh(zkrVar.e);
            case 5:
                return new ijh((char) zkrVar.e);
            case 6:
                return new ljh(zkrVar.f);
            case 7:
                return new jjh(zkrVar.g);
            case 8:
                return new gjh(zkrVar.e != 0);
            case 9:
                return new rjh(dklVar.getString(zkrVar.h));
            case 10:
                String strH = H(dklVar, zkrVar.i);
                int i3 = zkrVar.m;
                return i3 == 0 ? new njh(strH) : new ejh(strH, i3);
            case 11:
                return new kjh(H(dklVar, zkrVar.i), dklVar.getString(zkrVar.j));
            case 12:
                clr clrVar = zkrVar.k;
                clrVar.getClass();
                return new djh(N(clrVar, dklVar));
            case 13:
                List<zkr> list = zkrVar.l;
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (zkr zkrVar2 : list) {
                    zkrVar2.getClass();
                    wjh wjhVarO = O(zkrVar2, dklVar);
                    if (wjhVarO != null) {
                        arrayList.add(wjhVarO);
                    }
                }
                return new fjh(arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object P(ozu ozuVar, float f, yk6 yk6Var) {
        gyu gyuVar;
        bls blsVar;
        if (yk6Var instanceof gyu) {
            gyuVar = (gyu) yk6Var;
            int i = gyuVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gyuVar.j = i - Level.ALL_INT;
            } else {
                gyuVar = new gyu(yk6Var);
            }
        } else {
            gyuVar = new gyu(yk6Var);
        }
        Object obj = gyuVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = gyuVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            bls blsVar2 = new bls();
            Function2 mbbVar = new mbb((Object) blsVar2, f, continuation, (byte) 2);
            gyuVar.h = blsVar2;
            gyuVar.j = 1;
            if (ozuVar.a(fil.Default, mbbVar, gyuVar) == obj2) {
                return obj2;
            }
            blsVar = blsVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            blsVar = gyuVar.h;
            hzg.W(obj);
        }
        return new Float(blsVar.b);
    }

    public static g0a Q(String str, g0a g0aVar) {
        tb20.I(str);
        jwa jwaVarJ = ntr.j(str);
        g0a g0aVar2 = new g0a();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        Iterator it = g0aVar.iterator();
        while (it.hasNext()) {
            d0a d0aVar = (d0a) it.next();
            tb20.K(jwaVarJ);
            tb20.K(d0aVar);
            g0a<d0a> g0aVar3 = new g0a();
            swi.Q(new pl40(d0aVar, g0aVar3, jwaVarJ, (byte) 10), d0aVar);
            for (d0a d0aVar2 : g0aVar3) {
                if (identityHashMap.put(d0aVar2, Boolean.TRUE) == null) {
                    g0aVar2.add(d0aVar2);
                }
            }
        }
        return g0aVar2;
    }

    public static String R(ysy ysyVar, String str, String str2, Map map, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            map = aaa.b;
            map.getClass();
        }
        ysyVar.getClass();
        str.getClass();
        map.getClass();
        String strQ = ysyVar.b;
        if (str2 != null) {
            strQ = c.q(strQ, "{time}", str2, false);
        }
        for (Map.Entry entry : map.entrySet()) {
            strQ = c.q(strQ, (String) entry.getKey(), (String) entry.getValue(), false);
        }
        vei veiVarB = a.b();
        for (Map.Entry entry2 : ysyVar.g.entrySet()) {
            veiVarB.add(((String) entry2.getKey()) + "=" + ((String) entry2.getValue()));
        }
        if (ysyVar.f) {
            veiVarB.add("key=" + ((Object) z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=")));
        }
        vei veiVarA = a.a(veiVarB);
        return u.k("https://", str, "/", strQ, veiVarA.isEmpty() ? "" : CollectionsKt.b0(veiVarA, "&", CallerData.NA, null, null, 60));
    }

    public static String S(String str) {
        return d6e.B("SubHeading(value=", str, ")");
    }

    public static final vd20 T(ysy ysyVar, String str, Long l) {
        ysyVar.getClass();
        str.getClass();
        return new vd20(ysyVar.c, l != null ? l.longValue() : ysyVar.d, R(ysyVar, str, null, null, 14), ysyVar.a);
    }

    public static cu30 U(cu30 cu30Var, gi40 gi40Var, t140 t140Var, Boolean bool, Boolean bool2) {
        cu30 cu30Var2 = new cu30();
        Iterator itY = cu30Var.y();
        while (itY.hasNext()) {
            int iIntValue = ((Integer) itY.next()).intValue();
            if (cu30Var.x(iIntValue)) {
                b140 b140VarA = t140Var.a(gi40Var, Arrays.asList(cu30Var.n(iIntValue), new ow30(Double.valueOf(iIntValue)), cu30Var));
                if (b140VarA.k().equals(bool)) {
                    break;
                }
                if (bool2 == null || b140VarA.k().equals(bool2)) {
                    cu30Var2.v(iIntValue, b140VarA);
                }
            }
        }
        return cu30Var2;
    }

    public static b140 V(cu30 cu30Var, gi40 gi40Var, ArrayList arrayList, boolean z) {
        b140 b140VarA;
        y450.k(1, "reduce", arrayList);
        y450.n(2, "reduce", arrayList);
        b140 b140VarP = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
        if (!(b140VarP instanceof sy30)) {
            k530.l("Callback should be a method");
            return null;
        }
        if (arrayList.size() == 2) {
            b140VarA = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
            if (b140VarA instanceof gx30) {
                k530.l("Failed to parse initial value");
                return null;
            }
        } else {
            if (cu30Var.q() == 0) {
                k530.f("Empty array with no initial value error");
                return null;
            }
            b140VarA = null;
        }
        sy30 sy30Var = (sy30) b140VarP;
        int iQ = cu30Var.q();
        int i = z ? 0 : iQ - 1;
        int i2 = z ? iQ - 1 : 0;
        int i3 = z ? 1 : -1;
        if (b140VarA == null) {
            b140VarA = cu30Var.n(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (cu30Var.x(i)) {
                b140VarA = sy30Var.a(gi40Var, Arrays.asList(b140VarA, cu30Var.n(i), new ow30(Double.valueOf(i)), cu30Var));
                if (b140VarA instanceof gx30) {
                    k530.f("Reduce operation failed");
                    return null;
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return b140VarA;
    }

    public static final void a(vpp vppVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1605790890);
        int i2 = i | (wceVar.h(vppVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (vppVar != null) {
                if (vppVar instanceof tpp) {
                    wceVar.F0(1271792845);
                    dl5.m(function0, o7lVar, null, null, null, null, 0L, null, wceVar, (i2 >> 3) & 126, 252);
                    wceVar.w(false);
                } else if (vppVar instanceof upp) {
                    wceVar.F0(1271797903);
                    dl5.t(function0, o7lVar, null, null, null, null, 0L, null, wceVar, (i2 >> 3) & 126, 252);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, 1271790779, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) vppVar, (Object) function0, (Object) o7lVar, i, (byte) 23);
        }
    }

    public static final void b(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-214990298);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = o7lVar;
            o7l o7lVarD = phw.d(ut3.J0(o7lVar2, yg8.w(wceVar, R.dimen.space_300), 0.0f, 0.0f, 0.0f, 14), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            q(wceVar, 0);
            wceVar.w(true);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 14);
        }
    }

    public static final void c(ypp yppVar, String str, f5p f5pVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1476541994);
        int i2 = i | (wceVar2.h(yppVar) ? 4 : 2) | (wceVar2.h(str) ? 32 : 16) | (wceVar2.j(f5pVar) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024);
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            yy4 yy4VarY = p510.Y(e1iVarA, wceVar2);
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            rtu.a(p45.X(o41.T(phw.d(l7l.b, 1.0f)), yy4VarY.f, null), null, szr.K(176214043, wceVar2, new p0o(str, yy4VarY, f5pVar, (byte) 22)), null, null, null, 0, false, null, 0.0f, 0L, 0L, 0L, py8.d.d(wceVar2), 0L, szr.K(2067893140, wceVar2, new ggm(yppVar, function0, e1iVarA, (byte) 8)), wceVar, 384, 98298);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) yppVar, (Object) str, (Object) f5pVar, (Object) function0, i, (byte) 8);
        }
    }

    public static final void d(tfg tfgVar, Function1 function1, boolean z, fc3 fc3Var, rk5 rk5Var, int i, int i2) {
        int i3;
        fc3 fc3Var2;
        fc3 fc3VarU;
        int i4;
        tfgVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(660094093);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                if (i5 != 0) {
                    z = false;
                }
                fc3VarU = sao.U(false, false, wceVar, 6, 2);
                i4 = i3 & (-7169);
            } else {
                wceVar.w0();
                i4 = i3 & (-7169);
                fc3VarU = fc3Var;
            }
            wceVar.x();
            boolean zH = wceVar.h(fc3VarU) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new gw1(function1, fc3VarU, null);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, fc3VarU, (Function2) objO0);
            bx9 bx9Var = lm5.h;
            isg.b(bx9Var.a(new m39(((j39) wceVar.n(bx9Var)).b(), 1.0f)), szr.K(-1310981811, wceVar, new dy((Object) fc3VarU, z, (Object) tfgVar, (byte) 19)), wceVar, 56);
            fc3Var2 = fc3VarU;
        } else {
            wceVar.w0();
            fc3Var2 = fc3Var;
        }
        boolean z2 = z;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3((Object) tfgVar, (Object) function1, z2, (Object) fc3Var2, i, i2, (byte) 4);
        }
    }

    public static final void e(bs bsVar, wr20 wr20Var, a9m a9mVar, rk5 rk5Var, int i) {
        int i2;
        Object ou20Var;
        wr20Var.getClass();
        a9mVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1615224161);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(bsVar) : wceVar.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(wr20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(a9mVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ur20 ur20Var = wr20Var instanceof ur20 ? (ur20) wr20Var : null;
            if (ur20Var != null) {
                or20 or20Var = ur20Var.a;
                tr20 tr20Var = ur20Var.b;
                ou20Var = new ou20(tr20Var.a, tr20Var.g, or20Var);
            } else {
                ou20Var = nu20.a;
            }
            bsVar.d(null, null, null, null, szr.K(1194057971, wceVar, new k4m(ou20Var, a9mVar, (byte) 12)), wceVar, 24576 | ((i2 << 15) & 458752), 15);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jum(bsVar, wr20Var, a9mVar, i, (byte) 0);
        }
    }

    public static final void f(bs bsVar, wr20 wr20Var, a9m a9mVar, rk5 rk5Var, int i) {
        int i2;
        wr20Var.getClass();
        a9mVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(353804909);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(bsVar) : wceVar.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(wr20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(a9mVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            bsVar.d(null, null, null, null, szr.K(509656831, wceVar, new k4m(wr20Var, a9mVar, HttpConstants.CR)), wceVar, 24576 | ((i2 << 15) & 458752), 15);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jum(bsVar, wr20Var, a9mVar, i, (byte) 1);
        }
    }

    public static final void g(bs bsVar, final du20 du20Var, ks ksVar, final qt20 qt20Var, rk5 rk5Var, int i) {
        int i2;
        du20Var.getClass();
        qt20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1230872327);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(bsVar) : wceVar.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(du20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(ksVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(qt20Var) ? 2048 : 1024;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 & 896;
            boolean z = i3 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new gr(ksVar, (byte) 20);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = i3 == 256;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new gr(ksVar, (byte) 21);
                wceVar.R0(objO1);
            }
            cpm.a(bsVar, true, null, function0, (Function0) objO1, szr.K(-541626193, wceVar, new Function2() { // from class: kum
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b2;
                    qt20 qt20Var2 = qt20Var;
                    du20 du20Var2 = du20Var;
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    switch (b4) {
                        case 0:
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                tsi.A(du20Var2, qt20Var2, null, wceVar2, 0);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                tsi.z(du20Var2, qt20Var2, null, wceVar3, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), szr.K(-1378421136, wceVar, new Function2() { // from class: kum
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    qt20 qt20Var2 = qt20Var;
                    du20 du20Var2 = du20Var;
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    switch (b4) {
                        case 0:
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                tsi.A(du20Var2, qt20Var2, null, wceVar2, 0);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                tsi.z(du20Var2, qt20Var2, null, wceVar3, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), oy2.d, wceVar, 14352432 | (i2 & 14), 2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) bsVar, (Object) du20Var, (Object) ksVar, (Object) qt20Var, i, (byte) 16);
        }
    }

    public static final void h(bqp bqpVar, String str, f5p f5pVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1231698483);
        int i2 = (wceVar2.j(bqpVar) ? 4 : 2) | i | (wceVar2.h(str) ? 32 : 16) | (wceVar2.j(f5pVar) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            ypp yppVar = (ypp) ut3.d0(bqpVar.c.d, wceVar2, 0).getValue();
            boolean z = (i2 & 14) == 4 || wceVar2.j(bqpVar);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new pgp(0, bqpVar, bqp.class, "retry", "retry()V", 0, (byte) 17);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            c(yppVar, str, f5pVar, (Function0) ((dfh) objO0), wceVar, i2 & 1008);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) bqpVar, (Object) str, (Object) f5pVar, i, (byte) 21);
        }
    }

    public static final void i(bpy bpyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-57792978);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(bpyVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.F0(295527215);
            tf1 tf1Var = new tf1();
            int iH = tf1Var.h(new nvw(0L, 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, ujy.c, (fwv) null, 61439));
            try {
                tf1Var.e(bpyVar.c(wceVar, i3 & 14));
                Unit unit = Unit.a;
                tf1Var.g(iH);
                vf1 vf1VarI = tf1Var.i();
                wceVar.w(false);
                int i4 = i3 << 3;
                l7l l7lVar = l7l.b;
                jy9.r.B(new toy(vf1VarI), null, function0, l7lVar, xp3.SMALL, false, false, null, 0, 0, wceVar, (i4 & 896) | 24624 | (i4 & 7168), 4064);
                o7lVar2 = l7lVar;
            } catch (Throwable th) {
                tf1Var.g(iH);
                throw th;
            }
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m(bpyVar, function0, o7lVar2, i, HttpConstants.CR);
        }
    }

    public static final void j(final irq irqVar, final ypq ypqVar, final float f, rk5 rk5Var, int i) {
        int i2;
        irqVar.getClass();
        ypqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-744853829);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(irqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(ypqVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            final float f2 = y29.E;
            final int size = irqVar.a.size() + (irqVar.c != null ? 1 : 0);
            e250.c(ut3.J0(l7l.b, 0.0f, y29.C, 0.0f, 0.0f, 13), null, false, szr.K(-1170588891, wceVar, new y3e() { // from class: vlq
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    ik3 ik3Var = (ik3) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ik3Var.getClass();
                    byte b2 = 4;
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                    }
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fC = ik3Var.c();
                        int i3 = size;
                        float fC2 = 96.0f;
                        int i4 = i3 - 1;
                        float f3 = f2;
                        float f4 = (i4 * f3) + (i3 * 96.0f);
                        float f5 = f;
                        float f6 = fC - f5;
                        if (i3 > 1 && fp9.a(f4, f6) > 0) {
                            float fD = ixr.d((int) Math.ceil((f6 - 48.0f) / (96.0f + f3)), 1, i4);
                            fC2 = ixr.c(rr4.a(f3, fD, f6, 0.5f + fD), 48.0f, 96.0f);
                        }
                        cso csoVarM = ut3.M(2, f5, 0.0f);
                        j42 j42Var = new j42(f3, true, new b31((byte) 25));
                        irq irqVar2 = irqVar;
                        boolean zH = wceVar2.h(irqVar2) | wceVar2.e(fC2);
                        ypq ypqVar2 = ypqVar;
                        boolean zH2 = zH | wceVar2.h(ypqVar2);
                        Object objO0 = wceVar2.o0();
                        if (zH2 || objO0 == qk5.a) {
                            objO0 = new f51(irqVar2, fC2, ypqVar2, b2);
                            wceVar2.R0(objO0);
                        }
                        p45.f(null, null, csoVarM, j42Var, null, null, false, null, (Function1) objO0, wceVar2, 0, 491);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4((Object) irqVar, (Object) ypqVar, f, i, (byte) 4);
        }
    }

    public static final void k(float f, Long l, x8g x8gVar, rk5 rk5Var, int i) {
        int i2;
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-930160073);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = i | (wceVar.e(f) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(l) ? 32 : 16;
        }
        int i3 = i2 | (wceVar.h(x8gVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.n(l7lVar, f), pwt.a);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI, v09.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            gh5 gh5VarK = szr.K(195979986, wceVar, new uv1(x8gVar, (byte) 3));
            if (l == null) {
                wceVar.F0(-1101531647);
                gh5VarK.invoke(wceVar, 6);
                wceVar.w(false);
                z = true;
            } else {
                wceVar.F0(-1101460626);
                z = true;
                s(fti.X((Context) wceVar.n(AndroidCompositionLocals_androidKt.b), l.longValue(), u84.O(f, wceVar)), null, phw.d(l7lVar, 1.0f), p510.c, null, szr.K(-685544418, wceVar, new pq(gh5VarK, b2)), null, null, null, ofj.g, wceVar, 1597872, 48, 128936);
                wceVar.w(false);
            }
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sy2(f, (Object) l, (Object) x8gVar, i, (byte) 1);
        }
    }

    public static final void l(float f, Long l, x8g x8gVar, apy apyVar, cpy cpyVar, String str, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2070201496);
        if ((i & 6) == 0) {
            i2 = (wceVar.e(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(l) ? 32 : 16;
        }
        int i3 = i2 | (wceVar.h(x8gVar) ? 256 : 128) | (wceVar.h(apyVar) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i3 |= wceVar.h(cpyVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar.h(str) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i3 |= wceVar.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarC = b.c(phw.r(l7lVar, f), false, str, new put(0), function0, 9);
            ia3 ia3Var = jy9.p;
            x05 x05VarA = v05.a(new j42(10.0f, true, new b31((byte) 25)), ia3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            k(f, l, x8gVar, wceVar, i3 & 1022);
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(apyVar, null, new uhy(3), null, riy.Size100, null, null, 2, 1, null, wceVar, ((i3 >> 9) & 14) | 113270784, 0, 618);
            wceVar = wceVar;
            if (cpyVar == null) {
                wceVar.F0(1516708587);
                wceVar.w(false);
            } else {
                wceVar.F0(1516708588);
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.I(cpyVar, null, new uhy(3), o29.d, uiyVar, 2, 1, null, null, null, wceVar, 1794048, 0, 898);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlq(f, l, x8gVar, apyVar, cpyVar, str, function0, i);
        }
    }

    public static final void m(int i, rk5 rk5Var, tfg tfgVar, e1i e1iVar, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(240116998);
        int i2 = (wceVar.h(e1iVar) ? 4 : 2) | i | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean z = CollectionsKt.U(tfgVar) instanceof vkg;
            cso csoVarM = ut3.M(1, 0.0f, yg8.w(wceVar, R.dimen.space_200));
            boolean zI = wceVar.i(z) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(context);
            Object objO0 = wceVar.o0();
            if (zI || objO0 == qk5.a) {
                objO0 = new e5p(tfgVar, z, context, b2);
                wceVar.R0(objO0);
            }
            p45.d(o7lVar, e1iVar, csoVarM, null, null, null, false, null, (Function1) objO0, wceVar, ((i2 >> 6) & 14) | ((i2 << 3) & SyslogConstants.LOG_ALERT), 504);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dge(e1iVar, tfgVar, o7lVar, i, (byte) 3);
        }
    }

    public static final void n(uws uwsVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        uwsVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1962991089);
        int i2 = i | (wceVar.h(uwsVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            egc egcVar = egc.w;
            gh5 gh5VarK = szr.K(-798997261, wceVar, new kzh((Object) function2, (Object) uwsVar, (Object) function0, (Object) function1, (byte) 27));
            Pair pair = new Pair(f7w.Expanded, k6w.b);
            f7w f7wVar = f7w.MidExpanded;
            egcVar.j(null, gh5VarK, sjk.e(pair, new Pair(f7wVar, n6w.b), new Pair(f7w.Hidden, m6w.b)), false, f7wVar, null, null, null, null, null, function2, null, null, wceVar, 25520, (i2 >> 9) & 14, 7145);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr(uwsVar, function0, false, function1, function2, i, (byte) 8);
        }
    }

    public static final void o(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1348625202);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.y(new apy("Related review"), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            o7lVar2 = l7lVar;
            wceVar = wceVar;
            vlfVar.r(bx8.D, "Close", "Close terrain sheet", null, false, a8g.SMALL, null, null, function0, wceVar, ((i2 << 24) & 234881024) | 197040, 216);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar2, i, (byte) 26);
        }
    }

    public static final void p(abu abuVar, lf7 lf7Var, rk5 rk5Var, int i) {
        f6s f6sVarE;
        wau wauVar;
        abuVar.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(630248192);
        byte b2 = 2;
        int i2 = (wceVar.h(abuVar) ? 4 : 2) | i;
        byte b3 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (abuVar instanceof zau) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new o4u((byte) 20);
                    wceVar.R0(objO0);
                }
                waj.x((Function0) objO0, new vd9(39, b3), false, szr.K(-679552403, wceVar, new wau(lf7Var, abuVar)), wceVar, 3126, 4);
            } else {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    wauVar = new wau(abuVar, lf7Var, i, b3);
                }
            }
            f6sVarE.d = wauVar;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            wauVar = new wau(abuVar, lf7Var, i, b2);
            f6sVarE.d = wauVar;
        }
    }

    public static final void q(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1701191093);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, iym.h, wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 24);
        }
    }

    public static final void r(n1x n1xVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1145628252);
        int i2 = (wceVar.h(n1xVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            p9q.n(n1xVar.a.c, null, false, wceVar, 0, 7);
            zfx.b.getClass();
            iaj.E(48, 0, wceVar, phw.g(ut3.J0(l7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13), y29.E), true);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(n1xVar, i, (byte) 27);
        }
    }

    public static final void s(Object obj, String str, o7l o7lVar, a4e a4eVar, gh5 gh5Var, a4e a4eVar2, Function1 function1, Function1 function2, Function1 function3, zh6 zh6Var, rk5 rk5Var, int i, int i2, int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(-1555574782);
        o7l o7lVar2 = (i3 & 4) != 0 ? l7l.b : o7lVar;
        a4e a4eVar3 = (i3 & 16) != 0 ? null : a4eVar;
        gh5 gh5Var2 = (i3 & 32) != 0 ? null : gh5Var;
        a4e a4eVar4 = (i3 & 64) != 0 ? null : a4eVar2;
        Function1 function4 = (i3 & 128) != 0 ? null : function1;
        Function1 function5 = (i3 & 256) != 0 ? null : function2;
        Function1 function6 = (i3 & 512) != 0 ? null : function3;
        ka3 ka3Var = jy9.g;
        zh6 zh6Var2 = (i3 & 2048) != 0 ? ofj.h : zh6Var;
        int i4 = (i3 & 16384) != 0 ? 1 : 3;
        mr5 mr5Var = doj.h;
        u1s u1sVarS0 = ut3.s0(r5j.a, wceVar);
        int i5 = i << 3;
        int i6 = (i & SyslogConstants.LOG_ALERT) | 520 | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (i5 & 3670016) | (i5 & 29360128) | (i5 & 234881024) | (i5 & 1879048192);
        int i7 = ((i >> 27) & 14) | ((i2 << 3) & 896);
        wceVar.G0(-1545157471);
        int i8 = i4;
        p72 p72Var = new p72(obj, mr5Var, u1sVarS0);
        b2s b2sVar = kb20.b;
        y5z y5zVar = (function4 == null && function5 == null && function6 == null) ? null : new y5z(function4, function5, function6, (byte) 14);
        gh5 gh5Var3 = (a4eVar3 == null && gh5Var2 == null && a4eVar4 == null) ? ri5.a : new gh5(true, 750771424, new ygx(a4eVar3, gh5Var2, a4eVar4));
        int i9 = i6 & SyslogConstants.LOG_ALERT;
        int i10 = i6 >> 3;
        o7l o7lVar3 = o7lVar2;
        zh6 zh6Var3 = zh6Var2;
        aij.l(p72Var, str, o7lVar3, n72.u, y5zVar, ka3Var, zh6Var3, i8, gh5Var3, wceVar, (i10 & 7168) | i9 | (i10 & 896) | ((i7 << 12) & 3670016), 0);
        wceVar.w(false);
        wceVar.w(false);
    }

    public static final void t(tby tbyVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        byte b2;
        vuh vuhVar;
        tbyVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(284551362);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(tbyVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            g42 g42Var = al6.d;
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            b2 = 0;
            vlf.u.J(tbyVar.a, null, null, null, null, 2, 3, null, null, null, wceVar, 1769472, 926);
            cpy cpyVar = tbyVar.c;
            if (cpyVar == null) {
                wceVar.F0(971218570);
            } else {
                wceVar.F0(971218571);
                u(cpyVar, wceVar, 0);
                Unit unit = Unit.a;
            }
            wceVar.w(false);
            wceVar.w(true);
            x05 x05VarA3 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                vuhVar = vuhVar2;
                wceVar.o(vuhVar);
            } else {
                vuhVar = vuhVar2;
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            float f = rby.b;
            idu iduVarA = hdu.a(new j42(6.0f, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            u(tbyVar.b, wceVar, 0);
            e78.d(wceVar, phw.n(l7lVar, 2.0f));
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.f;
            String strD0 = uq50.d0(wceVar, R.string.navigator_tap_anywhere_menu_copy_coordinates);
            m8g m8gVar = m8g.ExtraSmall;
            o29 o29Var = o29.d;
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new vlx(function1, (byte) 8);
                wceVar.R0(objO0);
            }
            ofjVar.o(dx8Var, strD0, b.c(l7lVar, false, null, null, (Function0) objO0, 15), m8gVar, o29Var, wceVar, 3072, 0);
            wceVar.w(true);
            w(tbyVar.d, wceVar, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            b2 = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hby(tbyVar, function1, i, b2);
        }
    }

    public static final void u(cpy cpyVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-776017618);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            int i3 = i2;
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, (i3 & 14) | 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iby(cpyVar, i, (byte) 0);
        }
    }

    public static final void v(x8g x8gVar, cpy cpyVar, rk5 rk5Var, int i) {
        x8g x8gVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-111177685);
        int i2 = (wceVar.h(x8gVar) ? 4 : 2) | i | (wceVar.h(cpyVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.ExtraSmall;
            mx8 mx8Var = zfx.a;
            x8gVar2 = x8gVar;
            ofjVar.o(x8gVar2, null, null, m8gVar, o29.d, wceVar, (i2 & 14) | 3120, 4);
            u(cpyVar, wceVar, (i2 >> 3) & 14);
            wceVar.w(true);
        } else {
            x8gVar2 = x8gVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(x8gVar2, cpyVar, i, (byte) 24);
        }
    }

    public static final void w(pby pbyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1474968198);
        int i2 = (wceVar.h(pbyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            mby mbyVar = pbyVar instanceof mby ? (mby) pbyVar : null;
            swi.b(mbyVar != null, true, szr.K(-970571284, wceVar, new x4u(mbyVar, HttpConstants.CR)), wceVar, 432, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(pbyVar, i, (byte) 14);
        }
    }

    public static final void x(mby mbyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(819872312);
        int i2 = (wceVar.h(mbyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            float f = rby.b;
            j42 j42Var = new j42(6.0f, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 2.0f, 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            v(dx8.o, mbyVar.a, wceVar, 0);
            u(new bpy(R.string.navigator_tap_anywhere_menu_stat_separator), wceVar, 0);
            v(dx8.v, mbyVar.b, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(mbyVar, i, (byte) 15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y(Set set, boolean z, Function0 function0, Function0 function1, o7l o7lVar, Function0 function2, Function0 function3, uwl uwlVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        int i2;
        au00 au00Var;
        set.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-759879528);
        int i3 = i | (wceVar.h(set) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576 | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function3) ? 1048576 : 524288) | (wceVar.h(uwlVar) ? 8388608 : 4194304);
        if (wceVar.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            wceVar.y0();
            int i4 = i & 1;
            l7l l7lVar = l7l.b;
            if (i4 == 0 || wceVar.R()) {
                o7lVar2 = l7lVar;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
            }
            wceVar.x();
            int i5 = (i3 & 29360128) ^ 12582912;
            boolean z2 = ((i5 > 8388608 && wceVar.j(uwlVar)) || (i3 & 12582912) == 8388608) | ((i3 & 3670016) == 1048576);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                i2 = 0;
                objO0 = new qs00((Object) uwlVar, (Object) function3, (Continuation) null, (byte) 5);
                wceVar.R0(objO0);
            } else {
                i2 = 0;
            }
            isg.k(wceVar, uwlVar, (Function2) objO0);
            kol kolVarA = uwlVar.a();
            if (Intrinsics.f(kolVarA, yu00.a)) {
                au00Var = au00.History;
            } else {
                au00Var = Intrinsics.f(kolVarA, av00.a) ? au00.Result : au00.Input;
            }
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.b(i2);
                wceVar.R0(objO1);
            }
            hqw hqwVar = (hqw) objO1;
            float fP0 = j39Var.p0(hqwVar.g());
            zfx.b.getClass();
            float f = y29.G;
            float f2 = fP0 + f;
            o7l o7lVarD = phw.d(o7lVar2, 1.0f);
            o7lVar = o7lVar2;
            mok mokVarC = rj3.c(jy9.c, i2);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            isg.b(q7j.a.a(new fp9(f2)), szr.K(-1007323938, wceVar, new kjy(uwlVar, set, (byte) 14)), wceVar, 56);
            o7l o7lVarJ0 = ut3.J0(fk3.a.a(l7lVar, jy9.d), 0.0f, f, 0.0f, 0.0f, 13);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new kht(hqwVar, (byte) 11);
                wceVar.R0(objO2);
            }
            o7l o7lVarN0 = cn3.n0(o7lVarJ0, (Function1) objO2);
            boolean zF = wceVar.f(au00Var.ordinal()) | ((458752 & i3) == 131072) | ((i5 > 8388608 && wceVar.j(uwlVar)) || (i3 & 12582912) == 8388608);
            Object objO3 = wceVar.o0();
            if (zF || objO3 == pk5Var) {
                objO3 = new wrr(au00Var, function2, uwlVar, (byte) 26);
                wceVar.R0(objO3);
            }
            baj.J(au00Var, z, function0, function1, (Function0) objO3, o7lVarN0, wceVar, i3 & 8176);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7l o7lVar3 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n14(set, z, function0, function1, o7lVar3, function2, function3, uwlVar, i);
        }
    }

    public static final void z(String str, ArrayList arrayList, rk5 rk5Var, int i) {
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-590888457);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(arrayList) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(phw.e(l7lVar, 1.0f), yg8.w(wceVar, R.dimen.space_300), yg8.w(wceVar, R.dimen.space_200));
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            boolean z = true;
            vlfVar.y(new apy(str), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.g(l7lVar, yg8.w(wceVar, R.dimen.space_100)));
            x05 x05VarA2 = v05.a(new j42(yg8.w(wceVar, R.dimen.space_100), true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            wceVar.F0(1241201158);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m48 m48Var = (m48) it.next();
                ofj ofjVar = al6.h;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                idu iduVarA = hdu.a(ofjVar, jy9.l, wceVar, 6);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                apy apyVarF = dpy.f(m48Var.a);
                uiy uiyVar = uiy.Size200;
                vlfVar.I(apyVarF, null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                vlfVar.I(new apy(m48Var.b), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                z = true;
                wceVar.w(true);
            }
            jwo.r(wceVar, false, z, z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(str, arrayList, i, (byte) 27);
        }
    }
}
