package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.location.Criteria;
import android.location.LocationManager;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.TileCacheBudgetInMegabytes;
import com.mapbox.maps.TileCacheBudgetInTiles;
import com.mapbox.maps.extension.style.types.PromoteId;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u84 {
    public static ExecutorService b;
    public static final gh5 c;
    public static final gh5 i;
    public static p9b t;
    public static final Object a = new Object();
    public static final gh5 d = new gh5(false, 1954461856, new rh5(19));
    public static final gh5 e = new gh5(false, -644445279, new rh5(20));
    public static final gh5 f = new gh5(false, 487367132, new zh5(21));
    public static final gh5 g = new gh5(false, 1389999654, new zh5(22));
    public static final gh5 h = new gh5(false, 155459187, new hi5(24));
    public static final byte[] j = {48, 49, 53, 0};
    public static final byte[] k = {48, 49, 48, 0};
    public static final byte[] l = {48, 48, 57, 0};
    public static final byte[] m = {48, 48, 53, 0};
    public static final byte[] n = {48, 48, 49, 0};
    public static final byte[] o = {48, 48, 49, 0};
    public static final byte[] p = {48, 48, 50, 0};
    public static final v540 q = new v540((byte) 9);
    public static final String[] r = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};
    public static final String[] s = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    static {
        byte b2 = 18;
        c = new gh5(false, 903495579, new rh5(b2));
        i = new gh5(false, -1381509142, new qi5(b2));
    }

    public static final long A(x5i x5iVar, zis zisVar, int i2) {
        gww gwwVar = fb20.t;
        fny fnyVarH = x5iVar.h();
        tel telVar = fnyVarH != null ? fnyVarH.a.b : null;
        guh guhVarG = x5iVar.g();
        return (telVar == null || guhVarG == null) ? tny.b : telVar.h(zisVar.j(guhVarG.x(0L)), i2, gwwVar);
    }

    public static final long B(x5i x5iVar, zis zisVar, zis zisVar2, int i2) {
        long jA = A(x5iVar, zisVar, i2);
        if (tny.c(jA)) {
            return tny.b;
        }
        long jA2 = A(x5iVar, zisVar2, i2);
        if (tny.c(jA2)) {
            return tny.b;
        }
        int i3 = (int) (jA >> 32);
        int i4 = (int) (jA2 & 4294967295L);
        return uny.a(Math.min(i3, i3), Math.max(i4, i4));
    }

    public static final o7l C(rk5 rk5Var, o7l o7lVar) {
        o7lVar.getClass();
        Float fValueOf = Float.valueOf(0.0f);
        mx8 mx8Var = zfx.a;
        c19 c19Var = c19.d;
        wce wceVar = (wce) rk5Var;
        wceVar.F0(159288136);
        long jC = vz4.c(c19Var.a(wceVar, 0).a, 0.8f);
        wceVar.w(false);
        Pair pair = new Pair(fValueOf, new vz4(jC));
        Float fValueOf2 = Float.valueOf(0.5f);
        wceVar.F0(159288136);
        long jC2 = vz4.c(c19Var.a(wceVar, 0).a, 0.0f);
        wceVar.w(false);
        Pair pair2 = new Pair(fValueOf2, new vz4(jC2));
        Float fValueOf3 = Float.valueOf(1.0f);
        wceVar.F0(159288136);
        long jC3 = vz4.c(c19Var.a(wceVar, 0).a, 0.8f);
        wceVar.w(false);
        return yg8.m(o7lVar, ofj.N(new Pair[]{pair, pair2, new Pair(fValueOf3, new vz4(jC3))}, 0.0f, 0.0f, 14), null, 0.0f, 6);
    }

    public static final boolean J(eny enyVar, int i2) {
        tel telVar = enyVar.b;
        int iD = telVar.d(i2);
        return i2 == enyVar.h(iD) || i2 == telVar.c(iD, false) ? enyVar.i(i2) != enyVar.a(i2) : enyVar.a(i2) != enyVar.a(i2 - 1);
    }

    public static final boolean K(int i2) {
        int type = Character.getType(i2);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean L(int i2) {
        return Character.isWhitespace(i2) || i2 == 160;
    }

    public static final boolean M(int i2) {
        int type;
        return (!L(i2) || (type = Character.getType(i2)) == 14 || type == 13 || i2 == 10) ? false : true;
    }

    public static final bs3 N(ssw sswVar) {
        sswVar.getClass();
        return new bs3(d8j.P(sswVar, -1));
    }

    public static final int O(float f2, rk5 rk5Var) {
        return (int) ((j39) ((wce) rk5Var).n(lm5.h)).x0(f2);
    }

    public static final long P(PointF pointF) {
        float f2 = pointF.x;
        float f3 = pointF.y;
        return (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
    }

    public static final float Q(float f2, rk5 rk5Var) {
        return ((j39) ((wce) rk5Var).n(lm5.h)).x0(f2);
    }

    public static Value R(Object obj) {
        obj.getClass();
        if (obj instanceof vz4) {
            return new Value(cn1.F(uq50.g0(((vz4) obj).a)));
        }
        if (obj instanceof TileCacheBudgetInMegabytes) {
            return new Value((HashMap<String, Value>) sjk.d(new Pair("megabytes", new Value(((TileCacheBudgetInMegabytes) obj).getSize()))));
        }
        if (obj instanceof TileCacheBudgetInTiles) {
            return new Value((HashMap<String, Value>) sjk.d(new Pair("tiles", new Value(((TileCacheBudgetInTiles) obj).getSize()))));
        }
        if (obj instanceof PromoteId) {
            PromoteId promoteId = (PromoteId) obj;
            Value valueOrElse = Value.fromJson(promoteId.getPropertyName()).getValueOrElse(new hk5(promoteId, (byte) 0));
            valueOrElse.getClass();
            Value value = valueOrElse;
            if (promoteId.getSourceId() != null) {
                new Value((HashMap<String, Value>) sjk.d(new Pair(promoteId.getSourceId(), value)));
            }
            return value;
        }
        if (!(obj instanceof List)) {
            return uny.e(obj);
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            arrayList.add(next != null ? R(next) : null);
        }
        return new Value((List<Value>) arrayList);
    }

    public static final void a(boolean z, Function0 function0, o7l o7lVar, List list, Function1 function1, boolean z2, Function1 function2, rk5 rk5Var, int i2) {
        boolean z3;
        int i3;
        Function0 function3;
        Function1 function4;
        boolean z4;
        Function1 function5;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1013381545);
        if ((i2 & 6) == 0) {
            z3 = z;
            i3 = (wceVar.i(z3) ? 4 : 2) | i2;
        } else {
            z3 = z;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function3 = function0;
            i3 |= wceVar.j(function3) ? 32 : 16;
        } else {
            function3 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar.h(list) : wceVar.j(list) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function4 = function1;
            i3 |= wceVar.j(function4) ? 16384 : 8192;
        } else {
            function4 = function1;
        }
        if ((196608 & i2) == 0) {
            z4 = z2;
            i3 |= wceVar.i(z4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            z4 = z2;
        }
        if ((1572864 & i2) == 0) {
            function5 = function2;
            i3 |= wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function5 = function2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 599187) != 599186)) {
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            cso csoVarM = ut3.M(2, y29.G, 0.0f);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            boolean z5 = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && wceVar.j(list))) | ((57344 & i3) == 16384) | ((458752 & i3) == 131072) | ((i3 & 3670016) == 1048576);
            Object objO0 = wceVar.o0();
            if (z5 || objO0 == qk5.a) {
                jn jnVar = new jn(z3, list, function3, function4, z4, function5);
                wceVar.R0(jnVar);
                objO0 = jnVar;
            }
            p45.f(o7lVarE, null, csoVarM, j42Var, ja3Var, null, false, null, (Function1) objO0, wceVar, 196608, 458);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ag(z, function0, o7lVar, list, function1, z2, function2, i2);
        }
    }

    public static final void b(yy1 yy1Var, os1 os1Var, Function1 function1, g6d g6dVar, Function1 function2, o7l o7lVar, int i2, rk5 rk5Var, int i3) {
        int i4;
        yy1 yy1Var2;
        Function1 function3;
        os1Var.getClass();
        function1.getClass();
        g6dVar.getClass();
        k49 k49Var = g6dVar.f;
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-784796295);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.h(yy1Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.h(os1Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= (i3 & 4096) == 0 ? wceVar.h(g6dVar) : wceVar.j(g6dVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i3) == 0) {
            i4 |= wceVar.f(i2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i5 = i4;
        if (wceVar.t0(i5 & 1, (599187 & i5) != 599186)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            int i6 = i5 & 14;
            int i7 = i5 >> 6;
            int i8 = i7 & SyslogConstants.LOG_ALERT;
            int i9 = i5 & 896;
            dl5.b(yy1Var, g6dVar, function1, o7lVarD, wceVar, i6 | 3072 | i8 | i9);
            fc3 fc3VarU = sao.U(true, false, wceVar, 54, 0);
            boolean zH = (i9 == 256) | wceVar.h(fc3VarU);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            Continuation continuation = null;
            if (zH || objO0 == pk5Var) {
                objO0 = new gw1(fc3VarU, function1, continuation, (byte) 0);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, fc3VarU, (Function2) objO0);
            ycd ycdVar = yy1Var.m;
            boolean zH2 = (i6 == 4) | wceVar.h(fc3VarU);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new yu1((Object) yy1Var, (Object) fc3VarU, continuation, (byte) 2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, ycdVar, (Function2) objO1);
            oy2.d(yy1Var.b, g6dVar, function1, os1Var.c(), u8o.v(phw.d(l7lVar, 1.0f), fc3VarU), wceVar, i8 | i9);
            jph jphVar = yy1Var.l;
            if ((jphVar != null ? jphVar.d : null) == iph.Adjust) {
                wceVar.F0(347408909);
                szi.g(i7 & 14, wceVar, null, function1);
                wceVar.w(false);
            } else {
                wceVar.F0(347460803);
                wceVar.w(false);
            }
            boolean zI = wceVar.i(((Boolean) k49Var.getValue()).booleanValue());
            Object objO2 = wceVar.o0();
            if (zI || objO2 == pk5Var) {
                objO2 = (Boolean) k49Var.getValue();
                objO2.getClass();
                wceVar.R0(objO2);
            }
            boolean zBooleanValue = ((Boolean) objO2).booleanValue();
            ka3 ka3Var = jy9.d;
            fk3 fk3Var = fk3.a;
            gn1.d(zBooleanValue, os1Var, function1, ut3.H0(ut3.J0(fk3Var.a(l7lVar, ka3Var), 0.0f, 60.0f, 0.0f, 0.0f, 13), y29.G, 0.0f, 2), wceVar, i5 & 1008);
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar).g, wceVar).a();
            o7l o7lVarA = fk3Var.a(l7lVar, jy9.j);
            zfx.b.getClass();
            int i10 = i5 << 9;
            yy1Var2 = yy1Var;
            function3 = function1;
            ta20.b(yy1Var.e, yy1Var.f, yy1Var.g, yy1Var.l, os1Var, yy1Var.a, function3, function2, ut3.J0(o7lVarA, 0.0f, 0.0f, 0.0f, cn1.b0(wceVar, i2) + y29.I + fA, 7), wceVar, (i10 & 29360128) | (57344 & i10) | ((i5 << 12) & 3670016));
            wceVar = wceVar;
            rio rioVar = yy1Var2.i;
            ycd ycdVar2 = yy1Var2.m;
            boolean z = i9 == 256;
            Object objO3 = wceVar.o0();
            if (z || objO3 == pk5Var) {
                objO3 = new de(function3, (byte) 3);
                wceVar.R0(objO3);
            }
            nat.q(rioVar, ycdVar2, (Function2) objO3, null, wceVar, 6);
            wceVar.w(true);
        } else {
            yy1Var2 = yy1Var;
            function3 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ew1(yy1Var2, os1Var, function3, g6dVar, function2, o7lVar, i2, i3);
        }
    }

    public static final void c(boolean z, c0n c0nVar, h03 h03Var, yz2 yz2Var, rk5 rk5Var, int i2) {
        c0nVar.getClass();
        h03Var.getClass();
        yz2Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1464103272);
        int i3 = (wceVar.i(z) ? 4 : 2) | i2 | (wceVar.h(c0nVar) ? 32 : 16) | (wceVar.h(h03Var) ? 256 : 128) | (wceVar.j(yz2Var) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1412399774, wceVar, new xz2(z, h03Var, c0nVar, yz2Var)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xz2(z, c0nVar, h03Var, yz2Var, i2);
        }
    }

    public static final void d(boolean z, Function1 function1, o7l o7lVar, boolean z2, lgl lglVar, ss4 ss4Var, rk5 rk5Var, int i2) {
        int i3;
        ss4 ss4Var2;
        lgl lglVar2;
        boolean z3;
        o7l o7lVar2;
        Function0 function0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2118660998);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(lglVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.h(ss4Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            bxy bxyVar = z ? bxy.On : bxy.Off;
            if (function1 != null) {
                wceVar.F0(1809972427);
                boolean z4 = ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 14) == 4);
                Object objO0 = wceVar.o0();
                if (z4 || objO0 == qk5.a) {
                    objO0 = new kk4(b2, function1, z);
                    wceVar.R0(objO0);
                }
                function0 = (Function0) objO0;
                wceVar.w(false);
            } else {
                wceVar.F0(1810037123);
                wceVar.w(false);
                function0 = null;
            }
            r(bxyVar, function0, o7lVar, z2, lglVar, ss4Var, wceVar, i3 & 524160);
            o7lVar2 = o7lVar;
            z3 = z2;
            lglVar2 = lglVar;
            ss4Var2 = ss4Var;
        } else {
            ss4Var2 = ss4Var;
            lglVar2 = lglVar;
            z3 = z2;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk4(z, function1, o7lVar2, z3, lglVar2, ss4Var2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:107:0x021a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x021c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0221  */
    /* JADX WARN: Code duplicated, block: B:110:0x0223  */
    /* JADX WARN: Code duplicated, block: B:113:0x022c  */
    /* JADX WARN: Code duplicated, block: B:117:0x026b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0133  */
    /* JADX WARN: Code duplicated, block: B:78:0x0158  */
    /* JADX WARN: Code duplicated, block: B:81:0x0171  */
    /* JADX WARN: Code duplicated, block: B:83:0x0177  */
    /* JADX WARN: Code duplicated, block: B:85:0x017d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0185  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e9  */
    public static final void e(boolean z, bxy bxyVar, o7l o7lVar, ss4 ss4Var, rk5 rk5Var, int i2) {
        int i3;
        float f2;
        float f3;
        float f4;
        u2d u2dVarB0;
        float f5;
        ip00 ip00VarR;
        int i4;
        float f6;
        int i5;
        gp00 gp00VarF;
        u2d u2dVarO0;
        ip00 ip00VarR2;
        Object objO0;
        pk5 pk5Var;
        kj4 kj4Var;
        uhl uhlVarN0;
        tfx tfxVar;
        uhl uhlVarN1;
        tfx tfxVar2;
        uhl uhlVarN2;
        boolean zH;
        Object objO1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2118895727);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(bxyVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(ss4Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            pp00 pp00VarF0 = hzg.f0(bxyVar, null, wceVar, (i3 >> 3) & 14, 2);
            uhl uhlVar = pp00VarF0.d;
            df1 df1Var = pp00VarF0.a;
            o210 o210Var = szr.e;
            bxy bxyVar2 = (bxy) df1Var.j0();
            wceVar.F0(-1798345588);
            int[] iArr = mk4.a;
            int i6 = iArr[bxyVar2.ordinal()];
            float f7 = 1.0f;
            if (i6 == 1) {
                f2 = 1.0f;
            } else if (i6 != 2) {
                if (i6 != 3) {
                    k530.a();
                    return;
                }
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            wceVar.w(false);
            Float fValueOf = Float.valueOf(f2);
            nqw nqwVar = (nqw) uhlVar;
            bxy bxyVar3 = (bxy) nqwVar.getValue();
            wceVar.F0(-1798345588);
            int i7 = iArr[bxyVar3.ordinal()];
            if (i7 == 1) {
                f3 = 1.0f;
            } else if (i7 != 2) {
                if (i7 != 3) {
                    k530.a();
                    return;
                }
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            wceVar.w(false);
            Float fValueOf2 = Float.valueOf(f3);
            gp00 gp00VarF2 = pp00VarF0.f();
            wceVar.F0(-1707702900);
            Object objB = gp00VarF2.b();
            bxy bxyVar4 = bxy.Off;
            if (objB == bxyVar4) {
                u2dVarB0 = uq50.o0(100, 0, null, 6);
            } else {
                if (gp00VarF2.a() == bxyVar4) {
                    u2dVarB0 = new opw(100);
                } else {
                    f4 = 0.0f;
                    u2dVarB0 = uq50.b0(0.0f, 7, null);
                }
                wceVar.w(false);
                f5 = f4;
                ip00VarR = hzg.r(pp00VarF0, fValueOf, fValueOf2, u2dVarB0, o210Var, wceVar, 0);
                bxy bxyVar5 = (bxy) df1Var.j0();
                wceVar.F0(-2098942571);
                i4 = iArr[bxyVar5.ordinal()];
                if (i4 != 1 || i4 == 2) {
                    f6 = f5;
                } else {
                    if (i4 != 3) {
                        k530.a();
                        return;
                    }
                    f6 = 1.0f;
                }
                wceVar.w(false);
                Float fValueOf3 = Float.valueOf(f6);
                bxy bxyVar6 = (bxy) nqwVar.getValue();
                wceVar.F0(-2098942571);
                i5 = iArr[bxyVar6.ordinal()];
                if (i5 != 1 || i5 == 2) {
                    f7 = f5;
                } else if (i5 != 3) {
                    k530.a();
                    return;
                }
                wceVar.w(false);
                Float fValueOf4 = Float.valueOf(f7);
                gp00VarF = pp00VarF0.f();
                wceVar.F0(1075283605);
                if (gp00VarF.b() == bxyVar4) {
                    u2dVarO0 = uq50.a0();
                } else if (gp00VarF.a() == bxyVar4) {
                    u2dVarO0 = new opw(100);
                } else {
                    u2dVarO0 = uq50.o0(100, 0, null, 6);
                }
                u2d u2dVar = u2dVarO0;
                wceVar.w(false);
                ip00VarR2 = hzg.r(pp00VarF0, fValueOf3, fValueOf4, u2dVar, o210Var, wceVar, 0);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new kj4();
                    wceVar.R0(objO0);
                }
                kj4Var = (kj4) objO0;
                ss4Var.getClass();
                bxyVar.getClass();
                wceVar.F0(-1617780427);
                mx8 mx8Var = zfx.a;
                uhlVarN0 = al6.N0(new vz4(py8.d.d(wceVar)), wceVar);
                wceVar.w(false);
                bxyVar.getClass();
                wceVar.F0(1005840987);
                if (!z && bxyVar == bxy.On) {
                    mx8 mx8Var2 = zfx.a;
                    tfxVar = c09.d;
                } else if (z) {
                    mx8 mx8Var3 = zfx.a;
                    tfxVar = py8.d;
                } else if (z && bxyVar == bxy.On) {
                    mx8 mx8Var4 = zfx.a;
                    tfxVar = o29.d;
                } else {
                    mx8 mx8Var5 = zfx.a;
                    tfxVar = ey8.d;
                }
                uhlVarN1 = al6.N0(new vz4(tfxVar.d(wceVar)), wceVar);
                wceVar.w(false);
                bxyVar.getClass();
                wceVar.F0(-1674365186);
                if (!z && bxyVar == bxy.On) {
                    mx8 mx8Var6 = zfx.a;
                    tfxVar2 = c09.d;
                } else if (z) {
                    mx8 mx8Var7 = zfx.a;
                    tfxVar2 = gz8.d;
                } else if (z && bxyVar == bxy.On) {
                    mx8 mx8Var8 = zfx.a;
                    tfxVar2 = o29.d;
                } else {
                    mx8 mx8Var9 = zfx.a;
                    tfxVar2 = dz8.d;
                }
                uhlVarN2 = al6.N0(new vz4(tfxVar2.d(wceVar)), wceVar);
                wceVar.w(false);
                o7l o7lVarK = phw.k(phw.w(o7lVar, 2), 20.0f);
                zH = wceVar.h(uhlVarN1) | wceVar.h(uhlVarN2) | wceVar.h(uhlVarN0) | wceVar.h(ip00VarR) | wceVar.h(ip00VarR2);
                objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new nw1(kj4Var, uhlVarN1, uhlVarN2, uhlVarN0, ip00VarR, ip00VarR2, (byte) 5);
                    wceVar.R0(objO1);
                }
                o41.a(0, wceVar, o7lVarK, (Function1) objO1);
            }
            f4 = 0.0f;
            wceVar.w(false);
            f5 = f4;
            ip00VarR = hzg.r(pp00VarF0, fValueOf, fValueOf2, u2dVarB0, o210Var, wceVar, 0);
            bxy bxyVar7 = (bxy) df1Var.j0();
            wceVar.F0(-2098942571);
            i4 = iArr[bxyVar7.ordinal()];
            if (i4 != 1) {
                f6 = f5;
            } else {
                f6 = f5;
            }
            wceVar.w(false);
            Float fValueOf5 = Float.valueOf(f6);
            bxy bxyVar8 = (bxy) nqwVar.getValue();
            wceVar.F0(-2098942571);
            i5 = iArr[bxyVar8.ordinal()];
            if (i5 != 1) {
                f7 = f5;
            } else {
                f7 = f5;
            }
            wceVar.w(false);
            Float fValueOf6 = Float.valueOf(f7);
            gp00VarF = pp00VarF0.f();
            wceVar.F0(1075283605);
            if (gp00VarF.b() == bxyVar4) {
                u2dVarO0 = uq50.a0();
            } else if (gp00VarF.a() == bxyVar4) {
                u2dVarO0 = new opw(100);
            } else {
                u2dVarO0 = uq50.o0(100, 0, null, 6);
            }
            u2d u2dVar2 = u2dVarO0;
            wceVar.w(false);
            ip00VarR2 = hzg.r(pp00VarF0, fValueOf5, fValueOf6, u2dVar2, o210Var, wceVar, 0);
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new kj4();
                wceVar.R0(objO0);
            }
            kj4Var = (kj4) objO0;
            ss4Var.getClass();
            bxyVar.getClass();
            wceVar.F0(-1617780427);
            mx8 mx8Var10 = zfx.a;
            uhlVarN0 = al6.N0(new vz4(py8.d.d(wceVar)), wceVar);
            wceVar.w(false);
            bxyVar.getClass();
            wceVar.F0(1005840987);
            if (!z) {
                if (z) {
                    mx8 mx8Var11 = zfx.a;
                    tfxVar = py8.d;
                } else if (z) {
                    mx8 mx8Var12 = zfx.a;
                    tfxVar = ey8.d;
                } else {
                    mx8 mx8Var13 = zfx.a;
                    tfxVar = ey8.d;
                }
            } else if (z) {
                mx8 mx8Var14 = zfx.a;
                tfxVar = py8.d;
            } else if (z) {
                mx8 mx8Var15 = zfx.a;
                tfxVar = ey8.d;
            } else {
                mx8 mx8Var16 = zfx.a;
                tfxVar = ey8.d;
            }
            uhlVarN1 = al6.N0(new vz4(tfxVar.d(wceVar)), wceVar);
            wceVar.w(false);
            bxyVar.getClass();
            wceVar.F0(-1674365186);
            if (!z) {
                if (z) {
                    mx8 mx8Var17 = zfx.a;
                    tfxVar2 = gz8.d;
                } else if (z) {
                    mx8 mx8Var18 = zfx.a;
                    tfxVar2 = dz8.d;
                } else {
                    mx8 mx8Var19 = zfx.a;
                    tfxVar2 = dz8.d;
                }
            } else if (z) {
                mx8 mx8Var110 = zfx.a;
                tfxVar2 = gz8.d;
            } else if (z) {
                mx8 mx8Var111 = zfx.a;
                tfxVar2 = dz8.d;
            } else {
                mx8 mx8Var112 = zfx.a;
                tfxVar2 = dz8.d;
            }
            uhlVarN2 = al6.N0(new vz4(tfxVar2.d(wceVar)), wceVar);
            wceVar.w(false);
            o7l o7lVarK2 = phw.k(phw.w(o7lVar, 2), 20.0f);
            zH = wceVar.h(uhlVarN1) | wceVar.h(uhlVarN2) | wceVar.h(uhlVarN0) | wceVar.h(ip00VarR) | wceVar.h(ip00VarR2);
            objO1 = wceVar.o0();
            if (zH) {
                objO1 = new nw1(kj4Var, uhlVarN1, uhlVarN2, uhlVarN0, ip00VarR, ip00VarR2, (byte) 5);
                wceVar.R0(objO1);
            } else {
                objO1 = new nw1(kj4Var, uhlVarN1, uhlVarN2, uhlVarN0, ip00VarR, ip00VarR2, (byte) 5);
                wceVar.R0(objO1);
            }
            o41.a(0, wceVar, o7lVarK2, (Function1) objO1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1(z, bxyVar, o7lVar, ss4Var, i2);
        }
    }

    public static final void f(p01 p01Var, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1579530150);
        byte b2 = 2;
        int i3 = (wceVar.h(p01Var) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            chg chgVar = chg.y;
            c01 c01Var = c01.a;
            chgVar.C(new apy("Analytics Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(2093542025, wceVar, new vr(p01Var, function1, b2)), wceVar, 907542528, 190);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(p01Var, function1, i2, (byte) 11);
        }
    }

    public static final void g(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-844237433);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.a(bx8.t, c9g.b, null, null, null, null, wceVar, 432, 56);
            vlf.u.I(new bpy(R.string.observation_result_feedback_thank_you), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i2, (byte) 0);
        }
    }

    public static final void h(String str, o7l o7lVar, dp6 dp6Var, rk5 rk5Var, int i2) {
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1346797945);
        int i3 = (wceVar.h(str) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16) | (wceVar.f(dp6Var.ordinal()) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            float f2 = y29.E;
            o7l o7lVarW = e78.w(ut3.H0(yg8.n(phw.g(phw.t(o7lVar, f2, 0.0f, 2), f2), dp6Var.getBackgroundColor().a(wceVar, 0).a, pwt.a(100)), y29.A, 0.0f, 2));
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarW);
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
            bx9 bx9Var = lm5.h;
            isg.b(bx9Var.a(new m39(((j39) wceVar.n(bx9Var)).b(), 1.0f)), szr.K(655811903, wceVar, new hk3(str, dp6Var, (byte) 20)), wceVar, 56);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((byte) 23, i2, o7lVar, (Object) str, (Object) dp6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:112:0x0306  */
    /* JADX WARN: Code duplicated, block: B:115:0x0399  */
    /* JADX WARN: Code duplicated, block: B:116:0x039b  */
    /* JADX WARN: Code duplicated, block: B:119:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:127:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:130:0x042f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0435  */
    /* JADX WARN: Code duplicated, block: B:134:0x0479  */
    /* JADX WARN: Code duplicated, block: B:135:0x047d  */
    /* JADX WARN: Code duplicated, block: B:138:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:139:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:142:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:146:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:148:0x0510  */
    /* JADX WARN: Code duplicated, block: B:151:0x051c  */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x010b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0118  */
    /* JADX WARN: Code duplicated, block: B:85:0x011a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:94:0x0161  */
    /* JADX WARN: Code duplicated, block: B:95:0x0165  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    public static final void i(String str, String str2, boolean z, final Function2 function2, Function0 function0, o7l o7lVar, boolean z2, rk5 rk5Var, int i2, int i3) {
        int i4;
        byte b2;
        boolean z3;
        wce wceVar;
        boolean z4;
        f6s f6sVarE;
        boolean z5;
        Object objO0;
        pk5 pk5Var;
        final uhl uhlVar;
        Object objO1;
        uhl uhlVar2;
        Object objO2;
        vmd vmdVar;
        Object objO3;
        w5x w5xVar;
        int i5;
        boolean z6;
        Object objO4;
        byte b3;
        vuh vuhVar;
        int i6;
        boolean z7;
        Object objO5;
        final uhl uhlVar3;
        pk5 pk5Var2;
        final w5x w5xVar2;
        Object objO6;
        pk5 pk5Var3;
        boolean z8;
        Object objO7;
        pk5 pk5Var4;
        pk5 pk5Var5;
        Object obj;
        Object objO8;
        vuh vuhVar2;
        boolean z9;
        Object objO9;
        Function2 function3 = function2;
        vlf vlfVar = vlf.t;
        str.getClass();
        function3.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1467588983);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.j(function3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.j(function0) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i7 = i3 & 64;
        if (i7 == 0) {
            if ((1572864 & i2) == 0) {
                i4 |= wceVar2.i(z2) ? 1048576 : 524288;
            }
            b2 = 1;
            if ((599187 & i4) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i4 & 1, z3)) {
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(str, vlfVar);
                    wceVar2.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(str2, vlfVar);
                    wceVar2.R0(objO1);
                }
                uhlVar2 = (uhl) objO1;
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = new vmd();
                    wceVar2.R0(objO2);
                }
                vmdVar = (vmd) objO2;
                objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = pqw.b(new ki7(uhlVar, b2));
                    wceVar2.R0(objO3);
                }
                w5xVar = (w5x) objO3;
                if (z) {
                    i5 = R.string.custom_routes_edit_sheet_title_add;
                } else {
                    i5 = R.string.custom_routes_edit_sheet_title_edit;
                }
                Boolean boolValueOf = Boolean.valueOf(z5);
                if ((i4 & 3670016) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO4 = wceVar2.o0();
                if (!z6 || objO4 == pk5Var) {
                    b3 = 0;
                    objO4 = new lu7(z5, vmdVar, null, b3);
                    wceVar2.R0(objO4);
                } else {
                    b3 = 0;
                }
                isg.k(wceVar2, boolValueOf, (Function2) objO4);
                o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, b3);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar2, x05VarA, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar2, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar2, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar2, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar2, o7lVarF, wa1Var4);
                ofj ofjVar = al6.h;
                ja3 ja3Var = jy9.m;
                l7l l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar2, 54);
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
                wceVar2.J0();
                boolean z10 = z5;
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA, wa1Var);
                h7z.f(wceVar2, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF2, wa1Var4);
                vlf vlfVar2 = vlf.u;
                vlfVar2.y(new bpy(i5), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
                vlf vlfVar3 = vlf.j;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                vlfVar3.r(bx8.D, uq50.d0(wceVar2, R.string.close_button_content_description), uq50.d0(wceVar2, R.string.close_button_content_description), null, false, a8g.SMALL, null, null, function0, wceVar2, ((i4 << 12) & 234881024) | 196608, 216);
                wceVar2.w(true);
                e78.d(wceVar2, phw.g(l7lVar, y29.E));
                apy apyVarF = dpy.f(uq50.d0(wceVar2, R.string.custom_routes_edit_route_name_label));
                uiy uiyVar = uiy.Size200;
                vlfVar2.I(apyVarF, null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                zfx.b.getClass();
                float f2 = y29.A;
                e78.d(wceVar2, phw.g(l7lVar, f2));
                vlf vlfVar4 = vlf.v;
                String str3 = (String) uhlVar.getValue();
                bpy bpyVar = new bpy(R.string.custom_routes_edit_route_name_placeholder);
                tiy tiyVar = tiy.Size200;
                fih fihVar = new fih(0, 1, 7, 115);
                i6 = i4 & 7168;
                if (i6 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO5 = wceVar2.o0();
                if (!z7 || objO5 == pk5Var) {
                    final byte b4 = 0;
                    uhlVar3 = uhlVar2;
                    pk5Var2 = pk5Var;
                    w5xVar2 = w5xVar;
                    Function1 function1 = new Function1() { // from class: ju7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            byte b5 = b4;
                            w5x w5xVar3 = w5xVar2;
                            uhl uhlVar4 = uhlVar3;
                            uhl uhlVar5 = uhlVar;
                            Function2 function4 = function2;
                            ((cih) obj2).getClass();
                            switch (b5) {
                                case 0:
                                    if (((Boolean) w5xVar3.getValue()).booleanValue()) {
                                        function4.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                                    }
                                    break;
                                default:
                                    if (((Boolean) w5xVar3.getValue()).booleanValue()) {
                                        function4.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(function1);
                    objO5 = function1;
                } else {
                    uhlVar3 = uhlVar2;
                    pk5Var2 = pk5Var;
                    w5xVar2 = w5xVar;
                }
                dih dihVar = new dih((Function1) objO5, null, null, null, 62);
                o7l o7lVarH = p45.H(l7lVar, vmdVar);
                objO6 = wceVar2.o0();
                if (objO6 == pk5Var2) {
                    objO6 = new vf(uhlVar, (byte) 19);
                    wceVar2.R0(objO6);
                }
                pk5Var3 = pk5Var2;
                vlfVar4.M(o7lVarH, str3, null, null, bpyVar, tiyVar, false, null, fihVar, dihVar, null, (Function1) objO6, null, null, wceVar2, 196608, 48, 13516);
                float f3 = y29.D;
                e78.d(wceVar2, phw.g(l7lVar, f3));
                vlfVar2.I(dpy.f(uq50.d0(wceVar2, R.string.custom_routes_edit_route_description_label)), null, null, null, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                e78.d(wceVar2, phw.g(l7lVar, f2));
                String str4 = (String) uhlVar3.getValue();
                bpy bpyVar2 = new bpy(R.string.custom_routes_edit_route_description_placeholder);
                fih fihVar2 = new fih(0, 1, 7, 115);
                if (i6 == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO7 = wceVar2.o0();
                if (z8) {
                    pk5Var4 = pk5Var3;
                } else {
                    pk5Var4 = pk5Var3;
                    if (objO7 == pk5Var4) {
                        obj = objO7;
                        pk5Var5 = pk5Var4;
                    }
                    dih dihVar2 = new dih((Function1) obj, null, null, null, 62);
                    objO8 = wceVar2.o0();
                    if (objO8 == pk5Var5) {
                        objO8 = new vf(uhlVar3, (byte) 20);
                        wceVar2.R0(objO8);
                    }
                    pk5 pk5Var6 = pk5Var5;
                    vlfVar4.L(null, null, str4, bpyVar2, fihVar2, dihVar2, 4, tiyVar, false, (Function1) objO8, null, null, wceVar2, 113246208, 6, 6667);
                    o7l o7lVarE2 = jwo.e(l7lVar, f3, wceVar2, l7lVar, 1.0f);
                    mok mokVarC = rj3.c(jy9.h, false);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, o7lVarE2);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        vuhVar2 = vuhVar;
                        wceVar2.o(vuhVar2);
                    } else {
                        vuhVar2 = r19;
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, wa1Var);
                    h7z.f(wceVar2, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF3, wa1Var4);
                    w5x w5xVar3 = w5xVar2;
                    idu iduVarA2 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
                    int iHashCode4 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP4 = wceVar2.p();
                    o7l o7lVarF4 = e78.F(wceVar2, l7lVar);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA2, wa1Var);
                    h7z.f(wceVar2, q2qVarP4, wa1Var2);
                    u.A(iHashCode4, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF4, wa1Var4);
                    jy9 jy9Var = jy9.r;
                    jy9Var.y(new bpy(R.string.custom_routes_edit_cancel_cta), null, function0, null, null, false, false, null, null, 0, 0, wceVar2, ((i4 >> 6) & 896) | 48, 4088);
                    bpy bpyVar3 = new bpy(R.string.custom_routes_edit_save_cta);
                    boolean zBooleanValue = ((Boolean) w5xVar3.getValue()).booleanValue();
                    if (i6 == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO9 = wceVar2.o0();
                    if (!z9 || objO9 == pk5Var6) {
                        function3 = function2;
                        objO9 = new mu(function3, uhlVar, uhlVar3, (byte) 1);
                        wceVar2.R0(objO9);
                    } else {
                        function3 = function2;
                    }
                    jy9Var.y(bpyVar3, null, (Function0) objO9, null, null, zBooleanValue, false, null, null, 0, 0, wceVar2, 48, 4056);
                    wceVar = wceVar2;
                    jwo.r(wceVar, true, true, true);
                    z4 = z10;
                }
                pk5 pk5Var7 = pk5Var4;
                final byte b5 = 1;
                pk5Var5 = pk5Var7;
                obj = new Function1() { // from class: ju7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        byte b6 = b5;
                        w5x w5xVar4 = w5xVar2;
                        uhl uhlVar4 = uhlVar3;
                        uhl uhlVar5 = uhlVar;
                        Function2 function4 = function2;
                        ((cih) obj2).getClass();
                        switch (b6) {
                            case 0:
                                if (((Boolean) w5xVar4.getValue()).booleanValue()) {
                                    function4.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                                }
                                break;
                            default:
                                if (((Boolean) w5xVar4.getValue()).booleanValue()) {
                                    function4.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(obj);
                dih dihVar3 = new dih((Function1) obj, null, null, null, 62);
                objO8 = wceVar2.o0();
                if (objO8 == pk5Var5) {
                    objO8 = new vf(uhlVar3, (byte) 20);
                    wceVar2.R0(objO8);
                }
                pk5 pk5Var8 = pk5Var5;
                vlfVar4.L(null, null, str4, bpyVar2, fihVar2, dihVar3, 4, tiyVar, false, (Function1) objO8, null, null, wceVar2, 113246208, 6, 6667);
                o7l o7lVarE3 = jwo.e(l7lVar, f3, wceVar2, l7lVar, 1.0f);
                mok mokVarC2 = rj3.c(jy9.h, false);
                int iHashCode5 = Long.hashCode(wceVar2.T);
                q2q q2qVarP5 = wceVar2.p();
                o7l o7lVarF5 = e78.F(wceVar2, o7lVarE3);
                wceVar2.J0();
                if (wceVar2.S) {
                    vuhVar2 = vuhVar;
                    wceVar2.o(vuhVar2);
                } else {
                    vuhVar2 = r19;
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC2, wa1Var);
                h7z.f(wceVar2, q2qVarP5, wa1Var2);
                u.A(iHashCode5, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF5, wa1Var4);
                w5x w5xVar4 = w5xVar2;
                idu iduVarA3 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
                int iHashCode6 = Long.hashCode(wceVar2.T);
                q2q q2qVarP6 = wceVar2.p();
                o7l o7lVarF6 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar2);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA3, wa1Var);
                h7z.f(wceVar2, q2qVarP6, wa1Var2);
                u.A(iHashCode6, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF6, wa1Var4);
                jy9 jy9Var2 = jy9.r;
                jy9Var2.y(new bpy(R.string.custom_routes_edit_cancel_cta), null, function0, null, null, false, false, null, null, 0, 0, wceVar2, ((i4 >> 6) & 896) | 48, 4088);
                bpy bpyVar4 = new bpy(R.string.custom_routes_edit_save_cta);
                boolean zBooleanValue2 = ((Boolean) w5xVar4.getValue()).booleanValue();
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO9 = wceVar2.o0();
                if (z9) {
                    function3 = function2;
                    objO9 = new mu(function3, uhlVar, uhlVar3, (byte) 1);
                    wceVar2.R0(objO9);
                } else {
                    function3 = function2;
                    objO9 = new mu(function3, uhlVar, uhlVar3, (byte) 1);
                    wceVar2.R0(objO9);
                }
                jy9Var2.y(bpyVar4, null, (Function0) objO9, null, null, zBooleanValue2, false, null, null, 0, 0, wceVar2, 48, 4056);
                wceVar = wceVar2;
                jwo.r(wceVar, true, true, true);
                z4 = z10;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ku7(str, str2, z, function3, function0, o7lVar, z4, i2, i3);
            }
        }
        i4 |= 1572864;
        b2 = 1;
        if ((599187 & i4) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i4 & 1, z3)) {
            if (i7 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            objO0 = wceVar2.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(str, vlfVar);
                wceVar2.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(str2, vlfVar);
                wceVar2.R0(objO1);
            }
            uhlVar2 = (uhl) objO1;
            objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new vmd();
                wceVar2.R0(objO2);
            }
            vmdVar = (vmd) objO2;
            objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = pqw.b(new ki7(uhlVar, b2));
                wceVar2.R0(objO3);
            }
            w5xVar = (w5x) objO3;
            if (z) {
                i5 = R.string.custom_routes_edit_sheet_title_add;
            } else {
                i5 = R.string.custom_routes_edit_sheet_title_edit;
            }
            Boolean boolValueOf2 = Boolean.valueOf(z5);
            if ((i4 & 3670016) == 1048576) {
                z6 = true;
            } else {
                z6 = false;
            }
            objO4 = wceVar2.o0();
            if (z6) {
                b3 = 0;
                objO4 = new lu7(z5, vmdVar, null, b3);
                wceVar2.R0(objO4);
            } else {
                b3 = 0;
                objO4 = new lu7(z5, vmdVar, null, b3);
                wceVar2.R0(objO4);
            }
            isg.k(wceVar2, boolValueOf2, (Function2) objO4);
            o7l o7lVarH1 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, b3);
            int iHashCode7 = Long.hashCode(wceVar2.T);
            q2q q2qVarP7 = wceVar2.p();
            o7l o7lVarF7 = e78.F(wceVar2, o7lVarH1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar2, x05VarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar2, q2qVarP7, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode7);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar2, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar2, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar2, o7lVarF7, wa1Var8);
            ofj ofjVar2 = al6.h;
            ja3 ja3Var2 = jy9.m;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE4 = phw.e(l7lVar2, 1.0f);
            idu iduVarA4 = hdu.a(ofjVar2, ja3Var2, wceVar2, 54);
            int iHashCode8 = Long.hashCode(wceVar2.T);
            q2q q2qVarP8 = wceVar2.p();
            o7l o7lVarF8 = e78.F(wceVar2, o7lVarE4);
            wceVar2.J0();
            boolean z11 = z5;
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA4, wa1Var5);
            h7z.f(wceVar2, q2qVarP8, wa1Var6);
            u.A(iHashCode8, wceVar2, wa1Var7, wceVar2, qa0Var2);
            h7z.f(wceVar2, o7lVarF8, wa1Var8);
            vlf vlfVar5 = vlf.u;
            vlfVar5.y(new bpy(i5), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
            vlf vlfVar6 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            vlfVar6.r(bx8.D, uq50.d0(wceVar2, R.string.close_button_content_description), uq50.d0(wceVar2, R.string.close_button_content_description), null, false, a8g.SMALL, null, null, function0, wceVar2, ((i4 << 12) & 234881024) | 196608, 216);
            wceVar2.w(true);
            e78.d(wceVar2, phw.g(l7lVar2, y29.E));
            apy apyVarF2 = dpy.f(uq50.d0(wceVar2, R.string.custom_routes_edit_route_name_label));
            uiy uiyVar2 = uiy.Size200;
            vlfVar5.I(apyVarF2, null, null, null, uiyVar2, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
            zfx.b.getClass();
            float f4 = y29.A;
            e78.d(wceVar2, phw.g(l7lVar2, f4));
            vlf vlfVar7 = vlf.v;
            String str5 = (String) uhlVar.getValue();
            bpy bpyVar5 = new bpy(R.string.custom_routes_edit_route_name_placeholder);
            tiy tiyVar2 = tiy.Size200;
            fih fihVar3 = new fih(0, 1, 7, 115);
            i6 = i4 & 7168;
            if (i6 == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            objO5 = wceVar2.o0();
            if (z7) {
                final byte b6 = 0;
                uhlVar3 = uhlVar2;
                pk5Var2 = pk5Var;
                w5xVar2 = w5xVar;
                Function1 function4 = new Function1() { // from class: ju7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        byte b7 = b6;
                        w5x w5xVar5 = w5xVar2;
                        uhl uhlVar4 = uhlVar3;
                        uhl uhlVar5 = uhlVar;
                        Function2 function5 = function2;
                        ((cih) obj2).getClass();
                        switch (b7) {
                            case 0:
                                if (((Boolean) w5xVar5.getValue()).booleanValue()) {
                                    function5.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                                }
                                break;
                            default:
                                if (((Boolean) w5xVar5.getValue()).booleanValue()) {
                                    function5.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(function4);
                objO5 = function4;
            } else {
                final byte b7 = 0;
                uhlVar3 = uhlVar2;
                pk5Var2 = pk5Var;
                w5xVar2 = w5xVar;
                Function1 function5 = new Function1() { // from class: ju7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        byte b8 = b7;
                        w5x w5xVar5 = w5xVar2;
                        uhl uhlVar4 = uhlVar3;
                        uhl uhlVar5 = uhlVar;
                        Function2 function6 = function2;
                        ((cih) obj2).getClass();
                        switch (b8) {
                            case 0:
                                if (((Boolean) w5xVar5.getValue()).booleanValue()) {
                                    function6.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                                }
                                break;
                            default:
                                if (((Boolean) w5xVar5.getValue()).booleanValue()) {
                                    function6.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(function5);
                objO5 = function5;
            }
            dih dihVar4 = new dih((Function1) objO5, null, null, null, 62);
            o7l o7lVarH2 = p45.H(l7lVar2, vmdVar);
            objO6 = wceVar2.o0();
            if (objO6 == pk5Var2) {
                objO6 = new vf(uhlVar, (byte) 19);
                wceVar2.R0(objO6);
            }
            pk5Var3 = pk5Var2;
            vlfVar7.M(o7lVarH2, str5, null, null, bpyVar5, tiyVar2, false, null, fihVar3, dihVar4, null, (Function1) objO6, null, null, wceVar2, 196608, 48, 13516);
            float f5 = y29.D;
            e78.d(wceVar2, phw.g(l7lVar2, f5));
            vlfVar5.I(dpy.f(uq50.d0(wceVar2, R.string.custom_routes_edit_route_description_label)), null, null, null, uiyVar2, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
            e78.d(wceVar2, phw.g(l7lVar2, f4));
            String str6 = (String) uhlVar3.getValue();
            bpy bpyVar6 = new bpy(R.string.custom_routes_edit_route_description_placeholder);
            fih fihVar4 = new fih(0, 1, 7, 115);
            if (i6 == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            objO7 = wceVar2.o0();
            if (z8) {
                pk5Var4 = pk5Var3;
                if (objO7 == pk5Var4) {
                    obj = objO7;
                    pk5Var5 = pk5Var4;
                }
                dih dihVar5 = new dih((Function1) obj, null, null, null, 62);
                objO8 = wceVar2.o0();
                if (objO8 == pk5Var5) {
                    objO8 = new vf(uhlVar3, (byte) 20);
                    wceVar2.R0(objO8);
                }
                pk5 pk5Var9 = pk5Var5;
                vlfVar7.L(null, null, str6, bpyVar6, fihVar4, dihVar5, 4, tiyVar2, false, (Function1) objO8, null, null, wceVar2, 113246208, 6, 6667);
                o7l o7lVarE5 = jwo.e(l7lVar2, f5, wceVar2, l7lVar2, 1.0f);
                mok mokVarC3 = rj3.c(jy9.h, false);
                int iHashCode9 = Long.hashCode(wceVar2.T);
                q2q q2qVarP9 = wceVar2.p();
                o7l o7lVarF9 = e78.F(wceVar2, o7lVarE5);
                wceVar2.J0();
                if (wceVar2.S) {
                    vuhVar2 = vuhVar;
                    wceVar2.o(vuhVar2);
                } else {
                    vuhVar2 = r19;
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC3, wa1Var5);
                h7z.f(wceVar2, q2qVarP9, wa1Var6);
                u.A(iHashCode9, wceVar2, wa1Var7, wceVar2, qa0Var2);
                h7z.f(wceVar2, o7lVarF9, wa1Var8);
                w5x w5xVar5 = w5xVar2;
                idu iduVarA5 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
                int iHashCode10 = Long.hashCode(wceVar2.T);
                q2q q2qVarP10 = wceVar2.p();
                o7l o7lVarF10 = e78.F(wceVar2, l7lVar2);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar2);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA5, wa1Var5);
                h7z.f(wceVar2, q2qVarP10, wa1Var6);
                u.A(iHashCode10, wceVar2, wa1Var7, wceVar2, qa0Var2);
                h7z.f(wceVar2, o7lVarF10, wa1Var8);
                jy9 jy9Var3 = jy9.r;
                jy9Var3.y(new bpy(R.string.custom_routes_edit_cancel_cta), null, function0, null, null, false, false, null, null, 0, 0, wceVar2, ((i4 >> 6) & 896) | 48, 4088);
                bpy bpyVar7 = new bpy(R.string.custom_routes_edit_save_cta);
                boolean zBooleanValue3 = ((Boolean) w5xVar5.getValue()).booleanValue();
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO9 = wceVar2.o0();
                if (z9) {
                    function3 = function2;
                    objO9 = new mu(function3, uhlVar, uhlVar3, (byte) 1);
                    wceVar2.R0(objO9);
                } else {
                    function3 = function2;
                    objO9 = new mu(function3, uhlVar, uhlVar3, (byte) 1);
                    wceVar2.R0(objO9);
                }
                jy9Var3.y(bpyVar7, null, (Function0) objO9, null, null, zBooleanValue3, false, null, null, 0, 0, wceVar2, 48, 4056);
                wceVar = wceVar2;
                jwo.r(wceVar, true, true, true);
                z4 = z11;
            } else {
                pk5Var4 = pk5Var3;
            }
            pk5 pk5Var10 = pk5Var4;
            final byte b8 = 1;
            pk5Var5 = pk5Var10;
            obj = new Function1() { // from class: ju7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    byte b9 = b8;
                    w5x w5xVar6 = w5xVar2;
                    uhl uhlVar4 = uhlVar3;
                    uhl uhlVar5 = uhlVar;
                    Function2 function6 = function2;
                    ((cih) obj2).getClass();
                    switch (b9) {
                        case 0:
                            if (((Boolean) w5xVar6.getValue()).booleanValue()) {
                                function6.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                            }
                            break;
                        default:
                            if (((Boolean) w5xVar6.getValue()).booleanValue()) {
                                function6.invoke(uhlVar5.getValue(), uhlVar4.getValue());
                            }
                            break;
                    }
                    return Unit.a;
                }
            };
            wceVar2.R0(obj);
            dih dihVar6 = new dih((Function1) obj, null, null, null, 62);
            objO8 = wceVar2.o0();
            if (objO8 == pk5Var5) {
                objO8 = new vf(uhlVar3, (byte) 20);
                wceVar2.R0(objO8);
            }
            pk5 pk5Var11 = pk5Var5;
            vlfVar7.L(null, null, str6, bpyVar6, fihVar4, dihVar6, 4, tiyVar2, false, (Function1) objO8, null, null, wceVar2, 113246208, 6, 6667);
            o7l o7lVarE6 = jwo.e(l7lVar2, f5, wceVar2, l7lVar2, 1.0f);
            mok mokVarC4 = rj3.c(jy9.h, false);
            int iHashCode11 = Long.hashCode(wceVar2.T);
            q2q q2qVarP11 = wceVar2.p();
            o7l o7lVarF11 = e78.F(wceVar2, o7lVarE6);
            wceVar2.J0();
            if (wceVar2.S) {
                vuhVar2 = vuhVar;
                wceVar2.o(vuhVar2);
            } else {
                vuhVar2 = r19;
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC4, wa1Var5);
            h7z.f(wceVar2, q2qVarP11, wa1Var6);
            u.A(iHashCode11, wceVar2, wa1Var7, wceVar2, qa0Var2);
            h7z.f(wceVar2, o7lVarF11, wa1Var8);
            w5x w5xVar6 = w5xVar2;
            idu iduVarA6 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
            int iHashCode12 = Long.hashCode(wceVar2.T);
            q2q q2qVarP12 = wceVar2.p();
            o7l o7lVarF12 = e78.F(wceVar2, l7lVar2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar2);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA6, wa1Var5);
            h7z.f(wceVar2, q2qVarP12, wa1Var6);
            u.A(iHashCode12, wceVar2, wa1Var7, wceVar2, qa0Var2);
            h7z.f(wceVar2, o7lVarF12, wa1Var8);
            jy9 jy9Var4 = jy9.r;
            jy9Var4.y(new bpy(R.string.custom_routes_edit_cancel_cta), null, function0, null, null, false, false, null, null, 0, 0, wceVar2, ((i4 >> 6) & 896) | 48, 4088);
            bpy bpyVar8 = new bpy(R.string.custom_routes_edit_save_cta);
            boolean zBooleanValue4 = ((Boolean) w5xVar6.getValue()).booleanValue();
            if (i6 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            objO9 = wceVar2.o0();
            if (z9) {
                function3 = function2;
                objO9 = new mu(function3, uhlVar, uhlVar3, (byte) 1);
                wceVar2.R0(objO9);
            } else {
                function3 = function2;
                objO9 = new mu(function3, uhlVar, uhlVar3, (byte) 1);
                wceVar2.R0(objO9);
            }
            jy9Var4.y(bpyVar8, null, (Function0) objO9, null, null, zBooleanValue4, false, null, null, 0, 0, wceVar2, 48, 4056);
            wceVar = wceVar2;
            jwo.r(wceVar, true, true, true);
            z4 = z11;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ku7(str, str2, z, function3, function0, o7lVar, z4, i2, i3);
        }
    }

    public static final void j(int i2, rk5 rk5Var, Function0 function0, Function1 function1, boolean z) {
        int i3;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-734032114);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            f7w f7wVar = f7w.MidExpanded;
            egc.w.j(null, szr.K(-594273550, wceVar, new gi3(function1, z, function0, b2)), rjk.b(new Pair(f7wVar, new l6w(650.0f))), false, f7wVar, null, null, null, null, null, function0, null, null, wceVar, 27696, (i3 >> 6) & 14, 7137);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tl9(function1, z, function0, i2);
        }
    }

    public static final void k(List list, rk5 rk5Var, int i2) {
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-803236103);
        int i3 = (wceVar.h(list) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new sqw();
                wceVar.R0(objO0);
            }
            sqw sqwVar = (sqw) objO0;
            o7l o7lVarO = o41.O(phw.d(l7l.b, 1.0f));
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new o1(list, sqwVar, (byte) 7);
                wceVar.R0(objO1);
            }
            p45.d(o7lVarO, e1iVarA, null, null, null, null, false, null, (Function1) objO1, wceVar, 0, 508);
            Unit unit = Unit.a;
            boolean zH = wceVar.h(e1iVarA) | (i4 == 4);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                b2 = 0;
                objO2 = new f01(e1iVarA, list, null, b2);
                wceVar.R0(objO2);
            } else {
                b2 = 0;
            }
            isg.k(wceVar, unit, (Function2) objO2);
        } else {
            b2 = 0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d01(list, i2, b2);
        }
    }

    public static final void l(o01 o01Var, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        o01 o01Var2 = o01Var;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1550723821);
        int i3 = i2 | (wceVar.h(o01Var2) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarC = androidx.compose.foundation.b.c(phw.e(l7lVar, 1.0f), false, null, null, function0, 15);
            zfx.b.getClass();
            vlfVar.J(dpy.f(o01Var2.a), ut3.H0(o7lVarC, 0.0f, y29.C, 1), null, null, viy.Size300, 0, 0, null, null, null, wceVar, 24576, 1004);
            if (z) {
                wceVar.F0(945551342);
                o7l o7lVarH0 = ut3.H0(l7lVar, y29.E, 0.0f, 2);
                boolean z2 = false;
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
                wceVar.F0(120760548);
                o01Var2 = o01Var;
                for (String str : o01Var2.b.b) {
                    jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                    vlfVar.I(dpy.f(str), null, null, null, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                    z2 = z2;
                }
                boolean z3 = z2;
                jwo.r(wceVar, z3, true, z3);
            } else {
                o01Var2 = o01Var;
                wceVar.F0(945927093);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) o01Var2, z, (Object) function0, i2, (byte) 1);
        }
    }

    public static final void m(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-929541248);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new rjb((byte) 27);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(l7l.b, true, (Function1) objO0);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.I(new bpy(R.string.observation_result_feedback_correct_identification), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            vlfVar.I(new bpy(R.string.observation_result_feedback_sent), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01b9  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void n(Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        wce wceVar;
        pk5 pk5Var;
        byte b2;
        pk5 pk5Var2;
        Object objO0;
        Function0 function2 = function1;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2117774333);
        int i3 = i2 | (wceVar2.j(function0) ? 4 : 2) | (wceVar2.j(function2) ? 32 : 16);
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            String strD0 = uq50.d0(wceVar2, R.string.or_label);
            String strD1 = uq50.d0(wceVar2, R.string.observation_result_feedback_yes);
            String strD2 = uq50.d0(wceVar2, R.string.observation_result_feedback_no);
            zfx.b.getClass();
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            boolean zH = ((i3 & 14) == 4) | wceVar2.h(strD1) | wceVar2.h(strD2) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar2.o0();
            pk5 pk5Var3 = qk5.a;
            if (zH || objO1 == pk5Var3) {
                gqc gqcVar = new gqc(strD1, strD2, function0, function2, (byte) 0);
                wceVar2.R0(gqcVar);
                objO1 = gqcVar;
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarC = yhv.c(l7lVar, true, (Function1) objO1);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.I(new bpy(R.string.observation_result_feedback_correct_identification), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
            egc egcVar = egc.p;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var3) {
                objO2 = new rjb((byte) 28);
                wceVar2.R0(objO2);
            }
            o7l o7lVarC2 = yhv.c(l7lVar, false, (Function1) objO2);
            bpy bpyVar = new bpy(R.string.observation_result_feedback_yes);
            uiy uiyVar = uiy.Size200;
            egcVar.k(bpyVar, uiyVar, o7lVarC2, null, null, null, null, null, false, function0, 0, 0, wceVar2, ((i3 << 27) & 1879048192) | 48, 0, 3576);
            bpy bpyVar2 = new bpy(R.string.observation_result_feedback_separator);
            boolean zH2 = wceVar2.h(strD0);
            Object objO3 = wceVar2.o0();
            if (zH2) {
                pk5Var = pk5Var3;
            } else {
                pk5Var = pk5Var3;
                if (objO3 != pk5Var) {
                    b2 = 1;
                }
                pk5Var2 = pk5Var;
                vlfVar.I(bpyVar2, yhv.c(l7lVar, false, (Function1) objO3), null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1020);
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var2) {
                    objO0 = new rjb((byte) 29);
                    wceVar2.R0(objO0);
                }
                egcVar.k(new bpy(R.string.observation_result_feedback_no), uiyVar, yhv.c(l7lVar, false, (Function1) objO0), null, null, null, null, null, false, function1, 0, 0, wceVar2, ((i3 << 24) & 1879048192) | 48, 0, 3576);
                function2 = function1;
                wceVar = wceVar2;
                wceVar.w(true);
            }
            b2 = 1;
            objO3 = new zac(strD0, b2);
            wceVar2.R0(objO3);
            pk5Var2 = pk5Var;
            vlfVar.I(bpyVar2, yhv.c(l7lVar, false, (Function1) objO3), null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1020);
            objO0 = wceVar2.o0();
            if (objO0 == pk5Var2) {
                objO0 = new rjb((byte) 29);
                wceVar2.R0(objO0);
            }
            egcVar.k(new bpy(R.string.observation_result_feedback_no), uiyVar, yhv.c(l7lVar, false, (Function1) objO0), null, null, null, null, null, false, function1, 0, 0, wceVar2, ((i3 << 24) & 1879048192) | 48, 0, 3576);
            function2 = function1;
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function2, i2, (byte) 0);
        }
    }

    public static final void o(int i2, rk5 rk5Var, o7l o7lVar, List list) {
        vlf vlfVar = vlf.t;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-882086200);
        els elsVar = new els();
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = b.d(y9a.b, vlfVar);
            wceVar.R0(objO0);
        }
        byte b2 = 0;
        wceVar.w(false);
        uhl uhlVar = (uhl) objO0;
        wceVar.G0(-492369756);
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = b.d(0L, vlfVar);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        uhl uhlVar2 = (uhl) objO1;
        wceVar.G0(-492369756);
        Object objO2 = wceVar.o0();
        if (objO2 == pk5Var) {
            objO2 = b.d(new Rect(), vlfVar);
            wceVar.R0(objO2);
        }
        wceVar.w(false);
        uhl uhlVar3 = (uhl) objO2;
        isg.k(wceVar, Unit.a, new a01((Object) elsVar, (Object) list, (Object) uhlVar2, (Object) uhlVar, (Object) uhlVar3, (Continuation) null, (byte) 18));
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(uhlVar3);
        Object objO3 = wceVar.o0();
        if (zH || objO3 == pk5Var) {
            objO3 = new xkh(uhlVar3, b2);
            wceVar.R0(objO3);
        }
        wceVar.w(false);
        o7l o7lVarF = eo1.F(o7lVar, (Function1) objO3);
        wceVar.G0(1157296644);
        boolean zH2 = wceVar.h(uhlVar);
        Object objO4 = wceVar.o0();
        if (zH2 || objO4 == pk5Var) {
            objO4 = new xkh(uhlVar, (byte) 1);
            wceVar.R0(objO4);
        }
        wceVar.w(false);
        o41.a(0, wceVar, o7lVarF, (Function1) objO4);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(o7lVar, list, i2, (byte) 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void p(final iap iapVar, final q3c q3cVar, rk5 rk5Var, int i2) {
        int i3;
        elv elvVar = elv.n;
        iapVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1882913592);
        final byte b2 = 2;
        final byte b3 = 4;
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(iapVar) : wceVar.j(iapVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(q3cVar) ? 32 : 16;
        }
        final byte b4 = 1;
        final byte b5 = 0;
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.w0();
        } else if (iapVar instanceof fap) {
            wceVar.F0(1298736668);
            wceVar.w(false);
        } else {
            boolean z = iapVar instanceof eap;
            pk5 pk5Var = qk5.a;
            if (z) {
                wceVar.F0(1606211057);
                int i4 = i3 & SyslogConstants.LOG_ALERT;
                int i5 = i3 & 14;
                boolean z2 = (i4 == 32) | (i5 == 4 || ((i3 & 8) != 0 && wceVar.j(iapVar)));
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var) {
                    objO0 = new Function0() { // from class: skb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Object value;
                            r3c r3cVarU4;
                            Object value2;
                            r3c r3cVarU5;
                            Object value3;
                            r3c r3cVarU6;
                            Object value4;
                            r3c r3cVarU7;
                            Object value5;
                            r3c r3cVarU8;
                            Object value6;
                            r3c r3cVarU9;
                            byte b6 = b5;
                            fap fapVar = fap.a;
                            iap iapVar2 = iapVar;
                            q3c q3cVar2 = q3cVar;
                            switch (b6) {
                                case 0:
                                    q3cVar2.S6(((eap) iapVar2).a);
                                    break;
                                case 1:
                                    long j2 = ((eap) iapVar2).a;
                                    b6x b6xVar = q3cVar2.d;
                                    b6xVar.getClass();
                                    e6x e6xVar = b6xVar.c;
                                    do {
                                        value = e6xVar.getValue();
                                        ((r3c) b6xVar.U4()).getClass();
                                        ug5 ug5Var = q3cVar2.l;
                                        r3cVarU4 = q3cVar2.U4();
                                        ug5Var.getClass();
                                    } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                    break;
                                case 2:
                                    long j3 = ((eap) iapVar2).a;
                                    b6x b6xVar2 = q3cVar2.d;
                                    b6xVar2.getClass();
                                    e6x e6xVar2 = b6xVar2.c;
                                    do {
                                        value2 = e6xVar2.getValue();
                                        ((r3c) b6xVar2.U4()).getClass();
                                        ug5 ug5Var2 = q3cVar2.l;
                                        r3cVarU5 = q3cVar2.U4();
                                        ug5Var2.getClass();
                                    } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                    break;
                                case 3:
                                    q3cVar2.S6(((gap) iapVar2).a);
                                    break;
                                case 4:
                                    long j4 = ((gap) iapVar2).a;
                                    b6x b6xVar3 = q3cVar2.d;
                                    b6xVar3.getClass();
                                    e6x e6xVar3 = b6xVar3.c;
                                    do {
                                        value3 = e6xVar3.getValue();
                                        ((r3c) b6xVar3.U4()).getClass();
                                        ug5 ug5Var3 = q3cVar2.l;
                                        r3cVarU6 = q3cVar2.U4();
                                        ug5Var3.getClass();
                                    } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                    break;
                                case 5:
                                    long j5 = ((gap) iapVar2).a;
                                    b6x b6xVar4 = q3cVar2.d;
                                    b6xVar4.getClass();
                                    e6x e6xVar4 = b6xVar4.c;
                                    do {
                                        value4 = e6xVar4.getValue();
                                        ((r3c) b6xVar4.U4()).getClass();
                                        ug5 ug5Var4 = q3cVar2.l;
                                        r3cVarU7 = q3cVar2.U4();
                                        ug5Var4.getClass();
                                    } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                    break;
                                case 6:
                                    q3cVar2.S6(((hap) iapVar2).a);
                                    break;
                                case 7:
                                    long j6 = ((hap) iapVar2).a;
                                    b6x b6xVar5 = q3cVar2.d;
                                    b6xVar5.getClass();
                                    e6x e6xVar5 = b6xVar5.c;
                                    do {
                                        value5 = e6xVar5.getValue();
                                        ((r3c) b6xVar5.U4()).getClass();
                                        ug5 ug5Var5 = q3cVar2.l;
                                        r3cVarU8 = q3cVar2.U4();
                                        ug5Var5.getClass();
                                    } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                    break;
                                default:
                                    long j7 = ((hap) iapVar2).a;
                                    b6x b6xVar6 = q3cVar2.d;
                                    b6xVar6.getClass();
                                    e6x e6xVar6 = b6xVar6.c;
                                    do {
                                        value6 = e6xVar6.getValue();
                                        ((r3c) b6xVar6.U4()).getClass();
                                        ug5 ug5Var6 = q3cVar2.l;
                                        r3cVarU9 = q3cVar2.U4();
                                        ug5Var6.getClass();
                                    } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean z3 = (i4 == 32) | (i5 == 4 || ((i3 & 8) != 0 && wceVar.j(iapVar)));
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new Function0() { // from class: skb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Object value;
                            r3c r3cVarU4;
                            Object value2;
                            r3c r3cVarU5;
                            Object value3;
                            r3c r3cVarU6;
                            Object value4;
                            r3c r3cVarU7;
                            Object value5;
                            r3c r3cVarU8;
                            Object value6;
                            r3c r3cVarU9;
                            byte b6 = b4;
                            fap fapVar = fap.a;
                            iap iapVar2 = iapVar;
                            q3c q3cVar2 = q3cVar;
                            switch (b6) {
                                case 0:
                                    q3cVar2.S6(((eap) iapVar2).a);
                                    break;
                                case 1:
                                    long j2 = ((eap) iapVar2).a;
                                    b6x b6xVar = q3cVar2.d;
                                    b6xVar.getClass();
                                    e6x e6xVar = b6xVar.c;
                                    do {
                                        value = e6xVar.getValue();
                                        ((r3c) b6xVar.U4()).getClass();
                                        ug5 ug5Var = q3cVar2.l;
                                        r3cVarU4 = q3cVar2.U4();
                                        ug5Var.getClass();
                                    } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                    break;
                                case 2:
                                    long j3 = ((eap) iapVar2).a;
                                    b6x b6xVar2 = q3cVar2.d;
                                    b6xVar2.getClass();
                                    e6x e6xVar2 = b6xVar2.c;
                                    do {
                                        value2 = e6xVar2.getValue();
                                        ((r3c) b6xVar2.U4()).getClass();
                                        ug5 ug5Var2 = q3cVar2.l;
                                        r3cVarU5 = q3cVar2.U4();
                                        ug5Var2.getClass();
                                    } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                    break;
                                case 3:
                                    q3cVar2.S6(((gap) iapVar2).a);
                                    break;
                                case 4:
                                    long j4 = ((gap) iapVar2).a;
                                    b6x b6xVar3 = q3cVar2.d;
                                    b6xVar3.getClass();
                                    e6x e6xVar3 = b6xVar3.c;
                                    do {
                                        value3 = e6xVar3.getValue();
                                        ((r3c) b6xVar3.U4()).getClass();
                                        ug5 ug5Var3 = q3cVar2.l;
                                        r3cVarU6 = q3cVar2.U4();
                                        ug5Var3.getClass();
                                    } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                    break;
                                case 5:
                                    long j5 = ((gap) iapVar2).a;
                                    b6x b6xVar4 = q3cVar2.d;
                                    b6xVar4.getClass();
                                    e6x e6xVar4 = b6xVar4.c;
                                    do {
                                        value4 = e6xVar4.getValue();
                                        ((r3c) b6xVar4.U4()).getClass();
                                        ug5 ug5Var4 = q3cVar2.l;
                                        r3cVarU7 = q3cVar2.U4();
                                        ug5Var4.getClass();
                                    } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                    break;
                                case 6:
                                    q3cVar2.S6(((hap) iapVar2).a);
                                    break;
                                case 7:
                                    long j6 = ((hap) iapVar2).a;
                                    b6x b6xVar5 = q3cVar2.d;
                                    b6xVar5.getClass();
                                    e6x e6xVar5 = b6xVar5.c;
                                    do {
                                        value5 = e6xVar5.getValue();
                                        ((r3c) b6xVar5.U4()).getClass();
                                        ug5 ug5Var5 = q3cVar2.l;
                                        r3cVarU8 = q3cVar2.U4();
                                        ug5Var5.getClass();
                                    } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                    break;
                                default:
                                    long j7 = ((hap) iapVar2).a;
                                    b6x b6xVar6 = q3cVar2.d;
                                    b6xVar6.getClass();
                                    e6x e6xVar6 = b6xVar6.c;
                                    do {
                                        value6 = e6xVar6.getValue();
                                        ((r3c) b6xVar6.U4()).getClass();
                                        ug5 ug5Var6 = q3cVar2.l;
                                        r3cVarU9 = q3cVar2.U4();
                                        ug5Var6.getClass();
                                    } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO1);
                }
                Function0 function1 = (Function0) objO1;
                byte b6 = i4 == 32 ? (byte) 1 : (byte) 0;
                if (i5 != 4 && ((i3 & 8) == 0 || !wceVar.j(iapVar))) {
                    b4 = 0;
                }
                int i6 = b6 | b4;
                Object objO2 = wceVar.o0();
                if (i6 != 0 || objO2 == pk5Var) {
                    objO2 = new Function0() { // from class: skb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Object value;
                            r3c r3cVarU4;
                            Object value2;
                            r3c r3cVarU5;
                            Object value3;
                            r3c r3cVarU6;
                            Object value4;
                            r3c r3cVarU7;
                            Object value5;
                            r3c r3cVarU8;
                            Object value6;
                            r3c r3cVarU9;
                            byte b7 = b2;
                            fap fapVar = fap.a;
                            iap iapVar2 = iapVar;
                            q3c q3cVar2 = q3cVar;
                            switch (b7) {
                                case 0:
                                    q3cVar2.S6(((eap) iapVar2).a);
                                    break;
                                case 1:
                                    long j2 = ((eap) iapVar2).a;
                                    b6x b6xVar = q3cVar2.d;
                                    b6xVar.getClass();
                                    e6x e6xVar = b6xVar.c;
                                    do {
                                        value = e6xVar.getValue();
                                        ((r3c) b6xVar.U4()).getClass();
                                        ug5 ug5Var = q3cVar2.l;
                                        r3cVarU4 = q3cVar2.U4();
                                        ug5Var.getClass();
                                    } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                    break;
                                case 2:
                                    long j3 = ((eap) iapVar2).a;
                                    b6x b6xVar2 = q3cVar2.d;
                                    b6xVar2.getClass();
                                    e6x e6xVar2 = b6xVar2.c;
                                    do {
                                        value2 = e6xVar2.getValue();
                                        ((r3c) b6xVar2.U4()).getClass();
                                        ug5 ug5Var2 = q3cVar2.l;
                                        r3cVarU5 = q3cVar2.U4();
                                        ug5Var2.getClass();
                                    } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                    break;
                                case 3:
                                    q3cVar2.S6(((gap) iapVar2).a);
                                    break;
                                case 4:
                                    long j4 = ((gap) iapVar2).a;
                                    b6x b6xVar3 = q3cVar2.d;
                                    b6xVar3.getClass();
                                    e6x e6xVar3 = b6xVar3.c;
                                    do {
                                        value3 = e6xVar3.getValue();
                                        ((r3c) b6xVar3.U4()).getClass();
                                        ug5 ug5Var3 = q3cVar2.l;
                                        r3cVarU6 = q3cVar2.U4();
                                        ug5Var3.getClass();
                                    } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                    break;
                                case 5:
                                    long j5 = ((gap) iapVar2).a;
                                    b6x b6xVar4 = q3cVar2.d;
                                    b6xVar4.getClass();
                                    e6x e6xVar4 = b6xVar4.c;
                                    do {
                                        value4 = e6xVar4.getValue();
                                        ((r3c) b6xVar4.U4()).getClass();
                                        ug5 ug5Var4 = q3cVar2.l;
                                        r3cVarU7 = q3cVar2.U4();
                                        ug5Var4.getClass();
                                    } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                    break;
                                case 6:
                                    q3cVar2.S6(((hap) iapVar2).a);
                                    break;
                                case 7:
                                    long j6 = ((hap) iapVar2).a;
                                    b6x b6xVar5 = q3cVar2.d;
                                    b6xVar5.getClass();
                                    e6x e6xVar5 = b6xVar5.c;
                                    do {
                                        value5 = e6xVar5.getValue();
                                        ((r3c) b6xVar5.U4()).getClass();
                                        ug5 ug5Var5 = q3cVar2.l;
                                        r3cVarU8 = q3cVar2.U4();
                                        ug5Var5.getClass();
                                    } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                    break;
                                default:
                                    long j7 = ((hap) iapVar2).a;
                                    b6x b6xVar6 = q3cVar2.d;
                                    b6xVar6.getClass();
                                    e6x e6xVar6 = b6xVar6.c;
                                    do {
                                        value6 = e6xVar6.getValue();
                                        ((r3c) b6xVar6.U4()).getClass();
                                        ug5 ug5Var6 = q3cVar2.l;
                                        r3cVarU9 = q3cVar2.U4();
                                        ug5Var6.getClass();
                                    } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO2);
                }
                elvVar.w(function0, function1, (Function0) objO2, wceVar, 3072);
                wceVar.w(false);
            } else {
                final byte b7 = 8;
                if (iapVar instanceof gap) {
                    wceVar.F0(1606775908);
                    double d2 = ((gap) iapVar).b;
                    int i7 = i3 & SyslogConstants.LOG_ALERT;
                    int i8 = i3 & 14;
                    boolean z4 = (i7 == 32) | (i8 == 4 || ((i3 & 8) != 0 && wceVar.j(iapVar)));
                    Object objO3 = wceVar.o0();
                    if (z4 || objO3 == pk5Var) {
                        final byte b8 = 3;
                        objO3 = new Function0() { // from class: skb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                r3c r3cVarU4;
                                Object value2;
                                r3c r3cVarU5;
                                Object value3;
                                r3c r3cVarU6;
                                Object value4;
                                r3c r3cVarU7;
                                Object value5;
                                r3c r3cVarU8;
                                Object value6;
                                r3c r3cVarU9;
                                byte b9 = b8;
                                fap fapVar = fap.a;
                                iap iapVar2 = iapVar;
                                q3c q3cVar2 = q3cVar;
                                switch (b9) {
                                    case 0:
                                        q3cVar2.S6(((eap) iapVar2).a);
                                        break;
                                    case 1:
                                        long j2 = ((eap) iapVar2).a;
                                        b6x b6xVar = q3cVar2.d;
                                        b6xVar.getClass();
                                        e6x e6xVar = b6xVar.c;
                                        do {
                                            value = e6xVar.getValue();
                                            ((r3c) b6xVar.U4()).getClass();
                                            ug5 ug5Var = q3cVar2.l;
                                            r3cVarU4 = q3cVar2.U4();
                                            ug5Var.getClass();
                                        } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                        break;
                                    case 2:
                                        long j3 = ((eap) iapVar2).a;
                                        b6x b6xVar2 = q3cVar2.d;
                                        b6xVar2.getClass();
                                        e6x e6xVar2 = b6xVar2.c;
                                        do {
                                            value2 = e6xVar2.getValue();
                                            ((r3c) b6xVar2.U4()).getClass();
                                            ug5 ug5Var2 = q3cVar2.l;
                                            r3cVarU5 = q3cVar2.U4();
                                            ug5Var2.getClass();
                                        } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                        break;
                                    case 3:
                                        q3cVar2.S6(((gap) iapVar2).a);
                                        break;
                                    case 4:
                                        long j4 = ((gap) iapVar2).a;
                                        b6x b6xVar3 = q3cVar2.d;
                                        b6xVar3.getClass();
                                        e6x e6xVar3 = b6xVar3.c;
                                        do {
                                            value3 = e6xVar3.getValue();
                                            ((r3c) b6xVar3.U4()).getClass();
                                            ug5 ug5Var3 = q3cVar2.l;
                                            r3cVarU6 = q3cVar2.U4();
                                            ug5Var3.getClass();
                                        } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                        break;
                                    case 5:
                                        long j5 = ((gap) iapVar2).a;
                                        b6x b6xVar4 = q3cVar2.d;
                                        b6xVar4.getClass();
                                        e6x e6xVar4 = b6xVar4.c;
                                        do {
                                            value4 = e6xVar4.getValue();
                                            ((r3c) b6xVar4.U4()).getClass();
                                            ug5 ug5Var4 = q3cVar2.l;
                                            r3cVarU7 = q3cVar2.U4();
                                            ug5Var4.getClass();
                                        } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                        break;
                                    case 6:
                                        q3cVar2.S6(((hap) iapVar2).a);
                                        break;
                                    case 7:
                                        long j6 = ((hap) iapVar2).a;
                                        b6x b6xVar5 = q3cVar2.d;
                                        b6xVar5.getClass();
                                        e6x e6xVar5 = b6xVar5.c;
                                        do {
                                            value5 = e6xVar5.getValue();
                                            ((r3c) b6xVar5.U4()).getClass();
                                            ug5 ug5Var5 = q3cVar2.l;
                                            r3cVarU8 = q3cVar2.U4();
                                            ug5Var5.getClass();
                                        } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                        break;
                                    default:
                                        long j7 = ((hap) iapVar2).a;
                                        b6x b6xVar6 = q3cVar2.d;
                                        b6xVar6.getClass();
                                        e6x e6xVar6 = b6xVar6.c;
                                        do {
                                            value6 = e6xVar6.getValue();
                                            ((r3c) b6xVar6.U4()).getClass();
                                            ug5 ug5Var6 = q3cVar2.l;
                                            r3cVarU9 = q3cVar2.U4();
                                            ug5Var6.getClass();
                                        } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO3);
                    }
                    Function0 function2 = (Function0) objO3;
                    boolean z5 = (i7 == 32) | (i8 == 4 || ((i3 & 8) != 0 && wceVar.j(iapVar)));
                    Object objO4 = wceVar.o0();
                    if (z5 || objO4 == pk5Var) {
                        objO4 = new Function0() { // from class: skb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                r3c r3cVarU4;
                                Object value2;
                                r3c r3cVarU5;
                                Object value3;
                                r3c r3cVarU6;
                                Object value4;
                                r3c r3cVarU7;
                                Object value5;
                                r3c r3cVarU8;
                                Object value6;
                                r3c r3cVarU9;
                                byte b9 = b3;
                                fap fapVar = fap.a;
                                iap iapVar2 = iapVar;
                                q3c q3cVar2 = q3cVar;
                                switch (b9) {
                                    case 0:
                                        q3cVar2.S6(((eap) iapVar2).a);
                                        break;
                                    case 1:
                                        long j2 = ((eap) iapVar2).a;
                                        b6x b6xVar = q3cVar2.d;
                                        b6xVar.getClass();
                                        e6x e6xVar = b6xVar.c;
                                        do {
                                            value = e6xVar.getValue();
                                            ((r3c) b6xVar.U4()).getClass();
                                            ug5 ug5Var = q3cVar2.l;
                                            r3cVarU4 = q3cVar2.U4();
                                            ug5Var.getClass();
                                        } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                        break;
                                    case 2:
                                        long j3 = ((eap) iapVar2).a;
                                        b6x b6xVar2 = q3cVar2.d;
                                        b6xVar2.getClass();
                                        e6x e6xVar2 = b6xVar2.c;
                                        do {
                                            value2 = e6xVar2.getValue();
                                            ((r3c) b6xVar2.U4()).getClass();
                                            ug5 ug5Var2 = q3cVar2.l;
                                            r3cVarU5 = q3cVar2.U4();
                                            ug5Var2.getClass();
                                        } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                        break;
                                    case 3:
                                        q3cVar2.S6(((gap) iapVar2).a);
                                        break;
                                    case 4:
                                        long j4 = ((gap) iapVar2).a;
                                        b6x b6xVar3 = q3cVar2.d;
                                        b6xVar3.getClass();
                                        e6x e6xVar3 = b6xVar3.c;
                                        do {
                                            value3 = e6xVar3.getValue();
                                            ((r3c) b6xVar3.U4()).getClass();
                                            ug5 ug5Var3 = q3cVar2.l;
                                            r3cVarU6 = q3cVar2.U4();
                                            ug5Var3.getClass();
                                        } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                        break;
                                    case 5:
                                        long j5 = ((gap) iapVar2).a;
                                        b6x b6xVar4 = q3cVar2.d;
                                        b6xVar4.getClass();
                                        e6x e6xVar4 = b6xVar4.c;
                                        do {
                                            value4 = e6xVar4.getValue();
                                            ((r3c) b6xVar4.U4()).getClass();
                                            ug5 ug5Var4 = q3cVar2.l;
                                            r3cVarU7 = q3cVar2.U4();
                                            ug5Var4.getClass();
                                        } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                        break;
                                    case 6:
                                        q3cVar2.S6(((hap) iapVar2).a);
                                        break;
                                    case 7:
                                        long j6 = ((hap) iapVar2).a;
                                        b6x b6xVar5 = q3cVar2.d;
                                        b6xVar5.getClass();
                                        e6x e6xVar5 = b6xVar5.c;
                                        do {
                                            value5 = e6xVar5.getValue();
                                            ((r3c) b6xVar5.U4()).getClass();
                                            ug5 ug5Var5 = q3cVar2.l;
                                            r3cVarU8 = q3cVar2.U4();
                                            ug5Var5.getClass();
                                        } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                        break;
                                    default:
                                        long j7 = ((hap) iapVar2).a;
                                        b6x b6xVar6 = q3cVar2.d;
                                        b6xVar6.getClass();
                                        e6x e6xVar6 = b6xVar6.c;
                                        do {
                                            value6 = e6xVar6.getValue();
                                            ((r3c) b6xVar6.U4()).getClass();
                                            ug5 ug5Var6 = q3cVar2.l;
                                            r3cVarU9 = q3cVar2.U4();
                                            ug5Var6.getClass();
                                        } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO4);
                    }
                    Function0 function3 = (Function0) objO4;
                    boolean z6 = (i7 == 32) | (i8 == 4 || ((i3 & 8) != 0 && wceVar.j(iapVar)));
                    Object objO5 = wceVar.o0();
                    if (z6 || objO5 == pk5Var) {
                        final byte b9 = 5;
                        objO5 = new Function0() { // from class: skb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                r3c r3cVarU4;
                                Object value2;
                                r3c r3cVarU5;
                                Object value3;
                                r3c r3cVarU6;
                                Object value4;
                                r3c r3cVarU7;
                                Object value5;
                                r3c r3cVarU8;
                                Object value6;
                                r3c r3cVarU9;
                                byte b10 = b9;
                                fap fapVar = fap.a;
                                iap iapVar2 = iapVar;
                                q3c q3cVar2 = q3cVar;
                                switch (b10) {
                                    case 0:
                                        q3cVar2.S6(((eap) iapVar2).a);
                                        break;
                                    case 1:
                                        long j2 = ((eap) iapVar2).a;
                                        b6x b6xVar = q3cVar2.d;
                                        b6xVar.getClass();
                                        e6x e6xVar = b6xVar.c;
                                        do {
                                            value = e6xVar.getValue();
                                            ((r3c) b6xVar.U4()).getClass();
                                            ug5 ug5Var = q3cVar2.l;
                                            r3cVarU4 = q3cVar2.U4();
                                            ug5Var.getClass();
                                        } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                        break;
                                    case 2:
                                        long j3 = ((eap) iapVar2).a;
                                        b6x b6xVar2 = q3cVar2.d;
                                        b6xVar2.getClass();
                                        e6x e6xVar2 = b6xVar2.c;
                                        do {
                                            value2 = e6xVar2.getValue();
                                            ((r3c) b6xVar2.U4()).getClass();
                                            ug5 ug5Var2 = q3cVar2.l;
                                            r3cVarU5 = q3cVar2.U4();
                                            ug5Var2.getClass();
                                        } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                        break;
                                    case 3:
                                        q3cVar2.S6(((gap) iapVar2).a);
                                        break;
                                    case 4:
                                        long j4 = ((gap) iapVar2).a;
                                        b6x b6xVar3 = q3cVar2.d;
                                        b6xVar3.getClass();
                                        e6x e6xVar3 = b6xVar3.c;
                                        do {
                                            value3 = e6xVar3.getValue();
                                            ((r3c) b6xVar3.U4()).getClass();
                                            ug5 ug5Var3 = q3cVar2.l;
                                            r3cVarU6 = q3cVar2.U4();
                                            ug5Var3.getClass();
                                        } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                        break;
                                    case 5:
                                        long j5 = ((gap) iapVar2).a;
                                        b6x b6xVar4 = q3cVar2.d;
                                        b6xVar4.getClass();
                                        e6x e6xVar4 = b6xVar4.c;
                                        do {
                                            value4 = e6xVar4.getValue();
                                            ((r3c) b6xVar4.U4()).getClass();
                                            ug5 ug5Var4 = q3cVar2.l;
                                            r3cVarU7 = q3cVar2.U4();
                                            ug5Var4.getClass();
                                        } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                        break;
                                    case 6:
                                        q3cVar2.S6(((hap) iapVar2).a);
                                        break;
                                    case 7:
                                        long j6 = ((hap) iapVar2).a;
                                        b6x b6xVar5 = q3cVar2.d;
                                        b6xVar5.getClass();
                                        e6x e6xVar5 = b6xVar5.c;
                                        do {
                                            value5 = e6xVar5.getValue();
                                            ((r3c) b6xVar5.U4()).getClass();
                                            ug5 ug5Var5 = q3cVar2.l;
                                            r3cVarU8 = q3cVar2.U4();
                                            ug5Var5.getClass();
                                        } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                        break;
                                    default:
                                        long j7 = ((hap) iapVar2).a;
                                        b6x b6xVar6 = q3cVar2.d;
                                        b6xVar6.getClass();
                                        e6x e6xVar6 = b6xVar6.c;
                                        do {
                                            value6 = e6xVar6.getValue();
                                            ((r3c) b6xVar6.U4()).getClass();
                                            ug5 ug5Var6 = q3cVar2.l;
                                            r3cVarU9 = q3cVar2.U4();
                                            ug5Var6.getClass();
                                        } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO5);
                    }
                    elvVar.F(function2, function3, (Function0) objO5, d2, wceVar, 24576);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    if (!(iapVar instanceof hap)) {
                        throw yjx.p(wceVar, 1298736382, false);
                    }
                    wceVar.F0(1607329010);
                    int i9 = i3 & SyslogConstants.LOG_ALERT;
                    int i10 = i3 & 14;
                    boolean z7 = (i9 == 32) | (i10 == 4 || ((i3 & 8) != 0 && wceVar.j(iapVar)));
                    Object objO6 = wceVar.o0();
                    if (z7 || objO6 == pk5Var) {
                        final byte b10 = 6;
                        objO6 = new Function0() { // from class: skb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                r3c r3cVarU4;
                                Object value2;
                                r3c r3cVarU5;
                                Object value3;
                                r3c r3cVarU6;
                                Object value4;
                                r3c r3cVarU7;
                                Object value5;
                                r3c r3cVarU8;
                                Object value6;
                                r3c r3cVarU9;
                                byte b11 = b10;
                                fap fapVar = fap.a;
                                iap iapVar2 = iapVar;
                                q3c q3cVar2 = q3cVar;
                                switch (b11) {
                                    case 0:
                                        q3cVar2.S6(((eap) iapVar2).a);
                                        break;
                                    case 1:
                                        long j2 = ((eap) iapVar2).a;
                                        b6x b6xVar = q3cVar2.d;
                                        b6xVar.getClass();
                                        e6x e6xVar = b6xVar.c;
                                        do {
                                            value = e6xVar.getValue();
                                            ((r3c) b6xVar.U4()).getClass();
                                            ug5 ug5Var = q3cVar2.l;
                                            r3cVarU4 = q3cVar2.U4();
                                            ug5Var.getClass();
                                        } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                        break;
                                    case 2:
                                        long j3 = ((eap) iapVar2).a;
                                        b6x b6xVar2 = q3cVar2.d;
                                        b6xVar2.getClass();
                                        e6x e6xVar2 = b6xVar2.c;
                                        do {
                                            value2 = e6xVar2.getValue();
                                            ((r3c) b6xVar2.U4()).getClass();
                                            ug5 ug5Var2 = q3cVar2.l;
                                            r3cVarU5 = q3cVar2.U4();
                                            ug5Var2.getClass();
                                        } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                        break;
                                    case 3:
                                        q3cVar2.S6(((gap) iapVar2).a);
                                        break;
                                    case 4:
                                        long j4 = ((gap) iapVar2).a;
                                        b6x b6xVar3 = q3cVar2.d;
                                        b6xVar3.getClass();
                                        e6x e6xVar3 = b6xVar3.c;
                                        do {
                                            value3 = e6xVar3.getValue();
                                            ((r3c) b6xVar3.U4()).getClass();
                                            ug5 ug5Var3 = q3cVar2.l;
                                            r3cVarU6 = q3cVar2.U4();
                                            ug5Var3.getClass();
                                        } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                        break;
                                    case 5:
                                        long j5 = ((gap) iapVar2).a;
                                        b6x b6xVar4 = q3cVar2.d;
                                        b6xVar4.getClass();
                                        e6x e6xVar4 = b6xVar4.c;
                                        do {
                                            value4 = e6xVar4.getValue();
                                            ((r3c) b6xVar4.U4()).getClass();
                                            ug5 ug5Var4 = q3cVar2.l;
                                            r3cVarU7 = q3cVar2.U4();
                                            ug5Var4.getClass();
                                        } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                        break;
                                    case 6:
                                        q3cVar2.S6(((hap) iapVar2).a);
                                        break;
                                    case 7:
                                        long j6 = ((hap) iapVar2).a;
                                        b6x b6xVar5 = q3cVar2.d;
                                        b6xVar5.getClass();
                                        e6x e6xVar5 = b6xVar5.c;
                                        do {
                                            value5 = e6xVar5.getValue();
                                            ((r3c) b6xVar5.U4()).getClass();
                                            ug5 ug5Var5 = q3cVar2.l;
                                            r3cVarU8 = q3cVar2.U4();
                                            ug5Var5.getClass();
                                        } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                        break;
                                    default:
                                        long j7 = ((hap) iapVar2).a;
                                        b6x b6xVar6 = q3cVar2.d;
                                        b6xVar6.getClass();
                                        e6x e6xVar6 = b6xVar6.c;
                                        do {
                                            value6 = e6xVar6.getValue();
                                            ((r3c) b6xVar6.U4()).getClass();
                                            ug5 ug5Var6 = q3cVar2.l;
                                            r3cVarU9 = q3cVar2.U4();
                                            ug5Var6.getClass();
                                        } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO6);
                    }
                    Function0 function4 = (Function0) objO6;
                    boolean z8 = (i9 == 32) | (i10 == 4 || ((i3 & 8) != 0 && wceVar.j(iapVar)));
                    Object objO7 = wceVar.o0();
                    if (z8 || objO7 == pk5Var) {
                        final byte b11 = 7;
                        objO7 = new Function0() { // from class: skb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                r3c r3cVarU4;
                                Object value2;
                                r3c r3cVarU5;
                                Object value3;
                                r3c r3cVarU6;
                                Object value4;
                                r3c r3cVarU7;
                                Object value5;
                                r3c r3cVarU8;
                                Object value6;
                                r3c r3cVarU9;
                                byte b12 = b11;
                                fap fapVar = fap.a;
                                iap iapVar2 = iapVar;
                                q3c q3cVar2 = q3cVar;
                                switch (b12) {
                                    case 0:
                                        q3cVar2.S6(((eap) iapVar2).a);
                                        break;
                                    case 1:
                                        long j2 = ((eap) iapVar2).a;
                                        b6x b6xVar = q3cVar2.d;
                                        b6xVar.getClass();
                                        e6x e6xVar = b6xVar.c;
                                        do {
                                            value = e6xVar.getValue();
                                            ((r3c) b6xVar.U4()).getClass();
                                            ug5 ug5Var = q3cVar2.l;
                                            r3cVarU4 = q3cVar2.U4();
                                            ug5Var.getClass();
                                        } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                        break;
                                    case 2:
                                        long j3 = ((eap) iapVar2).a;
                                        b6x b6xVar2 = q3cVar2.d;
                                        b6xVar2.getClass();
                                        e6x e6xVar2 = b6xVar2.c;
                                        do {
                                            value2 = e6xVar2.getValue();
                                            ((r3c) b6xVar2.U4()).getClass();
                                            ug5 ug5Var2 = q3cVar2.l;
                                            r3cVarU5 = q3cVar2.U4();
                                            ug5Var2.getClass();
                                        } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                        break;
                                    case 3:
                                        q3cVar2.S6(((gap) iapVar2).a);
                                        break;
                                    case 4:
                                        long j4 = ((gap) iapVar2).a;
                                        b6x b6xVar3 = q3cVar2.d;
                                        b6xVar3.getClass();
                                        e6x e6xVar3 = b6xVar3.c;
                                        do {
                                            value3 = e6xVar3.getValue();
                                            ((r3c) b6xVar3.U4()).getClass();
                                            ug5 ug5Var3 = q3cVar2.l;
                                            r3cVarU6 = q3cVar2.U4();
                                            ug5Var3.getClass();
                                        } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                        break;
                                    case 5:
                                        long j5 = ((gap) iapVar2).a;
                                        b6x b6xVar4 = q3cVar2.d;
                                        b6xVar4.getClass();
                                        e6x e6xVar4 = b6xVar4.c;
                                        do {
                                            value4 = e6xVar4.getValue();
                                            ((r3c) b6xVar4.U4()).getClass();
                                            ug5 ug5Var4 = q3cVar2.l;
                                            r3cVarU7 = q3cVar2.U4();
                                            ug5Var4.getClass();
                                        } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                        break;
                                    case 6:
                                        q3cVar2.S6(((hap) iapVar2).a);
                                        break;
                                    case 7:
                                        long j6 = ((hap) iapVar2).a;
                                        b6x b6xVar5 = q3cVar2.d;
                                        b6xVar5.getClass();
                                        e6x e6xVar5 = b6xVar5.c;
                                        do {
                                            value5 = e6xVar5.getValue();
                                            ((r3c) b6xVar5.U4()).getClass();
                                            ug5 ug5Var5 = q3cVar2.l;
                                            r3cVarU8 = q3cVar2.U4();
                                            ug5Var5.getClass();
                                        } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                        break;
                                    default:
                                        long j7 = ((hap) iapVar2).a;
                                        b6x b6xVar6 = q3cVar2.d;
                                        b6xVar6.getClass();
                                        e6x e6xVar6 = b6xVar6.c;
                                        do {
                                            value6 = e6xVar6.getValue();
                                            ((r3c) b6xVar6.U4()).getClass();
                                            ug5 ug5Var6 = q3cVar2.l;
                                            r3cVarU9 = q3cVar2.U4();
                                            ug5Var6.getClass();
                                        } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO7);
                    }
                    Function0 function5 = (Function0) objO7;
                    boolean z9 = (i9 == 32) | (i10 == 4 || ((i3 & 8) != 0 && wceVar.j(iapVar)));
                    Object objO8 = wceVar.o0();
                    if (z9 || objO8 == pk5Var) {
                        objO8 = new Function0() { // from class: skb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                r3c r3cVarU4;
                                Object value2;
                                r3c r3cVarU5;
                                Object value3;
                                r3c r3cVarU6;
                                Object value4;
                                r3c r3cVarU7;
                                Object value5;
                                r3c r3cVarU8;
                                Object value6;
                                r3c r3cVarU9;
                                byte b12 = b7;
                                fap fapVar = fap.a;
                                iap iapVar2 = iapVar;
                                q3c q3cVar2 = q3cVar;
                                switch (b12) {
                                    case 0:
                                        q3cVar2.S6(((eap) iapVar2).a);
                                        break;
                                    case 1:
                                        long j2 = ((eap) iapVar2).a;
                                        b6x b6xVar = q3cVar2.d;
                                        b6xVar.getClass();
                                        e6x e6xVar = b6xVar.c;
                                        do {
                                            value = e6xVar.getValue();
                                            ((r3c) b6xVar.U4()).getClass();
                                            ug5 ug5Var = q3cVar2.l;
                                            r3cVarU4 = q3cVar2.U4();
                                            ug5Var.getClass();
                                        } while (!e6xVar.k(value, ug5.v(r3cVarU4, fapVar)));
                                        break;
                                    case 2:
                                        long j3 = ((eap) iapVar2).a;
                                        b6x b6xVar2 = q3cVar2.d;
                                        b6xVar2.getClass();
                                        e6x e6xVar2 = b6xVar2.c;
                                        do {
                                            value2 = e6xVar2.getValue();
                                            ((r3c) b6xVar2.U4()).getClass();
                                            ug5 ug5Var2 = q3cVar2.l;
                                            r3cVarU5 = q3cVar2.U4();
                                            ug5Var2.getClass();
                                        } while (!e6xVar2.k(value2, ug5.v(r3cVarU5, fapVar)));
                                        break;
                                    case 3:
                                        q3cVar2.S6(((gap) iapVar2).a);
                                        break;
                                    case 4:
                                        long j4 = ((gap) iapVar2).a;
                                        b6x b6xVar3 = q3cVar2.d;
                                        b6xVar3.getClass();
                                        e6x e6xVar3 = b6xVar3.c;
                                        do {
                                            value3 = e6xVar3.getValue();
                                            ((r3c) b6xVar3.U4()).getClass();
                                            ug5 ug5Var3 = q3cVar2.l;
                                            r3cVarU6 = q3cVar2.U4();
                                            ug5Var3.getClass();
                                        } while (!e6xVar3.k(value3, ug5.v(r3cVarU6, fapVar)));
                                        break;
                                    case 5:
                                        long j5 = ((gap) iapVar2).a;
                                        b6x b6xVar4 = q3cVar2.d;
                                        b6xVar4.getClass();
                                        e6x e6xVar4 = b6xVar4.c;
                                        do {
                                            value4 = e6xVar4.getValue();
                                            ((r3c) b6xVar4.U4()).getClass();
                                            ug5 ug5Var4 = q3cVar2.l;
                                            r3cVarU7 = q3cVar2.U4();
                                            ug5Var4.getClass();
                                        } while (!e6xVar4.k(value4, ug5.v(r3cVarU7, fapVar)));
                                        break;
                                    case 6:
                                        q3cVar2.S6(((hap) iapVar2).a);
                                        break;
                                    case 7:
                                        long j6 = ((hap) iapVar2).a;
                                        b6x b6xVar5 = q3cVar2.d;
                                        b6xVar5.getClass();
                                        e6x e6xVar5 = b6xVar5.c;
                                        do {
                                            value5 = e6xVar5.getValue();
                                            ((r3c) b6xVar5.U4()).getClass();
                                            ug5 ug5Var5 = q3cVar2.l;
                                            r3cVarU8 = q3cVar2.U4();
                                            ug5Var5.getClass();
                                        } while (!e6xVar5.k(value5, ug5.v(r3cVarU8, fapVar)));
                                        break;
                                    default:
                                        long j7 = ((hap) iapVar2).a;
                                        b6x b6xVar6 = q3cVar2.d;
                                        b6xVar6.getClass();
                                        e6x e6xVar6 = b6xVar6.c;
                                        do {
                                            value6 = e6xVar6.getValue();
                                            ((r3c) b6xVar6.U4()).getClass();
                                            ug5 ug5Var6 = q3cVar2.l;
                                            r3cVarU9 = q3cVar2.U4();
                                            ug5Var6.getClass();
                                        } while (!e6xVar6.k(value6, ug5.v(r3cVarU9, fapVar)));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO8);
                    }
                    elvVar.G(function4, function5, (Function0) objO8, wceVar, 3072);
                    wceVar.w(false);
                }
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(iapVar, q3cVar, i2, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x035a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0361  */
    /* JADX WARN: Code duplicated, block: B:109:0x0375  */
    /* JADX WARN: Code duplicated, block: B:83:0x029e  */
    /* JADX WARN: Code duplicated, block: B:84:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x030a  */
    /* JADX WARN: Code duplicated, block: B:92:0x030f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0324  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void q(s6w s6wVar, Function1 function1, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        Function1 function2;
        mxt mxtVar;
        pk5 pk5Var;
        pk5 pk5Var2;
        wce wceVar2;
        boolean z2;
        pk5 pk5Var3;
        boolean z3;
        boolean z4;
        Object objO0;
        boolean zH;
        Object objO1;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(1448654365);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar3.h(s6wVar) : wceVar3.j(s6wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar3.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar3.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar3.j(function0) ? 2048 : 1024;
        }
        byte b3 = 1;
        if (wceVar3.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object[] objArr = new Object[0];
            Object objO2 = wceVar3.o0();
            pk5 pk5Var4 = qk5.a;
            if (objO2 == pk5Var4) {
                objO2 = new ga9((byte) 11);
                wceVar3.R0(objO2);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO2, wceVar3, 48);
            Object[] objArr2 = new Object[0];
            Object objO3 = wceVar3.o0();
            if (objO3 == pk5Var4) {
                objO3 = new ga9((byte) 12);
                wceVar3.R0(objO3);
            }
            uhl uhlVar2 = (uhl) al6.M0(objArr2, (Function0) objO3, wceVar3, 48);
            Object objO4 = wceVar3.o0();
            if (objO4 == pk5Var4) {
                objO4 = new vmd();
                wceVar3.R0(objO4);
            }
            vmd vmdVar = (vmd) objO4;
            boolean zF = wceVar3.f(s6wVar.g().a.ordinal());
            Object objO5 = wceVar3.o0();
            if (zF || objO5 == pk5Var4) {
                objO5 = pqw.b(new fc4(s6wVar, b2));
                wceVar3.R0(objO5);
            }
            w5x w5xVar = (w5x) objO5;
            Object[] objArr3 = ((String) uhlVar.getValue()).length() > 80;
            Boolean bool = (Boolean) w5xVar.getValue();
            bool.booleanValue();
            boolean zH2 = wceVar3.h(w5xVar);
            Object objO6 = wceVar3.o0();
            Continuation continuation = null;
            if (zH2 || objO6 == pk5Var4) {
                objO6 = new mf9(vmdVar, w5xVar, continuation, b3);
                wceVar3.R0(objO6);
            }
            isg.k(wceVar3, bool, (Function2) objO6);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar3, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar3, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar3, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var4);
            float f2 = y29.E;
            int i4 = i3;
            e78.d(wceVar3, phw.n(l7lVar, f2));
            float f3 = y29.C;
            float f4 = y29.G;
            o7l o7lVarE = phw.e(ut3.G0(l7lVar, f4, f3), 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar3, 54);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, o7lVarE);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, iduVarA, wa1Var);
            h7z.f(wceVar3, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.download_area_name_your_area), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar3, 24576, 0, 1006);
            vlf vlfVar2 = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar2.r(bx8.D, "Close", "Close Download Area Name Sheet", null, false, a8g.SMALL, null, null, function0, wceVar3, ((i4 << 15) & 234881024) | 197040, 216);
            wceVar3.w(true);
            e78.d(wceVar3, phw.n(l7lVar, f2));
            vlf vlfVar3 = vlf.v;
            o7l o7lVarH = p45.H(ut3.H0(l7lVar, f4, 0.0f, 2), vmdVar);
            String str = (String) uhlVar.getValue();
            if (objArr3 == true) {
                mxtVar = new mxt(new bpy(R.string.download_area_max_characters), (cpy) null, 6);
            } else {
                mxtVar = null;
            }
            boolean zH3 = wceVar3.h(uhlVar);
            Object objO7 = wceVar3.o0();
            if (zH3) {
                pk5Var = pk5Var4;
            } else {
                pk5Var = pk5Var4;
                if (objO7 == pk5Var) {
                }
                pk5Var2 = pk5Var;
                vlfVar3.M(o7lVarH, str, null, mxtVar, null, null, false, null, null, null, null, (Function1) objO7, null, null, wceVar3, 0, 0, 14324);
                wceVar2 = wceVar3;
                if (objArr3 == true) {
                    z2 = false;
                    wceVar2.F0(1588635);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1246209);
                    o7l o7lVarH0 = ut3.H0(l7lVar, f4, 0.0f, 2);
                    cpy bpyVar = new bpy(R.string.download_area_required);
                    yiy yiyVar = uiy.Size100;
                    mx8 mx8Var2 = zfx.a;
                    vlfVar.t(bpyVar, yiyVar, o7lVarH0, false, null, null, null, o29.d, null, null, 0, 0, null, 0, wceVar2, 48, 0, 32504);
                    wceVar2 = wceVar2;
                    z2 = false;
                    wceVar2.w(false);
                }
                e78.d(wceVar2, phw.n(l7lVar, f2));
                if (z) {
                    wceVar2.F0(1736691);
                    o7l o7lVarH1 = ut3.H0(l7lVar, f4, 0.0f, 2);
                    boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
                    zH = wceVar2.h(uhlVar2);
                    objO1 = wceVar2.o0();
                    if (zH) {
                        pk5Var3 = pk5Var2;
                    } else {
                        pk5Var3 = pk5Var2;
                        if (objO1 == pk5Var3) {
                        }
                        c5q.m(zBooleanValue, (Function1) objO1, o7lVarH1, wceVar2, z2 ? 1 : 0);
                        wceVar2.w(z2);
                    }
                    objO1 = new vf(uhlVar2, (byte) 22);
                    wceVar2.R0(objO1);
                    c5q.m(zBooleanValue, (Function1) objO1, o7lVarH1, wceVar2, z2 ? 1 : 0);
                    wceVar2.w(z2);
                } else {
                    pk5Var3 = pk5Var2;
                    wceVar2.F0(2000315);
                    wceVar2.w(z2);
                }
                e78.d(wceVar2, phw.n(l7lVar, f2));
                jy9 jy9Var = jy9.r;
                o7l o7lVarH2 = ut3.H0(phw.e(l7lVar, 1.0f), f4, 0.0f, 2);
                bpy bpyVar2 = new bpy(R.string.download_area_download);
                if (((String) uhlVar.getValue()).length() > 0 || objArr3 == true) {
                    z3 = z2 ? 1 : 0;
                } else {
                    z3 = true;
                }
                if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                    z2 = true;
                }
                z4 = (wceVar2.h(uhlVar) ? 1 : 0) | z2;
                objO0 = wceVar2.o0();
                if (z4 == 0 || objO0 == pk5Var3) {
                    function2 = function1;
                    objO0 = new bq5(function2, uhlVar, (byte) 1);
                    wceVar2.R0(objO0);
                } else {
                    function2 = function1;
                }
                wce wceVar4 = wceVar2;
                jy9Var.t(bpyVar2, null, (Function0) objO0, o7lVarH2, null, z3, false, null, null, 0, 0, wceVar4, 48, 0, 4048);
                wceVar = wceVar4;
                wceVar.w(true);
            }
            objO7 = new vf(uhlVar, (byte) 21);
            wceVar3.R0(objO7);
            pk5Var2 = pk5Var;
            vlfVar3.M(o7lVarH, str, null, mxtVar, null, null, false, null, null, null, null, (Function1) objO7, null, null, wceVar3, 0, 0, 14324);
            wceVar2 = wceVar3;
            if (objArr3 == true) {
                wceVar2.F0(1246209);
                o7l o7lVarH3 = ut3.H0(l7lVar, f4, 0.0f, 2);
                cpy bpyVar3 = new bpy(R.string.download_area_required);
                yiy yiyVar2 = uiy.Size100;
                mx8 mx8Var3 = zfx.a;
                vlfVar.t(bpyVar3, yiyVar2, o7lVarH3, false, null, null, null, o29.d, null, null, 0, 0, null, 0, wceVar2, 48, 0, 32504);
                wceVar2 = wceVar2;
                z2 = false;
                wceVar2.w(false);
            } else {
                z2 = false;
                wceVar2.F0(1588635);
                wceVar2.w(false);
            }
            e78.d(wceVar2, phw.n(l7lVar, f2));
            if (z) {
                wceVar2.F0(1736691);
                o7l o7lVarH4 = ut3.H0(l7lVar, f4, 0.0f, 2);
                boolean zBooleanValue2 = ((Boolean) uhlVar2.getValue()).booleanValue();
                zH = wceVar2.h(uhlVar2);
                objO1 = wceVar2.o0();
                if (zH) {
                    pk5Var3 = pk5Var2;
                    if (objO1 == pk5Var3) {
                    }
                    c5q.m(zBooleanValue2, (Function1) objO1, o7lVarH4, wceVar2, z2 ? 1 : 0);
                    wceVar2.w(z2);
                } else {
                    pk5Var3 = pk5Var2;
                }
                objO1 = new vf(uhlVar2, (byte) 22);
                wceVar2.R0(objO1);
                c5q.m(zBooleanValue2, (Function1) objO1, o7lVarH4, wceVar2, z2 ? 1 : 0);
                wceVar2.w(z2);
            } else {
                pk5Var3 = pk5Var2;
                wceVar2.F0(2000315);
                wceVar2.w(z2);
            }
            e78.d(wceVar2, phw.n(l7lVar, f2));
            jy9 jy9Var2 = jy9.r;
            o7l o7lVarH5 = ut3.H0(phw.e(l7lVar, 1.0f), f4, 0.0f, 2);
            bpy bpyVar4 = new bpy(R.string.download_area_download);
            if (((String) uhlVar.getValue()).length() > 0) {
                z3 = z2 ? 1 : 0;
            } else {
                z3 = z2 ? 1 : 0;
            }
            if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                z2 = true;
            }
            z4 = (wceVar2.h(uhlVar) ? 1 : 0) | z2;
            objO0 = wceVar2.o0();
            if (z4 == 0) {
                function2 = function1;
                objO0 = new bq5(function2, uhlVar, (byte) 1);
                wceVar2.R0(objO0);
            } else {
                function2 = function1;
                objO0 = new bq5(function2, uhlVar, (byte) 1);
                wceVar2.R0(objO0);
            }
            wce wceVar5 = wceVar2;
            jy9Var2.t(bpyVar4, null, (Function0) objO0, o7lVarH5, null, z3, false, null, null, 0, 0, wceVar5, 48, 0, 4048);
            wceVar = wceVar5;
            wceVar.w(true);
        } else {
            wceVar = wceVar3;
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) s6wVar, (Object) function2, z, (Object) function0, i2, (byte) 4);
        }
    }

    public static final void r(bxy bxyVar, Function0 function0, o7l o7lVar, boolean z, lgl lglVar, ss4 ss4Var, rk5 rk5Var, int i2) {
        int i3;
        boolean z2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2031255194);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.f(bxyVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            z2 = z;
            i3 |= wceVar2.i(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(lglVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.h(ss4Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            o7l o7lVar2 = l7l.b;
            o7l o7lVarT = function0 != null ? mwr.T(bxyVar, lglVar, kut.a(4, 0L, false), z2, new put(1), function0) : o7lVar2;
            if (function0 != null) {
                bx9 bx9Var = lvg.a;
                o7lVar2 = q4l.c;
            }
            wceVar = wceVar2;
            e(z, bxyVar, ut3.F0(o7lVar.d(o7lVar2).d(o7lVarT), 2.0f), ss4Var, wceVar, ((i4 >> 9) & 14) | ((i4 << 3) & SyslogConstants.LOG_ALERT) | ((i4 >> 6) & 7168));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(bxyVar, function0, o7lVar, z, lglVar, ss4Var, i2);
        }
    }

    public static final List s(ceh cehVar) {
        cehVar.getClass();
        return zlv.r(zlv.l(vlv.e(cehVar, f6.m), f6.n));
    }

    public static final boolean u(zis zisVar, float f2, float f3) {
        float f4 = zisVar.a;
        if (f2 > zisVar.c || f4 > f2) {
            return false;
        }
        return f3 <= zisVar.d && zisVar.b <= f3;
    }

    public static final String w(LocationManager locationManager, pbj pbjVar) {
        Criteria criteria;
        String bestProvider = "gps";
        if (locationManager.isProviderEnabled("gps")) {
            y.a("GpsBatchingLocationVendor", "GPS provider available, switching to GPS provider");
        } else {
            pbj.Companion.getClass();
            if (obj.a(pbjVar)) {
                criteria = new Criteria();
                criteria.setHorizontalAccuracy(3);
                criteria.setVerticalAccuracy(3);
                criteria.setPowerRequirement(3);
            } else {
                criteria = new Criteria();
                criteria.setHorizontalAccuracy(1);
                criteria.setVerticalAccuracy(1);
                criteria.setPowerRequirement(1);
            }
            bestProvider = locationManager.getBestProvider(criteria, true);
        }
        if (mbj.h0(bestProvider)) {
            return bestProvider;
        }
        return null;
    }

    public static juf x(ComponentActivity componentActivity, il20 il20Var) {
        lx7 lx7Var = (lx7) ((os8) ml6.D(os8.class, componentActivity));
        pn8 pn8VarC = lx7Var.c();
        i550 i550Var = new i550((Object) lx7Var.c, (Object) lx7Var.d, (byte) 21);
        il20Var.getClass();
        return new juf(pn8VarC, il20Var, i550Var);
    }

    public static final int y(tel telVar, long j2, zj20 zj20Var) {
        float fH = zj20Var != null ? zj20Var.h() : 0.0f;
        int i2 = (int) (4294967295L & j2);
        int iE = telVar.e(Float.intBitsToFloat(i2));
        if (Float.intBitsToFloat(i2) < telVar.f(iE) - fH || Float.intBitsToFloat(i2) > telVar.b(iE) + fH) {
            return -1;
        }
        int i3 = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i3) < (-fH) || Float.intBitsToFloat(i3) > telVar.d + fH) {
            return -1;
        }
        return iE;
    }

    public static final int z(x5i x5iVar, long j2, zj20 zj20Var) {
        long jX;
        int iY;
        fny fnyVarH = x5iVar.h();
        if (fnyVarH != null) {
            tel telVar = fnyVarH.a.b;
            guh guhVarG = x5iVar.g();
            if (guhVarG != null && (iY = y(telVar, (jX = guhVarG.x(j2)), zj20Var)) != -1) {
                return telVar.g(z1o.b(jX, 1, (telVar.b(iY) + telVar.f(iY)) / 2.0f));
            }
        }
        return -1;
    }

    public void D(ofu ofuVar, Iterable iterable) {
        ofuVar.getClass();
        if (iterable == null) {
            return;
        }
        ufu ufuVarI1 = ofuVar.i1(v());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    t(ufuVarI1, obj);
                    ufuVarI1.g1();
                    ufuVarI1.reset();
                }
            }
            Unit unit = Unit.a;
            sm30.p(ufuVarI1, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public void E(ofu ofuVar, Object obj) {
        ofuVar.getClass();
        if (obj == null) {
            return;
        }
        ufu ufuVarI1 = ofuVar.i1(v());
        try {
            t(ufuVarI1, obj);
            ufuVarI1.g1();
            sm30.p(ufuVarI1, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public void F(ofu ofuVar, Object[] objArr) {
        ufu ufuVarI1 = ofuVar.i1(v());
        int i2 = 0;
        while (i2 < objArr.length) {
            try {
                int i3 = i2 + 1;
                try {
                    Object obj = objArr[i2];
                    if (obj != null) {
                        t(ufuVarI1, obj);
                        ufuVarI1.g1();
                        ufuVarI1.reset();
                    }
                    i2 = i3;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new NoSuchElementException(e2.getMessage());
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    sm30.p(ufuVarI1, th);
                    throw th2;
                }
            }
        }
        Unit unit = Unit.a;
        sm30.p(ufuVarI1, null);
    }

    public long G(ofu ofuVar, Object obj) {
        ofuVar.getClass();
        if (obj == null) {
            return -1L;
        }
        ufu ufuVarI1 = ofuVar.i1(v());
        try {
            t(ufuVarI1, obj);
            ufuVarI1.g1();
            sm30.p(ufuVarI1, null);
            return swi.w(ofuVar);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public List H(ofu ofuVar, ArrayList arrayList) {
        vei veiVarB = a.b();
        ufu ufuVarI1 = ofuVar.i1(v());
        try {
            for (Object obj : arrayList) {
                if (obj != null) {
                    t(ufuVarI1, obj);
                    ufuVarI1.g1();
                    ufuVarI1.reset();
                    veiVarB.add(Long.valueOf(swi.w(ofuVar)));
                } else {
                    veiVarB.add(-1L);
                }
            }
            Unit unit = Unit.a;
            sm30.p(ufuVarI1, null);
            return a.a(veiVarB);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public List I(ofu ofuVar, Object[] objArr) {
        ofuVar.getClass();
        if (objArr == null) {
            return y9a.b;
        }
        vei veiVarB = a.b();
        ufu ufuVarI1 = ofuVar.i1(v());
        try {
            for (Object obj : objArr) {
                if (obj != null) {
                    t(ufuVarI1, obj);
                    ufuVarI1.g1();
                    ufuVarI1.reset();
                    veiVarB.add(Long.valueOf(swi.w(ofuVar)));
                } else {
                    veiVarB.add(-1L);
                }
            }
            Unit unit = Unit.a;
            sm30.p(ufuVarI1, null);
            return a.a(veiVarB);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public void t(ufu ufuVar, Object obj) {
        r020 r020Var = (r020) obj;
        ufuVar.getClass();
        r020Var.getClass();
        ufuVar.p(1, r020Var.getId());
        Long remoteId = r020Var.getRemoteId();
        if (remoteId == null) {
            ufuVar.t(2);
        } else {
            ufuVar.p(2, remoteId.longValue());
        }
        ufuVar.p(3, r020Var.getListLocalId());
        c120.a aVar = c120.Companion;
        ufuVar.I(4, aVar.fromListItemType(r020Var.getType()));
        Long itemRemoteId = r020Var.getItemRemoteId();
        if (itemRemoteId == null) {
            ufuVar.t(5);
        } else {
            ufuVar.p(5, itemRemoteId.longValue());
        }
        Long itemLocalId = r020Var.getItemLocalId();
        if (itemLocalId == null) {
            ufuVar.t(6);
        } else {
            ufuVar.p(6, itemLocalId.longValue());
        }
        ufuVar.p(7, r020Var.getSortOrder());
        ufuVar.p(8, r020Var.getMarkedForSync() ? 1L : 0L);
        ufuVar.p(9, r020Var.getMarkedForDeletion() ? 1L : 0L);
        String strInstantToIsoDateTimeString = aVar.instantToIsoDateTimeString(r020Var.getCreatedAt());
        if (strInstantToIsoDateTimeString == null) {
            ufuVar.t(10);
        } else {
            ufuVar.I(10, strInstantToIsoDateTimeString);
        }
        String strInstantToIsoDateTimeString2 = aVar.instantToIsoDateTimeString(r020Var.getUpdatedAt());
        if (strInstantToIsoDateTimeString2 == null) {
            ufuVar.t(11);
        } else {
            ufuVar.I(11, strInstantToIsoDateTimeString2);
        }
    }

    public String v() {
        return "INSERT OR ABORT INTO `SearchHistoryItem` (`id`,`name`,`subtext`,`type`,`algoliaId`,`created_at`,`subType`,`filterAttribute`,`guideSearchInfo`,`relatedGuides`,`areaType`,`stateName`,`countryName`,`reviewItem`,`sponsoredListInfo`,`exploreCollectionInfo`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }
}
