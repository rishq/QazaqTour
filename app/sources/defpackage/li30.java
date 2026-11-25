package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.util.Base64;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapboxMap;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class li30 {
    public static final v2y a = myh.b(xh30.i);
    public static final v2y b = myh.b(qp.L);

    public static final Bitmap a(ImageView imageView, Drawable drawable, int i, int i2) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (i <= 0) {
            i = imageView.getWidth();
        }
        if (i2 <= 0) {
            i2 = imageView.getHeight();
        }
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(drawable.getBounds());
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(canvas);
        drawable.setBounds(rect);
        return bitmapCreateBitmap;
    }

    public static final Integer b(int i, Context context) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.resourceId;
        return i2 != 0 ? Integer.valueOf(context.getColor(i2)) : Integer.valueOf(typedValue.data);
    }

    public static final Integer c(View view, String str) {
        try {
            Object objInvoke = view.getClass().getMethod(str, null).invoke(view, null);
            ColorStateList colorStateList = objInvoke instanceof ColorStateList ? (ColorStateList) objInvoke : null;
            if (colorStateList != null) {
                return Integer.valueOf(colorStateList.getDefaultColor());
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final Integer d(CompoundButton compoundButton) {
        ColorStateList buttonTintList = compoundButton.getButtonTintList();
        if (buttonTintList != null) {
            return Integer.valueOf(buttonTintList.getColorForState(new int[]{R.attr.state_enabled, R.attr.state_checked}, buttonTintList.getDefaultColor()));
        }
        Context context = compoundButton.getContext();
        context.getClass();
        Integer numB = b(com.qazaqtour.qazaqtour.R.attr.colorControlActivated, context);
        if (numB != null) {
            return numB;
        }
        Context context2 = compoundButton.getContext();
        context2.getClass();
        return b(R.attr.colorControlActivated, context2);
    }

    public static final String e(int i) {
        return String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
    }

    public static final String f(Bitmap bitmap, Drawable drawable, ej30 ej30Var) {
        Pair pair;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = ej30Var.a;
        if (width > i || height > i) {
            float fMax = i / Math.max(width, height);
            int i2 = (int) (width * fMax);
            if (i2 < 1) {
                i2 = 1;
            }
            Integer numValueOf = Integer.valueOf(i2);
            int i3 = (int) (height * fMax);
            if (i3 < 1) {
                i3 = 1;
            }
            pair = new Pair(numValueOf, Integer.valueOf(i3));
        } else {
            pair = new Pair(Integer.valueOf(width), Integer.valueOf(height));
        }
        int iIntValue = ((Number) pair.b).intValue();
        int iIntValue2 = ((Number) pair.c).intValue();
        Bitmap bitmapCreateScaledBitmap = (iIntValue == width && iIntValue2 == height) ? bitmap : Bitmap.createScaledBitmap(bitmap, iIntValue, iIntValue2, true);
        bitmapCreateScaledBitmap.getClass();
        boolean zHasAlpha = bitmapCreateScaledBitmap.hasAlpha();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (zHasAlpha) {
            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        } else {
            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, ej30Var.b, byteArrayOutputStream);
        }
        if (bitmapCreateScaledBitmap != bitmap && !(drawable instanceof BitmapDrawable)) {
            bitmapCreateScaledBitmap.recycle();
        }
        if (!(drawable instanceof BitmapDrawable)) {
            bitmap.recycle();
        }
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public static final String g(ImageView imageView, ej30 ej30Var) {
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int width = intrinsicWidth > 0 ? intrinsicWidth : imageView.getWidth();
        int height = intrinsicHeight > 0 ? intrinsicHeight : imageView.getHeight();
        int i = ej30Var.c;
        if (width < i && height < i) {
            return null;
        }
        if (imageView.getWidth() < i && imageView.getHeight() < i) {
            return null;
        }
        try {
            Bitmap bitmapA = a(imageView, drawable, intrinsicWidth, intrinsicHeight);
            if (bitmapA != null && !bitmapA.isRecycled()) {
                return f(bitmapA, drawable, ej30Var);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final List h(ViewGroup viewGroup) {
        Method method;
        int iIntValue;
        int childCount = viewGroup.getChildCount();
        if (childCount == 0) {
            return y9a.b;
        }
        int[] iArr = null;
        if (childCount >= 2) {
            try {
                Method method2 = (Method) a.getValue();
                Object objInvoke = method2 != null ? method2.invoke(viewGroup, null) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (bool != null && bool.booleanValue() && (method = (Method) b.getValue()) != null) {
                    boolean[] zArr = new boolean[childCount];
                    int[] iArr2 = new int[childCount];
                    int i = 0;
                    while (true) {
                        if (i >= childCount) {
                            iArr = iArr2;
                            break;
                        }
                        Object objInvoke2 = method.invoke(viewGroup, Integer.valueOf(childCount), Integer.valueOf(i));
                        Integer num = objInvoke2 instanceof Integer ? (Integer) objInvoke2 : null;
                        if (num == null || (iIntValue = num.intValue()) < 0 || iIntValue >= childCount || zArr[iIntValue]) {
                            break;
                        }
                        zArr[iIntValue] = true;
                        iArr2[i] = iIntValue;
                        i++;
                    }
                }
            } catch (Exception unused) {
            }
        }
        ArrayList arrayList = new ArrayList(childCount);
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(iArr != null ? iArr[i2] : i2);
            if (childAt != null) {
                arrayList.add(childAt);
            }
        }
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((View) it.next()).getZ() != 0.0f) {
                return CollectionsKt.B0(arrayList, new lsw((byte) 29));
            }
        }
        return arrayList;
    }

    public static final JSONObject i(Activity activity) throws JSONException {
        Window window;
        boolean z;
        boolean z2;
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        View decorView = window.getDecorView();
        decorView.getClass();
        JSONObject jSONObject = new JSONObject();
        int i = Build.VERSION.SDK_INT;
        boolean z3 = false;
        if (i < 30) {
            WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
            if (rootWindowInsets != null) {
                int systemWindowInsetTop = rootWindowInsets.getSystemWindowInsetTop();
                if (systemWindowInsetTop > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", systemWindowInsetTop);
                    jSONObject2.put("color", e(window.getStatusBarColor()));
                    jSONObject2.put("isLightContent", (decorView.getWindowSystemUiVisibility() & 8192) != 0);
                    Unit unit = Unit.a;
                    jSONObject.put("statusBar", jSONObject2);
                    z = true;
                } else {
                    z = false;
                }
                int systemWindowInsetBottom = rootWindowInsets.getSystemWindowInsetBottom();
                if (systemWindowInsetBottom > 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("height", systemWindowInsetBottom);
                    jSONObject3.put("color", e(window.getNavigationBarColor()));
                    jSONObject3.put("isLightContent", false);
                    Unit unit2 = Unit.a;
                    jSONObject.put("navigationBar", jSONObject3);
                    z3 = true;
                } else {
                    z3 = z;
                }
            }
        } else if (i >= 30) {
            WindowInsets rootWindowInsets2 = decorView.getRootWindowInsets();
            Insets insets = rootWindowInsets2 != null ? rootWindowInsets2.getInsets(WindowInsets.Type.statusBars()) : null;
            if (insets == null || insets.top <= 0) {
                z2 = false;
            } else {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("height", insets.top);
                jSONObject4.put("color", e(window.getStatusBarColor()));
                jSONObject4.put("isLightContent", (decorView.getWindowSystemUiVisibility() & 8192) != 0);
                Unit unit3 = Unit.a;
                jSONObject.put("statusBar", jSONObject4);
                z2 = true;
            }
            WindowInsets rootWindowInsets3 = decorView.getRootWindowInsets();
            Insets insets2 = rootWindowInsets3 != null ? rootWindowInsets3.getInsets(WindowInsets.Type.navigationBars()) : null;
            if (insets2 == null || insets2.bottom <= 0) {
                z3 = z2;
            } else {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("height", insets2.bottom);
                jSONObject5.put("color", e(window.getNavigationBarColor()));
                jSONObject5.put("isLightContent", (decorView.getWindowSystemUiVisibility() & 16) != 0);
                Unit unit4 = Unit.a;
                jSONObject.put("navigationBar", jSONObject5);
                z3 = true;
            }
        }
        if (z3) {
            return jSONObject;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:147:0x0335  */
    /* JADX WARN: Code duplicated, block: B:152:0x0351 A[Catch: Exception -> 0x035c, TryCatch #4 {Exception -> 0x035c, blocks: (B:150:0x033e, B:152:0x0351, B:155:0x0357), top: B:524:0x033e }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0354  */
    /* JADX WARN: Code duplicated, block: B:155:0x0357 A[Catch: Exception -> 0x035c, TRY_LEAVE, TryCatch #4 {Exception -> 0x035c, blocks: (B:150:0x033e, B:152:0x0351, B:155:0x0357), top: B:524:0x033e }] */
    /* JADX WARN: Code duplicated, block: B:157:0x035c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0376 A[Catch: Exception -> 0x0382, TryCatch #12 {Exception -> 0x0382, blocks: (B:158:0x035d, B:160:0x0376, B:162:0x037e, B:166:0x0386, B:167:0x03a0), top: B:540:0x035d }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0386 A[Catch: Exception -> 0x0382, TryCatch #12 {Exception -> 0x0382, blocks: (B:158:0x035d, B:160:0x0376, B:162:0x037e, B:166:0x0386, B:167:0x03a0), top: B:540:0x035d }] */
    /* JADX WARN: Code duplicated, block: B:172:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:174:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:178:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:181:0x0401 A[Catch: Exception -> 0x041a, TryCatch #6 {Exception -> 0x041a, blocks: (B:179:0x03f0, B:181:0x0401, B:184:0x0407, B:187:0x0413), top: B:528:0x03f0 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0404  */
    /* JADX WARN: Code duplicated, block: B:184:0x0407 A[Catch: Exception -> 0x041a, TryCatch #6 {Exception -> 0x041a, blocks: (B:179:0x03f0, B:181:0x0401, B:184:0x0407, B:187:0x0413), top: B:528:0x03f0 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0410  */
    /* JADX WARN: Code duplicated, block: B:187:0x0413 A[Catch: Exception -> 0x041a, TRY_LEAVE, TryCatch #6 {Exception -> 0x041a, blocks: (B:179:0x03f0, B:181:0x0401, B:184:0x0407, B:187:0x0413), top: B:528:0x03f0 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0420  */
    /* JADX WARN: Code duplicated, block: B:196:0x0440  */
    /* JADX WARN: Code duplicated, block: B:202:0x0452  */
    /* JADX WARN: Code duplicated, block: B:205:0x0484  */
    /* JADX WARN: Code duplicated, block: B:207:0x048a  */
    /* JADX WARN: Code duplicated, block: B:211:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:226:0x0508  */
    /* JADX WARN: Code duplicated, block: B:229:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:231:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:235:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:239:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:241:0x060e  */
    /* JADX WARN: Code duplicated, block: B:243:0x0618  */
    /* JADX WARN: Code duplicated, block: B:245:0x062d  */
    /* JADX WARN: Code duplicated, block: B:249:0x0642  */
    /* JADX WARN: Code duplicated, block: B:252:0x064d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0674  */
    /* JADX WARN: Code duplicated, block: B:256:0x0688  */
    /* JADX WARN: Code duplicated, block: B:259:0x0691  */
    /* JADX WARN: Code duplicated, block: B:262:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:266:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:267:0x06fc A[Catch: Exception -> 0x07f9, TRY_LEAVE, TryCatch #8 {Exception -> 0x07f9, blocks: (B:264:0x06e7, B:267:0x06fc, B:310:0x0797), top: B:532:0x06e7 }] */
    /* JADX WARN: Code duplicated, block: B:270:0x0714 A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x071a  */
    /* JADX WARN: Code duplicated, block: B:276:0x072a A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:277:0x072d  */
    /* JADX WARN: Code duplicated, block: B:280:0x073d A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x0740  */
    /* JADX WARN: Code duplicated, block: B:284:0x0750 A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0753  */
    /* JADX WARN: Code duplicated, block: B:287:0x0756 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x0760 A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:294:0x0769 A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x076e  */
    /* JADX WARN: Code duplicated, block: B:298:0x0774 A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x0779  */
    /* JADX WARN: Code duplicated, block: B:302:0x077f A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x0784  */
    /* JADX WARN: Code duplicated, block: B:306:0x078a A[Catch: Exception -> 0x0717, TryCatch #1 {Exception -> 0x0717, blocks: (B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790), top: B:517:0x0705, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:307:0x078f  */
    /* JADX WARN: Code duplicated, block: B:315:0x07c0 A[Catch: Exception -> 0x07c4, TryCatch #9 {Exception -> 0x07c4, blocks: (B:313:0x07b1, B:315:0x07c0, B:320:0x07c9), top: B:534:0x07b1, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:318:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:320:0x07c9 A[Catch: Exception -> 0x07c4, TRY_LEAVE, TryCatch #9 {Exception -> 0x07c4, blocks: (B:313:0x07b1, B:315:0x07c0, B:320:0x07c9), top: B:534:0x07b1, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:323:0x07eb A[Catch: Exception -> 0x07f7, TryCatch #0 {Exception -> 0x07f7, blocks: (B:323:0x07eb, B:325:0x07f1, B:322:0x07d3, B:312:0x07a3, B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790, B:313:0x07b1, B:315:0x07c0, B:320:0x07c9), top: B:517:0x0705, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:325:0x07f1 A[Catch: Exception -> 0x07f7, TRY_LEAVE, TryCatch #0 {Exception -> 0x07f7, blocks: (B:323:0x07eb, B:325:0x07f1, B:322:0x07d3, B:312:0x07a3, B:268:0x0705, B:270:0x0714, B:274:0x071b, B:276:0x072a, B:278:0x072e, B:280:0x073d, B:282:0x0741, B:284:0x0750, B:292:0x0760, B:294:0x0769, B:296:0x076f, B:298:0x0774, B:300:0x077a, B:302:0x077f, B:304:0x0785, B:306:0x078a, B:308:0x0790, B:313:0x07b1, B:315:0x07c0, B:320:0x07c9), top: B:517:0x0705, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:334:0x0824  */
    /* JADX WARN: Code duplicated, block: B:336:0x082b  */
    /* JADX WARN: Code duplicated, block: B:339:0x0831  */
    /* JADX WARN: Code duplicated, block: B:342:0x083c  */
    /* JADX WARN: Code duplicated, block: B:345:0x084e  */
    /* JADX WARN: Code duplicated, block: B:347:0x0857  */
    /* JADX WARN: Code duplicated, block: B:350:0x0860  */
    /* JADX WARN: Code duplicated, block: B:356:0x087c  */
    /* JADX WARN: Code duplicated, block: B:358:0x0883 A[LOOP:1: B:357:0x0881->B:358:0x0883, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:362:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:364:0x08c7 A[LOOP:3: B:363:0x08c5->B:364:0x08c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:368:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:370:0x08db  */
    /* JADX WARN: Code duplicated, block: B:377:0x090d  */
    /* JADX WARN: Code duplicated, block: B:380:0x0919  */
    /* JADX WARN: Code duplicated, block: B:382:0x091c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:389:0x0935  */
    /* JADX WARN: Code duplicated, block: B:392:0x097b  */
    /* JADX WARN: Code duplicated, block: B:394:0x0986  */
    /* JADX WARN: Code duplicated, block: B:403:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:405:0x09a4  */
    /* JADX WARN: Code duplicated, block: B:407:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:409:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:411:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:412:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:415:0x09de  */
    /* JADX WARN: Code duplicated, block: B:417:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:419:0x09fd  */
    /* JADX WARN: Code duplicated, block: B:420:0x0a03  */
    /* JADX WARN: Code duplicated, block: B:422:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:424:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:426:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:429:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:432:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:434:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:436:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:438:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:441:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:443:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:446:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:450:0x0ad3  */
    /* JADX WARN: Code duplicated, block: B:453:0x0ae6  */
    /* JADX WARN: Code duplicated, block: B:456:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:459:0x0b47 A[Catch: Exception -> 0x0ba1, TRY_LEAVE, TryCatch #13 {Exception -> 0x0ba1, blocks: (B:457:0x0b36, B:459:0x0b47, B:476:0x0b7e, B:460:0x0b4d, B:462:0x0b60, B:467:0x0b68, B:474:0x0b79, B:473:0x0b75), top: B:542:0x0b36, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:462:0x0b60 A[Catch: Exception -> 0x0b63, TryCatch #11 {Exception -> 0x0b63, blocks: (B:460:0x0b4d, B:462:0x0b60, B:467:0x0b68, B:474:0x0b79, B:473:0x0b75), top: B:538:0x0b4d, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:465:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:467:0x0b68 A[Catch: Exception -> 0x0b63, TryCatch #11 {Exception -> 0x0b63, blocks: (B:460:0x0b4d, B:462:0x0b60, B:467:0x0b68, B:474:0x0b79, B:473:0x0b75), top: B:538:0x0b4d, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:472:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:473:0x0b75 A[Catch: Exception -> 0x0b63, TryCatch #11 {Exception -> 0x0b63, blocks: (B:460:0x0b4d, B:462:0x0b60, B:467:0x0b68, B:474:0x0b79, B:473:0x0b75), top: B:538:0x0b4d, outer: #13 }] */
    /* JADX WARN: Code duplicated, block: B:491:0x0bc1  */
    /* JADX WARN: Code duplicated, block: B:493:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:495:0x0bd0  */
    /* JADX WARN: Code duplicated, block: B:499:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:510:0x0c21  */
    /* JADX WARN: Code duplicated, block: B:524:0x033e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:545:0x0bf4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:550:0x0be2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:0x041d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x041a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x015b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    /* JADX WARN: Code duplicated, block: B:70:0x018d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0191  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cc A[LOOP:6: B:78:0x01ca->B:79:0x01cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0216  */
    /* JADX WARN: Code duplicated, block: B:94:0x023d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0244  */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x01bd, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v23, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v14 */
    /* JADX WARN: Type inference failed for: r30v15 */
    /* JADX WARN: Type inference failed for: r30v16 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r30v8 */
    /* JADX WARN: Type inference failed for: r30v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r6v36, types: [boolean] */
    public static final JSONObject j(View view, int[] iArr, ej30 ej30Var) throws JSONException {
        int[] iArr2;
        char c;
        String str;
        ?? r6;
        boolean zC0;
        JSONObject jSONObject;
        Drawable background;
        boolean z;
        boolean zM;
        Object obj;
        String str2;
        String str3;
        String str4;
        ?? r30;
        String name;
        int iIntValue;
        Float fT;
        Pair pairR;
        JSONObject jSONObject2;
        Object objInvoke;
        Integer num;
        JSONObject jSONObject3;
        String[] strArr;
        int i;
        Integer numValueOf;
        Object objInvoke2;
        ColorStateList colorStateList;
        ?? r31;
        LayerDrawable layerDrawable;
        int i2;
        ?? r32;
        Integer num2;
        Pair pair;
        Integer numU;
        int[] colors;
        float cornerRadius;
        int shape;
        String str5;
        JSONArray jSONArray;
        int i3;
        String str6;
        boolean z2;
        ?? r2;
        String str7;
        String str8;
        String str9;
        View view2;
        String str10;
        String str11;
        ej30 ej30Var2;
        String str12;
        String str13;
        boolean z3;
        ProgressBar progressBar;
        JSONObject jSONObject4;
        ColorStateList progressTintList;
        ColorStateList progressBackgroundTintList;
        ColorStateList thumbTintList;
        ImageView imageView;
        JSONObject jSONObject5;
        boolean z4;
        Drawable drawable;
        String strG;
        TextView textView;
        String string;
        JSONObject jSONObject6;
        CharSequence text;
        int length;
        Spanned spanned;
        ForegroundColorSpan[] foregroundColorSpanArr;
        int[] iArr3;
        int i4;
        Iterator it;
        JSONArray jSONArray2;
        int i5;
        String str14;
        int i6;
        int iD;
        int iD2;
        int foregroundColor;
        String strOptString;
        CharSequence hint;
        String string2;
        JSONObject jSONObjectOptJSONObject;
        CharSequence text2;
        Button button;
        String string3;
        Class<?> cls;
        JSONObject jSONObject7;
        Object objInvoke3;
        Integer num3;
        Object objInvoke4;
        Integer num4;
        Object objInvoke5;
        Integer num5;
        Object objInvoke6;
        Integer num6;
        Object objInvoke7;
        Integer num7;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        CharSequence text3;
        JSONObject jSONObject8;
        Integer numD;
        String string4;
        CharSequence text4;
        String str15;
        String str16;
        boolean z5;
        ViewGroup viewGroup;
        JSONArray jSONArray3;
        Object objInvoke8;
        CharSequence charSequence;
        String string5;
        JSONObject jSONObject9;
        Integer numC;
        Integer numC2;
        JSONObject jSONObject10;
        Integer numD2;
        String string6;
        CharSequence text5;
        JSONObject jSONObjectOptJSONObject2;
        ?? jSONObject11 = new JSONObject();
        if (iArr == null) {
            int[] iArr4 = new int[2];
            view.getLocationInWindow(iArr4);
            iArr2 = iArr4;
        } else {
            iArr2 = iArr;
        }
        int[] iArr5 = new int[2];
        Object parent = view.getParent();
        if (parent instanceof View) {
            int[] iArr6 = new int[2];
            View view3 = (View) parent;
            view3.getLocationInWindow(iArr6);
            iArr5[0] = (view.getLeft() + iArr6[0]) - view3.getScrollX();
            iArr5[1] = (view.getTop() + iArr6[1]) - view3.getScrollY();
        } else {
            view.getLocationInWindow(iArr5);
        }
        String str17 = "switch";
        try {
            if (view instanceof WebView) {
                str = "webview";
            } else {
                if (!(view instanceof EditText)) {
                    if (!(view instanceof CheckBox)) {
                        if (view instanceof RadioButton) {
                            c = 1;
                        } else {
                            if (!(view instanceof Button)) {
                                if (!(view instanceof Switch)) {
                                    if (view instanceof SeekBar) {
                                        c = 1;
                                        str = "slider";
                                    } else if (view instanceof ProgressBar) {
                                        c = 1;
                                        str = "progress";
                                    } else if (view instanceof ImageView) {
                                        str = ContentType.Image.TYPE;
                                    } else if (view instanceof TextView) {
                                        c = 1;
                                        str = ContentType.Text.TYPE;
                                    } else if (view instanceof CardView) {
                                        str = "card";
                                    } else if (view instanceof ViewGroup) {
                                        str = "container";
                                    } else {
                                        c = 1;
                                        String lowerCase = view.getClass().getName().toLowerCase(Locale.ROOT);
                                        lowerCase.getClass();
                                        if (!StringsKt.L(lowerCase, "checkbox", false)) {
                                            if (!StringsKt.L(lowerCase, "radiobutton", false)) {
                                                if (!StringsKt.L(lowerCase, "switch", false)) {
                                                    str = StringsKt.L(lowerCase, "button", false) ? "button" : "view";
                                                }
                                            }
                                        }
                                    }
                                    jSONObject11.put(LinkHeader.Parameters.Type, str);
                                    jSONObject11.put("className", view.getClass().getSimpleName());
                                    jSONObject11.put("fullClassName", view.getClass().getName());
                                    JSONObject jSONObject12 = new JSONObject();
                                    jSONObject12.put("x", iArr5[0] - iArr2[0]);
                                    jSONObject12.put("y", iArr5[c] - iArr2[c]);
                                    jSONObject12.put("width", view.getWidth());
                                    jSONObject12.put("height", view.getHeight());
                                    Unit unit = Unit.a;
                                    jSONObject11.put("frame", jSONObject12);
                                    r6 = c;
                                    jSONObject11.put("visible", r6);
                                    jSONObject11.put("alpha", Float.valueOf(view.getAlpha()));
                                    zC0 = lwi.c0(view);
                                    jSONObject11.put("redacted", zC0);
                                    if (view instanceof nl30) {
                                        jSONObject11.put("surveyPlaceholder", r6);
                                    }
                                    jSONObject = new JSONObject();
                                    background = view.getBackground();
                                    int[] iArr7 = iArr2;
                                    if (background != null) {
                                        if (background instanceof ColorDrawable) {
                                            jSONObject3 = new JSONObject();
                                            jSONObject3.put(LinkHeader.Parameters.Type, "color");
                                            jSONObject3.put("color", e(((ColorDrawable) background).getColor()));
                                        } else if (background instanceof GradientDrawable) {
                                            GradientDrawable gradientDrawable = (GradientDrawable) background;
                                            jSONObject3 = new JSONObject();
                                            jSONObject3.put(LinkHeader.Parameters.Type, "gradient");
                                            colors = gradientDrawable.getColors();
                                            if (colors != null) {
                                                jSONArray = new JSONArray();
                                                for (int i7 : colors) {
                                                    jSONArray.put(e(i7));
                                                }
                                                Unit unit2 = Unit.a;
                                                jSONObject3.put("colors", jSONArray);
                                            }
                                            cornerRadius = gradientDrawable.getCornerRadius();
                                            if (cornerRadius > 0.0f) {
                                                jSONObject3.put("cornerRadius", Float.valueOf(cornerRadius));
                                            }
                                            shape = gradientDrawable.getShape();
                                            str5 = "rectangle";
                                            if (shape != 0 && shape == 1) {
                                                str5 = "oval";
                                            }
                                            jSONObject3.put("shape", str5);
                                            r30 = jSONObject11;
                                            z = zC0;
                                            str3 = "color";
                                            str4 = ContentType.Text.TYPE;
                                            str2 = "progress";
                                            obj = "slider";
                                        } else {
                                            str17 = "switch";
                                            String name2 = background.getClass().getName();
                                            z = zC0;
                                            zM = c.m(name2, "ReactViewBackgroundDrawable", false);
                                            obj = "slider";
                                            str2 = "progress";
                                            str3 = "color";
                                            str4 = ContentType.Text.TYPE;
                                            if (!zM || c.m(name2, "CSSBackgroundDrawable", false)) {
                                                r30 = jSONObject11;
                                                name = background.getClass().getName();
                                                if (!c.m(name, "ReactViewBackgroundDrawable", false) || c.m(name, "CSSBackgroundDrawable", false)) {
                                                    try {
                                                        objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                                        if (objInvoke instanceof Integer) {
                                                            num = (Integer) objInvoke;
                                                        } else {
                                                            num = null;
                                                        }
                                                        if (num != null) {
                                                            iIntValue = num.intValue();
                                                        } else {
                                                            iIntValue = 0;
                                                        }
                                                    } catch (Exception unused) {
                                                    }
                                                    try {
                                                        fT = t(background);
                                                        pairR = r(background);
                                                        jSONObject2 = new JSONObject();
                                                        jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                                        jSONObject2.put("solidColor", e(iIntValue));
                                                        if (fT != null && fT.floatValue() > 0.0f) {
                                                            jSONObject2.put("cornerRadius", fT);
                                                        }
                                                        if (pairR != null) {
                                                            jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                                            jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                                        }
                                                        jSONObject2.put("isReactBackground", true);
                                                    } catch (Exception e) {
                                                        si30 si30Var = si30.a;
                                                        si30.c("WIREFRAME CAPTURE ERROR (react bg): " + e, ezw.ERROR, 0, 4);
                                                        jSONObject2 = null;
                                                    }
                                                } else {
                                                    jSONObject2 = null;
                                                }
                                                jSONObject3 = jSONObject2;
                                            } else {
                                                if (c.m(name2, "CompositeBackgroundDrawable", false) && (background instanceof LayerDrawable)) {
                                                    LayerDrawable layerDrawable2 = (LayerDrawable) background;
                                                    int numberOfLayers = layerDrawable2.getNumberOfLayers();
                                                    int i8 = 0;
                                                    Pair pair2 = null;
                                                    Integer num8 = null;
                                                    ?? r3 = jSONObject11;
                                                    while (i8 < numberOfLayers) {
                                                        int i9 = numberOfLayers;
                                                        Drawable drawable2 = layerDrawable2.getDrawable(i8);
                                                        if (drawable2 == null) {
                                                            layerDrawable = layerDrawable2;
                                                            r32 = r3;
                                                            i2 = i8;
                                                        } else {
                                                            layerDrawable = layerDrawable2;
                                                            String name3 = drawable2.getClass().getName();
                                                            i2 = i8;
                                                            r32 = r3;
                                                            if (c.m(name3, ".BackgroundDrawable", false)) {
                                                                try {
                                                                    Object objInvoke9 = drawable2.getClass().getMethod("getBackgroundColor", null).invoke(drawable2, null);
                                                                    num2 = objInvoke9 instanceof Integer ? (Integer) objInvoke9 : null;
                                                                } catch (Exception unused2) {
                                                                }
                                                                num8 = num2;
                                                            } else if (c.m(name3, ".BorderDrawable", false)) {
                                                                try {
                                                                    Float fV = v(drawable2);
                                                                    if (fV != null) {
                                                                        float fFloatValue = fV.floatValue();
                                                                        if (fFloatValue <= 0.0f || (numU = u(drawable2)) == null || Color.alpha(numU.intValue()) == 0) {
                                                                            pair = null;
                                                                        } else {
                                                                            pair = new Pair(Integer.valueOf((int) fFloatValue), numU);
                                                                        }
                                                                    } else {
                                                                        pair = null;
                                                                    }
                                                                } catch (Exception unused3) {
                                                                }
                                                                pair2 = pair;
                                                            }
                                                        }
                                                        i8 = i2 + 1;
                                                        numberOfLayers = i9;
                                                        layerDrawable2 = layerDrawable;
                                                        r3 = r32;
                                                    }
                                                    r31 = r3;
                                                    if (num8 != null || pair2 != null) {
                                                        try {
                                                            jSONObject3 = new JSONObject();
                                                            jSONObject3.put(LinkHeader.Parameters.Type, "gradient");
                                                            jSONObject3.put("solidColor", e(num8 != null ? num8.intValue() : 0));
                                                            if (pair2 != null) {
                                                                jSONObject3.put("strokeWidth", ((Number) pair2.b).intValue());
                                                                jSONObject3.put("strokeColor", e(((Number) pair2.c).intValue()));
                                                            }
                                                            jSONObject3.put("isReactBackground", true);
                                                            r30 = r31;
                                                        } catch (Exception unused4) {
                                                            jSONObject3 = null;
                                                            r30 = r31;
                                                        }
                                                    }
                                                } else {
                                                    r31 = jSONObject11;
                                                }
                                                jSONObject3 = null;
                                                r30 = r31;
                                            }
                                            if (jSONObject3 == null) {
                                                jSONObject3 = new JSONObject();
                                                jSONObject3.put(LinkHeader.Parameters.Type, "drawable");
                                                jSONObject3.put("drawableClass", background.getClass().getSimpleName());
                                                if (background instanceof RippleDrawable) {
                                                    jSONObject3.put("isRipple", true);
                                                }
                                                strArr = new String[]{"getFillColor", "getTintList"};
                                                i = 0;
                                                while (true) {
                                                    if (i >= 2) {
                                                        numValueOf = null;
                                                        break;
                                                    }
                                                    try {
                                                        objInvoke2 = background.getClass().getMethod(strArr[i], null).invoke(background, null);
                                                        if (objInvoke2 instanceof ColorStateList) {
                                                            colorStateList = (ColorStateList) objInvoke2;
                                                        } else {
                                                            colorStateList = null;
                                                        }
                                                        if (colorStateList != null) {
                                                            numValueOf = Integer.valueOf(colorStateList.getDefaultColor());
                                                        } else {
                                                            numValueOf = null;
                                                        }
                                                        if (numValueOf == null && numValueOf.intValue() != 0) {
                                                            break;
                                                        }
                                                        i++;
                                                    } catch (Exception unused5) {
                                                    }
                                                }
                                                if (numValueOf != null) {
                                                    jSONObject3.put("tintColor", e(numValueOf.intValue()));
                                                }
                                            }
                                        }
                                        jSONObject.put("background", jSONObject3);
                                        str6 = "right";
                                        if (view.getPaddingLeft() == 0 || view.getPaddingTop() != 0 || view.getPaddingRight() != 0 || view.getPaddingBottom() != 0) {
                                            JSONObject jSONObject13 = new JSONObject();
                                            jSONObject13.put("left", view.getPaddingLeft());
                                            jSONObject13.put("top", view.getPaddingTop());
                                            jSONObject13.put("right", view.getPaddingRight());
                                            jSONObject13.put("bottom", view.getPaddingBottom());
                                            Unit unit3 = Unit.a;
                                            jSONObject.put("padding", jSONObject13);
                                        }
                                        z2 = view instanceof CardView;
                                        if (z2) {
                                            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                                            if (jSONObjectOptJSONObject2 == null) {
                                                jSONObjectOptJSONObject2 = new JSONObject();
                                            }
                                            jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                                            CardView cardView = (CardView) view;
                                            jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView.getCardBackgroundColor().getDefaultColor()));
                                            jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView.getRadius()));
                                            jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView.getCardElevation()));
                                            jSONObject.put("background", jSONObjectOptJSONObject2);
                                        }
                                        r2 = r30;
                                        r2.put("style", jSONObject);
                                        if (view.getTranslationX() == 0.0f || view.getTranslationY() != 0.0f || view.getTranslationZ() != 0.0f || view.getRotation() != 0.0f || view.getRotationX() != 0.0f || view.getRotationY() != 0.0f || view.getScaleX() != 1.0f || view.getScaleY() != 1.0f) {
                                            JSONObject jSONObject14 = new JSONObject();
                                            jSONObject14.put("translationX", Float.valueOf(view.getTranslationX()));
                                            jSONObject14.put("translationY", Float.valueOf(view.getTranslationY()));
                                            jSONObject14.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                            jSONObject14.put("rotation", Float.valueOf(view.getRotation()));
                                            jSONObject14.put("rotationX", Float.valueOf(view.getRotationX()));
                                            jSONObject14.put("rotationY", Float.valueOf(view.getRotationY()));
                                            jSONObject14.put("scaleX", Float.valueOf(view.getScaleX()));
                                            jSONObject14.put("scaleY", Float.valueOf(view.getScaleY()));
                                            jSONObject14.put("pivotX", Float.valueOf(view.getPivotX()));
                                            jSONObject14.put("pivotY", Float.valueOf(view.getPivotY()));
                                            r2.put("transform", jSONObject14);
                                        }
                                        if (view instanceof CheckBox) {
                                            CheckBox checkBox = (CheckBox) view;
                                            jSONObject10 = new JSONObject();
                                            jSONObject10.put("checked", checkBox.isChecked());
                                            numD2 = d(checkBox);
                                            if (numD2 != null) {
                                                jSONObject10.put("buttonTint", e(numD2.intValue()));
                                            }
                                            Unit unit4 = Unit.a;
                                            r2.put("checkboxInfo", jSONObject10);
                                            if (z && (text5 = checkBox.getText()) != null) {
                                                string6 = text5.toString();
                                            } else {
                                                string6 = null;
                                            }
                                            r2.put(str4, string6);
                                            JSONObject jSONObject15 = new JSONObject();
                                            jSONObject15.put("textColor", e(checkBox.getCurrentTextColor()));
                                            r2.put("textAppearance", jSONObject15);
                                            view2 = view;
                                            str13 = "thumbTint";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            str9 = "checked";
                                            str7 = "cardBackgroundColor";
                                            str10 = ".stackTrace";
                                            z3 = z;
                                            str12 = LinkHeader.Parameters.Type;
                                            ej30Var2 = ej30Var;
                                        } else {
                                            str7 = "cardBackgroundColor";
                                            str8 = str4;
                                            if (view instanceof RadioButton) {
                                                RadioButton radioButton = (RadioButton) view;
                                                jSONObject8 = new JSONObject();
                                                jSONObject8.put("checked", radioButton.isChecked());
                                                numD = d(radioButton);
                                                if (numD != null) {
                                                    jSONObject8.put("buttonTint", e(numD.intValue()));
                                                }
                                                Unit unit5 = Unit.a;
                                                r2.put("radioInfo", jSONObject8);
                                                if (z && (text4 = radioButton.getText()) != null) {
                                                    string4 = text4.toString();
                                                } else {
                                                    string4 = null;
                                                }
                                                r2.put(str8, string4);
                                                JSONObject jSONObject16 = new JSONObject();
                                                jSONObject16.put("textColor", e(radioButton.getCurrentTextColor()));
                                                r2.put("textAppearance", jSONObject16);
                                                ej30Var2 = ej30Var;
                                                view2 = view;
                                                str13 = "thumbTint";
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                str9 = "checked";
                                                str10 = ".stackTrace";
                                                z3 = z;
                                                str12 = LinkHeader.Parameters.Type;
                                            } else {
                                                str9 = "checked";
                                                if (view instanceof Button) {
                                                    button = (Button) view;
                                                    if (z && (text3 = button.getText()) != null) {
                                                        string3 = text3.toString();
                                                    } else {
                                                        string3 = null;
                                                    }
                                                    r2.put(str8, string3);
                                                    r2.put("typography", k(button));
                                                    JSONObject jSONObject17 = new JSONObject();
                                                    jSONObject17.put("textColor", e(button.getCurrentTextColor()));
                                                    Unit unit6 = Unit.a;
                                                    r2.put("textAppearance", jSONObject17);
                                                    JSONObject jSONObject18 = new JSONObject();
                                                    jSONObject18.put("gravity", p(button.getGravity()));
                                                    jSONObject18.put("textAlignment", q(button.getTextAlignment()));
                                                    jSONObject18.put("maxLines", button.getMaxLines());
                                                    r2.put("textLayout", jSONObject18);
                                                    try {
                                                        if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                                            cls = button.getClass();
                                                            jSONObject7 = new JSONObject();
                                                            try {
                                                                try {
                                                                    objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                                                    if (objInvoke4 instanceof Integer) {
                                                                        num4 = (Integer) objInvoke4;
                                                                    } else {
                                                                        num4 = null;
                                                                    }
                                                                    objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                                                    if (objInvoke5 instanceof Integer) {
                                                                        num5 = (Integer) objInvoke5;
                                                                    } else {
                                                                        num5 = null;
                                                                    }
                                                                    objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                                                    if (objInvoke6 instanceof Integer) {
                                                                        num6 = (Integer) objInvoke6;
                                                                    } else {
                                                                        num6 = null;
                                                                    }
                                                                    objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                                                    if (objInvoke7 instanceof Integer) {
                                                                        num7 = (Integer) objInvoke7;
                                                                    } else {
                                                                        num7 = null;
                                                                    }
                                                                    if (num4 == null || num5 != null || num6 != null || num7 != null) {
                                                                        JSONObject jSONObject19 = new JSONObject();
                                                                        if (num4 != null) {
                                                                            iIntValue2 = num4.intValue();
                                                                        } else {
                                                                            iIntValue2 = 0;
                                                                        }
                                                                        jSONObject19.put("left", iIntValue2);
                                                                        if (num5 != null) {
                                                                            iIntValue3 = num5.intValue();
                                                                        } else {
                                                                            iIntValue3 = 0;
                                                                        }
                                                                        jSONObject19.put("top", iIntValue3);
                                                                        if (num6 != null) {
                                                                            iIntValue4 = num6.intValue();
                                                                        } else {
                                                                            iIntValue4 = 0;
                                                                        }
                                                                        jSONObject19.put("right", iIntValue4);
                                                                        if (num7 != null) {
                                                                            iIntValue5 = num7.intValue();
                                                                        } else {
                                                                            iIntValue5 = 0;
                                                                        }
                                                                        jSONObject19.put("bottom", iIntValue5);
                                                                        jSONObject7.put("insets", jSONObject19);
                                                                    }
                                                                    str6 = r14;
                                                                } catch (Exception e2) {
                                                                    si30 si30Var2 = si30.a;
                                                                    StringBuilder sb = new StringBuilder("WIREFRAME CAPTURE ERROR: ");
                                                                    sb.append(e2);
                                                                    str6 = r14;
                                                                    sb.append(str6);
                                                                    si30.c(sb.toString(), ezw.ERROR, 0, 4);
                                                                }
                                                                try {
                                                                    objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                                    if (objInvoke3 instanceof Integer) {
                                                                        num3 = (Integer) objInvoke3;
                                                                    } else {
                                                                        num3 = null;
                                                                    }
                                                                    if (num3 != null) {
                                                                        jSONObject7.put("cornerRadius", num3.intValue());
                                                                        if (jSONObject7.length() > 0) {
                                                                            r2.put("buttonInfo", jSONObject7);
                                                                        }
                                                                    } else if (jSONObject7.length() > 0) {
                                                                        r2.put("buttonInfo", jSONObject7);
                                                                    }
                                                                } catch (Exception e3) {
                                                                    si30 si30Var3 = si30.a;
                                                                    si30.c("WIREFRAME CAPTURE ERROR: " + e3 + str6, ezw.ERROR, 0, 4);
                                                                }
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                si30 si30Var4 = si30.a;
                                                                si30.c("WIREFRAME CAPTURE ERROR: " + e + str6, ezw.ERROR, 0, 4);
                                                            }
                                                        } else {
                                                            str6 = ".stackTrace";
                                                        }
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        str6 = r14;
                                                    }
                                                    view2 = view;
                                                    ej30Var2 = ej30Var;
                                                    str10 = str6;
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                } else {
                                                    view2 = view;
                                                    if (view2 instanceof TextView) {
                                                        textView = (TextView) view2;
                                                        if (z && (text2 = textView.getText()) != null) {
                                                            string = text2.toString();
                                                        } else {
                                                            string = null;
                                                        }
                                                        r2.put(str8, string);
                                                        r2.put("typography", k(textView));
                                                        jSONObject6 = new JSONObject();
                                                        if (z) {
                                                            str10 = ".stackTrace";
                                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                                            str14 = str3;
                                                            jSONArray2 = null;
                                                        } else {
                                                            text = textView.getText();
                                                            if ((text instanceof Spanned) || (length = text.length()) == 0) {
                                                                str10 = ".stackTrace";
                                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                                str14 = str3;
                                                                jSONArray2 = null;
                                                            } else {
                                                                spanned = (Spanned) text;
                                                                foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                                                foregroundColorSpanArr.getClass();
                                                                if (foregroundColorSpanArr.length == 0) {
                                                                    str10 = ".stackTrace";
                                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                                    str14 = str3;
                                                                } else {
                                                                    iArr3 = new int[length];
                                                                    for (i4 = 0; i4 < length; i4++) {
                                                                        iArr3[i4] = textView.getCurrentTextColor();
                                                                    }
                                                                    str10 = ".stackTrace";
                                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                                    it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                                                    while (it.hasNext()) {
                                                                        ForegroundColorSpan foregroundColorSpan = (ForegroundColorSpan) it.next();
                                                                        Iterator it2 = it;
                                                                        iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan), 0, length);
                                                                        foregroundColor = foregroundColorSpan.getForegroundColor();
                                                                        for (iD = ixr.d(spanned.getSpanStart(foregroundColorSpan), 0, length); iD < iD2; iD++) {
                                                                            iArr3[iD] = foregroundColor;
                                                                        }
                                                                        it = it2;
                                                                    }
                                                                    jSONArray2 = new JSONArray();
                                                                    i5 = 0;
                                                                    while (i5 < length) {
                                                                        i6 = i5 + 1;
                                                                        while (i6 < length && iArr3[i6] == iArr3[i5]) {
                                                                            i6++;
                                                                        }
                                                                        JSONObject jSONObject20 = new JSONObject();
                                                                        jSONObject20.put("start", i5);
                                                                        jSONObject20.put("end", i6);
                                                                        jSONObject20.put(str3, e(iArr3[i5]));
                                                                        jSONArray2.put(jSONObject20);
                                                                        i5 = i6;
                                                                    }
                                                                    str14 = str3;
                                                                    if (jSONArray2.length() <= 0) {
                                                                    }
                                                                }
                                                                jSONArray2 = null;
                                                            }
                                                        }
                                                        if (jSONArray2 != null || (jSONObjectOptJSONObject = jSONArray2.optJSONObject(0)) == null) {
                                                            strOptString = null;
                                                        } else {
                                                            strOptString = jSONObjectOptJSONObject.optString(str14);
                                                        }
                                                        if (jSONArray2 != null || strOptString == null || strOptString.length() == 0) {
                                                            jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                                        } else {
                                                            jSONObject6.put("textColor", strOptString);
                                                            if (jSONArray2.length() >= 2) {
                                                                r2.put("textRuns", jSONArray2);
                                                            }
                                                        }
                                                        jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                                        r2.put("textAppearance", jSONObject6);
                                                        JSONObject jSONObject21 = new JSONObject();
                                                        jSONObject21.put("gravity", p(textView.getGravity()));
                                                        jSONObject21.put("textAlignment", q(textView.getTextAlignment()));
                                                        jSONObject21.put("maxLines", textView.getMaxLines());
                                                        Unit unit7 = Unit.a;
                                                        r2.put("textLayout", jSONObject21);
                                                        if (textView instanceof EditText) {
                                                            r2.put("isPasswordField", lwi.b0(textView));
                                                            if (!z && !s(textView) && (hint = ((EditText) textView).getHint()) != null && (string2 = hint.toString()) != null) {
                                                                if (string2.length() <= 0) {
                                                                    string2 = null;
                                                                }
                                                                if (string2 != null) {
                                                                    r2.put("hint", string2);
                                                                }
                                                            }
                                                        }
                                                        ej30Var2 = ej30Var;
                                                    } else {
                                                        str10 = ".stackTrace";
                                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                                        if (view2 instanceof ImageView) {
                                                            imageView = (ImageView) view2;
                                                            jSONObject5 = new JSONObject();
                                                            jSONObject5.put("scaleType", imageView.getScaleType().name());
                                                            if (imageView.getDrawable() != null) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            jSONObject5.put("hasDrawable", z4);
                                                            drawable = imageView.getDrawable();
                                                            if (drawable != null) {
                                                                jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                                                jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                                            }
                                                            if (z) {
                                                                ej30Var2 = ej30Var;
                                                            } else {
                                                                ej30Var.getClass();
                                                                ej30Var2 = ej30Var;
                                                                strG = g(imageView, ej30Var2);
                                                                if (strG != null) {
                                                                    jSONObject5.put("imageData", strG);
                                                                }
                                                            }
                                                            Unit unit8 = Unit.a;
                                                            r2.put("imageInfo", jSONObject5);
                                                        } else {
                                                            ej30Var2 = ej30Var;
                                                            if (view2 instanceof ProgressBar) {
                                                                progressBar = (ProgressBar) view2;
                                                                jSONObject4 = new JSONObject();
                                                                jSONObject4.put(str2, progressBar.getProgress());
                                                                jSONObject4.put("max", progressBar.getMax());
                                                                jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                                                progressTintList = progressBar.getProgressTintList();
                                                                if (progressTintList != null) {
                                                                    jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                                                }
                                                                progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                                                if (progressBackgroundTintList != null) {
                                                                    jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                                                }
                                                                if (progressBar instanceof SeekBar) {
                                                                    thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                                                    if (thumbTintList != null) {
                                                                        str13 = "thumbTint";
                                                                        jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                                                    } else {
                                                                        str13 = "thumbTint";
                                                                    }
                                                                    Object obj2 = obj;
                                                                    str12 = LinkHeader.Parameters.Type;
                                                                    r2.put(str12, obj2);
                                                                } else {
                                                                    str12 = LinkHeader.Parameters.Type;
                                                                    str13 = "thumbTint";
                                                                }
                                                                Unit unit9 = Unit.a;
                                                                r2.put("progressInfo", jSONObject4);
                                                            } else {
                                                                str12 = LinkHeader.Parameters.Type;
                                                                str13 = "thumbTint";
                                                                if (view2 instanceof WebView) {
                                                                    z3 = z;
                                                                    l(r2, (WebView) view2, z3);
                                                                }
                                                            }
                                                            z3 = z;
                                                        }
                                                    }
                                                }
                                                z3 = z;
                                                str12 = LinkHeader.Parameters.Type;
                                                str13 = "thumbTint";
                                            }
                                        }
                                        if ((view2 instanceof CompoundButton) && StringsKt.L(view2.getClass().getName(), "Switch", true)) {
                                            CompoundButton compoundButton = (CompoundButton) view2;
                                            r2.put(str12, str17);
                                            jSONObject9 = new JSONObject();
                                            jSONObject9.put(str9, compoundButton.isChecked());
                                            numC = c(compoundButton, "getThumbTintList");
                                            if (numC != null) {
                                                jSONObject9.put(str13, e(numC.intValue()));
                                            }
                                            numC2 = c(compoundButton, "getTrackTintList");
                                            if (numC2 != null) {
                                                jSONObject9.put("trackTint", e(numC2.intValue()));
                                            }
                                            Unit unit10 = Unit.a;
                                            r2.put("switchInfo", jSONObject9);
                                        }
                                        if (z2) {
                                            JSONObject jSONObject22 = new JSONObject();
                                            CardView cardView2 = (CardView) view2;
                                            jSONObject22.put(str7, e(cardView2.getCardBackgroundColor().getDefaultColor()));
                                            jSONObject22.put("cardCornerRadius", Float.valueOf(cardView2.getRadius()));
                                            jSONObject22.put("cardElevation", Float.valueOf(cardView2.getCardElevation()));
                                            Unit unit11 = Unit.a;
                                            r2.put("cardInfo", jSONObject22);
                                        }
                                        if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                                            r2.put("isTextInputLayout", true);
                                            try {
                                                objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                                                if (objInvoke8 instanceof CharSequence) {
                                                    charSequence = (CharSequence) objInvoke8;
                                                } else {
                                                    charSequence = null;
                                                }
                                                if (charSequence != null && charSequence.length() != 0) {
                                                    if (z3) {
                                                        string5 = null;
                                                    } else {
                                                        string5 = charSequence.toString();
                                                    }
                                                    r2.put("inputHint", string5);
                                                }
                                            } catch (Exception e6) {
                                                si30 si30Var5 = si30.a;
                                                str15 = str11;
                                                try {
                                                    StringBuilder sb2 = new StringBuilder(str15);
                                                    sb2.append(e6);
                                                    str16 = str10;
                                                    try {
                                                        sb2.append(str16);
                                                        si30.c(sb2.toString(), ezw.ERROR, 0, 4);
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        si30 si30Var6 = si30.a;
                                                        z5 = false;
                                                        si30.c(str15 + e + str16, ezw.ERROR, 0, 4);
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    str16 = str10;
                                                    si30 si30Var7 = si30.a;
                                                    z5 = false;
                                                    si30.c(str15 + e + str16, ezw.ERROR, 0, 4);
                                                    if (view2 instanceof ViewGroup) {
                                                        viewGroup = (ViewGroup) view2;
                                                        if (viewGroup.getChildCount() > 0) {
                                                            if (!viewGroup.getClipChildren()) {
                                                                r2.put("clipChildren", z5);
                                                            }
                                                            jSONArray3 = new JSONArray();
                                                            for (View view4 : h(viewGroup)) {
                                                                if (view4.getVisibility() != 0) {
                                                                }
                                                            }
                                                            if (jSONArray3.length() > 0) {
                                                                r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                                                            }
                                                        }
                                                    }
                                                    return r2;
                                                }
                                            }
                                        }
                                        z5 = false;
                                        if (view2 instanceof ViewGroup) {
                                            viewGroup = (ViewGroup) view2;
                                            if (viewGroup.getChildCount() > 0) {
                                                if (!viewGroup.getClipChildren()) {
                                                    r2.put("clipChildren", z5);
                                                }
                                                jSONArray3 = new JSONArray();
                                                while (r0.hasNext()) {
                                                    if (view4.getVisibility() != 0 && (view4.getWidth() != 0 || view4.getHeight() != 0)) {
                                                        if (!c.m(view4.getClass().getName(), "ReactModalHostView", false)) {
                                                            jSONArray3.put(j(view4, iArr7, ej30Var2));
                                                        }
                                                    }
                                                }
                                                if (jSONArray3.length() > 0) {
                                                    r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                                                }
                                            }
                                        }
                                        return r2;
                                    }
                                    jSONObject3 = new JSONObject();
                                    jSONObject3.put(LinkHeader.Parameters.Type, "none");
                                    r30 = jSONObject11;
                                    z = zC0;
                                    str3 = "color";
                                    str4 = ContentType.Text.TYPE;
                                    str2 = "progress";
                                    obj = "slider";
                                    str17 = "switch";
                                    jSONObject.put("background", jSONObject3);
                                    str6 = "right";
                                    if (view.getPaddingLeft() == 0) {
                                        JSONObject jSONObject110 = new JSONObject();
                                        jSONObject110.put("left", view.getPaddingLeft());
                                        jSONObject110.put("top", view.getPaddingTop());
                                        jSONObject110.put("right", view.getPaddingRight());
                                        jSONObject110.put("bottom", view.getPaddingBottom());
                                        Unit unit12 = Unit.a;
                                        jSONObject.put("padding", jSONObject110);
                                    } else {
                                        JSONObject jSONObject111 = new JSONObject();
                                        jSONObject111.put("left", view.getPaddingLeft());
                                        jSONObject111.put("top", view.getPaddingTop());
                                        jSONObject111.put("right", view.getPaddingRight());
                                        jSONObject111.put("bottom", view.getPaddingBottom());
                                        Unit unit13 = Unit.a;
                                        jSONObject.put("padding", jSONObject111);
                                    }
                                    z2 = view instanceof CardView;
                                    if (z2) {
                                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                                        if (jSONObjectOptJSONObject2 == null) {
                                            jSONObjectOptJSONObject2 = new JSONObject();
                                        }
                                        jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                                        CardView cardView3 = (CardView) view;
                                        jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView3.getCardBackgroundColor().getDefaultColor()));
                                        jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView3.getRadius()));
                                        jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView3.getCardElevation()));
                                        jSONObject.put("background", jSONObjectOptJSONObject2);
                                    }
                                    r2 = r30;
                                    r2.put("style", jSONObject);
                                    if (view.getTranslationX() == 0.0f) {
                                        JSONObject jSONObject112 = new JSONObject();
                                        jSONObject112.put("translationX", Float.valueOf(view.getTranslationX()));
                                        jSONObject112.put("translationY", Float.valueOf(view.getTranslationY()));
                                        jSONObject112.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                        jSONObject112.put("rotation", Float.valueOf(view.getRotation()));
                                        jSONObject112.put("rotationX", Float.valueOf(view.getRotationX()));
                                        jSONObject112.put("rotationY", Float.valueOf(view.getRotationY()));
                                        jSONObject112.put("scaleX", Float.valueOf(view.getScaleX()));
                                        jSONObject112.put("scaleY", Float.valueOf(view.getScaleY()));
                                        jSONObject112.put("pivotX", Float.valueOf(view.getPivotX()));
                                        jSONObject112.put("pivotY", Float.valueOf(view.getPivotY()));
                                        r2.put("transform", jSONObject112);
                                    } else {
                                        JSONObject jSONObject113 = new JSONObject();
                                        jSONObject113.put("translationX", Float.valueOf(view.getTranslationX()));
                                        jSONObject113.put("translationY", Float.valueOf(view.getTranslationY()));
                                        jSONObject113.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                        jSONObject113.put("rotation", Float.valueOf(view.getRotation()));
                                        jSONObject113.put("rotationX", Float.valueOf(view.getRotationX()));
                                        jSONObject113.put("rotationY", Float.valueOf(view.getRotationY()));
                                        jSONObject113.put("scaleX", Float.valueOf(view.getScaleX()));
                                        jSONObject113.put("scaleY", Float.valueOf(view.getScaleY()));
                                        jSONObject113.put("pivotX", Float.valueOf(view.getPivotX()));
                                        jSONObject113.put("pivotY", Float.valueOf(view.getPivotY()));
                                        r2.put("transform", jSONObject113);
                                    }
                                    if (view instanceof CheckBox) {
                                        CheckBox checkBox2 = (CheckBox) view;
                                        jSONObject10 = new JSONObject();
                                        jSONObject10.put("checked", checkBox2.isChecked());
                                        numD2 = d(checkBox2);
                                        if (numD2 != null) {
                                            jSONObject10.put("buttonTint", e(numD2.intValue()));
                                        }
                                        Unit unit14 = Unit.a;
                                        r2.put("checkboxInfo", jSONObject10);
                                        if (z) {
                                            string6 = null;
                                        } else {
                                            string6 = text5.toString();
                                        }
                                        r2.put(str4, string6);
                                        JSONObject jSONObject114 = new JSONObject();
                                        jSONObject114.put("textColor", e(checkBox2.getCurrentTextColor()));
                                        r2.put("textAppearance", jSONObject114);
                                        view2 = view;
                                        str13 = "thumbTint";
                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                        str9 = "checked";
                                        str7 = "cardBackgroundColor";
                                        str10 = ".stackTrace";
                                        z3 = z;
                                        str12 = LinkHeader.Parameters.Type;
                                        ej30Var2 = ej30Var;
                                    } else {
                                        str7 = "cardBackgroundColor";
                                        str8 = str4;
                                        if (view instanceof RadioButton) {
                                            RadioButton radioButton2 = (RadioButton) view;
                                            jSONObject8 = new JSONObject();
                                            jSONObject8.put("checked", radioButton2.isChecked());
                                            numD = d(radioButton2);
                                            if (numD != null) {
                                                jSONObject8.put("buttonTint", e(numD.intValue()));
                                            }
                                            Unit unit15 = Unit.a;
                                            r2.put("radioInfo", jSONObject8);
                                            if (z) {
                                                string4 = null;
                                            } else {
                                                string4 = text4.toString();
                                            }
                                            r2.put(str8, string4);
                                            JSONObject jSONObject115 = new JSONObject();
                                            jSONObject115.put("textColor", e(radioButton2.getCurrentTextColor()));
                                            r2.put("textAppearance", jSONObject115);
                                            ej30Var2 = ej30Var;
                                            view2 = view;
                                            str13 = "thumbTint";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            str9 = "checked";
                                            str10 = ".stackTrace";
                                            z3 = z;
                                            str12 = LinkHeader.Parameters.Type;
                                        } else {
                                            str9 = "checked";
                                            if (view instanceof Button) {
                                                button = (Button) view;
                                                if (z) {
                                                    string3 = null;
                                                } else {
                                                    string3 = text3.toString();
                                                }
                                                r2.put(str8, string3);
                                                r2.put("typography", k(button));
                                                JSONObject jSONObject116 = new JSONObject();
                                                jSONObject116.put("textColor", e(button.getCurrentTextColor()));
                                                Unit unit16 = Unit.a;
                                                r2.put("textAppearance", jSONObject116);
                                                JSONObject jSONObject117 = new JSONObject();
                                                jSONObject117.put("gravity", p(button.getGravity()));
                                                jSONObject117.put("textAlignment", q(button.getTextAlignment()));
                                                jSONObject117.put("maxLines", button.getMaxLines());
                                                r2.put("textLayout", jSONObject117);
                                                if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                                    str6 = ".stackTrace";
                                                } else {
                                                    cls = button.getClass();
                                                    jSONObject7 = new JSONObject();
                                                    objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                                    if (objInvoke4 instanceof Integer) {
                                                        num4 = (Integer) objInvoke4;
                                                    } else {
                                                        num4 = null;
                                                    }
                                                    objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                                    if (objInvoke5 instanceof Integer) {
                                                        num5 = (Integer) objInvoke5;
                                                    } else {
                                                        num5 = null;
                                                    }
                                                    objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                                    if (objInvoke6 instanceof Integer) {
                                                        num6 = (Integer) objInvoke6;
                                                    } else {
                                                        num6 = null;
                                                    }
                                                    objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                                    if (objInvoke7 instanceof Integer) {
                                                        num7 = (Integer) objInvoke7;
                                                    } else {
                                                        num7 = null;
                                                    }
                                                    if (num4 == null) {
                                                        JSONObject jSONObject118 = new JSONObject();
                                                        if (num4 != null) {
                                                            iIntValue2 = num4.intValue();
                                                        } else {
                                                            iIntValue2 = 0;
                                                        }
                                                        jSONObject118.put("left", iIntValue2);
                                                        if (num5 != null) {
                                                            iIntValue3 = num5.intValue();
                                                        } else {
                                                            iIntValue3 = 0;
                                                        }
                                                        jSONObject118.put("top", iIntValue3);
                                                        if (num6 != null) {
                                                            iIntValue4 = num6.intValue();
                                                        } else {
                                                            iIntValue4 = 0;
                                                        }
                                                        jSONObject118.put("right", iIntValue4);
                                                        if (num7 != null) {
                                                            iIntValue5 = num7.intValue();
                                                        } else {
                                                            iIntValue5 = 0;
                                                        }
                                                        jSONObject118.put("bottom", iIntValue5);
                                                        jSONObject7.put("insets", jSONObject118);
                                                        str6 = r14;
                                                        objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                        if (objInvoke3 instanceof Integer) {
                                                            num3 = (Integer) objInvoke3;
                                                        } else {
                                                            num3 = null;
                                                        }
                                                        if (num3 != null) {
                                                            jSONObject7.put("cornerRadius", num3.intValue());
                                                            if (jSONObject7.length() > 0) {
                                                                r2.put("buttonInfo", jSONObject7);
                                                            }
                                                        } else if (jSONObject7.length() > 0) {
                                                            r2.put("buttonInfo", jSONObject7);
                                                        }
                                                    } else {
                                                        JSONObject jSONObject119 = new JSONObject();
                                                        if (num4 != null) {
                                                            iIntValue2 = num4.intValue();
                                                        } else {
                                                            iIntValue2 = 0;
                                                        }
                                                        jSONObject119.put("left", iIntValue2);
                                                        if (num5 != null) {
                                                            iIntValue3 = num5.intValue();
                                                        } else {
                                                            iIntValue3 = 0;
                                                        }
                                                        jSONObject119.put("top", iIntValue3);
                                                        if (num6 != null) {
                                                            iIntValue4 = num6.intValue();
                                                        } else {
                                                            iIntValue4 = 0;
                                                        }
                                                        jSONObject119.put("right", iIntValue4);
                                                        if (num7 != null) {
                                                            iIntValue5 = num7.intValue();
                                                        } else {
                                                            iIntValue5 = 0;
                                                        }
                                                        jSONObject119.put("bottom", iIntValue5);
                                                        jSONObject7.put("insets", jSONObject119);
                                                        str6 = r14;
                                                        objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                        if (objInvoke3 instanceof Integer) {
                                                            num3 = (Integer) objInvoke3;
                                                        } else {
                                                            num3 = null;
                                                        }
                                                        if (num3 != null) {
                                                            jSONObject7.put("cornerRadius", num3.intValue());
                                                            if (jSONObject7.length() > 0) {
                                                                r2.put("buttonInfo", jSONObject7);
                                                            }
                                                        } else if (jSONObject7.length() > 0) {
                                                            r2.put("buttonInfo", jSONObject7);
                                                        }
                                                    }
                                                }
                                                view2 = view;
                                                ej30Var2 = ej30Var;
                                                str10 = str6;
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                            } else {
                                                view2 = view;
                                                if (view2 instanceof TextView) {
                                                    textView = (TextView) view2;
                                                    if (z) {
                                                        string = null;
                                                    } else {
                                                        string = text2.toString();
                                                    }
                                                    r2.put(str8, string);
                                                    r2.put("typography", k(textView));
                                                    jSONObject6 = new JSONObject();
                                                    if (z) {
                                                        str10 = ".stackTrace";
                                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                                        str14 = str3;
                                                        jSONArray2 = null;
                                                    } else {
                                                        text = textView.getText();
                                                        if (text instanceof Spanned) {
                                                            str10 = ".stackTrace";
                                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                                            str14 = str3;
                                                            jSONArray2 = null;
                                                        } else {
                                                            spanned = (Spanned) text;
                                                            foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                                            foregroundColorSpanArr.getClass();
                                                            if (foregroundColorSpanArr.length == 0) {
                                                                str10 = ".stackTrace";
                                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                                str14 = str3;
                                                            } else {
                                                                iArr3 = new int[length];
                                                                while (i4 < length) {
                                                                    iArr3[i4] = textView.getCurrentTextColor();
                                                                }
                                                                str10 = ".stackTrace";
                                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                                it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                                                while (it.hasNext()) {
                                                                    ForegroundColorSpan foregroundColorSpan2 = (ForegroundColorSpan) it.next();
                                                                    Iterator it3 = it;
                                                                    iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan2), 0, length);
                                                                    foregroundColor = foregroundColorSpan2.getForegroundColor();
                                                                    while (iD < iD2) {
                                                                        iArr3[iD] = foregroundColor;
                                                                    }
                                                                    it = it3;
                                                                }
                                                                jSONArray2 = new JSONArray();
                                                                i5 = 0;
                                                                while (i5 < length) {
                                                                    i6 = i5 + 1;
                                                                    while (i6 < length) {
                                                                        i6++;
                                                                    }
                                                                    JSONObject jSONObject23 = new JSONObject();
                                                                    jSONObject23.put("start", i5);
                                                                    jSONObject23.put("end", i6);
                                                                    jSONObject23.put(str3, e(iArr3[i5]));
                                                                    jSONArray2.put(jSONObject23);
                                                                    i5 = i6;
                                                                }
                                                                str14 = str3;
                                                                if (jSONArray2.length() <= 0) {
                                                                }
                                                            }
                                                            jSONArray2 = null;
                                                        }
                                                    }
                                                    if (jSONArray2 != null) {
                                                        strOptString = null;
                                                    } else {
                                                        strOptString = null;
                                                    }
                                                    if (jSONArray2 != null) {
                                                        jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                                    } else {
                                                        jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                                    }
                                                    jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                                    r2.put("textAppearance", jSONObject6);
                                                    JSONObject jSONObject24 = new JSONObject();
                                                    jSONObject24.put("gravity", p(textView.getGravity()));
                                                    jSONObject24.put("textAlignment", q(textView.getTextAlignment()));
                                                    jSONObject24.put("maxLines", textView.getMaxLines());
                                                    Unit unit17 = Unit.a;
                                                    r2.put("textLayout", jSONObject24);
                                                    if (textView instanceof EditText) {
                                                        r2.put("isPasswordField", lwi.b0(textView));
                                                        if (!z) {
                                                            if (string2.length() <= 0) {
                                                                string2 = null;
                                                            }
                                                            if (string2 != null) {
                                                                r2.put("hint", string2);
                                                            }
                                                        }
                                                    }
                                                    ej30Var2 = ej30Var;
                                                } else {
                                                    str10 = ".stackTrace";
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                    if (view2 instanceof ImageView) {
                                                        imageView = (ImageView) view2;
                                                        jSONObject5 = new JSONObject();
                                                        jSONObject5.put("scaleType", imageView.getScaleType().name());
                                                        if (imageView.getDrawable() != null) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        jSONObject5.put("hasDrawable", z4);
                                                        drawable = imageView.getDrawable();
                                                        if (drawable != null) {
                                                            jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                                            jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                                        }
                                                        if (z) {
                                                            ej30Var.getClass();
                                                            ej30Var2 = ej30Var;
                                                            strG = g(imageView, ej30Var2);
                                                            if (strG != null) {
                                                                jSONObject5.put("imageData", strG);
                                                            }
                                                        } else {
                                                            ej30Var2 = ej30Var;
                                                        }
                                                        Unit unit18 = Unit.a;
                                                        r2.put("imageInfo", jSONObject5);
                                                    } else {
                                                        ej30Var2 = ej30Var;
                                                        if (view2 instanceof ProgressBar) {
                                                            progressBar = (ProgressBar) view2;
                                                            jSONObject4 = new JSONObject();
                                                            jSONObject4.put(str2, progressBar.getProgress());
                                                            jSONObject4.put("max", progressBar.getMax());
                                                            jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                                            progressTintList = progressBar.getProgressTintList();
                                                            if (progressTintList != null) {
                                                                jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                                            }
                                                            progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                                            if (progressBackgroundTintList != null) {
                                                                jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                                            }
                                                            if (progressBar instanceof SeekBar) {
                                                                thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                                                if (thumbTintList != null) {
                                                                    str13 = "thumbTint";
                                                                    jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                                                } else {
                                                                    str13 = "thumbTint";
                                                                }
                                                                Object obj3 = obj;
                                                                str12 = LinkHeader.Parameters.Type;
                                                                r2.put(str12, obj3);
                                                            } else {
                                                                str12 = LinkHeader.Parameters.Type;
                                                                str13 = "thumbTint";
                                                            }
                                                            Unit unit19 = Unit.a;
                                                            r2.put("progressInfo", jSONObject4);
                                                        } else {
                                                            str12 = LinkHeader.Parameters.Type;
                                                            str13 = "thumbTint";
                                                            if (view2 instanceof WebView) {
                                                                z3 = z;
                                                                l(r2, (WebView) view2, z3);
                                                            }
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                            }
                                            z3 = z;
                                            str12 = LinkHeader.Parameters.Type;
                                            str13 = "thumbTint";
                                        }
                                    }
                                    if (view2 instanceof CompoundButton) {
                                        CompoundButton compoundButton2 = (CompoundButton) view2;
                                        r2.put(str12, str17);
                                        jSONObject9 = new JSONObject();
                                        jSONObject9.put(str9, compoundButton2.isChecked());
                                        numC = c(compoundButton2, "getThumbTintList");
                                        if (numC != null) {
                                            jSONObject9.put(str13, e(numC.intValue()));
                                        }
                                        numC2 = c(compoundButton2, "getTrackTintList");
                                        if (numC2 != null) {
                                            jSONObject9.put("trackTint", e(numC2.intValue()));
                                        }
                                        Unit unit110 = Unit.a;
                                        r2.put("switchInfo", jSONObject9);
                                    }
                                    if (z2) {
                                        JSONObject jSONObject25 = new JSONObject();
                                        CardView cardView4 = (CardView) view2;
                                        jSONObject25.put(str7, e(cardView4.getCardBackgroundColor().getDefaultColor()));
                                        jSONObject25.put("cardCornerRadius", Float.valueOf(cardView4.getRadius()));
                                        jSONObject25.put("cardElevation", Float.valueOf(cardView4.getCardElevation()));
                                        Unit unit111 = Unit.a;
                                        r2.put("cardInfo", jSONObject25);
                                    }
                                    if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                                        r2.put("isTextInputLayout", true);
                                        objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                                        if (objInvoke8 instanceof CharSequence) {
                                            charSequence = (CharSequence) objInvoke8;
                                        } else {
                                            charSequence = null;
                                        }
                                        if (charSequence != null) {
                                            if (z3) {
                                                string5 = null;
                                            } else {
                                                string5 = charSequence.toString();
                                            }
                                            r2.put("inputHint", string5);
                                        }
                                    }
                                    z5 = false;
                                    if (view2 instanceof ViewGroup) {
                                        viewGroup = (ViewGroup) view2;
                                        if (viewGroup.getChildCount() > 0) {
                                            if (!viewGroup.getClipChildren()) {
                                                r2.put("clipChildren", z5);
                                            }
                                            jSONArray3 = new JSONArray();
                                            while (r0.hasNext()) {
                                                if (view4.getVisibility() != 0) {
                                                }
                                            }
                                            if (jSONArray3.length() > 0) {
                                                r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                                            }
                                        }
                                    }
                                    return r2;
                                }
                                c = 1;
                                str = "switch";
                                jSONObject11.put(LinkHeader.Parameters.Type, str);
                                jSONObject11.put("className", view.getClass().getSimpleName());
                                jSONObject11.put("fullClassName", view.getClass().getName());
                                JSONObject jSONObject120 = new JSONObject();
                                jSONObject120.put("x", iArr5[0] - iArr2[0]);
                                jSONObject120.put("y", iArr5[c] - iArr2[c]);
                                jSONObject120.put("width", view.getWidth());
                                jSONObject120.put("height", view.getHeight());
                                Unit unit20 = Unit.a;
                                jSONObject11.put("frame", jSONObject120);
                                r6 = c;
                                jSONObject11.put("visible", r6);
                                jSONObject11.put("alpha", Float.valueOf(view.getAlpha()));
                                zC0 = lwi.c0(view);
                                jSONObject11.put("redacted", zC0);
                                if (view instanceof nl30) {
                                    jSONObject11.put("surveyPlaceholder", r6);
                                }
                                jSONObject = new JSONObject();
                                background = view.getBackground();
                                int[] iArr8 = iArr2;
                                if (background != null) {
                                    if (background instanceof ColorDrawable) {
                                        jSONObject3 = new JSONObject();
                                        jSONObject3.put(LinkHeader.Parameters.Type, "color");
                                        jSONObject3.put("color", e(((ColorDrawable) background).getColor()));
                                    } else if (background instanceof GradientDrawable) {
                                        GradientDrawable gradientDrawable2 = (GradientDrawable) background;
                                        jSONObject3 = new JSONObject();
                                        jSONObject3.put(LinkHeader.Parameters.Type, "gradient");
                                        colors = gradientDrawable2.getColors();
                                        if (colors != null) {
                                            jSONArray = new JSONArray();
                                            while (i3 < r13) {
                                                jSONArray.put(e(i7));
                                            }
                                            Unit unit21 = Unit.a;
                                            jSONObject3.put("colors", jSONArray);
                                        }
                                        cornerRadius = gradientDrawable2.getCornerRadius();
                                        if (cornerRadius > 0.0f) {
                                            jSONObject3.put("cornerRadius", Float.valueOf(cornerRadius));
                                        }
                                        shape = gradientDrawable2.getShape();
                                        str5 = "rectangle";
                                        if (shape != 0) {
                                            str5 = "oval";
                                        }
                                        jSONObject3.put("shape", str5);
                                        r30 = jSONObject11;
                                        z = zC0;
                                        str3 = "color";
                                        str4 = ContentType.Text.TYPE;
                                        str2 = "progress";
                                        obj = "slider";
                                    } else {
                                        str17 = "switch";
                                        String name4 = background.getClass().getName();
                                        z = zC0;
                                        zM = c.m(name4, "ReactViewBackgroundDrawable", false);
                                        obj = "slider";
                                        str2 = "progress";
                                        str3 = "color";
                                        str4 = ContentType.Text.TYPE;
                                        if (zM) {
                                            r30 = jSONObject11;
                                            name = background.getClass().getName();
                                            if (c.m(name, "ReactViewBackgroundDrawable", false)) {
                                                objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                                if (objInvoke instanceof Integer) {
                                                    num = (Integer) objInvoke;
                                                } else {
                                                    num = null;
                                                }
                                                if (num != null) {
                                                    iIntValue = num.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                fT = t(background);
                                                pairR = r(background);
                                                jSONObject2 = new JSONObject();
                                                jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                                jSONObject2.put("solidColor", e(iIntValue));
                                                if (fT != null) {
                                                    jSONObject2.put("cornerRadius", fT);
                                                }
                                                if (pairR != null) {
                                                    jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                                    jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                                }
                                                jSONObject2.put("isReactBackground", true);
                                            } else {
                                                objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                                if (objInvoke instanceof Integer) {
                                                    num = (Integer) objInvoke;
                                                } else {
                                                    num = null;
                                                }
                                                if (num != null) {
                                                    iIntValue = num.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                fT = t(background);
                                                pairR = r(background);
                                                jSONObject2 = new JSONObject();
                                                jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                                jSONObject2.put("solidColor", e(iIntValue));
                                                if (fT != null) {
                                                    jSONObject2.put("cornerRadius", fT);
                                                }
                                                if (pairR != null) {
                                                    jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                                    jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                                }
                                                jSONObject2.put("isReactBackground", true);
                                            }
                                            jSONObject3 = jSONObject2;
                                        } else {
                                            r30 = jSONObject11;
                                            name = background.getClass().getName();
                                            if (c.m(name, "ReactViewBackgroundDrawable", false)) {
                                                objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                                if (objInvoke instanceof Integer) {
                                                    num = (Integer) objInvoke;
                                                } else {
                                                    num = null;
                                                }
                                                if (num != null) {
                                                    iIntValue = num.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                fT = t(background);
                                                pairR = r(background);
                                                jSONObject2 = new JSONObject();
                                                jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                                jSONObject2.put("solidColor", e(iIntValue));
                                                if (fT != null) {
                                                    jSONObject2.put("cornerRadius", fT);
                                                }
                                                if (pairR != null) {
                                                    jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                                    jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                                }
                                                jSONObject2.put("isReactBackground", true);
                                            } else {
                                                objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                                if (objInvoke instanceof Integer) {
                                                    num = (Integer) objInvoke;
                                                } else {
                                                    num = null;
                                                }
                                                if (num != null) {
                                                    iIntValue = num.intValue();
                                                } else {
                                                    iIntValue = 0;
                                                }
                                                fT = t(background);
                                                pairR = r(background);
                                                jSONObject2 = new JSONObject();
                                                jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                                jSONObject2.put("solidColor", e(iIntValue));
                                                if (fT != null) {
                                                    jSONObject2.put("cornerRadius", fT);
                                                }
                                                if (pairR != null) {
                                                    jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                                    jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                                }
                                                jSONObject2.put("isReactBackground", true);
                                            }
                                            jSONObject3 = jSONObject2;
                                        }
                                        if (jSONObject3 == null) {
                                            jSONObject3 = new JSONObject();
                                            jSONObject3.put(LinkHeader.Parameters.Type, "drawable");
                                            jSONObject3.put("drawableClass", background.getClass().getSimpleName());
                                            if (background instanceof RippleDrawable) {
                                                jSONObject3.put("isRipple", true);
                                            }
                                            strArr = new String[]{"getFillColor", "getTintList"};
                                            i = 0;
                                            while (true) {
                                                if (i >= 2) {
                                                    numValueOf = null;
                                                    break;
                                                }
                                                objInvoke2 = background.getClass().getMethod(strArr[i], null).invoke(background, null);
                                                if (objInvoke2 instanceof ColorStateList) {
                                                    colorStateList = (ColorStateList) objInvoke2;
                                                } else {
                                                    colorStateList = null;
                                                }
                                                if (colorStateList != null) {
                                                    numValueOf = Integer.valueOf(colorStateList.getDefaultColor());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                if (numValueOf == null) {
                                                    continue;
                                                }
                                                i++;
                                            }
                                            if (numValueOf != null) {
                                                jSONObject3.put("tintColor", e(numValueOf.intValue()));
                                            }
                                        }
                                    }
                                    jSONObject.put("background", jSONObject3);
                                    str6 = "right";
                                    if (view.getPaddingLeft() == 0) {
                                        JSONObject jSONObject1110 = new JSONObject();
                                        jSONObject1110.put("left", view.getPaddingLeft());
                                        jSONObject1110.put("top", view.getPaddingTop());
                                        jSONObject1110.put("right", view.getPaddingRight());
                                        jSONObject1110.put("bottom", view.getPaddingBottom());
                                        Unit unit112 = Unit.a;
                                        jSONObject.put("padding", jSONObject1110);
                                    } else {
                                        JSONObject jSONObject1111 = new JSONObject();
                                        jSONObject1111.put("left", view.getPaddingLeft());
                                        jSONObject1111.put("top", view.getPaddingTop());
                                        jSONObject1111.put("right", view.getPaddingRight());
                                        jSONObject1111.put("bottom", view.getPaddingBottom());
                                        Unit unit113 = Unit.a;
                                        jSONObject.put("padding", jSONObject1111);
                                    }
                                    z2 = view instanceof CardView;
                                    if (z2) {
                                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                                        if (jSONObjectOptJSONObject2 == null) {
                                            jSONObjectOptJSONObject2 = new JSONObject();
                                        }
                                        jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                                        CardView cardView5 = (CardView) view;
                                        jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView5.getCardBackgroundColor().getDefaultColor()));
                                        jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView5.getRadius()));
                                        jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView5.getCardElevation()));
                                        jSONObject.put("background", jSONObjectOptJSONObject2);
                                    }
                                    r2 = r30;
                                    r2.put("style", jSONObject);
                                    if (view.getTranslationX() == 0.0f) {
                                        JSONObject jSONObject1112 = new JSONObject();
                                        jSONObject1112.put("translationX", Float.valueOf(view.getTranslationX()));
                                        jSONObject1112.put("translationY", Float.valueOf(view.getTranslationY()));
                                        jSONObject1112.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                        jSONObject1112.put("rotation", Float.valueOf(view.getRotation()));
                                        jSONObject1112.put("rotationX", Float.valueOf(view.getRotationX()));
                                        jSONObject1112.put("rotationY", Float.valueOf(view.getRotationY()));
                                        jSONObject1112.put("scaleX", Float.valueOf(view.getScaleX()));
                                        jSONObject1112.put("scaleY", Float.valueOf(view.getScaleY()));
                                        jSONObject1112.put("pivotX", Float.valueOf(view.getPivotX()));
                                        jSONObject1112.put("pivotY", Float.valueOf(view.getPivotY()));
                                        r2.put("transform", jSONObject1112);
                                    } else {
                                        JSONObject jSONObject1113 = new JSONObject();
                                        jSONObject1113.put("translationX", Float.valueOf(view.getTranslationX()));
                                        jSONObject1113.put("translationY", Float.valueOf(view.getTranslationY()));
                                        jSONObject1113.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                        jSONObject1113.put("rotation", Float.valueOf(view.getRotation()));
                                        jSONObject1113.put("rotationX", Float.valueOf(view.getRotationX()));
                                        jSONObject1113.put("rotationY", Float.valueOf(view.getRotationY()));
                                        jSONObject1113.put("scaleX", Float.valueOf(view.getScaleX()));
                                        jSONObject1113.put("scaleY", Float.valueOf(view.getScaleY()));
                                        jSONObject1113.put("pivotX", Float.valueOf(view.getPivotX()));
                                        jSONObject1113.put("pivotY", Float.valueOf(view.getPivotY()));
                                        r2.put("transform", jSONObject1113);
                                    }
                                    if (view instanceof CheckBox) {
                                        CheckBox checkBox3 = (CheckBox) view;
                                        jSONObject10 = new JSONObject();
                                        jSONObject10.put("checked", checkBox3.isChecked());
                                        numD2 = d(checkBox3);
                                        if (numD2 != null) {
                                            jSONObject10.put("buttonTint", e(numD2.intValue()));
                                        }
                                        Unit unit114 = Unit.a;
                                        r2.put("checkboxInfo", jSONObject10);
                                        if (z) {
                                            string6 = null;
                                        } else {
                                            string6 = text5.toString();
                                        }
                                        r2.put(str4, string6);
                                        JSONObject jSONObject1114 = new JSONObject();
                                        jSONObject1114.put("textColor", e(checkBox3.getCurrentTextColor()));
                                        r2.put("textAppearance", jSONObject1114);
                                        view2 = view;
                                        str13 = "thumbTint";
                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                        str9 = "checked";
                                        str7 = "cardBackgroundColor";
                                        str10 = ".stackTrace";
                                        z3 = z;
                                        str12 = LinkHeader.Parameters.Type;
                                        ej30Var2 = ej30Var;
                                    } else {
                                        str7 = "cardBackgroundColor";
                                        str8 = str4;
                                        if (view instanceof RadioButton) {
                                            RadioButton radioButton3 = (RadioButton) view;
                                            jSONObject8 = new JSONObject();
                                            jSONObject8.put("checked", radioButton3.isChecked());
                                            numD = d(radioButton3);
                                            if (numD != null) {
                                                jSONObject8.put("buttonTint", e(numD.intValue()));
                                            }
                                            Unit unit115 = Unit.a;
                                            r2.put("radioInfo", jSONObject8);
                                            if (z) {
                                                string4 = null;
                                            } else {
                                                string4 = text4.toString();
                                            }
                                            r2.put(str8, string4);
                                            JSONObject jSONObject1115 = new JSONObject();
                                            jSONObject1115.put("textColor", e(radioButton3.getCurrentTextColor()));
                                            r2.put("textAppearance", jSONObject1115);
                                            ej30Var2 = ej30Var;
                                            view2 = view;
                                            str13 = "thumbTint";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            str9 = "checked";
                                            str10 = ".stackTrace";
                                            z3 = z;
                                            str12 = LinkHeader.Parameters.Type;
                                        } else {
                                            str9 = "checked";
                                            if (view instanceof Button) {
                                                button = (Button) view;
                                                if (z) {
                                                    string3 = null;
                                                } else {
                                                    string3 = text3.toString();
                                                }
                                                r2.put(str8, string3);
                                                r2.put("typography", k(button));
                                                JSONObject jSONObject1116 = new JSONObject();
                                                jSONObject1116.put("textColor", e(button.getCurrentTextColor()));
                                                Unit unit116 = Unit.a;
                                                r2.put("textAppearance", jSONObject1116);
                                                JSONObject jSONObject1117 = new JSONObject();
                                                jSONObject1117.put("gravity", p(button.getGravity()));
                                                jSONObject1117.put("textAlignment", q(button.getTextAlignment()));
                                                jSONObject1117.put("maxLines", button.getMaxLines());
                                                r2.put("textLayout", jSONObject1117);
                                                if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                                    str6 = ".stackTrace";
                                                } else {
                                                    cls = button.getClass();
                                                    jSONObject7 = new JSONObject();
                                                    objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                                    if (objInvoke4 instanceof Integer) {
                                                        num4 = (Integer) objInvoke4;
                                                    } else {
                                                        num4 = null;
                                                    }
                                                    objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                                    if (objInvoke5 instanceof Integer) {
                                                        num5 = (Integer) objInvoke5;
                                                    } else {
                                                        num5 = null;
                                                    }
                                                    objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                                    if (objInvoke6 instanceof Integer) {
                                                        num6 = (Integer) objInvoke6;
                                                    } else {
                                                        num6 = null;
                                                    }
                                                    objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                                    if (objInvoke7 instanceof Integer) {
                                                        num7 = (Integer) objInvoke7;
                                                    } else {
                                                        num7 = null;
                                                    }
                                                    if (num4 == null) {
                                                        JSONObject jSONObject1118 = new JSONObject();
                                                        if (num4 != null) {
                                                            iIntValue2 = num4.intValue();
                                                        } else {
                                                            iIntValue2 = 0;
                                                        }
                                                        jSONObject1118.put("left", iIntValue2);
                                                        if (num5 != null) {
                                                            iIntValue3 = num5.intValue();
                                                        } else {
                                                            iIntValue3 = 0;
                                                        }
                                                        jSONObject1118.put("top", iIntValue3);
                                                        if (num6 != null) {
                                                            iIntValue4 = num6.intValue();
                                                        } else {
                                                            iIntValue4 = 0;
                                                        }
                                                        jSONObject1118.put("right", iIntValue4);
                                                        if (num7 != null) {
                                                            iIntValue5 = num7.intValue();
                                                        } else {
                                                            iIntValue5 = 0;
                                                        }
                                                        jSONObject1118.put("bottom", iIntValue5);
                                                        jSONObject7.put("insets", jSONObject1118);
                                                        str6 = r14;
                                                        objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                        if (objInvoke3 instanceof Integer) {
                                                            num3 = (Integer) objInvoke3;
                                                        } else {
                                                            num3 = null;
                                                        }
                                                        if (num3 != null) {
                                                            jSONObject7.put("cornerRadius", num3.intValue());
                                                            if (jSONObject7.length() > 0) {
                                                                r2.put("buttonInfo", jSONObject7);
                                                            }
                                                        } else if (jSONObject7.length() > 0) {
                                                            r2.put("buttonInfo", jSONObject7);
                                                        }
                                                    } else {
                                                        JSONObject jSONObject1119 = new JSONObject();
                                                        if (num4 != null) {
                                                            iIntValue2 = num4.intValue();
                                                        } else {
                                                            iIntValue2 = 0;
                                                        }
                                                        jSONObject1119.put("left", iIntValue2);
                                                        if (num5 != null) {
                                                            iIntValue3 = num5.intValue();
                                                        } else {
                                                            iIntValue3 = 0;
                                                        }
                                                        jSONObject1119.put("top", iIntValue3);
                                                        if (num6 != null) {
                                                            iIntValue4 = num6.intValue();
                                                        } else {
                                                            iIntValue4 = 0;
                                                        }
                                                        jSONObject1119.put("right", iIntValue4);
                                                        if (num7 != null) {
                                                            iIntValue5 = num7.intValue();
                                                        } else {
                                                            iIntValue5 = 0;
                                                        }
                                                        jSONObject1119.put("bottom", iIntValue5);
                                                        jSONObject7.put("insets", jSONObject1119);
                                                        str6 = r14;
                                                        objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                        if (objInvoke3 instanceof Integer) {
                                                            num3 = (Integer) objInvoke3;
                                                        } else {
                                                            num3 = null;
                                                        }
                                                        if (num3 != null) {
                                                            jSONObject7.put("cornerRadius", num3.intValue());
                                                            if (jSONObject7.length() > 0) {
                                                                r2.put("buttonInfo", jSONObject7);
                                                            }
                                                        } else if (jSONObject7.length() > 0) {
                                                            r2.put("buttonInfo", jSONObject7);
                                                        }
                                                    }
                                                }
                                                view2 = view;
                                                ej30Var2 = ej30Var;
                                                str10 = str6;
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                            } else {
                                                view2 = view;
                                                if (view2 instanceof TextView) {
                                                    textView = (TextView) view2;
                                                    if (z) {
                                                        string = null;
                                                    } else {
                                                        string = text2.toString();
                                                    }
                                                    r2.put(str8, string);
                                                    r2.put("typography", k(textView));
                                                    jSONObject6 = new JSONObject();
                                                    if (z) {
                                                        str10 = ".stackTrace";
                                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                                        str14 = str3;
                                                        jSONArray2 = null;
                                                    } else {
                                                        text = textView.getText();
                                                        if (text instanceof Spanned) {
                                                            str10 = ".stackTrace";
                                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                                            str14 = str3;
                                                            jSONArray2 = null;
                                                        } else {
                                                            spanned = (Spanned) text;
                                                            foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                                            foregroundColorSpanArr.getClass();
                                                            if (foregroundColorSpanArr.length == 0) {
                                                                str10 = ".stackTrace";
                                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                                str14 = str3;
                                                            } else {
                                                                iArr3 = new int[length];
                                                                while (i4 < length) {
                                                                    iArr3[i4] = textView.getCurrentTextColor();
                                                                }
                                                                str10 = ".stackTrace";
                                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                                it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                                                while (it.hasNext()) {
                                                                    ForegroundColorSpan foregroundColorSpan3 = (ForegroundColorSpan) it.next();
                                                                    Iterator it4 = it;
                                                                    iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan3), 0, length);
                                                                    foregroundColor = foregroundColorSpan3.getForegroundColor();
                                                                    while (iD < iD2) {
                                                                        iArr3[iD] = foregroundColor;
                                                                    }
                                                                    it = it4;
                                                                }
                                                                jSONArray2 = new JSONArray();
                                                                i5 = 0;
                                                                while (i5 < length) {
                                                                    i6 = i5 + 1;
                                                                    while (i6 < length) {
                                                                        i6++;
                                                                    }
                                                                    JSONObject jSONObject26 = new JSONObject();
                                                                    jSONObject26.put("start", i5);
                                                                    jSONObject26.put("end", i6);
                                                                    jSONObject26.put(str3, e(iArr3[i5]));
                                                                    jSONArray2.put(jSONObject26);
                                                                    i5 = i6;
                                                                }
                                                                str14 = str3;
                                                                if (jSONArray2.length() <= 0) {
                                                                }
                                                            }
                                                            jSONArray2 = null;
                                                        }
                                                    }
                                                    if (jSONArray2 != null) {
                                                        strOptString = null;
                                                    } else {
                                                        strOptString = null;
                                                    }
                                                    if (jSONArray2 != null) {
                                                        jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                                    } else {
                                                        jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                                    }
                                                    jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                                    r2.put("textAppearance", jSONObject6);
                                                    JSONObject jSONObject27 = new JSONObject();
                                                    jSONObject27.put("gravity", p(textView.getGravity()));
                                                    jSONObject27.put("textAlignment", q(textView.getTextAlignment()));
                                                    jSONObject27.put("maxLines", textView.getMaxLines());
                                                    Unit unit117 = Unit.a;
                                                    r2.put("textLayout", jSONObject27);
                                                    if (textView instanceof EditText) {
                                                        r2.put("isPasswordField", lwi.b0(textView));
                                                        if (!z) {
                                                            if (string2.length() <= 0) {
                                                                string2 = null;
                                                            }
                                                            if (string2 != null) {
                                                                r2.put("hint", string2);
                                                            }
                                                        }
                                                    }
                                                    ej30Var2 = ej30Var;
                                                } else {
                                                    str10 = ".stackTrace";
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                    if (view2 instanceof ImageView) {
                                                        imageView = (ImageView) view2;
                                                        jSONObject5 = new JSONObject();
                                                        jSONObject5.put("scaleType", imageView.getScaleType().name());
                                                        if (imageView.getDrawable() != null) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        jSONObject5.put("hasDrawable", z4);
                                                        drawable = imageView.getDrawable();
                                                        if (drawable != null) {
                                                            jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                                            jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                                        }
                                                        if (z) {
                                                            ej30Var.getClass();
                                                            ej30Var2 = ej30Var;
                                                            strG = g(imageView, ej30Var2);
                                                            if (strG != null) {
                                                                jSONObject5.put("imageData", strG);
                                                            }
                                                        } else {
                                                            ej30Var2 = ej30Var;
                                                        }
                                                        Unit unit118 = Unit.a;
                                                        r2.put("imageInfo", jSONObject5);
                                                    } else {
                                                        ej30Var2 = ej30Var;
                                                        if (view2 instanceof ProgressBar) {
                                                            progressBar = (ProgressBar) view2;
                                                            jSONObject4 = new JSONObject();
                                                            jSONObject4.put(str2, progressBar.getProgress());
                                                            jSONObject4.put("max", progressBar.getMax());
                                                            jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                                            progressTintList = progressBar.getProgressTintList();
                                                            if (progressTintList != null) {
                                                                jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                                            }
                                                            progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                                            if (progressBackgroundTintList != null) {
                                                                jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                                            }
                                                            if (progressBar instanceof SeekBar) {
                                                                thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                                                if (thumbTintList != null) {
                                                                    str13 = "thumbTint";
                                                                    jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                                                } else {
                                                                    str13 = "thumbTint";
                                                                }
                                                                Object obj4 = obj;
                                                                str12 = LinkHeader.Parameters.Type;
                                                                r2.put(str12, obj4);
                                                            } else {
                                                                str12 = LinkHeader.Parameters.Type;
                                                                str13 = "thumbTint";
                                                            }
                                                            Unit unit119 = Unit.a;
                                                            r2.put("progressInfo", jSONObject4);
                                                        } else {
                                                            str12 = LinkHeader.Parameters.Type;
                                                            str13 = "thumbTint";
                                                            if (view2 instanceof WebView) {
                                                                z3 = z;
                                                                l(r2, (WebView) view2, z3);
                                                            }
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                            }
                                            z3 = z;
                                            str12 = LinkHeader.Parameters.Type;
                                            str13 = "thumbTint";
                                        }
                                    }
                                    if (view2 instanceof CompoundButton) {
                                        CompoundButton compoundButton3 = (CompoundButton) view2;
                                        r2.put(str12, str17);
                                        jSONObject9 = new JSONObject();
                                        jSONObject9.put(str9, compoundButton3.isChecked());
                                        numC = c(compoundButton3, "getThumbTintList");
                                        if (numC != null) {
                                            jSONObject9.put(str13, e(numC.intValue()));
                                        }
                                        numC2 = c(compoundButton3, "getTrackTintList");
                                        if (numC2 != null) {
                                            jSONObject9.put("trackTint", e(numC2.intValue()));
                                        }
                                        Unit unit1110 = Unit.a;
                                        r2.put("switchInfo", jSONObject9);
                                    }
                                    if (z2) {
                                        JSONObject jSONObject28 = new JSONObject();
                                        CardView cardView6 = (CardView) view2;
                                        jSONObject28.put(str7, e(cardView6.getCardBackgroundColor().getDefaultColor()));
                                        jSONObject28.put("cardCornerRadius", Float.valueOf(cardView6.getRadius()));
                                        jSONObject28.put("cardElevation", Float.valueOf(cardView6.getCardElevation()));
                                        Unit unit1111 = Unit.a;
                                        r2.put("cardInfo", jSONObject28);
                                    }
                                    if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                                        r2.put("isTextInputLayout", true);
                                        objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                                        if (objInvoke8 instanceof CharSequence) {
                                            charSequence = (CharSequence) objInvoke8;
                                        } else {
                                            charSequence = null;
                                        }
                                        if (charSequence != null) {
                                            if (z3) {
                                                string5 = null;
                                            } else {
                                                string5 = charSequence.toString();
                                            }
                                            r2.put("inputHint", string5);
                                        }
                                    }
                                    z5 = false;
                                    if (view2 instanceof ViewGroup) {
                                        viewGroup = (ViewGroup) view2;
                                        if (viewGroup.getChildCount() > 0) {
                                            if (!viewGroup.getClipChildren()) {
                                                r2.put("clipChildren", z5);
                                            }
                                            jSONArray3 = new JSONArray();
                                            while (r0.hasNext()) {
                                                if (view4.getVisibility() != 0) {
                                                }
                                            }
                                            if (jSONArray3.length() > 0) {
                                                r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                                            }
                                        }
                                    }
                                    return r2;
                                }
                                jSONObject3 = new JSONObject();
                                jSONObject3.put(LinkHeader.Parameters.Type, "none");
                                r30 = jSONObject11;
                                z = zC0;
                                str3 = "color";
                                str4 = ContentType.Text.TYPE;
                                str2 = "progress";
                                obj = "slider";
                                str17 = "switch";
                                jSONObject.put("background", jSONObject3);
                                str6 = "right";
                                if (view.getPaddingLeft() == 0) {
                                    JSONObject jSONObject11110 = new JSONObject();
                                    jSONObject11110.put("left", view.getPaddingLeft());
                                    jSONObject11110.put("top", view.getPaddingTop());
                                    jSONObject11110.put("right", view.getPaddingRight());
                                    jSONObject11110.put("bottom", view.getPaddingBottom());
                                    Unit unit1112 = Unit.a;
                                    jSONObject.put("padding", jSONObject11110);
                                } else {
                                    JSONObject jSONObject11111 = new JSONObject();
                                    jSONObject11111.put("left", view.getPaddingLeft());
                                    jSONObject11111.put("top", view.getPaddingTop());
                                    jSONObject11111.put("right", view.getPaddingRight());
                                    jSONObject11111.put("bottom", view.getPaddingBottom());
                                    Unit unit1113 = Unit.a;
                                    jSONObject.put("padding", jSONObject11111);
                                }
                                z2 = view instanceof CardView;
                                if (z2) {
                                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                                    if (jSONObjectOptJSONObject2 == null) {
                                        jSONObjectOptJSONObject2 = new JSONObject();
                                    }
                                    jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                                    CardView cardView7 = (CardView) view;
                                    jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView7.getCardBackgroundColor().getDefaultColor()));
                                    jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView7.getRadius()));
                                    jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView7.getCardElevation()));
                                    jSONObject.put("background", jSONObjectOptJSONObject2);
                                }
                                r2 = r30;
                                r2.put("style", jSONObject);
                                if (view.getTranslationX() == 0.0f) {
                                    JSONObject jSONObject11112 = new JSONObject();
                                    jSONObject11112.put("translationX", Float.valueOf(view.getTranslationX()));
                                    jSONObject11112.put("translationY", Float.valueOf(view.getTranslationY()));
                                    jSONObject11112.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                    jSONObject11112.put("rotation", Float.valueOf(view.getRotation()));
                                    jSONObject11112.put("rotationX", Float.valueOf(view.getRotationX()));
                                    jSONObject11112.put("rotationY", Float.valueOf(view.getRotationY()));
                                    jSONObject11112.put("scaleX", Float.valueOf(view.getScaleX()));
                                    jSONObject11112.put("scaleY", Float.valueOf(view.getScaleY()));
                                    jSONObject11112.put("pivotX", Float.valueOf(view.getPivotX()));
                                    jSONObject11112.put("pivotY", Float.valueOf(view.getPivotY()));
                                    r2.put("transform", jSONObject11112);
                                } else {
                                    JSONObject jSONObject11113 = new JSONObject();
                                    jSONObject11113.put("translationX", Float.valueOf(view.getTranslationX()));
                                    jSONObject11113.put("translationY", Float.valueOf(view.getTranslationY()));
                                    jSONObject11113.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                    jSONObject11113.put("rotation", Float.valueOf(view.getRotation()));
                                    jSONObject11113.put("rotationX", Float.valueOf(view.getRotationX()));
                                    jSONObject11113.put("rotationY", Float.valueOf(view.getRotationY()));
                                    jSONObject11113.put("scaleX", Float.valueOf(view.getScaleX()));
                                    jSONObject11113.put("scaleY", Float.valueOf(view.getScaleY()));
                                    jSONObject11113.put("pivotX", Float.valueOf(view.getPivotX()));
                                    jSONObject11113.put("pivotY", Float.valueOf(view.getPivotY()));
                                    r2.put("transform", jSONObject11113);
                                }
                                if (view instanceof CheckBox) {
                                    CheckBox checkBox4 = (CheckBox) view;
                                    jSONObject10 = new JSONObject();
                                    jSONObject10.put("checked", checkBox4.isChecked());
                                    numD2 = d(checkBox4);
                                    if (numD2 != null) {
                                        jSONObject10.put("buttonTint", e(numD2.intValue()));
                                    }
                                    Unit unit1114 = Unit.a;
                                    r2.put("checkboxInfo", jSONObject10);
                                    if (z) {
                                        string6 = null;
                                    } else {
                                        string6 = text5.toString();
                                    }
                                    r2.put(str4, string6);
                                    JSONObject jSONObject11114 = new JSONObject();
                                    jSONObject11114.put("textColor", e(checkBox4.getCurrentTextColor()));
                                    r2.put("textAppearance", jSONObject11114);
                                    view2 = view;
                                    str13 = "thumbTint";
                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                    str9 = "checked";
                                    str7 = "cardBackgroundColor";
                                    str10 = ".stackTrace";
                                    z3 = z;
                                    str12 = LinkHeader.Parameters.Type;
                                    ej30Var2 = ej30Var;
                                } else {
                                    str7 = "cardBackgroundColor";
                                    str8 = str4;
                                    if (view instanceof RadioButton) {
                                        RadioButton radioButton4 = (RadioButton) view;
                                        jSONObject8 = new JSONObject();
                                        jSONObject8.put("checked", radioButton4.isChecked());
                                        numD = d(radioButton4);
                                        if (numD != null) {
                                            jSONObject8.put("buttonTint", e(numD.intValue()));
                                        }
                                        Unit unit1115 = Unit.a;
                                        r2.put("radioInfo", jSONObject8);
                                        if (z) {
                                            string4 = null;
                                        } else {
                                            string4 = text4.toString();
                                        }
                                        r2.put(str8, string4);
                                        JSONObject jSONObject11115 = new JSONObject();
                                        jSONObject11115.put("textColor", e(radioButton4.getCurrentTextColor()));
                                        r2.put("textAppearance", jSONObject11115);
                                        ej30Var2 = ej30Var;
                                        view2 = view;
                                        str13 = "thumbTint";
                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                        str9 = "checked";
                                        str10 = ".stackTrace";
                                        z3 = z;
                                        str12 = LinkHeader.Parameters.Type;
                                    } else {
                                        str9 = "checked";
                                        if (view instanceof Button) {
                                            button = (Button) view;
                                            if (z) {
                                                string3 = null;
                                            } else {
                                                string3 = text3.toString();
                                            }
                                            r2.put(str8, string3);
                                            r2.put("typography", k(button));
                                            JSONObject jSONObject11116 = new JSONObject();
                                            jSONObject11116.put("textColor", e(button.getCurrentTextColor()));
                                            Unit unit1116 = Unit.a;
                                            r2.put("textAppearance", jSONObject11116);
                                            JSONObject jSONObject11117 = new JSONObject();
                                            jSONObject11117.put("gravity", p(button.getGravity()));
                                            jSONObject11117.put("textAlignment", q(button.getTextAlignment()));
                                            jSONObject11117.put("maxLines", button.getMaxLines());
                                            r2.put("textLayout", jSONObject11117);
                                            if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                                str6 = ".stackTrace";
                                            } else {
                                                cls = button.getClass();
                                                jSONObject7 = new JSONObject();
                                                objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                                if (objInvoke4 instanceof Integer) {
                                                    num4 = (Integer) objInvoke4;
                                                } else {
                                                    num4 = null;
                                                }
                                                objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                                if (objInvoke5 instanceof Integer) {
                                                    num5 = (Integer) objInvoke5;
                                                } else {
                                                    num5 = null;
                                                }
                                                objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                                if (objInvoke6 instanceof Integer) {
                                                    num6 = (Integer) objInvoke6;
                                                } else {
                                                    num6 = null;
                                                }
                                                objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                                if (objInvoke7 instanceof Integer) {
                                                    num7 = (Integer) objInvoke7;
                                                } else {
                                                    num7 = null;
                                                }
                                                if (num4 == null) {
                                                    JSONObject jSONObject11118 = new JSONObject();
                                                    if (num4 != null) {
                                                        iIntValue2 = num4.intValue();
                                                    } else {
                                                        iIntValue2 = 0;
                                                    }
                                                    jSONObject11118.put("left", iIntValue2);
                                                    if (num5 != null) {
                                                        iIntValue3 = num5.intValue();
                                                    } else {
                                                        iIntValue3 = 0;
                                                    }
                                                    jSONObject11118.put("top", iIntValue3);
                                                    if (num6 != null) {
                                                        iIntValue4 = num6.intValue();
                                                    } else {
                                                        iIntValue4 = 0;
                                                    }
                                                    jSONObject11118.put("right", iIntValue4);
                                                    if (num7 != null) {
                                                        iIntValue5 = num7.intValue();
                                                    } else {
                                                        iIntValue5 = 0;
                                                    }
                                                    jSONObject11118.put("bottom", iIntValue5);
                                                    jSONObject7.put("insets", jSONObject11118);
                                                    str6 = r14;
                                                    objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                    if (objInvoke3 instanceof Integer) {
                                                        num3 = (Integer) objInvoke3;
                                                    } else {
                                                        num3 = null;
                                                    }
                                                    if (num3 != null) {
                                                        jSONObject7.put("cornerRadius", num3.intValue());
                                                        if (jSONObject7.length() > 0) {
                                                            r2.put("buttonInfo", jSONObject7);
                                                        }
                                                    } else if (jSONObject7.length() > 0) {
                                                        r2.put("buttonInfo", jSONObject7);
                                                    }
                                                } else {
                                                    JSONObject jSONObject11119 = new JSONObject();
                                                    if (num4 != null) {
                                                        iIntValue2 = num4.intValue();
                                                    } else {
                                                        iIntValue2 = 0;
                                                    }
                                                    jSONObject11119.put("left", iIntValue2);
                                                    if (num5 != null) {
                                                        iIntValue3 = num5.intValue();
                                                    } else {
                                                        iIntValue3 = 0;
                                                    }
                                                    jSONObject11119.put("top", iIntValue3);
                                                    if (num6 != null) {
                                                        iIntValue4 = num6.intValue();
                                                    } else {
                                                        iIntValue4 = 0;
                                                    }
                                                    jSONObject11119.put("right", iIntValue4);
                                                    if (num7 != null) {
                                                        iIntValue5 = num7.intValue();
                                                    } else {
                                                        iIntValue5 = 0;
                                                    }
                                                    jSONObject11119.put("bottom", iIntValue5);
                                                    jSONObject7.put("insets", jSONObject11119);
                                                    str6 = r14;
                                                    objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                    if (objInvoke3 instanceof Integer) {
                                                        num3 = (Integer) objInvoke3;
                                                    } else {
                                                        num3 = null;
                                                    }
                                                    if (num3 != null) {
                                                        jSONObject7.put("cornerRadius", num3.intValue());
                                                        if (jSONObject7.length() > 0) {
                                                            r2.put("buttonInfo", jSONObject7);
                                                        }
                                                    } else if (jSONObject7.length() > 0) {
                                                        r2.put("buttonInfo", jSONObject7);
                                                    }
                                                }
                                            }
                                            view2 = view;
                                            ej30Var2 = ej30Var;
                                            str10 = str6;
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                        } else {
                                            view2 = view;
                                            if (view2 instanceof TextView) {
                                                textView = (TextView) view2;
                                                if (z) {
                                                    string = null;
                                                } else {
                                                    string = text2.toString();
                                                }
                                                r2.put(str8, string);
                                                r2.put("typography", k(textView));
                                                jSONObject6 = new JSONObject();
                                                if (z) {
                                                    str10 = ".stackTrace";
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                    str14 = str3;
                                                    jSONArray2 = null;
                                                } else {
                                                    text = textView.getText();
                                                    if (text instanceof Spanned) {
                                                        str10 = ".stackTrace";
                                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                                        str14 = str3;
                                                        jSONArray2 = null;
                                                    } else {
                                                        spanned = (Spanned) text;
                                                        foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                                        foregroundColorSpanArr.getClass();
                                                        if (foregroundColorSpanArr.length == 0) {
                                                            str10 = ".stackTrace";
                                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                                            str14 = str3;
                                                        } else {
                                                            iArr3 = new int[length];
                                                            while (i4 < length) {
                                                                iArr3[i4] = textView.getCurrentTextColor();
                                                            }
                                                            str10 = ".stackTrace";
                                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                                            it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                                            while (it.hasNext()) {
                                                                ForegroundColorSpan foregroundColorSpan4 = (ForegroundColorSpan) it.next();
                                                                Iterator it5 = it;
                                                                iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan4), 0, length);
                                                                foregroundColor = foregroundColorSpan4.getForegroundColor();
                                                                while (iD < iD2) {
                                                                    iArr3[iD] = foregroundColor;
                                                                }
                                                                it = it5;
                                                            }
                                                            jSONArray2 = new JSONArray();
                                                            i5 = 0;
                                                            while (i5 < length) {
                                                                i6 = i5 + 1;
                                                                while (i6 < length) {
                                                                    i6++;
                                                                }
                                                                JSONObject jSONObject29 = new JSONObject();
                                                                jSONObject29.put("start", i5);
                                                                jSONObject29.put("end", i6);
                                                                jSONObject29.put(str3, e(iArr3[i5]));
                                                                jSONArray2.put(jSONObject29);
                                                                i5 = i6;
                                                            }
                                                            str14 = str3;
                                                            if (jSONArray2.length() <= 0) {
                                                            }
                                                        }
                                                        jSONArray2 = null;
                                                    }
                                                }
                                                if (jSONArray2 != null) {
                                                    strOptString = null;
                                                } else {
                                                    strOptString = null;
                                                }
                                                if (jSONArray2 != null) {
                                                    jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                                } else {
                                                    jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                                }
                                                jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                                r2.put("textAppearance", jSONObject6);
                                                JSONObject jSONObject210 = new JSONObject();
                                                jSONObject210.put("gravity", p(textView.getGravity()));
                                                jSONObject210.put("textAlignment", q(textView.getTextAlignment()));
                                                jSONObject210.put("maxLines", textView.getMaxLines());
                                                Unit unit1117 = Unit.a;
                                                r2.put("textLayout", jSONObject210);
                                                if (textView instanceof EditText) {
                                                    r2.put("isPasswordField", lwi.b0(textView));
                                                    if (!z) {
                                                        if (string2.length() <= 0) {
                                                            string2 = null;
                                                        }
                                                        if (string2 != null) {
                                                            r2.put("hint", string2);
                                                        }
                                                    }
                                                }
                                                ej30Var2 = ej30Var;
                                            } else {
                                                str10 = ".stackTrace";
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                if (view2 instanceof ImageView) {
                                                    imageView = (ImageView) view2;
                                                    jSONObject5 = new JSONObject();
                                                    jSONObject5.put("scaleType", imageView.getScaleType().name());
                                                    if (imageView.getDrawable() != null) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    jSONObject5.put("hasDrawable", z4);
                                                    drawable = imageView.getDrawable();
                                                    if (drawable != null) {
                                                        jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                                        jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                                    }
                                                    if (z) {
                                                        ej30Var.getClass();
                                                        ej30Var2 = ej30Var;
                                                        strG = g(imageView, ej30Var2);
                                                        if (strG != null) {
                                                            jSONObject5.put("imageData", strG);
                                                        }
                                                    } else {
                                                        ej30Var2 = ej30Var;
                                                    }
                                                    Unit unit1118 = Unit.a;
                                                    r2.put("imageInfo", jSONObject5);
                                                } else {
                                                    ej30Var2 = ej30Var;
                                                    if (view2 instanceof ProgressBar) {
                                                        progressBar = (ProgressBar) view2;
                                                        jSONObject4 = new JSONObject();
                                                        jSONObject4.put(str2, progressBar.getProgress());
                                                        jSONObject4.put("max", progressBar.getMax());
                                                        jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                                        progressTintList = progressBar.getProgressTintList();
                                                        if (progressTintList != null) {
                                                            jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                                        }
                                                        progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                                        if (progressBackgroundTintList != null) {
                                                            jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                                        }
                                                        if (progressBar instanceof SeekBar) {
                                                            thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                                            if (thumbTintList != null) {
                                                                str13 = "thumbTint";
                                                                jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                                            } else {
                                                                str13 = "thumbTint";
                                                            }
                                                            Object obj5 = obj;
                                                            str12 = LinkHeader.Parameters.Type;
                                                            r2.put(str12, obj5);
                                                        } else {
                                                            str12 = LinkHeader.Parameters.Type;
                                                            str13 = "thumbTint";
                                                        }
                                                        Unit unit1119 = Unit.a;
                                                        r2.put("progressInfo", jSONObject4);
                                                    } else {
                                                        str12 = LinkHeader.Parameters.Type;
                                                        str13 = "thumbTint";
                                                        if (view2 instanceof WebView) {
                                                            z3 = z;
                                                            l(r2, (WebView) view2, z3);
                                                        }
                                                    }
                                                    z3 = z;
                                                }
                                            }
                                        }
                                        z3 = z;
                                        str12 = LinkHeader.Parameters.Type;
                                        str13 = "thumbTint";
                                    }
                                }
                                if (view2 instanceof CompoundButton) {
                                    CompoundButton compoundButton4 = (CompoundButton) view2;
                                    r2.put(str12, str17);
                                    jSONObject9 = new JSONObject();
                                    jSONObject9.put(str9, compoundButton4.isChecked());
                                    numC = c(compoundButton4, "getThumbTintList");
                                    if (numC != null) {
                                        jSONObject9.put(str13, e(numC.intValue()));
                                    }
                                    numC2 = c(compoundButton4, "getTrackTintList");
                                    if (numC2 != null) {
                                        jSONObject9.put("trackTint", e(numC2.intValue()));
                                    }
                                    Unit unit11110 = Unit.a;
                                    r2.put("switchInfo", jSONObject9);
                                }
                                if (z2) {
                                    JSONObject jSONObject211 = new JSONObject();
                                    CardView cardView8 = (CardView) view2;
                                    jSONObject211.put(str7, e(cardView8.getCardBackgroundColor().getDefaultColor()));
                                    jSONObject211.put("cardCornerRadius", Float.valueOf(cardView8.getRadius()));
                                    jSONObject211.put("cardElevation", Float.valueOf(cardView8.getCardElevation()));
                                    Unit unit11111 = Unit.a;
                                    r2.put("cardInfo", jSONObject211);
                                }
                                if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                                    r2.put("isTextInputLayout", true);
                                    objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                                    if (objInvoke8 instanceof CharSequence) {
                                        charSequence = (CharSequence) objInvoke8;
                                    } else {
                                        charSequence = null;
                                    }
                                    if (charSequence != null) {
                                        if (z3) {
                                            string5 = null;
                                        } else {
                                            string5 = charSequence.toString();
                                        }
                                        r2.put("inputHint", string5);
                                    }
                                }
                                z5 = false;
                                if (view2 instanceof ViewGroup) {
                                    viewGroup = (ViewGroup) view2;
                                    if (viewGroup.getChildCount() > 0) {
                                        if (!viewGroup.getClipChildren()) {
                                            r2.put("clipChildren", z5);
                                        }
                                        jSONArray3 = new JSONArray();
                                        while (r0.hasNext()) {
                                            if (view4.getVisibility() != 0) {
                                            }
                                        }
                                        if (jSONArray3.length() > 0) {
                                            r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                                        }
                                    }
                                }
                                return r2;
                            }
                            str = "button";
                        }
                        str = "radio";
                        jSONObject11.put(LinkHeader.Parameters.Type, str);
                        jSONObject11.put("className", view.getClass().getSimpleName());
                        jSONObject11.put("fullClassName", view.getClass().getName());
                        JSONObject jSONObject121 = new JSONObject();
                        jSONObject121.put("x", iArr5[0] - iArr2[0]);
                        jSONObject121.put("y", iArr5[c] - iArr2[c]);
                        jSONObject121.put("width", view.getWidth());
                        jSONObject121.put("height", view.getHeight());
                        Unit unit22 = Unit.a;
                        jSONObject11.put("frame", jSONObject121);
                        r6 = c;
                        jSONObject11.put("visible", r6);
                        jSONObject11.put("alpha", Float.valueOf(view.getAlpha()));
                        zC0 = lwi.c0(view);
                        jSONObject11.put("redacted", zC0);
                        if (view instanceof nl30) {
                            jSONObject11.put("surveyPlaceholder", r6);
                        }
                        jSONObject = new JSONObject();
                        background = view.getBackground();
                        int[] iArr9 = iArr2;
                        if (background != null) {
                            if (background instanceof ColorDrawable) {
                                jSONObject3 = new JSONObject();
                                jSONObject3.put(LinkHeader.Parameters.Type, "color");
                                jSONObject3.put("color", e(((ColorDrawable) background).getColor()));
                            } else if (background instanceof GradientDrawable) {
                                GradientDrawable gradientDrawable3 = (GradientDrawable) background;
                                jSONObject3 = new JSONObject();
                                jSONObject3.put(LinkHeader.Parameters.Type, "gradient");
                                colors = gradientDrawable3.getColors();
                                if (colors != null) {
                                    jSONArray = new JSONArray();
                                    while (i3 < r13) {
                                        jSONArray.put(e(i7));
                                    }
                                    Unit unit23 = Unit.a;
                                    jSONObject3.put("colors", jSONArray);
                                }
                                cornerRadius = gradientDrawable3.getCornerRadius();
                                if (cornerRadius > 0.0f) {
                                    jSONObject3.put("cornerRadius", Float.valueOf(cornerRadius));
                                }
                                shape = gradientDrawable3.getShape();
                                str5 = "rectangle";
                                if (shape != 0) {
                                    str5 = "oval";
                                }
                                jSONObject3.put("shape", str5);
                                r30 = jSONObject11;
                                z = zC0;
                                str3 = "color";
                                str4 = ContentType.Text.TYPE;
                                str2 = "progress";
                                obj = "slider";
                            } else {
                                str17 = "switch";
                                String name5 = background.getClass().getName();
                                z = zC0;
                                zM = c.m(name5, "ReactViewBackgroundDrawable", false);
                                obj = "slider";
                                str2 = "progress";
                                str3 = "color";
                                str4 = ContentType.Text.TYPE;
                                if (zM) {
                                    r30 = jSONObject11;
                                    name = background.getClass().getName();
                                    if (c.m(name, "ReactViewBackgroundDrawable", false)) {
                                        objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                        if (objInvoke instanceof Integer) {
                                            num = (Integer) objInvoke;
                                        } else {
                                            num = null;
                                        }
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        fT = t(background);
                                        pairR = r(background);
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                        jSONObject2.put("solidColor", e(iIntValue));
                                        if (fT != null) {
                                            jSONObject2.put("cornerRadius", fT);
                                        }
                                        if (pairR != null) {
                                            jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                            jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                        }
                                        jSONObject2.put("isReactBackground", true);
                                    } else {
                                        objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                        if (objInvoke instanceof Integer) {
                                            num = (Integer) objInvoke;
                                        } else {
                                            num = null;
                                        }
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        fT = t(background);
                                        pairR = r(background);
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                        jSONObject2.put("solidColor", e(iIntValue));
                                        if (fT != null) {
                                            jSONObject2.put("cornerRadius", fT);
                                        }
                                        if (pairR != null) {
                                            jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                            jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                        }
                                        jSONObject2.put("isReactBackground", true);
                                    }
                                    jSONObject3 = jSONObject2;
                                } else {
                                    r30 = jSONObject11;
                                    name = background.getClass().getName();
                                    if (c.m(name, "ReactViewBackgroundDrawable", false)) {
                                        objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                        if (objInvoke instanceof Integer) {
                                            num = (Integer) objInvoke;
                                        } else {
                                            num = null;
                                        }
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        fT = t(background);
                                        pairR = r(background);
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                        jSONObject2.put("solidColor", e(iIntValue));
                                        if (fT != null) {
                                            jSONObject2.put("cornerRadius", fT);
                                        }
                                        if (pairR != null) {
                                            jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                            jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                        }
                                        jSONObject2.put("isReactBackground", true);
                                    } else {
                                        objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                        if (objInvoke instanceof Integer) {
                                            num = (Integer) objInvoke;
                                        } else {
                                            num = null;
                                        }
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        fT = t(background);
                                        pairR = r(background);
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                        jSONObject2.put("solidColor", e(iIntValue));
                                        if (fT != null) {
                                            jSONObject2.put("cornerRadius", fT);
                                        }
                                        if (pairR != null) {
                                            jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                            jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                        }
                                        jSONObject2.put("isReactBackground", true);
                                    }
                                    jSONObject3 = jSONObject2;
                                }
                                if (jSONObject3 == null) {
                                    jSONObject3 = new JSONObject();
                                    jSONObject3.put(LinkHeader.Parameters.Type, "drawable");
                                    jSONObject3.put("drawableClass", background.getClass().getSimpleName());
                                    if (background instanceof RippleDrawable) {
                                        jSONObject3.put("isRipple", true);
                                    }
                                    strArr = new String[]{"getFillColor", "getTintList"};
                                    i = 0;
                                    while (true) {
                                        if (i >= 2) {
                                            numValueOf = null;
                                            break;
                                        }
                                        objInvoke2 = background.getClass().getMethod(strArr[i], null).invoke(background, null);
                                        if (objInvoke2 instanceof ColorStateList) {
                                            colorStateList = (ColorStateList) objInvoke2;
                                        } else {
                                            colorStateList = null;
                                        }
                                        if (colorStateList != null) {
                                            numValueOf = Integer.valueOf(colorStateList.getDefaultColor());
                                        } else {
                                            numValueOf = null;
                                        }
                                        if (numValueOf == null) {
                                            continue;
                                        }
                                        i++;
                                    }
                                    if (numValueOf != null) {
                                        jSONObject3.put("tintColor", e(numValueOf.intValue()));
                                    }
                                }
                            }
                            jSONObject.put("background", jSONObject3);
                            str6 = "right";
                            if (view.getPaddingLeft() == 0) {
                                JSONObject jSONObject111110 = new JSONObject();
                                jSONObject111110.put("left", view.getPaddingLeft());
                                jSONObject111110.put("top", view.getPaddingTop());
                                jSONObject111110.put("right", view.getPaddingRight());
                                jSONObject111110.put("bottom", view.getPaddingBottom());
                                Unit unit11112 = Unit.a;
                                jSONObject.put("padding", jSONObject111110);
                            } else {
                                JSONObject jSONObject111111 = new JSONObject();
                                jSONObject111111.put("left", view.getPaddingLeft());
                                jSONObject111111.put("top", view.getPaddingTop());
                                jSONObject111111.put("right", view.getPaddingRight());
                                jSONObject111111.put("bottom", view.getPaddingBottom());
                                Unit unit11113 = Unit.a;
                                jSONObject.put("padding", jSONObject111111);
                            }
                            z2 = view instanceof CardView;
                            if (z2) {
                                jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                                if (jSONObjectOptJSONObject2 == null) {
                                    jSONObjectOptJSONObject2 = new JSONObject();
                                }
                                jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                                CardView cardView9 = (CardView) view;
                                jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView9.getCardBackgroundColor().getDefaultColor()));
                                jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView9.getRadius()));
                                jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView9.getCardElevation()));
                                jSONObject.put("background", jSONObjectOptJSONObject2);
                            }
                            r2 = r30;
                            r2.put("style", jSONObject);
                            if (view.getTranslationX() == 0.0f) {
                                JSONObject jSONObject111112 = new JSONObject();
                                jSONObject111112.put("translationX", Float.valueOf(view.getTranslationX()));
                                jSONObject111112.put("translationY", Float.valueOf(view.getTranslationY()));
                                jSONObject111112.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                jSONObject111112.put("rotation", Float.valueOf(view.getRotation()));
                                jSONObject111112.put("rotationX", Float.valueOf(view.getRotationX()));
                                jSONObject111112.put("rotationY", Float.valueOf(view.getRotationY()));
                                jSONObject111112.put("scaleX", Float.valueOf(view.getScaleX()));
                                jSONObject111112.put("scaleY", Float.valueOf(view.getScaleY()));
                                jSONObject111112.put("pivotX", Float.valueOf(view.getPivotX()));
                                jSONObject111112.put("pivotY", Float.valueOf(view.getPivotY()));
                                r2.put("transform", jSONObject111112);
                            } else {
                                JSONObject jSONObject111113 = new JSONObject();
                                jSONObject111113.put("translationX", Float.valueOf(view.getTranslationX()));
                                jSONObject111113.put("translationY", Float.valueOf(view.getTranslationY()));
                                jSONObject111113.put("translationZ", Float.valueOf(view.getTranslationZ()));
                                jSONObject111113.put("rotation", Float.valueOf(view.getRotation()));
                                jSONObject111113.put("rotationX", Float.valueOf(view.getRotationX()));
                                jSONObject111113.put("rotationY", Float.valueOf(view.getRotationY()));
                                jSONObject111113.put("scaleX", Float.valueOf(view.getScaleX()));
                                jSONObject111113.put("scaleY", Float.valueOf(view.getScaleY()));
                                jSONObject111113.put("pivotX", Float.valueOf(view.getPivotX()));
                                jSONObject111113.put("pivotY", Float.valueOf(view.getPivotY()));
                                r2.put("transform", jSONObject111113);
                            }
                            if (view instanceof CheckBox) {
                                CheckBox checkBox5 = (CheckBox) view;
                                jSONObject10 = new JSONObject();
                                jSONObject10.put("checked", checkBox5.isChecked());
                                numD2 = d(checkBox5);
                                if (numD2 != null) {
                                    jSONObject10.put("buttonTint", e(numD2.intValue()));
                                }
                                Unit unit11114 = Unit.a;
                                r2.put("checkboxInfo", jSONObject10);
                                if (z) {
                                    string6 = null;
                                } else {
                                    string6 = text5.toString();
                                }
                                r2.put(str4, string6);
                                JSONObject jSONObject111114 = new JSONObject();
                                jSONObject111114.put("textColor", e(checkBox5.getCurrentTextColor()));
                                r2.put("textAppearance", jSONObject111114);
                                view2 = view;
                                str13 = "thumbTint";
                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                str9 = "checked";
                                str7 = "cardBackgroundColor";
                                str10 = ".stackTrace";
                                z3 = z;
                                str12 = LinkHeader.Parameters.Type;
                                ej30Var2 = ej30Var;
                            } else {
                                str7 = "cardBackgroundColor";
                                str8 = str4;
                                if (view instanceof RadioButton) {
                                    RadioButton radioButton5 = (RadioButton) view;
                                    jSONObject8 = new JSONObject();
                                    jSONObject8.put("checked", radioButton5.isChecked());
                                    numD = d(radioButton5);
                                    if (numD != null) {
                                        jSONObject8.put("buttonTint", e(numD.intValue()));
                                    }
                                    Unit unit11115 = Unit.a;
                                    r2.put("radioInfo", jSONObject8);
                                    if (z) {
                                        string4 = null;
                                    } else {
                                        string4 = text4.toString();
                                    }
                                    r2.put(str8, string4);
                                    JSONObject jSONObject111115 = new JSONObject();
                                    jSONObject111115.put("textColor", e(radioButton5.getCurrentTextColor()));
                                    r2.put("textAppearance", jSONObject111115);
                                    ej30Var2 = ej30Var;
                                    view2 = view;
                                    str13 = "thumbTint";
                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                    str9 = "checked";
                                    str10 = ".stackTrace";
                                    z3 = z;
                                    str12 = LinkHeader.Parameters.Type;
                                } else {
                                    str9 = "checked";
                                    if (view instanceof Button) {
                                        button = (Button) view;
                                        if (z) {
                                            string3 = null;
                                        } else {
                                            string3 = text3.toString();
                                        }
                                        r2.put(str8, string3);
                                        r2.put("typography", k(button));
                                        JSONObject jSONObject111116 = new JSONObject();
                                        jSONObject111116.put("textColor", e(button.getCurrentTextColor()));
                                        Unit unit11116 = Unit.a;
                                        r2.put("textAppearance", jSONObject111116);
                                        JSONObject jSONObject111117 = new JSONObject();
                                        jSONObject111117.put("gravity", p(button.getGravity()));
                                        jSONObject111117.put("textAlignment", q(button.getTextAlignment()));
                                        jSONObject111117.put("maxLines", button.getMaxLines());
                                        r2.put("textLayout", jSONObject111117);
                                        if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                            str6 = ".stackTrace";
                                        } else {
                                            cls = button.getClass();
                                            jSONObject7 = new JSONObject();
                                            objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                            if (objInvoke4 instanceof Integer) {
                                                num4 = (Integer) objInvoke4;
                                            } else {
                                                num4 = null;
                                            }
                                            objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                            if (objInvoke5 instanceof Integer) {
                                                num5 = (Integer) objInvoke5;
                                            } else {
                                                num5 = null;
                                            }
                                            objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                            if (objInvoke6 instanceof Integer) {
                                                num6 = (Integer) objInvoke6;
                                            } else {
                                                num6 = null;
                                            }
                                            objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                            if (objInvoke7 instanceof Integer) {
                                                num7 = (Integer) objInvoke7;
                                            } else {
                                                num7 = null;
                                            }
                                            if (num4 == null) {
                                                JSONObject jSONObject111118 = new JSONObject();
                                                if (num4 != null) {
                                                    iIntValue2 = num4.intValue();
                                                } else {
                                                    iIntValue2 = 0;
                                                }
                                                jSONObject111118.put("left", iIntValue2);
                                                if (num5 != null) {
                                                    iIntValue3 = num5.intValue();
                                                } else {
                                                    iIntValue3 = 0;
                                                }
                                                jSONObject111118.put("top", iIntValue3);
                                                if (num6 != null) {
                                                    iIntValue4 = num6.intValue();
                                                } else {
                                                    iIntValue4 = 0;
                                                }
                                                jSONObject111118.put("right", iIntValue4);
                                                if (num7 != null) {
                                                    iIntValue5 = num7.intValue();
                                                } else {
                                                    iIntValue5 = 0;
                                                }
                                                jSONObject111118.put("bottom", iIntValue5);
                                                jSONObject7.put("insets", jSONObject111118);
                                                str6 = r14;
                                                objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                if (objInvoke3 instanceof Integer) {
                                                    num3 = (Integer) objInvoke3;
                                                } else {
                                                    num3 = null;
                                                }
                                                if (num3 != null) {
                                                    jSONObject7.put("cornerRadius", num3.intValue());
                                                    if (jSONObject7.length() > 0) {
                                                        r2.put("buttonInfo", jSONObject7);
                                                    }
                                                } else if (jSONObject7.length() > 0) {
                                                    r2.put("buttonInfo", jSONObject7);
                                                }
                                            } else {
                                                JSONObject jSONObject111119 = new JSONObject();
                                                if (num4 != null) {
                                                    iIntValue2 = num4.intValue();
                                                } else {
                                                    iIntValue2 = 0;
                                                }
                                                jSONObject111119.put("left", iIntValue2);
                                                if (num5 != null) {
                                                    iIntValue3 = num5.intValue();
                                                } else {
                                                    iIntValue3 = 0;
                                                }
                                                jSONObject111119.put("top", iIntValue3);
                                                if (num6 != null) {
                                                    iIntValue4 = num6.intValue();
                                                } else {
                                                    iIntValue4 = 0;
                                                }
                                                jSONObject111119.put("right", iIntValue4);
                                                if (num7 != null) {
                                                    iIntValue5 = num7.intValue();
                                                } else {
                                                    iIntValue5 = 0;
                                                }
                                                jSONObject111119.put("bottom", iIntValue5);
                                                jSONObject7.put("insets", jSONObject111119);
                                                str6 = r14;
                                                objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                                if (objInvoke3 instanceof Integer) {
                                                    num3 = (Integer) objInvoke3;
                                                } else {
                                                    num3 = null;
                                                }
                                                if (num3 != null) {
                                                    jSONObject7.put("cornerRadius", num3.intValue());
                                                    if (jSONObject7.length() > 0) {
                                                        r2.put("buttonInfo", jSONObject7);
                                                    }
                                                } else if (jSONObject7.length() > 0) {
                                                    r2.put("buttonInfo", jSONObject7);
                                                }
                                            }
                                        }
                                        view2 = view;
                                        ej30Var2 = ej30Var;
                                        str10 = str6;
                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                    } else {
                                        view2 = view;
                                        if (view2 instanceof TextView) {
                                            textView = (TextView) view2;
                                            if (z) {
                                                string = null;
                                            } else {
                                                string = text2.toString();
                                            }
                                            r2.put(str8, string);
                                            r2.put("typography", k(textView));
                                            jSONObject6 = new JSONObject();
                                            if (z) {
                                                str10 = ".stackTrace";
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                str14 = str3;
                                                jSONArray2 = null;
                                            } else {
                                                text = textView.getText();
                                                if (text instanceof Spanned) {
                                                    str10 = ".stackTrace";
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                    str14 = str3;
                                                    jSONArray2 = null;
                                                } else {
                                                    spanned = (Spanned) text;
                                                    foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                                    foregroundColorSpanArr.getClass();
                                                    if (foregroundColorSpanArr.length == 0) {
                                                        str10 = ".stackTrace";
                                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                                        str14 = str3;
                                                    } else {
                                                        iArr3 = new int[length];
                                                        while (i4 < length) {
                                                            iArr3[i4] = textView.getCurrentTextColor();
                                                        }
                                                        str10 = ".stackTrace";
                                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                                        it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                                        while (it.hasNext()) {
                                                            ForegroundColorSpan foregroundColorSpan5 = (ForegroundColorSpan) it.next();
                                                            Iterator it6 = it;
                                                            iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan5), 0, length);
                                                            foregroundColor = foregroundColorSpan5.getForegroundColor();
                                                            while (iD < iD2) {
                                                                iArr3[iD] = foregroundColor;
                                                            }
                                                            it = it6;
                                                        }
                                                        jSONArray2 = new JSONArray();
                                                        i5 = 0;
                                                        while (i5 < length) {
                                                            i6 = i5 + 1;
                                                            while (i6 < length) {
                                                                i6++;
                                                            }
                                                            JSONObject jSONObject212 = new JSONObject();
                                                            jSONObject212.put("start", i5);
                                                            jSONObject212.put("end", i6);
                                                            jSONObject212.put(str3, e(iArr3[i5]));
                                                            jSONArray2.put(jSONObject212);
                                                            i5 = i6;
                                                        }
                                                        str14 = str3;
                                                        if (jSONArray2.length() <= 0) {
                                                        }
                                                    }
                                                    jSONArray2 = null;
                                                }
                                            }
                                            if (jSONArray2 != null) {
                                                strOptString = null;
                                            } else {
                                                strOptString = null;
                                            }
                                            if (jSONArray2 != null) {
                                                jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                            } else {
                                                jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                            }
                                            jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                            r2.put("textAppearance", jSONObject6);
                                            JSONObject jSONObject213 = new JSONObject();
                                            jSONObject213.put("gravity", p(textView.getGravity()));
                                            jSONObject213.put("textAlignment", q(textView.getTextAlignment()));
                                            jSONObject213.put("maxLines", textView.getMaxLines());
                                            Unit unit11117 = Unit.a;
                                            r2.put("textLayout", jSONObject213);
                                            if (textView instanceof EditText) {
                                                r2.put("isPasswordField", lwi.b0(textView));
                                                if (!z) {
                                                    if (string2.length() <= 0) {
                                                        string2 = null;
                                                    }
                                                    if (string2 != null) {
                                                        r2.put("hint", string2);
                                                    }
                                                }
                                            }
                                            ej30Var2 = ej30Var;
                                        } else {
                                            str10 = ".stackTrace";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            if (view2 instanceof ImageView) {
                                                imageView = (ImageView) view2;
                                                jSONObject5 = new JSONObject();
                                                jSONObject5.put("scaleType", imageView.getScaleType().name());
                                                if (imageView.getDrawable() != null) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                jSONObject5.put("hasDrawable", z4);
                                                drawable = imageView.getDrawable();
                                                if (drawable != null) {
                                                    jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                                    jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                                }
                                                if (z) {
                                                    ej30Var.getClass();
                                                    ej30Var2 = ej30Var;
                                                    strG = g(imageView, ej30Var2);
                                                    if (strG != null) {
                                                        jSONObject5.put("imageData", strG);
                                                    }
                                                } else {
                                                    ej30Var2 = ej30Var;
                                                }
                                                Unit unit11118 = Unit.a;
                                                r2.put("imageInfo", jSONObject5);
                                            } else {
                                                ej30Var2 = ej30Var;
                                                if (view2 instanceof ProgressBar) {
                                                    progressBar = (ProgressBar) view2;
                                                    jSONObject4 = new JSONObject();
                                                    jSONObject4.put(str2, progressBar.getProgress());
                                                    jSONObject4.put("max", progressBar.getMax());
                                                    jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                                    progressTintList = progressBar.getProgressTintList();
                                                    if (progressTintList != null) {
                                                        jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                                    }
                                                    progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                                    if (progressBackgroundTintList != null) {
                                                        jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                                    }
                                                    if (progressBar instanceof SeekBar) {
                                                        thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                                        if (thumbTintList != null) {
                                                            str13 = "thumbTint";
                                                            jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                                        } else {
                                                            str13 = "thumbTint";
                                                        }
                                                        Object obj6 = obj;
                                                        str12 = LinkHeader.Parameters.Type;
                                                        r2.put(str12, obj6);
                                                    } else {
                                                        str12 = LinkHeader.Parameters.Type;
                                                        str13 = "thumbTint";
                                                    }
                                                    Unit unit11119 = Unit.a;
                                                    r2.put("progressInfo", jSONObject4);
                                                } else {
                                                    str12 = LinkHeader.Parameters.Type;
                                                    str13 = "thumbTint";
                                                    if (view2 instanceof WebView) {
                                                        z3 = z;
                                                        l(r2, (WebView) view2, z3);
                                                    }
                                                }
                                                z3 = z;
                                            }
                                        }
                                    }
                                    z3 = z;
                                    str12 = LinkHeader.Parameters.Type;
                                    str13 = "thumbTint";
                                }
                            }
                            if (view2 instanceof CompoundButton) {
                                CompoundButton compoundButton5 = (CompoundButton) view2;
                                r2.put(str12, str17);
                                jSONObject9 = new JSONObject();
                                jSONObject9.put(str9, compoundButton5.isChecked());
                                numC = c(compoundButton5, "getThumbTintList");
                                if (numC != null) {
                                    jSONObject9.put(str13, e(numC.intValue()));
                                }
                                numC2 = c(compoundButton5, "getTrackTintList");
                                if (numC2 != null) {
                                    jSONObject9.put("trackTint", e(numC2.intValue()));
                                }
                                Unit unit111110 = Unit.a;
                                r2.put("switchInfo", jSONObject9);
                            }
                            if (z2) {
                                JSONObject jSONObject214 = new JSONObject();
                                CardView cardView10 = (CardView) view2;
                                jSONObject214.put(str7, e(cardView10.getCardBackgroundColor().getDefaultColor()));
                                jSONObject214.put("cardCornerRadius", Float.valueOf(cardView10.getRadius()));
                                jSONObject214.put("cardElevation", Float.valueOf(cardView10.getCardElevation()));
                                Unit unit111111 = Unit.a;
                                r2.put("cardInfo", jSONObject214);
                            }
                            if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                                r2.put("isTextInputLayout", true);
                                objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                                if (objInvoke8 instanceof CharSequence) {
                                    charSequence = (CharSequence) objInvoke8;
                                } else {
                                    charSequence = null;
                                }
                                if (charSequence != null) {
                                    if (z3) {
                                        string5 = null;
                                    } else {
                                        string5 = charSequence.toString();
                                    }
                                    r2.put("inputHint", string5);
                                }
                            }
                            z5 = false;
                            if (view2 instanceof ViewGroup) {
                                viewGroup = (ViewGroup) view2;
                                if (viewGroup.getChildCount() > 0) {
                                    if (!viewGroup.getClipChildren()) {
                                        r2.put("clipChildren", z5);
                                    }
                                    jSONArray3 = new JSONArray();
                                    while (r0.hasNext()) {
                                        if (view4.getVisibility() != 0) {
                                        }
                                    }
                                    if (jSONArray3.length() > 0) {
                                        r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                                    }
                                }
                            }
                            return r2;
                        }
                        jSONObject3 = new JSONObject();
                        jSONObject3.put(LinkHeader.Parameters.Type, "none");
                        r30 = jSONObject11;
                        z = zC0;
                        str3 = "color";
                        str4 = ContentType.Text.TYPE;
                        str2 = "progress";
                        obj = "slider";
                        str17 = "switch";
                        jSONObject.put("background", jSONObject3);
                        str6 = "right";
                        if (view.getPaddingLeft() == 0) {
                            JSONObject jSONObject1111110 = new JSONObject();
                            jSONObject1111110.put("left", view.getPaddingLeft());
                            jSONObject1111110.put("top", view.getPaddingTop());
                            jSONObject1111110.put("right", view.getPaddingRight());
                            jSONObject1111110.put("bottom", view.getPaddingBottom());
                            Unit unit111112 = Unit.a;
                            jSONObject.put("padding", jSONObject1111110);
                        } else {
                            JSONObject jSONObject1111111 = new JSONObject();
                            jSONObject1111111.put("left", view.getPaddingLeft());
                            jSONObject1111111.put("top", view.getPaddingTop());
                            jSONObject1111111.put("right", view.getPaddingRight());
                            jSONObject1111111.put("bottom", view.getPaddingBottom());
                            Unit unit111113 = Unit.a;
                            jSONObject.put("padding", jSONObject1111111);
                        }
                        z2 = view instanceof CardView;
                        if (z2) {
                            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                            CardView cardView11 = (CardView) view;
                            jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView11.getCardBackgroundColor().getDefaultColor()));
                            jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView11.getRadius()));
                            jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView11.getCardElevation()));
                            jSONObject.put("background", jSONObjectOptJSONObject2);
                        }
                        r2 = r30;
                        r2.put("style", jSONObject);
                        if (view.getTranslationX() == 0.0f) {
                            JSONObject jSONObject1111112 = new JSONObject();
                            jSONObject1111112.put("translationX", Float.valueOf(view.getTranslationX()));
                            jSONObject1111112.put("translationY", Float.valueOf(view.getTranslationY()));
                            jSONObject1111112.put("translationZ", Float.valueOf(view.getTranslationZ()));
                            jSONObject1111112.put("rotation", Float.valueOf(view.getRotation()));
                            jSONObject1111112.put("rotationX", Float.valueOf(view.getRotationX()));
                            jSONObject1111112.put("rotationY", Float.valueOf(view.getRotationY()));
                            jSONObject1111112.put("scaleX", Float.valueOf(view.getScaleX()));
                            jSONObject1111112.put("scaleY", Float.valueOf(view.getScaleY()));
                            jSONObject1111112.put("pivotX", Float.valueOf(view.getPivotX()));
                            jSONObject1111112.put("pivotY", Float.valueOf(view.getPivotY()));
                            r2.put("transform", jSONObject1111112);
                        } else {
                            JSONObject jSONObject1111113 = new JSONObject();
                            jSONObject1111113.put("translationX", Float.valueOf(view.getTranslationX()));
                            jSONObject1111113.put("translationY", Float.valueOf(view.getTranslationY()));
                            jSONObject1111113.put("translationZ", Float.valueOf(view.getTranslationZ()));
                            jSONObject1111113.put("rotation", Float.valueOf(view.getRotation()));
                            jSONObject1111113.put("rotationX", Float.valueOf(view.getRotationX()));
                            jSONObject1111113.put("rotationY", Float.valueOf(view.getRotationY()));
                            jSONObject1111113.put("scaleX", Float.valueOf(view.getScaleX()));
                            jSONObject1111113.put("scaleY", Float.valueOf(view.getScaleY()));
                            jSONObject1111113.put("pivotX", Float.valueOf(view.getPivotX()));
                            jSONObject1111113.put("pivotY", Float.valueOf(view.getPivotY()));
                            r2.put("transform", jSONObject1111113);
                        }
                        if (view instanceof CheckBox) {
                            CheckBox checkBox6 = (CheckBox) view;
                            jSONObject10 = new JSONObject();
                            jSONObject10.put("checked", checkBox6.isChecked());
                            numD2 = d(checkBox6);
                            if (numD2 != null) {
                                jSONObject10.put("buttonTint", e(numD2.intValue()));
                            }
                            Unit unit111114 = Unit.a;
                            r2.put("checkboxInfo", jSONObject10);
                            if (z) {
                                string6 = null;
                            } else {
                                string6 = text5.toString();
                            }
                            r2.put(str4, string6);
                            JSONObject jSONObject1111114 = new JSONObject();
                            jSONObject1111114.put("textColor", e(checkBox6.getCurrentTextColor()));
                            r2.put("textAppearance", jSONObject1111114);
                            view2 = view;
                            str13 = "thumbTint";
                            str11 = "WIREFRAME CAPTURE ERROR: ";
                            str9 = "checked";
                            str7 = "cardBackgroundColor";
                            str10 = ".stackTrace";
                            z3 = z;
                            str12 = LinkHeader.Parameters.Type;
                            ej30Var2 = ej30Var;
                        } else {
                            str7 = "cardBackgroundColor";
                            str8 = str4;
                            if (view instanceof RadioButton) {
                                RadioButton radioButton6 = (RadioButton) view;
                                jSONObject8 = new JSONObject();
                                jSONObject8.put("checked", radioButton6.isChecked());
                                numD = d(radioButton6);
                                if (numD != null) {
                                    jSONObject8.put("buttonTint", e(numD.intValue()));
                                }
                                Unit unit111115 = Unit.a;
                                r2.put("radioInfo", jSONObject8);
                                if (z) {
                                    string4 = null;
                                } else {
                                    string4 = text4.toString();
                                }
                                r2.put(str8, string4);
                                JSONObject jSONObject1111115 = new JSONObject();
                                jSONObject1111115.put("textColor", e(radioButton6.getCurrentTextColor()));
                                r2.put("textAppearance", jSONObject1111115);
                                ej30Var2 = ej30Var;
                                view2 = view;
                                str13 = "thumbTint";
                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                str9 = "checked";
                                str10 = ".stackTrace";
                                z3 = z;
                                str12 = LinkHeader.Parameters.Type;
                            } else {
                                str9 = "checked";
                                if (view instanceof Button) {
                                    button = (Button) view;
                                    if (z) {
                                        string3 = null;
                                    } else {
                                        string3 = text3.toString();
                                    }
                                    r2.put(str8, string3);
                                    r2.put("typography", k(button));
                                    JSONObject jSONObject1111116 = new JSONObject();
                                    jSONObject1111116.put("textColor", e(button.getCurrentTextColor()));
                                    Unit unit111116 = Unit.a;
                                    r2.put("textAppearance", jSONObject1111116);
                                    JSONObject jSONObject1111117 = new JSONObject();
                                    jSONObject1111117.put("gravity", p(button.getGravity()));
                                    jSONObject1111117.put("textAlignment", q(button.getTextAlignment()));
                                    jSONObject1111117.put("maxLines", button.getMaxLines());
                                    r2.put("textLayout", jSONObject1111117);
                                    if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                        str6 = ".stackTrace";
                                    } else {
                                        cls = button.getClass();
                                        jSONObject7 = new JSONObject();
                                        objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                        if (objInvoke4 instanceof Integer) {
                                            num4 = (Integer) objInvoke4;
                                        } else {
                                            num4 = null;
                                        }
                                        objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                        if (objInvoke5 instanceof Integer) {
                                            num5 = (Integer) objInvoke5;
                                        } else {
                                            num5 = null;
                                        }
                                        objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                        if (objInvoke6 instanceof Integer) {
                                            num6 = (Integer) objInvoke6;
                                        } else {
                                            num6 = null;
                                        }
                                        objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                        if (objInvoke7 instanceof Integer) {
                                            num7 = (Integer) objInvoke7;
                                        } else {
                                            num7 = null;
                                        }
                                        if (num4 == null) {
                                            JSONObject jSONObject1111118 = new JSONObject();
                                            if (num4 != null) {
                                                iIntValue2 = num4.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                            jSONObject1111118.put("left", iIntValue2);
                                            if (num5 != null) {
                                                iIntValue3 = num5.intValue();
                                            } else {
                                                iIntValue3 = 0;
                                            }
                                            jSONObject1111118.put("top", iIntValue3);
                                            if (num6 != null) {
                                                iIntValue4 = num6.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            jSONObject1111118.put("right", iIntValue4);
                                            if (num7 != null) {
                                                iIntValue5 = num7.intValue();
                                            } else {
                                                iIntValue5 = 0;
                                            }
                                            jSONObject1111118.put("bottom", iIntValue5);
                                            jSONObject7.put("insets", jSONObject1111118);
                                            str6 = r14;
                                            objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                            if (objInvoke3 instanceof Integer) {
                                                num3 = (Integer) objInvoke3;
                                            } else {
                                                num3 = null;
                                            }
                                            if (num3 != null) {
                                                jSONObject7.put("cornerRadius", num3.intValue());
                                                if (jSONObject7.length() > 0) {
                                                    r2.put("buttonInfo", jSONObject7);
                                                }
                                            } else if (jSONObject7.length() > 0) {
                                                r2.put("buttonInfo", jSONObject7);
                                            }
                                        } else {
                                            JSONObject jSONObject1111119 = new JSONObject();
                                            if (num4 != null) {
                                                iIntValue2 = num4.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                            jSONObject1111119.put("left", iIntValue2);
                                            if (num5 != null) {
                                                iIntValue3 = num5.intValue();
                                            } else {
                                                iIntValue3 = 0;
                                            }
                                            jSONObject1111119.put("top", iIntValue3);
                                            if (num6 != null) {
                                                iIntValue4 = num6.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            jSONObject1111119.put("right", iIntValue4);
                                            if (num7 != null) {
                                                iIntValue5 = num7.intValue();
                                            } else {
                                                iIntValue5 = 0;
                                            }
                                            jSONObject1111119.put("bottom", iIntValue5);
                                            jSONObject7.put("insets", jSONObject1111119);
                                            str6 = r14;
                                            objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                            if (objInvoke3 instanceof Integer) {
                                                num3 = (Integer) objInvoke3;
                                            } else {
                                                num3 = null;
                                            }
                                            if (num3 != null) {
                                                jSONObject7.put("cornerRadius", num3.intValue());
                                                if (jSONObject7.length() > 0) {
                                                    r2.put("buttonInfo", jSONObject7);
                                                }
                                            } else if (jSONObject7.length() > 0) {
                                                r2.put("buttonInfo", jSONObject7);
                                            }
                                        }
                                    }
                                    view2 = view;
                                    ej30Var2 = ej30Var;
                                    str10 = str6;
                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                } else {
                                    view2 = view;
                                    if (view2 instanceof TextView) {
                                        textView = (TextView) view2;
                                        if (z) {
                                            string = null;
                                        } else {
                                            string = text2.toString();
                                        }
                                        r2.put(str8, string);
                                        r2.put("typography", k(textView));
                                        jSONObject6 = new JSONObject();
                                        if (z) {
                                            str10 = ".stackTrace";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            str14 = str3;
                                            jSONArray2 = null;
                                        } else {
                                            text = textView.getText();
                                            if (text instanceof Spanned) {
                                                str10 = ".stackTrace";
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                str14 = str3;
                                                jSONArray2 = null;
                                            } else {
                                                spanned = (Spanned) text;
                                                foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                                foregroundColorSpanArr.getClass();
                                                if (foregroundColorSpanArr.length == 0) {
                                                    str10 = ".stackTrace";
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                    str14 = str3;
                                                } else {
                                                    iArr3 = new int[length];
                                                    while (i4 < length) {
                                                        iArr3[i4] = textView.getCurrentTextColor();
                                                    }
                                                    str10 = ".stackTrace";
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                    it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                                    while (it.hasNext()) {
                                                        ForegroundColorSpan foregroundColorSpan6 = (ForegroundColorSpan) it.next();
                                                        Iterator it7 = it;
                                                        iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan6), 0, length);
                                                        foregroundColor = foregroundColorSpan6.getForegroundColor();
                                                        while (iD < iD2) {
                                                            iArr3[iD] = foregroundColor;
                                                        }
                                                        it = it7;
                                                    }
                                                    jSONArray2 = new JSONArray();
                                                    i5 = 0;
                                                    while (i5 < length) {
                                                        i6 = i5 + 1;
                                                        while (i6 < length) {
                                                            i6++;
                                                        }
                                                        JSONObject jSONObject215 = new JSONObject();
                                                        jSONObject215.put("start", i5);
                                                        jSONObject215.put("end", i6);
                                                        jSONObject215.put(str3, e(iArr3[i5]));
                                                        jSONArray2.put(jSONObject215);
                                                        i5 = i6;
                                                    }
                                                    str14 = str3;
                                                    if (jSONArray2.length() <= 0) {
                                                    }
                                                }
                                                jSONArray2 = null;
                                            }
                                        }
                                        if (jSONArray2 != null) {
                                            strOptString = null;
                                        } else {
                                            strOptString = null;
                                        }
                                        if (jSONArray2 != null) {
                                            jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                        } else {
                                            jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                        }
                                        jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                        r2.put("textAppearance", jSONObject6);
                                        JSONObject jSONObject216 = new JSONObject();
                                        jSONObject216.put("gravity", p(textView.getGravity()));
                                        jSONObject216.put("textAlignment", q(textView.getTextAlignment()));
                                        jSONObject216.put("maxLines", textView.getMaxLines());
                                        Unit unit111117 = Unit.a;
                                        r2.put("textLayout", jSONObject216);
                                        if (textView instanceof EditText) {
                                            r2.put("isPasswordField", lwi.b0(textView));
                                            if (!z) {
                                                if (string2.length() <= 0) {
                                                    string2 = null;
                                                }
                                                if (string2 != null) {
                                                    r2.put("hint", string2);
                                                }
                                            }
                                        }
                                        ej30Var2 = ej30Var;
                                    } else {
                                        str10 = ".stackTrace";
                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                        if (view2 instanceof ImageView) {
                                            imageView = (ImageView) view2;
                                            jSONObject5 = new JSONObject();
                                            jSONObject5.put("scaleType", imageView.getScaleType().name());
                                            if (imageView.getDrawable() != null) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            jSONObject5.put("hasDrawable", z4);
                                            drawable = imageView.getDrawable();
                                            if (drawable != null) {
                                                jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                                jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                            }
                                            if (z) {
                                                ej30Var.getClass();
                                                ej30Var2 = ej30Var;
                                                strG = g(imageView, ej30Var2);
                                                if (strG != null) {
                                                    jSONObject5.put("imageData", strG);
                                                }
                                            } else {
                                                ej30Var2 = ej30Var;
                                            }
                                            Unit unit111118 = Unit.a;
                                            r2.put("imageInfo", jSONObject5);
                                        } else {
                                            ej30Var2 = ej30Var;
                                            if (view2 instanceof ProgressBar) {
                                                progressBar = (ProgressBar) view2;
                                                jSONObject4 = new JSONObject();
                                                jSONObject4.put(str2, progressBar.getProgress());
                                                jSONObject4.put("max", progressBar.getMax());
                                                jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                                progressTintList = progressBar.getProgressTintList();
                                                if (progressTintList != null) {
                                                    jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                                }
                                                progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                                if (progressBackgroundTintList != null) {
                                                    jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                                }
                                                if (progressBar instanceof SeekBar) {
                                                    thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                                    if (thumbTintList != null) {
                                                        str13 = "thumbTint";
                                                        jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                                    } else {
                                                        str13 = "thumbTint";
                                                    }
                                                    Object obj7 = obj;
                                                    str12 = LinkHeader.Parameters.Type;
                                                    r2.put(str12, obj7);
                                                } else {
                                                    str12 = LinkHeader.Parameters.Type;
                                                    str13 = "thumbTint";
                                                }
                                                Unit unit111119 = Unit.a;
                                                r2.put("progressInfo", jSONObject4);
                                            } else {
                                                str12 = LinkHeader.Parameters.Type;
                                                str13 = "thumbTint";
                                                if (view2 instanceof WebView) {
                                                    z3 = z;
                                                    l(r2, (WebView) view2, z3);
                                                }
                                            }
                                            z3 = z;
                                        }
                                    }
                                }
                                z3 = z;
                                str12 = LinkHeader.Parameters.Type;
                                str13 = "thumbTint";
                            }
                        }
                        if (view2 instanceof CompoundButton) {
                            CompoundButton compoundButton6 = (CompoundButton) view2;
                            r2.put(str12, str17);
                            jSONObject9 = new JSONObject();
                            jSONObject9.put(str9, compoundButton6.isChecked());
                            numC = c(compoundButton6, "getThumbTintList");
                            if (numC != null) {
                                jSONObject9.put(str13, e(numC.intValue()));
                            }
                            numC2 = c(compoundButton6, "getTrackTintList");
                            if (numC2 != null) {
                                jSONObject9.put("trackTint", e(numC2.intValue()));
                            }
                            Unit unit1111110 = Unit.a;
                            r2.put("switchInfo", jSONObject9);
                        }
                        if (z2) {
                            JSONObject jSONObject217 = new JSONObject();
                            CardView cardView12 = (CardView) view2;
                            jSONObject217.put(str7, e(cardView12.getCardBackgroundColor().getDefaultColor()));
                            jSONObject217.put("cardCornerRadius", Float.valueOf(cardView12.getRadius()));
                            jSONObject217.put("cardElevation", Float.valueOf(cardView12.getCardElevation()));
                            Unit unit1111111 = Unit.a;
                            r2.put("cardInfo", jSONObject217);
                        }
                        if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                            r2.put("isTextInputLayout", true);
                            objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                            if (objInvoke8 instanceof CharSequence) {
                                charSequence = (CharSequence) objInvoke8;
                            } else {
                                charSequence = null;
                            }
                            if (charSequence != null) {
                                if (z3) {
                                    string5 = null;
                                } else {
                                    string5 = charSequence.toString();
                                }
                                r2.put("inputHint", string5);
                            }
                        }
                        z5 = false;
                        if (view2 instanceof ViewGroup) {
                            viewGroup = (ViewGroup) view2;
                            if (viewGroup.getChildCount() > 0) {
                                if (!viewGroup.getClipChildren()) {
                                    r2.put("clipChildren", z5);
                                }
                                jSONArray3 = new JSONArray();
                                while (r0.hasNext()) {
                                    if (view4.getVisibility() != 0) {
                                    }
                                }
                                if (jSONArray3.length() > 0) {
                                    r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                                }
                            }
                        }
                        return r2;
                    }
                    c = 1;
                    str = "checkbox";
                    jSONObject11.put(LinkHeader.Parameters.Type, str);
                    jSONObject11.put("className", view.getClass().getSimpleName());
                    jSONObject11.put("fullClassName", view.getClass().getName());
                    JSONObject jSONObject122 = new JSONObject();
                    jSONObject122.put("x", iArr5[0] - iArr2[0]);
                    jSONObject122.put("y", iArr5[c] - iArr2[c]);
                    jSONObject122.put("width", view.getWidth());
                    jSONObject122.put("height", view.getHeight());
                    Unit unit24 = Unit.a;
                    jSONObject11.put("frame", jSONObject122);
                    r6 = c;
                    jSONObject11.put("visible", r6);
                    jSONObject11.put("alpha", Float.valueOf(view.getAlpha()));
                    zC0 = lwi.c0(view);
                    jSONObject11.put("redacted", zC0);
                    if (view instanceof nl30) {
                        jSONObject11.put("surveyPlaceholder", r6);
                    }
                    jSONObject = new JSONObject();
                    background = view.getBackground();
                    int[] iArr10 = iArr2;
                    if (background != null) {
                        if (background instanceof ColorDrawable) {
                            jSONObject3 = new JSONObject();
                            jSONObject3.put(LinkHeader.Parameters.Type, "color");
                            jSONObject3.put("color", e(((ColorDrawable) background).getColor()));
                        } else if (background instanceof GradientDrawable) {
                            GradientDrawable gradientDrawable4 = (GradientDrawable) background;
                            jSONObject3 = new JSONObject();
                            jSONObject3.put(LinkHeader.Parameters.Type, "gradient");
                            colors = gradientDrawable4.getColors();
                            if (colors != null) {
                                jSONArray = new JSONArray();
                                while (i3 < r13) {
                                    jSONArray.put(e(i7));
                                }
                                Unit unit25 = Unit.a;
                                jSONObject3.put("colors", jSONArray);
                            }
                            cornerRadius = gradientDrawable4.getCornerRadius();
                            if (cornerRadius > 0.0f) {
                                jSONObject3.put("cornerRadius", Float.valueOf(cornerRadius));
                            }
                            shape = gradientDrawable4.getShape();
                            str5 = "rectangle";
                            if (shape != 0) {
                                str5 = "oval";
                            }
                            jSONObject3.put("shape", str5);
                            r30 = jSONObject11;
                            z = zC0;
                            str3 = "color";
                            str4 = ContentType.Text.TYPE;
                            str2 = "progress";
                            obj = "slider";
                        } else {
                            str17 = "switch";
                            String name6 = background.getClass().getName();
                            z = zC0;
                            zM = c.m(name6, "ReactViewBackgroundDrawable", false);
                            obj = "slider";
                            str2 = "progress";
                            str3 = "color";
                            str4 = ContentType.Text.TYPE;
                            if (zM) {
                                r30 = jSONObject11;
                                name = background.getClass().getName();
                                if (c.m(name, "ReactViewBackgroundDrawable", false)) {
                                    objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                    if (objInvoke instanceof Integer) {
                                        num = (Integer) objInvoke;
                                    } else {
                                        num = null;
                                    }
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    fT = t(background);
                                    pairR = r(background);
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                    jSONObject2.put("solidColor", e(iIntValue));
                                    if (fT != null) {
                                        jSONObject2.put("cornerRadius", fT);
                                    }
                                    if (pairR != null) {
                                        jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                        jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                    }
                                    jSONObject2.put("isReactBackground", true);
                                } else {
                                    objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                    if (objInvoke instanceof Integer) {
                                        num = (Integer) objInvoke;
                                    } else {
                                        num = null;
                                    }
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    fT = t(background);
                                    pairR = r(background);
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                    jSONObject2.put("solidColor", e(iIntValue));
                                    if (fT != null) {
                                        jSONObject2.put("cornerRadius", fT);
                                    }
                                    if (pairR != null) {
                                        jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                        jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                    }
                                    jSONObject2.put("isReactBackground", true);
                                }
                                jSONObject3 = jSONObject2;
                            } else {
                                r30 = jSONObject11;
                                name = background.getClass().getName();
                                if (c.m(name, "ReactViewBackgroundDrawable", false)) {
                                    objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                    if (objInvoke instanceof Integer) {
                                        num = (Integer) objInvoke;
                                    } else {
                                        num = null;
                                    }
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    fT = t(background);
                                    pairR = r(background);
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                    jSONObject2.put("solidColor", e(iIntValue));
                                    if (fT != null) {
                                        jSONObject2.put("cornerRadius", fT);
                                    }
                                    if (pairR != null) {
                                        jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                        jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                    }
                                    jSONObject2.put("isReactBackground", true);
                                } else {
                                    objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                                    if (objInvoke instanceof Integer) {
                                        num = (Integer) objInvoke;
                                    } else {
                                        num = null;
                                    }
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    fT = t(background);
                                    pairR = r(background);
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                                    jSONObject2.put("solidColor", e(iIntValue));
                                    if (fT != null) {
                                        jSONObject2.put("cornerRadius", fT);
                                    }
                                    if (pairR != null) {
                                        jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                        jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                                    }
                                    jSONObject2.put("isReactBackground", true);
                                }
                                jSONObject3 = jSONObject2;
                            }
                            if (jSONObject3 == null) {
                                jSONObject3 = new JSONObject();
                                jSONObject3.put(LinkHeader.Parameters.Type, "drawable");
                                jSONObject3.put("drawableClass", background.getClass().getSimpleName());
                                if (background instanceof RippleDrawable) {
                                    jSONObject3.put("isRipple", true);
                                }
                                strArr = new String[]{"getFillColor", "getTintList"};
                                i = 0;
                                while (true) {
                                    if (i >= 2) {
                                        numValueOf = null;
                                        break;
                                    }
                                    objInvoke2 = background.getClass().getMethod(strArr[i], null).invoke(background, null);
                                    if (objInvoke2 instanceof ColorStateList) {
                                        colorStateList = (ColorStateList) objInvoke2;
                                    } else {
                                        colorStateList = null;
                                    }
                                    if (colorStateList != null) {
                                        numValueOf = Integer.valueOf(colorStateList.getDefaultColor());
                                    } else {
                                        numValueOf = null;
                                    }
                                    if (numValueOf == null) {
                                        continue;
                                    }
                                    i++;
                                }
                                if (numValueOf != null) {
                                    jSONObject3.put("tintColor", e(numValueOf.intValue()));
                                }
                            }
                        }
                        jSONObject.put("background", jSONObject3);
                        str6 = "right";
                        if (view.getPaddingLeft() == 0) {
                            JSONObject jSONObject11111110 = new JSONObject();
                            jSONObject11111110.put("left", view.getPaddingLeft());
                            jSONObject11111110.put("top", view.getPaddingTop());
                            jSONObject11111110.put("right", view.getPaddingRight());
                            jSONObject11111110.put("bottom", view.getPaddingBottom());
                            Unit unit1111112 = Unit.a;
                            jSONObject.put("padding", jSONObject11111110);
                        } else {
                            JSONObject jSONObject11111111 = new JSONObject();
                            jSONObject11111111.put("left", view.getPaddingLeft());
                            jSONObject11111111.put("top", view.getPaddingTop());
                            jSONObject11111111.put("right", view.getPaddingRight());
                            jSONObject11111111.put("bottom", view.getPaddingBottom());
                            Unit unit1111113 = Unit.a;
                            jSONObject.put("padding", jSONObject11111111);
                        }
                        z2 = view instanceof CardView;
                        if (z2) {
                            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                            CardView cardView13 = (CardView) view;
                            jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView13.getCardBackgroundColor().getDefaultColor()));
                            jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView13.getRadius()));
                            jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView13.getCardElevation()));
                            jSONObject.put("background", jSONObjectOptJSONObject2);
                        }
                        r2 = r30;
                        r2.put("style", jSONObject);
                        if (view.getTranslationX() == 0.0f) {
                            JSONObject jSONObject11111112 = new JSONObject();
                            jSONObject11111112.put("translationX", Float.valueOf(view.getTranslationX()));
                            jSONObject11111112.put("translationY", Float.valueOf(view.getTranslationY()));
                            jSONObject11111112.put("translationZ", Float.valueOf(view.getTranslationZ()));
                            jSONObject11111112.put("rotation", Float.valueOf(view.getRotation()));
                            jSONObject11111112.put("rotationX", Float.valueOf(view.getRotationX()));
                            jSONObject11111112.put("rotationY", Float.valueOf(view.getRotationY()));
                            jSONObject11111112.put("scaleX", Float.valueOf(view.getScaleX()));
                            jSONObject11111112.put("scaleY", Float.valueOf(view.getScaleY()));
                            jSONObject11111112.put("pivotX", Float.valueOf(view.getPivotX()));
                            jSONObject11111112.put("pivotY", Float.valueOf(view.getPivotY()));
                            r2.put("transform", jSONObject11111112);
                        } else {
                            JSONObject jSONObject11111113 = new JSONObject();
                            jSONObject11111113.put("translationX", Float.valueOf(view.getTranslationX()));
                            jSONObject11111113.put("translationY", Float.valueOf(view.getTranslationY()));
                            jSONObject11111113.put("translationZ", Float.valueOf(view.getTranslationZ()));
                            jSONObject11111113.put("rotation", Float.valueOf(view.getRotation()));
                            jSONObject11111113.put("rotationX", Float.valueOf(view.getRotationX()));
                            jSONObject11111113.put("rotationY", Float.valueOf(view.getRotationY()));
                            jSONObject11111113.put("scaleX", Float.valueOf(view.getScaleX()));
                            jSONObject11111113.put("scaleY", Float.valueOf(view.getScaleY()));
                            jSONObject11111113.put("pivotX", Float.valueOf(view.getPivotX()));
                            jSONObject11111113.put("pivotY", Float.valueOf(view.getPivotY()));
                            r2.put("transform", jSONObject11111113);
                        }
                        if (view instanceof CheckBox) {
                            CheckBox checkBox7 = (CheckBox) view;
                            jSONObject10 = new JSONObject();
                            jSONObject10.put("checked", checkBox7.isChecked());
                            numD2 = d(checkBox7);
                            if (numD2 != null) {
                                jSONObject10.put("buttonTint", e(numD2.intValue()));
                            }
                            Unit unit1111114 = Unit.a;
                            r2.put("checkboxInfo", jSONObject10);
                            if (z) {
                                string6 = null;
                            } else {
                                string6 = text5.toString();
                            }
                            r2.put(str4, string6);
                            JSONObject jSONObject11111114 = new JSONObject();
                            jSONObject11111114.put("textColor", e(checkBox7.getCurrentTextColor()));
                            r2.put("textAppearance", jSONObject11111114);
                            view2 = view;
                            str13 = "thumbTint";
                            str11 = "WIREFRAME CAPTURE ERROR: ";
                            str9 = "checked";
                            str7 = "cardBackgroundColor";
                            str10 = ".stackTrace";
                            z3 = z;
                            str12 = LinkHeader.Parameters.Type;
                            ej30Var2 = ej30Var;
                        } else {
                            str7 = "cardBackgroundColor";
                            str8 = str4;
                            if (view instanceof RadioButton) {
                                RadioButton radioButton7 = (RadioButton) view;
                                jSONObject8 = new JSONObject();
                                jSONObject8.put("checked", radioButton7.isChecked());
                                numD = d(radioButton7);
                                if (numD != null) {
                                    jSONObject8.put("buttonTint", e(numD.intValue()));
                                }
                                Unit unit1111115 = Unit.a;
                                r2.put("radioInfo", jSONObject8);
                                if (z) {
                                    string4 = null;
                                } else {
                                    string4 = text4.toString();
                                }
                                r2.put(str8, string4);
                                JSONObject jSONObject11111115 = new JSONObject();
                                jSONObject11111115.put("textColor", e(radioButton7.getCurrentTextColor()));
                                r2.put("textAppearance", jSONObject11111115);
                                ej30Var2 = ej30Var;
                                view2 = view;
                                str13 = "thumbTint";
                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                str9 = "checked";
                                str10 = ".stackTrace";
                                z3 = z;
                                str12 = LinkHeader.Parameters.Type;
                            } else {
                                str9 = "checked";
                                if (view instanceof Button) {
                                    button = (Button) view;
                                    if (z) {
                                        string3 = null;
                                    } else {
                                        string3 = text3.toString();
                                    }
                                    r2.put(str8, string3);
                                    r2.put("typography", k(button));
                                    JSONObject jSONObject11111116 = new JSONObject();
                                    jSONObject11111116.put("textColor", e(button.getCurrentTextColor()));
                                    Unit unit1111116 = Unit.a;
                                    r2.put("textAppearance", jSONObject11111116);
                                    JSONObject jSONObject11111117 = new JSONObject();
                                    jSONObject11111117.put("gravity", p(button.getGravity()));
                                    jSONObject11111117.put("textAlignment", q(button.getTextAlignment()));
                                    jSONObject11111117.put("maxLines", button.getMaxLines());
                                    r2.put("textLayout", jSONObject11111117);
                                    if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                        str6 = ".stackTrace";
                                    } else {
                                        cls = button.getClass();
                                        jSONObject7 = new JSONObject();
                                        objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                        if (objInvoke4 instanceof Integer) {
                                            num4 = (Integer) objInvoke4;
                                        } else {
                                            num4 = null;
                                        }
                                        objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                        if (objInvoke5 instanceof Integer) {
                                            num5 = (Integer) objInvoke5;
                                        } else {
                                            num5 = null;
                                        }
                                        objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                        if (objInvoke6 instanceof Integer) {
                                            num6 = (Integer) objInvoke6;
                                        } else {
                                            num6 = null;
                                        }
                                        objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                        if (objInvoke7 instanceof Integer) {
                                            num7 = (Integer) objInvoke7;
                                        } else {
                                            num7 = null;
                                        }
                                        if (num4 == null) {
                                            JSONObject jSONObject11111118 = new JSONObject();
                                            if (num4 != null) {
                                                iIntValue2 = num4.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                            jSONObject11111118.put("left", iIntValue2);
                                            if (num5 != null) {
                                                iIntValue3 = num5.intValue();
                                            } else {
                                                iIntValue3 = 0;
                                            }
                                            jSONObject11111118.put("top", iIntValue3);
                                            if (num6 != null) {
                                                iIntValue4 = num6.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            jSONObject11111118.put("right", iIntValue4);
                                            if (num7 != null) {
                                                iIntValue5 = num7.intValue();
                                            } else {
                                                iIntValue5 = 0;
                                            }
                                            jSONObject11111118.put("bottom", iIntValue5);
                                            jSONObject7.put("insets", jSONObject11111118);
                                            str6 = r14;
                                            objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                            if (objInvoke3 instanceof Integer) {
                                                num3 = (Integer) objInvoke3;
                                            } else {
                                                num3 = null;
                                            }
                                            if (num3 != null) {
                                                jSONObject7.put("cornerRadius", num3.intValue());
                                                if (jSONObject7.length() > 0) {
                                                    r2.put("buttonInfo", jSONObject7);
                                                }
                                            } else if (jSONObject7.length() > 0) {
                                                r2.put("buttonInfo", jSONObject7);
                                            }
                                        } else {
                                            JSONObject jSONObject11111119 = new JSONObject();
                                            if (num4 != null) {
                                                iIntValue2 = num4.intValue();
                                            } else {
                                                iIntValue2 = 0;
                                            }
                                            jSONObject11111119.put("left", iIntValue2);
                                            if (num5 != null) {
                                                iIntValue3 = num5.intValue();
                                            } else {
                                                iIntValue3 = 0;
                                            }
                                            jSONObject11111119.put("top", iIntValue3);
                                            if (num6 != null) {
                                                iIntValue4 = num6.intValue();
                                            } else {
                                                iIntValue4 = 0;
                                            }
                                            jSONObject11111119.put("right", iIntValue4);
                                            if (num7 != null) {
                                                iIntValue5 = num7.intValue();
                                            } else {
                                                iIntValue5 = 0;
                                            }
                                            jSONObject11111119.put("bottom", iIntValue5);
                                            jSONObject7.put("insets", jSONObject11111119);
                                            str6 = r14;
                                            objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                            if (objInvoke3 instanceof Integer) {
                                                num3 = (Integer) objInvoke3;
                                            } else {
                                                num3 = null;
                                            }
                                            if (num3 != null) {
                                                jSONObject7.put("cornerRadius", num3.intValue());
                                                if (jSONObject7.length() > 0) {
                                                    r2.put("buttonInfo", jSONObject7);
                                                }
                                            } else if (jSONObject7.length() > 0) {
                                                r2.put("buttonInfo", jSONObject7);
                                            }
                                        }
                                    }
                                    view2 = view;
                                    ej30Var2 = ej30Var;
                                    str10 = str6;
                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                } else {
                                    view2 = view;
                                    if (view2 instanceof TextView) {
                                        textView = (TextView) view2;
                                        if (z) {
                                            string = null;
                                        } else {
                                            string = text2.toString();
                                        }
                                        r2.put(str8, string);
                                        r2.put("typography", k(textView));
                                        jSONObject6 = new JSONObject();
                                        if (z) {
                                            str10 = ".stackTrace";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            str14 = str3;
                                            jSONArray2 = null;
                                        } else {
                                            text = textView.getText();
                                            if (text instanceof Spanned) {
                                                str10 = ".stackTrace";
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                str14 = str3;
                                                jSONArray2 = null;
                                            } else {
                                                spanned = (Spanned) text;
                                                foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                                foregroundColorSpanArr.getClass();
                                                if (foregroundColorSpanArr.length == 0) {
                                                    str10 = ".stackTrace";
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                    str14 = str3;
                                                } else {
                                                    iArr3 = new int[length];
                                                    while (i4 < length) {
                                                        iArr3[i4] = textView.getCurrentTextColor();
                                                    }
                                                    str10 = ".stackTrace";
                                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                                    it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                                    while (it.hasNext()) {
                                                        ForegroundColorSpan foregroundColorSpan7 = (ForegroundColorSpan) it.next();
                                                        Iterator it8 = it;
                                                        iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan7), 0, length);
                                                        foregroundColor = foregroundColorSpan7.getForegroundColor();
                                                        while (iD < iD2) {
                                                            iArr3[iD] = foregroundColor;
                                                        }
                                                        it = it8;
                                                    }
                                                    jSONArray2 = new JSONArray();
                                                    i5 = 0;
                                                    while (i5 < length) {
                                                        i6 = i5 + 1;
                                                        while (i6 < length) {
                                                            i6++;
                                                        }
                                                        JSONObject jSONObject218 = new JSONObject();
                                                        jSONObject218.put("start", i5);
                                                        jSONObject218.put("end", i6);
                                                        jSONObject218.put(str3, e(iArr3[i5]));
                                                        jSONArray2.put(jSONObject218);
                                                        i5 = i6;
                                                    }
                                                    str14 = str3;
                                                    if (jSONArray2.length() <= 0) {
                                                    }
                                                }
                                                jSONArray2 = null;
                                            }
                                        }
                                        if (jSONArray2 != null) {
                                            strOptString = null;
                                        } else {
                                            strOptString = null;
                                        }
                                        if (jSONArray2 != null) {
                                            jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                        } else {
                                            jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                        }
                                        jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                        r2.put("textAppearance", jSONObject6);
                                        JSONObject jSONObject219 = new JSONObject();
                                        jSONObject219.put("gravity", p(textView.getGravity()));
                                        jSONObject219.put("textAlignment", q(textView.getTextAlignment()));
                                        jSONObject219.put("maxLines", textView.getMaxLines());
                                        Unit unit1111117 = Unit.a;
                                        r2.put("textLayout", jSONObject219);
                                        if (textView instanceof EditText) {
                                            r2.put("isPasswordField", lwi.b0(textView));
                                            if (!z) {
                                                if (string2.length() <= 0) {
                                                    string2 = null;
                                                }
                                                if (string2 != null) {
                                                    r2.put("hint", string2);
                                                }
                                            }
                                        }
                                        ej30Var2 = ej30Var;
                                    } else {
                                        str10 = ".stackTrace";
                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                        if (view2 instanceof ImageView) {
                                            imageView = (ImageView) view2;
                                            jSONObject5 = new JSONObject();
                                            jSONObject5.put("scaleType", imageView.getScaleType().name());
                                            if (imageView.getDrawable() != null) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            jSONObject5.put("hasDrawable", z4);
                                            drawable = imageView.getDrawable();
                                            if (drawable != null) {
                                                jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                                jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                            }
                                            if (z) {
                                                ej30Var.getClass();
                                                ej30Var2 = ej30Var;
                                                strG = g(imageView, ej30Var2);
                                                if (strG != null) {
                                                    jSONObject5.put("imageData", strG);
                                                }
                                            } else {
                                                ej30Var2 = ej30Var;
                                            }
                                            Unit unit1111118 = Unit.a;
                                            r2.put("imageInfo", jSONObject5);
                                        } else {
                                            ej30Var2 = ej30Var;
                                            if (view2 instanceof ProgressBar) {
                                                progressBar = (ProgressBar) view2;
                                                jSONObject4 = new JSONObject();
                                                jSONObject4.put(str2, progressBar.getProgress());
                                                jSONObject4.put("max", progressBar.getMax());
                                                jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                                progressTintList = progressBar.getProgressTintList();
                                                if (progressTintList != null) {
                                                    jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                                }
                                                progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                                if (progressBackgroundTintList != null) {
                                                    jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                                }
                                                if (progressBar instanceof SeekBar) {
                                                    thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                                    if (thumbTintList != null) {
                                                        str13 = "thumbTint";
                                                        jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                                    } else {
                                                        str13 = "thumbTint";
                                                    }
                                                    Object obj8 = obj;
                                                    str12 = LinkHeader.Parameters.Type;
                                                    r2.put(str12, obj8);
                                                } else {
                                                    str12 = LinkHeader.Parameters.Type;
                                                    str13 = "thumbTint";
                                                }
                                                Unit unit1111119 = Unit.a;
                                                r2.put("progressInfo", jSONObject4);
                                            } else {
                                                str12 = LinkHeader.Parameters.Type;
                                                str13 = "thumbTint";
                                                if (view2 instanceof WebView) {
                                                    z3 = z;
                                                    l(r2, (WebView) view2, z3);
                                                }
                                            }
                                            z3 = z;
                                        }
                                    }
                                }
                                z3 = z;
                                str12 = LinkHeader.Parameters.Type;
                                str13 = "thumbTint";
                            }
                        }
                        if (view2 instanceof CompoundButton) {
                            CompoundButton compoundButton7 = (CompoundButton) view2;
                            r2.put(str12, str17);
                            jSONObject9 = new JSONObject();
                            jSONObject9.put(str9, compoundButton7.isChecked());
                            numC = c(compoundButton7, "getThumbTintList");
                            if (numC != null) {
                                jSONObject9.put(str13, e(numC.intValue()));
                            }
                            numC2 = c(compoundButton7, "getTrackTintList");
                            if (numC2 != null) {
                                jSONObject9.put("trackTint", e(numC2.intValue()));
                            }
                            Unit unit11111110 = Unit.a;
                            r2.put("switchInfo", jSONObject9);
                        }
                        if (z2) {
                            JSONObject jSONObject2110 = new JSONObject();
                            CardView cardView14 = (CardView) view2;
                            jSONObject2110.put(str7, e(cardView14.getCardBackgroundColor().getDefaultColor()));
                            jSONObject2110.put("cardCornerRadius", Float.valueOf(cardView14.getRadius()));
                            jSONObject2110.put("cardElevation", Float.valueOf(cardView14.getCardElevation()));
                            Unit unit11111111 = Unit.a;
                            r2.put("cardInfo", jSONObject2110);
                        }
                        if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                            r2.put("isTextInputLayout", true);
                            objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                            if (objInvoke8 instanceof CharSequence) {
                                charSequence = (CharSequence) objInvoke8;
                            } else {
                                charSequence = null;
                            }
                            if (charSequence != null) {
                                if (z3) {
                                    string5 = null;
                                } else {
                                    string5 = charSequence.toString();
                                }
                                r2.put("inputHint", string5);
                            }
                        }
                        z5 = false;
                        if (view2 instanceof ViewGroup) {
                            viewGroup = (ViewGroup) view2;
                            if (viewGroup.getChildCount() > 0) {
                                if (!viewGroup.getClipChildren()) {
                                    r2.put("clipChildren", z5);
                                }
                                jSONArray3 = new JSONArray();
                                while (r0.hasNext()) {
                                    if (view4.getVisibility() != 0) {
                                    }
                                }
                                if (jSONArray3.length() > 0) {
                                    r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                                }
                            }
                        }
                        return r2;
                    }
                    jSONObject3 = new JSONObject();
                    jSONObject3.put(LinkHeader.Parameters.Type, "none");
                    r30 = jSONObject11;
                    z = zC0;
                    str3 = "color";
                    str4 = ContentType.Text.TYPE;
                    str2 = "progress";
                    obj = "slider";
                    str17 = "switch";
                    jSONObject.put("background", jSONObject3);
                    str6 = "right";
                    if (view.getPaddingLeft() == 0) {
                        JSONObject jSONObject111111110 = new JSONObject();
                        jSONObject111111110.put("left", view.getPaddingLeft());
                        jSONObject111111110.put("top", view.getPaddingTop());
                        jSONObject111111110.put("right", view.getPaddingRight());
                        jSONObject111111110.put("bottom", view.getPaddingBottom());
                        Unit unit11111112 = Unit.a;
                        jSONObject.put("padding", jSONObject111111110);
                    } else {
                        JSONObject jSONObject111111111 = new JSONObject();
                        jSONObject111111111.put("left", view.getPaddingLeft());
                        jSONObject111111111.put("top", view.getPaddingTop());
                        jSONObject111111111.put("right", view.getPaddingRight());
                        jSONObject111111111.put("bottom", view.getPaddingBottom());
                        Unit unit11111113 = Unit.a;
                        jSONObject.put("padding", jSONObject111111111);
                    }
                    z2 = view instanceof CardView;
                    if (z2) {
                        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                        if (jSONObjectOptJSONObject2 == null) {
                            jSONObjectOptJSONObject2 = new JSONObject();
                        }
                        jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                        CardView cardView15 = (CardView) view;
                        jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView15.getCardBackgroundColor().getDefaultColor()));
                        jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView15.getRadius()));
                        jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView15.getCardElevation()));
                        jSONObject.put("background", jSONObjectOptJSONObject2);
                    }
                    r2 = r30;
                    r2.put("style", jSONObject);
                    if (view.getTranslationX() == 0.0f) {
                        JSONObject jSONObject111111112 = new JSONObject();
                        jSONObject111111112.put("translationX", Float.valueOf(view.getTranslationX()));
                        jSONObject111111112.put("translationY", Float.valueOf(view.getTranslationY()));
                        jSONObject111111112.put("translationZ", Float.valueOf(view.getTranslationZ()));
                        jSONObject111111112.put("rotation", Float.valueOf(view.getRotation()));
                        jSONObject111111112.put("rotationX", Float.valueOf(view.getRotationX()));
                        jSONObject111111112.put("rotationY", Float.valueOf(view.getRotationY()));
                        jSONObject111111112.put("scaleX", Float.valueOf(view.getScaleX()));
                        jSONObject111111112.put("scaleY", Float.valueOf(view.getScaleY()));
                        jSONObject111111112.put("pivotX", Float.valueOf(view.getPivotX()));
                        jSONObject111111112.put("pivotY", Float.valueOf(view.getPivotY()));
                        r2.put("transform", jSONObject111111112);
                    } else {
                        JSONObject jSONObject111111113 = new JSONObject();
                        jSONObject111111113.put("translationX", Float.valueOf(view.getTranslationX()));
                        jSONObject111111113.put("translationY", Float.valueOf(view.getTranslationY()));
                        jSONObject111111113.put("translationZ", Float.valueOf(view.getTranslationZ()));
                        jSONObject111111113.put("rotation", Float.valueOf(view.getRotation()));
                        jSONObject111111113.put("rotationX", Float.valueOf(view.getRotationX()));
                        jSONObject111111113.put("rotationY", Float.valueOf(view.getRotationY()));
                        jSONObject111111113.put("scaleX", Float.valueOf(view.getScaleX()));
                        jSONObject111111113.put("scaleY", Float.valueOf(view.getScaleY()));
                        jSONObject111111113.put("pivotX", Float.valueOf(view.getPivotX()));
                        jSONObject111111113.put("pivotY", Float.valueOf(view.getPivotY()));
                        r2.put("transform", jSONObject111111113);
                    }
                    if (view instanceof CheckBox) {
                        CheckBox checkBox8 = (CheckBox) view;
                        jSONObject10 = new JSONObject();
                        jSONObject10.put("checked", checkBox8.isChecked());
                        numD2 = d(checkBox8);
                        if (numD2 != null) {
                            jSONObject10.put("buttonTint", e(numD2.intValue()));
                        }
                        Unit unit11111114 = Unit.a;
                        r2.put("checkboxInfo", jSONObject10);
                        if (z) {
                            string6 = null;
                        } else {
                            string6 = text5.toString();
                        }
                        r2.put(str4, string6);
                        JSONObject jSONObject111111114 = new JSONObject();
                        jSONObject111111114.put("textColor", e(checkBox8.getCurrentTextColor()));
                        r2.put("textAppearance", jSONObject111111114);
                        view2 = view;
                        str13 = "thumbTint";
                        str11 = "WIREFRAME CAPTURE ERROR: ";
                        str9 = "checked";
                        str7 = "cardBackgroundColor";
                        str10 = ".stackTrace";
                        z3 = z;
                        str12 = LinkHeader.Parameters.Type;
                        ej30Var2 = ej30Var;
                    } else {
                        str7 = "cardBackgroundColor";
                        str8 = str4;
                        if (view instanceof RadioButton) {
                            RadioButton radioButton8 = (RadioButton) view;
                            jSONObject8 = new JSONObject();
                            jSONObject8.put("checked", radioButton8.isChecked());
                            numD = d(radioButton8);
                            if (numD != null) {
                                jSONObject8.put("buttonTint", e(numD.intValue()));
                            }
                            Unit unit11111115 = Unit.a;
                            r2.put("radioInfo", jSONObject8);
                            if (z) {
                                string4 = null;
                            } else {
                                string4 = text4.toString();
                            }
                            r2.put(str8, string4);
                            JSONObject jSONObject111111115 = new JSONObject();
                            jSONObject111111115.put("textColor", e(radioButton8.getCurrentTextColor()));
                            r2.put("textAppearance", jSONObject111111115);
                            ej30Var2 = ej30Var;
                            view2 = view;
                            str13 = "thumbTint";
                            str11 = "WIREFRAME CAPTURE ERROR: ";
                            str9 = "checked";
                            str10 = ".stackTrace";
                            z3 = z;
                            str12 = LinkHeader.Parameters.Type;
                        } else {
                            str9 = "checked";
                            if (view instanceof Button) {
                                button = (Button) view;
                                if (z) {
                                    string3 = null;
                                } else {
                                    string3 = text3.toString();
                                }
                                r2.put(str8, string3);
                                r2.put("typography", k(button));
                                JSONObject jSONObject111111116 = new JSONObject();
                                jSONObject111111116.put("textColor", e(button.getCurrentTextColor()));
                                Unit unit11111116 = Unit.a;
                                r2.put("textAppearance", jSONObject111111116);
                                JSONObject jSONObject111111117 = new JSONObject();
                                jSONObject111111117.put("gravity", p(button.getGravity()));
                                jSONObject111111117.put("textAlignment", q(button.getTextAlignment()));
                                jSONObject111111117.put("maxLines", button.getMaxLines());
                                r2.put("textLayout", jSONObject111111117);
                                if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                    str6 = ".stackTrace";
                                } else {
                                    cls = button.getClass();
                                    jSONObject7 = new JSONObject();
                                    objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                    if (objInvoke4 instanceof Integer) {
                                        num4 = (Integer) objInvoke4;
                                    } else {
                                        num4 = null;
                                    }
                                    objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                    if (objInvoke5 instanceof Integer) {
                                        num5 = (Integer) objInvoke5;
                                    } else {
                                        num5 = null;
                                    }
                                    objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                    if (objInvoke6 instanceof Integer) {
                                        num6 = (Integer) objInvoke6;
                                    } else {
                                        num6 = null;
                                    }
                                    objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                    if (objInvoke7 instanceof Integer) {
                                        num7 = (Integer) objInvoke7;
                                    } else {
                                        num7 = null;
                                    }
                                    if (num4 == null) {
                                        JSONObject jSONObject111111118 = new JSONObject();
                                        if (num4 != null) {
                                            iIntValue2 = num4.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        jSONObject111111118.put("left", iIntValue2);
                                        if (num5 != null) {
                                            iIntValue3 = num5.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        jSONObject111111118.put("top", iIntValue3);
                                        if (num6 != null) {
                                            iIntValue4 = num6.intValue();
                                        } else {
                                            iIntValue4 = 0;
                                        }
                                        jSONObject111111118.put("right", iIntValue4);
                                        if (num7 != null) {
                                            iIntValue5 = num7.intValue();
                                        } else {
                                            iIntValue5 = 0;
                                        }
                                        jSONObject111111118.put("bottom", iIntValue5);
                                        jSONObject7.put("insets", jSONObject111111118);
                                        str6 = r14;
                                        objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                        if (objInvoke3 instanceof Integer) {
                                            num3 = (Integer) objInvoke3;
                                        } else {
                                            num3 = null;
                                        }
                                        if (num3 != null) {
                                            jSONObject7.put("cornerRadius", num3.intValue());
                                            if (jSONObject7.length() > 0) {
                                                r2.put("buttonInfo", jSONObject7);
                                            }
                                        } else if (jSONObject7.length() > 0) {
                                            r2.put("buttonInfo", jSONObject7);
                                        }
                                    } else {
                                        JSONObject jSONObject111111119 = new JSONObject();
                                        if (num4 != null) {
                                            iIntValue2 = num4.intValue();
                                        } else {
                                            iIntValue2 = 0;
                                        }
                                        jSONObject111111119.put("left", iIntValue2);
                                        if (num5 != null) {
                                            iIntValue3 = num5.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        jSONObject111111119.put("top", iIntValue3);
                                        if (num6 != null) {
                                            iIntValue4 = num6.intValue();
                                        } else {
                                            iIntValue4 = 0;
                                        }
                                        jSONObject111111119.put("right", iIntValue4);
                                        if (num7 != null) {
                                            iIntValue5 = num7.intValue();
                                        } else {
                                            iIntValue5 = 0;
                                        }
                                        jSONObject111111119.put("bottom", iIntValue5);
                                        jSONObject7.put("insets", jSONObject111111119);
                                        str6 = r14;
                                        objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                        if (objInvoke3 instanceof Integer) {
                                            num3 = (Integer) objInvoke3;
                                        } else {
                                            num3 = null;
                                        }
                                        if (num3 != null) {
                                            jSONObject7.put("cornerRadius", num3.intValue());
                                            if (jSONObject7.length() > 0) {
                                                r2.put("buttonInfo", jSONObject7);
                                            }
                                        } else if (jSONObject7.length() > 0) {
                                            r2.put("buttonInfo", jSONObject7);
                                        }
                                    }
                                }
                                view2 = view;
                                ej30Var2 = ej30Var;
                                str10 = str6;
                                str11 = "WIREFRAME CAPTURE ERROR: ";
                            } else {
                                view2 = view;
                                if (view2 instanceof TextView) {
                                    textView = (TextView) view2;
                                    if (z) {
                                        string = null;
                                    } else {
                                        string = text2.toString();
                                    }
                                    r2.put(str8, string);
                                    r2.put("typography", k(textView));
                                    jSONObject6 = new JSONObject();
                                    if (z) {
                                        str10 = ".stackTrace";
                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                        str14 = str3;
                                        jSONArray2 = null;
                                    } else {
                                        text = textView.getText();
                                        if (text instanceof Spanned) {
                                            str10 = ".stackTrace";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            str14 = str3;
                                            jSONArray2 = null;
                                        } else {
                                            spanned = (Spanned) text;
                                            foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                            foregroundColorSpanArr.getClass();
                                            if (foregroundColorSpanArr.length == 0) {
                                                str10 = ".stackTrace";
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                str14 = str3;
                                            } else {
                                                iArr3 = new int[length];
                                                while (i4 < length) {
                                                    iArr3[i4] = textView.getCurrentTextColor();
                                                }
                                                str10 = ".stackTrace";
                                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                                it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                                while (it.hasNext()) {
                                                    ForegroundColorSpan foregroundColorSpan8 = (ForegroundColorSpan) it.next();
                                                    Iterator it9 = it;
                                                    iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan8), 0, length);
                                                    foregroundColor = foregroundColorSpan8.getForegroundColor();
                                                    while (iD < iD2) {
                                                        iArr3[iD] = foregroundColor;
                                                    }
                                                    it = it9;
                                                }
                                                jSONArray2 = new JSONArray();
                                                i5 = 0;
                                                while (i5 < length) {
                                                    i6 = i5 + 1;
                                                    while (i6 < length) {
                                                        i6++;
                                                    }
                                                    JSONObject jSONObject2111 = new JSONObject();
                                                    jSONObject2111.put("start", i5);
                                                    jSONObject2111.put("end", i6);
                                                    jSONObject2111.put(str3, e(iArr3[i5]));
                                                    jSONArray2.put(jSONObject2111);
                                                    i5 = i6;
                                                }
                                                str14 = str3;
                                                if (jSONArray2.length() <= 0) {
                                                }
                                            }
                                            jSONArray2 = null;
                                        }
                                    }
                                    if (jSONArray2 != null) {
                                        strOptString = null;
                                    } else {
                                        strOptString = null;
                                    }
                                    if (jSONArray2 != null) {
                                        jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                    } else {
                                        jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                    }
                                    jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                    r2.put("textAppearance", jSONObject6);
                                    JSONObject jSONObject2112 = new JSONObject();
                                    jSONObject2112.put("gravity", p(textView.getGravity()));
                                    jSONObject2112.put("textAlignment", q(textView.getTextAlignment()));
                                    jSONObject2112.put("maxLines", textView.getMaxLines());
                                    Unit unit11111117 = Unit.a;
                                    r2.put("textLayout", jSONObject2112);
                                    if (textView instanceof EditText) {
                                        r2.put("isPasswordField", lwi.b0(textView));
                                        if (!z) {
                                            if (string2.length() <= 0) {
                                                string2 = null;
                                            }
                                            if (string2 != null) {
                                                r2.put("hint", string2);
                                            }
                                        }
                                    }
                                    ej30Var2 = ej30Var;
                                } else {
                                    str10 = ".stackTrace";
                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                    if (view2 instanceof ImageView) {
                                        imageView = (ImageView) view2;
                                        jSONObject5 = new JSONObject();
                                        jSONObject5.put("scaleType", imageView.getScaleType().name());
                                        if (imageView.getDrawable() != null) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        jSONObject5.put("hasDrawable", z4);
                                        drawable = imageView.getDrawable();
                                        if (drawable != null) {
                                            jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                            jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                        }
                                        if (z) {
                                            ej30Var.getClass();
                                            ej30Var2 = ej30Var;
                                            strG = g(imageView, ej30Var2);
                                            if (strG != null) {
                                                jSONObject5.put("imageData", strG);
                                            }
                                        } else {
                                            ej30Var2 = ej30Var;
                                        }
                                        Unit unit11111118 = Unit.a;
                                        r2.put("imageInfo", jSONObject5);
                                    } else {
                                        ej30Var2 = ej30Var;
                                        if (view2 instanceof ProgressBar) {
                                            progressBar = (ProgressBar) view2;
                                            jSONObject4 = new JSONObject();
                                            jSONObject4.put(str2, progressBar.getProgress());
                                            jSONObject4.put("max", progressBar.getMax());
                                            jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                            progressTintList = progressBar.getProgressTintList();
                                            if (progressTintList != null) {
                                                jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                            }
                                            progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                            if (progressBackgroundTintList != null) {
                                                jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                            }
                                            if (progressBar instanceof SeekBar) {
                                                thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                                if (thumbTintList != null) {
                                                    str13 = "thumbTint";
                                                    jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                                } else {
                                                    str13 = "thumbTint";
                                                }
                                                Object obj9 = obj;
                                                str12 = LinkHeader.Parameters.Type;
                                                r2.put(str12, obj9);
                                            } else {
                                                str12 = LinkHeader.Parameters.Type;
                                                str13 = "thumbTint";
                                            }
                                            Unit unit11111119 = Unit.a;
                                            r2.put("progressInfo", jSONObject4);
                                        } else {
                                            str12 = LinkHeader.Parameters.Type;
                                            str13 = "thumbTint";
                                            if (view2 instanceof WebView) {
                                                z3 = z;
                                                l(r2, (WebView) view2, z3);
                                            }
                                        }
                                        z3 = z;
                                    }
                                }
                            }
                            z3 = z;
                            str12 = LinkHeader.Parameters.Type;
                            str13 = "thumbTint";
                        }
                    }
                    if (view2 instanceof CompoundButton) {
                        CompoundButton compoundButton8 = (CompoundButton) view2;
                        r2.put(str12, str17);
                        jSONObject9 = new JSONObject();
                        jSONObject9.put(str9, compoundButton8.isChecked());
                        numC = c(compoundButton8, "getThumbTintList");
                        if (numC != null) {
                            jSONObject9.put(str13, e(numC.intValue()));
                        }
                        numC2 = c(compoundButton8, "getTrackTintList");
                        if (numC2 != null) {
                            jSONObject9.put("trackTint", e(numC2.intValue()));
                        }
                        Unit unit111111110 = Unit.a;
                        r2.put("switchInfo", jSONObject9);
                    }
                    if (z2) {
                        JSONObject jSONObject2113 = new JSONObject();
                        CardView cardView16 = (CardView) view2;
                        jSONObject2113.put(str7, e(cardView16.getCardBackgroundColor().getDefaultColor()));
                        jSONObject2113.put("cardCornerRadius", Float.valueOf(cardView16.getRadius()));
                        jSONObject2113.put("cardElevation", Float.valueOf(cardView16.getCardElevation()));
                        Unit unit111111111 = Unit.a;
                        r2.put("cardInfo", jSONObject2113);
                    }
                    if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                        r2.put("isTextInputLayout", true);
                        objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                        if (objInvoke8 instanceof CharSequence) {
                            charSequence = (CharSequence) objInvoke8;
                        } else {
                            charSequence = null;
                        }
                        if (charSequence != null) {
                            if (z3) {
                                string5 = null;
                            } else {
                                string5 = charSequence.toString();
                            }
                            r2.put("inputHint", string5);
                        }
                    }
                    z5 = false;
                    if (view2 instanceof ViewGroup) {
                        viewGroup = (ViewGroup) view2;
                        if (viewGroup.getChildCount() > 0) {
                            if (!viewGroup.getClipChildren()) {
                                r2.put("clipChildren", z5);
                            }
                            jSONArray3 = new JSONArray();
                            while (r0.hasNext()) {
                                if (view4.getVisibility() != 0) {
                                }
                            }
                            if (jSONArray3.length() > 0) {
                                r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                            }
                        }
                    }
                    return r2;
                }
                str = "input";
            }
            if (background != null) {
                if (background instanceof ColorDrawable) {
                    jSONObject3 = new JSONObject();
                    jSONObject3.put(LinkHeader.Parameters.Type, "color");
                    jSONObject3.put("color", e(((ColorDrawable) background).getColor()));
                } else if (background instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable5 = (GradientDrawable) background;
                    jSONObject3 = new JSONObject();
                    jSONObject3.put(LinkHeader.Parameters.Type, "gradient");
                    colors = gradientDrawable5.getColors();
                    if (colors != null) {
                        jSONArray = new JSONArray();
                        while (i3 < r13) {
                            jSONArray.put(e(i7));
                        }
                        Unit unit26 = Unit.a;
                        jSONObject3.put("colors", jSONArray);
                    }
                    cornerRadius = gradientDrawable5.getCornerRadius();
                    if (cornerRadius > 0.0f) {
                        jSONObject3.put("cornerRadius", Float.valueOf(cornerRadius));
                    }
                    shape = gradientDrawable5.getShape();
                    str5 = "rectangle";
                    if (shape != 0) {
                        str5 = "oval";
                    }
                    jSONObject3.put("shape", str5);
                    r30 = jSONObject11;
                    z = zC0;
                    str3 = "color";
                    str4 = ContentType.Text.TYPE;
                    str2 = "progress";
                    obj = "slider";
                } else {
                    str17 = "switch";
                    String name7 = background.getClass().getName();
                    z = zC0;
                    zM = c.m(name7, "ReactViewBackgroundDrawable", false);
                    obj = "slider";
                    str2 = "progress";
                    str3 = "color";
                    str4 = ContentType.Text.TYPE;
                    if (zM) {
                        r30 = jSONObject11;
                        name = background.getClass().getName();
                        if (c.m(name, "ReactViewBackgroundDrawable", false)) {
                            objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                            if (objInvoke instanceof Integer) {
                                num = (Integer) objInvoke;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            fT = t(background);
                            pairR = r(background);
                            jSONObject2 = new JSONObject();
                            jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                            jSONObject2.put("solidColor", e(iIntValue));
                            if (fT != null) {
                                jSONObject2.put("cornerRadius", fT);
                            }
                            if (pairR != null) {
                                jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                            }
                            jSONObject2.put("isReactBackground", true);
                        } else {
                            objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                            if (objInvoke instanceof Integer) {
                                num = (Integer) objInvoke;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            fT = t(background);
                            pairR = r(background);
                            jSONObject2 = new JSONObject();
                            jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                            jSONObject2.put("solidColor", e(iIntValue));
                            if (fT != null) {
                                jSONObject2.put("cornerRadius", fT);
                            }
                            if (pairR != null) {
                                jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                            }
                            jSONObject2.put("isReactBackground", true);
                        }
                        jSONObject3 = jSONObject2;
                    } else {
                        r30 = jSONObject11;
                        name = background.getClass().getName();
                        if (c.m(name, "ReactViewBackgroundDrawable", false)) {
                            objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                            if (objInvoke instanceof Integer) {
                                num = (Integer) objInvoke;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            fT = t(background);
                            pairR = r(background);
                            jSONObject2 = new JSONObject();
                            jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                            jSONObject2.put("solidColor", e(iIntValue));
                            if (fT != null) {
                                jSONObject2.put("cornerRadius", fT);
                            }
                            if (pairR != null) {
                                jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                            }
                            jSONObject2.put("isReactBackground", true);
                        } else {
                            objInvoke = background.getClass().getMethod("getColor", null).invoke(background, null);
                            if (objInvoke instanceof Integer) {
                                num = (Integer) objInvoke;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            fT = t(background);
                            pairR = r(background);
                            jSONObject2 = new JSONObject();
                            jSONObject2.put(LinkHeader.Parameters.Type, "gradient");
                            jSONObject2.put("solidColor", e(iIntValue));
                            if (fT != null) {
                                jSONObject2.put("cornerRadius", fT);
                            }
                            if (pairR != null) {
                                jSONObject2.put("strokeWidth", ((Number) pairR.b).intValue());
                                jSONObject2.put("strokeColor", e(((Number) pairR.c).intValue()));
                            }
                            jSONObject2.put("isReactBackground", true);
                        }
                        jSONObject3 = jSONObject2;
                    }
                    if (jSONObject3 == null) {
                        jSONObject3 = new JSONObject();
                        jSONObject3.put(LinkHeader.Parameters.Type, "drawable");
                        jSONObject3.put("drawableClass", background.getClass().getSimpleName());
                        if (background instanceof RippleDrawable) {
                            jSONObject3.put("isRipple", true);
                        }
                        strArr = new String[]{"getFillColor", "getTintList"};
                        i = 0;
                        while (true) {
                            if (i >= 2) {
                                numValueOf = null;
                                break;
                            }
                            objInvoke2 = background.getClass().getMethod(strArr[i], null).invoke(background, null);
                            if (objInvoke2 instanceof ColorStateList) {
                                colorStateList = (ColorStateList) objInvoke2;
                            } else {
                                colorStateList = null;
                            }
                            if (colorStateList != null) {
                                numValueOf = Integer.valueOf(colorStateList.getDefaultColor());
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf == null) {
                                continue;
                            }
                            i++;
                        }
                        if (numValueOf != null) {
                            jSONObject3.put("tintColor", e(numValueOf.intValue()));
                        }
                    }
                }
                jSONObject.put("background", jSONObject3);
                str6 = "right";
                if (view.getPaddingLeft() == 0) {
                    JSONObject jSONObject1111111110 = new JSONObject();
                    jSONObject1111111110.put("left", view.getPaddingLeft());
                    jSONObject1111111110.put("top", view.getPaddingTop());
                    jSONObject1111111110.put("right", view.getPaddingRight());
                    jSONObject1111111110.put("bottom", view.getPaddingBottom());
                    Unit unit111111112 = Unit.a;
                    jSONObject.put("padding", jSONObject1111111110);
                } else {
                    JSONObject jSONObject1111111111 = new JSONObject();
                    jSONObject1111111111.put("left", view.getPaddingLeft());
                    jSONObject1111111111.put("top", view.getPaddingTop());
                    jSONObject1111111111.put("right", view.getPaddingRight());
                    jSONObject1111111111.put("bottom", view.getPaddingBottom());
                    Unit unit111111113 = Unit.a;
                    jSONObject.put("padding", jSONObject1111111111);
                }
                z2 = view instanceof CardView;
                if (z2) {
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
                    if (jSONObjectOptJSONObject2 == null) {
                        jSONObjectOptJSONObject2 = new JSONObject();
                    }
                    jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
                    CardView cardView17 = (CardView) view;
                    jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView17.getCardBackgroundColor().getDefaultColor()));
                    jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView17.getRadius()));
                    jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView17.getCardElevation()));
                    jSONObject.put("background", jSONObjectOptJSONObject2);
                }
                r2 = r30;
                r2.put("style", jSONObject);
                if (view.getTranslationX() == 0.0f) {
                    JSONObject jSONObject1111111112 = new JSONObject();
                    jSONObject1111111112.put("translationX", Float.valueOf(view.getTranslationX()));
                    jSONObject1111111112.put("translationY", Float.valueOf(view.getTranslationY()));
                    jSONObject1111111112.put("translationZ", Float.valueOf(view.getTranslationZ()));
                    jSONObject1111111112.put("rotation", Float.valueOf(view.getRotation()));
                    jSONObject1111111112.put("rotationX", Float.valueOf(view.getRotationX()));
                    jSONObject1111111112.put("rotationY", Float.valueOf(view.getRotationY()));
                    jSONObject1111111112.put("scaleX", Float.valueOf(view.getScaleX()));
                    jSONObject1111111112.put("scaleY", Float.valueOf(view.getScaleY()));
                    jSONObject1111111112.put("pivotX", Float.valueOf(view.getPivotX()));
                    jSONObject1111111112.put("pivotY", Float.valueOf(view.getPivotY()));
                    r2.put("transform", jSONObject1111111112);
                } else {
                    JSONObject jSONObject1111111113 = new JSONObject();
                    jSONObject1111111113.put("translationX", Float.valueOf(view.getTranslationX()));
                    jSONObject1111111113.put("translationY", Float.valueOf(view.getTranslationY()));
                    jSONObject1111111113.put("translationZ", Float.valueOf(view.getTranslationZ()));
                    jSONObject1111111113.put("rotation", Float.valueOf(view.getRotation()));
                    jSONObject1111111113.put("rotationX", Float.valueOf(view.getRotationX()));
                    jSONObject1111111113.put("rotationY", Float.valueOf(view.getRotationY()));
                    jSONObject1111111113.put("scaleX", Float.valueOf(view.getScaleX()));
                    jSONObject1111111113.put("scaleY", Float.valueOf(view.getScaleY()));
                    jSONObject1111111113.put("pivotX", Float.valueOf(view.getPivotX()));
                    jSONObject1111111113.put("pivotY", Float.valueOf(view.getPivotY()));
                    r2.put("transform", jSONObject1111111113);
                }
                if (view instanceof CheckBox) {
                    CheckBox checkBox9 = (CheckBox) view;
                    jSONObject10 = new JSONObject();
                    jSONObject10.put("checked", checkBox9.isChecked());
                    numD2 = d(checkBox9);
                    if (numD2 != null) {
                        jSONObject10.put("buttonTint", e(numD2.intValue()));
                    }
                    Unit unit111111114 = Unit.a;
                    r2.put("checkboxInfo", jSONObject10);
                    if (z) {
                        string6 = null;
                    } else {
                        string6 = text5.toString();
                    }
                    r2.put(str4, string6);
                    JSONObject jSONObject1111111114 = new JSONObject();
                    jSONObject1111111114.put("textColor", e(checkBox9.getCurrentTextColor()));
                    r2.put("textAppearance", jSONObject1111111114);
                    view2 = view;
                    str13 = "thumbTint";
                    str11 = "WIREFRAME CAPTURE ERROR: ";
                    str9 = "checked";
                    str7 = "cardBackgroundColor";
                    str10 = ".stackTrace";
                    z3 = z;
                    str12 = LinkHeader.Parameters.Type;
                    ej30Var2 = ej30Var;
                } else {
                    str7 = "cardBackgroundColor";
                    str8 = str4;
                    if (view instanceof RadioButton) {
                        RadioButton radioButton9 = (RadioButton) view;
                        jSONObject8 = new JSONObject();
                        jSONObject8.put("checked", radioButton9.isChecked());
                        numD = d(radioButton9);
                        if (numD != null) {
                            jSONObject8.put("buttonTint", e(numD.intValue()));
                        }
                        Unit unit111111115 = Unit.a;
                        r2.put("radioInfo", jSONObject8);
                        if (z) {
                            string4 = null;
                        } else {
                            string4 = text4.toString();
                        }
                        r2.put(str8, string4);
                        JSONObject jSONObject1111111115 = new JSONObject();
                        jSONObject1111111115.put("textColor", e(radioButton9.getCurrentTextColor()));
                        r2.put("textAppearance", jSONObject1111111115);
                        ej30Var2 = ej30Var;
                        view2 = view;
                        str13 = "thumbTint";
                        str11 = "WIREFRAME CAPTURE ERROR: ";
                        str9 = "checked";
                        str10 = ".stackTrace";
                        z3 = z;
                        str12 = LinkHeader.Parameters.Type;
                    } else {
                        str9 = "checked";
                        if (view instanceof Button) {
                            button = (Button) view;
                            if (z) {
                                string3 = null;
                            } else {
                                string3 = text3.toString();
                            }
                            r2.put(str8, string3);
                            r2.put("typography", k(button));
                            JSONObject jSONObject1111111116 = new JSONObject();
                            jSONObject1111111116.put("textColor", e(button.getCurrentTextColor()));
                            Unit unit111111116 = Unit.a;
                            r2.put("textAppearance", jSONObject1111111116);
                            JSONObject jSONObject1111111117 = new JSONObject();
                            jSONObject1111111117.put("gravity", p(button.getGravity()));
                            jSONObject1111111117.put("textAlignment", q(button.getTextAlignment()));
                            jSONObject1111111117.put("maxLines", button.getMaxLines());
                            r2.put("textLayout", jSONObject1111111117);
                            if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                                str6 = ".stackTrace";
                            } else {
                                cls = button.getClass();
                                jSONObject7 = new JSONObject();
                                objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                                if (objInvoke4 instanceof Integer) {
                                    num4 = (Integer) objInvoke4;
                                } else {
                                    num4 = null;
                                }
                                objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                                if (objInvoke5 instanceof Integer) {
                                    num5 = (Integer) objInvoke5;
                                } else {
                                    num5 = null;
                                }
                                objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                                if (objInvoke6 instanceof Integer) {
                                    num6 = (Integer) objInvoke6;
                                } else {
                                    num6 = null;
                                }
                                objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                                if (objInvoke7 instanceof Integer) {
                                    num7 = (Integer) objInvoke7;
                                } else {
                                    num7 = null;
                                }
                                if (num4 == null) {
                                    JSONObject jSONObject1111111118 = new JSONObject();
                                    if (num4 != null) {
                                        iIntValue2 = num4.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    jSONObject1111111118.put("left", iIntValue2);
                                    if (num5 != null) {
                                        iIntValue3 = num5.intValue();
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    jSONObject1111111118.put("top", iIntValue3);
                                    if (num6 != null) {
                                        iIntValue4 = num6.intValue();
                                    } else {
                                        iIntValue4 = 0;
                                    }
                                    jSONObject1111111118.put("right", iIntValue4);
                                    if (num7 != null) {
                                        iIntValue5 = num7.intValue();
                                    } else {
                                        iIntValue5 = 0;
                                    }
                                    jSONObject1111111118.put("bottom", iIntValue5);
                                    jSONObject7.put("insets", jSONObject1111111118);
                                    str6 = r14;
                                    objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                    if (objInvoke3 instanceof Integer) {
                                        num3 = (Integer) objInvoke3;
                                    } else {
                                        num3 = null;
                                    }
                                    if (num3 != null) {
                                        jSONObject7.put("cornerRadius", num3.intValue());
                                        if (jSONObject7.length() > 0) {
                                            r2.put("buttonInfo", jSONObject7);
                                        }
                                    } else if (jSONObject7.length() > 0) {
                                        r2.put("buttonInfo", jSONObject7);
                                    }
                                } else {
                                    JSONObject jSONObject1111111119 = new JSONObject();
                                    if (num4 != null) {
                                        iIntValue2 = num4.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    jSONObject1111111119.put("left", iIntValue2);
                                    if (num5 != null) {
                                        iIntValue3 = num5.intValue();
                                    } else {
                                        iIntValue3 = 0;
                                    }
                                    jSONObject1111111119.put("top", iIntValue3);
                                    if (num6 != null) {
                                        iIntValue4 = num6.intValue();
                                    } else {
                                        iIntValue4 = 0;
                                    }
                                    jSONObject1111111119.put("right", iIntValue4);
                                    if (num7 != null) {
                                        iIntValue5 = num7.intValue();
                                    } else {
                                        iIntValue5 = 0;
                                    }
                                    jSONObject1111111119.put("bottom", iIntValue5);
                                    jSONObject7.put("insets", jSONObject1111111119);
                                    str6 = r14;
                                    objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                                    if (objInvoke3 instanceof Integer) {
                                        num3 = (Integer) objInvoke3;
                                    } else {
                                        num3 = null;
                                    }
                                    if (num3 != null) {
                                        jSONObject7.put("cornerRadius", num3.intValue());
                                        if (jSONObject7.length() > 0) {
                                            r2.put("buttonInfo", jSONObject7);
                                        }
                                    } else if (jSONObject7.length() > 0) {
                                        r2.put("buttonInfo", jSONObject7);
                                    }
                                }
                            }
                            view2 = view;
                            ej30Var2 = ej30Var;
                            str10 = str6;
                            str11 = "WIREFRAME CAPTURE ERROR: ";
                        } else {
                            view2 = view;
                            if (view2 instanceof TextView) {
                                textView = (TextView) view2;
                                if (z) {
                                    string = null;
                                } else {
                                    string = text2.toString();
                                }
                                r2.put(str8, string);
                                r2.put("typography", k(textView));
                                jSONObject6 = new JSONObject();
                                if (z) {
                                    str10 = ".stackTrace";
                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                    str14 = str3;
                                    jSONArray2 = null;
                                } else {
                                    text = textView.getText();
                                    if (text instanceof Spanned) {
                                        str10 = ".stackTrace";
                                        str11 = "WIREFRAME CAPTURE ERROR: ";
                                        str14 = str3;
                                        jSONArray2 = null;
                                    } else {
                                        spanned = (Spanned) text;
                                        foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                        foregroundColorSpanArr.getClass();
                                        if (foregroundColorSpanArr.length == 0) {
                                            str10 = ".stackTrace";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            str14 = str3;
                                        } else {
                                            iArr3 = new int[length];
                                            while (i4 < length) {
                                                iArr3[i4] = textView.getCurrentTextColor();
                                            }
                                            str10 = ".stackTrace";
                                            str11 = "WIREFRAME CAPTURE ERROR: ";
                                            it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                            while (it.hasNext()) {
                                                ForegroundColorSpan foregroundColorSpan9 = (ForegroundColorSpan) it.next();
                                                Iterator it10 = it;
                                                iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan9), 0, length);
                                                foregroundColor = foregroundColorSpan9.getForegroundColor();
                                                while (iD < iD2) {
                                                    iArr3[iD] = foregroundColor;
                                                }
                                                it = it10;
                                            }
                                            jSONArray2 = new JSONArray();
                                            i5 = 0;
                                            while (i5 < length) {
                                                i6 = i5 + 1;
                                                while (i6 < length) {
                                                    i6++;
                                                }
                                                JSONObject jSONObject2114 = new JSONObject();
                                                jSONObject2114.put("start", i5);
                                                jSONObject2114.put("end", i6);
                                                jSONObject2114.put(str3, e(iArr3[i5]));
                                                jSONArray2.put(jSONObject2114);
                                                i5 = i6;
                                            }
                                            str14 = str3;
                                            if (jSONArray2.length() <= 0) {
                                            }
                                        }
                                        jSONArray2 = null;
                                    }
                                }
                                if (jSONArray2 != null) {
                                    strOptString = null;
                                } else {
                                    strOptString = null;
                                }
                                if (jSONArray2 != null) {
                                    jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                } else {
                                    jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                                }
                                jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                                r2.put("textAppearance", jSONObject6);
                                JSONObject jSONObject2115 = new JSONObject();
                                jSONObject2115.put("gravity", p(textView.getGravity()));
                                jSONObject2115.put("textAlignment", q(textView.getTextAlignment()));
                                jSONObject2115.put("maxLines", textView.getMaxLines());
                                Unit unit111111117 = Unit.a;
                                r2.put("textLayout", jSONObject2115);
                                if (textView instanceof EditText) {
                                    r2.put("isPasswordField", lwi.b0(textView));
                                    if (!z) {
                                        if (string2.length() <= 0) {
                                            string2 = null;
                                        }
                                        if (string2 != null) {
                                            r2.put("hint", string2);
                                        }
                                    }
                                }
                                ej30Var2 = ej30Var;
                            } else {
                                str10 = ".stackTrace";
                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                if (view2 instanceof ImageView) {
                                    imageView = (ImageView) view2;
                                    jSONObject5 = new JSONObject();
                                    jSONObject5.put("scaleType", imageView.getScaleType().name());
                                    if (imageView.getDrawable() != null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    jSONObject5.put("hasDrawable", z4);
                                    drawable = imageView.getDrawable();
                                    if (drawable != null) {
                                        jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                        jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                                    }
                                    if (z) {
                                        ej30Var.getClass();
                                        ej30Var2 = ej30Var;
                                        strG = g(imageView, ej30Var2);
                                        if (strG != null) {
                                            jSONObject5.put("imageData", strG);
                                        }
                                    } else {
                                        ej30Var2 = ej30Var;
                                    }
                                    Unit unit111111118 = Unit.a;
                                    r2.put("imageInfo", jSONObject5);
                                } else {
                                    ej30Var2 = ej30Var;
                                    if (view2 instanceof ProgressBar) {
                                        progressBar = (ProgressBar) view2;
                                        jSONObject4 = new JSONObject();
                                        jSONObject4.put(str2, progressBar.getProgress());
                                        jSONObject4.put("max", progressBar.getMax());
                                        jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                        progressTintList = progressBar.getProgressTintList();
                                        if (progressTintList != null) {
                                            jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                        }
                                        progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                        if (progressBackgroundTintList != null) {
                                            jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                        }
                                        if (progressBar instanceof SeekBar) {
                                            thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                            if (thumbTintList != null) {
                                                str13 = "thumbTint";
                                                jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                            } else {
                                                str13 = "thumbTint";
                                            }
                                            Object obj10 = obj;
                                            str12 = LinkHeader.Parameters.Type;
                                            r2.put(str12, obj10);
                                        } else {
                                            str12 = LinkHeader.Parameters.Type;
                                            str13 = "thumbTint";
                                        }
                                        Unit unit111111119 = Unit.a;
                                        r2.put("progressInfo", jSONObject4);
                                    } else {
                                        str12 = LinkHeader.Parameters.Type;
                                        str13 = "thumbTint";
                                        if (view2 instanceof WebView) {
                                            z3 = z;
                                            l(r2, (WebView) view2, z3);
                                        }
                                    }
                                    z3 = z;
                                }
                            }
                        }
                        z3 = z;
                        str12 = LinkHeader.Parameters.Type;
                        str13 = "thumbTint";
                    }
                }
                if (view2 instanceof CompoundButton) {
                    CompoundButton compoundButton9 = (CompoundButton) view2;
                    r2.put(str12, str17);
                    jSONObject9 = new JSONObject();
                    jSONObject9.put(str9, compoundButton9.isChecked());
                    numC = c(compoundButton9, "getThumbTintList");
                    if (numC != null) {
                        jSONObject9.put(str13, e(numC.intValue()));
                    }
                    numC2 = c(compoundButton9, "getTrackTintList");
                    if (numC2 != null) {
                        jSONObject9.put("trackTint", e(numC2.intValue()));
                    }
                    Unit unit1111111110 = Unit.a;
                    r2.put("switchInfo", jSONObject9);
                }
                if (z2) {
                    JSONObject jSONObject2116 = new JSONObject();
                    CardView cardView18 = (CardView) view2;
                    jSONObject2116.put(str7, e(cardView18.getCardBackgroundColor().getDefaultColor()));
                    jSONObject2116.put("cardCornerRadius", Float.valueOf(cardView18.getRadius()));
                    jSONObject2116.put("cardElevation", Float.valueOf(cardView18.getCardElevation()));
                    Unit unit1111111111 = Unit.a;
                    r2.put("cardInfo", jSONObject2116);
                }
                if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                    r2.put("isTextInputLayout", true);
                    objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                    if (objInvoke8 instanceof CharSequence) {
                        charSequence = (CharSequence) objInvoke8;
                    } else {
                        charSequence = null;
                    }
                    if (charSequence != null) {
                        if (z3) {
                            string5 = null;
                        } else {
                            string5 = charSequence.toString();
                        }
                        r2.put("inputHint", string5);
                    }
                }
                z5 = false;
                if (view2 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view2;
                    if (viewGroup.getChildCount() > 0) {
                        if (!viewGroup.getClipChildren()) {
                            r2.put("clipChildren", z5);
                        }
                        jSONArray3 = new JSONArray();
                        while (r0.hasNext()) {
                            if (view4.getVisibility() != 0) {
                            }
                        }
                        if (jSONArray3.length() > 0) {
                            r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                        }
                    }
                }
                return r2;
            }
            jSONObject3 = new JSONObject();
            jSONObject3.put(LinkHeader.Parameters.Type, "none");
            if (StringsKt.L(view2.getClass().getName(), "TextInputLayout", false)) {
                r2.put("isTextInputLayout", true);
                objInvoke8 = view2.getClass().getMethod("getHint", null).invoke(view2, null);
                if (objInvoke8 instanceof CharSequence) {
                    charSequence = (CharSequence) objInvoke8;
                } else {
                    charSequence = null;
                }
                if (charSequence != null) {
                    if (z3) {
                        string5 = null;
                    } else {
                        string5 = charSequence.toString();
                    }
                    r2.put("inputHint", string5);
                }
            }
            z5 = false;
        } catch (Exception e9) {
            e = e9;
            str15 = str11;
            str16 = str10;
            si30 si30Var8 = si30.a;
            z5 = false;
            si30.c(str15 + e + str16, ezw.ERROR, 0, 4);
        }
        c = 1;
        jSONObject11.put(LinkHeader.Parameters.Type, str);
        jSONObject11.put("className", view.getClass().getSimpleName());
        jSONObject11.put("fullClassName", view.getClass().getName());
        JSONObject jSONObject123 = new JSONObject();
        jSONObject123.put("x", iArr5[0] - iArr2[0]);
        jSONObject123.put("y", iArr5[c] - iArr2[c]);
        jSONObject123.put("width", view.getWidth());
        jSONObject123.put("height", view.getHeight());
        Unit unit27 = Unit.a;
        jSONObject11.put("frame", jSONObject123);
        r6 = c;
        jSONObject11.put("visible", r6);
        jSONObject11.put("alpha", Float.valueOf(view.getAlpha()));
        zC0 = lwi.c0(view);
        jSONObject11.put("redacted", zC0);
        if (view instanceof nl30) {
            jSONObject11.put("surveyPlaceholder", r6);
        }
        jSONObject = new JSONObject();
        background = view.getBackground();
        int[] iArr11 = iArr2;
        r30 = jSONObject11;
        z = zC0;
        str3 = "color";
        str4 = ContentType.Text.TYPE;
        str2 = "progress";
        obj = "slider";
        str17 = "switch";
        jSONObject.put("background", jSONObject3);
        str6 = "right";
        if (view.getPaddingLeft() == 0) {
            JSONObject jSONObject11111111110 = new JSONObject();
            jSONObject11111111110.put("left", view.getPaddingLeft());
            jSONObject11111111110.put("top", view.getPaddingTop());
            jSONObject11111111110.put("right", view.getPaddingRight());
            jSONObject11111111110.put("bottom", view.getPaddingBottom());
            Unit unit1111111112 = Unit.a;
            jSONObject.put("padding", jSONObject11111111110);
        } else {
            JSONObject jSONObject11111111111 = new JSONObject();
            jSONObject11111111111.put("left", view.getPaddingLeft());
            jSONObject11111111111.put("top", view.getPaddingTop());
            jSONObject11111111111.put("right", view.getPaddingRight());
            jSONObject11111111111.put("bottom", view.getPaddingBottom());
            Unit unit1111111113 = Unit.a;
            jSONObject.put("padding", jSONObject11111111111);
        }
        z2 = view instanceof CardView;
        if (z2) {
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("background");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            jSONObjectOptJSONObject2.put(LinkHeader.Parameters.Type, "card");
            CardView cardView19 = (CardView) view;
            jSONObjectOptJSONObject2.put("cardBackgroundColor", e(cardView19.getCardBackgroundColor().getDefaultColor()));
            jSONObjectOptJSONObject2.put("cardCornerRadius", Float.valueOf(cardView19.getRadius()));
            jSONObjectOptJSONObject2.put("cardElevation", Float.valueOf(cardView19.getCardElevation()));
            jSONObject.put("background", jSONObjectOptJSONObject2);
        }
        r2 = r30;
        r2.put("style", jSONObject);
        if (view.getTranslationX() == 0.0f) {
            JSONObject jSONObject11111111112 = new JSONObject();
            jSONObject11111111112.put("translationX", Float.valueOf(view.getTranslationX()));
            jSONObject11111111112.put("translationY", Float.valueOf(view.getTranslationY()));
            jSONObject11111111112.put("translationZ", Float.valueOf(view.getTranslationZ()));
            jSONObject11111111112.put("rotation", Float.valueOf(view.getRotation()));
            jSONObject11111111112.put("rotationX", Float.valueOf(view.getRotationX()));
            jSONObject11111111112.put("rotationY", Float.valueOf(view.getRotationY()));
            jSONObject11111111112.put("scaleX", Float.valueOf(view.getScaleX()));
            jSONObject11111111112.put("scaleY", Float.valueOf(view.getScaleY()));
            jSONObject11111111112.put("pivotX", Float.valueOf(view.getPivotX()));
            jSONObject11111111112.put("pivotY", Float.valueOf(view.getPivotY()));
            r2.put("transform", jSONObject11111111112);
        } else {
            JSONObject jSONObject11111111113 = new JSONObject();
            jSONObject11111111113.put("translationX", Float.valueOf(view.getTranslationX()));
            jSONObject11111111113.put("translationY", Float.valueOf(view.getTranslationY()));
            jSONObject11111111113.put("translationZ", Float.valueOf(view.getTranslationZ()));
            jSONObject11111111113.put("rotation", Float.valueOf(view.getRotation()));
            jSONObject11111111113.put("rotationX", Float.valueOf(view.getRotationX()));
            jSONObject11111111113.put("rotationY", Float.valueOf(view.getRotationY()));
            jSONObject11111111113.put("scaleX", Float.valueOf(view.getScaleX()));
            jSONObject11111111113.put("scaleY", Float.valueOf(view.getScaleY()));
            jSONObject11111111113.put("pivotX", Float.valueOf(view.getPivotX()));
            jSONObject11111111113.put("pivotY", Float.valueOf(view.getPivotY()));
            r2.put("transform", jSONObject11111111113);
        }
        if (view instanceof CheckBox) {
            CheckBox checkBox10 = (CheckBox) view;
            jSONObject10 = new JSONObject();
            jSONObject10.put("checked", checkBox10.isChecked());
            numD2 = d(checkBox10);
            if (numD2 != null) {
                jSONObject10.put("buttonTint", e(numD2.intValue()));
            }
            Unit unit1111111114 = Unit.a;
            r2.put("checkboxInfo", jSONObject10);
            if (z) {
                string6 = null;
            } else {
                string6 = text5.toString();
            }
            r2.put(str4, string6);
            JSONObject jSONObject11111111114 = new JSONObject();
            jSONObject11111111114.put("textColor", e(checkBox10.getCurrentTextColor()));
            r2.put("textAppearance", jSONObject11111111114);
            view2 = view;
            str13 = "thumbTint";
            str11 = "WIREFRAME CAPTURE ERROR: ";
            str9 = "checked";
            str7 = "cardBackgroundColor";
            str10 = ".stackTrace";
            z3 = z;
            str12 = LinkHeader.Parameters.Type;
            ej30Var2 = ej30Var;
        } else {
            str7 = "cardBackgroundColor";
            str8 = str4;
            if (view instanceof RadioButton) {
                RadioButton radioButton10 = (RadioButton) view;
                jSONObject8 = new JSONObject();
                jSONObject8.put("checked", radioButton10.isChecked());
                numD = d(radioButton10);
                if (numD != null) {
                    jSONObject8.put("buttonTint", e(numD.intValue()));
                }
                Unit unit1111111115 = Unit.a;
                r2.put("radioInfo", jSONObject8);
                if (z) {
                    string4 = null;
                } else {
                    string4 = text4.toString();
                }
                r2.put(str8, string4);
                JSONObject jSONObject11111111115 = new JSONObject();
                jSONObject11111111115.put("textColor", e(radioButton10.getCurrentTextColor()));
                r2.put("textAppearance", jSONObject11111111115);
                ej30Var2 = ej30Var;
                view2 = view;
                str13 = "thumbTint";
                str11 = "WIREFRAME CAPTURE ERROR: ";
                str9 = "checked";
                str10 = ".stackTrace";
                z3 = z;
                str12 = LinkHeader.Parameters.Type;
            } else {
                str9 = "checked";
                if (view instanceof Button) {
                    button = (Button) view;
                    if (z) {
                        string3 = null;
                    } else {
                        string3 = text3.toString();
                    }
                    r2.put(str8, string3);
                    r2.put("typography", k(button));
                    JSONObject jSONObject11111111116 = new JSONObject();
                    jSONObject11111111116.put("textColor", e(button.getCurrentTextColor()));
                    Unit unit1111111116 = Unit.a;
                    r2.put("textAppearance", jSONObject11111111116);
                    JSONObject jSONObject11111111117 = new JSONObject();
                    jSONObject11111111117.put("gravity", p(button.getGravity()));
                    jSONObject11111111117.put("textAlignment", q(button.getTextAlignment()));
                    jSONObject11111111117.put("maxLines", button.getMaxLines());
                    r2.put("textLayout", jSONObject11111111117);
                    if (StringsKt.L(button.getClass().getName(), "MaterialButton", false)) {
                        str6 = ".stackTrace";
                    } else {
                        cls = button.getClass();
                        jSONObject7 = new JSONObject();
                        objInvoke4 = cls.getMethod("getInsetLeft", null).invoke(button, null);
                        if (objInvoke4 instanceof Integer) {
                            num4 = (Integer) objInvoke4;
                        } else {
                            num4 = null;
                        }
                        objInvoke5 = cls.getMethod("getInsetTop", null).invoke(button, null);
                        if (objInvoke5 instanceof Integer) {
                            num5 = (Integer) objInvoke5;
                        } else {
                            num5 = null;
                        }
                        objInvoke6 = cls.getMethod("getInsetRight", null).invoke(button, null);
                        if (objInvoke6 instanceof Integer) {
                            num6 = (Integer) objInvoke6;
                        } else {
                            num6 = null;
                        }
                        objInvoke7 = cls.getMethod("getInsetBottom", null).invoke(button, null);
                        if (objInvoke7 instanceof Integer) {
                            num7 = (Integer) objInvoke7;
                        } else {
                            num7 = null;
                        }
                        if (num4 == null) {
                            JSONObject jSONObject11111111118 = new JSONObject();
                            if (num4 != null) {
                                iIntValue2 = num4.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            jSONObject11111111118.put("left", iIntValue2);
                            if (num5 != null) {
                                iIntValue3 = num5.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            jSONObject11111111118.put("top", iIntValue3);
                            if (num6 != null) {
                                iIntValue4 = num6.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            jSONObject11111111118.put("right", iIntValue4);
                            if (num7 != null) {
                                iIntValue5 = num7.intValue();
                            } else {
                                iIntValue5 = 0;
                            }
                            jSONObject11111111118.put("bottom", iIntValue5);
                            jSONObject7.put("insets", jSONObject11111111118);
                            str6 = r14;
                            objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                            if (objInvoke3 instanceof Integer) {
                                num3 = (Integer) objInvoke3;
                            } else {
                                num3 = null;
                            }
                            if (num3 != null) {
                                jSONObject7.put("cornerRadius", num3.intValue());
                                if (jSONObject7.length() > 0) {
                                    r2.put("buttonInfo", jSONObject7);
                                }
                            } else if (jSONObject7.length() > 0) {
                                r2.put("buttonInfo", jSONObject7);
                            }
                        } else {
                            JSONObject jSONObject11111111119 = new JSONObject();
                            if (num4 != null) {
                                iIntValue2 = num4.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            jSONObject11111111119.put("left", iIntValue2);
                            if (num5 != null) {
                                iIntValue3 = num5.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            jSONObject11111111119.put("top", iIntValue3);
                            if (num6 != null) {
                                iIntValue4 = num6.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            jSONObject11111111119.put("right", iIntValue4);
                            if (num7 != null) {
                                iIntValue5 = num7.intValue();
                            } else {
                                iIntValue5 = 0;
                            }
                            jSONObject11111111119.put("bottom", iIntValue5);
                            jSONObject7.put("insets", jSONObject11111111119);
                            str6 = r14;
                            objInvoke3 = cls.getMethod("getCornerRadius", null).invoke(button, null);
                            if (objInvoke3 instanceof Integer) {
                                num3 = (Integer) objInvoke3;
                            } else {
                                num3 = null;
                            }
                            if (num3 != null) {
                                jSONObject7.put("cornerRadius", num3.intValue());
                                if (jSONObject7.length() > 0) {
                                    r2.put("buttonInfo", jSONObject7);
                                }
                            } else if (jSONObject7.length() > 0) {
                                r2.put("buttonInfo", jSONObject7);
                            }
                        }
                    }
                    view2 = view;
                    ej30Var2 = ej30Var;
                    str10 = str6;
                    str11 = "WIREFRAME CAPTURE ERROR: ";
                } else {
                    view2 = view;
                    if (view2 instanceof TextView) {
                        textView = (TextView) view2;
                        if (z) {
                            string = null;
                        } else {
                            string = text2.toString();
                        }
                        r2.put(str8, string);
                        r2.put("typography", k(textView));
                        jSONObject6 = new JSONObject();
                        if (z) {
                            str10 = ".stackTrace";
                            str11 = "WIREFRAME CAPTURE ERROR: ";
                            str14 = str3;
                            jSONArray2 = null;
                        } else {
                            text = textView.getText();
                            if (text instanceof Spanned) {
                                str10 = ".stackTrace";
                                str11 = "WIREFRAME CAPTURE ERROR: ";
                                str14 = str3;
                                jSONArray2 = null;
                            } else {
                                spanned = (Spanned) text;
                                foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class);
                                foregroundColorSpanArr.getClass();
                                if (foregroundColorSpanArr.length == 0) {
                                    str10 = ".stackTrace";
                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                    str14 = str3;
                                } else {
                                    iArr3 = new int[length];
                                    while (i4 < length) {
                                        iArr3[i4] = textView.getCurrentTextColor();
                                    }
                                    str10 = ".stackTrace";
                                    str11 = "WIREFRAME CAPTURE ERROR: ";
                                    it = w52.P(foregroundColorSpanArr, new pv20((Spanned) text, (byte) 1)).iterator();
                                    while (it.hasNext()) {
                                        ForegroundColorSpan foregroundColorSpan10 = (ForegroundColorSpan) it.next();
                                        Iterator it11 = it;
                                        iD2 = ixr.d(spanned.getSpanEnd(foregroundColorSpan10), 0, length);
                                        foregroundColor = foregroundColorSpan10.getForegroundColor();
                                        while (iD < iD2) {
                                            iArr3[iD] = foregroundColor;
                                        }
                                        it = it11;
                                    }
                                    jSONArray2 = new JSONArray();
                                    i5 = 0;
                                    while (i5 < length) {
                                        i6 = i5 + 1;
                                        while (i6 < length) {
                                            i6++;
                                        }
                                        JSONObject jSONObject2117 = new JSONObject();
                                        jSONObject2117.put("start", i5);
                                        jSONObject2117.put("end", i6);
                                        jSONObject2117.put(str3, e(iArr3[i5]));
                                        jSONArray2.put(jSONObject2117);
                                        i5 = i6;
                                    }
                                    str14 = str3;
                                    if (jSONArray2.length() <= 0) {
                                    }
                                }
                                jSONArray2 = null;
                            }
                        }
                        if (jSONArray2 != null) {
                            strOptString = null;
                        } else {
                            strOptString = null;
                        }
                        if (jSONArray2 != null) {
                            jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                        } else {
                            jSONObject6.put("textColor", e(textView.getCurrentTextColor()));
                        }
                        jSONObject6.put("hintTextColor", e(textView.getCurrentHintTextColor()));
                        r2.put("textAppearance", jSONObject6);
                        JSONObject jSONObject2118 = new JSONObject();
                        jSONObject2118.put("gravity", p(textView.getGravity()));
                        jSONObject2118.put("textAlignment", q(textView.getTextAlignment()));
                        jSONObject2118.put("maxLines", textView.getMaxLines());
                        Unit unit1111111117 = Unit.a;
                        r2.put("textLayout", jSONObject2118);
                        if (textView instanceof EditText) {
                            r2.put("isPasswordField", lwi.b0(textView));
                            if (!z) {
                                if (string2.length() <= 0) {
                                    string2 = null;
                                }
                                if (string2 != null) {
                                    r2.put("hint", string2);
                                }
                            }
                        }
                        ej30Var2 = ej30Var;
                    } else {
                        str10 = ".stackTrace";
                        str11 = "WIREFRAME CAPTURE ERROR: ";
                        if (view2 instanceof ImageView) {
                            imageView = (ImageView) view2;
                            jSONObject5 = new JSONObject();
                            jSONObject5.put("scaleType", imageView.getScaleType().name());
                            if (imageView.getDrawable() != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            jSONObject5.put("hasDrawable", z4);
                            drawable = imageView.getDrawable();
                            if (drawable != null) {
                                jSONObject5.put("intrinsicWidth", drawable.getIntrinsicWidth());
                                jSONObject5.put("intrinsicHeight", drawable.getIntrinsicHeight());
                            }
                            if (z) {
                                ej30Var.getClass();
                                ej30Var2 = ej30Var;
                                strG = g(imageView, ej30Var2);
                                if (strG != null) {
                                    jSONObject5.put("imageData", strG);
                                }
                            } else {
                                ej30Var2 = ej30Var;
                            }
                            Unit unit1111111118 = Unit.a;
                            r2.put("imageInfo", jSONObject5);
                        } else {
                            ej30Var2 = ej30Var;
                            if (view2 instanceof ProgressBar) {
                                progressBar = (ProgressBar) view2;
                                jSONObject4 = new JSONObject();
                                jSONObject4.put(str2, progressBar.getProgress());
                                jSONObject4.put("max", progressBar.getMax());
                                jSONObject4.put("isIndeterminate", progressBar.isIndeterminate());
                                progressTintList = progressBar.getProgressTintList();
                                if (progressTintList != null) {
                                    jSONObject4.put("progressTint", e(progressTintList.getDefaultColor()));
                                }
                                progressBackgroundTintList = progressBar.getProgressBackgroundTintList();
                                if (progressBackgroundTintList != null) {
                                    jSONObject4.put("progressBackgroundTint", e(progressBackgroundTintList.getDefaultColor()));
                                }
                                if (progressBar instanceof SeekBar) {
                                    thumbTintList = ((SeekBar) progressBar).getThumbTintList();
                                    if (thumbTintList != null) {
                                        str13 = "thumbTint";
                                        jSONObject4.put(str13, e(thumbTintList.getDefaultColor()));
                                    } else {
                                        str13 = "thumbTint";
                                    }
                                    Object obj11 = obj;
                                    str12 = LinkHeader.Parameters.Type;
                                    r2.put(str12, obj11);
                                } else {
                                    str12 = LinkHeader.Parameters.Type;
                                    str13 = "thumbTint";
                                }
                                Unit unit1111111119 = Unit.a;
                                r2.put("progressInfo", jSONObject4);
                            } else {
                                str12 = LinkHeader.Parameters.Type;
                                str13 = "thumbTint";
                                if (view2 instanceof WebView) {
                                    z3 = z;
                                    l(r2, (WebView) view2, z3);
                                }
                            }
                            z3 = z;
                        }
                    }
                }
                z3 = z;
                str12 = LinkHeader.Parameters.Type;
                str13 = "thumbTint";
            }
        }
        if (view2 instanceof CompoundButton) {
            CompoundButton compoundButton10 = (CompoundButton) view2;
            r2.put(str12, str17);
            jSONObject9 = new JSONObject();
            jSONObject9.put(str9, compoundButton10.isChecked());
            numC = c(compoundButton10, "getThumbTintList");
            if (numC != null) {
                jSONObject9.put(str13, e(numC.intValue()));
            }
            numC2 = c(compoundButton10, "getTrackTintList");
            if (numC2 != null) {
                jSONObject9.put("trackTint", e(numC2.intValue()));
            }
            Unit unit11111111110 = Unit.a;
            r2.put("switchInfo", jSONObject9);
        }
        if (z2) {
            JSONObject jSONObject2119 = new JSONObject();
            CardView cardView110 = (CardView) view2;
            jSONObject2119.put(str7, e(cardView110.getCardBackgroundColor().getDefaultColor()));
            jSONObject2119.put("cardCornerRadius", Float.valueOf(cardView110.getRadius()));
            jSONObject2119.put("cardElevation", Float.valueOf(cardView110.getCardElevation()));
            Unit unit11111111111 = Unit.a;
            r2.put("cardInfo", jSONObject2119);
        }
        if (view2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) view2;
            if (viewGroup.getChildCount() > 0) {
                if (!viewGroup.getClipChildren()) {
                    r2.put("clipChildren", z5);
                }
                jSONArray3 = new JSONArray();
                while (r0.hasNext()) {
                    if (view4.getVisibility() != 0) {
                    }
                }
                if (jSONArray3.length() > 0) {
                    r2.put(MapboxMap.QFE_CHILDREN, jSONArray3);
                }
            }
        }
        return r2;
    }

    public static final JSONObject k(TextView textView) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("textSize", Float.valueOf(textView.getTextSize()));
        Typeface typeface = textView.getTypeface();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("isBold", typeface != null ? typeface.isBold() : false);
        jSONObject2.put("isItalic", typeface != null ? typeface.isItalic() : false);
        Unit unit = Unit.a;
        jSONObject.put("typeface", jSONObject2);
        jSONObject.put("letterSpacing", Float.valueOf(textView.getLetterSpacing()));
        TextPaint paint = textView.getPaint();
        if (!paint.isUnderlineText() && !paint.isStrikeThruText()) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("isUnderline", paint.isUnderlineText());
        jSONObject3.put("isStrikeThrough", paint.isStrikeThruText());
        jSONObject.put("paintFlags", jSONObject3);
        return jSONObject;
    }

    public static final void l(JSONObject jSONObject, WebView webView, boolean z) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("contentHeight", webView.getContentHeight());
        jSONObject2.put("scale", Float.valueOf(webView.getScale()));
        if (!z) {
            String strEncodeToString = null;
            if (webView.getWidth() > 0 && webView.getHeight() > 0) {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(webView.getWidth(), webView.getHeight(), Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    webView.draw(new Canvas(bitmapCreateBitmap));
                    if (m(bitmapCreateBitmap)) {
                        bitmapCreateBitmap.recycle();
                    } else {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                        bitmapCreateBitmap.recycle();
                        strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    }
                } catch (Exception unused) {
                }
            }
            if (strEncodeToString != null) {
                jSONObject2.put("imageData", strEncodeToString);
            }
        }
        Unit unit = Unit.a;
        jSONObject.put("webViewInfo", jSONObject2);
    }

    public static final boolean m(Bitmap bitmap) {
        if (bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
            List<Pair> listJ = iz4.j(new Pair(0, 0), new Pair(Integer.valueOf(bitmap.getWidth() / 2), Integer.valueOf(bitmap.getHeight() / 2)), new Pair(Integer.valueOf(bitmap.getWidth() - 1), 0), new Pair(0, Integer.valueOf(bitmap.getHeight() - 1)), new Pair(Integer.valueOf(bitmap.getWidth() - 1), Integer.valueOf(bitmap.getHeight() - 1)));
            int pixel = bitmap.getPixel(0, 0);
            if (Color.alpha(pixel) == 0) {
                if (!(listJ instanceof Collection) || !listJ.isEmpty()) {
                    for (Pair pair : listJ) {
                        if (Color.alpha(bitmap.getPixel(((Number) pair.b).intValue(), ((Number) pair.c).intValue())) != 0) {
                            return false;
                        }
                    }
                }
                return true;
            }
            if (!(listJ instanceof Collection) || !listJ.isEmpty()) {
                for (Pair pair2 : listJ) {
                    if (bitmap.getPixel(((Number) pair2.b).intValue(), ((Number) pair2.c).intValue()) != pixel) {
                        return false;
                    }
                }
            }
            if (pixel != -1 && pixel != 0) {
                return false;
            }
        }
        return true;
    }

    public static final Object n(View view, ej30 ej30Var) {
        Object fctVar;
        view.getClass();
        ej30Var.getClass();
        if (!view.isAttachedToWindow()) {
            ect ectVar = gct.c;
            fctVar = new fct(new IllegalStateException(d6e.B("View ", view.getClass().getSimpleName(), " is not attached to window.")));
        } else if (view.getWidth() == 0 || view.getHeight() == 0) {
            ect ectVar2 = gct.c;
            String simpleName = view.getClass().getSimpleName();
            int width = view.getWidth();
            int height = view.getHeight();
            StringBuilder sbS = u.s(width, "View ", simpleName, " has invalid dimensions: width=", ", height=");
            sbS.append(height);
            fctVar = new fct(new IllegalStateException(sbS.toString()));
        } else {
            try {
                fctVar = j(view, null, ej30Var);
                ect ectVar3 = gct.c;
            } catch (Exception e) {
                ect ectVar4 = gct.c;
                fctVar = new fct(new RuntimeException("Failed to build wireframe for view: ".concat(view.getClass().getSimpleName()), e));
            }
        }
        if (fctVar instanceof fct) {
            return fctVar;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 8);
        jSONObject.put("timestamp", System.currentTimeMillis());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("density", Float.valueOf(view.getResources().getDisplayMetrics().density));
        jSONObject2.put("scaledDensity", Float.valueOf(view.getResources().getDisplayMetrics().scaledDensity));
        jSONObject2.put("densityDpi", view.getResources().getDisplayMetrics().densityDpi);
        jSONObject2.put("widthPixels", view.getResources().getDisplayMetrics().widthPixels);
        jSONObject2.put("heightPixels", view.getResources().getDisplayMetrics().heightPixels);
        jSONObject2.put("xdpi", Float.valueOf(view.getResources().getDisplayMetrics().xdpi));
        jSONObject2.put("ydpi", Float.valueOf(view.getResources().getDisplayMetrics().ydpi));
        Unit unit = Unit.a;
        jSONObject.put("display", jSONObject2);
        jSONObject.put("rootView", (JSONObject) fctVar);
        return jSONObject;
    }

    public static final View o(ViewGroup viewGroup) {
        View viewO;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (StringsKt.L(childAt.getClass().getName(), "Toolbar", true)) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewO = o((ViewGroup) childAt)) != null) {
                return viewO;
            }
        }
        return null;
    }

    public static final String p(int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = i & SyslogConstants.LOG_ALERT;
        if (i2 == 16) {
            arrayList.add("center_vertical");
        } else if (i2 == 48) {
            arrayList.add("top");
        } else if (i2 == 80) {
            arrayList.add("bottom");
        }
        int i3 = i & 7;
        if (i3 == 1) {
            arrayList.add("center_horizontal");
        } else if (i3 == 3) {
            arrayList.add("left");
        } else if (i3 == 5) {
            arrayList.add("right");
        }
        if (i2 == 112) {
            arrayList.add("fill_vertical");
        }
        if (i3 == 7) {
            arrayList.add("fill_horizontal");
        }
        if ((i & 17) == 17) {
            arrayList.add("center");
        }
        if ((i & 119) == 119) {
            arrayList.add("fill");
        }
        return arrayList.isEmpty() ? "none" : CollectionsKt.b0(arrayList, "|", null, null, null, 62);
    }

    public static final String q(int i) {
        switch (i) {
            case 0:
                return "inherit";
            case 1:
                return "gravity";
            case 2:
                return "text_start";
            case 3:
                return "text_end";
            case 4:
                return "center";
            case 5:
                return "view_start";
            case 6:
                return "view_end";
            default:
                return "unknown";
        }
    }

    public static final Pair r(Drawable drawable) {
        Field declaredField;
        int iIntValue;
        try {
            Class<?> superclass = drawable.getClass();
            while (true) {
                if (superclass == null) {
                    declaredField = null;
                    break;
                }
                try {
                    declaredField = superclass.getDeclaredField("mBorderWidth");
                    break;
                } catch (NoSuchFieldException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredField == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj = declaredField.get(drawable);
            if (obj == null) {
                return null;
            }
            Class<?> cls = obj.getClass();
            Class cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod("get", cls2).invoke(obj, 8);
            Float f = objInvoke instanceof Float ? (Float) objInvoke : null;
            if (f == null) {
                return null;
            }
            float fFloatValue = f.floatValue();
            if (Float.isNaN(fFloatValue)) {
                fFloatValue = 0.0f;
            }
            if (fFloatValue <= 0.0f) {
                return null;
            }
            try {
                Object objInvoke2 = drawable.getClass().getMethod("getBorderColor", cls2).invoke(drawable, 8);
                Integer num = objInvoke2 instanceof Integer ? (Integer) objInvoke2 : null;
                iIntValue = num != null ? num.intValue() : 0;
            } catch (Exception unused2) {
            }
            if (Color.alpha(iIntValue) == 0) {
                return null;
            }
            return new Pair(Integer.valueOf((int) fFloatValue), Integer.valueOf(iIntValue));
        } catch (Exception unused3) {
            return null;
        }
    }

    public static final boolean s(View view) {
        ViewParent parent = view.getParent();
        for (int i = 0; parent != null && i < 4; i++) {
            if (StringsKt.L(parent.getClass().getName(), "TextInputLayout", false)) {
                try {
                    Object objInvoke = parent.getClass().getMethod("getHint", null).invoke(parent, null);
                    CharSequence charSequence = objInvoke instanceof CharSequence ? (CharSequence) objInvoke : null;
                    if (charSequence == null || charSequence.length() <= 0) {
                        break;
                    }
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }
            parent = parent.getParent();
        }
        return false;
    }

    public static final Float t(Drawable drawable) {
        Field declaredField;
        try {
            Object objInvoke = drawable.getClass().getMethod("getFullBorderRadius", null).invoke(drawable, null);
            Float f = objInvoke instanceof Float ? (Float) objInvoke : null;
            if (f != null && !Float.isNaN(f.floatValue()) && f.floatValue() > 0.0f) {
                return f;
            }
        } catch (Exception unused) {
        }
        try {
            Class<?> superclass = drawable.getClass();
            while (true) {
                if (superclass == null) {
                    declaredField = null;
                    break;
                }
                try {
                    declaredField = superclass.getDeclaredField("mBorderRadius");
                    break;
                } catch (NoSuchFieldException unused2) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Object obj = declaredField != null ? declaredField.get(drawable) : null;
            Float f2 = obj instanceof Float ? (Float) obj : null;
            if (f2 == null || Float.isNaN(f2.floatValue()) || f2.floatValue() <= 0.0f) {
                return null;
            }
            return f2;
        } catch (Exception unused3) {
        }
    }

    public static final Integer u(Drawable drawable) {
        try {
            Class<?> cls = Class.forName("com.facebook.react.uimanager.style.LogicalEdge");
            Object objInvoke = drawable.getClass().getMethod("getBorderColor", cls).invoke(drawable, cls.getMethod(CoreConstants.VALUE_OF, String.class).invoke(null, "ALL"));
            if (objInvoke instanceof Integer) {
                return (Integer) objInvoke;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final Float v(Drawable drawable) {
        try {
            Object objInvoke = drawable.getClass().getMethod("getBorderWidth", null).invoke(drawable, null);
            if (objInvoke != null) {
                Object objInvoke2 = objInvoke.getClass().getMethod("get", Integer.TYPE).invoke(objInvoke, 8);
                Float f = objInvoke2 instanceof Float ? (Float) objInvoke2 : null;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    if (!Float.isNaN(fFloatValue) && fFloatValue > 0.0f) {
                        return f;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
