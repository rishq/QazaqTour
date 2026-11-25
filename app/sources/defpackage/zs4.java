package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.StatFs;
import android.view.ViewConfiguration;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import com.qazaqtour.infra.deeplink.navtypes.LogbookEntryPoint;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zs4 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ zs4(byte b, Context context, Object obj) {
        this.b = b;
        this.c = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                eyk eykVar = new eyk(context);
                eykVar.b = 0.25d;
                return eykVar.a();
            case 1:
                ih9 ih9Var = new ih9();
                File cacheDir = context.getCacheDir();
                cacheDir.getClass();
                File fileL = byc.l(cacheDir, new File("image_cache"));
                String str = oqp.c;
                ih9Var.a = pk5.F(fileL);
                ih9Var.c = 0.05d;
                return ih9Var.a();
            case 2:
                return Integer.valueOf(context.getResources().getInteger(R.integer.maximum_comment_characters));
            case 3:
                return Integer.valueOf(ViewConfiguration.get(context).getScaledTouchSlop());
            case 4:
                return new t740(new q560(context));
            case 5:
                Bitmap.Config[] configArr = i.a;
                File cacheDir2 = context.getCacheDir();
                if (cacheDir2 != null) {
                    cacheDir2.mkdirs();
                    return cacheDir2;
                }
                k530.f("cacheDir == null");
                return null;
            case 6:
                context.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                return Unit.a;
            case 7:
                return ghj.I(context);
            case 8:
                p0n.k(context);
                return Unit.a;
            case 9:
                return al6.B0(context, "payload_experiment_cache");
            case 10:
                return Boolean.valueOf(Build.VERSION.SDK_INT < 29 || szr.n(context, "android.permission.ACCESS_MEDIA_LOCATION") == 0);
            case 11:
                return new StatFs(context.getFilesDir().getPath());
            case 12:
                context.getClass();
                int i = ObservationsActivity.F;
                context.startActivity(thj.L(context, new rwn(LogbookEntryPoint.Profile)));
                return Unit.a;
            case 13:
                nv5.B(context, aa10.b);
                return Unit.a;
            default:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("https://support.invalid.local/hc/en-us/articles/27502744045716-Mapbox-Downloader-Upgrade"));
                context.startActivity(intent);
                return Unit.a;
        }
    }

    public /* synthetic */ zs4(Context context, byte b) {
        this.b = b;
        this.c = context;
    }
}
