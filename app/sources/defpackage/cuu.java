package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.maps.plugin.DistanceUnits;
import com.mapbox.maps.plugin.scalebar.generated.ScaleBarSettings;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cuu extends View {
    public List b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public String f;
    public float g;
    public float h;
    public boolean i;
    public final v3j j;
    public final DecimalFormat k;
    public boolean l;
    public Canvas m;
    public ScaleBarSettings n;
    public sdv o;
    public float p;

    public cuu(Context context) {
        super(context);
        this.b = auu.a;
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.d = paint2;
        Paint paint3 = new Paint();
        this.e = paint3;
        this.f = " m";
        this.h = 1.0f;
        this.k = new DecimalFormat("0.#");
        DistanceUnits distanceUnits = DistanceUnits.d;
        Unit unit = Unit.a;
        this.n = new ScaleBarSettings(true, 8388659, 4.0f, 4.0f, 4.0f, 4.0f, -16777216, -16777216, -1, 2.0f, 2.0f, 8.0f, 2.0f, 8.0f, true, 15L, true, 0.5f, false, distanceUnits);
        paint.setAntiAlias(true);
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(align);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(-1);
        paint2.setAntiAlias(true);
        v3j v3jVar = new v3j(Looper.getMainLooper());
        v3jVar.b = new WeakReference(this);
        if (getUseContinuousRendering()) {
            v3jVar.sendEmptyMessage(1);
        }
        this.j = v3jVar;
    }

    public final sdv a(float f, float f2, List list, Paint paint, float f3, String str, int i) {
        Object objPrevious;
        float f4;
        int i2;
        sdv sdvVar;
        ArrayList arrayList;
        String str2;
        float f5;
        str = str;
        list.getClass();
        paint.getClass();
        str.getClass();
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((Number) ((Pair) objPrevious).first).intValue() > f);
        Pair pair = (Pair) objPrevious;
        int i3 = 0;
        if (pair == null) {
            pair = (Pair) list.get(0);
        }
        float fIntValue = ((Number) pair.first).intValue();
        Object obj = pair.second;
        obj.getClass();
        int iIntValue = ((Number) obj).intValue();
        float f6 = fIntValue / iIntValue;
        while (iIntValue * f6 > f && iIntValue > 0) {
            iIntValue--;
            fIntValue = iIntValue * f6;
        }
        float f7 = 10.0f;
        if (iIntValue == 0) {
            f6 = ((int) (f * 10.0f)) / 10.0f;
            fIntValue = f6;
            iIntValue = 1;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        float f8 = 0.0f;
        float f9 = 0.0f;
        int i4 = 1;
        while (i4 != 0) {
            f6 = fIntValue / iIntValue;
            f9 = ((int) ((f6 / f2) * f7)) / f7;
            arrayList2.clear();
            arrayList3.clear();
            if (iIntValue >= 0) {
                int i5 = i3;
                while (true) {
                    float f10 = i5;
                    float f11 = f6 * f10;
                    if (f11 == f8) {
                        str2 = "0";
                        f7 = f7;
                        arrayList2 = arrayList2;
                        f8 = f8;
                        sdvVar = null;
                    } else {
                        boolean zEquals = " m".equals(str);
                        sdvVar = null;
                        f7 = f7;
                        f8 = f8;
                        DecimalFormat decimalFormat = this.k;
                        if (zEquals) {
                            if (f11 < 1000.0f) {
                                str2 = decimalFormat.format(Float.valueOf(f11)) + " m";
                            } else {
                                str2 = decimalFormat.format(Float.valueOf((f11 * 1.0f) / 1000.0f)) + " km";
                            }
                            arrayList2 = arrayList2;
                        } else {
                            if (" ft".equals(str)) {
                                arrayList = arrayList2;
                                if (f11 < 1056.0d) {
                                    str2 = decimalFormat.format(Float.valueOf(f11)) + " ft";
                                } else {
                                    str2 = decimalFormat.format(Float.valueOf((f11 * 1.0f) / 5280.0f)) + " mi";
                                }
                            } else {
                                arrayList = arrayList2;
                                if (" fth".equals(str)) {
                                    if (f11 < 1215.2240234375001d) {
                                        str2 = decimalFormat.format(Float.valueOf(f11 / 6.0f)) + " fth";
                                    } else {
                                        str2 = decimalFormat.format(Float.valueOf((f11 * 1.0f) / 6076.12f)) + " nmi";
                                    }
                                } else if (f11 < 1000.0f) {
                                    str2 = decimalFormat.format(Float.valueOf(f11)) + " m";
                                } else {
                                    str2 = decimalFormat.format(Float.valueOf((f11 * 1.0f) / 1000.0f)) + " km";
                                }
                            }
                            arrayList2 = arrayList;
                        }
                    }
                    arrayList2.add(i5, str2);
                    String str3 = (String) arrayList2.get(i5);
                    float f12 = f10 * f9;
                    Paint.Align align = i5 == 0 ? Paint.Align.LEFT : Paint.Align.CENTER;
                    float fMeasureText = paint.measureText(str3);
                    float f13 = f3 / 2.0f;
                    float f14 = f12 + f13;
                    int[] iArr = buu.a;
                    int i6 = iArr[align.ordinal()];
                    f4 = fIntValue;
                    if (i6 == 1) {
                        f5 = fMeasureText;
                    } else if (i6 == 2) {
                        f5 = fMeasureText / 2.0f;
                    } else {
                        if (i6 != 3) {
                            k530.a();
                            return sdvVar;
                        }
                        f5 = f8;
                    }
                    float f15 = f14 + f5;
                    float f16 = i;
                    if (f15 > f16) {
                        f12 -= f15 - f16;
                    }
                    float f17 = f12 - f13;
                    int i7 = iArr[align.ordinal()];
                    if (i7 == 1) {
                        fMeasureText = f8;
                    } else if (i7 == 2) {
                        fMeasureText /= 2.0f;
                    } else if (i7 != 3) {
                        k530.a();
                        return sdvVar;
                    }
                    float f18 = f17 - fMeasureText;
                    if (f18 < f8) {
                        f18 += f13;
                        f12 += f13;
                        f15 += f13;
                    }
                    arrayList3.add(i5, new tz00(Float.valueOf(((int) (f18 * f7)) / f7), Float.valueOf(((int) (f15 * f7)) / f7), Float.valueOf(((int) (f12 * f7)) / f7)));
                    if (i5 == iIntValue) {
                        break;
                    }
                    i5++;
                    f8 = f8;
                    f7 = f7;
                    str = str;
                    arrayList2 = arrayList2;
                    fIntValue = f4;
                }
            } else {
                f4 = fIntValue;
                f7 = f7;
                arrayList2 = arrayList2;
                f8 = f8;
            }
            int size = arrayList3.size() - 1;
            int i8 = 0;
            while (true) {
                if (i8 < size) {
                    float fFloatValue = ((Number) ((tz00) arrayList3.get(i8)).c).floatValue();
                    i8++;
                    if (fFloatValue >= ((Number) ((tz00) arrayList3.get(i8)).b).floatValue()) {
                        if (iIntValue != 1) {
                            iIntValue--;
                            i4 = 1;
                            i3 = 0;
                            break;
                        }
                        i2 = 0;
                        arrayList2.set(0, "");
                    }
                } else {
                    i2 = 0;
                }
                i3 = i2;
                i4 = i3;
                break;
            }
            fIntValue = f4;
        }
        List listM0 = CollectionsKt.M0(arrayList2);
        List listM1 = CollectionsKt.M0(arrayList3);
        listM0.getClass();
        listM1.getClass();
        sdv sdvVar2 = new sdv();
        sdvVar2.a = f6;
        sdvVar2.b = f9;
        sdvVar2.c = iIntValue;
        sdvVar2.d = listM0;
        sdvVar2.e = listM1;
        return sdvVar2;
    }

    public final Paint getBarPaint$plugin_scalebar_release() {
        return this.d;
    }

    public float getDistancePerPixel() {
        return this.p;
    }

    public boolean getEnable() {
        return this.l;
    }

    public float getMapViewWidth() {
        return this.g;
    }

    public float getPixelRatio() {
        return this.h;
    }

    public final List<Pair<Integer, Integer>> getScaleTable$plugin_scalebar_release() {
        return this.b;
    }

    public ScaleBarSettings getSettings() {
        return this.n;
    }

    public final Paint getStrokePaint$plugin_scalebar_release() {
        return this.e;
    }

    public final Paint getTextPaint$plugin_scalebar_release() {
        return this.c;
    }

    public final String getUnit$plugin_scalebar_release() {
        return this.f;
    }

    public boolean getUseContinuousRendering() {
        return this.i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        canvas.getClass();
        if (getUseContinuousRendering()) {
            if (!this.l) {
                canvas.drawARGB(0, 0, 0, 0);
                return;
            } else if (this.m != null) {
                return;
            }
        }
        if (getDistancePerPixel() <= 0.0f || getMapViewWidth() <= 0.0f || getWidth() <= 0) {
            return;
        }
        ScaleBarSettings settings = getSettings();
        float distancePerPixel = getDistancePerPixel() * getMapViewWidth();
        float f3 = settings.s;
        int i = settings.i;
        float f4 = settings.k;
        int i2 = settings.j;
        float f5 = settings.l;
        float f6 = settings.m;
        float f7 = settings.o;
        float f8 = f3 * distancePerPixel;
        if (f8 <= 0.1f) {
            canvas.drawARGB(0, 0, 0, 0);
            return;
        }
        float distancePerPixel2 = getDistancePerPixel();
        List list = this.b;
        Paint paint = this.e;
        float strokeWidth = paint.getStrokeWidth();
        String str = this.f;
        int width = getWidth();
        Paint paint2 = this.c;
        sdv sdvVarA = a(f8, distancePerPixel2, list, paint2, strokeWidth, str, width);
        float f9 = sdvVarA.b;
        int i3 = sdvVarA.c;
        this.o = sdvVarA;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        Paint paint3 = this.d;
        paint3.setStyle(style);
        paint3.setColor(i2);
        float f10 = f9 * i3;
        float f11 = f6 + f7;
        float f12 = f4 * 2.0f;
        float f13 = f5 + f11;
        canvas.drawRect(0.0f, f11 - f12, f12 + f10, f12 + f13, paint3);
        paint3.setColor(i);
        float f14 = settings.k;
        canvas.drawRect(f14, f11 - f14, f10 + f14, f13 + f14, paint3);
        paint3.setStyle(Paint.Style.FILL);
        if (i3 >= 0) {
            int i4 = 0;
            while (true) {
                paint3.setColor(i4 % 2 == 0 ? i : i2);
                String str2 = (String) sdvVarA.d.get(i4);
                if (i4 == 0) {
                    Paint.Align align = Paint.Align.LEFT;
                    paint2.setTextAlign(align);
                    paint.setTextAlign(align);
                } else {
                    Paint.Align align2 = Paint.Align.CENTER;
                    paint2.setTextAlign(align2);
                    paint.setTextAlign(align2);
                }
                float fFloatValue = ((Number) ((tz00) sdvVarA.e.get(i4)).d).floatValue();
                if (getSettings().r) {
                    canvas.drawText(str2, fFloatValue, f7, paint);
                }
                canvas.drawText(str2, fFloatValue, f7, paint2);
                if (i4 != i3) {
                    f = f13;
                    f2 = f11;
                    canvas.drawRect((i4 * f9) + f12, f2, f9 * (i4 + 1), f, paint3);
                } else {
                    f = f13;
                    f2 = f11;
                }
                if (i4 == i3) {
                    break;
                }
                i4++;
                f11 = f2;
                f13 = f;
            }
        }
        if (getUseContinuousRendering()) {
            this.m = canvas;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float pixelRatio = (getPixelRatio() * 10.0f) + (getMapViewWidth() * getSettings().s);
        ScaleBarSettings settings = getSettings();
        Pair pair = new Pair(Float.valueOf(pixelRatio), Float.valueOf((settings.k * 2.0f) + settings.m + settings.o + settings.l));
        setMeasuredDimension((int) ((Number) pair.first).floatValue(), (int) ((Number) pair.second).floatValue());
    }

    public void setDistancePerPixel(float f) {
        DistanceUnits distanceUnits = getSettings().u;
        if (!Intrinsics.f(distanceUnits, DistanceUnits.d)) {
            if (Intrinsics.f(distanceUnits, DistanceUnits.e) ? true : Intrinsics.f(distanceUnits, DistanceUnits.f)) {
                f *= 3.2808f;
            }
        }
        if (this.p == f) {
            return;
        }
        this.p = f;
        if (getUseContinuousRendering()) {
            this.m = null;
            return;
        }
        if (a(getDistancePerPixel() * getMapViewWidth() * getSettings().s, this.p, this.b, this.c, this.e.getStrokeWidth(), this.f, getWidth()).equals(this.o)) {
            return;
        }
        v3j v3jVar = this.j;
        if (v3jVar.hasMessages(0)) {
            return;
        }
        v3jVar.sendEmptyMessageDelayed(0, getSettings().q);
    }

    public void setEnable(boolean z) {
        this.l = z;
        if (getUseContinuousRendering()) {
            return;
        }
        setVisibility(z ? 0 : 8);
    }

    public void setMapViewWidth(float f) {
        this.g = f;
        post(new z1(this, (byte) 15));
    }

    public void setPixelRatio(float f) {
        this.h = f;
    }

    public final void setScaleTable$plugin_scalebar_release(List<? extends Pair<Integer, Integer>> list) {
        list.getClass();
        this.b = list;
    }

    public void setSettings(ScaleBarSettings scaleBarSettings) {
        List list;
        scaleBarSettings.getClass();
        int i = scaleBarSettings.h;
        Paint paint = this.c;
        paint.setColor(i);
        float f = scaleBarSettings.o;
        paint.setTextSize(f);
        Paint paint2 = this.e;
        paint2.setTextSize(f);
        DistanceUnits distanceUnits = scaleBarSettings.u;
        DistanceUnits distanceUnits2 = DistanceUnits.d;
        if (Intrinsics.f(distanceUnits, distanceUnits2)) {
            list = auu.a;
        } else if (Intrinsics.f(distanceUnits, DistanceUnits.e)) {
            list = auu.b;
        } else {
            list = Intrinsics.f(distanceUnits, DistanceUnits.f) ? auu.c : auu.a;
        }
        this.b = list;
        String str = " m";
        if (!Intrinsics.f(distanceUnits, distanceUnits2)) {
            if (Intrinsics.f(distanceUnits, DistanceUnits.e)) {
                str = " ft";
            } else if (Intrinsics.f(distanceUnits, DistanceUnits.f)) {
                str = " fth";
            }
        }
        this.f = str;
        paint2.setStrokeWidth(scaleBarSettings.r ? scaleBarSettings.n : 0.0f);
        setEnable(scaleBarSettings.b);
        setUseContinuousRendering(scaleBarSettings.t);
        if (getUseContinuousRendering()) {
            this.m = null;
        } else {
            v3j v3jVar = this.j;
            if (!v3jVar.hasMessages(0)) {
                v3jVar.sendEmptyMessageDelayed(0, scaleBarSettings.q);
            }
        }
        this.n = scaleBarSettings;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = scaleBarSettings.c;
            layoutParams2.setMargins((int) scaleBarSettings.d, (int) scaleBarSettings.e, (int) scaleBarSettings.f, (int) scaleBarSettings.g);
        }
        setMapViewWidth(getMapViewWidth());
    }

    public final void setUnit$plugin_scalebar_release(String str) {
        str.getClass();
        this.f = str;
    }

    public void setUseContinuousRendering(boolean z) {
        boolean z2 = this.l;
        v3j v3jVar = this.j;
        if (z) {
            if (!z2) {
                setVisibility(0);
            }
            v3jVar.removeMessages(0);
            v3jVar.sendEmptyMessage(1);
        } else {
            if (!z2) {
                setVisibility(8);
            }
            v3jVar.removeMessages(1);
            this.m = null;
        }
        this.i = z;
    }
}
