package defpackage;

import com.mapbox.maps.threading.AnimationThreadController;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x31 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ x31(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                break;
            case 2:
                AnimationThreadController.postOnAnimatorThread$lambda$3$lambda$2(function0);
                break;
            default:
                AnimationThreadController.postOnMainThread$lambda$1(function0);
                break;
        }
    }
}
