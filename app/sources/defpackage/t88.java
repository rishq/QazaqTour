package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t88 implements zhe {
    public static final t88 a;
    private static final emv descriptor;

    static {
        t88 t88Var = new t88();
        a = t88Var;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.DataRemoteConfig", t88Var, 7);
        qjqVar.k("pct_thermal_status_enabled", true);
        qjqVar.k("network_request_span_timeout_ms", true);
        qjqVar.k("max_custom_spans_per_session", true);
        qjqVar.k("max_internal_spans_per_session", true);
        qjqVar.k("max_network_spans_per_session", true);
        qjqVar.k("max_span_events_per_session_part", true);
        qjqVar.k("periodic_cache_interval_ms", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(fcd.a);
        ojj ojjVar = ojj.a;
        egh eghVarV2 = cn3.V(ojjVar);
        sug sugVar = sug.a;
        return new egh[]{eghVarV, eghVarV2, cn3.V(sugVar), cn3.V(sugVar), cn3.V(sugVar), cn3.V(sugVar), cn3.V(ojjVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Float f;
        Long l;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Long l2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Float f2 = (Float) ut3Var.l(emvVar, 0, fcd.a);
            ojj ojjVar = ojj.a;
            Long l3 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            sug sugVar = sug.a;
            Integer num5 = (Integer) ut3Var.l(emvVar, 2, sugVar);
            Integer num6 = (Integer) ut3Var.l(emvVar, 3, sugVar);
            Integer num7 = (Integer) ut3Var.l(emvVar, 4, sugVar);
            Integer num8 = (Integer) ut3Var.l(emvVar, 5, sugVar);
            f = f2;
            l = (Long) ut3Var.l(emvVar, 6, ojjVar);
            num = num8;
            num2 = num6;
            num3 = num7;
            num4 = num5;
            l2 = l3;
            i = 127;
        } else {
            Object obj = null;
            Float f3 = null;
            Long l4 = null;
            Integer num9 = null;
            Integer num10 = null;
            Integer num11 = null;
            Integer num12 = null;
            Long l5 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        f3 = (Float) zk5VarB.l(emvVar, 0, fcd.a);
                        i2 |= 1;
                        break;
                    case 1:
                        l5 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i2 |= 2;
                        break;
                    case 2:
                        num12 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                        i2 |= 4;
                        continue;
                    case 3:
                        num10 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                        i2 |= 8;
                        continue;
                    case 4:
                        num11 = (Integer) zk5VarB.l(emvVar, 4, sug.a);
                        i2 |= 16;
                        continue;
                    case 5:
                        num9 = (Integer) zk5VarB.l(emvVar, 5, sug.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        l4 = (Long) zk5VarB.l(emvVar, 6, ojj.a);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            f = f3;
            l = l4;
            num = num9;
            num2 = num10;
            num3 = num11;
            num4 = num12;
            l2 = l5;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new v88(i, f, l2, num4, num2, num3, num, l);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        v88 v88Var = (v88) obj;
        v88Var.getClass();
        Long l = v88Var.g;
        Integer num = v88Var.f;
        Integer num2 = v88Var.e;
        Integer num3 = v88Var.d;
        Integer num4 = v88Var.c;
        Long l2 = v88Var.b;
        Float f = v88Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || f != null) {
            bl5VarB.q(emvVar, 0, fcd.a, f);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || num4 != null) {
            bl5VarB.q(emvVar, 2, sug.a, num4);
        }
        if (bl5VarB.e(emvVar) || num3 != null) {
            bl5VarB.q(emvVar, 3, sug.a, num3);
        }
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 4, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 5, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 6, ojj.a, l);
        }
        bl5VarB.a(emvVar);
    }
}
