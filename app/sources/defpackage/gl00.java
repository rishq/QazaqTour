package defpackage;

import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.network.sockets.SocketOptions;
import io.ktor.network.sockets.UDPSocketBuilder;
import java.time.Month;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gl00 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ gl00(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        gj8 gj8Var = gj8.a;
        byte b2 = 2;
        byte b3 = 0;
        switch (b) {
            case 0:
                si8 si8Var = (si8) obj;
                si8Var.getClass();
                si8Var.a("action_type", "Action type", new mi8("edit"));
                wq60.n(si8Var);
                si8Var.a("webToAppAction", "Action to be taken after opening a trail", si8.b("download in app", "open in app", "live share", "navigator"));
                si8Var.a("startDownload", "Start download", si8.b("true", "false"));
                return Unit.a;
            case 1:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "trail"), new dj8("trailId"));
                zi8Var.c(new cj8("trail"), new dj8("trailId"), new cj8("review"), new dj8("reviewId"));
                kj8 kj8Var = kj8.a;
                zi8Var.c(new cj8("trail"), kj8Var);
                lj8 lj8Var = lj8.a;
                zi8Var.d(lj8Var, kj8Var);
                zi8Var.d(gj8Var, lj8Var, kj8Var);
                zi8Var.d(lj8Var, kj8Var, new cj8("review"), new dj8("reviewId"));
                zi8Var.d(gj8Var, lj8Var, kj8Var, new cj8("review"), new dj8("reviewId"));
                zi8Var.d(new cj8("explore"), lj8Var, kj8Var);
                zi8Var.d(new cj8("explore"), lj8Var, kj8Var, new cj8("review"), new dj8("reviewId"));
                return Unit.a;
            case 2:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.d(th);
                return MapCollectionResponse.NONE;
            case 3:
                ufu ufuVar = (ufu) obj;
                ufuVar.getClass();
                return Boolean.valueOf(ufuVar.g1());
            case 4:
                gbv gbvVar = (gbv) obj;
                long j = gbvVar.h;
                vqw vqwVar = gbvVar.j;
                if (vqwVar != null) {
                    vqwVar.d(gbvVar, hzg.g, gbvVar.i);
                }
                long j2 = gbvVar.h;
                if (j != j2) {
                    zav zavVar = gbvVar.q;
                    if (zavVar != null) {
                        if (zavVar.a > j2) {
                            gbvVar.r0();
                        } else {
                            zavVar.g = j2;
                            if (zavVar.b == null) {
                                zavVar.h = gmk.c((1.0d - ((double) zavVar.e.a(0))) * gbvVar.h);
                            }
                        }
                    } else if (j2 != 0) {
                        gbvVar.x0();
                    }
                }
                return Unit.a;
            case 5:
                ufu ufuVar2 = (ufu) obj;
                ufuVar2.getClass();
                ptv ptvVar = new ptv();
                while (ufuVar2.g1()) {
                    ptvVar.add(Integer.valueOf((int) ufuVar2.getLong(0)));
                }
                return luv.a(ptvVar);
            case 6:
                int i = TripAssistantActivity.k;
                return Unit.a;
            case 7:
                zi8 zi8Var2 = (zi8) obj;
                zi8Var2.c(jg3.c(zi8Var2, "screen"), new cj8("trip-assistant"));
                zi8Var2.d(new cj8("trip-assistant"));
                zi8Var2.d(gj8Var, new cj8("trip-assistant"));
                return Unit.a;
            case 8:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.i(mivVar);
                return Unit.a;
            case 9:
                Month month = (Month) obj;
                month.getClass();
                return Integer.valueOf(month.ordinal());
            case 10:
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                gv00 gv00Var = (gv00) obj;
                gv00Var.getClass();
                return gv00Var.d;
            case 13:
                ((niu) obj).getClass();
                return Unit.a;
            case 14:
                ((uv00) obj).getClass();
                return Unit.a;
            case 15:
                ((uv00) obj).getClass();
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return Unit.a;
            case 18:
                ((niu) obj).getClass();
                return Unit.a;
            case 19:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.f(false);
                return Unit.a;
            case 20:
                KTypeProjection kTypeProjection = (KTypeProjection) obj;
                kTypeProjection.getClass();
                rgh rghVar = kTypeProjection.a;
                if (rghVar == null) {
                    return "*";
                }
                fgh fghVar = kTypeProjection.b;
                g410 g410Var = fghVar instanceof g410 ? (g410) fghVar : null;
                String strD = g410Var != null ? g410Var.d(true) : String.valueOf(fghVar);
                int i2 = f410.a[rghVar.ordinal()];
                if (i2 == 1) {
                    return strD;
                }
                if (i2 == 2) {
                    return "in ".concat(strD);
                }
                if (i2 == 3) {
                    return "out ".concat(strD);
                }
                k530.a();
                return null;
            case 21:
                return UDPSocketBuilder.bind$lambda$1((SocketOptions.UDPSocketOptions) obj);
            case 22:
                return UDPSocketBuilder.bind$lambda$0((SocketOptions.UDPSocketOptions) obj);
            case 23:
                return UDPSocketBuilder.connect$lambda$2((SocketOptions.UDPSocketOptions) obj);
            case 24:
                return URLBuilderKt.set$lambda$5((URLBuilder) obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return URLUtilsKt.appendUrlFullPath$lambda$6((Pair) obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                return Long.valueOf(ws10Var.p());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Integer num = (Integer) obj;
                num.getClass();
                int iIntValue = num.intValue() / 30;
                Integer[] numArr = {Integer.valueOf(iIntValue + 1), Integer.valueOf(iIntValue + 2)};
                int i3 = egd.b;
                zgd zgdVar = new zgd(new zid(new vhd(numArr, b3), b52.asCallable()), new xi50((Object) k5e.INSTANCE, (byte) 25), b2);
                int i4 = egd.b;
                cn1.u0(i4, "bufferSize");
                return new thd(zgdVar, i4);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                n710.a("locally fetched " + ((List) obj).size() + " trails from page change");
                return Unit.a;
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                return (v710) pair.c;
        }
    }

    public /* synthetic */ gl00(Object obj, byte b) {
        this.b = b;
    }
}
