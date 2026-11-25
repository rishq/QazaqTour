package defpackage;

import com.alltrails.alltrails.StartActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class feh extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ feh(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return keh.y((ieh) this.receiver);
            case 1:
                return keh.z((ieh) this.receiver);
            default:
                StartActivity startActivity = (StartActivity) this.receiver;
                int i = StartActivity.K1;
                ln1.f0(vbh.B(startActivity.getLifecycle()), null, null, new z2x(startActivity, null), 3);
                return Unit.a;
        }
    }
}
