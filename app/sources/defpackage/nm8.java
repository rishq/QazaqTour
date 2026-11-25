package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nm8 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ko40 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nm8(ko40 ko40Var, byte b) {
        super(0);
        this.h = b;
        this.i = ko40Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        ko40 ko40Var = this.i;
        switch (b) {
            case 0:
                return Boolean.valueOf(syi.J("androidx.fragment.app.FragmentActivity", ((va0) ko40Var.c).f()));
            default:
                va0 va0Var = (va0) ko40Var.c;
                Context context = va0Var.a.b;
                context.getClass();
                Application application = (Application) context;
                try {
                    return application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
                } catch (PackageManager.NameNotFoundException unused) {
                    va0Var.f().error("Cannot find package with application.packageName: " + application.getPackageName());
                    return new PackageInfo();
                }
        }
    }
}
