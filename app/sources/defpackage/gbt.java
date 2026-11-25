package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class gbt {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(int i, Context context) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    public static Typeface b(Context context, int i, TypedValue typedValue, int i2, isg isgVar, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            onj onjVar = c510.b;
            Typeface typeface = (Typeface) onjVar.c(c510.b(resources, i, string, i3, i2));
            byte b2 = 20;
            if (typeface != null) {
                if (isgVar != null) {
                    new Handler(Looper.getMainLooper()).post(new z21(isgVar, typeface, b2));
                }
                typefaceA = typeface;
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        vqd vqdVarE = z0v.E(resources.getXml(i), resources);
                        if (vqdVarE == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (isgVar != null) {
                                isgVar.r(-3);
                            }
                        } else {
                            typefaceA = c510.a(context, vqdVarE, resources, i, string, typedValue.assetCookie, i2, isgVar, z);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        Typeface typefaceE = c510.a.e(context, resources, i, string);
                        if (typefaceE != null) {
                            onjVar.d(c510.b(resources, i, string, i4, i2), typefaceE);
                        }
                        if (isgVar != null) {
                            if (typefaceE != null) {
                                new Handler(Looper.getMainLooper()).post(new z21(isgVar, typefaceE, b2));
                            } else {
                                isgVar.r(-3);
                            }
                        }
                        typefaceA = typefaceE;
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                    if (isgVar != null) {
                        isgVar.r(-3);
                    }
                } catch (XmlPullParserException e2) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e2);
                    if (isgVar != null) {
                        isgVar.r(-3);
                    }
                }
            }
        } else if (isgVar != null) {
            isgVar.r(-3);
        }
        if (typefaceA != null || isgVar != null || z2) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
