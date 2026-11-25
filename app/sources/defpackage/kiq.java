package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.common.a;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kiq extends FrameLayout {
    public static final float[] f2;
    public final TextView A;
    public final Drawable A1;
    public final ImageView B;
    public final Drawable B1;
    public final ImageView C;
    public final float C1;
    public final ImageView D;
    public final float D1;
    public final ImageView E;
    public final String E1;
    public final ImageView F;
    public final String F1;
    public final ImageView G;
    public final Drawable G1;
    public final View H;
    public final Drawable H1;
    public final View I;
    public final String I1;
    public final View J;
    public final String J1;
    public final TextView K;
    public final Drawable K1;
    public final TextView L;
    public final Drawable L1;
    public final zty M;
    public final String M1;
    public final StringBuilder N;
    public final String N1;
    public final Formatter O;
    public zhq O1;
    public final suy P;
    public boolean P1;
    public final tuy Q;
    public boolean Q1;
    public final vke R;
    public boolean R1;
    public final Drawable S;
    public boolean S1;
    public final Drawable T;
    public boolean T1;
    public final Drawable U;
    public boolean U1;
    public final Drawable V;
    public int V1;
    public final Drawable W;
    public boolean W1;
    public int X1;
    public int Y1;
    public long[] Z1;
    public boolean[] a2;
    public final piq b;
    public final long[] b2;
    public final Resources c;
    public final boolean[] c2;
    public final Handler d;
    public long d2;
    public final biq e;
    public boolean e2;
    public final Class f;
    public final Method g;
    public final Method h;
    public final Class i;
    public final String i1;
    public final Method j;
    public final Method k;
    public final CopyOnWriteArrayList l;
    public final RecyclerView m;
    public final giq n;
    public final diq o;
    public final aiq p;
    public final aiq q;
    public final xi50 r;
    public final PopupWindow s;
    public final int t;
    public final ImageView u;
    public final ImageView v;
    public final ImageView w;
    public final View x;
    public final View y;
    public final String y1;
    public final TextView z;
    public final String z1;

    static {
        iqk.a("media3.ui");
        f2 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:31:0x0272  */
    /* JADX WARN: Code duplicated, block: B:34:0x028a  */
    /* JADX WARN: Code duplicated, block: B:35:0x028d  */
    /* JADX WARN: Code duplicated, block: B:39:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x02f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:55:0x031a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0321  */
    /* JADX WARN: Code duplicated, block: B:60:0x0348  */
    /* JADX WARN: Code duplicated, block: B:63:0x035a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0377  */
    /* JADX WARN: Code duplicated, block: B:69:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:70:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x03be  */
    /* JADX WARN: Code duplicated, block: B:76:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x03df  */
    /* JADX WARN: Code duplicated, block: B:80:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0403  */
    /* JADX WARN: Code duplicated, block: B:89:0x0415  */
    /* JADX WARN: Code duplicated, block: B:92:0x0427  */
    /* JADX WARN: Code duplicated, block: B:95:0x0451  */
    /* JADX WARN: Code duplicated, block: B:98:0x060a  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public kiq(Context context, AttributeSet attributeSet) throws NoSuchMethodException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z7;
        boolean z8;
        Method method;
        Method method2;
        Class<?> cls;
        Method method3;
        Method method4;
        ImageView imageView;
        ImageView imageView2;
        edq edqVar;
        int i18;
        ImageView imageView3;
        edq edqVar2;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        zty ztyVar;
        View viewFindViewById4;
        vpk vpkVar;
        Object obj;
        Resources resources;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        Typeface typefaceA;
        ImageView imageView7;
        TextView textView;
        View view;
        ImageView imageView8;
        TextView textView2;
        View view2;
        ImageView imageView9;
        ImageView imageView10;
        ImageView imageView11;
        Object obj2;
        super(context, null, 0);
        Class cls2 = Boolean.TYPE;
        this.S1 = true;
        this.V1 = Level.TRACE_INT;
        this.Y1 = 0;
        this.X1 = 200;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, iwr.c, 0, 0);
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(6, R.layout.exo_player_control_view);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(12, R.drawable.exo_styled_controls_play);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(11, R.drawable.exo_styled_controls_pause);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(10, R.drawable.exo_styled_controls_next);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(7, R.drawable.exo_styled_controls_simple_fastforward);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(15, R.drawable.exo_styled_controls_previous);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(20, R.drawable.exo_styled_controls_simple_rewind);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(9, R.drawable.exo_styled_controls_fullscreen_exit);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(8, R.drawable.exo_styled_controls_fullscreen_enter);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(17, R.drawable.exo_styled_controls_repeat_off);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(18, R.drawable.exo_styled_controls_repeat_one);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(16, R.drawable.exo_styled_controls_repeat_all);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(35, R.drawable.exo_styled_controls_shuffle_on);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(34, R.drawable.exo_styled_controls_shuffle_off);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(37, R.drawable.exo_styled_controls_subtitle_on);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(36, R.drawable.exo_styled_controls_subtitle_off);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(42, R.drawable.exo_styled_controls_vr);
                this.V1 = typedArrayObtainStyledAttributes.getInt(32, this.V1);
                this.Y1 = typedArrayObtainStyledAttributes.getInt(19, this.Y1);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(29, true);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(26, true);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(28, true);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(27, true);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(30, false);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(31, false);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(33, false);
                this.W1 = typedArrayObtainStyledAttributes.getBoolean(39, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(38, this.X1));
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(2, true);
                typedArrayObtainStyledAttributes.recycle();
                i14 = resourceId7;
                i17 = resourceId16;
                z8 = z10;
                i10 = resourceId11;
                i5 = resourceId;
                i6 = resourceId2;
                i8 = resourceId4;
                i = resourceId5;
                z3 = z14;
                i15 = resourceId6;
                i7 = resourceId3;
                i16 = resourceId15;
                z7 = z9;
                z = z16;
                i2 = resourceId12;
                z4 = z13;
                i3 = resourceId8;
                i13 = resourceId17;
                i12 = resourceId14;
                z6 = z11;
                i9 = resourceId10;
                i11 = resourceId13;
                z5 = z12;
                i4 = resourceId9;
                z2 = z15;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i = R.drawable.exo_styled_controls_simple_fastforward;
            i2 = R.drawable.exo_styled_controls_repeat_all;
            i3 = R.drawable.exo_styled_controls_fullscreen_exit;
            i4 = R.drawable.exo_styled_controls_fullscreen_enter;
            i5 = R.layout.exo_player_control_view;
            i6 = R.drawable.exo_styled_controls_play;
            i7 = R.drawable.exo_styled_controls_pause;
            i8 = R.drawable.exo_styled_controls_next;
            i9 = R.drawable.exo_styled_controls_repeat_off;
            i10 = R.drawable.exo_styled_controls_repeat_one;
            i11 = R.drawable.exo_styled_controls_shuffle_on;
            i12 = R.drawable.exo_styled_controls_shuffle_off;
            z = true;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = true;
            z6 = true;
            i13 = R.drawable.exo_styled_controls_vr;
            i14 = R.drawable.exo_styled_controls_simple_rewind;
            i15 = R.drawable.exo_styled_controls_previous;
            i16 = R.drawable.exo_styled_controls_subtitle_on;
            i17 = R.drawable.exo_styled_controls_subtitle_off;
            z7 = true;
            z8 = true;
        }
        LayoutInflater.from(context).inflate(i5, this);
        setDescendantFocusability(262144);
        this.e = new biq(this);
        this.l = new CopyOnWriteArrayList();
        this.P = new suy();
        this.Q = new tuy();
        StringBuilder sb = new StringBuilder();
        this.N = sb;
        int i19 = i6;
        this.O = new Formatter(sb, Locale.getDefault());
        this.Z1 = new long[0];
        this.a2 = new boolean[0];
        this.b2 = new long[0];
        this.c2 = new boolean[0];
        this.R = new vke(this, (byte) 17);
        try {
            method = ExoPlayer.class.getMethod("setScrubbingModeEnabled", cls2);
            try {
                method2 = ExoPlayer.class.getMethod("isScrubbingModeEnabled", null);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                method2 = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
            method = null;
        }
        this.f = ExoPlayer.class;
        this.g = method;
        this.h = method2;
        try {
            cls = Class.forName("androidx.media3.transformer.CompositionPlayer");
            try {
                method3 = cls.getMethod("setScrubbingModeEnabled", cls2);
                try {
                    method4 = cls.getMethod("isScrubbingModeEnabled", null);
                } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                    method4 = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                method3 = null;
                method4 = null;
                this.i = cls;
                this.j = method3;
                this.k = method4;
                this.K = (TextView) findViewById(R.id.exo_duration);
                this.L = (TextView) findViewById(R.id.exo_position);
                imageView = (ImageView) findViewById(R.id.exo_subtitle);
                this.E = imageView;
                if (imageView != null) {
                    imageView.setOnClickListener(this.e);
                }
                imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
                this.F = imageView2;
                byte b = 2;
                edqVar = new edq(this, b);
                if (imageView2 == null) {
                    i18 = 8;
                } else {
                    i18 = 8;
                    imageView2.setVisibility(8);
                    imageView2.setOnClickListener(edqVar);
                }
                imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
                this.G = imageView3;
                edqVar2 = new edq(this, b);
                if (imageView3 != null) {
                    imageView3.setVisibility(i18);
                    imageView3.setOnClickListener(edqVar2);
                }
                viewFindViewById = findViewById(R.id.exo_settings);
                this.H = viewFindViewById;
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this.e);
                }
                viewFindViewById2 = findViewById(R.id.exo_playback_speed);
                this.I = viewFindViewById2;
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(this.e);
                }
                viewFindViewById3 = findViewById(R.id.exo_audio_track);
                this.J = viewFindViewById3;
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setOnClickListener(this.e);
                }
                ztyVar = (zty) findViewById(R.id.exo_progress);
                viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
                if (ztyVar != null) {
                    if (viewFindViewById4 != null) {
                        pr8 pr8Var = new pr8(context, attributeSet);
                        pr8Var.setId(R.id.exo_progress);
                        pr8Var.setLayoutParams(viewFindViewById4.getLayoutParams());
                        ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
                        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
                        viewGroup.removeView(viewFindViewById4);
                        viewGroup.addView(pr8Var, iIndexOfChild);
                        this.M = pr8Var;
                        obj2 = pr8Var;
                    } else {
                        vpkVar = null;
                        this.M = null;
                        obj = null;
                    }
                    if (obj != null) {
                        biq biqVar = this.e;
                        biqVar.getClass();
                        ((pr8) obj).y.add(biqVar);
                    }
                    this.d = va20.q(vpkVar);
                    resources = context.getResources();
                    this.c = resources;
                    imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
                    this.w = imageView4;
                    if (imageView4 != null) {
                        imageView4.setOnClickListener(this.e);
                    }
                    imageView5 = (ImageView) findViewById(R.id.exo_prev);
                    this.u = imageView5;
                    if (imageView5 != null) {
                        imageView5.setImageDrawable(resources.getDrawable(i15, context.getTheme()));
                        imageView5.setOnClickListener(this.e);
                    }
                    imageView6 = (ImageView) findViewById(R.id.exo_next);
                    this.v = imageView6;
                    if (imageView6 != null) {
                        imageView6.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
                        imageView6.setOnClickListener(this.e);
                    }
                    typefaceA = gbt.a(R.font.roboto_medium_numbers, context);
                    imageView7 = (ImageView) findViewById(R.id.exo_rew);
                    textView = (TextView) findViewById(R.id.exo_rew_with_amount);
                    if (imageView7 != null) {
                        imageView7.setImageDrawable(resources.getDrawable(i14, context.getTheme()));
                        this.y = imageView7;
                        this.A = null;
                    } else if (textView != null) {
                        textView.setTypeface(typefaceA);
                        this.A = textView;
                        this.y = textView;
                    } else {
                        this.A = null;
                        this.y = null;
                    }
                    view = this.y;
                    if (view != null) {
                        view.setOnClickListener(this.e);
                    }
                    imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
                    textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
                    if (imageView8 != null) {
                        imageView8.setImageDrawable(resources.getDrawable(i, context.getTheme()));
                        this.x = imageView8;
                        this.z = null;
                    } else if (textView2 != null) {
                        textView2.setTypeface(typefaceA);
                        this.z = textView2;
                        this.x = textView2;
                    } else {
                        this.z = null;
                        this.x = null;
                    }
                    view2 = this.x;
                    if (view2 != null) {
                        view2.setOnClickListener(this.e);
                    }
                    imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
                    this.B = imageView9;
                    if (imageView9 != null) {
                        imageView9.setOnClickListener(this.e);
                    }
                    imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
                    this.C = imageView10;
                    if (imageView10 != null) {
                        imageView10.setOnClickListener(this.e);
                    }
                    this.C1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                    this.D1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                    imageView11 = (ImageView) findViewById(R.id.exo_vr);
                    this.D = imageView11;
                    if (imageView11 != null) {
                        imageView11.setImageDrawable(resources.getDrawable(i13, context.getTheme()));
                        n(imageView11, false);
                    }
                    piq piqVar = new piq(this);
                    this.b = piqVar;
                    piqVar.D = z;
                    giq giqVar = new giq(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
                    this.n = giqVar;
                    this.t = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                    RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                    this.m = recyclerView;
                    recyclerView.setAdapter(giqVar);
                    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                    PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                    this.s = popupWindow;
                    popupWindow.setOnDismissListener(this.e);
                    this.e2 = true;
                    this.r = new xi50(getResources());
                    this.G1 = resources.getDrawable(i16, context.getTheme());
                    this.H1 = resources.getDrawable(i17, context.getTheme());
                    this.I1 = resources.getString(R.string.exo_controls_cc_enabled_description);
                    this.J1 = resources.getString(R.string.exo_controls_cc_disabled_description);
                    this.p = new aiq(this, (byte) 1);
                    this.q = new aiq(this, false ? 1 : 0);
                    this.o = new diq(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f2);
                    this.S = resources.getDrawable(i19, context.getTheme());
                    this.T = resources.getDrawable(i7, context.getTheme());
                    this.K1 = resources.getDrawable(i3, context.getTheme());
                    this.L1 = resources.getDrawable(i4, context.getTheme());
                    this.U = resources.getDrawable(i9, context.getTheme());
                    this.V = resources.getDrawable(i10, context.getTheme());
                    this.W = resources.getDrawable(i2, context.getTheme());
                    this.A1 = resources.getDrawable(i11, context.getTheme());
                    this.B1 = resources.getDrawable(i12, context.getTheme());
                    this.M1 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                    this.N1 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                    this.i1 = resources.getString(R.string.exo_controls_repeat_off_description);
                    this.y1 = resources.getString(R.string.exo_controls_repeat_one_description);
                    this.z1 = resources.getString(R.string.exo_controls_repeat_all_description);
                    this.E1 = resources.getString(R.string.exo_controls_shuffle_on_description);
                    this.F1 = resources.getString(R.string.exo_controls_shuffle_off_description);
                    piqVar.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
                    piqVar.h(this.x, z8);
                    piqVar.h(this.y, z7);
                    piqVar.h(imageView5, z6);
                    piqVar.h(imageView6, z5);
                    piqVar.h(imageView10, z4);
                    piqVar.h(this.E, z3);
                    piqVar.h(imageView11, z2);
                    piqVar.h(imageView9, this.Y1 != 0);
                    addOnLayoutChangeListener(new b6q(this, (byte) 1));
                }
                this.M = ztyVar;
                obj2 = ztyVar;
                obj = obj2;
                vpkVar = null;
                if (obj != null) {
                    biq biqVar2 = this.e;
                    biqVar2.getClass();
                    ((pr8) obj).y.add(biqVar2);
                }
                this.d = va20.q(vpkVar);
                resources = context.getResources();
                this.c = resources;
                imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
                this.w = imageView4;
                if (imageView4 != null) {
                    imageView4.setOnClickListener(this.e);
                }
                imageView5 = (ImageView) findViewById(R.id.exo_prev);
                this.u = imageView5;
                if (imageView5 != null) {
                    imageView5.setImageDrawable(resources.getDrawable(i15, context.getTheme()));
                    imageView5.setOnClickListener(this.e);
                }
                imageView6 = (ImageView) findViewById(R.id.exo_next);
                this.v = imageView6;
                if (imageView6 != null) {
                    imageView6.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
                    imageView6.setOnClickListener(this.e);
                }
                typefaceA = gbt.a(R.font.roboto_medium_numbers, context);
                imageView7 = (ImageView) findViewById(R.id.exo_rew);
                textView = (TextView) findViewById(R.id.exo_rew_with_amount);
                if (imageView7 != null) {
                    imageView7.setImageDrawable(resources.getDrawable(i14, context.getTheme()));
                    this.y = imageView7;
                    this.A = null;
                } else if (textView != null) {
                    textView.setTypeface(typefaceA);
                    this.A = textView;
                    this.y = textView;
                } else {
                    this.A = null;
                    this.y = null;
                }
                view = this.y;
                if (view != null) {
                    view.setOnClickListener(this.e);
                }
                imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
                textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
                if (imageView8 != null) {
                    imageView8.setImageDrawable(resources.getDrawable(i, context.getTheme()));
                    this.x = imageView8;
                    this.z = null;
                } else if (textView2 != null) {
                    textView2.setTypeface(typefaceA);
                    this.z = textView2;
                    this.x = textView2;
                } else {
                    this.z = null;
                    this.x = null;
                }
                view2 = this.x;
                if (view2 != null) {
                    view2.setOnClickListener(this.e);
                }
                imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
                this.B = imageView9;
                if (imageView9 != null) {
                    imageView9.setOnClickListener(this.e);
                }
                imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
                this.C = imageView10;
                if (imageView10 != null) {
                    imageView10.setOnClickListener(this.e);
                }
                this.C1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                this.D1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                imageView11 = (ImageView) findViewById(R.id.exo_vr);
                this.D = imageView11;
                if (imageView11 != null) {
                    imageView11.setImageDrawable(resources.getDrawable(i13, context.getTheme()));
                    n(imageView11, false);
                }
                piq piqVar2 = new piq(this);
                this.b = piqVar2;
                piqVar2.D = z;
                giq giqVar2 = new giq(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
                this.n = giqVar2;
                this.t = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                this.m = recyclerView2;
                recyclerView2.setAdapter(giqVar2);
                recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
                PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
                this.s = popupWindow2;
                popupWindow2.setOnDismissListener(this.e);
                this.e2 = true;
                this.r = new xi50(getResources());
                this.G1 = resources.getDrawable(i16, context.getTheme());
                this.H1 = resources.getDrawable(i17, context.getTheme());
                this.I1 = resources.getString(R.string.exo_controls_cc_enabled_description);
                this.J1 = resources.getString(R.string.exo_controls_cc_disabled_description);
                this.p = new aiq(this, (byte) 1);
                this.q = new aiq(this, false ? 1 : 0);
                this.o = new diq(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f2);
                this.S = resources.getDrawable(i19, context.getTheme());
                this.T = resources.getDrawable(i7, context.getTheme());
                this.K1 = resources.getDrawable(i3, context.getTheme());
                this.L1 = resources.getDrawable(i4, context.getTheme());
                this.U = resources.getDrawable(i9, context.getTheme());
                this.V = resources.getDrawable(i10, context.getTheme());
                this.W = resources.getDrawable(i2, context.getTheme());
                this.A1 = resources.getDrawable(i11, context.getTheme());
                this.B1 = resources.getDrawable(i12, context.getTheme());
                this.M1 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                this.N1 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                this.i1 = resources.getString(R.string.exo_controls_repeat_off_description);
                this.y1 = resources.getString(R.string.exo_controls_repeat_one_description);
                this.z1 = resources.getString(R.string.exo_controls_repeat_all_description);
                this.E1 = resources.getString(R.string.exo_controls_shuffle_on_description);
                this.F1 = resources.getString(R.string.exo_controls_shuffle_off_description);
                piqVar2.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
                piqVar2.h(this.x, z8);
                piqVar2.h(this.y, z7);
                piqVar2.h(imageView5, z6);
                piqVar2.h(imageView6, z5);
                piqVar2.h(imageView10, z4);
                piqVar2.h(this.E, z3);
                piqVar2.h(imageView11, z2);
                piqVar2.h(imageView9, this.Y1 != 0);
                addOnLayoutChangeListener(new b6q(this, (byte) 1));
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused5) {
            cls = null;
        }
        this.i = cls;
        this.j = method3;
        this.k = method4;
        this.K = (TextView) findViewById(R.id.exo_duration);
        this.L = (TextView) findViewById(R.id.exo_position);
        imageView = (ImageView) findViewById(R.id.exo_subtitle);
        this.E = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this.e);
        }
        imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.F = imageView2;
        byte b2 = 2;
        edqVar = new edq(this, b2);
        if (imageView2 == null) {
            i18 = 8;
        } else {
            i18 = 8;
            imageView2.setVisibility(8);
            imageView2.setOnClickListener(edqVar);
        }
        imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.G = imageView3;
        edqVar2 = new edq(this, b2);
        if (imageView3 != null) {
            imageView3.setVisibility(i18);
            imageView3.setOnClickListener(edqVar2);
        }
        viewFindViewById = findViewById(R.id.exo_settings);
        this.H = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this.e);
        }
        viewFindViewById2 = findViewById(R.id.exo_playback_speed);
        this.I = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this.e);
        }
        viewFindViewById3 = findViewById(R.id.exo_audio_track);
        this.J = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this.e);
        }
        ztyVar = (zty) findViewById(R.id.exo_progress);
        viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
        if (ztyVar != null) {
            if (viewFindViewById4 != null) {
                pr8 pr8Var2 = new pr8(context, attributeSet);
                pr8Var2.setId(R.id.exo_progress);
                pr8Var2.setLayoutParams(viewFindViewById4.getLayoutParams());
                ViewGroup viewGroup2 = (ViewGroup) viewFindViewById4.getParent();
                int iIndexOfChild2 = viewGroup2.indexOfChild(viewFindViewById4);
                viewGroup2.removeView(viewFindViewById4);
                viewGroup2.addView(pr8Var2, iIndexOfChild2);
                this.M = pr8Var2;
                obj2 = pr8Var2;
            } else {
                vpkVar = null;
                this.M = null;
                obj = null;
            }
            if (obj != null) {
                biq biqVar3 = this.e;
                biqVar3.getClass();
                ((pr8) obj).y.add(biqVar3);
            }
            this.d = va20.q(vpkVar);
            resources = context.getResources();
            this.c = resources;
            imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
            this.w = imageView4;
            if (imageView4 != null) {
                imageView4.setOnClickListener(this.e);
            }
            imageView5 = (ImageView) findViewById(R.id.exo_prev);
            this.u = imageView5;
            if (imageView5 != null) {
                imageView5.setImageDrawable(resources.getDrawable(i15, context.getTheme()));
                imageView5.setOnClickListener(this.e);
            }
            imageView6 = (ImageView) findViewById(R.id.exo_next);
            this.v = imageView6;
            if (imageView6 != null) {
                imageView6.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
                imageView6.setOnClickListener(this.e);
            }
            typefaceA = gbt.a(R.font.roboto_medium_numbers, context);
            imageView7 = (ImageView) findViewById(R.id.exo_rew);
            textView = (TextView) findViewById(R.id.exo_rew_with_amount);
            if (imageView7 != null) {
                imageView7.setImageDrawable(resources.getDrawable(i14, context.getTheme()));
                this.y = imageView7;
                this.A = null;
            } else if (textView != null) {
                textView.setTypeface(typefaceA);
                this.A = textView;
                this.y = textView;
            } else {
                this.A = null;
                this.y = null;
            }
            view = this.y;
            if (view != null) {
                view.setOnClickListener(this.e);
            }
            imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
            textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
            if (imageView8 != null) {
                imageView8.setImageDrawable(resources.getDrawable(i, context.getTheme()));
                this.x = imageView8;
                this.z = null;
            } else if (textView2 != null) {
                textView2.setTypeface(typefaceA);
                this.z = textView2;
                this.x = textView2;
            } else {
                this.z = null;
                this.x = null;
            }
            view2 = this.x;
            if (view2 != null) {
                view2.setOnClickListener(this.e);
            }
            imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
            this.B = imageView9;
            if (imageView9 != null) {
                imageView9.setOnClickListener(this.e);
            }
            imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
            this.C = imageView10;
            if (imageView10 != null) {
                imageView10.setOnClickListener(this.e);
            }
            this.C1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
            this.D1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
            imageView11 = (ImageView) findViewById(R.id.exo_vr);
            this.D = imageView11;
            if (imageView11 != null) {
                imageView11.setImageDrawable(resources.getDrawable(i13, context.getTheme()));
                n(imageView11, false);
            }
            piq piqVar3 = new piq(this);
            this.b = piqVar3;
            piqVar3.D = z;
            giq giqVar3 = new giq(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
            this.n = giqVar3;
            this.t = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
            RecyclerView recyclerView3 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
            this.m = recyclerView3;
            recyclerView3.setAdapter(giqVar3);
            recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
            PopupWindow popupWindow3 = new PopupWindow((View) recyclerView3, -2, -2, true);
            this.s = popupWindow3;
            popupWindow3.setOnDismissListener(this.e);
            this.e2 = true;
            this.r = new xi50(getResources());
            this.G1 = resources.getDrawable(i16, context.getTheme());
            this.H1 = resources.getDrawable(i17, context.getTheme());
            this.I1 = resources.getString(R.string.exo_controls_cc_enabled_description);
            this.J1 = resources.getString(R.string.exo_controls_cc_disabled_description);
            this.p = new aiq(this, (byte) 1);
            this.q = new aiq(this, false ? 1 : 0);
            this.o = new diq(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f2);
            this.S = resources.getDrawable(i19, context.getTheme());
            this.T = resources.getDrawable(i7, context.getTheme());
            this.K1 = resources.getDrawable(i3, context.getTheme());
            this.L1 = resources.getDrawable(i4, context.getTheme());
            this.U = resources.getDrawable(i9, context.getTheme());
            this.V = resources.getDrawable(i10, context.getTheme());
            this.W = resources.getDrawable(i2, context.getTheme());
            this.A1 = resources.getDrawable(i11, context.getTheme());
            this.B1 = resources.getDrawable(i12, context.getTheme());
            this.M1 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
            this.N1 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
            this.i1 = resources.getString(R.string.exo_controls_repeat_off_description);
            this.y1 = resources.getString(R.string.exo_controls_repeat_one_description);
            this.z1 = resources.getString(R.string.exo_controls_repeat_all_description);
            this.E1 = resources.getString(R.string.exo_controls_shuffle_on_description);
            this.F1 = resources.getString(R.string.exo_controls_shuffle_off_description);
            piqVar3.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
            piqVar3.h(this.x, z8);
            piqVar3.h(this.y, z7);
            piqVar3.h(imageView5, z6);
            piqVar3.h(imageView6, z5);
            piqVar3.h(imageView10, z4);
            piqVar3.h(this.E, z3);
            piqVar3.h(imageView11, z2);
            piqVar3.h(imageView9, this.Y1 != 0);
            addOnLayoutChangeListener(new b6q(this, (byte) 1));
        }
        this.M = ztyVar;
        obj2 = ztyVar;
        obj = obj2;
        vpkVar = null;
        if (obj != null) {
            biq biqVar4 = this.e;
            biqVar4.getClass();
            ((pr8) obj).y.add(biqVar4);
        }
        this.d = va20.q(vpkVar);
        resources = context.getResources();
        this.c = resources;
        imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
        this.w = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this.e);
        }
        imageView5 = (ImageView) findViewById(R.id.exo_prev);
        this.u = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(resources.getDrawable(i15, context.getTheme()));
            imageView5.setOnClickListener(this.e);
        }
        imageView6 = (ImageView) findViewById(R.id.exo_next);
        this.v = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
            imageView6.setOnClickListener(this.e);
        }
        typefaceA = gbt.a(R.font.roboto_medium_numbers, context);
        imageView7 = (ImageView) findViewById(R.id.exo_rew);
        textView = (TextView) findViewById(R.id.exo_rew_with_amount);
        if (imageView7 != null) {
            imageView7.setImageDrawable(resources.getDrawable(i14, context.getTheme()));
            this.y = imageView7;
            this.A = null;
        } else if (textView != null) {
            textView.setTypeface(typefaceA);
            this.A = textView;
            this.y = textView;
        } else {
            this.A = null;
            this.y = null;
        }
        view = this.y;
        if (view != null) {
            view.setOnClickListener(this.e);
        }
        imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
        textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
        if (imageView8 != null) {
            imageView8.setImageDrawable(resources.getDrawable(i, context.getTheme()));
            this.x = imageView8;
            this.z = null;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceA);
            this.z = textView2;
            this.x = textView2;
        } else {
            this.z = null;
            this.x = null;
        }
        view2 = this.x;
        if (view2 != null) {
            view2.setOnClickListener(this.e);
        }
        imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.B = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(this.e);
        }
        imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
        this.C = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(this.e);
        }
        this.C1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.D1 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        imageView11 = (ImageView) findViewById(R.id.exo_vr);
        this.D = imageView11;
        if (imageView11 != null) {
            imageView11.setImageDrawable(resources.getDrawable(i13, context.getTheme()));
            n(imageView11, false);
        }
        piq piqVar4 = new piq(this);
        this.b = piqVar4;
        piqVar4.D = z;
        giq giqVar4 = new giq(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
        this.n = giqVar4;
        this.t = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView4 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.m = recyclerView4;
        recyclerView4.setAdapter(giqVar4);
        recyclerView4.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow4 = new PopupWindow((View) recyclerView4, -2, -2, true);
        this.s = popupWindow4;
        popupWindow4.setOnDismissListener(this.e);
        this.e2 = true;
        this.r = new xi50(getResources());
        this.G1 = resources.getDrawable(i16, context.getTheme());
        this.H1 = resources.getDrawable(i17, context.getTheme());
        this.I1 = resources.getString(R.string.exo_controls_cc_enabled_description);
        this.J1 = resources.getString(R.string.exo_controls_cc_disabled_description);
        this.p = new aiq(this, (byte) 1);
        this.q = new aiq(this, false ? 1 : 0);
        this.o = new diq(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f2);
        this.S = resources.getDrawable(i19, context.getTheme());
        this.T = resources.getDrawable(i7, context.getTheme());
        this.K1 = resources.getDrawable(i3, context.getTheme());
        this.L1 = resources.getDrawable(i4, context.getTheme());
        this.U = resources.getDrawable(i9, context.getTheme());
        this.V = resources.getDrawable(i10, context.getTheme());
        this.W = resources.getDrawable(i2, context.getTheme());
        this.A1 = resources.getDrawable(i11, context.getTheme());
        this.B1 = resources.getDrawable(i12, context.getTheme());
        this.M1 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        this.N1 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        this.i1 = resources.getString(R.string.exo_controls_repeat_off_description);
        this.y1 = resources.getString(R.string.exo_controls_repeat_one_description);
        this.z1 = resources.getString(R.string.exo_controls_repeat_all_description);
        this.E1 = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.F1 = resources.getString(R.string.exo_controls_shuffle_off_description);
        piqVar4.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        piqVar4.h(this.x, z8);
        piqVar4.h(this.y, z7);
        piqVar4.h(imageView5, z6);
        piqVar4.h(imageView6, z5);
        piqVar4.h(imageView10, z4);
        piqVar4.h(this.E, z3);
        piqVar4.h(imageView11, z2);
        piqVar4.h(imageView9, this.Y1 != 0);
        addOnLayoutChangeListener(new b6q(this, (byte) 1));
    }

    public static boolean b(zhq zhqVar, tuy tuyVar) {
        avy avyVarL;
        int iO;
        m2b m2bVar = (m2b) zhqVar;
        if (!m2bVar.u(17) || (iO = (avyVarL = m2bVar.l()).o()) <= 1 || iO > 100) {
            return false;
        }
        for (int i = 0; i < iO; i++) {
            if (avyVarL.m(i, tuyVar, 0L).l == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        zhq zhqVar = this.O1;
        if (zhqVar == null || !((m2b) zhqVar).u(13)) {
            return;
        }
        m2b m2bVar = (m2b) this.O1;
        m2bVar.X();
        khq khqVar = new khq(f, m2bVar.n0.o.b);
        m2bVar.X();
        if (m2bVar.n0.o.equals(khqVar)) {
            return;
        }
        ihq ihqVarG = m2bVar.n0.g(khqVar);
        m2bVar.J++;
        m2bVar.l.h.c(4, khqVar).b();
        m2bVar.V(ihqVarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5  */
    public final boolean c(KeyEvent keyEvent) {
        m2b m2bVar;
        int keyCode = keyEvent.getKeyCode();
        zhq zhqVar = this.O1;
        if (zhqVar == null || !(keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                m2b m2bVar2 = (m2b) zhqVar;
                if (m2bVar2.q() != 4 && m2bVar2.u(12)) {
                    m2bVar2.X();
                    long j = m2bVar2.j() + ((long) m2bVar2.k0);
                    long jO = m2bVar2.o();
                    if (jO != -9223372036854775807L) {
                        j = Math.min(j, jO);
                    }
                    m2bVar2.F(m2bVar2.h(), Math.max(j, 0L), false);
                }
            } else if (keyCode == 89) {
                m2b m2bVar3 = (m2b) zhqVar;
                if (m2bVar3.u(11)) {
                    m2bVar3.X();
                    long j2 = m2bVar3.j() + (-m2bVar3.j0);
                    long jO2 = m2bVar3.o();
                    if (jO2 != -9223372036854775807L) {
                        j2 = Math.min(j2, jO2);
                    }
                    m2bVar3.F(m2bVar3.h(), Math.max(j2, 0L), false);
                } else if (keyEvent.getRepeatCount() == 0) {
                    if (keyCode != 79 || keyCode == 85) {
                        if (va20.Z(zhqVar, this.S1)) {
                            va20.I(zhqVar);
                        } else {
                            m2bVar = (m2b) zhqVar;
                            if (m2bVar.u(1)) {
                                m2bVar.M(false);
                            }
                        }
                    } else if (keyCode == 87) {
                        m2b m2bVar4 = (m2b) zhqVar;
                        if (m2bVar4.u(9)) {
                            m2bVar4.G();
                        }
                    } else if (keyCode == 88) {
                        m2b m2bVar5 = (m2b) zhqVar;
                        if (m2bVar5.u(7)) {
                            m2bVar5.H();
                        }
                    } else if (keyCode == 126) {
                        va20.I(zhqVar);
                    } else if (keyCode == 127) {
                        String str = va20.a;
                        m2b m2bVar6 = (m2b) zhqVar;
                        if (m2bVar6.u(1)) {
                            m2bVar6.M(false);
                        }
                    }
                }
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode != 79) {
                    if (va20.Z(zhqVar, this.S1)) {
                        va20.I(zhqVar);
                    } else {
                        m2bVar = (m2b) zhqVar;
                        if (m2bVar.u(1)) {
                            m2bVar.M(false);
                        }
                    }
                } else if (va20.Z(zhqVar, this.S1)) {
                    va20.I(zhqVar);
                } else {
                    m2bVar = (m2b) zhqVar;
                    if (m2bVar.u(1)) {
                        m2bVar.M(false);
                    }
                }
            }
        }
        return true;
    }

    public final void d(c cVar, View view) {
        this.m.setAdapter(cVar);
        u();
        this.e2 = false;
        PopupWindow popupWindow = this.s;
        popupWindow.dismiss();
        this.e2 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i = this.t;
        popupWindow.showAsDropDown(view, width - i, (-popupWindow.getHeight()) - i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return c(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
    public final cqs e(lfz lfzVar, int i) {
        String strJ;
        String string;
        String strD;
        String str;
        int i2 = 4;
        szr.m(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        sfg sfgVar = lfzVar.a;
        int i3 = 0;
        int i4 = 0;
        while (i3 < sfgVar.size()) {
            kfz kfzVar = (kfz) sfgVar.get(i3);
            if (kfzVar.b.c == i) {
                int i5 = 0;
                while (i5 < kfzVar.a) {
                    if (kfzVar.d[i5] == i2) {
                        a aVar = kfzVar.b.d[i5];
                        int i6 = aVar.e;
                        int i7 = aVar.k;
                        if ((i6 & 2) == 0) {
                            xi50 xi50Var = this.r;
                            Resources resources = (Resources) xi50Var.c;
                            Resources resources2 = (Resources) xi50Var.c;
                            String str2 = aVar.p;
                            int i8 = aVar.J;
                            int i9 = aVar.x;
                            int i10 = aVar.w;
                            int i11 = i4;
                            String str3 = aVar.l;
                            int iH = b4l.h(str2);
                            if (iH == -1) {
                                if (str3 != null) {
                                    String[] strArrA0 = va20.a0(str3);
                                    int length = strArrA0.length;
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < length) {
                                            strD = b4l.d(strArrA0[i12]);
                                            if (strD != null && b4l.m(strD)) {
                                                break;
                                            }
                                            i12++;
                                        } else {
                                            strD = null;
                                            break;
                                        }
                                    }
                                } else {
                                    strD = null;
                                    break;
                                }
                                if (strD == null) {
                                    if (str3 != null) {
                                        String[] strArrA1 = va20.a0(str3);
                                        int length2 = strArrA1.length;
                                        int i13 = 0;
                                        while (true) {
                                            if (i13 < length2) {
                                                String strD2 = b4l.d(strArrA1[i13]);
                                                if (strD2 != null && b4l.i(strD2)) {
                                                    str = strD2;
                                                    break;
                                                }
                                                i13++;
                                            } else {
                                                str = null;
                                                break;
                                            }
                                        }
                                    } else {
                                        str = null;
                                        break;
                                    }
                                    if (str != null) {
                                        iH = 1;
                                    } else if (i10 != -1 || i9 != -1) {
                                        iH = 2;
                                    } else if (i8 == -1 && aVar.L == -1) {
                                        iH = -1;
                                    } else {
                                        iH = 1;
                                    }
                                } else {
                                    iH = 2;
                                }
                            }
                            if (iH == 2) {
                                strJ = xi50Var.C(xi50Var.k(aVar), (i10 == -1 || i9 == -1) ? "" : resources.getString(R.string.exo_track_resolution, Integer.valueOf(i10), Integer.valueOf(i9)), i7 != -1 ? resources2.getString(R.string.exo_track_bitrate, Float.valueOf(i7 / 1000000.0f)) : "");
                            } else if (iH == 1) {
                                String strJ2 = xi50Var.j(aVar);
                                if (i8 == -1 || i8 < 1) {
                                    string = "";
                                } else if (i8 == 1) {
                                    string = resources.getString(R.string.exo_track_mono);
                                } else if (i8 == 2) {
                                    string = resources.getString(R.string.exo_track_stereo);
                                } else if (i8 == 6 || i8 == 7) {
                                    string = resources.getString(R.string.exo_track_surround_5_point_1);
                                } else {
                                    string = i8 != 8 ? resources.getString(R.string.exo_track_surround) : resources.getString(R.string.exo_track_surround_7_point_1);
                                }
                                strJ = xi50Var.C(strJ2, string, i7 != -1 ? resources2.getString(R.string.exo_track_bitrate, Float.valueOf(i7 / 1000000.0f)) : "");
                            } else {
                                strJ = xi50Var.j(aVar);
                            }
                            if (strJ.isEmpty()) {
                                String str4 = aVar.d;
                                strJ = (str4 == null || str4.trim().isEmpty()) ? resources.getString(R.string.exo_track_unknown) : resources.getString(R.string.exo_track_unknown_name, str4);
                            }
                            iiq iiqVar = new iiq(lfzVar, i3, i5, strJ);
                            i4 = i11 + 1;
                            int iF = ifg.f(objArrCopyOf.length, i4);
                            if (iF > objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iF);
                            }
                            objArrCopyOf[i11] = iiqVar;
                        }
                    }
                    i5++;
                    sfgVar = sfgVar;
                    kfzVar = kfzVar;
                    i2 = 4;
                }
            }
            i3++;
            sfgVar = sfgVar;
            i2 = 4;
        }
        return sfg.r(i4, objArrCopyOf);
    }

    public final void f() {
        piq piqVar = this.b;
        byte b = piqVar.A;
        if (b == 3 || b == 2) {
            return;
        }
        piqVar.f();
        if (!piqVar.D) {
            piqVar.i(2);
        } else if (piqVar.A == 1) {
            piqVar.n.start();
        } else {
            piqVar.o.start();
        }
    }

    public final boolean g(zhq zhqVar) {
        Class cls;
        return (zhqVar == null || (cls = this.i) == null || !cls.isAssignableFrom(zhqVar.getClass())) ? false : true;
    }

    public zhq getPlayer() {
        return this.O1;
    }

    public int getRepeatToggleModes() {
        return this.Y1;
    }

    public boolean getShowShuffleButton() {
        return this.b.b(this.C);
    }

    public boolean getShowSubtitleButton() {
        return this.b.b(this.E);
    }

    public int getShowTimeoutMs() {
        return this.V1;
    }

    public boolean getShowVrButton() {
        return this.b.b(this.D);
    }

    public final boolean h(zhq zhqVar) {
        Class cls;
        return (zhqVar == null || (cls = this.f) == null || !cls.isAssignableFrom(zhqVar.getClass())) ? false : true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final boolean i() {
        piq piqVar = this.b;
        return piqVar.A == 0 && piqVar.a.k();
    }

    public final boolean j(zhq zhqVar) {
        try {
            if (h(zhqVar)) {
                Method method = this.h;
                method.getClass();
                Object objInvoke = method.invoke(zhqVar, null);
                objInvoke.getClass();
                if (((Boolean) objInvoke).booleanValue()) {
                    return true;
                }
            }
            if (g(zhqVar)) {
                Method method2 = this.k;
                method2.getClass();
                Object objInvoke2 = method2.invoke(zhqVar, null);
                objInvoke2.getClass();
                if (((Boolean) objInvoke2).booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (IllegalAccessException e) {
            e = e;
            i1f.q(e);
            return false;
        } catch (InvocationTargetException e2) {
            e = e2;
            i1f.q(e);
            return false;
        }
    }

    public final boolean k() {
        return getVisibility() == 0;
    }

    public final void l(zhq zhqVar, long j) {
        if (this.T1) {
            m2b m2bVar = (m2b) zhqVar;
            if (m2bVar.u(17) && m2bVar.u(10)) {
                avy avyVarL = m2bVar.l();
                int iO = avyVarL.o();
                int i = 0;
                while (true) {
                    long jC0 = va20.c0(avyVarL.m(i, this.Q, 0L).l);
                    if (j < jC0) {
                        break;
                    }
                    if (i == iO - 1) {
                        j = jC0;
                        break;
                    } else {
                        j -= jC0;
                        i++;
                    }
                }
                m2bVar.F(i, j, false);
            }
        } else {
            m2b m2bVar2 = (m2b) zhqVar;
            if (m2bVar2.u(5)) {
                m2bVar2.F(m2bVar2.h(), j, false);
            }
        }
        s();
    }

    public final void m() {
        q();
        p();
        t();
        v();
        x();
        r();
        w();
    }

    public final void n(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.C1 : this.D1);
    }

    public final void o(boolean z) {
        if (this.P1 == z) {
            return;
        }
        this.P1 = z;
        String str = this.N1;
        Drawable drawable = this.L1;
        String str2 = this.M1;
        Drawable drawable2 = this.K1;
        ImageView imageView = this.F;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(drawable2);
                imageView.setContentDescription(str2);
            } else {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            }
        }
        ImageView imageView2 = this.G;
        if (imageView2 == null) {
            return;
        }
        if (z) {
            imageView2.setImageDrawable(drawable2);
            imageView2.setContentDescription(str2);
        } else {
            imageView2.setImageDrawable(drawable);
            imageView2.setContentDescription(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        piq piqVar = this.b;
        piqVar.a.addOnLayoutChangeListener(piqVar.y);
        this.Q1 = true;
        if (i()) {
            piqVar.g();
        }
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        piq piqVar = this.b;
        piqVar.a.removeOnLayoutChangeListener(piqVar.y);
        this.Q1 = false;
        removeCallbacks(this.R);
        piqVar.f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.b.b;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void p() {
        boolean zU;
        boolean zU2;
        boolean zU3;
        boolean zU4;
        boolean zU5;
        long j;
        long j2;
        if (k() && this.Q1) {
            zhq zhqVar = this.O1;
            if (zhqVar != null) {
                zU = (this.R1 && b(zhqVar, this.Q)) ? ((m2b) zhqVar).u(10) : ((m2b) zhqVar).u(5);
                m2b m2bVar = (m2b) zhqVar;
                zU3 = m2bVar.u(7);
                zU4 = m2bVar.u(11);
                zU5 = m2bVar.u(12);
                zU2 = m2bVar.u(9);
            } else {
                zU = false;
                zU2 = false;
                zU3 = false;
                zU4 = false;
                zU5 = false;
            }
            Resources resources = this.c;
            View view = this.y;
            if (zU4) {
                zhq zhqVar2 = this.O1;
                if (zhqVar2 != null) {
                    m2b m2bVar2 = (m2b) zhqVar2;
                    m2bVar2.X();
                    j2 = m2bVar2.j0;
                } else {
                    j2 = 5000;
                }
                int i = (int) (j2 / 1000);
                TextView textView = this.A;
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                }
                if (view != null) {
                    view.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, i, Integer.valueOf(i)));
                }
            }
            View view2 = this.x;
            if (zU5) {
                zhq zhqVar3 = this.O1;
                if (zhqVar3 != null) {
                    m2b m2bVar3 = (m2b) zhqVar3;
                    m2bVar3.X();
                    j = m2bVar3.k0;
                } else {
                    j = AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
                }
                int i2 = (int) (j / 1000);
                TextView textView2 = this.z;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(i2));
                }
                if (view2 != null) {
                    view2.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, i2, Integer.valueOf(i2)));
                }
            }
            n(this.u, zU3);
            n(view, zU4);
            n(view2, zU5);
            n(this.v, zU2);
            zty ztyVar = this.M;
            if (ztyVar != null) {
                ((pr8) ztyVar).setEnabled(zU);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    public final void q() {
        ImageView imageView;
        boolean z;
        if (k() && this.Q1 && (imageView = this.w) != null) {
            boolean Z = va20.Z(this.O1, this.S1);
            Drawable drawable = Z ? this.S : this.T;
            int i = Z ? R.string.exo_controls_play_description : R.string.exo_controls_pause_description;
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(this.c.getString(i));
            zhq zhqVar = this.O1;
            boolean z2 = false;
            if (zhqVar != null) {
                m2b m2bVar = (m2b) zhqVar;
                int iQ = m2bVar.q();
                if (m2bVar.u(16)) {
                    avy avyVarL = m2bVar.l();
                    if ((avyVarL.p() ? null : avyVarL.m(m2bVar.h(), m2bVar.a, 0L).b) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                boolean zU = m2bVar.u(1);
                boolean z3 = iQ == 1 && m2bVar.u(2);
                boolean z4 = iQ == 4 && m2bVar.u(4);
                if (z && (zU || z3 || z4)) {
                    z2 = true;
                }
            }
            n(imageView, z2);
        }
    }

    public final void r() {
        diq diqVar;
        zhq zhqVar = this.O1;
        if (zhqVar == null) {
            return;
        }
        m2b m2bVar = (m2b) zhqVar;
        m2bVar.X();
        float f = m2bVar.n0.o.a;
        float f3 = Float.MAX_VALUE;
        int i = 0;
        int i2 = 0;
        while (true) {
            diqVar = this.o;
            float[] fArr = diqVar.c;
            if (i >= fArr.length) {
                break;
            }
            float fAbs = Math.abs(f - fArr[i]);
            if (fAbs < f3) {
                i2 = i;
                f3 = fAbs;
            }
            i++;
        }
        diqVar.d = i2;
        String str = diqVar.b[i2];
        giq giqVar = this.n;
        giqVar.c[0] = str;
        n(this.H, giqVar.a(1) || giqVar.a(0));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public final void s() {
        long jE;
        long jD;
        if (k() && this.Q1) {
            zhq zhqVar = this.O1;
            if (zhqVar != null) {
                m2b m2bVar = (m2b) zhqVar;
                if (m2bVar.u(16)) {
                    long j = this.d2;
                    m2bVar.X();
                    jE = m2bVar.e(m2bVar.n0) + j;
                    jD = m2bVar.d() + this.d2;
                } else {
                    jE = 0;
                    jD = 0;
                }
            } else {
                jE = 0;
                jD = 0;
            }
            TextView textView = this.L;
            if (textView != null && !this.U1) {
                textView.setText(va20.F(this.N, this.O, jE));
            }
            zty ztyVar = this.M;
            if (ztyVar != null) {
                pr8 pr8Var = (pr8) ztyVar;
                pr8Var.setPosition(jE);
                if (j(zhqVar)) {
                    jD = jE;
                }
                pr8Var.setBufferedPosition(jD);
            }
            vke vkeVar = this.R;
            removeCallbacks(vkeVar);
            int iQ = zhqVar == null ? 1 : ((m2b) zhqVar).q();
            if (zhqVar != null) {
                m2b m2bVar2 = (m2b) zhqVar;
                if (m2bVar2.w()) {
                    long jMin = Math.min(ztyVar != null ? ((pr8) ztyVar).getPreferredUpdateDelay() : 1000L, 1000 - (jE % 1000));
                    m2bVar2.X();
                    float f = m2bVar2.n0.o.a;
                    postDelayed(vkeVar, va20.k(f > 0.0f ? (long) (jMin / f) : 1000L, this.X1, 1000L));
                    return;
                }
            }
            if (iQ == 4 || iQ == 1) {
                return;
            }
            postDelayed(vkeVar, 1000L);
        }
    }

    public void setAnimationEnabled(boolean z) {
        this.b.D = z;
    }

    public void setMediaRouteButtonViewProvider(sm20 sm20Var) {
        View viewFindViewById = findViewById(R.id.exo_media_route_button_placeholder);
        if (viewFindViewById == null) {
            k530.f("The media route button placeholder is missing.");
            return;
        }
        if (sm20Var == null) {
            viewFindViewById.setVisibility(8);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        if (viewGroup == null) {
            k530.f("The media route button placeholder has no parent view.");
            return;
        }
        lpi lpiVarA = sm20Var.a();
        xme xmeVar = new xme();
        xmeVar.d = this;
        xmeVar.b = viewFindViewById;
        xmeVar.c = viewGroup;
        Handler handler = this.d;
        Objects.requireNonNull(handler);
        lpiVarA.k(new a6e(lpiVarA, xmeVar, (byte) 0), new de2(handler, (byte) 1));
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(ciq ciqVar) {
        boolean z = ciqVar != null;
        ImageView imageView = this.F;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z2 = ciqVar != null;
        ImageView imageView2 = this.G;
        if (imageView2 == null) {
            return;
        }
        if (z2) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void setPlayer(zhq zhqVar) {
        ln1.F(Looper.myLooper() == Looper.getMainLooper());
        ln1.w(zhqVar == null || ((m2b) zhqVar).t == Looper.getMainLooper());
        zhq zhqVar2 = this.O1;
        if (zhqVar2 == zhqVar) {
            return;
        }
        biq biqVar = this.e;
        if (zhqVar2 != null) {
            ((m2b) zhqVar2).D(biqVar);
        }
        this.O1 = zhqVar;
        if (zhqVar != null) {
            q7c q7cVar = ((m2b) zhqVar).m;
            biqVar.getClass();
            q7cVar.a(biqVar);
        }
        m();
    }

    public void setRepeatToggleModes(int i) {
        this.Y1 = i;
        zhq zhqVar = this.O1;
        if (zhqVar != null && ((m2b) zhqVar).u(15)) {
            m2b m2bVar = (m2b) this.O1;
            m2bVar.X();
            int i2 = m2bVar.H;
            if (i == 0 && i2 != 0) {
                ((m2b) this.O1).N(0);
            } else if (i == 1 && i2 == 2) {
                ((m2b) this.O1).N(1);
            } else if (i == 2 && i2 == 1) {
                ((m2b) this.O1).N(2);
            }
        }
        this.b.h(this.B, i != 0);
        t();
    }

    public void setShowFastForwardButton(boolean z) {
        this.b.h(this.x, z);
        p();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.R1 = z;
        w();
    }

    public void setShowNextButton(boolean z) {
        this.b.h(this.v, z);
        p();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.S1 = z;
        q();
    }

    public void setShowPreviousButton(boolean z) {
        this.b.h(this.u, z);
        p();
    }

    public void setShowRewindButton(boolean z) {
        this.b.h(this.y, z);
        p();
    }

    public void setShowShuffleButton(boolean z) {
        this.b.h(this.C, z);
        v();
    }

    public void setShowSubtitleButton(boolean z) {
        this.b.h(this.E, z);
    }

    public void setShowTimeoutMs(int i) {
        this.V1 = i;
        if (i()) {
            this.b.g();
        }
    }

    public void setShowVrButton(boolean z) {
        this.b.h(this.D, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.X1 = va20.j(i, 16, 1000);
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        this.W1 = z;
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.D;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            n(imageView, onClickListener != null);
        }
    }

    public final void t() {
        ImageView imageView;
        if (k() && this.Q1 && (imageView = this.B) != null) {
            if (this.Y1 == 0) {
                n(imageView, false);
                return;
            }
            zhq zhqVar = this.O1;
            String str = this.i1;
            Drawable drawable = this.U;
            if (zhqVar != null) {
                m2b m2bVar = (m2b) zhqVar;
                if (m2bVar.u(15)) {
                    n(imageView, true);
                    m2bVar.X();
                    int i = m2bVar.H;
                    if (i == 0) {
                        imageView.setImageDrawable(drawable);
                        imageView.setContentDescription(str);
                        return;
                    } else if (i == 1) {
                        imageView.setImageDrawable(this.V);
                        imageView.setContentDescription(this.y1);
                        return;
                    } else {
                        if (i != 2) {
                            return;
                        }
                        imageView.setImageDrawable(this.W);
                        imageView.setContentDescription(this.z1);
                        return;
                    }
                }
            }
            n(imageView, false);
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(str);
        }
    }

    public final void u() {
        RecyclerView recyclerView = this.m;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i = this.t;
        int iMin = Math.min(recyclerView.getMeasuredWidth(), width - (i * 2));
        PopupWindow popupWindow = this.s;
        popupWindow.setWidth(iMin);
        popupWindow.setHeight(Math.min(getHeight() - (i * 2), recyclerView.getMeasuredHeight()));
    }

    public final void v() {
        ImageView imageView;
        if (k() && this.Q1 && (imageView = this.C) != null) {
            zhq zhqVar = this.O1;
            if (!this.b.b(imageView)) {
                n(imageView, false);
                return;
            }
            String str = this.F1;
            Drawable drawable = this.B1;
            if (zhqVar != null) {
                m2b m2bVar = (m2b) zhqVar;
                if (m2bVar.u(14)) {
                    n(imageView, true);
                    m2bVar.X();
                    if (m2bVar.I) {
                        drawable = this.A1;
                    }
                    imageView.setImageDrawable(drawable);
                    m2bVar.X();
                    if (m2bVar.I) {
                        str = this.E1;
                    }
                    imageView.setContentDescription(str);
                    return;
                }
            }
            n(imageView, false);
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, suy] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r24v9 */
    /* JADX WARN: Type inference failed for: r2v11, types: [avy] */
    /* JADX WARN: Type inference failed for: r2v13, types: [avy] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    /* JADX WARN: Type inference failed for: r5v16, types: [so] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void w() {
        boolean z;
        long j;
        long jQ;
        int i;
        long jC0;
        ?? r24;
        boolean z2;
        boolean[] zArr;
        boolean z3;
        ?? r25;
        zhq zhqVar = this.O1;
        if (zhqVar == null) {
            return;
        }
        boolean z4 = this.R1;
        tuy tuyVar = this.Q;
        boolean z5 = false;
        boolean z6 = true;
        this.T1 = z4 && b(zhqVar, tuyVar);
        long j2 = 0;
        this.d2 = 0L;
        m2b m2bVar = (m2b) zhqVar;
        avy avyVarL = m2bVar.u(17) ? m2bVar.l() : avy.a;
        if (avyVarL.p()) {
            z = true;
            if (m2bVar.u(16)) {
                avy avyVarL2 = m2bVar.l();
                if (avyVarL2.p()) {
                    jC0 = -9223372036854775807L;
                    j = 0;
                } else {
                    j = 0;
                    jC0 = va20.c0(avyVarL2.m(m2bVar.h(), m2bVar.a, 0L).l);
                }
                if (jC0 != -9223372036854775807L) {
                    jQ = va20.Q(jC0);
                }
                i = 0;
            } else {
                j = 0;
            }
            jQ = j;
            i = 0;
        } else {
            int iH = m2bVar.h();
            boolean z7 = this.T1;
            int i2 = z7 ? 0 : iH;
            int iO = z7 ? avyVarL.o() - 1 : iH;
            i = 0;
            long j3 = 0;
            ?? r2 = avyVarL;
            while (i2 <= iO) {
                long j4 = -9223372036854775807L;
                if (i2 == iH) {
                    this.d2 = va20.c0(j3);
                }
                r2.n(i2, tuyVar);
                if (tuyVar.l == -9223372036854775807L) {
                    ln1.F(this.T1 ^ z6);
                    break;
                }
                int i3 = tuyVar.m;
                ?? r3 = r2;
                boolean z8 = z5;
                while (i3 <= tuyVar.n) {
                    ?? r10 = this.P;
                    r3.f(i3, r10, z8);
                    r10.getClass();
                    long j5 = j4;
                    int i4 = so.c.a;
                    ?? r4 = r3;
                    for (?? r5 = z8; r5 < i4; r5++) {
                        r10.d(r5);
                        long j6 = j2;
                        long j7 = r10.e;
                        if (j7 >= j6) {
                            long[] jArr = this.Z1;
                            if (i == jArr.length) {
                                int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                this.Z1 = Arrays.copyOf(jArr, length);
                                this.a2 = Arrays.copyOf(this.a2, length);
                            }
                            this.Z1[i] = va20.c0(j7 + j3);
                            boolean[] zArr2 = this.a2;
                            qo qoVarA = so.c.a(r5);
                            int i5 = qoVarA.a;
                            if (i5 == -1) {
                                zArr = zArr2;
                                r25 = r4;
                                z2 = true;
                            } else {
                                int i6 = 0;
                                ?? r6 = r4;
                                while (true) {
                                    if (i6 >= i5) {
                                        zArr = zArr2;
                                        r24 = r6;
                                        z2 = true;
                                        z3 = false;
                                        break;
                                    }
                                    zArr = zArr2;
                                    int i7 = qoVarA.d[i6];
                                    r25 = r6;
                                    z2 = true;
                                    if (i7 != 0 && i7 != 1) {
                                        i6++;
                                        zArr2 = zArr;
                                        r6 = r25;
                                    }
                                }
                                zArr[i] = z3 ^ z2;
                                i++;
                            }
                            z3 = z2;
                            r24 = r25;
                            zArr[i] = z3 ^ z2;
                            i++;
                        } else {
                            r24 = r4;
                            z2 = z6;
                        }
                        z6 = z2;
                        j2 = j6;
                        iH = iH;
                        r4 = r24;
                    }
                    i3++;
                    j4 = j5;
                    r3 = r4;
                    z8 = false;
                }
                j3 += tuyVar.l;
                i2++;
                z6 = z6;
                r2 = r3;
                z5 = false;
            }
            z = z6;
            jQ = j3;
        }
        long jC1 = va20.c0(jQ);
        TextView textView = this.K;
        if (textView != null) {
            textView.setText(va20.F(this.N, this.O, jC1));
        }
        zty ztyVar = this.M;
        if (ztyVar != null) {
            pr8 pr8Var = (pr8) ztyVar;
            pr8Var.setDuration(jC1);
            long[] jArr2 = this.b2;
            int length2 = jArr2.length;
            int i8 = i + length2;
            long[] jArr3 = this.Z1;
            if (i8 > jArr3.length) {
                this.Z1 = Arrays.copyOf(jArr3, i8);
                this.a2 = Arrays.copyOf(this.a2, i8);
            }
            System.arraycopy(jArr2, 0, this.Z1, i, length2);
            System.arraycopy(this.c2, 0, this.a2, i, length2);
            long[] jArr4 = this.Z1;
            boolean[] zArr3 = this.a2;
            if (i8 != 0 && (jArr4 == null || zArr3 == null)) {
                z = false;
            }
            ln1.w(z);
            pr8Var.N = i8;
            pr8Var.O = jArr4;
            pr8Var.P = zArr3;
            pr8Var.e();
        }
        s();
    }

    public final void x() {
        aiq aiqVar = this.p;
        aiqVar.getClass();
        List list = Collections.EMPTY_LIST;
        aiqVar.b = list;
        aiq aiqVar2 = this.q;
        aiqVar2.getClass();
        aiqVar2.b = list;
        zhq zhqVar = this.O1;
        ImageView imageView = this.E;
        if (zhqVar != null && ((m2b) zhqVar).u(30) && ((m2b) this.O1).u(29)) {
            lfz lfzVarM = ((m2b) this.O1).m();
            cqs cqsVarE = e(lfzVarM, 1);
            aiqVar2.b = cqsVarE;
            kiq kiqVar = aiqVar2.e;
            zhq zhqVar2 = kiqVar.O1;
            giq giqVar = kiqVar.n;
            zhqVar2.getClass();
            yez yezVarT = ((m2b) zhqVar2).t();
            if (cqsVarE.isEmpty()) {
                giqVar.c[1] = kiqVar.getResources().getString(R.string.exo_track_selection_none);
            } else if (aiqVar2.p(yezVarT)) {
                for (int i = 0; i < cqsVarE.e; i++) {
                    iiq iiqVar = (iiq) cqsVarE.get(i);
                    if (iiqVar.a.e[iiqVar.b]) {
                        giqVar.c[1] = iiqVar.c;
                        break;
                    }
                }
            } else {
                giqVar.c[1] = kiqVar.getResources().getString(R.string.exo_track_selection_auto);
            }
            if (this.b.b(imageView)) {
                aiqVar.q(e(lfzVarM, 3));
            } else {
                ofg ofgVar = sfg.c;
                aiqVar.q(cqs.f);
            }
        }
        n(imageView, aiqVar.getItemCount() > 0);
        giq giqVar2 = this.n;
        n(this.H, giqVar2.a(1) || giqVar2.a(0));
    }

    public void setProgressUpdateListener(eiq eiqVar) {
    }
}
