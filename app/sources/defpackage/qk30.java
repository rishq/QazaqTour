package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.Base64;
import com.mapbox.maps.MapboxMap;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qk30 {
    public static final int c = Color.rgb(30, 30, 30);
    public static final int d = Color.rgb(0, 0, 0);
    public static final int e = Color.rgb(250, 209, 51);
    public static final int f = Color.rgb(33, 33, 33);
    public final io6 a;
    public final Paint b;

    public qk30(io6 io6Var) {
        this.a = io6Var;
        Paint paint = new Paint();
        paint.setColor(e);
        paint.setAntiAlias(true);
        this.b = paint;
    }

    public static int a(String str, float f2) {
        try {
            int color = Color.parseColor(str);
            return Color.argb((int) (Color.alpha(color) * f2), Color.red(color), Color.green(color), Color.blue(color));
        } catch (Exception e2) {
            si30 si30Var = si30.a;
            si30.c("[WireframeRenderer] Failed to parse color: " + str + " - " + e2, null, 0, 6);
            return 0;
        }
    }

    public static Bitmap b(String str) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e2) {
            si30 si30Var = si30.a;
            si30.c(rr4.l("[WireframeRenderer] Failed to decode base64 image: ", e2.getMessage()), ezw.DEBUG, 0, 4);
            return null;
        }
    }

    public static Paint c(JSONObject jSONObject, JSONObject jSONObject2, float f2, float f3) {
        Typeface typefaceCreate;
        Paint paintE = n830.e(true);
        paintE.setAlpha((int) (255.0f * f2));
        paintE.setTextSize(jSONObject != null ? (float) jSONObject.optDouble("textSize", ((double) f3) * 14.0d) : f3 * 14.0f);
        String strOptString = jSONObject2 != null ? jSONObject2.optString("textColor", "#000000") : null;
        paintE.setColor(a(strOptString != null ? strOptString : "#000000", f2));
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("typeface") : null;
        boolean zOptBoolean = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("isBold", false) : false;
        boolean zOptBoolean2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("isItalic", false) : false;
        if (zOptBoolean && zOptBoolean2) {
            typefaceCreate = Typeface.create(Typeface.DEFAULT, 3);
        } else if (zOptBoolean) {
            typefaceCreate = Typeface.create(Typeface.DEFAULT, 1);
        } else {
            typefaceCreate = zOptBoolean2 ? Typeface.create(Typeface.DEFAULT, 2) : Typeface.DEFAULT;
        }
        paintE.setTypeface(typefaceCreate);
        JSONObject jSONObjectOptJSONObject2 = jSONObject != null ? jSONObject.optJSONObject("paintFlags") : null;
        paintE.setUnderlineText(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("isUnderline", false) : false);
        paintE.setStrikeThruText(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("isStrikeThrough", false) : false);
        paintE.setLetterSpacing(jSONObject != null ? (float) jSONObject.optDouble("letterSpacing", 0.0d) : 0.0f);
        return paintE;
    }

    public static File d() {
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        Context applicationContext = activityM != null ? activityM.getApplicationContext() : null;
        if (applicationContext == null) {
            return null;
        }
        File file = new File(applicationContext.getFilesDir(), "sprig/session/bitmaps");
        file.mkdirs();
        return file;
    }

    public static String f(String str, Paint paint, float f2) {
        float fMeasureText = paint.measureText("...");
        if (f2 <= fMeasureText) {
            return "...";
        }
        int length = str.length();
        while (length > 0 && paint.measureText(str.substring(0, length)) + fMeasureText > f2) {
            length--;
        }
        return length < str.length() ? str.substring(0, length).concat("...") : str;
    }

    public static String g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has("color")) {
            return jSONObject.optString("color");
        }
        if (jSONObject.has("solidColor")) {
            return jSONObject.optString("solidColor");
        }
        if (jSONObject.has("colors")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("colors");
            if (jSONArrayOptJSONArray != null) {
                return jSONArrayOptJSONArray.optString(0);
            }
            return null;
        }
        if (jSONObject.has("baseLayer")) {
            return g(jSONObject.optJSONObject("baseLayer"));
        }
        if (jSONObject.has("innerDrawable")) {
            return g(jSONObject.optJSONObject("innerDrawable"));
        }
        if (jSONObject.has("topLayer")) {
            return g(jSONObject.optJSONObject("topLayer"));
        }
        if (jSONObject.has("currentState")) {
            return g(jSONObject.optJSONObject("currentState"));
        }
        return null;
    }

    public static void h(Canvas canvas, RectF rectF, float f2, JSONObject jSONObject, Paint paint) {
        if (jSONObject != null) {
            Path path = new Path();
            path.addRoundRect(rectF, new float[]{(float) jSONObject.optDouble("topLeft", 0.0d), (float) jSONObject.optDouble("topLeft", 0.0d), (float) jSONObject.optDouble("topRight", 0.0d), (float) jSONObject.optDouble("topRight", 0.0d), (float) jSONObject.optDouble("bottomRight", 0.0d), (float) jSONObject.optDouble("bottomRight", 0.0d), (float) jSONObject.optDouble("bottomLeft", 0.0d), (float) jSONObject.optDouble("bottomLeft", 0.0d)}, Path.Direction.CW);
            canvas.drawPath(path, paint);
        } else if (f2 > 0.0f) {
            canvas.drawRoundRect(rectF, f2, f2, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0222 A[PHI: r6
  0x0222: PHI (r6v18 float) = (r6v15 float), (r6v20 float) binds: [B:107:0x0234, B:102:0x0220] A[DONT_GENERATE, DONT_INLINE]] */
    public static void i(Canvas canvas, String str, Paint paint, RectF rectF, String str2, String str3, JSONObject jSONObject) {
        float f2;
        float fCenterY;
        float f3;
        Iterator it;
        List listC;
        StringBuilder sb;
        String string;
        StringBuilder sb2;
        int i;
        int i2 = 0;
        paint.setTextAlign((str3.equals("center") || StringsKt.L(str2, "center_horizontal", false)) ? Paint.Align.CENTER : (str3.equals("text_end") || str3.equals("view_end") || StringsKt.L(str2, "right", false)) ? Paint.Align.RIGHT : Paint.Align.LEFT);
        Paint.Align textAlign = paint.getTextAlign();
        int i3 = textAlign == null ? -1 : kk30.a[textAlign.ordinal()];
        float fCenterX = i3 != 1 ? i3 != 2 ? rectF.left : rectF.right : rectF.centerX();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f4 = fontMetrics.descent - fontMetrics.ascent;
        float f5 = 0.0f;
        float fOptDouble = jSONObject != null ? (float) jSONObject.optDouble("lineSpacingExtra", 0.0d) : 0.0f;
        int iOptInt = jSONObject != null ? jSONObject.optInt("maxLines", Integer.MAX_VALUE) : Integer.MAX_VALUE;
        int i4 = iOptInt > 0 ? iOptInt : Integer.MAX_VALUE;
        float fWidth = rectF.width();
        ArrayList<String> arrayList = new ArrayList();
        int i5 = 6;
        Iterator it2 = StringsKt__StringsKt.split$default(str, new String[]{"\n"}, false, 0, 6, null).iterator();
        loop0: while (true) {
            if (!it2.hasNext()) {
                f2 = f4;
                break;
            }
            String str4 = (String) it2.next();
            if (str4.length() == 0) {
                listC = a.c("");
                it = it2;
                f2 = f4;
            } else if (fWidth <= f5 || paint.measureText(str4) <= fWidth) {
                it = it2;
                f2 = f4;
                listC = a.c(str4);
            } else {
                ArrayList arrayList2 = new ArrayList();
                StringBuilder sb3 = new StringBuilder();
                it = it2;
                String str5 = ServerSentEventKt.SPACE;
                f2 = f4;
                StringBuilder sb4 = sb3;
                for (Iterator it3 = StringsKt__StringsKt.split$default(str4, new String[]{ServerSentEventKt.SPACE}, false, i2, i5, null).iterator(); it3.hasNext(); it3 = it3) {
                    String str6 = (String) it3.next();
                    if (sb4.length() == 0) {
                        string = str6;
                        sb = sb4;
                    } else {
                        StringBuilder sb5 = new StringBuilder();
                        sb = sb4;
                        sb5.append((Object) sb);
                        sb5.append(str5);
                        sb5.append(str6);
                        string = sb5.toString();
                    }
                    if (paint.measureText(string) <= fWidth) {
                        sb4 = new StringBuilder(string);
                    } else {
                        if (paint.measureText(str6) > fWidth) {
                            if (sb.length() > 0) {
                                arrayList2.add(sb.toString());
                            }
                            sb2 = new StringBuilder();
                            int length = str6.length();
                            int i6 = 0;
                            while (i6 < length) {
                                int i7 = length;
                                char cCharAt = str6.charAt(i6);
                                if (sb2.length() > 0) {
                                    i = i6;
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append((Object) sb2);
                                    sb6.append(cCharAt);
                                    if (paint.measureText(sb6.toString()) > fWidth) {
                                        arrayList2.add(sb2.toString());
                                        sb2 = new StringBuilder();
                                    }
                                } else {
                                    i = i6;
                                }
                                sb2.append(cCharAt);
                                i6 = i + 1;
                                length = i7;
                            }
                        } else {
                            arrayList2.add(sb.toString());
                            sb2 = new StringBuilder(str6);
                        }
                        str5 = str5;
                        sb4 = sb2;
                    }
                }
                StringBuilder sb7 = sb4;
                if (sb7.length() > 0) {
                    arrayList2.add(sb7.toString());
                }
                listC = arrayList2.isEmpty() ? a.c(str4) : arrayList2;
            }
            Iterator it4 = listC.iterator();
            while (it4.hasNext()) {
                arrayList.add((String) it4.next());
                if (arrayList.size() >= i4) {
                    break loop0;
                }
            }
            it2 = it;
            f4 = f2;
            i2 = 0;
            f5 = 0.0f;
            i5 = 6;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        float size = arrayList.size() * f2;
        int size2 = arrayList.size() - 1;
        if (size2 < 0) {
            size2 = 0;
        }
        float f6 = (size2 * fOptDouble) + size;
        if (StringsKt.L(str2, "center_vertical", false)) {
            fCenterY = rectF.centerY() - (f6 / 2.0f);
            f3 = rectF.top;
            if (fCenterY < f3) {
                fCenterY = f3;
            }
        } else if (StringsKt.L(str2, "bottom", false)) {
            fCenterY = rectF.bottom - f6;
            f3 = rectF.top;
            if (fCenterY < f3) {
                fCenterY = f3;
            }
        } else {
            fCenterY = rectF.top;
        }
        float f7 = fCenterY - fontMetrics.ascent;
        canvas.save();
        canvas.clipRect(rectF);
        for (String strF : arrayList) {
            if (fontMetrics.ascent + f7 >= rectF.bottom) {
                break;
            }
            float fMeasureText = paint.measureText(strF);
            strF.getClass();
            if (fMeasureText > fWidth) {
                strF = f(strF, paint, fWidth);
            }
            canvas.drawText(strF, fCenterX, f7, paint);
            f7 += f2 + fOptDouble;
        }
        canvas.restore();
    }

    public static void j(Canvas canvas, JSONObject jSONObject, float f2, float f3, float f4, float f5) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("color", "");
        strOptString.getClass();
        int length = strOptString.length();
        int color = d;
        if (length > 0) {
            try {
                color = Color.parseColor(strOptString);
            } catch (Exception unused) {
            }
        }
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f2, f3, f4 + f2, f5 + f3, paint);
    }

    public static void k(Canvas canvas, JSONObject jSONObject, float f2, boolean z, Function0 function0) {
        JSONObject jSONObjectOptJSONObject;
        boolean z2;
        float f3;
        float f4;
        if (jSONObject.optBoolean("visible", true)) {
            float fOptDouble = (float) jSONObject.optDouble("alpha", 1.0d);
            if (fOptDouble > 0.0f && (jSONObjectOptJSONObject = jSONObject.optJSONObject("frame")) != null) {
                float fOptInt = jSONObjectOptJSONObject.optInt("x", 0);
                float fOptInt2 = jSONObjectOptJSONObject.optInt("y", 0);
                float fOptInt3 = jSONObjectOptJSONObject.optInt("width", 0);
                float fOptInt4 = jSONObjectOptJSONObject.optInt("height", 0);
                if (fOptInt3 <= 0.0f || fOptInt4 <= 0.0f) {
                    return;
                }
                RectF rectF = new RectF(fOptInt, fOptInt2, fOptInt3 + fOptInt, fOptInt4 + fOptInt2);
                canvas.save();
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transform");
                if (jSONObjectOptJSONObject2 == null) {
                    f3 = fOptDouble;
                    z2 = true;
                } else {
                    float fOptDouble2 = (float) jSONObjectOptJSONObject2.optDouble("pivotX", rectF.width() / 2.0f);
                    float fOptDouble3 = (float) jSONObjectOptJSONObject2.optDouble("pivotY", rectF.height() / 2.0f);
                    float f5 = rectF.left + fOptDouble2;
                    float f6 = rectF.top + fOptDouble3;
                    z2 = true;
                    float fOptDouble4 = (float) jSONObjectOptJSONObject2.optDouble("translationX", 0.0d);
                    float fOptDouble5 = (float) jSONObjectOptJSONObject2.optDouble("translationY", 0.0d);
                    float fOptDouble6 = (float) jSONObjectOptJSONObject2.optDouble("rotation", 0.0d);
                    f3 = fOptDouble;
                    float fOptDouble7 = (float) jSONObjectOptJSONObject2.optDouble("scaleX", 1.0d);
                    float fOptDouble8 = (float) jSONObjectOptJSONObject2.optDouble("scaleY", 1.0d);
                    if (fOptDouble4 != 0.0f || fOptDouble5 != 0.0f) {
                        canvas.translate(fOptDouble4, fOptDouble5);
                    }
                    if (fOptDouble6 != 0.0f) {
                        canvas.rotate(fOptDouble6, f5, f6);
                    }
                    if (fOptDouble7 != 1.0f || fOptDouble8 != 1.0f) {
                        canvas.scale(fOptDouble7, fOptDouble8, f5, f6);
                    }
                }
                if (jSONObject.optBoolean("redacted", false)) {
                    if (jSONObject.optBoolean("surveyPlaceholder", false)) {
                        Paint paintE = n830.e(z2);
                        int i = (int) (255.0f * f3);
                        paintE.setColor(Color.argb(i, 255, 197, 102));
                        paintE.setStyle(Paint.Style.FILL);
                        canvas.drawRect(rectF, paintE);
                        Paint paint = new Paint();
                        paint.setAntiAlias(z2);
                        paint.setColor(Color.argb(i, 210, 214, 220));
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(2.0f);
                        canvas.drawRect(rectF, paint);
                        Paint paint2 = new Paint();
                        paint2.setAntiAlias(true);
                        paint2.setColor(Color.argb(i, 47, 46, 44));
                        paint2.setTextSize(40.0f);
                        paint2.setFakeBoldText(true);
                        paint2.setTextAlign(Paint.Align.CENTER);
                        canvas.drawText("Sprig Survey", rectF.centerX(), rectF.centerY() - ((paint2.ascent() + paint2.descent()) / 2.0f), paint2);
                    } else {
                        Paint paint3 = new Paint();
                        paint3.setColor(-16777216);
                        paint3.setAlpha((int) (255.0f * f3));
                        paint3.setStyle(Paint.Style.FILL);
                        canvas.drawRect(rectF, paint3);
                    }
                    f4 = f2;
                } else {
                    f4 = f2;
                    q(canvas, jSONObject, rectF, f3, f4);
                }
                function0.invoke();
                if (z) {
                    canvas.clipRect(rectF);
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MapboxMap.QFE_CHILDREN);
                if (jSONArrayOptJSONArray != null) {
                    boolean zOptBoolean = jSONObject.optBoolean("clipChildren", true);
                    int length = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i2);
                        if (jSONObjectOptJSONObject3 != null) {
                            k(canvas, jSONObjectOptJSONObject3, f4, zOptBoolean, function0);
                        }
                    }
                }
                canvas.restore();
            }
        }
    }

    public static float l(JSONObject jSONObject) {
        Iterator it = iz4.j("baseLayer", "innerDrawable", "topLayer", "currentState").iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject((String) it.next());
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("cornerRadius", 0.0d);
                if (fOptDouble > 0.0f) {
                    return fOptDouble;
                }
                float fL = l(jSONObjectOptJSONObject);
                if (fL > 0.0f) {
                    return fL;
                }
            }
        }
        return (float) jSONObject.optDouble("cornerRadius", 0.0d);
    }

    public static Pair m(JSONObject jSONObject) {
        Pair pairM;
        int iOptInt = jSONObject.optInt("strokeWidth", 0);
        Object objOpt = jSONObject.opt("strokeColor");
        String str = objOpt instanceof String ? (String) objOpt : null;
        if (iOptInt > 0 && str != null) {
            return new Pair(Integer.valueOf(iOptInt), str);
        }
        Iterator it = iz4.j("baseLayer", "innerDrawable", "topLayer", "currentState").iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject((String) it.next());
            if (jSONObjectOptJSONObject != null && (pairM = m(jSONObjectOptJSONObject)) != null) {
                return pairM;
            }
        }
        return null;
    }

    public static void n(Canvas canvas, JSONObject jSONObject, RectF rectF, float f2) {
        Bitmap bitmapB;
        Object objOpt = jSONObject.opt("imageData");
        String str = objOpt instanceof String ? (String) objOpt : null;
        if (str == null || str.length() == 0 || (bitmapB = b(str)) == null) {
            Paint paintE = n830.e(true);
            paintE.setColor(Color.argb((int) (f2 * 100.0f), 150, 150, 150));
            paintE.setStyle(Paint.Style.FILL);
            canvas.drawRect(rectF, paintE);
            return;
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setAlpha((int) (f2 * 255.0f));
        canvas.drawBitmap(bitmapB, (Rect) null, rectF, paint);
        bitmapB.recycle();
    }

    public static String o(JSONObject jSONObject) {
        String strO;
        if (Intrinsics.f(jSONObject.optString(LinkHeader.Parameters.Type, ""), "input")) {
            String strOptString = jSONObject.optString(ContentType.Text.TYPE, "");
            strOptString.getClass();
            if (strOptString.length() > 0) {
                return strOptString;
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MapboxMap.QFE_CHILDREN);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (strO = o(jSONObjectOptJSONObject)) != null && strO.length() != 0) {
                return strO;
            }
        }
        return null;
    }

    public static void p() {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        File fileD = d();
        int length = (fileD == null || (fileArrListFiles2 = fileD.listFiles()) == null) ? 0 : fileArrListFiles2.length;
        File fileD2 = d();
        if (fileD2 != null && (fileArrListFiles = fileD2.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        if (length > 0) {
            si30 si30Var = si30.a;
            si30.c(d6e.h(length, "[WireframeRenderer] Cleared bitmap directory - deleted ", " file(s)"), null, 0, 6);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x004c  */
    /* JADX WARN: Code duplicated, block: B:126:0x034d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0382  */
    /* JADX WARN: Code duplicated, block: B:135:0x038a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0390  */
    /* JADX WARN: Code duplicated, block: B:138:0x0393  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:147:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:149:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:153:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:154:0x03db  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:159:0x0458  */
    /* JADX WARN: Code duplicated, block: B:162:0x047c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0492  */
    /* JADX WARN: Code duplicated, block: B:166:0x0499  */
    /* JADX WARN: Code duplicated, block: B:168:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:171:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:173:0x04be  */
    /* JADX WARN: Code duplicated, block: B:178:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:181:0x04da  */
    /* JADX WARN: Code duplicated, block: B:182:0x04df  */
    /* JADX WARN: Code duplicated, block: B:184:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:185:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:188:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:189:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:191:0x050a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0524  */
    /* JADX WARN: Code duplicated, block: B:197:0x0543  */
    /* JADX WARN: Code duplicated, block: B:198:0x055a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0564  */
    /* JADX WARN: Code duplicated, block: B:202:0x056c  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:296:0x0711 A[PHI: r2 r4 r5 r13
  0x0711: PHI (r2v90 java.lang.String) = (r2v83 java.lang.String), (r2v92 java.lang.String) binds: [B:295:0x070f, B:246:0x0663] A[DONT_GENERATE, DONT_INLINE]
  0x0711: PHI (r4v81 java.lang.String) = (r4v72 java.lang.String), (r4v83 java.lang.String) binds: [B:295:0x070f, B:246:0x0663] A[DONT_GENERATE, DONT_INLINE]
  0x0711: PHI (r5v63 java.lang.String) = (r5v58 java.lang.String), (r5v65 java.lang.String) binds: [B:295:0x070f, B:246:0x0663] A[DONT_GENERATE, DONT_INLINE]
  0x0711: PHI (r13v31 java.lang.String) = (r13v26 java.lang.String), (r13v32 java.lang.String) binds: [B:295:0x070f, B:246:0x0663] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:298:0x0714  */
    /* JADX WARN: Code duplicated, block: B:299:0x0721  */
    /* JADX WARN: Code duplicated, block: B:301:0x0725  */
    /* JADX WARN: Code duplicated, block: B:304:0x0737  */
    /* JADX WARN: Code duplicated, block: B:307:0x0740  */
    /* JADX WARN: Code duplicated, block: B:308:0x075b  */
    /* JADX WARN: Code duplicated, block: B:310:0x075f  */
    /* JADX WARN: Code duplicated, block: B:311:0x0761 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:318:0x0774  */
    /* JADX WARN: Code duplicated, block: B:319:0x0778  */
    /* JADX WARN: Code duplicated, block: B:322:0x078f  */
    /* JADX WARN: Code duplicated, block: B:323:0x0798  */
    /* JADX WARN: Code duplicated, block: B:325:0x079e  */
    /* JADX WARN: Code duplicated, block: B:326:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:328:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:329:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:331:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:332:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:334:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:335:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:373:0x0892  */
    /* JADX WARN: Code duplicated, block: B:414:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:472:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:473:0x0c5a  */
    /* JADX WARN: Code duplicated, block: B:561:0x0e74  */
    /* JADX WARN: Code duplicated, block: B:564:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0660, code lost:
    
        if (r10.equals("color") == false) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0699, code lost:
    
        if (r4.length() < 2) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x06a2, code lost:
    
        if (r10.equals(r26) == false) goto L270;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v133 */
    /* JADX WARN: Type inference failed for: r2v134 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void q(android.graphics.Canvas r51, org.json.JSONObject r52, android.graphics.RectF r53, float r54, float r55) {
        /*
            Method dump skipped, instruction units count: 3734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk30.q(android.graphics.Canvas, org.json.JSONObject, android.graphics.RectF, float, float):void");
    }

    public static void r(Canvas canvas, JSONObject jSONObject, RectF rectF, float f2, float f3) {
        RectF rectF2;
        JSONArray jSONArray;
        JSONObject jSONObjectOptJSONObject;
        String strOptString = jSONObject.optString("boxBackgroundMode", "outline");
        int iOptInt = jSONObject.optInt("boxStrokeWidth", (int) (1.0f * f3));
        String strOptString2 = jSONObject.optString("boxStrokeColor", "#808080");
        String strOptString3 = jSONObject.optString("boxBackgroundColor", "#00000000");
        float fOptDouble = (float) jSONObject.optDouble("boxCornerRadius", ((double) f3) * 4.0d);
        String strOptString4 = jSONObject.optString("inputHint", "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MapboxMap.QFE_CHILDREN);
        if (jSONArrayOptJSONArray == null) {
            rectF2 = rectF;
            break;
        }
        int length = jSONArrayOptJSONArray.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                rectF2 = rectF;
                break;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject2 == null) {
                jSONArray = jSONArrayOptJSONArray;
            } else {
                String strOptString5 = jSONObjectOptJSONObject2.optString("className");
                strOptString5.getClass();
                jSONArray = jSONArrayOptJSONArray;
                if ((StringsKt.L(strOptString5, "FrameLayout", false) || StringsKt.L(strOptString5, "EditText", false)) && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("frame")) != null) {
                    rectF2 = new RectF(jSONObjectOptJSONObject.optInt("x", (int) rectF.left), jSONObjectOptJSONObject.optInt("y", (int) rectF.top), jSONObjectOptJSONObject.optInt("width", (int) rectF.width()) + jSONObjectOptJSONObject.optInt("x", 0), jSONObjectOptJSONObject.optInt("height", (int) rectF.height()) + jSONObjectOptJSONObject.optInt("y", 0));
                    break;
                }
            }
            i++;
            jSONArrayOptJSONArray = jSONArray;
        }
        if (!Intrinsics.f(strOptString, "outline")) {
            if (Intrinsics.f(strOptString, "filled")) {
                Paint paintE = n830.e(true);
                paintE.setStyle(Paint.Style.FILL);
                strOptString3.getClass();
                paintE.setColor(a(strOptString3, f2));
                canvas.drawRoundRect(rectF2, fOptDouble, fOptDouble, paintE);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(iOptInt);
                strOptString2.getClass();
                paint.setColor(a(strOptString2, f2));
                float f4 = rectF2.left;
                float f5 = rectF2.bottom;
                canvas.drawLine(f4, f5, rectF2.right, f5, paint);
                return;
            }
            return;
        }
        Paint paintE2 = n830.e(true);
        paintE2.setStyle(Paint.Style.STROKE);
        paintE2.setStrokeWidth(iOptInt);
        strOptString2.getClass();
        paintE2.setColor(a(strOptString2, f2));
        canvas.drawRoundRect(rectF2, fOptDouble, fOptDouble, paintE2);
        strOptString4.getClass();
        if (strOptString4.length() > 0) {
            String strO = o(jSONObject);
            if (strO == null || strO.length() == 0) {
                Paint paintE3 = n830.e(true);
                paintE3.setTextSize(16.0f * f3);
                paintE3.setColor(a(strOptString2, f2));
                float f6 = (12.0f * f3) + rectF2.left;
                Paint.FontMetrics fontMetrics = paintE3.getFontMetrics();
                canvas.drawText(strOptString4, f6, rectF2.centerY() - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paintE3);
                return;
            }
            Paint paintE4 = n830.e(true);
            float f7 = f3 * 12.0f;
            paintE4.setTextSize(f7);
            paintE4.setColor(a(strOptString2, f2));
            float f8 = f7 + rectF2.left;
            float textSize = (paintE4.getTextSize() / 2.0f) + rectF2.top;
            float fMeasureText = paintE4.measureText(strOptString4);
            Paint paint2 = new Paint();
            paint2.setColor(-1);
            paint2.setStyle(Paint.Style.FILL);
            float f9 = 4.0f * f3;
            canvas.drawRect(f8 - f9, textSize - paintE4.getTextSize(), fMeasureText + f8 + f9, f9 + textSize, paint2);
            canvas.drawText(strOptString4, f8, textSize, paintE4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:192:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:194:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:196:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:197:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d6 A[LOOP:5: B:190:0x03bb->B:200:0x03d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x03dd A[EDGE_INSN: B:224:0x03dd->B:202:0x03dd BREAK  A[LOOP:5: B:190:0x03bb->B:200:0x03d6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x03db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e5  */
    public static void s(Canvas canvas, JSONObject jSONObject, RectF rectF, float f2, float f3) {
        String str;
        String str2;
        RectF rectF2;
        String str3;
        String str4;
        String str5;
        String str6;
        Paint paint;
        RectF rectF3;
        float f4;
        float f5;
        float fCenterY;
        Paint.FontMetrics fontMetrics;
        int i;
        int color;
        int i2;
        int i3;
        int i4;
        int color2;
        JSONArray jSONArray;
        String str7;
        String strOptString = jSONObject.optString(ContentType.Text.TYPE, "");
        String strOptString2 = jSONObject.optString("hint", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("compoundDrawables");
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("padding", 0) : 0;
        String str8 = "left";
        String strOptString3 = null;
        if (jSONObjectOptJSONObject == null) {
            str2 = strOptString;
            str3 = "";
            str = strOptString2;
            str4 = "padding";
            str8 = "left";
            str5 = "style";
            rectF2 = rectF;
        } else {
            str = strOptString2;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("style");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("padding") : null;
            str2 = strOptString;
            str3 = "";
            str4 = "padding";
            str5 = "style";
            rectF2 = new RectF(rectF.left + (jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("left", 0) : 0), rectF.top + (jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("top", 0) : 0), rectF.right - (jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("right", 0) : 0), rectF.bottom - (jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("bottom", 0) : 0));
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("left");
            if (jSONObjectOptJSONObject4 != null) {
                float fOptInt = jSONObjectOptJSONObject4.optInt("width", 0);
                float fOptInt2 = jSONObjectOptJSONObject4.optInt("height", 0);
                if (fOptInt > 0.0f && fOptInt2 > 0.0f) {
                    float fCenterY2 = rectF.centerY() - (fOptInt2 / 2.0f);
                    float f6 = rectF2.left;
                    n(canvas, jSONObjectOptJSONObject4, new RectF(f6, fCenterY2, f6 + fOptInt, fCenterY2 + fOptInt2), f2);
                    rectF2.left = fOptInt + iOptInt + rectF2.left;
                }
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("right");
            if (jSONObjectOptJSONObject5 != null) {
                float fOptInt3 = jSONObjectOptJSONObject5.optInt("width", 0);
                float fOptInt4 = jSONObjectOptJSONObject5.optInt("height", 0);
                if (fOptInt3 > 0.0f && fOptInt4 > 0.0f) {
                    float fCenterY3 = rectF.centerY() - (fOptInt4 / 2.0f);
                    float f7 = rectF2.right;
                    n(canvas, jSONObjectOptJSONObject5, new RectF(f7 - fOptInt3, fCenterY3, f7, fCenterY3 + fOptInt4), f2);
                    rectF2.right -= fOptInt3 + iOptInt;
                }
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("top");
            if (jSONObjectOptJSONObject6 != null) {
                float fOptInt5 = jSONObjectOptJSONObject6.optInt("width", 0);
                float fOptInt6 = jSONObjectOptJSONObject6.optInt("height", 0);
                if (fOptInt5 > 0.0f && fOptInt6 > 0.0f) {
                    float fCenterX = rectF.centerX() - (fOptInt5 / 2.0f);
                    float f8 = rectF2.top;
                    n(canvas, jSONObjectOptJSONObject6, new RectF(fCenterX, f8, fOptInt5 + fCenterX, f8 + fOptInt6), f2);
                    rectF2.top = fOptInt6 + iOptInt + rectF2.top;
                }
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject.optJSONObject("bottom");
            if (jSONObjectOptJSONObject7 != null) {
                float fOptInt7 = jSONObjectOptJSONObject7.optInt("width", 0);
                float fOptInt8 = jSONObjectOptJSONObject7.optInt("height", 0);
                if (fOptInt7 > 0.0f && fOptInt8 > 0.0f) {
                    float fCenterX2 = rectF.centerX() - (fOptInt7 / 2.0f);
                    float f9 = rectF2.bottom;
                    n(canvas, jSONObjectOptJSONObject7, new RectF(fCenterX2, f9 - fOptInt8, fOptInt7 + fCenterX2, f9), f2);
                    rectF2.bottom -= fOptInt8 + iOptInt;
                }
            }
        }
        str2.getClass();
        if (str2.length() == 0) {
            str.getClass();
            if (str.length() == 0) {
                return;
            }
        }
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("typography");
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("textAppearance");
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("textLayout");
        if (jSONObjectOptJSONObject != null) {
            str6 = str8;
        } else {
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject(str5);
            JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject11 != null ? jSONObjectOptJSONObject11.optJSONObject(str4) : null;
            str6 = str8;
            rectF2 = new RectF(rectF2.left + (jSONObjectOptJSONObject12 != null ? jSONObjectOptJSONObject12.optInt(str6, 0) : 0), rectF2.top + (jSONObjectOptJSONObject12 != null ? jSONObjectOptJSONObject12.optInt("top", 0) : 0), rectF2.right - (jSONObjectOptJSONObject12 != null ? jSONObjectOptJSONObject12.optInt("right", 0) : 0), rectF2.bottom - (jSONObjectOptJSONObject12 != null ? jSONObjectOptJSONObject12.optInt("bottom", 0) : 0));
        }
        String strOptString4 = jSONObjectOptJSONObject10 != null ? jSONObjectOptJSONObject10.optString("gravity", str6) : null;
        String str9 = strOptString4 == null ? str6 : strOptString4;
        String strOptString5 = jSONObjectOptJSONObject10 != null ? jSONObjectOptJSONObject10.optString("textAlignment", "gravity") : null;
        String str10 = strOptString5 != null ? strOptString5 : "gravity";
        if (str2.length() == 0) {
            Paint paintC = c(jSONObjectOptJSONObject8, jSONObjectOptJSONObject9, f2, f3);
            if (jSONObjectOptJSONObject9 != null) {
                str7 = str3;
                strOptString3 = jSONObjectOptJSONObject9.optString("hintTextColor", str7);
            } else {
                str7 = str3;
            }
            if (strOptString3 != null) {
                str7 = strOptString3;
            }
            paintC.setColor(str7.length() > 0 ? a(str7, f2) : a("#61000000", f2));
            str.getClass();
            i(canvas, str, paintC, rectF2, str9, str10, jSONObjectOptJSONObject10);
            return;
        }
        String str11 = str9;
        String str12 = str3;
        Paint paintC2 = c(jSONObjectOptJSONObject8, jSONObjectOptJSONObject9, f2, f3);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("textRuns");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            paint = paintC2;
            rectF3 = rectF2;
        } else {
            boolean z = str10.equals("center") || StringsKt.L(str11, "center_horizontal", false);
            boolean z2 = str10.equals("text_end") || str10.equals("view_end") || StringsKt.L(str11, "right", false);
            if (!z && !z2) {
                int length = str2.length();
                if (length == 0) {
                    return;
                }
                int[] iArr = new int[length];
                for (int i5 = 0; i5 < length; i5++) {
                    iArr[i5] = paintC2.getColor();
                }
                int length2 = jSONArrayOptJSONArray.length();
                int i6 = 0;
                while (i6 < length2) {
                    JSONObject jSONObjectOptJSONObject13 = jSONArrayOptJSONArray.optJSONObject(i6);
                    if (jSONObjectOptJSONObject13 == null) {
                        jSONArray = jSONArrayOptJSONArray;
                    } else {
                        int iOptInt2 = jSONObjectOptJSONObject13.optInt("start", -1);
                        jSONArray = jSONArrayOptJSONArray;
                        int iOptInt3 = jSONObjectOptJSONObject13.optInt("end", -1);
                        String strOptString6 = jSONObjectOptJSONObject13.optString("color", str12);
                        if (iOptInt2 >= 0 && iOptInt3 <= length && iOptInt2 < iOptInt3) {
                            strOptString6.getClass();
                            if (strOptString6.length() != 0) {
                                int iA = a(strOptString6, f2);
                                while (iOptInt2 < iOptInt3) {
                                    iArr[iOptInt2] = iA;
                                    iOptInt2++;
                                }
                            }
                        }
                    }
                    i6++;
                    jSONArrayOptJSONArray = jSONArray;
                }
                Paint paint2 = new Paint(paintC2);
                paint2.setTextAlign(Paint.Align.LEFT);
                Paint.FontMetrics fontMetrics2 = paint2.getFontMetrics();
                float f10 = fontMetrics2.descent - fontMetrics2.ascent;
                if (StringsKt.L(str11, "center_vertical", false)) {
                    fCenterY = rectF2.centerY() - ((fontMetrics2.descent + fontMetrics2.ascent) / 2.0f);
                } else {
                    if (StringsKt.L(str11, "bottom", false)) {
                        f4 = rectF2.bottom;
                        f5 = fontMetrics2.descent;
                    } else {
                        f4 = rectF2.top;
                        f5 = fontMetrics2.ascent;
                    }
                    fCenterY = f4 - f5;
                }
                int iOptInt4 = jSONObjectOptJSONObject10 != null ? jSONObjectOptJSONObject10.optInt("maxLines", Integer.MAX_VALUE) : Integer.MAX_VALUE;
                float fOptDouble = jSONObjectOptJSONObject10 != null ? (float) jSONObjectOptJSONObject10.optDouble("lineSpacingExtra", 0.0d) : 0.0f;
                Iterator it = StringsKt__StringsKt.split$default(str2, new String[]{"\n"}, false, 0, 6, null).iterator();
                float f11 = fCenterY;
                int i7 = 0;
                int length3 = 0;
                while (it.hasNext()) {
                    String str13 = (String) it.next();
                    if (i7 >= iOptInt4) {
                        return;
                    }
                    Iterator it2 = it;
                    if (fontMetrics2.descent + f11 <= rectF2.bottom) {
                        float fMeasureText = rectF2.left;
                        fontMetrics = fontMetrics2;
                        int i8 = 0;
                        while (i8 < str13.length() && fMeasureText < rectF2.right) {
                            int i9 = length3 + i8;
                            if (i9 >= 0) {
                                i = length;
                                if (i9 <= i - 1) {
                                    color = iArr[i9];
                                }
                                i2 = i8 + 1;
                                RectF rectF4 = rectF2;
                                while (true) {
                                    if (i2 < str13.length()) {
                                        i3 = i7;
                                        break;
                                    }
                                    i4 = length3 + i2;
                                    if (i4 >= 0) {
                                        i3 = i7;
                                        if (i4 <= i - 1) {
                                            color2 = iArr[i4];
                                        }
                                        if (color2 == color) {
                                            break;
                                        }
                                        i2++;
                                        i7 = i3;
                                    } else {
                                        i3 = i7;
                                    }
                                    color2 = paintC2.getColor();
                                    if (color2 == color) {
                                        break;
                                        break;
                                    } else {
                                        i2++;
                                        i7 = i3;
                                    }
                                }
                                String strSubstring = str13.substring(i8, i2);
                                paint2.setColor(color);
                                canvas.drawText(strSubstring, fMeasureText, f11, paint2);
                                fMeasureText += paint2.measureText(strSubstring);
                                i8 = i2;
                                rectF2 = rectF4;
                                i7 = i3;
                                length = i;
                            } else {
                                i = length;
                            }
                            color = paintC2.getColor();
                            i2 = i8 + 1;
                            RectF rectF5 = rectF2;
                            while (true) {
                                if (i2 < str13.length()) {
                                    i3 = i7;
                                    break;
                                    break;
                                }
                                i4 = length3 + i2;
                                if (i4 >= 0) {
                                    i3 = i7;
                                    if (i4 <= i - 1) {
                                        color2 = iArr[i4];
                                    }
                                    if (color2 == color) {
                                        break;
                                        break;
                                    } else {
                                        i2++;
                                        i7 = i3;
                                    }
                                } else {
                                    i3 = i7;
                                }
                                color2 = paintC2.getColor();
                                if (color2 == color) {
                                    break;
                                    break;
                                } else {
                                    i2++;
                                    i7 = i3;
                                }
                            }
                            String strSubstring2 = str13.substring(i8, i2);
                            paint2.setColor(color);
                            canvas.drawText(strSubstring2, fMeasureText, f11, paint2);
                            fMeasureText += paint2.measureText(strSubstring2);
                            i8 = i2;
                            rectF2 = rectF5;
                            i7 = i3;
                            length = i;
                        }
                    } else {
                        fontMetrics = fontMetrics2;
                    }
                    int i10 = length;
                    RectF rectF6 = rectF2;
                    int i11 = i7;
                    length3 += str13.length() + 1;
                    f11 += f10 + fOptDouble;
                    i7 = i11 + 1;
                    it = it2;
                    fontMetrics2 = fontMetrics;
                    length = i10;
                    rectF2 = rectF6;
                }
                return;
            }
            paint = paintC2;
            rectF3 = rectF2;
        }
        i(canvas, str2, paint, rectF3, str11, str10, jSONObjectOptJSONObject10);
    }

    public static void t(Canvas canvas, JSONObject jSONObject, RectF rectF, float f2, float f3) {
        Typeface typefaceCreate;
        String strOptString = jSONObject.optString(ContentType.Text.TYPE, "");
        strOptString.getClass();
        if (strOptString.length() == 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("typography");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("textAppearance");
        Paint paintE = n830.e(true);
        paintE.setAlpha((int) (255.0f * f2));
        paintE.setTextSize(jSONObjectOptJSONObject != null ? (float) jSONObjectOptJSONObject.optDouble("textSize", ((double) f3) * 14.0d) : f3 * 14.0f);
        String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("textColor", "#000000") : null;
        paintE.setColor(a(strOptString2 != null ? strOptString2 : "#000000", f2));
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("typeface") : null;
        boolean zOptBoolean = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optBoolean("isBold", false) : false;
        boolean zOptBoolean2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optBoolean("isItalic", false) : false;
        if (zOptBoolean && zOptBoolean2) {
            typefaceCreate = Typeface.create(Typeface.DEFAULT, 3);
        } else if (zOptBoolean) {
            typefaceCreate = Typeface.create(Typeface.DEFAULT, 1);
        } else {
            typefaceCreate = zOptBoolean2 ? Typeface.create(Typeface.DEFAULT, 2) : Typeface.DEFAULT;
        }
        paintE.setTypeface(typefaceCreate);
        paintE.setTextAlign(Paint.Align.LEFT);
        Paint.FontMetrics fontMetrics = paintE.getFontMetrics();
        float fCenterY = rectF.centerY() - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
        float fWidth = rectF.width();
        if (paintE.measureText(strOptString) > fWidth) {
            strOptString = f(strOptString, paintE, fWidth);
        }
        canvas.drawText(strOptString, rectF.left, fCenterY, paintE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7 A[Catch: Exception -> 0x0040, TRY_LEAVE, TryCatch #1 {Exception -> 0x0040, blocks: (B:12:0x003b, B:30:0x00a3, B:32:0x00a7, B:34:0x00d5, B:40:0x00e3, B:41:0x00e6, B:42:0x00e7, B:38:0x00e1, B:33:0x00ce), top: B:56:0x003b, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7 A[Catch: Exception -> 0x0040, TRY_LEAVE, TryCatch #1 {Exception -> 0x0040, blocks: (B:12:0x003b, B:30:0x00a3, B:32:0x00a7, B:34:0x00d5, B:40:0x00e3, B:41:0x00e6, B:42:0x00e7, B:38:0x00e1, B:33:0x00ce), top: B:56:0x003b, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009c -> B:30:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.util.List r18, java.io.File r19, int r20, int r21, defpackage.yk6 r22) {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk30.e(java.util.List, java.io.File, int, int, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0211  */
    public final Bitmap u(JSONObject jSONObject, int i, int i2) {
        String strOptString;
        Canvas canvas;
        float f2;
        float f3;
        int iIntValue;
        String strOptString2;
        Integer numValueOf;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("display");
        if (jSONObjectOptJSONObject == null) {
            si30 si30Var = si30.a;
            si30.c("[WireframeRenderer] Missing 'display' object in snapshot", ezw.WARNING, 0, 4);
            return null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rootView");
        if (jSONObjectOptJSONObject2 == null) {
            si30 si30Var2 = si30.a;
            si30.c("[WireframeRenderer] Missing 'rootView' object in snapshot", ezw.WARNING, 0, 4);
            return null;
        }
        float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("density", 1.0d);
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("frame");
        if (jSONObjectOptJSONObject3 == null) {
            si30 si30Var3 = si30.a;
            si30.c("[WireframeRenderer] Missing 'frame' object in rootView", ezw.WARNING, 0, 4);
            return null;
        }
        int iOptInt = jSONObjectOptJSONObject3.optInt("width", 0);
        int iOptInt2 = jSONObjectOptJSONObject3.optInt("height", 0);
        if (iOptInt <= 0 || iOptInt2 <= 0) {
            si30 si30Var4 = si30.a;
            si30.c(d6e.l("[WireframeRenderer] Invalid frame dimensions: ", iOptInt, iOptInt2, "x"), ezw.WARNING, 0, 4);
            return null;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("systemBars");
        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("statusBar") : null;
        JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("navigationBar") : null;
        int iOptInt3 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optInt("height", 0) : 0;
        int iOptInt4 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optInt("height", 0) : 0;
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("toolbar");
        if (jSONObjectOptJSONObject7 == null || (strOptString = jSONObjectOptJSONObject7.optString(LinkHeader.Parameters.Title, "")) == null || strOptString.length() <= 0) {
            strOptString = null;
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject6;
        float f4 = (i - iOptInt) / 2.0f;
        JSONObject jSONObject3 = jSONObjectOptJSONObject5;
        float f5 = (i2 - ((iOptInt3 + iOptInt2) + iOptInt4)) / 2.0f;
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            canvas2.drawColor(c);
            float f6 = iOptInt3;
            float f7 = f5 + f6;
            float f8 = iOptInt;
            float f9 = iOptInt2;
            String str = strOptString;
            float f10 = f7 + f9;
            RectF rectF = new RectF(f4, f7, f4 + f8, f10);
            Paint paint = new Paint();
            paint.setColor(-1);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            canvas2.drawRect(rectF, paint);
            if (iOptInt3 > 0) {
                canvas = canvas2;
                f2 = f4;
                j(canvas, jSONObject3, f2, f5, f8, f6);
            } else {
                canvas = canvas2;
                f2 = f4;
            }
            if (iOptInt4 > 0) {
                j(canvas, jSONObject2, f2, f10, f8, iOptInt4);
            }
            float f11 = f8;
            canvas.save();
            canvas.translate(f2, f7);
            canvas.clipRect(0.0f, 0.0f, f11, f9);
            k(canvas, jSONObjectOptJSONObject2, fOptDouble, true, new zb10(new cls(), HttpConstants.CR));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("modals");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                si30 si30Var5 = si30.a;
                si30.c(d6e.h(jSONArrayOptJSONArray.length(), "[WireframeRenderer] Rendering ", " modal(s) on top"), ezw.DEBUG, 0, 4);
                Paint paint2 = new Paint();
                paint2.setColor(Color.argb(128, 0, 0, 0));
                paint2.setStyle(style);
                canvas.drawRect(0.0f, 0.0f, f11, f9, paint2);
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray.optJSONObject(i3);
                    JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject8 != null ? jSONObjectOptJSONObject8.optJSONObject("rootView") : null;
                    if (jSONObjectOptJSONObject9 != null) {
                        k(canvas, jSONObjectOptJSONObject9, fOptDouble, true, xh30.j);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("touches");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                int i4 = 0;
                while (i4 < length2) {
                    JSONObject jSONObjectOptJSONObject10 = jSONArrayOptJSONArray2.optJSONObject(i4);
                    if (jSONObjectOptJSONObject10 == null) {
                        f3 = f11;
                    } else {
                        f3 = f11;
                        double dOptDouble = jSONObjectOptJSONObject10.optDouble("x", Double.NaN);
                        double dOptDouble2 = jSONObjectOptJSONObject10.optDouble("y", Double.NaN);
                        if (!Double.isNaN(dOptDouble) && !Double.isNaN(dOptDouble2)) {
                            canvas.drawCircle(((float) dOptDouble) + 16.0f, ((float) dOptDouble2) + 16.0f, 32.0f * fOptDouble, this.b);
                        }
                    }
                    i4++;
                    f11 = f3;
                }
            }
            float f12 = f11;
            if (str != null) {
                if (jSONObjectOptJSONObject7 == null || (strOptString2 = jSONObjectOptJSONObject7.optString("textColor", "")) == null) {
                    iIntValue = f;
                } else {
                    if (strOptString2.length() <= 0) {
                        strOptString2 = null;
                    }
                    if (strOptString2 != null) {
                        try {
                            numValueOf = Integer.valueOf(Color.parseColor(strOptString2));
                        } catch (Exception unused) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = f;
                        }
                    } else {
                        iIntValue = f;
                    }
                }
                Paint paint3 = new Paint();
                paint3.setColor(iIntValue);
                paint3.setTextSize(20.0f * fOptDouble);
                paint3.setAntiAlias(true);
                paint3.setTypeface(Typeface.DEFAULT_BOLD);
                Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                float f13 = fontMetrics.descent;
                float f14 = fontMetrics.ascent;
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, f12, 160.0f);
                canvas.drawText(str, fOptDouble * 16.0f, ((160.0f - (f13 - f14)) / 2.0f) - f14, paint3);
                canvas.restore();
            }
            canvas.restore();
            return bitmapCreateBitmap;
        } catch (Exception e2) {
            si30 si30Var6 = si30.a;
            si30.c(rr4.l("[WireframeRenderer] Failed to create bitmap: ", e2.getMessage()), ezw.ERROR, 0, 4);
            return null;
        }
    }
}
