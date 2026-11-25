package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class c510 {
    public static final roy a;
    public static final onj b;
    public static Paint c;

    static {
        Trace.beginSection(u9z.f("TypefaceCompat static init"));
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            a = new g510();
        } else if (i >= 29) {
            a = new f510();
        } else {
            a = new e510();
        }
        b = new onj(16);
        c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, vqd vqdVar, Resources resources, int i, String str, int i2, int i3, isg isgVar, boolean z) {
        Typeface typefaceB;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        boolean z2 = vqdVar instanceof yqd;
        byte b2 = 20;
        onj onjVar = b;
        if (z2) {
            yqd yqdVar = (yqd) vqdVar;
            String strC = yqdVar.c();
            if (TextUtils.isEmpty(strC) || (typefaceBuild = c(strC)) == null) {
                ArrayList arrayList = (ArrayList) yqdVar.b();
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilderB = null;
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList.size()) {
                                        pqd pqdVar = (pqd) arrayList.get(i5);
                                        if (i5 == arrayList.size() - 1 && TextUtils.isEmpty(pqdVar.f)) {
                                            customFallbackBuilderB.setSystemFallback(pqdVar.e);
                                        } else {
                                            String str2 = pqdVar.e;
                                            String str3 = pqdVar.f;
                                            Font fontD = d(c(str2));
                                            if (fontD == null) {
                                                Log.w("TypefaceCompat", "Unable identify the primary font for " + pqdVar.e + ". Falling back to provider font.");
                                            } else {
                                                if (TextUtils.isEmpty(str3)) {
                                                    fontFamilyBuild = lpk.h(fontD).build();
                                                } else {
                                                    try {
                                                        lpk.i();
                                                        lpk.j();
                                                        fontFamilyBuild = lpk.c(r41.a(fontD).setFontVariationSettings(str3).build()).build();
                                                    } catch (IOException unused) {
                                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                    }
                                                }
                                                if (customFallbackBuilderB == null) {
                                                    customFallbackBuilderB = lpk.b(fontFamilyBuild);
                                                } else {
                                                    customFallbackBuilderB.addCustomFallback(fontFamilyBuild);
                                                }
                                                i5++;
                                            }
                                        }
                                    }
                                    typefaceBuild = customFallbackBuilderB.build();
                                    break;
                                }
                            }
                            if (c(((pqd) arrayList.get(i4)).e) != null) {
                                i4++;
                            }
                            typefaceBuild = null;
                            break;
                        }
                    }
                    typefaceBuild = null;
                    break;
                }
                typefaceBuild = c(((pqd) arrayList.get(0)).e);
            }
            if (typefaceBuild != null) {
                if (isgVar != null) {
                    new Handler(Looper.getMainLooper()).post(new z21(isgVar, typefaceBuild, b2));
                }
                onjVar.d(b(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            boolean z3 = !z ? isgVar != null : yqdVar.a() != 0;
            int iD = z ? yqdVar.d() : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            swf swfVar = new swf((Object) isgVar, (byte) 27);
            List listB = yqdVar.b();
            i550 i550Var = new i550((Object) swfVar, (Object) syi.C(handler), (byte) 10);
            if (z3) {
                ArrayList arrayList2 = (ArrayList) listB;
                if (arrayList2.size() > 1) {
                    k530.l("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                typefaceB = uqd.d(context, (pqd) arrayList2.get(0), i550Var, i3, iD);
            } else {
                typefaceB = uqd.c(context, listB, i3, i550Var);
            }
        } else {
            typefaceB = a.b(context, (wqd) vqdVar, resources, i3);
            if (isgVar != null) {
                if (typefaceB != null) {
                    new Handler(Looper.getMainLooper()).post(new z21(isgVar, typefaceB, b2));
                } else {
                    isgVar.r(-3);
                }
            }
        }
        if (typefaceB != null) {
            onjVar.d(b(resources, i, str, i2, i3), typefaceB);
        }
        return typefaceB;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + CoreConstants.DASH_CHAR + str + CoreConstants.DASH_CHAR + i2 + CoreConstants.DASH_CHAR + i + CoreConstants.DASH_CHAR + i3;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        Paint paint = c;
        if (paint == null) {
            paint = new Paint();
            c = paint;
        }
        paint.setTextSize(10.0f);
        c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) ServerSentEventKt.SPACE, 0, 1, 0, 1, 0.0f, 0.0f, false, c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
