package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vbg extends v33 {
    public final mnh D;
    public final Rect E;
    public final Rect F;
    public final RectF G;
    public final emj H;
    public xb20 I;
    public xb20 J;
    public final cu9 K;
    public y1o L;
    public kz2 M;

    public vbg(ylj yljVar, rrh rrhVar) {
        super(yljVar, rrhVar);
        this.D = new mnh(3);
        this.E = new Rect();
        this.F = new Rect();
        this.G = new RectF();
        String str = rrhVar.g;
        elj eljVar = yljVar.b;
        this.H = eljVar == null ? null : (emj) ((HashMap) eljVar.c()).get(str);
        zt9 zt9Var = this.p.x;
        if (zt9Var != null) {
            this.K = new cu9(this, this, zt9Var);
        }
    }

    @Override // defpackage.v33, defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        super.d(s39Var, obj);
        if (obj == gmj.I) {
            if (s39Var == null) {
                this.I = null;
                return;
            } else {
                this.I = new xb20(s39Var, null);
                return;
            }
        }
        if (obj == gmj.L) {
            if (s39Var == null) {
                this.J = null;
                return;
            } else {
                this.J = new xb20(s39Var, null);
                return;
            }
        }
        cu9 cu9Var = this.K;
        if (obj == 5 && cu9Var != null) {
            cu9Var.c(s39Var);
            return;
        }
        if (obj == gmj.E && cu9Var != null) {
            cu9Var.f(s39Var);
            return;
        }
        if (obj == gmj.F && cu9Var != null) {
            cu9Var.d(s39Var);
            return;
        }
        if (obj == gmj.G && cu9Var != null) {
            cu9Var.e(s39Var);
        } else {
            if (obj != gmj.H || cu9Var == null) {
                return;
            }
            cu9Var.g(s39Var);
        }
    }

    @Override // defpackage.v33, defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        Bitmap bitmapQ;
        super.e(rectF, matrix, z);
        emj emjVar = this.H;
        if (emjVar != null) {
            int i = emjVar.b;
            int i2 = emjVar.a;
            float fC = ib20.c();
            if (this.o.o || (bitmapQ = q()) == null) {
                rectF.set(0.0f, 0.0f, i2 * fC, i * fC);
            } else {
                rectF.set(0.0f, 0.0f, bitmapQ.getWidth() * fC, bitmapQ.getHeight() * fC);
            }
            this.n.mapRect(rectF);
        }
    }

    @Override // defpackage.v33
    public final void i(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        emj emjVar;
        Bitmap bitmapQ = q();
        if (bitmapQ == null || bitmapQ.isRecycled() || (emjVar = this.H) == null) {
            return;
        }
        float fC = ib20.c();
        mnh mnhVar = this.D;
        mnhVar.setAlpha(i);
        xb20 xb20Var = this.I;
        if (xb20Var != null) {
            mnhVar.setColorFilter((ColorFilter) xb20Var.f());
        }
        cu9 cu9Var = this.K;
        if (cu9Var != null) {
            yt9Var = cu9Var.b(matrix, i);
        }
        int width = bitmapQ.getWidth();
        int height = bitmapQ.getHeight();
        Rect rect = this.E;
        rect.set(0, 0, width, height);
        boolean z = this.o.o;
        Rect rect2 = this.F;
        if (z) {
            rect2.set(0, 0, (int) (emjVar.a * fC), (int) (emjVar.b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmapQ.getWidth() * fC), (int) (bitmapQ.getHeight() * fC));
        }
        boolean z2 = yt9Var != null;
        if (z2) {
            if (this.L == null) {
                this.L = new y1o();
            }
            kz2 kz2Var = this.M;
            if (kz2Var == null) {
                kz2Var = new kz2((byte) 7);
                this.M = kz2Var;
            }
            kz2Var.l();
            kz2 kz2Var2 = this.M;
            yt9Var.getClass();
            yt9 yt9Var2 = new yt9(yt9Var);
            kz2Var2.d = yt9Var2;
            yt9Var2.c(i);
            float f = rect2.left;
            float f2 = rect2.top;
            float f3 = rect2.right;
            float f4 = rect2.bottom;
            RectF rectF = this.G;
            rectF.set(f, f2, f3, f4);
            matrix.mapRect(rectF);
            canvas = this.L.e(canvas, rectF, this.M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapQ, rect, rect2, mnhVar);
        if (z2) {
            this.L.c();
            if (this.L.c == x1o.RENDER_NODE) {
                return;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed  */
    public final Bitmap q() {
        Bitmap bitmapD;
        Bitmap bitmap;
        xb20 xb20Var = this.J;
        if (xb20Var != null && (bitmap = (Bitmap) xb20Var.f()) != null) {
            return bitmap;
        }
        String str = this.p.g;
        ylj yljVar = this.o;
        rt60 rt60Var = yljVar.i;
        if (rt60Var != null) {
            Context contextH = yljVar.h();
            Context context = (Context) rt60Var.b;
            if (contextH != null) {
                if (context instanceof Application) {
                    contextH = contextH.getApplicationContext();
                }
                if (contextH != context) {
                    yljVar.i = null;
                }
            } else if (context != null) {
                yljVar.i = null;
            }
        }
        rt60 rt60Var2 = yljVar.i;
        if (rt60Var2 == null) {
            Drawable.Callback callback = yljVar.getCallback();
            String str2 = yljVar.j;
            Map mapC = yljVar.b.c();
            rt60Var2 = new rt60();
            if (TextUtils.isEmpty(str2) || str2.charAt(str2.length() - 1) == '/') {
                rt60Var2.c = str2;
            } else {
                rt60Var2.c = str2.concat("/");
            }
            rt60Var2.d = mapC;
            if (callback instanceof View) {
                rt60Var2.b = ((View) callback).getContext().getApplicationContext();
            } else {
                rt60Var2.b = null;
            }
            yljVar.i = rt60Var2;
        }
        String str3 = (String) rt60Var2.c;
        emj emjVar = (emj) ((Map) rt60Var2.d).get(str);
        if (emjVar == null) {
            bitmapD = null;
        } else {
            int i = emjVar.b;
            int i2 = emjVar.a;
            bitmapD = emjVar.f;
            if (bitmapD == null) {
                Context context2 = (Context) rt60Var2.b;
                if (context2 == null) {
                    bitmapD = null;
                } else {
                    String str4 = emjVar.d;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = SyslogConstants.LOG_LOCAL4;
                    if (!str4.startsWith("data:") || str4.indexOf("base64,") <= 0) {
                        try {
                            if (TextUtils.isEmpty(str3)) {
                                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                            }
                            try {
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context2.getAssets().open(str3 + str4), null, options);
                                if (bitmapDecodeStream == null) {
                                    ygj.b("Decoded image `" + str + "` is null.");
                                    bitmapD = null;
                                } else {
                                    bitmapD = ib20.d(bitmapDecodeStream, i2, i);
                                    rt60Var2.z(bitmapD, str);
                                }
                            } catch (IllegalArgumentException e) {
                                ygj.c("Unable to decode image `" + str + "`.", e);
                            }
                        } catch (IOException e2) {
                            ygj.c("Unable to open asset.", e2);
                        }
                    } else {
                        try {
                            byte[] bArrDecode = Base64.decode(str4.substring(str4.indexOf(44) + 1), 0);
                            try {
                                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                if (bitmapDecodeByteArray == null) {
                                    ygj.b("Decoded image `" + str + "` is null.");
                                    bitmapD = null;
                                } else {
                                    bitmapD = ib20.d(bitmapDecodeByteArray, i2, i);
                                    rt60Var2.z(bitmapD, str);
                                }
                            } catch (IllegalArgumentException e3) {
                                ygj.c("Unable to decode image `" + str + "`.", e3);
                            }
                        } catch (IllegalArgumentException e4) {
                            ygj.c("data URL did not have correct base64 format.", e4);
                        }
                    }
                }
            }
        }
        if (bitmapD != null) {
            return bitmapD;
        }
        emj emjVar2 = this.H;
        if (emjVar2 != null) {
            return emjVar2.f;
        }
        return null;
    }
}
