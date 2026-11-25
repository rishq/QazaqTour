package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v62 implements cvc {
    public final /* synthetic */ byte a;
    public final Uri b;
    public final dbo c;

    public /* synthetic */ v62(Uri uri, dbo dboVar, byte b) {
        this.a = b;
        this.b = uri;
        this.c = dboVar;
    }

    @Override // defpackage.cvc
    public final Object a(Continuation continuation) throws XmlPullParserException, IOException {
        Integer intOrNull;
        Drawable drawable;
        byte b = this.a;
        Uri uri = this.b;
        dbo dboVar = this.c;
        switch (b) {
            case 0:
                String strB0 = CollectionsKt.b0(CollectionsKt.Q(1, uri.getPathSegments()), "/", null, null, null, 62);
                return new htw(new atw(new j1s(t3o.b(dboVar.a.getAssets().open(strB0))), new zs4(dboVar.a, (byte) 5), new s62(strB0)), i.b(MimeTypeMap.getSingleton(), strB0), b98.DISK);
            default:
                String authority = uri.getAuthority();
                if (authority != null) {
                    if (StringsKt.T(authority)) {
                        authority = null;
                    }
                    if (authority != null) {
                        String str = (String) CollectionsKt.f0(uri.getPathSegments());
                        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                            k530.f(fbu.h(uri, "Invalid android.resource URI: "));
                            return null;
                        }
                        int iIntValue = intOrNull.intValue();
                        Context context = dboVar.a;
                        Resources resources = authority.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        String strB = i.b(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.U(charSequence, '/', 0, 6), charSequence.length()).toString());
                        if (!Intrinsics.f(strB, "text/xml")) {
                            TypedValue typedValue2 = new TypedValue();
                            return new htw(new atw(new j1s(t3o.b(resources.openRawResource(iIntValue, typedValue2))), new zs4(context, (byte) 5), new zat(authority, iIntValue, typedValue2.density)), strB, b98.DISK);
                        }
                        if (authority.equals(context.getPackageName())) {
                            drawable = cn1.Q(context, iIntValue);
                            if (drawable == null) {
                                k530.d(fbu.f(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = gbt.a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                k530.d(fbu.f(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        }
                        boolean z = drawable instanceof VectorDrawable;
                        if (z) {
                            drawable = new BitmapDrawable(context.getResources(), uwm.n(drawable, dboVar.b, dboVar.d, dboVar.e, dboVar.f));
                        }
                        return new is9(drawable, z, b98.DISK);
                    }
                }
                k530.f(fbu.h(uri, "Invalid android.resource URI: "));
                return null;
        }
    }
}
