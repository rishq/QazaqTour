package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pk40 extends f000 {
    public String f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public final Object n;
    public final pt40 o;
    public final Activity p;
    public cu40 q;
    public ImageView r;
    public LinearLayout s;
    public final vp40 t;
    public PopupWindow u;
    public RelativeLayout v;
    public ViewGroup w;

    static {
        o52 o52Var = new o52(7);
        Collections.addAll(o52Var, "top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
        Collections.unmodifiableSet(o52Var);
    }

    public pk40(pt40 pt40Var, vp40 vp40Var) {
        super((Object) pt40Var, (Object) "resize", (byte) 12);
        this.f = "top-right";
        this.g = true;
        this.h = 0;
        this.i = 0;
        this.j = -1;
        this.k = 0;
        this.l = 0;
        this.m = -1;
        this.n = new Object();
        this.o = pt40Var;
        this.p = pt40Var.e();
        this.t = vp40Var;
    }

    public final void Y(boolean z) {
        synchronized (this.n) {
            try {
                if (this.u != null) {
                    if (!((Boolean) qb40.d.c.a(xa40.va)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        a0(z);
                    } else {
                        qp40.f.a(new m62(this, z, (byte) 3));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x0291 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x0021, B:14:0x0026, B:16:0x0028, B:18:0x0036, B:19:0x003b, B:21:0x003d, B:23:0x0047, B:24:0x004c, B:26:0x004e, B:28:0x005c, B:29:0x006e, B:31:0x007c, B:32:0x008e, B:34:0x009c, B:35:0x00ae, B:37:0x00bc, B:38:0x00ce, B:40:0x00dc, B:41:0x00ea, B:43:0x00f8, B:44:0x00fa, B:46:0x00fe, B:48:0x0102, B:50:0x010a, B:53:0x0112, B:57:0x0148, B:63:0x0154, B:123:0x0291, B:124:0x0296, B:126:0x0298, B:128:0x02b2, B:130:0x02b6, B:132:0x02c1, B:134:0x02f4, B:140:0x0363, B:163:0x03ba, B:164:0x03d4, B:165:0x03ed, B:167:0x03f5, B:168:0x0405, B:169:0x042a, B:172:0x042d, B:174:0x044b, B:175:0x045e, B:144:0x0372, B:148:0x0381, B:152:0x0390, B:156:0x039f, B:161:0x03b0, B:162:0x03b4, B:133:0x02f1, B:177:0x0460, B:178:0x0465, B:65:0x015c, B:67:0x0160, B:72:0x0173, B:92:0x01f0, B:99:0x021f, B:101:0x0222, B:103:0x0226, B:106:0x022d, B:78:0x018f, B:82:0x01b0, B:87:0x01cd, B:91:0x01e8, B:96:0x01fb, B:97:0x0211, B:107:0x0234, B:113:0x026c, B:119:0x027c, B:116:0x0272, B:118:0x027a, B:110:0x0264, B:112:0x026a, B:120:0x0281, B:121:0x0288, B:180:0x0467, B:181:0x046c, B:183:0x046e, B:184:0x0473), top: B:188:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0298 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x0021, B:14:0x0026, B:16:0x0028, B:18:0x0036, B:19:0x003b, B:21:0x003d, B:23:0x0047, B:24:0x004c, B:26:0x004e, B:28:0x005c, B:29:0x006e, B:31:0x007c, B:32:0x008e, B:34:0x009c, B:35:0x00ae, B:37:0x00bc, B:38:0x00ce, B:40:0x00dc, B:41:0x00ea, B:43:0x00f8, B:44:0x00fa, B:46:0x00fe, B:48:0x0102, B:50:0x010a, B:53:0x0112, B:57:0x0148, B:63:0x0154, B:123:0x0291, B:124:0x0296, B:126:0x0298, B:128:0x02b2, B:130:0x02b6, B:132:0x02c1, B:134:0x02f4, B:140:0x0363, B:163:0x03ba, B:164:0x03d4, B:165:0x03ed, B:167:0x03f5, B:168:0x0405, B:169:0x042a, B:172:0x042d, B:174:0x044b, B:175:0x045e, B:144:0x0372, B:148:0x0381, B:152:0x0390, B:156:0x039f, B:161:0x03b0, B:162:0x03b4, B:133:0x02f1, B:177:0x0460, B:178:0x0465, B:65:0x015c, B:67:0x0160, B:72:0x0173, B:92:0x01f0, B:99:0x021f, B:101:0x0222, B:103:0x0226, B:106:0x022d, B:78:0x018f, B:82:0x01b0, B:87:0x01cd, B:91:0x01e8, B:96:0x01fb, B:97:0x0211, B:107:0x0234, B:113:0x026c, B:119:0x027c, B:116:0x0272, B:118:0x027a, B:110:0x0264, B:112:0x026a, B:120:0x0281, B:121:0x0288, B:180:0x0467, B:181:0x046c, B:183:0x046e, B:184:0x0473), top: B:188:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03b4 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x0021, B:14:0x0026, B:16:0x0028, B:18:0x0036, B:19:0x003b, B:21:0x003d, B:23:0x0047, B:24:0x004c, B:26:0x004e, B:28:0x005c, B:29:0x006e, B:31:0x007c, B:32:0x008e, B:34:0x009c, B:35:0x00ae, B:37:0x00bc, B:38:0x00ce, B:40:0x00dc, B:41:0x00ea, B:43:0x00f8, B:44:0x00fa, B:46:0x00fe, B:48:0x0102, B:50:0x010a, B:53:0x0112, B:57:0x0148, B:63:0x0154, B:123:0x0291, B:124:0x0296, B:126:0x0298, B:128:0x02b2, B:130:0x02b6, B:132:0x02c1, B:134:0x02f4, B:140:0x0363, B:163:0x03ba, B:164:0x03d4, B:165:0x03ed, B:167:0x03f5, B:168:0x0405, B:169:0x042a, B:172:0x042d, B:174:0x044b, B:175:0x045e, B:144:0x0372, B:148:0x0381, B:152:0x0390, B:156:0x039f, B:161:0x03b0, B:162:0x03b4, B:133:0x02f1, B:177:0x0460, B:178:0x0465, B:65:0x015c, B:67:0x0160, B:72:0x0173, B:92:0x01f0, B:99:0x021f, B:101:0x0222, B:103:0x0226, B:106:0x022d, B:78:0x018f, B:82:0x01b0, B:87:0x01cd, B:91:0x01e8, B:96:0x01fb, B:97:0x0211, B:107:0x0234, B:113:0x026c, B:119:0x027c, B:116:0x0272, B:118:0x027a, B:110:0x0264, B:112:0x026a, B:120:0x0281, B:121:0x0288, B:180:0x0467, B:181:0x046c, B:183:0x046e, B:184:0x0473), top: B:188:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0211 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x0021, B:14:0x0026, B:16:0x0028, B:18:0x0036, B:19:0x003b, B:21:0x003d, B:23:0x0047, B:24:0x004c, B:26:0x004e, B:28:0x005c, B:29:0x006e, B:31:0x007c, B:32:0x008e, B:34:0x009c, B:35:0x00ae, B:37:0x00bc, B:38:0x00ce, B:40:0x00dc, B:41:0x00ea, B:43:0x00f8, B:44:0x00fa, B:46:0x00fe, B:48:0x0102, B:50:0x010a, B:53:0x0112, B:57:0x0148, B:63:0x0154, B:123:0x0291, B:124:0x0296, B:126:0x0298, B:128:0x02b2, B:130:0x02b6, B:132:0x02c1, B:134:0x02f4, B:140:0x0363, B:163:0x03ba, B:164:0x03d4, B:165:0x03ed, B:167:0x03f5, B:168:0x0405, B:169:0x042a, B:172:0x042d, B:174:0x044b, B:175:0x045e, B:144:0x0372, B:148:0x0381, B:152:0x0390, B:156:0x039f, B:161:0x03b0, B:162:0x03b4, B:133:0x02f1, B:177:0x0460, B:178:0x0465, B:65:0x015c, B:67:0x0160, B:72:0x0173, B:92:0x01f0, B:99:0x021f, B:101:0x0222, B:103:0x0226, B:106:0x022d, B:78:0x018f, B:82:0x01b0, B:87:0x01cd, B:91:0x01e8, B:96:0x01fb, B:97:0x0211, B:107:0x0234, B:113:0x026c, B:119:0x027c, B:116:0x0272, B:118:0x027a, B:110:0x0264, B:112:0x026a, B:120:0x0281, B:121:0x0288, B:180:0x0467, B:181:0x046c, B:183:0x046e, B:184:0x0473), top: B:188:0x0009, inners: #1 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void Z(Map map) {
        int[] iArr;
        ViewParent parent;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        synchronized (this.n) {
            try {
                if (this.p == null) {
                    O("Not an activity context. Cannot resize.");
                    return;
                }
                if (this.o.b.Y() == null) {
                    O("Webview is not yet available, size is not set.");
                    return;
                }
                if (this.o.b.Y().b()) {
                    O("Is interstitial. Cannot resize an interstitial.");
                    return;
                }
                if (this.o.b.J()) {
                    O("Cannot resize an expanded banner.");
                    return;
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("width"))) {
                    m170 m170Var = g470.A.c;
                    this.m = m170.k((String) map.get("width"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("height"))) {
                    m170 m170Var2 = g470.A.c;
                    this.j = m170.k((String) map.get("height"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetX"))) {
                    m170 m170Var3 = g470.A.c;
                    this.k = m170.k((String) map.get("offsetX"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("offsetY"))) {
                    m170 m170Var4 = g470.A.c;
                    this.l = m170.k((String) map.get("offsetY"));
                }
                if (!TextUtils.isEmpty((CharSequence) map.get("allowOffscreen"))) {
                    this.g = Boolean.parseBoolean((String) map.get("allowOffscreen"));
                }
                String str = (String) map.get("customClosePosition");
                if (!TextUtils.isEmpty(str)) {
                    this.f = str;
                }
                if (this.m < 0 || this.j < 0) {
                    O("Invalid width and height options. Cannot resize.");
                    return;
                }
                Window window = this.p.getWindow();
                if (window != null && window.getDecorView() != null) {
                    m170 m170Var5 = g470.A.c;
                    Activity activity = this.p;
                    int[] iArrM = m170.m(activity);
                    ua40 ua40Var = ua40.f;
                    int[] iArr2 = {ua40Var.a.f(iArrM[0], activity), ua40Var.a.f(iArrM[1], activity)};
                    int[] iArrN = m170.n(this.p);
                    int i8 = iArr2[0];
                    int i9 = iArr2[1];
                    int i10 = this.m;
                    if (i10 < 50 || i10 > i8) {
                        zvz.W("Width is too small or too large.");
                    } else {
                        int i11 = this.j;
                        if (i11 < 50 || i11 > i9) {
                            zvz.W("Height is too small or too large.");
                        } else {
                            if (i11 != i9 || i10 != i8) {
                                if (this.g) {
                                    String str2 = this.f;
                                    switch (str2) {
                                        case "center":
                                            i = this.h;
                                            i5 = this.k;
                                            i3 = ((i + i5) + (i10 >> 1)) - 25;
                                            i4 = this.i;
                                            i6 = this.l;
                                            i7 = ((i4 + i6) + (i11 >> 1)) - 25;
                                            i2 = i5;
                                            break;
                                        case "top-left":
                                            i = this.h;
                                            i2 = this.k;
                                            i3 = i + i2;
                                            i4 = this.i;
                                        case "bottom-left":
                                            i = this.h;
                                            int i12 = this.k;
                                            i3 = i + i12;
                                            int i13 = this.i;
                                            i6 = this.l;
                                            i7 = ((i13 + i6) + i11) - 50;
                                            i2 = i12;
                                            i4 = i13;
                                            break;
                                        case "bottom-right":
                                            i = this.h;
                                            i5 = this.k;
                                            i3 = ((i + i5) + i10) - 50;
                                            i4 = this.i;
                                            i6 = this.l;
                                            i7 = ((i4 + i6) + i11) - 50;
                                            i2 = i5;
                                            break;
                                        case "bottom-center":
                                            i = this.h;
                                            int i14 = this.k;
                                            int i15 = ((i + i14) + (i10 >> 1)) - 25;
                                            int i16 = this.i;
                                            int i17 = this.l;
                                            i7 = ((i16 + i17) + i11) - 50;
                                            i2 = i14;
                                            i3 = i15;
                                            i4 = i16;
                                            i6 = i17;
                                            break;
                                        case "top-center":
                                            i = this.h;
                                            i2 = this.k;
                                            i3 = ((i + i2) + (i10 >> 1)) - 25;
                                            i4 = this.i;
                                        default:
                                            if (str2.equals("center")) {
                                                i = this.h;
                                                i5 = this.k;
                                                i3 = ((i + i5) + (i10 >> 1)) - 25;
                                                i4 = this.i;
                                                i6 = this.l;
                                                i7 = ((i4 + i6) + (i11 >> 1)) - 25;
                                                i2 = i5;
                                                break;
                                            }
                                            i = this.h;
                                            i2 = this.k;
                                            i3 = ((i + i2) + i10) - 50;
                                            i4 = this.i;
                                            i6 = this.l;
                                            i7 = i4 + i6;
                                            break;
                                    }
                                    int i18 = i7;
                                    if (i3 >= 0 && i3 + 50 <= i8 && i18 >= iArrN[0] && i18 + 50 <= iArrN[1]) {
                                        iArr = new int[]{i + i2, i4 + i6};
                                    }
                                } else {
                                    Activity activity2 = this.p;
                                    int[] iArrM2 = m170.m(activity2);
                                    int[] iArr3 = {ua40Var.a.f(iArrM2[0], activity2), ua40Var.a.f(iArrM2[1], activity2)};
                                    int[] iArrN2 = m170.n(this.p);
                                    int i19 = iArr3[0];
                                    int i20 = this.h + this.k;
                                    int i21 = this.i + this.l;
                                    if (i20 < 0) {
                                        i20 = 0;
                                    } else {
                                        int i22 = this.m;
                                        if (i20 + i22 > i19) {
                                            i20 = i19 - i22;
                                        }
                                    }
                                    int i23 = iArrN2[0];
                                    if (i21 < i23) {
                                        i21 = i23;
                                    } else {
                                        int i24 = this.j;
                                        int i25 = i21 + i24;
                                        int i26 = iArrN2[1];
                                        if (i25 > i26) {
                                            i21 = i26 - i24;
                                        }
                                    }
                                    iArr = new int[]{i20, i21};
                                }
                                if (iArr == null) {
                                    O("Resize location out of screen or close button is not visible.");
                                    return;
                                }
                                sp50 sp50Var = ua40Var.a;
                                int iN = sp50.n(this.m, this.p);
                                int iN2 = sp50.n(this.j, this.p);
                                parent = this.o.getParent();
                                if (parent != null || !(parent instanceof ViewGroup)) {
                                    O("Webview is detached, probably in the middle of a resize or expand.");
                                    return;
                                }
                                ViewGroup viewGroup = (ViewGroup) parent;
                                viewGroup.removeView(this.o);
                                PopupWindow popupWindow = this.u;
                                if (popupWindow == null) {
                                    this.w = viewGroup;
                                    pt40 pt40Var = this.o;
                                    pt40Var.setDrawingCacheEnabled(true);
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(pt40Var.getDrawingCache());
                                    pt40Var.setDrawingCacheEnabled(false);
                                    ImageView imageView = new ImageView(this.p);
                                    this.r = imageView;
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                    this.q = this.o.b.Y();
                                    this.w.addView(this.r);
                                } else {
                                    popupWindow.dismiss();
                                }
                                RelativeLayout relativeLayout = new RelativeLayout(this.p);
                                this.v = relativeLayout;
                                relativeLayout.setBackgroundColor(0);
                                this.v.setLayoutParams(new ViewGroup.LayoutParams(iN, iN2));
                                PopupWindow popupWindow2 = new PopupWindow((View) this.v, iN, iN2, false);
                                this.u = popupWindow2;
                                popupWindow2.setOutsideTouchable(false);
                                this.u.setTouchable(true);
                                this.u.setClippingEnabled(!this.g);
                                this.v.addView(this.o, -1, -1);
                                this.s = new LinearLayout(this.p);
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(sp50.n(50, this.p), sp50.n(50, this.p));
                                String str3 = this.f;
                                switch (str3.hashCode()) {
                                    case -1364013995:
                                        if (!str3.equals("center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(13);
                                        }
                                        break;
                                    case -1012429441:
                                        if (!str3.equals("top-left")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(9);
                                        }
                                        break;
                                    case -655373719:
                                        if (!str3.equals("bottom-left")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(9);
                                        }
                                        break;
                                    case 1163912186:
                                        if (!str3.equals("bottom-right")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(11);
                                        }
                                        break;
                                    case 1288627767:
                                        if (!str3.equals("bottom-center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(12);
                                            layoutParams.addRule(14);
                                        }
                                        break;
                                    case 1755462605:
                                        if (!str3.equals("top-center")) {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(11);
                                        } else {
                                            layoutParams.addRule(10);
                                            layoutParams.addRule(14);
                                        }
                                        break;
                                    default:
                                        layoutParams.addRule(10);
                                        layoutParams.addRule(11);
                                        break;
                                }
                                this.s.setOnClickListener(new zb(this, (byte) 15));
                                this.s.setContentDescription("Close button");
                                this.v.addView(this.s, layoutParams);
                                try {
                                    this.u.showAtLocation(window.getDecorView(), 0, sp50.n(iArr[0], this.p), sp50.n(iArr[1], this.p));
                                    int i27 = iArr[0];
                                    int i28 = iArr[1];
                                    vp40 vp40Var = this.t;
                                    if (vp40Var != null) {
                                        ((h950) vp40Var.c).c.R1(new dbu((byte) 20));
                                    }
                                    this.o.u0(new cu40(1, iN, iN2));
                                    T(iArr[0], iArr[1] - m170.n(this.p)[0], this.m, this.j);
                                    V("resized");
                                    return;
                                } catch (RuntimeException e) {
                                    O("Cannot show popup window: " + e.getMessage());
                                    this.v.removeView(this.o);
                                    ViewGroup viewGroup2 = this.w;
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(this.r);
                                        this.w.addView(this.o);
                                        this.o.u0(this.q);
                                    }
                                    return;
                                }
                            }
                            zvz.W("Cannot resize to a full-screen ad.");
                        }
                    }
                    iArr = null;
                    if (iArr == null) {
                        O("Resize location out of screen or close button is not visible.");
                        return;
                    }
                    sp50 sp50Var2 = ua40Var.a;
                    int iN3 = sp50.n(this.m, this.p);
                    int iN4 = sp50.n(this.j, this.p);
                    parent = this.o.getParent();
                    if (parent != null) {
                    }
                    O("Webview is detached, probably in the middle of a resize or expand.");
                    return;
                }
                O("Activity context is not ready, cannot get window or decor view.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a0(boolean z) {
        qa40 qa40Var = xa40.wa;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        boolean zBooleanValue = ((Boolean) wa40Var.a(qa40Var)).booleanValue();
        pt40 pt40Var = this.o;
        if (zBooleanValue) {
            this.v.removeView(pt40Var);
            this.u.dismiss();
        } else {
            this.u.dismiss();
            this.v.removeView(pt40Var);
        }
        if (((Boolean) wa40Var2.a(xa40.xa)).booleanValue()) {
            ViewParent parent = pt40Var.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(pt40Var);
            }
        }
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            viewGroup.removeView(this.r);
            boolean zBooleanValue2 = ((Boolean) wa40Var2.a(xa40.ya)).booleanValue();
            ViewGroup viewGroup2 = this.w;
            if (zBooleanValue2) {
                try {
                    viewGroup2.addView(pt40Var);
                    pt40Var.u0(this.q);
                } catch (IllegalStateException e) {
                    zvz.U("Unable to add webview back to view hierarchy.", e);
                }
            } else {
                viewGroup2.addView(pt40Var);
                pt40Var.u0(this.q);
            }
        }
        if (z) {
            V("default");
            vp40 vp40Var = this.t;
            if (vp40Var != null) {
                ((h950) vp40Var.c).c.R1(new u4u((byte) 20));
            }
        }
        this.u = null;
        this.v = null;
        this.w = null;
        this.s = null;
    }
}
