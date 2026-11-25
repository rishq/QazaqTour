package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class tqy implements zhe {
    public static final tqy a;
    private static final emv descriptor;

    static {
        tqy tqyVar = new tqy();
        a = tqyVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.remote.ThreadBlockageRemoteConfig", tqyVar, 7);
        qjqVar.k("pct_enabled", true);
        qjqVar.k("interval", true);
        qjqVar.k("per_interval", true);
        qjqVar.k("max_depth", true);
        qjqVar.k("per_session", true);
        qjqVar.k("min_duration", true);
        qjqVar.k("monitor_thread_priority", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{cn3.V(sugVar), cn3.V(ojj.a), cn3.V(sugVar), cn3.V(sugVar), cn3.V(sugVar), cn3.V(sugVar), cn3.V(sugVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Integer num;
        int i;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Long l;
        Integer num6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            sug sugVar = sug.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Integer num7 = (Integer) ut3Var.l(emvVar, 0, sugVar);
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            Integer num8 = (Integer) ut3Var.l(emvVar, 2, sugVar);
            Integer num9 = (Integer) ut3Var.l(emvVar, 3, sugVar);
            Integer num10 = (Integer) ut3Var.l(emvVar, 4, sugVar);
            Integer num11 = (Integer) ut3Var.l(emvVar, 5, sugVar);
            num = (Integer) ut3Var.l(emvVar, 6, sugVar);
            i = 127;
            num2 = num11;
            num3 = num9;
            num4 = num10;
            num5 = num8;
            l = l2;
            num6 = num7;
        } else {
            Object obj = null;
            Integer num12 = null;
            Integer num13 = null;
            Integer num14 = null;
            Integer num15 = null;
            Integer num16 = null;
            Long l3 = null;
            Integer num17 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        num17 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                        i2 |= 1;
                        break;
                    case 1:
                        l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i2 |= 2;
                        break;
                    case 2:
                        num16 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                        i2 |= 4;
                        continue;
                    case 3:
                        num14 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                        i2 |= 8;
                        continue;
                    case 4:
                        num15 = (Integer) zk5VarB.l(emvVar, 4, sug.a);
                        i2 |= 16;
                        continue;
                    case 5:
                        num13 = (Integer) zk5VarB.l(emvVar, 5, sug.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        num12 = (Integer) zk5VarB.l(emvVar, 6, sug.a);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            num = num12;
            i = i2;
            num2 = num13;
            num3 = num14;
            num4 = num15;
            num5 = num16;
            l = l3;
            num6 = num17;
        }
        zk5VarB.a(emvVar);
        return new vqy(i, num6, l, num5, num3, num4, num2, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vqy vqyVar = (vqy) obj;
        vqyVar.getClass();
        Integer num = vqyVar.g;
        Integer num2 = vqyVar.f;
        Integer num3 = vqyVar.e;
        Integer num4 = vqyVar.d;
        Integer num5 = vqyVar.c;
        Long l = vqyVar.b;
        Integer num6 = vqyVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || num6 != null) {
            bl5VarB.q(emvVar, 0, sug.a, num6);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || num5 != null) {
            bl5VarB.q(emvVar, 2, sug.a, num5);
        }
        if (bl5VarB.e(emvVar) || num4 != null) {
            bl5VarB.q(emvVar, 3, sug.a, num4);
        }
        if (bl5VarB.e(emvVar) || num3 != null) {
            bl5VarB.q(emvVar, 4, sug.a, num3);
        }
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 5, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 6, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
