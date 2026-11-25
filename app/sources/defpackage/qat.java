package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qat implements oat {
    public static final xao b = new xao("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, xao.e);
    public final Context a;

    public qat(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.oat
    public final boolean a(Object obj, bbo bboVar) {
        String scheme = ((Uri) obj).getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    @Override // defpackage.oat
    public final /* bridge */ /* synthetic */ iat b(Object obj, int i, int i2, bbo bboVar) {
        return c((Uri) obj, bboVar);
    }

    public final iat c(Uri uri, bbo bboVar) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            lr6.l("Package name for ", uri, " is null or empty");
            return null;
        }
        Context context = this.a;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e) {
                if (!authority.contains(context.getPackageName())) {
                    bwm.q(fbu.h(uri, "Failed to obtain context or unrecognized Uri format for: "), e);
                    return null;
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                k530.l(fbu.h(uri, "Failed to find resource id for: "));
                return null;
            }
        } else {
            if (pathSegments.size() != 1) {
                k530.l(fbu.h(uri, "Unrecognized Uri format: "));
                return null;
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e2) {
                bwm.q(fbu.h(uri, "Unrecognized Uri format: "), e2);
                return null;
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) bboVar.c(b) : null;
        Drawable drawableB = theme == null ? doj.B(context, contextCreatePackageContext, identifier, null) : doj.B(context, context, identifier, theme);
        if (drawableB != null) {
            return new pze(drawableB, (byte) 1);
        }
        return null;
    }
}
