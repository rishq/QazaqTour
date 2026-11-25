package defpackage;

import android.os.Environment;
import android.os.StatFs;
import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.ui.record.dialog.EnableNotificationsDialog;
import io.embrace.android.embracesdk.internal.api.delegate.NoopEmbraceInternalInterface;
import io.embrace.android.embracesdk.internal.api.delegate.NoopFlutterInternalInterface;
import io.embrace.android.embracesdk.internal.api.delegate.NoopReactNativeInternalInterface;
import io.embrace.android.embracesdk.internal.api.delegate.NoopUnityInternalInterface;
import io.ktor.server.engine.EmbeddedServer;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ga9 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ga9(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes());
            case 1:
                return new mgn("com.qazaqtour.shared.device.integration.ui.settings.DeviceSettingsDestination.DeviceDetails", tb9.INSTANCE, new Annotation[0]);
            case 2:
                return new mgn("com.qazaqtour.shared.device.integration.ui.settings.DeviceSettingsDestination.DeviceSelection", ub9.INSTANCE, new Annotation[0]);
            case 3:
                return Unit.a;
            case 4:
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                return new a52(cf9.a, (byte) 0);
            case 8:
                return new a52(cf9.a, (byte) 0);
            case 9:
                return new a52(cf9.a, (byte) 0);
            case 10:
                return new a52(cf9.a, (byte) 0);
            case 11:
                return b.d("", vlf.t);
            case 12:
                return b.d(Boolean.FALSE, vlf.t);
            case 13:
                return b.d(Boolean.FALSE, vlf.t);
            case 14:
                return Boolean.TRUE;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                return Unit.a;
            case 20:
                return EmbeddedServer.watcher_delegate$lambda$3();
            case 21:
                throw new IllegalStateException("Must provide EmbeddedUpsellDependencies instance!");
            case 22:
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return aaaVar;
            case 23:
                return NoopEmbraceInternalInterface.INSTANCE;
            case 24:
                return new NoopFlutterInternalInterface((NoopEmbraceInternalInterface) z6a.a.getValue());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new NoopReactNativeInternalInterface((NoopEmbraceInternalInterface) z6a.a.getValue());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new NoopUnityInternalInterface((NoopEmbraceInternalInterface) z6a.a.getValue());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new StatFs(Environment.getDataDirectory().getPath());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Unit.a;
            default:
                return new EnableNotificationsDialog();
        }
    }
}
