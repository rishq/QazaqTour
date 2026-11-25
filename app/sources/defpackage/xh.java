package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xh implements qd9, zf1, kg1, tnv {
    public static final /* synthetic */ int i = 0;
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public final Object g;
    public Object h;

    public xh(byte b) {
        this.b = b;
        switch (b) {
            case 5:
                this.c = new ArrayList();
                this.d = ou2.c;
                this.e = new d1v((byte) 0);
                this.f = jy9.H;
                this.g = bu2.a();
                gza.getDefault();
                this.h = new d1v((byte) 1);
                break;
            default:
                this.c = new int[]{2131230895, 2131230893, 2131230819};
                this.d = new int[]{2131230843, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.e = new int[]{2131230892, 2131230894, 2131230836, R.drawable.abc_text_cursor_material, 2131230889, 2131230890, 2131230891};
                this.f = new int[]{2131230868, R.drawable.abc_cab_background_internal_bg, 2131230867};
                this.g = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.h = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    public static void H(Drawable drawable, int i2, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = ll1.b;
        }
        drawableMutate.setColorFilter(ll1.c(i2, mode));
    }

    public static boolean j(int i2, int[] iArr) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList n(int i2, Context context) {
        int iC = wpy.c(R.attr.colorControlHighlight, context);
        int iB = wpy.b(R.attr.colorButtonNormal, context);
        int[] iArr = wpy.b;
        int[] iArr2 = wpy.d;
        int iB2 = r05.b(iC, i2);
        return new ColorStateList(new int[][]{iArr, iArr2, wpy.c, wpy.f}, new int[]{iB, iB2, r05.b(iC, i2), i2});
    }

    public static /* synthetic */ List t(xh xhVar, b1 b1Var, dvk dvkVar, Boolean bool, boolean z, int i2) {
        boolean z2 = (i2 & 4) == 0;
        if ((i2 & 16) != 0) {
            bool = null;
        }
        return xhVar.q(b1Var, dvkVar, z2, false, bool, (i2 & 32) != 0 ? false : z);
    }

    public static dvk w(s4 s4Var, dkl dklVar, p410 p410Var, cf1 cf1Var, boolean z) {
        dklVar.getClass();
        cf1Var.getClass();
        if (s4Var instanceof jlr) {
            z5c z5cVar = odh.a;
            kch kchVarA = odh.a((jlr) s4Var, dklVar, p410Var);
            if (kchVarA != null) {
                return mcj.L(kchVarA);
            }
        } else if (s4Var instanceof xlr) {
            z5c z5cVar2 = odh.a;
            kch kchVarC = odh.c((xlr) s4Var, dklVar, p410Var);
            if (kchVarC != null) {
                return mcj.L(kchVarC);
            }
        } else if (s4Var instanceof emr) {
            uhe uheVar = ndh.d;
            uheVar.getClass();
            hdh hdhVar = (hdh) z7j.K((she) s4Var, uheVar);
            if (hdhVar != null) {
                int i2 = g1.a[cf1Var.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        if ((hdhVar.c & 8) != 8) {
                            return null;
                        }
                        fdh fdhVar = hdhVar.g;
                        fdhVar.getClass();
                        return mcj.M(dklVar, fdhVar);
                    }
                    if (i2 == 3) {
                        return c0f.F((emr) s4Var, dklVar, p410Var, true, true, z);
                    }
                } else if (hdhVar.i()) {
                    fdh fdhVar2 = hdhVar.f;
                    fdhVar2.getClass();
                    return mcj.M(dklVar, fdhVar2);
                }
            }
        }
        return null;
    }

    public static LayerDrawable y(yat yatVar, Context context, int i2) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i2);
        Drawable drawableD = yatVar.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = yatVar.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public boolean A(jn4 jn4Var) {
        jos josVarA;
        jn4Var.getClass();
        return jn4Var.e() != null && Intrinsics.f(jn4Var.f().b(), "Container") && (josVarA = dl5.A((lns) this.c, jn4Var, (b3l) this.h)) != null && uww.b(josVarA);
    }

    public ov9 B(jn4 jn4Var, ysw yswVar, List list) {
        return new ov9(this, vbh.v((aal) this.e, jn4Var, (q3y) this.f), jn4Var, list, yswVar);
    }

    public ov9 C(jn4 jn4Var, xms xmsVar, List list) {
        if (uww.a().contains(jn4Var)) {
            return null;
        }
        return B(jn4Var, xmsVar, list);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    public Object D(b1 b1Var, emr emrVar, cf1 cf1Var, vmh vmhVar, Function2 function2) {
        Object objInvoke;
        jos josVarT = b0f.t(b1Var, true, true, m6d.E.d(emrVar.e), odh.d(emrVar), (lns) this.c, (b3l) this.h);
        if (josVarT == null) {
            if (b1Var instanceof enr) {
                ysw yswVar = (ysw) ((enr) b1Var).e;
                olh olhVar = yswVar instanceof olh ? (olh) yswVar : null;
                if (olhVar != null) {
                    josVarT = olhVar.b;
                } else {
                    josVarT = null;
                }
            } else {
                josVarT = null;
            }
        }
        if (josVarT != null) {
            b3l b3lVar = (b3l) josVarT.b.e;
            b3l b3lVar2 = r79.e;
            b3lVar2.getClass();
            dvk dvkVarW = w(emrVar, (dkl) b1Var.c, (p410) b1Var.d, cf1Var, b3lVar.a(b3lVar2.b, b3lVar2.c, b3lVar2.d));
            if (dvkVarW != null && (objInvoke = function2.invoke(((ybj) this.d).invoke(josVarT), dvkVarW)) != null) {
                if (kd10.c(vmhVar)) {
                    objInvoke = (z66) objInvoke;
                    if (objInvoke instanceof ds3) {
                        return new a610(((Number) ((ds3) objInvoke).b()).byteValue());
                    }
                    if (objInvoke instanceof c8w) {
                        return new a610(((Number) ((c8w) objInvoke).b()).shortValue());
                    }
                    if (objInvoke instanceof wug) {
                        return new a610(((Number) ((wug) objInvoke).b()).intValue());
                    }
                    if (objInvoke instanceof tjj) {
                        return new a610(((Number) ((tjj) objInvoke).b()).longValue());
                    }
                }
                return objInvoke;
            }
        }
        return null;
    }

    public List E(b1 b1Var, s4 s4Var, cf1 cf1Var, int i2) {
        dvk dvkVarW = w(s4Var, (dkl) b1Var.c, (p410) b1Var.d, cf1Var, false);
        return dvkVarW == null ? y9a.b : t(this, b1Var, mcj.N(dvkVarW, i2), null, false, 60);
    }

    public List F(b1 b1Var, emr emrVar, f1 f1Var) {
        p410 p410Var = (p410) b1Var.d;
        Boolean boolD = m6d.E.d(emrVar.e);
        boolean zD = odh.d(emrVar);
        f1 f1Var2 = f1.PROPERTY;
        dkl dklVar = (dkl) b1Var.c;
        if (f1Var == f1Var2) {
            dvk dvkVarF = c0f.F(emrVar, dklVar, p410Var, (40 & 8) == 0, (40 & 16) == 0, true);
            return dvkVarF == null ? y9a.b : t(this, b1Var, dvkVarF, boolD, zD, 8);
        }
        dvk dvkVarF2 = c0f.F(emrVar, dklVar, p410Var, (40 & 8) == 0, (40 & 16) == 0, true);
        if (dvkVarF2 == null) {
            return y9a.b;
        }
        return StringsKt.L(dvkVarF2.a(), "$delegate", false) != (f1Var == f1.DELEGATE_FIELD) ? y9a.b : q(b1Var, dvkVarF2, true, true, boolD, zD);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    public void G(lag lagVar, qag qagVar) {
        Set setQ0;
        lag lagVar2;
        qagVar.getClass();
        lag lagVarX = x();
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) this.e;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i3 = 0; i3 < readHoldCount; i3++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f = lagVar;
            qag qagVar2 = qag.Initialized;
            Unit unit = Unit.a;
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
            if (lagVar.equals(lagVarX)) {
                return;
            }
            synchronized (this.g) {
                setQ0 = CollectionsKt.Q0((LinkedHashSet) this.h);
            }
            if (qagVar != qag.Initialized) {
                boolean zF = Intrinsics.f(lagVar.a, lagVarX.a);
                boolean z = !zF;
                boolean zF2 = Intrinsics.f(lagVar.b, lagVarX.b);
                boolean z2 = !zF2;
                if (zF && zF2) {
                    lagVar2 = lagVar;
                } else {
                    lagVar2 = lagVar;
                    ln1.f0((mj6) this.d, null, null, new q93(z, this, lagVar2, z2, null, (byte) 3), 3);
                }
            } else {
                lagVar2 = lagVar;
            }
            Iterator it = setQ0.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!Intrinsics.f(lagVar2.a, lagVarX.a) || !Intrinsics.f(lagVar2.b, lagVarX.b)) {
                        throw null;
                    }
                    throw null;
                }
                rbc.f();
            }
        } catch (Throwable th) {
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public void I(Object obj) {
        byte b = this.b;
        Object obj2 = this.g;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                y yVar = (y) this.h;
                if (yVar.F((String) obj3) == null) {
                    DialogFragment dialogFragment = (DialogFragment) ((Function1) this.f).invoke(obj);
                    ((Function1) obj2).invoke(dialogFragment);
                    ((Function2) this.e).invoke(dialogFragment, yVar);
                }
                break;
            default:
                y yVar2 = (y) this.h;
                if (yVar2.F((String) obj3) == null) {
                    DialogFragment dialogFragment2 = (DialogFragment) ((Function1) this.f).invoke(obj);
                    ((Function1) obj2).invoke(dialogFragment2);
                    ((Function2) this.e).invoke(dialogFragment2, yVar2);
                }
                break;
        }
    }

    @Override // defpackage.qd9
    public String a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
        }
        return (String) obj;
    }

    @Override // defpackage.qd9
    public y c() {
        switch (this.b) {
            case 0:
                break;
        }
        return (y) this.h;
    }

    @Override // defpackage.kg1
    public List d(b1 b1Var, slr slrVar) {
        b1Var.getClass();
        return t(this, b1Var, mcj.K(((dkl) b1Var.c).getString(slrVar.e), nn4.b(((enr) b1Var).h.b())), null, false, 60);
    }

    @Override // defpackage.kg1
    public ArrayList f(pmr pmrVar, dkl dklVar) {
        pmrVar.getClass();
        dklVar.getClass();
        List list = pmrVar.s;
        list.getClass();
        List<clr> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (clr clrVar : list2) {
            clrVar.getClass();
            arrayList.add(((fzq) this.g).g(clrVar, dklVar));
        }
        return arrayList;
    }

    @Override // defpackage.qd9
    public l8i g() {
        switch (this.b) {
            case 0:
                return (q) this.d;
            default:
                return (Fragment) this.d;
        }
    }

    @Override // defpackage.kg1
    public ArrayList i(umr umrVar, dkl dklVar) {
        umrVar.getClass();
        dklVar.getClass();
        List list = umrVar.l;
        list.getClass();
        List<clr> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (clr clrVar : list2) {
            clrVar.getClass();
            arrayList.add(((fzq) this.g).g(clrVar, dklVar));
        }
        return arrayList;
    }

    @Override // defpackage.kg1
    public List k(b1 b1Var, emr emrVar) {
        return !m6d.c.d(emrVar.e).booleanValue() ? y9a.b : F(b1Var, emrVar, f1.BACKING_FIELD);
    }

    @Override // defpackage.kg1
    public List l(b1 b1Var, emr emrVar) {
        return !m6d.c.d(emrVar.e).booleanValue() ? y9a.b : F(b1Var, emrVar, f1.DELEGATE_FIELD);
    }

    @Override // defpackage.kg1
    public List m(enr enrVar) throws InvocationTargetException {
        enrVar.getClass();
        if (!m6d.c.d(enrVar.f.e).booleanValue()) {
            return y9a.b;
        }
        ysw yswVar = (ysw) enrVar.e;
        olh olhVar = yswVar instanceof olh ? (olh) yswVar : null;
        jos josVar = olhVar != null ? olhVar.b : null;
        if (josVar == null) {
            bwm.v(enrVar.h.a(), "Class for loading annotations is not found: ");
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        Class cls = josVar.a;
        cls.getClass();
        Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        declaredAnnotations.getClass();
        for (Annotation annotation : declaredAnnotations) {
            annotation.getClass();
            Class clsE = vbh.E(vbh.A(annotation));
            ov9 ov9VarC = C(zms.a(clsE), new xms(annotation), arrayList);
            if (ov9VarC != null) {
                ln1.v0(ov9VarC, annotation, clsE);
            }
        }
        return arrayList;
    }

    @Override // defpackage.kg1
    public List o(b1 b1Var, s4 s4Var, cf1 cf1Var) {
        int i2;
        cf1Var.getClass();
        if (s4Var instanceof jlr) {
            i2 = ((jlr) s4Var).e;
        } else if (s4Var instanceof xlr) {
            i2 = ((xlr) s4Var).e;
        } else if (s4Var instanceof emr) {
            emr emrVar = (emr) s4Var;
            int i3 = g1.a[cf1Var.ordinal()];
            if (i3 != 1) {
                i2 = (i3 == 2 && (emrVar.d & 512) == 512) ? emrVar.s : emrVar.e;
            } else {
                i2 = (emrVar.d & 256) == 256 ? emrVar.r : emrVar.e;
            }
        } else {
            i2 = 0;
        }
        if (!m6d.c.d(i2).booleanValue()) {
            return y9a.b;
        }
        if (cf1Var == cf1.PROPERTY) {
            return F(b1Var, (emr) s4Var, f1.PROPERTY);
        }
        dvk dvkVarW = w(s4Var, (dkl) b1Var.c, (p410) b1Var.d, cf1Var, false);
        return dvkVarW == null ? y9a.b : t(this, b1Var, dvkVarW, null, false, 60);
    }

    @Override // defpackage.kg1
    public List p(b1 b1Var, s4 s4Var, cf1 cf1Var) {
        int size;
        cf1Var.getClass();
        if (s4Var instanceof xlr) {
            size = ((xlr) s4Var).p.size();
        } else {
            size = s4Var instanceof emr ? ((emr) s4Var).p.size() : 0;
        }
        return E(b1Var, s4Var, cf1Var, size);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    public List q(b1 b1Var, dvk dvkVar, boolean z, boolean z2, Boolean bool, boolean z3) {
        jos josVarT = b0f.t(b1Var, z, z2, bool, z3, (lns) this.c, (b3l) this.h);
        if (josVarT == null) {
            if (b1Var instanceof enr) {
                ysw yswVar = (ysw) ((enr) b1Var).e;
                olh olhVar = yswVar instanceof olh ? (olh) yswVar : null;
                if (olhVar != null) {
                    josVarT = olhVar.b;
                } else {
                    josVarT = null;
                }
            } else {
                josVarT = null;
            }
        }
        if (josVarT == null) {
            return y9a.b;
        }
        List list = (List) ((HashMap) ((ah1) ((ybj) this.d).invoke(josVarT)).a()).get(dvkVar);
        return list == null ? y9a.b : list;
    }

    @Override // defpackage.zf1
    public Object r(b1 b1Var, emr emrVar, vmh vmhVar) {
        vmhVar.getClass();
        return D(b1Var, emrVar, cf1.PROPERTY_GETTER, vmhVar, d1.c);
    }

    @Override // defpackage.zf1
    public Object s(b1 b1Var, emr emrVar, vmh vmhVar) {
        vmhVar.getClass();
        return D(b1Var, emrVar, cf1.PROPERTY, vmhVar, d1.d);
    }

    @Override // defpackage.kg1
    public List u(b1 b1Var, s4 s4Var, cf1 cf1Var, int i2, xmr xmrVar) {
        cf1Var.getClass();
        return !m6d.c.d(xmrVar.e).booleanValue() ? y9a.b : (List) new e1(this, b1Var, s4Var, cf1Var, i2, (byte) 0).invoke();
    }

    @Override // defpackage.kg1
    public List v(b1 b1Var, s4 s4Var, cf1 cf1Var, int i2, xmr xmrVar) {
        cf1Var.getClass();
        return !m6d.c.d(xmrVar != null ? xmrVar.e : 0).booleanValue() ? y9a.b : E(b1Var, s4Var, cf1Var, i2);
    }

    public lag x() {
        ReentrantReadWriteLock.ReadLock lock = ((ReentrantReadWriteLock) this.e).readLock();
        lock.lock();
        try {
            return (lag) this.f;
        } finally {
            lock.unlock();
        }
    }

    public ColorStateList z(int i2, Context context) {
        if (i2 == R.drawable.abc_edit_text_material) {
            return szr.v(R.color.abc_tint_edittext, context);
        }
        if (i2 == 2131230885) {
            return szr.v(R.color.abc_tint_switch_track, context);
        }
        if (i2 != R.drawable.abc_switch_thumb_material) {
            if (i2 == R.drawable.abc_btn_default_mtrl_shape) {
                return n(wpy.c(R.attr.colorButtonNormal, context), context);
            }
            if (i2 == R.drawable.abc_btn_borderless_material) {
                return n(0, context);
            }
            if (i2 == R.drawable.abc_btn_colored_material) {
                return n(wpy.c(R.attr.colorAccent, context), context);
            }
            if (i2 == 2131230880 || i2 == R.drawable.abc_spinner_textfield_background_material) {
                return szr.v(R.color.abc_tint_spinner, context);
            }
            if (j(i2, (int[]) this.d)) {
                return wpy.d(R.attr.colorControlNormal, context);
            }
            if (j(i2, (int[]) this.g)) {
                return szr.v(R.color.abc_tint_default, context);
            }
            if (j(i2, (int[]) this.h)) {
                return szr.v(R.color.abc_tint_btn_checkable, context);
            }
            if (i2 == R.drawable.abc_seekbar_thumb_material) {
                return szr.v(R.color.abc_tint_seek_thumb, context);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = wpy.d(R.attr.colorSwitchThumbNormal, context);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = wpy.b;
            iArr2[0] = wpy.b(R.attr.colorSwitchThumbNormal, context);
            iArr[1] = wpy.e;
            iArr2[1] = wpy.c(R.attr.colorControlActivated, context);
            iArr[2] = wpy.f;
            iArr2[2] = wpy.c(R.attr.colorSwitchThumbNormal, context);
        } else {
            int[] iArr3 = wpy.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = wpy.e;
            iArr2[1] = wpy.c(R.attr.colorControlActivated, context);
            iArr[2] = wpy.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public xh(String str, q qVar, Function2 function2, Function1 function1, Function1 function3) {
        this.b = (byte) 0;
        qVar.getClass();
        this.c = str;
        this.d = qVar;
        this.e = function2;
        this.f = function1;
        this.g = function3;
        y supportFragmentManager = qVar.getSupportFragmentManager();
        supportFragmentManager.getClass();
        this.h = supportFragmentManager;
        r2j.L(this, function3);
    }

    public xh(aal aalVar, q3y q3yVar, fcj fcjVar, lns lnsVar) {
        this.b = (byte) 2;
        this.b = (byte) 2;
        this.c = lnsVar;
        this.d = fcjVar.b(new c1(this, (byte) 0));
        this.e = aalVar;
        this.f = q3yVar;
        this.g = new fzq(aalVar, q3yVar);
        this.h = b3l.g;
    }

    public xh(String str, Fragment fragment, Function2 function2, Function1 function1, Function1 function3) {
        this.b = (byte) 3;
        fragment.getClass();
        this.c = str;
        this.d = fragment;
        this.e = function2;
        this.f = function1;
        this.g = function3;
        y childFragmentManager = fragment.getChildFragmentManager();
        childFragmentManager.getClass();
        this.h = childFragmentManager;
        r2j.L(this, function3);
    }

    public xh(k930 k930Var) {
        this.b = (byte) 4;
        pi9 pi9Var = pi9.a;
        io6 io6VarLimitedParallelism = yn8.b.limitedParallelism(1);
        io6VarLimitedParallelism.getClass();
        this.c = k930Var;
        this.d = al6.J(f.d(ln1.f(), io6VarLimitedParallelism));
        this.e = new ReentrantReadWriteLock(true);
        this.f = new lag(null, null);
        this.g = new Object();
        this.h = new LinkedHashSet();
        G(k930Var.u(), qag.Initialized);
    }

    public xh(je00 je00Var, a2y a2yVar, gzx gzxVar, lvw lvwVar, he00 he00Var) {
        this.b = (byte) 6;
        this.h = je00Var;
        this.b = (byte) 6;
        this.c = a2yVar;
        this.d = gzxVar;
        this.e = lvwVar;
        this.f = he00Var;
        this.g = lvwVar;
    }
}
