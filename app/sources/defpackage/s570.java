package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s570 extends bl40 {
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final SparseArray r;
    public final SparseBooleanArray s;

    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    public s570(Context context) {
        Point point;
        Point point2;
        int i = vi50.a;
        CaptioningManager captioningManager = (CaptioningManager) context.getSystemService("captioning");
        if (captioningManager != null && captioningManager.isEnabled()) {
            this.h = (short) 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.g = o160.v(locale.toLanguageTag());
            }
        }
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && vi50.e(context)) {
            String strI = vi50.a < 28 ? vi50.i("sys.display-size") : vi50.i("vendor.display-size");
            if (!TextUtils.isEmpty(strI)) {
                try {
                    String[] strArrSplit = strI.trim().split("x", -1);
                    if (strArrSplit.length == 2) {
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        if (i2 > 0 && i3 > 0) {
                            point2 = new Point(i2, i3);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                uwm.Q("Util", "Invalid display size: ".concat(String.valueOf(strI)));
            }
            if ("Sony".equals(vi50.c) && vi50.d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                point = new Point(3840, 2160);
            } else {
                point = new Point();
                Display.Mode mode = display.getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            }
            point2 = point;
        } else {
            point = new Point();
            Display.Mode mode2 = display.getMode();
            point.x = mode2.getPhysicalWidth();
            point.y = mode2.getPhysicalHeight();
            point2 = point;
        }
        int i4 = point2.x;
        int i5 = point2.y;
        this.a = i4;
        this.b = i5;
        this.r = new SparseArray();
        this.s = new SparseBooleanArray();
        this.k = true;
        this.l = true;
        this.m = true;
        this.n = true;
        this.o = true;
        this.p = true;
        this.q = true;
    }

    public s570() {
        this.r = new SparseArray();
        this.s = new SparseBooleanArray();
        this.k = true;
        this.l = true;
        this.m = true;
        this.n = true;
        this.o = true;
        this.p = true;
        this.q = true;
    }

    public /* synthetic */ s570(t570 t570Var) {
        super(t570Var);
        this.k = t570Var.k;
        this.l = t570Var.l;
        this.m = t570Var.m;
        this.n = t570Var.n;
        this.o = t570Var.o;
        this.p = t570Var.p;
        this.q = t570Var.q;
        SparseArray sparseArray = t570Var.r;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.r = sparseArray2;
        this.s = t570Var.s.clone();
    }
}
