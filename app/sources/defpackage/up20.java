package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class up20 implements zhe {
    public static final up20 a;
    private static final emv descriptor;

    static {
        up20 up20Var = new up20();
        a = up20Var;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.VitalsRemoteConfig", up20Var, 8);
        qjqVar.k("smoothness_idle_threshold_ms", true);
        qjqVar.k("smoothness_held_idle_threshold_ms", true);
        qjqVar.k("jank_heuristic_multiplier", true);
        qjqVar.k("screen_load_idle_threshold_ms", true);
        qjqVar.k("screen_load_timeout_ms", true);
        qjqVar.k("screen_load_nav_timeout_ms", true);
        qjqVar.k("smoothness_frame_trace_pct_enabled", true);
        qjqVar.k("span_limit", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        return new egh[]{cn3.V(ojjVar), cn3.V(ojjVar), cn3.V(ql9.a), cn3.V(ojjVar), cn3.V(ojjVar), cn3.V(ojjVar), cn3.V(fcd.a), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        Integer num;
        Float f;
        int i;
        Long l2;
        Long l3;
        Double d;
        Long l4;
        Long l5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ojj ojjVar = ojj.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Long l6 = (Long) ut3Var.l(emvVar, 0, ojjVar);
            Long l7 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            Double d2 = (Double) ut3Var.l(emvVar, 2, ql9.a);
            Long l8 = (Long) ut3Var.l(emvVar, 3, ojjVar);
            Long l9 = (Long) ut3Var.l(emvVar, 4, ojjVar);
            Long l10 = (Long) ut3Var.l(emvVar, 5, ojjVar);
            Float f2 = (Float) ut3Var.l(emvVar, 6, fcd.a);
            l = l10;
            num = (Integer) ut3Var.l(emvVar, 7, sug.a);
            f = f2;
            i = 255;
            l2 = l8;
            l3 = l9;
            d = d2;
            l4 = l7;
            l5 = l6;
        } else {
            Object obj = null;
            Long l11 = null;
            Integer num2 = null;
            Float f3 = null;
            Long l12 = null;
            Long l13 = null;
            Double d3 = null;
            Long l14 = null;
            Long l15 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        l15 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i2 |= 1;
                        break;
                    case 1:
                        l14 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i2 |= 2;
                        break;
                    case 2:
                        d3 = (Double) zk5VarB.l(emvVar, 2, ql9.a);
                        i2 |= 4;
                        break;
                    case 3:
                        l12 = (Long) zk5VarB.l(emvVar, 3, ojj.a);
                        i2 |= 8;
                        break;
                    case 4:
                        l13 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                        i2 |= 16;
                        break;
                    case 5:
                        l11 = (Long) zk5VarB.l(emvVar, 5, ojj.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        f3 = (Float) zk5VarB.l(emvVar, 6, fcd.a);
                        i2 |= 64;
                        continue;
                    case 7:
                        num2 = (Integer) zk5VarB.l(emvVar, 7, sug.a);
                        i2 |= 128;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            l = l11;
            num = num2;
            f = f3;
            i = i2;
            l2 = l12;
            l3 = l13;
            d = d3;
            l4 = l14;
            l5 = l15;
        }
        zk5VarB.a(emvVar);
        return new wp20(i, l5, l4, d, l2, l3, l, f, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        wp20 wp20Var = (wp20) obj;
        wp20Var.getClass();
        Integer num = wp20Var.h;
        Float f = wp20Var.g;
        Long l = wp20Var.f;
        Long l2 = wp20Var.e;
        Long l3 = wp20Var.d;
        Double d = wp20Var.c;
        Long l4 = wp20Var.b;
        Long l5 = wp20Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || l5 != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l5);
        }
        if (bl5VarB.e(emvVar) || l4 != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l4);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 2, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || l3 != null) {
            bl5VarB.q(emvVar, 3, ojj.a, l3);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 4, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 5, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || f != null) {
            bl5VarB.q(emvVar, 6, fcd.a, f);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 7, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
