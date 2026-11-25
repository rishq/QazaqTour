package defpackage;

import com.userleap.internal.data.MobileReplaySettings;
import com.userleap.internal.data.SdkConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lg30 extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lg30(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MobileReplaySettings mobileReplaySettings;
        Double maxMainThreadThresholdMs;
        switch (this.b) {
            case 0:
                tg30 tg30Var = (tg30) this.receiver;
                ln1.f0(tg30Var.m, null, null, new fg30(tg30Var, null, (byte) 1), 3);
                return Unit.a;
            case 1:
                tg30 tg30Var2 = (tg30) this.receiver;
                if (tg30Var2.o != 0) {
                    tg30Var2.p = (System.currentTimeMillis() - tg30Var2.o) + tg30Var2.p;
                    tg30Var2.o = 0L;
                    tg30Var2.e();
                }
                return Unit.a;
            default:
                ((vk30) this.receiver).getClass();
                SdkConfig.Companion.getClass();
                SdkConfig sdkConfig = SdkConfig.instance;
                return Double.valueOf((sdkConfig == null || (mobileReplaySettings = sdkConfig.getMobileReplaySettings()) == null || (maxMainThreadThresholdMs = mobileReplaySettings.getMaxMainThreadThresholdMs()) == null) ? 150.0d : maxMainThreadThresholdMs.doubleValue());
        }
    }
}
