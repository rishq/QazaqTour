package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.alltrails.R;
import defpackage.alj;
import defpackage.cmj;
import defpackage.cqd;
import defpackage.d43;
import defpackage.elj;
import defpackage.em5;
import defpackage.evr;
import defpackage.fmj;
import defpackage.fnh;
import defpackage.glj;
import defpackage.gmj;
import defpackage.h82;
import defpackage.hmj;
import defpackage.ivp;
import defpackage.jlj;
import defpackage.jmj;
import defpackage.k530;
import defpackage.lmj;
import defpackage.qhh;
import defpackage.rlj;
import defpackage.rr4;
import defpackage.rt60;
import defpackage.s1t;
import defpackage.s39;
import defpackage.szr;
import defpackage.t4l;
import defpackage.u;
import defpackage.uag;
import defpackage.vbw;
import defpackage.ve;
import defpackage.vke;
import defpackage.wjy;
import defpackage.xkj;
import defpackage.xlj;
import defpackage.ylj;
import defpackage.zkj;
import defpackage.zt9;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final xkj r = new xkj();
    public final alj e;
    public final alj f;
    public fmj g;
    public int h;
    public final ylj i;
    public String j;
    public int k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final HashSet o;
    public final HashSet p;
    public jmj q;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String b;
        public int c;
        public float d;
        public boolean e;
        public String f;
        public int g;
        public int h;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.b = parcel.readString();
                savedState.d = parcel.readFloat();
                savedState.e = parcel.readInt() == 1;
                savedState.f = parcel.readString();
                savedState.g = parcel.readInt();
                savedState.h = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.b);
            parcel.writeFloat(this.d);
            parcel.writeInt(this.e ? 1 : 0);
            parcel.writeString(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.e = new alj(this, (byte) 1);
        this.f = new alj(this, (byte) 0);
        this.h = 0;
        this.i = new ylj();
        this.l = false;
        this.m = false;
        this.n = true;
        this.o = new HashSet();
        this.p = new HashSet();
        b(null);
    }

    private void setCompositionTask(jmj jmjVar) {
        hmj hmjVar = jmjVar.d;
        ylj yljVar = this.i;
        if (hmjVar != null && yljVar == getDrawable() && yljVar.b == hmjVar.a) {
            return;
        }
        this.o.add(zkj.SET_ANIMATION);
        this.i.d();
        a();
        jmjVar.b(this.e);
        jmjVar.a(this.f);
        this.q = jmjVar;
    }

    public final void a() {
        jmj jmjVar = this.q;
        if (jmjVar != null) {
            alj aljVar = this.e;
            synchronized (jmjVar) {
                jmjVar.a.remove(aljVar);
            }
            jmj jmjVar2 = this.q;
            alj aljVar2 = this.f;
            synchronized (jmjVar2) {
                jmjVar2.b.remove(aljVar2);
            }
        }
    }

    public final void b(AttributeSet attributeSet) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, evr.a, R.attr.lottieAnimationViewStyle, 0);
        this.n = typedArrayObtainStyledAttributes.getBoolean(4, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(21);
        if (zHasValue && zHasValue2) {
            k530.l("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            return;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(16, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(11);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(21)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            this.m = true;
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(14, false);
        ylj yljVar = this.i;
        if (z) {
            yljVar.c.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(19)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(19, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(18, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(20, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(6, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(5, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(8));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(13));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(15);
        float f = typedArrayObtainStyledAttributes.getFloat(15, 0.0f);
        if (zHasValue4) {
            this.o.add(zkj.SET_PROGRESS);
        }
        yljVar.w(f);
        boolean zO = yljVar.n.o(cmj.MergePathsApi19, typedArrayObtainStyledAttributes.getBoolean(9, false));
        if (yljVar.b != null && zO) {
            yljVar.c();
        }
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(0, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(1, true));
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            yljVar.a(new qhh("**"), gmj.I, new s39(new vbw(szr.v(typedArrayObtainStyledAttributes.getResourceId(7, -1), getContext()).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            s1t s1tVar = s1t.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(17, s1tVar.ordinal());
            if (iOrdinal >= s1t.values().length) {
                iOrdinal = s1tVar.ordinal();
            }
            setRenderMode(s1t.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            h82 h82Var = h82.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(2, h82Var.ordinal());
            if (iOrdinal2 >= s1t.values().length) {
                iOrdinal2 = h82Var.ordinal();
            }
            setAsyncUpdates(h82.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(12, false));
        if (typedArrayObtainStyledAttributes.hasValue(22)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(22, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public h82 getAsyncUpdates() {
        h82 h82Var = this.i.N;
        return h82Var != null ? h82Var : fnh.a;
    }

    public boolean getAsyncUpdatesEnabled() {
        h82 h82Var = this.i.N;
        if (h82Var == null) {
            h82Var = fnh.a;
        }
        return h82Var == h82.ENABLED;
    }

    public boolean getClipTextToBoundingBox() {
        return this.i.w;
    }

    public boolean getClipToCompositionBounds() {
        return this.i.p;
    }

    public elj getComposition() {
        Drawable drawable = getDrawable();
        ylj yljVar = this.i;
        if (drawable == yljVar) {
            return yljVar.b;
        }
        return null;
    }

    public long getDuration() {
        elj composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.i.c.i;
    }

    public String getImageAssetsFolder() {
        return this.i.j;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.i.o;
    }

    public float getMaxFrame() {
        return this.i.c.b();
    }

    public float getMinFrame() {
        return this.i.c.c();
    }

    public ivp getPerformanceTracker() {
        elj eljVar = this.i.b;
        if (eljVar != null) {
            return eljVar.a;
        }
        return null;
    }

    public float getProgress() {
        return this.i.c.a();
    }

    public s1t getRenderMode() {
        return this.i.y ? s1t.SOFTWARE : s1t.HARDWARE;
    }

    public int getRepeatCount() {
        return this.i.c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.i.c.getRepeatMode();
    }

    public float getSpeed() {
        return this.i.c.e;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof ylj) {
            if ((((ylj) drawable).y ? s1t.SOFTWARE : s1t.HARDWARE) == s1t.SOFTWARE) {
                this.i.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        ylj yljVar = this.i;
        if (drawable2 == yljVar) {
            super.invalidateDrawable(yljVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.m) {
            return;
        }
        this.i.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.j = savedState.b;
        zkj zkjVar = zkj.SET_ANIMATION;
        HashSet hashSet = this.o;
        if (!hashSet.contains(zkjVar) && !TextUtils.isEmpty(this.j)) {
            setAnimation(this.j);
        }
        this.k = savedState.c;
        if (!hashSet.contains(zkjVar) && (i = this.k) != 0) {
            setAnimation(i);
        }
        boolean zContains = hashSet.contains(zkj.SET_PROGRESS);
        ylj yljVar = this.i;
        if (!zContains) {
            yljVar.w(savedState.d);
        }
        zkj zkjVar2 = zkj.PLAY_OPTION;
        if (!hashSet.contains(zkjVar2) && savedState.e) {
            hashSet.add(zkjVar2);
            yljVar.m();
        }
        if (!hashSet.contains(zkj.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f);
        }
        if (!hashSet.contains(zkj.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.g);
        }
        if (hashSet.contains(zkj.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.h);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.b = this.j;
        savedState.c = this.k;
        ylj yljVar = this.i;
        lmj lmjVar = yljVar.c;
        lmj lmjVar2 = yljVar.c;
        savedState.d = lmjVar.a();
        if (yljVar.isVisible()) {
            z = lmjVar2.n;
        } else {
            xlj xljVar = yljVar.g;
            z = xljVar == xlj.PLAY || xljVar == xlj.RESUME;
        }
        savedState.e = z;
        savedState.f = yljVar.j;
        savedState.g = lmjVar2.getRepeatMode();
        savedState.h = lmjVar2.getRepeatCount();
        return savedState;
    }

    public void setAnimation(String str) {
        jmj jmjVarA;
        this.j = str;
        this.k = 0;
        byte b = 1;
        if (isInEditMode()) {
            jmjVarA = new jmj(new d43(this, str, (byte) 2), true);
        } else {
            String str2 = null;
            if (this.n) {
                Context context = getContext();
                HashMap map = jlj.a;
                String strL = rr4.l("asset_", str);
                jmjVarA = jlj.a(strL, new glj(context.getApplicationContext(), str, strL, b), null);
            } else {
                Context context2 = getContext();
                HashMap map2 = jlj.a;
                jmjVarA = jlj.a(null, new glj(context2.getApplicationContext(), str, str2, b), null);
            }
        }
        setCompositionTask(jmjVarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(jlj.a(null, new ve(byteArrayInputStream, (byte) 8), new vke(byteArrayInputStream, (byte) 9)));
    }

    public void setAnimationFromUrl(String str) {
        jmj jmjVarA;
        byte b = 0;
        String str2 = null;
        if (this.n) {
            Context context = getContext();
            HashMap map = jlj.a;
            String strL = rr4.l("url_", str);
            jmjVarA = jlj.a(strL, new glj(context, str, strL, b), null);
        } else {
            jmjVarA = jlj.a(null, new glj(getContext(), str, str2, b), null);
        }
        setCompositionTask(jmjVarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.i.u = z;
    }

    public void setApplyingShadowToLayersEnabled(boolean z) {
        this.i.v = z;
    }

    public void setAsyncUpdates(h82 h82Var) {
        this.i.N = h82Var;
    }

    public void setCacheComposition(boolean z) {
        this.n = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        ylj yljVar = this.i;
        if (z != yljVar.w) {
            yljVar.w = z;
            yljVar.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        ylj yljVar = this.i;
        if (z != yljVar.p) {
            yljVar.p = z;
            em5 em5Var = yljVar.q;
            if (em5Var != null) {
                em5Var.L = z;
            }
            yljVar.invalidateSelf();
        }
    }

    public void setComposition(elj eljVar) {
        h82 h82Var = fnh.a;
        ylj yljVar = this.i;
        yljVar.setCallback(this);
        this.l = true;
        boolean zP = yljVar.p(eljVar);
        if (this.m) {
            yljVar.m();
        }
        this.l = false;
        if (getDrawable() != yljVar || zP) {
            if (!zP) {
                boolean zJ = yljVar.j();
                setImageDrawable(null);
                setImageDrawable(yljVar);
                if (zJ) {
                    yljVar.o();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.p.iterator();
            if (it.hasNext()) {
                throw u.e(it);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        ylj yljVar = this.i;
        yljVar.m = str;
        zt9 zt9VarI = yljVar.i();
        if (zt9VarI != null) {
            zt9VarI.Q(str);
        }
    }

    public void setFailureListener(fmj fmjVar) {
        this.g = fmjVar;
    }

    public void setFallbackResource(int i) {
        this.h = i;
    }

    public void setFontAssetDelegate(cqd cqdVar) {
        zt9 zt9Var = this.i.k;
    }

    public void setFontMap(Map<String, Typeface> map) {
        ylj yljVar = this.i;
        if (map == yljVar.l) {
            return;
        }
        yljVar.l = map;
        yljVar.invalidateSelf();
    }

    public void setFrame(int i) {
        this.i.q(i);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.i.e = z;
    }

    public void setImageAssetDelegate(uag uagVar) {
        rt60 rt60Var = this.i.i;
    }

    public void setImageAssetsFolder(String str) {
        this.i.j = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.k = 0;
        this.j = null;
        a();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.k = 0;
        this.j = null;
        a();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        this.k = 0;
        this.j = null;
        a();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.i.o = z;
    }

    public void setMaxFrame(int i) {
        this.i.r(i);
    }

    public void setMaxProgress(float f) {
        ylj yljVar = this.i;
        elj eljVar = yljVar.b;
        if (eljVar == null) {
            yljVar.h.add(new rlj(yljVar, f, (byte) 0));
            return;
        }
        lmj lmjVar = yljVar.c;
        lmjVar.i(lmjVar.k, t4l.f(eljVar.l, eljVar.m, f));
    }

    public void setMinAndMaxFrame(String str) {
        this.i.t(str);
    }

    public void setMinFrame(int i) {
        this.i.u(i);
    }

    public void setMinProgress(float f) {
        ylj yljVar = this.i;
        elj eljVar = yljVar.b;
        if (eljVar == null) {
            yljVar.h.add(new rlj(yljVar, f, (byte) 1));
        } else {
            yljVar.u((int) t4l.f(eljVar.l, eljVar.m, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        ylj yljVar = this.i;
        if (yljVar.t == z) {
            return;
        }
        yljVar.t = z;
        em5 em5Var = yljVar.q;
        if (em5Var != null) {
            em5Var.o(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        ylj yljVar = this.i;
        yljVar.s = z;
        elj eljVar = yljVar.b;
        if (eljVar != null) {
            eljVar.a.a = z;
        }
    }

    public void setProgress(float f) {
        this.o.add(zkj.SET_PROGRESS);
        this.i.w(f);
    }

    public void setRenderMode(s1t s1tVar) {
        ylj yljVar = this.i;
        yljVar.x = s1tVar;
        yljVar.e();
    }

    public void setRepeatCount(int i) {
        this.o.add(zkj.SET_REPEAT_COUNT);
        this.i.c.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.o.add(zkj.SET_REPEAT_MODE);
        this.i.c.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.i.f = z;
    }

    public void setSpeed(float f) {
        this.i.c.e = f;
    }

    public void setTextDelegate(wjy wjyVar) {
        this.i.getClass();
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.i.c.o = z;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        ylj yljVar;
        if (!this.l && drawable == (yljVar = this.i) && yljVar.j()) {
            this.m = false;
            yljVar.l();
        } else if (!this.l && (drawable instanceof ylj)) {
            ylj yljVar2 = (ylj) drawable;
            if (yljVar2.j()) {
                yljVar2.l();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.i.s(str);
    }

    public void setMinFrame(String str) {
        this.i.v(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new alj(this, (byte) 1);
        this.f = new alj(this, (byte) 0);
        this.h = 0;
        this.i = new ylj();
        this.l = false;
        this.m = false;
        this.n = true;
        this.o = new HashSet();
        this.p = new HashSet();
        b(attributeSet);
    }

    public void setAnimation(final int i) {
        jmj jmjVarF;
        this.k = i;
        this.j = null;
        if (isInEditMode()) {
            jmjVarF = new jmj(new Callable() { // from class: ykj
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    xkj xkjVar = LottieAnimationView.r;
                    LottieAnimationView lottieAnimationView = this.b;
                    boolean z = lottieAnimationView.n;
                    int i2 = i;
                    if (!z) {
                        return jlj.g(lottieAnimationView.getContext(), i2, null);
                    }
                    Context context = lottieAnimationView.getContext();
                    return jlj.g(context, i2, jlj.l(i2, context));
                }
            }, true);
        } else if (this.n) {
            Context context = getContext();
            jmjVarF = jlj.f(context, i, jlj.l(i, context));
        } else {
            jmjVarF = jlj.f(getContext(), i, null);
        }
        setCompositionTask(jmjVarF);
    }
}
