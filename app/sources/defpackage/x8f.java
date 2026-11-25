package defpackage;

import android.content.ComponentName;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x8f implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ GuideActivity c;

    public /* synthetic */ x8f(GuideActivity guideActivity, byte b) {
        this.b = b;
        this.c = guideActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String packageName;
        byte b = this.b;
        GuideActivity guideActivity = this.c;
        switch (b) {
            case 0:
                ComponentName componentName = (ComponentName) obj;
                int i = GuideActivity.C;
                idf idfVarH = guideActivity.H();
                if (componentName == null || (packageName = componentName.getPackageName()) == null) {
                    packageName = "";
                }
                idfVarH.getClass();
                idfVarH.j.c(new zaf(0L, new waf(packageName)));
                break;
            default:
                ln1.f0(vbh.B(guideActivity.getLifecycle()), null, null, new c2f((Object) guideActivity, obj, (Continuation) null, (byte) 2), 3);
                break;
        }
        return Unit.a;
    }
}
