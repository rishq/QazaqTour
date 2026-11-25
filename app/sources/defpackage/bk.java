package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageState;
import io.ktor.server.application.ApplicationPluginKt;
import io.ktor.util.date.GMTDate;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bk implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ bk(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Class<?> returnType;
        switch (this.b) {
            case 0:
                cxr.b.getClass();
                return Integer.valueOf(cxr.c.k(2147418112) + AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
            case 1:
                return al6.L(u8h.d, new z9((byte) 9));
            case 2:
                return Float.valueOf(1.0f);
            case 3:
                return ApplicationPluginKt._get_pluginRegistry_$lambda$0();
            case 4:
                long jC = uq50.c(4284612846L);
                long jC2 = uq50.c(4281794739L);
                long jC3 = uq50.c(4278442694L);
                long jC4 = uq50.c(4278290310L);
                long j = vz4.e;
                long jC5 = uq50.c(4289724448L);
                long j2 = vz4.b;
                return new t05(jC, jC2, jC3, jC4, j, j, jC5, j, j2, j2, j2, j, true);
            case 5:
                return Float.valueOf(1.0f);
            case 6:
                return new k8(new xb8((byte) 28));
            case 7:
                ioy ioyVar = ioy.d;
                return new i39(ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar, ioyVar);
            case 8:
                return new zw8();
            case 9:
                return uxu.Standard;
            case 10:
                return Boolean.FALSE;
            case 11:
                return new phy();
            case 12:
                bx9 bx9Var = n2a.a;
                return mm8.a;
            case 13:
                return new fp9(0.0f);
            case 14:
                return oeb.gson_delegate$lambda$0();
            case 15:
                return Unit.a;
            case 16:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 17:
                try {
                    Method method = (Method) q0e.e.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 18:
                return GMTDate._childSerializers$_anonymous_();
            case 19:
                return GMTDate._childSerializers$_anonymous_$0();
            case 20:
                int i = HomepageState.b;
                return w52.a0(new HomepageState[]{HomepageState.Default.c, HomepageState.HybridMapResults.c, HomepageState.HybridSplitResults.c, HomepageState.HybridListResults.c});
            case 21:
                return new OkHttpClient();
            case 22:
                return null;
            case 23:
                bx9 bx9Var2 = tig.a;
                return gm8.a;
            case 24:
                return null;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Boolean.TRUE;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            default:
                return null;
        }
    }

    public /* synthetic */ bk(xzg xzgVar, byte b) {
        this.b = b;
    }
}
