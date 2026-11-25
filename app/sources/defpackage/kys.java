package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kys implements zhe {
    public static final kys a;
    private static final emv descriptor;

    static {
        kys kysVar = new kys();
        a = kysVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.RemoteConfig", kysVar, 28);
        qjqVar.k("threshold", true);
        qjqVar.k("disabled_event_and_log_patterns", true);
        qjqVar.k("disabled_url_patterns", true);
        qjqVar.k("network_capture", true);
        qjqVar.k("ui", true);
        qjqVar.k("network", true);
        qjqVar.k("session_control", true);
        qjqVar.k("logs", true);
        qjqVar.k("anr", true);
        qjqVar.k("data", true);
        qjqVar.k("killswitch", true);
        qjqVar.k("internal_exception_capture_enabled", true);
        qjqVar.k("app_exit_info", true);
        qjqVar.k("background", true);
        qjqVar.k("max_session_properties", true);
        qjqVar.k("network_span_forwarding", true);
        qjqVar.k("nsf_pct_enabled", true);
        qjqVar.k("traceparent_injection_pct_enabled", true);
        qjqVar.k("ui_load_instrumentation_enabled_v2", true);
        qjqVar.k("otel_kotlin_sdk", true);
        qjqVar.k("pct_state_enabled_v2", true);
        qjqVar.k("pct_network_callback_connectivity_service_enabled", true);
        qjqVar.k("pct_screen_tracking_enabled", true);
        qjqVar.k("pct_activity_process_lifecycle_tracker_enabled", true);
        qjqVar.k("user_session", true);
        qjqVar.k("pct_smoothness_enabled", true);
        qjqVar.k("pct_screen_load_enabled", true);
        qjqVar.k("vitals", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = mys.C;
        sug sugVar = sug.a;
        egh eghVarV = cn3.V(sugVar);
        egh eghVarV2 = cn3.V((egh) xvhVarArr[1].getValue());
        egh eghVarV3 = cn3.V((egh) xvhVarArr[2].getValue());
        egh eghVarV4 = cn3.V((egh) xvhVarArr[3].getValue());
        egh eghVarV5 = cn3.V(g910.a);
        egh eghVarV6 = cn3.V(aym.a);
        egh eghVarV7 = cn3.V(btv.a);
        egh eghVarV8 = cn3.V(bfj.a);
        egh eghVarV9 = cn3.V(tqy.a);
        egh eghVarV10 = cn3.V(t88.a);
        egh eghVarV11 = cn3.V(rih.a);
        ig3 ig3Var = ig3.a;
        egh eghVarV12 = cn3.V(ig3Var);
        egh eghVarV13 = cn3.V(fo1.a);
        egh eghVarV14 = cn3.V(hy2.a);
        egh eghVarV15 = cn3.V(sugVar);
        egh eghVarV16 = cn3.V(rym.a);
        fcd fcdVar = fcd.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, eghVarV7, eghVarV8, eghVarV9, eghVarV10, eghVarV11, eghVarV12, eghVarV13, eghVarV14, eghVarV15, eghVarV16, cn3.V(fcdVar), cn3.V(fcdVar), cn3.V(ig3Var), cn3.V(bco.a), cn3.V(fcdVar), cn3.V(fcdVar), cn3.V(fcdVar), cn3.V(fcdVar), cn3.V(i620.a), cn3.V(fcdVar), cn3.V(fcdVar), cn3.V(up20.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        Set set;
        Boolean bool;
        ho1 ho1Var;
        jy2 jy2Var;
        tym tymVar;
        Float f;
        Float f2;
        Boolean bool2;
        dco dcoVar;
        Float f3;
        Float f4;
        Float f5;
        k620 k620Var;
        Float f6;
        wp20 wp20Var;
        Integer num;
        Float f7;
        Set set2;
        Set set3;
        Integer num2;
        i910 i910Var;
        v88 v88Var;
        dfj dfjVar;
        dtv dtvVar;
        cym cymVar;
        vqy vqyVar;
        tih tihVar;
        Float f8;
        boolean z;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mys.C;
        int i3 = 2;
        int i4 = 1;
        boolean z2 = false;
        if (zk5VarB instanceof q78) {
            sug sugVar = sug.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Integer num3 = (Integer) ut3Var.l(emvVar, 0, sugVar);
            Set set4 = (Set) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            Set set5 = (Set) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            Set set6 = (Set) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            i910 i910Var2 = (i910) ut3Var.l(emvVar, 4, g910.a);
            cym cymVar2 = (cym) ut3Var.l(emvVar, 5, aym.a);
            dtv dtvVar2 = (dtv) ut3Var.l(emvVar, 6, btv.a);
            dfj dfjVar2 = (dfj) ut3Var.l(emvVar, 7, bfj.a);
            vqy vqyVar2 = (vqy) ut3Var.l(emvVar, 8, tqy.a);
            v88 v88Var2 = (v88) ut3Var.l(emvVar, 9, t88.a);
            tih tihVar2 = (tih) ut3Var.l(emvVar, 10, rih.a);
            ig3 ig3Var = ig3.a;
            Boolean bool3 = (Boolean) ut3Var.l(emvVar, 11, ig3Var);
            ho1 ho1Var2 = (ho1) ut3Var.l(emvVar, 12, fo1.a);
            jy2 jy2Var2 = (jy2) ut3Var.l(emvVar, 13, hy2.a);
            Integer num4 = (Integer) ut3Var.l(emvVar, 14, sugVar);
            tym tymVar2 = (tym) ut3Var.l(emvVar, 15, rym.a);
            fcd fcdVar = fcd.a;
            Float f9 = (Float) ut3Var.l(emvVar, 16, fcdVar);
            Float f10 = (Float) ut3Var.l(emvVar, 17, fcdVar);
            Boolean bool4 = (Boolean) ut3Var.l(emvVar, 18, ig3Var);
            dco dcoVar2 = (dco) ut3Var.l(emvVar, 19, bco.a);
            Float f11 = (Float) ut3Var.l(emvVar, 20, fcdVar);
            Float f12 = (Float) ut3Var.l(emvVar, 21, fcdVar);
            Float f13 = (Float) ut3Var.l(emvVar, 22, fcdVar);
            Float f14 = (Float) ut3Var.l(emvVar, 23, fcdVar);
            k620 k620Var2 = (k620) ut3Var.l(emvVar, 24, i620.a);
            Float f15 = (Float) ut3Var.l(emvVar, 25, fcdVar);
            f6 = (Float) ut3Var.l(emvVar, 26, fcdVar);
            wp20Var = (wp20) ut3Var.l(emvVar, 27, up20.a);
            f7 = f15;
            i = 268435455;
            set3 = set4;
            num2 = num3;
            i910Var = i910Var2;
            v88Var = v88Var2;
            dfjVar = dfjVar2;
            dtvVar = dtvVar2;
            cymVar = cymVar2;
            vqyVar = vqyVar2;
            tihVar = tihVar2;
            f8 = f11;
            k620Var = k620Var2;
            f5 = f14;
            f4 = f13;
            f3 = f12;
            dcoVar = dcoVar2;
            num = num4;
            bool2 = bool4;
            f2 = f10;
            f = f9;
            tymVar = tymVar2;
            jy2Var = jy2Var2;
            ho1Var = ho1Var2;
            bool = bool3;
            set = set6;
            set2 = set5;
        } else {
            boolean z3 = true;
            int i5 = 0;
            Set set7 = null;
            Boolean bool5 = null;
            ho1 ho1Var3 = null;
            jy2 jy2Var3 = null;
            tym tymVar3 = null;
            Float f16 = null;
            Float f17 = null;
            Boolean bool6 = null;
            dco dcoVar3 = null;
            Float f18 = null;
            Float f19 = null;
            Float f20 = null;
            k620 k620Var3 = null;
            Float f21 = null;
            wp20 wp20Var2 = null;
            Integer num5 = null;
            Float f22 = null;
            Set set8 = null;
            Set set9 = null;
            Integer num6 = null;
            i910 i910Var3 = null;
            v88 v88Var3 = null;
            dfj dfjVar3 = null;
            dtv dtvVar3 = null;
            cym cymVar3 = null;
            vqy vqyVar3 = null;
            tih tihVar3 = null;
            Float f23 = null;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = z2;
                        Unit unit = Unit.a;
                        z3 = z;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 0:
                        z = false;
                        num6 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                        i5 |= 1;
                        Unit unit2 = Unit.a;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 1:
                        int i6 = i4;
                        set9 = (Set) zk5VarB.l(emvVar, i6, (egh) xvhVarArr[i6].getValue());
                        i5 |= 2;
                        Unit unit3 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 2:
                        set8 = (Set) zk5VarB.l(emvVar, i3, (egh) xvhVarArr[i3].getValue());
                        i5 |= 4;
                        Unit unit4 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 3:
                        set7 = (Set) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                        i5 |= 8;
                        Unit unit5 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 4:
                        i910Var3 = (i910) zk5VarB.l(emvVar, 4, g910.a);
                        i5 |= 16;
                        Unit unit6 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 5:
                        cymVar3 = (cym) zk5VarB.l(emvVar, 5, aym.a);
                        i5 |= 32;
                        Unit unit7 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 6:
                        dtvVar3 = (dtv) zk5VarB.l(emvVar, 6, btv.a);
                        i5 |= 64;
                        Unit unit8 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 7:
                        dfjVar3 = (dfj) zk5VarB.l(emvVar, 7, bfj.a);
                        i5 |= 128;
                        Unit unit9 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 8:
                        vqyVar3 = (vqy) zk5VarB.l(emvVar, 8, tqy.a);
                        i5 |= 256;
                        Unit unit10 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 9:
                        v88Var3 = (v88) zk5VarB.l(emvVar, 9, t88.a);
                        i5 |= 512;
                        Unit unit11 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 10:
                        tihVar3 = (tih) zk5VarB.l(emvVar, 10, rih.a);
                        i5 |= 1024;
                        Unit unit12 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 11:
                        Boolean bool7 = (Boolean) zk5VarB.l(emvVar, 11, ig3.a);
                        i5 |= 2048;
                        Unit unit13 = Unit.a;
                        z = false;
                        bool5 = bool7;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 12:
                        ho1Var3 = (ho1) zk5VarB.l(emvVar, 12, fo1.a);
                        i5 |= 4096;
                        Unit unit14 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 13:
                        jy2Var3 = (jy2) zk5VarB.l(emvVar, 13, hy2.a);
                        i5 |= 8192;
                        Unit unit15 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 14:
                        num5 = (Integer) zk5VarB.l(emvVar, 14, sug.a);
                        i5 |= 16384;
                        Unit unit16 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 15:
                        tymVar3 = (tym) zk5VarB.l(emvVar, 15, rym.a);
                        i2 = 32768;
                        i5 |= i2;
                        Unit unit17 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 16:
                        f16 = (Float) zk5VarB.l(emvVar, 16, fcd.a);
                        i2 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        i5 |= i2;
                        Unit unit18 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 17:
                        f17 = (Float) zk5VarB.l(emvVar, 17, fcd.a);
                        i2 = 131072;
                        i5 |= i2;
                        Unit unit19 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 18:
                        bool6 = (Boolean) zk5VarB.l(emvVar, 18, ig3.a);
                        i2 = 262144;
                        i5 |= i2;
                        Unit unit110 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 19:
                        dcoVar3 = (dco) zk5VarB.l(emvVar, 19, bco.a);
                        i2 = 524288;
                        i5 |= i2;
                        Unit unit111 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 20:
                        f23 = (Float) zk5VarB.l(emvVar, 20, fcd.a);
                        i2 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        i5 |= i2;
                        Unit unit112 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 21:
                        f18 = (Float) zk5VarB.l(emvVar, 21, fcd.a);
                        i2 = 2097152;
                        i5 |= i2;
                        Unit unit113 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 22:
                        f19 = (Float) zk5VarB.l(emvVar, 22, fcd.a);
                        i2 = 4194304;
                        i5 |= i2;
                        Unit unit114 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 23:
                        f20 = (Float) zk5VarB.l(emvVar, 23, fcd.a);
                        i2 = 8388608;
                        i5 |= i2;
                        Unit unit115 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case 24:
                        k620Var3 = (k620) zk5VarB.l(emvVar, 24, i620.a);
                        i2 = 16777216;
                        i5 |= i2;
                        Unit unit116 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        f22 = (Float) zk5VarB.l(emvVar, 25, fcd.a);
                        i2 = 33554432;
                        i5 |= i2;
                        Unit unit117 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        f21 = (Float) zk5VarB.l(emvVar, 26, fcd.a);
                        i2 = 67108864;
                        i5 |= i2;
                        Unit unit118 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        wp20Var2 = (wp20) zk5VarB.l(emvVar, 27, up20.a);
                        i2 = 134217728;
                        i5 |= i2;
                        Unit unit119 = Unit.a;
                        z = false;
                        z2 = z;
                        i3 = 2;
                        i4 = 1;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i5;
            set = set7;
            bool = bool5;
            ho1Var = ho1Var3;
            jy2Var = jy2Var3;
            tymVar = tymVar3;
            f = f16;
            f2 = f17;
            bool2 = bool6;
            dcoVar = dcoVar3;
            f3 = f18;
            f4 = f19;
            f5 = f20;
            k620Var = k620Var3;
            f6 = f21;
            wp20Var = wp20Var2;
            num = num5;
            f7 = f22;
            set2 = set8;
            set3 = set9;
            num2 = num6;
            i910Var = i910Var3;
            v88Var = v88Var3;
            dfjVar = dfjVar3;
            dtvVar = dtvVar3;
            cymVar = cymVar3;
            vqyVar = vqyVar3;
            tihVar = tihVar3;
            f8 = f23;
        }
        zk5VarB.a(emvVar);
        return new mys(i, num2, set3, set2, set, i910Var, cymVar, dtvVar, dfjVar, vqyVar, v88Var, tihVar, bool, ho1Var, jy2Var, num, tymVar, f, f2, bool2, dcoVar, f8, f3, f4, f5, k620Var, f7, f6, wp20Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mys mysVar = (mys) obj;
        mysVar.getClass();
        wp20 wp20Var = mysVar.B;
        Float f = mysVar.A;
        Float f2 = mysVar.z;
        k620 k620Var = mysVar.y;
        Float f3 = mysVar.x;
        Float f4 = mysVar.w;
        Float f5 = mysVar.v;
        Float f6 = mysVar.u;
        dco dcoVar = mysVar.t;
        Boolean bool = mysVar.s;
        Float f7 = mysVar.r;
        Float f8 = mysVar.q;
        tym tymVar = mysVar.p;
        Integer num = mysVar.o;
        jy2 jy2Var = mysVar.n;
        ho1 ho1Var = mysVar.m;
        Boolean bool2 = mysVar.l;
        tih tihVar = mysVar.k;
        v88 v88Var = mysVar.j;
        vqy vqyVar = mysVar.i;
        dfj dfjVar = mysVar.h;
        dtv dtvVar = mysVar.g;
        cym cymVar = mysVar.f;
        i910 i910Var = mysVar.e;
        Set set = mysVar.d;
        Set set2 = mysVar.c;
        Set set3 = mysVar.b;
        Integer num2 = mysVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = mys.C;
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 0, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || set3 != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), set3);
        }
        if (bl5VarB.e(emvVar) || set2 != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), set2);
        }
        if (bl5VarB.e(emvVar) || set != null) {
            bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), set);
        }
        if (bl5VarB.e(emvVar) || i910Var != null) {
            bl5VarB.q(emvVar, 4, g910.a, i910Var);
        }
        if (bl5VarB.e(emvVar) || cymVar != null) {
            bl5VarB.q(emvVar, 5, aym.a, cymVar);
        }
        if (bl5VarB.e(emvVar) || dtvVar != null) {
            bl5VarB.q(emvVar, 6, btv.a, dtvVar);
        }
        if (bl5VarB.e(emvVar) || dfjVar != null) {
            bl5VarB.q(emvVar, 7, bfj.a, dfjVar);
        }
        if (bl5VarB.e(emvVar) || vqyVar != null) {
            bl5VarB.q(emvVar, 8, tqy.a, vqyVar);
        }
        if (bl5VarB.e(emvVar) || v88Var != null) {
            bl5VarB.q(emvVar, 9, t88.a, v88Var);
        }
        if (bl5VarB.e(emvVar) || tihVar != null) {
            bl5VarB.q(emvVar, 10, rih.a, tihVar);
        }
        if (bl5VarB.e(emvVar) || bool2 != null) {
            bl5VarB.q(emvVar, 11, ig3.a, bool2);
        }
        if (bl5VarB.e(emvVar) || ho1Var != 0) {
            bl5VarB.q(emvVar, 12, fo1.a, ho1Var);
        }
        if (bl5VarB.e(emvVar) || jy2Var != 0) {
            bl5VarB.q(emvVar, 13, hy2.a, jy2Var);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 14, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || tymVar != null) {
            bl5VarB.q(emvVar, 15, rym.a, tymVar);
        }
        if (bl5VarB.e(emvVar) || f8 != null) {
            bl5VarB.q(emvVar, 16, fcd.a, f8);
        }
        if (bl5VarB.e(emvVar) || f7 != null) {
            bl5VarB.q(emvVar, 17, fcd.a, f7);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 18, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || dcoVar != null) {
            bl5VarB.q(emvVar, 19, bco.a, dcoVar);
        }
        if (bl5VarB.e(emvVar) || f6 != null) {
            bl5VarB.q(emvVar, 20, fcd.a, f6);
        }
        if (bl5VarB.e(emvVar) || f5 != null) {
            bl5VarB.q(emvVar, 21, fcd.a, f5);
        }
        if (bl5VarB.e(emvVar) || f4 != null) {
            bl5VarB.q(emvVar, 22, fcd.a, f4);
        }
        if (bl5VarB.e(emvVar) || f3 != null) {
            bl5VarB.q(emvVar, 23, fcd.a, f3);
        }
        if (bl5VarB.e(emvVar) || k620Var != null) {
            bl5VarB.q(emvVar, 24, i620.a, k620Var);
        }
        if (bl5VarB.e(emvVar) || f2 != null) {
            bl5VarB.q(emvVar, 25, fcd.a, f2);
        }
        if (bl5VarB.e(emvVar) || f != null) {
            bl5VarB.q(emvVar, 26, fcd.a, f);
        }
        if (bl5VarB.e(emvVar) || wp20Var != null) {
            bl5VarB.q(emvVar, 27, up20.a, wp20Var);
        }
        bl5VarB.a(emvVar);
    }
}
