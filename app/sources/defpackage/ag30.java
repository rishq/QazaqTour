package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ag30 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Activity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ag30(Activity activity, byte b) {
        super(1);
        this.h = b;
        this.i = activity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        boolean z = true;
        Activity activity = this.i;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(Intrinsics.f(((WeakReference) entry.getValue()).get(), activity));
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return Boolean.valueOf(Intrinsics.f(((WeakReference) entry2.getValue()).get(), activity));
            case 2:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                if (weakReference.get() != null && weakReference.get() != activity) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                WeakReference weakReference2 = (WeakReference) obj;
                weakReference2.getClass();
                if (weakReference2.get() != null && weakReference2.get() != activity) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                WeakReference weakReference3 = (WeakReference) obj;
                weakReference3.getClass();
                if (weakReference3.get() != null && weakReference3.get() != activity) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
