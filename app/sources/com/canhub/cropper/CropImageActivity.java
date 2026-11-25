package com.canhub.cropper;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.alltrails.R;
import com.canhub.cropper.CropImageActivity;
import com.canhub.cropper.CropImageView;
import defpackage.c31;
import defpackage.c5q;
import defpackage.cx6;
import defpackage.dx6;
import defpackage.ei;
import defpackage.ft4;
import defpackage.ge3;
import defpackage.gp;
import defpackage.gw;
import defpackage.h4o;
import defpackage.hc3;
import defpackage.iz4;
import defpackage.k530;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.n030;
import defpackage.nw6;
import defpackage.nx;
import defpackage.ow6;
import defpackage.pi9;
import defpackage.rx;
import defpackage.szr;
import defpackage.ta20;
import defpackage.tw6;
import defpackage.uj;
import defpackage.wj;
import defpackage.xb;
import defpackage.yj;
import defpackage.yw6;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class CropImageActivity extends mk1 implements cx6, yw6 {
    public static final /* synthetic */ int j = 0;
    public Uri c;
    public CropImageOptions d;
    public CropImageView e;
    public ei f;
    public Uri g;
    public final yj h;
    public final yj i;

    public CropImageActivity() {
        final byte b = 0;
        yj yjVarRegisterForActivityResult = registerForActivityResult(new wj((byte) 0), new uj(this) { // from class: mw6
            public final /* synthetic */ CropImageActivity c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b2 = b;
                CropImageActivity cropImageActivity = this.c;
                switch (b2) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i = CropImageActivity.j;
                        if (uri != null) {
                            cropImageActivity.c = uri;
                            CropImageView cropImageView = cropImageActivity.e;
                            if (cropImageView != null) {
                                cropImageView.setImageUriAsync(uri);
                            }
                        } else {
                            cropImageActivity.u();
                        }
                        break;
                    default:
                        Boolean bool = (Boolean) obj;
                        int i2 = CropImageActivity.j;
                        bool.getClass();
                        if (!bool.booleanValue()) {
                            cropImageActivity.u();
                        } else {
                            Uri uri2 = cropImageActivity.g;
                            if (uri2 != null) {
                                cropImageActivity.c = uri2;
                                CropImageView cropImageView2 = cropImageActivity.e;
                                if (cropImageView2 != null) {
                                    cropImageView2.setImageUriAsync(uri2);
                                }
                            } else {
                                cropImageActivity.u();
                            }
                        }
                        break;
                }
            }
        });
        yjVarRegisterForActivityResult.getClass();
        this.h = yjVarRegisterForActivityResult;
        final byte b2 = 1;
        yj yjVarRegisterForActivityResult2 = registerForActivityResult(new wj((byte) 3), new uj(this) { // from class: mw6
            public final /* synthetic */ CropImageActivity c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b3 = b2;
                CropImageActivity cropImageActivity = this.c;
                switch (b3) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i = CropImageActivity.j;
                        if (uri != null) {
                            cropImageActivity.c = uri;
                            CropImageView cropImageView = cropImageActivity.e;
                            if (cropImageView != null) {
                                cropImageView.setImageUriAsync(uri);
                            }
                        } else {
                            cropImageActivity.u();
                        }
                        break;
                    default:
                        Boolean bool = (Boolean) obj;
                        int i2 = CropImageActivity.j;
                        bool.getClass();
                        if (!bool.booleanValue()) {
                            cropImageActivity.u();
                        } else {
                            Uri uri2 = cropImageActivity.g;
                            if (uri2 != null) {
                                cropImageActivity.c = uri2;
                                CropImageView cropImageView2 = cropImageActivity.e;
                                if (cropImageView2 != null) {
                                    cropImageView2.setImageUriAsync(uri2);
                                }
                            } else {
                                cropImageActivity.u();
                            }
                        }
                        break;
                }
            }
        });
        yjVarRegisterForActivityResult2.getClass();
        this.i = yjVarRegisterForActivityResult2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    public static void v(Menu menu, int i, int i2) {
        Drawable icon;
        ColorFilter porterDuffColorFilter;
        menu.getClass();
        MenuItem menuItemFindItem = menu.findItem(i);
        if (menuItemFindItem == null || (icon = menuItemFindItem.getIcon()) == null) {
            return;
        }
        try {
            icon.mutate();
            ge3 ge3Var = ge3.SRC_ATOP;
            if (Build.VERSION.SDK_INT >= 29) {
                Object objG = c31.g(ge3Var);
                if (objG != null) {
                    porterDuffColorFilter = c31.a(i2, objG);
                } else {
                    porterDuffColorFilter = null;
                }
            } else {
                PorterDuff.Mode modeF = c5q.F(ge3Var);
                if (modeF != null) {
                    porterDuffColorFilter = new PorterDuffColorFilter(i2, modeF);
                } else {
                    porterDuffColorFilter = null;
                }
            }
            icon.setColorFilter(porterDuffColorFilter);
            menuItemFindItem.setIcon(icon);
        } catch (Exception e) {
            Log.w("AIC", "Failed to update menu item color", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        Uri uri;
        CropImageOptions cropImageOptions;
        Uri uri2;
        Uri uriN;
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.crop_image_activity, (ViewGroup) null, false);
        if (viewInflate == null) {
            k530.j("rootView");
            return;
        }
        View view = (CropImageView) viewInflate;
        this.f = new ei(view, view, (byte) 1);
        setContentView(view);
        ei eiVar = this.f;
        if (eiVar == null) {
            Intrinsics.l("binding");
            throw null;
        }
        this.e = (CropImageView) eiVar.c;
        Bundle bundleExtra = getIntent().getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE");
        if (bundleExtra != null) {
            Parcelable parcelable = bundleExtra.getParcelable("CROP_IMAGE_EXTRA_SOURCE");
            if (!(parcelable instanceof Uri)) {
                parcelable = null;
            }
            uri = (Uri) parcelable;
        } else {
            uri = null;
        }
        this.c = uri;
        if (bundleExtra != null) {
            Parcelable parcelable2 = bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
            if (!(parcelable2 instanceof CropImageOptions)) {
                parcelable2 = null;
            }
            cropImageOptions = (CropImageOptions) parcelable2;
            if (cropImageOptions == null) {
                cropImageOptions = new CropImageOptions(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1);
            }
        } else {
            cropImageOptions = new CropImageOptions(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1);
        }
        this.d = cropImageOptions;
        if (bundle == null) {
            Uri uri3 = this.c;
            if (uri3 == null || uri3.equals(Uri.EMPTY)) {
                CropImageOptions cropImageOptions2 = this.d;
                if (cropImageOptions2 == null) {
                    Intrinsics.l("cropImageOptions");
                    throw null;
                }
                boolean z = cropImageOptions2.c;
                if (cropImageOptions2.E1) {
                    tw6 tw6Var = new tw6(this, new n030((Object) this));
                    CropImageOptions cropImageOptions3 = this.d;
                    if (cropImageOptions3 == null) {
                        Intrinsics.l("cropImageOptions");
                        throw null;
                    }
                    boolean z2 = cropImageOptions3.c;
                    String str = cropImageOptions3.F1;
                    if (str != null) {
                        if (StringsKt.T(str)) {
                            str = null;
                        }
                        if (str != null) {
                            tw6Var.c = str;
                        }
                    }
                    List list = cropImageOptions3.G1;
                    if (list != null) {
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list != null) {
                            tw6Var.d = list;
                        }
                    }
                    if (z2) {
                        File fileCreateTempFile = File.createTempFile("tmp_image_file", ".png", getCacheDir());
                        fileCreateTempFile.createNewFile();
                        fileCreateTempFile.deleteOnExit();
                        uriN = ta20.N(this, fileCreateTempFile);
                    } else {
                        uriN = null;
                    }
                    tw6Var.b(z2, cropImageOptions3.b, uriN);
                } else {
                    boolean z3 = cropImageOptions2.b;
                    if (z3 && z) {
                        ft4 ft4Var = new ft4(1, this, CropImageActivity.class, "openSource", "openSource(Lcom/canhub/cropper/CropImageActivity$Source;)V", 0, (byte) 16);
                        rx rxVar = new rx(this);
                        nx nxVar = rxVar.a;
                        nxVar.m = false;
                        nxVar.n = new nw6(this, (byte) 0);
                        rxVar.i(R.string.pick_image_chooser_title);
                        String[] strArr = {getString(R.string.pick_image_camera), getString(R.string.pick_image_gallery)};
                        ow6 ow6Var = new ow6(ft4Var, (byte) 0);
                        nxVar.o = strArr;
                        nxVar.q = ow6Var;
                        rxVar.j();
                    } else if (z3) {
                        this.h.a("image/*", null);
                    } else if (z) {
                        File fileCreateTempFile2 = File.createTempFile("tmp_image_file", ".png", getCacheDir());
                        fileCreateTempFile2.createNewFile();
                        fileCreateTempFile2.deleteOnExit();
                        Uri uriN2 = ta20.N(this, fileCreateTempFile2);
                        this.g = uriN2;
                        this.i.a(uriN2, null);
                    } else {
                        finish();
                    }
                }
            } else {
                CropImageView cropImageView = this.e;
                if (cropImageView != null) {
                    cropImageView.setImageUriAsync(this.c);
                }
            }
        } else {
            String string = bundle.getString("bundle_key_tmp_uri");
            if (string != null) {
                uri2 = Uri.parse(string);
                uri2.getClass();
            } else {
                uri2 = null;
            }
            this.g = uri2;
        }
        CropImageOptions cropImageOptions4 = this.d;
        if (cropImageOptions4 == null) {
            Intrinsics.l("cropImageOptions");
            throw null;
        }
        int i = cropImageOptions4.K1;
        ei eiVar2 = this.f;
        if (eiVar2 == null) {
            Intrinsics.l("binding");
            throw null;
        }
        ((CropImageView) eiVar2.b).setBackgroundColor(i);
        xb supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            CropImageOptions cropImageOptions5 = this.d;
            if (cropImageOptions5 == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            CharSequence charSequence = cropImageOptions5.M;
            if (charSequence.length() == 0) {
                charSequence = "";
            }
            setTitle(charSequence);
            supportActionBar.q(true);
            CropImageOptions cropImageOptions6 = this.d;
            if (cropImageOptions6 == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            Integer num = cropImageOptions6.L1;
            if (num != null) {
                supportActionBar.o(new ColorDrawable(num.intValue()));
            }
            CropImageOptions cropImageOptions7 = this.d;
            if (cropImageOptions7 == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            Integer num2 = cropImageOptions7.M1;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                SpannableString spannableString = new SpannableString(getTitle());
                spannableString.setSpan(new ForegroundColorSpan(iIntValue), 0, spannableString.length(), 33);
                setTitle(spannableString);
            }
            CropImageOptions cropImageOptions8 = this.d;
            if (cropImageOptions8 == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            Integer num3 = cropImageOptions8.N1;
            if (num3 != null) {
                int iIntValue2 = num3.intValue();
                try {
                    Drawable drawable = getDrawable(R.drawable.ic_arrow_back_24);
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(iIntValue2, PorterDuff.Mode.SRC_ATOP));
                    }
                    supportActionBar.u(drawable);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        h4o onBackPressedDispatcher = getOnBackPressedDispatcher();
        onBackPressedDispatcher.getClass();
        szr.f(onBackPressedDispatcher, null, new gp(this, (byte) 14), 3);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Drawable drawable;
        menu.getClass();
        CropImageOptions cropImageOptions = this.d;
        if (cropImageOptions == null) {
            Intrinsics.l("cropImageOptions");
            throw null;
        }
        if (!cropImageOptions.D1) {
            getMenuInflater().inflate(R.menu.crop_image_menu, menu);
            CropImageOptions cropImageOptions2 = this.d;
            if (cropImageOptions2 == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            if (!cropImageOptions2.Y) {
                menu.removeItem(R.id.ic_rotate_left_24);
                menu.removeItem(R.id.ic_rotate_right_24);
            } else if (cropImageOptions2.i1) {
                menu.findItem(R.id.ic_rotate_left_24).setVisible(true);
            }
            CropImageOptions cropImageOptions3 = this.d;
            if (cropImageOptions3 == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            if (!cropImageOptions3.Z) {
                menu.removeItem(R.id.ic_flip_24);
            }
            CropImageOptions cropImageOptions4 = this.d;
            if (cropImageOptions4 == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            if (cropImageOptions4.B1 != null) {
                MenuItem menuItemFindItem = menu.findItem(R.id.crop_image_menu_crop);
                CropImageOptions cropImageOptions5 = this.d;
                if (cropImageOptions5 == null) {
                    Intrinsics.l("cropImageOptions");
                    throw null;
                }
                menuItemFindItem.setTitle(cropImageOptions5.B1);
            }
            try {
                CropImageOptions cropImageOptions6 = this.d;
                if (cropImageOptions6 == null) {
                    Intrinsics.l("cropImageOptions");
                    throw null;
                }
                int i = cropImageOptions6.C1;
                if (i != 0) {
                    drawable = getDrawable(i);
                    try {
                        menu.findItem(R.id.crop_image_menu_crop).setIcon(drawable);
                    } catch (Exception e) {
                        e = e;
                        Log.w("AIC", "Failed to read menu crop drawable", e);
                    }
                } else {
                    drawable = null;
                }
                CropImageOptions cropImageOptions7 = this.d;
                if (cropImageOptions7 == null) {
                    Intrinsics.l("cropImageOptions");
                    throw null;
                }
                int i2 = cropImageOptions7.N;
                if (i2 != 0) {
                    v(menu, R.id.ic_rotate_left_24, i2);
                    CropImageOptions cropImageOptions8 = this.d;
                    if (cropImageOptions8 == null) {
                        Intrinsics.l("cropImageOptions");
                        throw null;
                    }
                    v(menu, R.id.ic_rotate_right_24, cropImageOptions8.N);
                    CropImageOptions cropImageOptions9 = this.d;
                    if (cropImageOptions9 == null) {
                        Intrinsics.l("cropImageOptions");
                        throw null;
                    }
                    v(menu, R.id.ic_flip_24, cropImageOptions9.N);
                    if (drawable != null) {
                        CropImageOptions cropImageOptions10 = this.d;
                        if (cropImageOptions10 == null) {
                            Intrinsics.l("cropImageOptions");
                            throw null;
                        }
                        v(menu, R.id.crop_image_menu_crop, cropImageOptions10.N);
                    }
                }
                CropImageOptions cropImageOptions11 = this.d;
                if (cropImageOptions11 == null) {
                    Intrinsics.l("cropImageOptions");
                    throw null;
                }
                Integer num = cropImageOptions11.O;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Iterator it = iz4.j(Integer.valueOf(R.id.ic_rotate_left_24), Integer.valueOf(R.id.ic_rotate_right_24), Integer.valueOf(R.id.ic_flip_24), Integer.valueOf(R.id.ic_flip_24_horizontally), Integer.valueOf(R.id.ic_flip_24_vertically), Integer.valueOf(R.id.crop_image_menu_crop)).iterator();
                    while (it.hasNext()) {
                        MenuItem menuItemFindItem2 = menu.findItem(((Number) it.next()).intValue());
                        CharSequence title = menuItemFindItem2.getTitle();
                        if (title != null && (!StringsKt.T(title))) {
                            try {
                                SpannableString spannableString = new SpannableString(title);
                                spannableString.setSpan(new ForegroundColorSpan(iIntValue), 0, spannableString.length(), 33);
                                menuItemFindItem2.setTitle(spannableString);
                            } catch (Exception e2) {
                                Log.w("AIC", "Failed to update menu item color", e2);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
                drawable = null;
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == R.id.crop_image_menu_crop) {
            s();
            return true;
        }
        if (itemId == R.id.ic_rotate_left_24) {
            CropImageOptions cropImageOptions = this.d;
            if (cropImageOptions == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            int i = -cropImageOptions.y1;
            CropImageView cropImageView = this.e;
            if (cropImageView != null) {
                cropImageView.e(i);
                return true;
            }
        } else if (itemId == R.id.ic_rotate_right_24) {
            CropImageOptions cropImageOptions2 = this.d;
            if (cropImageOptions2 == null) {
                Intrinsics.l("cropImageOptions");
                throw null;
            }
            int i2 = cropImageOptions2.y1;
            CropImageView cropImageView2 = this.e;
            if (cropImageView2 != null) {
                cropImageView2.e(i2);
                return true;
            }
        } else if (itemId == R.id.ic_flip_24_horizontally) {
            CropImageView cropImageView3 = this.e;
            if (cropImageView3 != null) {
                cropImageView3.m = !cropImageView3.m;
                cropImageView3.a(cropImageView3.getWidth(), cropImageView3.getHeight(), true, false);
                return true;
            }
        } else {
            if (itemId != R.id.ic_flip_24_vertically) {
                if (itemId != 16908332) {
                    return super.onOptionsItemSelected(menuItem);
                }
                u();
                return true;
            }
            CropImageView cropImageView4 = this.e;
            if (cropImageView4 != null) {
                cropImageView4.n = !cropImageView4.n;
                cropImageView4.a(cropImageView4.getWidth(), cropImageView4.getHeight(), true, false);
            }
        }
        return true;
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putString("bundle_key_tmp_uri", String.valueOf(this.g));
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onStart() {
        super.onStart();
        CropImageView cropImageView = this.e;
        if (cropImageView != null) {
            cropImageView.setOnSetImageUriCompleteListener(this);
        }
        CropImageView cropImageView2 = this.e;
        if (cropImageView2 != null) {
            cropImageView2.setOnCropImageCompleteListener(this);
        }
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onStop() {
        super.onStop();
        CropImageView cropImageView = this.e;
        if (cropImageView != null) {
            cropImageView.setOnSetImageUriCompleteListener(null);
        }
        CropImageView cropImageView2 = this.e;
        if (cropImageView2 != null) {
            cropImageView2.setOnCropImageCompleteListener(null);
        }
    }

    public final void s() {
        Uri uri;
        int i;
        Uri uri2;
        boolean z;
        CropImageOptions cropImageOptions = this.d;
        if (cropImageOptions == null) {
            Intrinsics.l("cropImageOptions");
            throw null;
        }
        if (cropImageOptions.V) {
            t(null, null, 1);
            return;
        }
        CropImageView cropImageView = this.e;
        if (cropImageView != null) {
            Bitmap.CompressFormat compressFormat = cropImageOptions.Q;
            int i2 = cropImageOptions.R;
            int i3 = cropImageOptions.S;
            int i4 = cropImageOptions.T;
            dx6 dx6Var = cropImageOptions.U;
            Uri uri3 = cropImageOptions.P;
            compressFormat.getClass();
            dx6Var.getClass();
            if (cropImageView.C == null) {
                k530.l("mOnCropImageCompleteListener is not set");
                return;
            }
            CropOverlayView cropOverlayView = cropImageView.c;
            Bitmap bitmap = cropImageView.j;
            if (bitmap != null) {
                WeakReference weakReference = cropImageView.M;
                hc3 hc3Var = weakReference != null ? (hc3) weakReference.get() : null;
                if (hc3Var != null) {
                    hc3Var.u.a(null);
                }
                Pair pair = (cropImageView.E > 1 || dx6Var == dx6.SAMPLING) ? new Pair(Integer.valueOf(bitmap.getWidth() * cropImageView.E), Integer.valueOf(bitmap.getHeight() * cropImageView.E)) : new Pair(0, 0);
                Integer num = (Integer) pair.first;
                Integer num2 = (Integer) pair.second;
                Context context = cropImageView.getContext();
                context.getClass();
                WeakReference weakReference2 = new WeakReference(cropImageView);
                Uri uri4 = cropImageView.D;
                float[] cropPoints = cropImageView.getCropPoints();
                int i5 = cropImageView.l;
                num.getClass();
                int iIntValue = num.intValue();
                num2.getClass();
                int iIntValue2 = num2.intValue();
                cropOverlayView.getClass();
                boolean z2 = cropOverlayView.A;
                int i6 = i4;
                int aspectRatioX = cropOverlayView.getAspectRatioX();
                int aspectRatioY = cropOverlayView.getAspectRatioY();
                dx6 dx6Var2 = dx6.NONE;
                if (dx6Var != dx6Var2) {
                    i = i3;
                    uri = uri4;
                } else {
                    uri = uri4;
                    i = 0;
                }
                if (dx6Var == dx6Var2) {
                    i6 = 0;
                }
                boolean z3 = cropImageView.m;
                boolean z4 = cropImageView.n;
                if (uri3 == null) {
                    uri2 = cropImageView.N;
                    z = z4;
                } else {
                    uri2 = uri3;
                    z = z4;
                }
                new WeakReference(new hc3(context, weakReference2, uri, bitmap, cropPoints, i5, iIntValue, iIntValue2, z2, aspectRatioX, aspectRatioY, i, i6, z3, z, dx6Var, compressFormat, i2, uri2));
                cropImageView.M = r13;
                Object obj = r13.get();
                obj.getClass();
                hc3 hc3Var2 = (hc3) obj;
                hc3Var2.u = ln1.f0(hc3Var2, pi9.b, null, new gw(hc3Var2, null, (byte) 11), 2);
                cropImageView.h();
            }
        }
    }

    public final void t(Uri uri, Exception exc, int i) {
        int i2 = exc != null ? 204 : -1;
        CropImageView cropImageView = this.e;
        Uri imageUri = cropImageView != null ? cropImageView.getImageUri() : null;
        CropImageView cropImageView2 = this.e;
        float[] cropPoints = cropImageView2 != null ? cropImageView2.getCropPoints() : null;
        CropImageView cropImageView3 = this.e;
        Rect cropRect = cropImageView3 != null ? cropImageView3.getCropRect() : null;
        CropImageView cropImageView4 = this.e;
        int rotatedDegrees = cropImageView4 != null ? cropImageView4.getRotatedDegrees() : 0;
        CropImageView cropImageView5 = this.e;
        Rect wholeImageRect = cropImageView5 != null ? cropImageView5.getWholeImageRect() : null;
        cropPoints.getClass();
        CropImage$ActivityResult cropImage$ActivityResult = new CropImage$ActivityResult(imageUri, uri, exc, cropPoints, cropRect, wholeImageRect, rotatedDegrees, i);
        Intent intent = new Intent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", cropImage$ActivityResult);
        setResult(i2, intent);
        finish();
    }

    public final void u() {
        setResult(0);
        finish();
    }
}
