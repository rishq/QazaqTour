package defpackage;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r39 extends b1 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r39(bvt bvtVar) {
        super(bvtVar);
        this.f = (byte) 1;
        bvtVar.getClass();
    }

    @Override // defpackage.b1
    public final String i() {
        switch (this.f) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public final void s(y0e y0eVar, Object obj) throws Throwable {
        int i;
        int i2;
        int i3;
        byte[] byteArray;
        int i4 = 3;
        switch (this.f) {
            case 0:
                o39 o39Var = (o39) obj;
                if (o39Var.b() == null) {
                    y0eVar.t(1);
                } else {
                    y0eVar.r0(1, o39Var.b());
                }
                if (o39Var.a() == null) {
                    y0eVar.t(2);
                    return;
                } else {
                    y0eVar.r0(2, o39Var.a());
                    return;
                }
            case 1:
                ezq ezqVar = (ezq) obj;
                y0eVar.r0(1, ezqVar.a);
                y0eVar.p(2, ezqVar.b.longValue());
                return;
            case 2:
                o3y o3yVar = (o3y) obj;
                String str = o3yVar.a;
                if (str == null) {
                    y0eVar.t(1);
                } else {
                    y0eVar.r0(1, str);
                }
                y0eVar.p(2, o3yVar.b);
                y0eVar.p(3, o3yVar.c);
                return;
            case 3:
                j930 j930Var = (j930) obj;
                String str2 = j930Var.a;
                if (str2 == null) {
                    y0eVar.t(1);
                } else {
                    y0eVar.r0(1, str2);
                }
                String str3 = j930Var.b;
                if (str3 == null) {
                    y0eVar.t(2);
                    return;
                } else {
                    y0eVar.r0(2, str3);
                    return;
                }
            case 4:
                l930 l930Var = (l930) obj;
                if (l930Var.b() == null) {
                    y0eVar.t(1);
                } else {
                    y0eVar.r0(1, l930Var.b());
                }
                byte[] bArrE = z58.e(l930Var.a());
                if (bArrE == null) {
                    y0eVar.t(2);
                    return;
                } else {
                    y0eVar.G0(2, bArrE);
                    return;
                }
            case 5:
                t930 t930Var = (t930) obj;
                String str4 = t930Var.a;
                if (str4 == null) {
                    y0eVar.t(1);
                } else {
                    y0eVar.r0(1, str4);
                }
                t830 t830Var = t930Var.b;
                t830Var.getClass();
                switch (ca30.a[t830Var.ordinal()]) {
                    case 1:
                        i = 0;
                        break;
                    case 2:
                        i = 1;
                        break;
                    case 3:
                        i = 2;
                        break;
                    case 4:
                        i = 3;
                        break;
                    case 5:
                        i = 4;
                        break;
                    case 6:
                        i = 5;
                        break;
                    default:
                        k530.a();
                        return;
                }
                y0eVar.p(2, i);
                String str5 = t930Var.c;
                if (str5 == null) {
                    y0eVar.t(3);
                } else {
                    y0eVar.r0(3, str5);
                }
                String str6 = t930Var.d;
                if (str6 == null) {
                    y0eVar.t(4);
                } else {
                    y0eVar.r0(4, str6);
                }
                byte[] bArrE2 = z58.e(t930Var.e);
                if (bArrE2 == null) {
                    y0eVar.t(5);
                } else {
                    y0eVar.G0(5, bArrE2);
                }
                byte[] bArrE3 = z58.e(t930Var.f);
                if (bArrE3 == null) {
                    y0eVar.t(6);
                } else {
                    y0eVar.G0(6, bArrE3);
                }
                y0eVar.p(7, t930Var.g);
                y0eVar.p(8, t930Var.h);
                y0eVar.p(9, t930Var.i);
                y0eVar.p(10, t930Var.k);
                yy2 yy2Var = t930Var.l;
                yy2Var.getClass();
                int i5 = ca30.b[yy2Var.ordinal()];
                if (i5 == 1) {
                    i2 = 0;
                } else {
                    if (i5 != 2) {
                        k530.a();
                        return;
                    }
                    i2 = 1;
                }
                y0eVar.p(11, i2);
                y0eVar.p(12, t930Var.m);
                y0eVar.p(13, t930Var.n);
                y0eVar.p(14, t930Var.o);
                y0eVar.p(15, t930Var.p);
                y0eVar.p(16, t930Var.q ? 1L : 0L);
                vco vcoVar = t930Var.r;
                vcoVar.getClass();
                int i6 = ca30.d[vcoVar.ordinal()];
                if (i6 == 1) {
                    i3 = 0;
                } else {
                    if (i6 != 2) {
                        k530.a();
                        return;
                    }
                    i3 = 1;
                }
                y0eVar.p(17, i3);
                y0eVar.p(18, t930Var.s);
                y0eVar.p(19, t930Var.t);
                y0eVar.p(20, t930Var.u);
                y0eVar.p(21, t930Var.v);
                y0eVar.p(22, t930Var.w);
                a96 a96Var = t930Var.j;
                if (a96Var == null) {
                    y0eVar.t(23);
                    y0eVar.t(24);
                    y0eVar.t(25);
                    y0eVar.t(26);
                    y0eVar.t(27);
                    y0eVar.t(28);
                    y0eVar.t(29);
                    y0eVar.t(30);
                    return;
                }
                l0n l0nVar = a96Var.a;
                l0nVar.getClass();
                int i7 = ca30.c[l0nVar.ordinal()];
                if (i7 == 1) {
                    i4 = 0;
                } else if (i7 == 2) {
                    i4 = 1;
                } else if (i7 == 3) {
                    i4 = 2;
                } else if (i7 != 4) {
                    if (i7 == 5) {
                        i4 = 4;
                    } else {
                        if (Build.VERSION.SDK_INT < 30 || l0nVar != l0n.TEMPORARILY_UNMETERED) {
                            i1f.w("Could not convert ", l0nVar, " to int");
                            return;
                        }
                        i4 = 5;
                    }
                }
                y0eVar.p(23, i4);
                y0eVar.p(24, a96Var.b ? 1L : 0L);
                y0eVar.p(25, a96Var.c ? 1L : 0L);
                y0eVar.p(26, a96Var.d ? 1L : 0L);
                y0eVar.p(27, a96Var.e ? 1L : 0L);
                y0eVar.p(28, a96Var.f);
                y0eVar.p(29, a96Var.g);
                Set<y86> set = a96Var.h;
                set.getClass();
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (y86 y86Var : set) {
                                objectOutputStream.writeUTF(y86Var.a().toString());
                                objectOutputStream.writeBoolean(y86Var.b());
                            }
                            Unit unit = Unit.a;
                            objectOutputStream.close();
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArray.getClass();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                vbh.o(objectOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            vbh.o(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                }
                y0eVar.G0(30, byteArray);
                return;
            default:
                y930 y930Var = (y930) obj;
                String str7 = y930Var.a;
                if (str7 == null) {
                    y0eVar.t(1);
                } else {
                    y0eVar.r0(1, str7);
                }
                y0eVar.r0(2, y930Var.b);
                return;
        }
    }

    public final void t(Object obj) {
        y0e y0eVarB = b();
        try {
            s(y0eVarB, obj);
            y0eVarB.b();
        } finally {
            p(y0eVarB);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r39(bvt bvtVar, boolean z, byte b) {
        super(bvtVar);
        this.f = b;
    }
}
