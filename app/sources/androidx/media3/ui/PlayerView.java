package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.ui.PlayerView;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import defpackage.axw;
import defpackage.ciq;
import defpackage.dh20;
import defpackage.fjq;
import defpackage.gjq;
import defpackage.hjq;
import defpackage.i1f;
import defpackage.ijq;
import defpackage.iwr;
import defpackage.jiq;
import defpackage.kfz;
import defpackage.kiq;
import defpackage.l62;
import defpackage.ln1;
import defpackage.m2b;
import defpackage.n7;
import defpackage.pi20;
import defpackage.piq;
import defpackage.q7c;
import defpackage.sfg;
import defpackage.sm20;
import defpackage.sm30;
import defpackage.sta;
import defpackage.xp30;
import defpackage.zhq;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerView extends FrameLayout {
    public static final /* synthetic */ int H = 0;
    public boolean A;
    public CharSequence B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final fjq b;
    public final AspectRatioFrameLayout c;
    public final View d;
    public final View e;
    public final boolean f;
    public final ijq g;
    public final ImageView h;
    public final ImageView i;
    public final SubtitleView j;
    public final View k;
    public final TextView l;
    public final kiq m;
    public final FrameLayout n;
    public final FrameLayout o;
    public final Handler p;
    public final Class q;
    public final Method r;
    public final Object s;
    public zhq t;
    public boolean u;
    public jiq v;
    public int w;
    public int x;
    public Drawable y;
    public int z;

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        boolean z5;
        int i9;
        boolean z6;
        boolean z7;
        int i10;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        super(context, attributeSet, 0);
        fjq fjqVar = new fjq(this);
        this.b = fjqVar;
        this.p = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = false;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = null;
            this.n = null;
            this.o = null;
            this.q = null;
            this.r = null;
            this.s = null;
            ImageView imageView = new ImageView(context);
            Resources resources = getResources();
            imageView.setImageDrawable(resources.getDrawable(R.drawable.exo_edit_mode_logo, context.getTheme()));
            imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
            addView(imageView);
            return;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, iwr.d, 0, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(42);
                int color = typedArrayObtainStyledAttributes.getColor(42, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(22, R.layout.exo_player_view);
                boolean z8 = typedArrayObtainStyledAttributes.getBoolean(50, true);
                int i11 = typedArrayObtainStyledAttributes.getInt(3, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(9, 0);
                int i12 = typedArrayObtainStyledAttributes.getInt(15, 0);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(51, true);
                int i13 = typedArrayObtainStyledAttributes.getInt(45, 1);
                int i14 = typedArrayObtainStyledAttributes.getInt(28, 0);
                z5 = z9;
                i = typedArrayObtainStyledAttributes.getInt(38, Level.TRACE_INT);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(14, true);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(4, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(35, 0);
                this.A = typedArrayObtainStyledAttributes.getBoolean(16, this.A);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(13, true);
                typedArrayObtainStyledAttributes.recycle();
                i2 = resourceId;
                z2 = z11;
                i5 = i12;
                z6 = zHasValue;
                i3 = integer;
                i8 = color;
                i7 = i13;
                i6 = i14;
                i4 = resourceId2;
                z3 = z12;
                z = z10;
                i9 = i11;
                z4 = z8;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i = 5000;
            i2 = R.layout.exo_player_view;
            z = true;
            z2 = true;
            z3 = true;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 1;
            i8 = 0;
            z4 = true;
            z5 = true;
            i9 = 1;
            z6 = false;
        }
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.c = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i6);
        }
        View viewFindViewById = findViewById(R.id.exo_shutter);
        this.d = viewFindViewById;
        if (viewFindViewById != null && z6) {
            viewFindViewById.setBackgroundColor(i8);
        }
        if (aspectRatioFrameLayout == null || i7 == 0) {
            this.e = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i7 != 2) {
                if (i7 == 3) {
                    try {
                        int i15 = axw.m;
                        this.e = (View) axw.class.getConstructor(Context.class).newInstance(context);
                        z7 = true;
                    } catch (Exception e) {
                        i1f.n("spherical_gl_surface_view requires an ExoPlayer dependency", e);
                        throw r6;
                    }
                } else if (i7 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (Build.VERSION.SDK_INT >= 34) {
                        n7.y(surfaceView);
                    }
                    this.e = surfaceView;
                } else {
                    try {
                        int i16 = dh20.c;
                        this.e = (View) dh20.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e2) {
                        i1f.n("video_decoder_gl_surface_view requires an ExoPlayer dependency", e2);
                        throw r6;
                    }
                }
                this.e.setLayoutParams(layoutParams);
                this.e.setOnClickListener(fjqVar);
                this.e.setClickable(false);
                aspectRatioFrameLayout.addView(this.e, 0);
            } else {
                this.e = new TextureView(context);
            }
            z7 = false;
            this.e.setLayoutParams(layoutParams);
            this.e.setOnClickListener(fjqVar);
            this.e.setClickable(false);
            aspectRatioFrameLayout.addView(this.e, 0);
        }
        this.f = z7;
        this.g = Build.VERSION.SDK_INT == 34 ? new ijq() : null;
        this.n = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.o = (FrameLayout) findViewById(R.id.exo_overlay);
        this.h = (ImageView) findViewById(R.id.exo_image);
        this.x = i5;
        try {
            cls = ExoPlayer.class;
            Class<?>[] clsArr = new Class[1];
            i10 = 0;
            try {
                clsArr[0] = ImageOutput.class;
                method = cls.getMethod("setImageOutput", clsArr);
                objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: ejq
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method2, Object[] objArr) {
                        int i17 = PlayerView.H;
                        if (!method2.getName().equals("onImageAvailable")) {
                            return null;
                        }
                        Bitmap bitmap = (Bitmap) objArr[1];
                        PlayerView playerView = this.a;
                        playerView.p.post(new c9i(playerView, bitmap, (byte) 20));
                        return null;
                    }
                });
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                cls = null;
                objNewProxyInstance = null;
                method = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
            i10 = 0;
        }
        this.q = cls;
        this.r = method;
        this.s = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.i = imageView2;
        this.w = (!z4 || i9 == 0 || imageView2 == null) ? i10 : i9;
        if (i4 != 0) {
            this.y = getContext().getDrawable(i4);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.j = subtitleView;
        if (subtitleView != null) {
            subtitleView.a();
            subtitleView.b();
        }
        View viewFindViewById2 = findViewById(R.id.exo_buffering);
        this.k = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.z = i3;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.l = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        kiq kiqVar = (kiq) findViewById(R.id.exo_controller);
        View viewFindViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (kiqVar != null) {
            this.m = kiqVar;
        } else if (viewFindViewById3 != null) {
            kiqVar = new kiq(context, attributeSet);
            this.m = kiqVar;
            kiqVar.setId(R.id.exo_controller);
            kiqVar.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(kiqVar, iIndexOfChild);
        } else {
            this.m = null;
            kiqVar = null;
        }
        this.C = kiqVar != null ? i : i10;
        this.F = z;
        this.D = z2;
        this.E = z3;
        this.u = (!z5 || kiqVar == null) ? i10 : 1;
        if (kiqVar != null) {
            piq piqVar = kiqVar.b;
            byte b = piqVar.A;
            if (b != 3 && b != 2) {
                piqVar.f();
                piqVar.i(2);
            }
            fjq fjqVar2 = this.b;
            fjqVar2.getClass();
            kiqVar.l.add(fjqVar2);
        }
        if (z5) {
            setClickable(true);
        }
        l();
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        o();
    }

    private void setImageOutput(zhq zhqVar) {
        Class cls = this.q;
        if (cls == null || !cls.isAssignableFrom(zhqVar.getClass())) {
            return;
        }
        try {
            Method method = this.r;
            method.getClass();
            Object obj = this.s;
            obj.getClass();
            method.invoke(zhqVar, obj);
        } catch (IllegalAccessException | InvocationTargetException e) {
            i1f.q(e);
        }
    }

    public final boolean a() {
        zhq zhqVar = this.t;
        if (zhqVar == null || this.s == null) {
            return false;
        }
        m2b m2bVar = (m2b) zhqVar;
        return m2bVar.u(30) && m2bVar.m().a(4);
    }

    public final void b() {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
        }
    }

    public final boolean c() {
        zhq zhqVar = this.t;
        return zhqVar != null && ((m2b) zhqVar).u(16) && ((m2b) this.t).x() && ((m2b) this.t).p();
    }

    public final void d(Bitmap bitmap) {
        setImage(new BitmapDrawable(getResources(), bitmap));
        zhq zhqVar = this.t;
        if (zhqVar != null) {
            m2b m2bVar = (m2b) zhqVar;
            if (m2bVar.u(30) && m2bVar.m().a(2)) {
                return;
            }
        }
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(0);
            o();
        }
        View view = this.d;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ijq ijqVar;
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT == 34 && (ijqVar = this.g) != null && this.G) {
            ijqVar.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        zhq zhqVar = this.t;
        if (zhqVar != null && ((m2b) zhqVar).u(16) && ((m2b) this.t).x()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        kiq kiqVar = this.m;
        if (z && p() && !kiqVar.i()) {
            e(true);
            return true;
        }
        if ((p() && kiqVar.c(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            e(true);
            return true;
        }
        if (z && p()) {
            e(true);
        }
        return false;
    }

    public final void e(boolean z) {
        if (!(c() && this.E) && p()) {
            kiq kiqVar = this.m;
            boolean z2 = kiqVar.i() && kiqVar.getShowTimeoutMs() <= 0;
            boolean zG = g();
            if (z || z2 || zG) {
                h(zG);
            }
        }
    }

    public final boolean f(Drawable drawable) {
        ImageView imageView = this.i;
        if (imageView != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.w == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                AspectRatioFrameLayout aspectRatioFrameLayout = this.c;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(width);
                }
                imageView.setScaleType(scaleType);
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        zhq zhqVar = this.t;
        if (zhqVar == null) {
            return true;
        }
        int iQ = ((m2b) zhqVar).q();
        if (!this.D) {
            return false;
        }
        if (((m2b) this.t).u(17) && ((m2b) this.t).l().p()) {
            return false;
        }
        if (iQ != 1 && iQ != 4) {
            zhq zhqVar2 = this.t;
            zhqVar2.getClass();
            if (((m2b) zhqVar2).p()) {
                return false;
            }
        }
        return true;
    }

    public List<xp30> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            arrayList.add(new xp30(frameLayout));
        }
        kiq kiqVar = this.m;
        if (kiqVar != null) {
            arrayList.add(new xp30(kiqVar));
        }
        return sfg.u(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.n;
        ln1.B(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public int getArtworkDisplayMode() {
        return this.w;
    }

    public boolean getControllerAutoShow() {
        return this.D;
    }

    public boolean getControllerHideOnTouch() {
        return this.F;
    }

    public int getControllerShowTimeoutMs() {
        return this.C;
    }

    public Drawable getDefaultArtwork() {
        return this.y;
    }

    public int getImageDisplayMode() {
        return this.x;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.o;
    }

    public zhq getPlayer() {
        return this.t;
    }

    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.c;
        aspectRatioFrameLayout.getClass();
        return aspectRatioFrameLayout.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.j;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.w != 0;
    }

    public boolean getUseController() {
        return this.u;
    }

    public View getVideoSurfaceView() {
        return this.e;
    }

    public final void h(boolean z) {
        if (p()) {
            int i = z ? 0 : this.C;
            kiq kiqVar = this.m;
            kiqVar.setShowTimeoutMs(i);
            piq piqVar = kiqVar.b;
            kiq kiqVar2 = piqVar.a;
            if (!kiqVar2.k()) {
                kiqVar2.setVisibility(0);
                kiqVar2.m();
                ImageView imageView = kiqVar2.w;
                if (imageView != null) {
                    imageView.requestFocus();
                }
            }
            piqVar.k();
        }
    }

    public final void i() {
        if (!p() || this.t == null) {
            return;
        }
        kiq kiqVar = this.m;
        if (!kiqVar.i()) {
            e(true);
        } else if (this.F) {
            kiqVar.f();
        }
    }

    public final void j() {
        pi20 pi20Var;
        zhq zhqVar = this.t;
        if (zhqVar != null) {
            m2b m2bVar = (m2b) zhqVar;
            m2bVar.X();
            pi20Var = m2bVar.i0;
        } else {
            pi20Var = pi20.d;
        }
        int i = pi20Var.a;
        int i2 = pi20Var.b;
        float f = this.f ? 0.0f : (i2 == 0 || i == 0) ? 0.0f : (i * pi20Var.c) / i2;
        AspectRatioFrameLayout aspectRatioFrameLayout = this.c;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final void k() {
        boolean z;
        View view = this.k;
        if (view != null) {
            zhq zhqVar = this.t;
            if (zhqVar == null || ((m2b) zhqVar).q() != 2) {
                z = false;
            } else {
                int i = this.z;
                z = true;
                if (i != 2 && (i != 1 || !((m2b) this.t).p())) {
                    z = false;
                }
            }
            view.setVisibility(z ? 0 : 8);
        }
    }

    public final void l() {
        kiq kiqVar = this.m;
        if (kiqVar == null || !this.u) {
            setContentDescription(null);
        } else if (kiqVar.i()) {
            setContentDescription(this.F ? getResources().getString(R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    public final void m() {
        TextView textView = this.l;
        if (textView != null) {
            CharSequence charSequence = this.B;
            if (charSequence != null) {
                textView.setText(charSequence);
                textView.setVisibility(0);
                return;
            }
            zhq zhqVar = this.t;
            if (zhqVar != null) {
                m2b m2bVar = (m2b) zhqVar;
                m2bVar.X();
                ExoPlaybackException exoPlaybackException = m2bVar.n0.f;
            }
            textView.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    public final void n(boolean z) {
        boolean z2;
        boolean z3;
        Drawable drawable;
        zhq zhqVar = this.t;
        boolean zF = false;
        if (zhqVar != null) {
            m2b m2bVar = (m2b) zhqVar;
            if (!m2bVar.u(30) || m2bVar.m().a.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        boolean z4 = this.A;
        ImageView imageView = this.i;
        View view = this.d;
        if (!z4 && (!z2 || z)) {
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            b();
        }
        if (z2) {
            zhq zhqVar2 = this.t;
            if (zhqVar2 != null) {
                m2b m2bVar2 = (m2b) zhqVar2;
                if (m2bVar2.u(30) && m2bVar2.m().a(2)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            boolean zA = a();
            if (!z3 && !zA) {
                if (view != null) {
                    view.setVisibility(0);
                }
                b();
            }
            ImageView imageView2 = this.h;
            boolean z5 = (view == null || view.getVisibility() != 4 || imageView2 == null || (drawable = imageView2.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
            if (zA && !z3 && z5) {
                if (view != null) {
                    view.setVisibility(0);
                }
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    o();
                }
            } else if (z3 && !zA && z5) {
                b();
            }
            if (!z3 && !zA && this.w != 0) {
                imageView.getClass();
                if (zhqVar != null) {
                    m2b m2bVar3 = (m2b) zhqVar;
                    if (m2bVar3.u(18)) {
                        m2bVar3.X();
                        byte[] bArr = m2bVar3.R.f;
                        if (bArr != null) {
                            zF = f(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                        }
                    }
                }
                if (zF || f(this.y)) {
                    return;
                }
            }
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
        }
    }

    public final void o() {
        Drawable drawable;
        AspectRatioFrameLayout aspectRatioFrameLayout;
        ImageView imageView = this.h;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.x == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (imageView.getVisibility() == 0 && (aspectRatioFrameLayout = this.c) != null) {
            aspectRatioFrameLayout.setAspectRatio(width);
        }
        imageView.setScaleType(scaleType);
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!p() || this.t == null) {
            return false;
        }
        e(true);
        return true;
    }

    public final boolean p() {
        if (!this.u) {
            return false;
        }
        this.m.getClass();
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        i();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i) {
        ln1.F(i == 0 || this.i != null);
        if (this.w != i) {
            this.w = i;
            n(false);
        }
    }

    public void setAspectRatioListener(l62 l62Var) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.c;
        aspectRatioFrameLayout.getClass();
        aspectRatioFrameLayout.setAspectRatioListener(l62Var);
    }

    public void setControllerAnimationEnabled(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setAnimationEnabled(z);
    }

    public void setControllerAutoShow(boolean z) {
        this.D = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.E = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        this.m.getClass();
        this.F = z;
        l();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(ciq ciqVar) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setOnFullScreenModeChangedListener(ciqVar);
    }

    public void setControllerShowTimeoutMs(int i) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        this.C = i;
        if (kiqVar.i()) {
            h(g());
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(jiq jiqVar) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        jiq jiqVar2 = this.v;
        if (jiqVar2 == jiqVar) {
            return;
        }
        if (jiqVar2 != null) {
            kiqVar.l.remove(jiqVar2);
        }
        this.v = jiqVar;
        if (jiqVar != null) {
            kiqVar.getClass();
            kiqVar.l.add(jiqVar);
            setControllerVisibilityListener((gjq) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        ln1.F(this.l != null);
        this.B = charSequence;
        m();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.y != drawable) {
            this.y = drawable;
            n(false);
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z) {
        this.G = z;
    }

    public void setErrorMessageProvider(sta staVar) {
        if (staVar != null) {
            m();
        }
    }

    public void setFullscreenButtonClickListener(hjq hjqVar) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setOnFullScreenModeChangedListener(this.b);
    }

    public void setFullscreenButtonState(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.o(z);
    }

    public void setImageDisplayMode(int i) {
        ln1.F(this.h != null);
        if (this.x != i) {
            this.x = i;
            o();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.A != z) {
            this.A = z;
            n(false);
        }
    }

    public void setMediaRouteButtonViewProvider(sm20 sm20Var) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setMediaRouteButtonViewProvider(sm20Var);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x014b  */
    public void setPlayer(zhq zhqVar) {
        boolean z = true;
        ln1.F(Looper.myLooper() == Looper.getMainLooper());
        ln1.w(zhqVar == null || ((m2b) zhqVar).t == Looper.getMainLooper());
        zhq zhqVar2 = this.t;
        if (zhqVar2 == zhqVar) {
            return;
        }
        View view = this.e;
        fjq fjqVar = this.b;
        if (zhqVar2 != null) {
            m2b m2bVar = (m2b) zhqVar2;
            m2bVar.D(fjqVar);
            if (m2bVar.u(27)) {
                if (view instanceof TextureView) {
                    TextureView textureView = (TextureView) view;
                    m2bVar.X();
                    if (textureView == m2bVar.X) {
                        m2bVar.b();
                    }
                } else if (view instanceof SurfaceView) {
                    m2bVar.X();
                    SurfaceHolder holder = ((SurfaceView) view).getHolder();
                    m2bVar.X();
                    if (holder != null && holder == m2bVar.U) {
                        m2bVar.b();
                    }
                }
            }
            Class cls = this.q;
            if (cls != null && cls.isAssignableFrom(zhqVar2.getClass())) {
                try {
                    Method method = this.r;
                    method.getClass();
                    method.invoke(zhqVar2, null);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    i1f.q(e);
                    return;
                }
            }
        }
        SubtitleView subtitleView = this.j;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.t = zhqVar;
        boolean zP = p();
        kiq kiqVar = this.m;
        if (zP) {
            kiqVar.setPlayer(zhqVar);
        }
        k();
        m();
        n(true);
        if (zhqVar == null) {
            if (kiqVar != null) {
                kiqVar.f();
                return;
            }
            return;
        }
        m2b m2bVar2 = (m2b) zhqVar;
        if (m2bVar2.u(27)) {
            if (view instanceof TextureView) {
                TextureView textureView2 = (TextureView) view;
                m2bVar2.X();
                if (textureView2 == null) {
                    m2bVar2.b();
                } else {
                    m2bVar2.E();
                    m2bVar2.X = textureView2;
                    if (textureView2.getSurfaceTextureListener() != null) {
                        sm30.I("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
                    }
                    textureView2.setSurfaceTextureListener(m2bVar2.w);
                    SurfaceTexture surfaceTexture = textureView2.isAvailable() ? textureView2.getSurfaceTexture() : null;
                    if (surfaceTexture == null) {
                        m2bVar2.P(null);
                        m2bVar2.B(0, 0);
                    } else {
                        Surface surface = new Surface(surfaceTexture);
                        m2bVar2.P(surface);
                        m2bVar2.T = surface;
                        m2bVar2.B(textureView2.getWidth(), textureView2.getHeight());
                    }
                }
            } else if (view instanceof SurfaceView) {
                m2bVar2.Q((SurfaceView) view);
            }
            if (m2bVar2.u(30)) {
                sfg sfgVar = m2bVar2.m().a;
                int i = 0;
                loop0: while (true) {
                    if (i >= sfgVar.size()) {
                        z = false;
                        break;
                    }
                    if (((kfz) sfgVar.get(i)).b.c == 2) {
                        kfz kfzVar = (kfz) sfgVar.get(i);
                        int i2 = 0;
                        while (true) {
                            int[] iArr = kfzVar.d;
                            if (i2 >= iArr.length) {
                                break;
                            } else if (iArr[i2] == 4) {
                                break loop0;
                            } else {
                                i2++;
                            }
                        }
                    }
                    i++;
                }
                if (z) {
                    j();
                }
            } else {
                j();
            }
        }
        if (subtitleView != null && m2bVar2.u(28)) {
            m2bVar2.X();
            subtitleView.setCues(m2bVar2.d0.a);
        }
        q7c q7cVar = m2bVar2.m;
        fjqVar.getClass();
        q7cVar.a(fjqVar);
        setImageOutput(zhqVar);
        e(false);
    }

    public void setRepeatToggleModes(int i) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.c;
        aspectRatioFrameLayout.getClass();
        aspectRatioFrameLayout.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.z != i) {
            this.z = i;
            k();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowFastForwardButton(z);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowNextButton(z);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    public void setShowPreviousButton(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.d;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        kiq kiqVar = this.m;
        kiqVar.getClass();
        kiqVar.setTimeBarScrubbingEnabled(z);
    }

    @Deprecated
    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        kiq kiqVar = this.m;
        ln1.F((z && kiqVar == null) ? false : true);
        if (!z && !hasOnClickListeners()) {
            z2 = false;
        }
        setClickable(z2);
        if (this.u == z) {
            return;
        }
        this.u = z;
        if (p()) {
            kiqVar.setPlayer(this.t);
        } else if (kiqVar != null) {
            kiqVar.f();
            kiqVar.setPlayer(null);
        }
        l();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.e;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public void setControllerVisibilityListener(gjq gjqVar) {
        if (gjqVar != null) {
            setControllerVisibilityListener((jiq) null);
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }
}
