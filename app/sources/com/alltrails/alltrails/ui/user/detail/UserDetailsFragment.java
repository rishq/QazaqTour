package com.alltrails.alltrails.ui.user.detail;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.bannertoolbar.BannerToolbar;
import com.alltrails.bannertoolbar.BannerToolbarItemCard;
import com.alltrails.denali.view.DenaliTabLayout;
import com.alltrails.multiuseravatar.HorizontalMultiUserAvatar;
import com.canhub.cropper.CropImageOptions;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import defpackage.a0e;
import defpackage.aa9;
import defpackage.al6;
import defpackage.atu;
import defpackage.au10;
import defpackage.awp;
import defpackage.beo;
import defpackage.c06;
import defpackage.ced;
import defpackage.cl20;
import defpackage.cod;
import defpackage.dgh;
import defpackage.dod;
import defpackage.du10;
import defpackage.e6x;
import defpackage.e78;
import defpackage.edq;
import defpackage.el20;
import defpackage.eo1;
import defpackage.eu10;
import defpackage.f2i;
import defpackage.f6t;
import defpackage.fbu;
import defpackage.fdr;
import defpackage.fu10;
import defpackage.fv10;
import defpackage.g6t;
import defpackage.g7;
import defpackage.ged;
import defpackage.gh5;
import defpackage.gp10;
import defpackage.hk1;
import defpackage.hm2;
import defpackage.hu10;
import defpackage.ijf;
import defpackage.ik1;
import defpackage.isg;
import defpackage.iv10;
import defpackage.j5y;
import defpackage.j6c;
import defpackage.j740;
import defpackage.jx10;
import defpackage.k530;
import defpackage.k7i;
import defpackage.k8c;
import defpackage.ker;
import defpackage.khl;
import defpackage.kmu;
import defpackage.kv10;
import defpackage.kvn;
import defpackage.kx10;
import defpackage.l6c;
import defpackage.l8i;
import defpackage.ldr;
import defpackage.ler;
import defpackage.lj20;
import defpackage.ln1;
import defpackage.lo00;
import defpackage.lu10;
import defpackage.lx10;
import defpackage.mer;
import defpackage.mtk;
import defpackage.mv10;
import defpackage.myh;
import defpackage.ner;
import defpackage.nn1;
import defpackage.nv10;
import defpackage.oer;
import defpackage.ot10;
import defpackage.ouz;
import defpackage.ozz;
import defpackage.p9q;
import defpackage.per;
import defpackage.pu10;
import defpackage.pv10;
import defpackage.pv8;
import defpackage.pxn;
import defpackage.q6c;
import defpackage.qer;
import defpackage.qm;
import defpackage.rcr;
import defpackage.rv10;
import defpackage.s0o;
import defpackage.s9;
import defpackage.sh5;
import defpackage.su10;
import defpackage.sw6;
import defpackage.t5a;
import defpackage.tc00;
import defpackage.tj20;
import defpackage.tos;
import defpackage.tu10;
import defpackage.u;
import defpackage.uj;
import defpackage.un8;
import defpackage.unm;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.vbh;
import defpackage.vei;
import defpackage.vnh;
import defpackage.vs6;
import defpackage.vzd;
import defpackage.w8b;
import defpackage.wd0;
import defpackage.wdi;
import defpackage.wj;
import defpackage.ws10;
import defpackage.wu10;
import defpackage.wvh;
import defpackage.ww6;
import defpackage.xj;
import defpackage.xu5;
import defpackage.xvh;
import defpackage.xw6;
import defpackage.y30;
import defpackage.y9a;
import defpackage.ycd;
import defpackage.yj;
import defpackage.yu10;
import defpackage.z30;
import defpackage.z68;
import defpackage.zb10;
import defpackage.zd00;
import defpackage.zn2;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0010²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/user/detail/UserDetailsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "ru10", "qu10", "kmu", "", "showToast", "Li1r;", "userTierBadgeState", "Lu1o;", "offlineRetryState", "isProfileMemberDealsEnabled", "Lfgj;", "logbookState", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UserDetailsFragment extends Fragment {
    public static final /* synthetic */ dgh[] A = {new khl(UserDetailsFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/FragmentUserDetailBinding;", 0), new khl(UserDetailsFragment.class, "bindingModel", "getBindingModel()Lcom/alltrails/alltrails/ui/user/detail/state/UserDetailsBindingModel;", 0)};
    public static final kmu z = new kmu((byte) 7);
    public el20 b;
    public s0o c;
    public aa9 d;
    public hm2 e;
    public t5a f;
    public unm g;
    public wvh h;
    public final xvh i;
    public awp j;
    public pxn k;
    public beo l;
    public final g7 m;
    public final zn2 n;
    public final zn2 o;
    public fu10 p;
    public fu10 q;
    public final e6x r;
    public final yj s;
    public final xvh t;
    public boolean u;
    public List v;
    public Uri w;
    public final yj x;
    public final yj y;

    /* JADX WARN: Multi-variable type inference failed */
    public UserDetailsFragment() {
        hu10 hu10Var = new hu10(this, (byte) 0);
        f2i f2iVar = f2i.NONE;
        this.i = myh.a(f2iVar, hu10Var);
        byte b = 2;
        hu10 hu10Var2 = new hu10(this, b);
        final byte b2 = 1;
        xvh xvhVarA = myh.a(f2iVar, new zb10(new zb10(this, b2), b));
        this.m = new g7(tos.a.b(jx10.class), new ouz(xvhVarA, (byte) 9), hu10Var2, new ouz(xvhVarA, (byte) 10));
        this.n = new zn2(this, new lu10(this, (byte) 3));
        this.o = e78.h(this);
        this.r = al6.O(Boolean.FALSE);
        yj yjVarRegisterForActivityResult = registerForActivityResult(new wj((boolean) (0 == true ? 1 : 0)), new kvn(this, b));
        yjVarRegisterForActivityResult.getClass();
        this.s = yjVarRegisterForActivityResult;
        this.t = myh.a(f2iVar, new hu10(this, (byte) 5));
        this.v = y9a.b;
        wj wjVar = new wj((byte) 4);
        final Object[] objArr = 0 == true ? 1 : 0;
        yj yjVarRegisterForActivityResult2 = registerForActivityResult(wjVar, new uj(this) { // from class: ou10
            public final /* synthetic */ UserDetailsFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b3 = objArr;
                UserDetailsFragment userDetailsFragment = this.c;
                switch (b3) {
                    case 0:
                        vw6 vw6Var = (vw6) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        vw6Var.getClass();
                        Exception exc = vw6Var.d;
                        if (exc != null) {
                            y.b("UserDetailsFragment", "crop image activity result error", exc);
                        } else {
                            Uri uri = vw6Var.c;
                            if (uri != null) {
                                jx10 jx10VarB0 = userDetailsFragment.b0();
                                z420 z420Var = jx10VarB0.h;
                                z420Var.getClass();
                                yd5 yd5VarB0 = ln1.B0(new rew(new kty(uri, z420Var, (byte) 8), (byte) 0).l(jx10VarB0.q).g(jx10VarB0.r), "UserDetailsViewModel", null, new tc00(jx10VarB0, (byte) 15), 2);
                                al5 al5Var = jx10VarB0.G;
                                al5Var.getClass();
                                al5Var.a(yd5VarB0);
                            }
                        }
                        break;
                    default:
                        ActivityResult activityResult = (ActivityResult) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        activityResult.getClass();
                        if (activityResult.b == -1) {
                            userDetailsFragment.e0(userDetailsFragment.w);
                        } else {
                            y.c("UserDetailsFragment", "take photo cancelled", true);
                        }
                        userDetailsFragment.w = null;
                        break;
                }
            }
        });
        yjVarRegisterForActivityResult2.getClass();
        this.x = yjVarRegisterForActivityResult2;
        yj yjVarRegisterForActivityResult3 = registerForActivityResult(new xj(b2), new uj(this) { // from class: ou10
            public final /* synthetic */ UserDetailsFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b3 = b2;
                UserDetailsFragment userDetailsFragment = this.c;
                switch (b3) {
                    case 0:
                        vw6 vw6Var = (vw6) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        vw6Var.getClass();
                        Exception exc = vw6Var.d;
                        if (exc != null) {
                            y.b("UserDetailsFragment", "crop image activity result error", exc);
                        } else {
                            Uri uri = vw6Var.c;
                            if (uri != null) {
                                jx10 jx10VarB0 = userDetailsFragment.b0();
                                z420 z420Var = jx10VarB0.h;
                                z420Var.getClass();
                                yd5 yd5VarB0 = ln1.B0(new rew(new kty(uri, z420Var, (byte) 8), (byte) 0).l(jx10VarB0.q).g(jx10VarB0.r), "UserDetailsViewModel", null, new tc00(jx10VarB0, (byte) 15), 2);
                                al5 al5Var = jx10VarB0.G;
                                al5Var.getClass();
                                al5Var.a(yd5VarB0);
                            }
                        }
                        break;
                    default:
                        ActivityResult activityResult = (ActivityResult) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        activityResult.getClass();
                        if (activityResult.b == -1) {
                            userDetailsFragment.e0(userDetailsFragment.w);
                        } else {
                            y.c("UserDetailsFragment", "take photo cancelled", true);
                        }
                        userDetailsFragment.w = null;
                        break;
                }
            }
        });
        yjVarRegisterForActivityResult3.getClass();
        this.y = yjVarRegisterForActivityResult3;
    }

    public static void T(TextView textView, xu5 xu5Var) {
        textView.setOnClickListener(new edq(xu5Var, (byte) 22));
        textView.setClickable(xu5Var.c);
        textView.setText(xu5Var.k);
    }

    public final void U(boolean z2) {
        ViewGroup.LayoutParams layoutParams = V().u.k.getLayoutParams();
        hk1 hk1Var = layoutParams instanceof hk1 ? (hk1) layoutParams : null;
        if (hk1Var != null) {
            hk1Var.a = z2 ? 3 : 0;
        }
    }

    public final a0e V() {
        return (a0e) this.n.getValue(this, A[0]);
    }

    public final au10 W() {
        return (au10) this.o.getValue(this, A[1]);
    }

    public final s0o X() {
        s0o s0oVar = this.c;
        if (s0oVar != null) {
            return s0oVar;
        }
        Intrinsics.l("offlineController");
        throw null;
    }

    public final rcr Y() {
        ijf ijfVarF = getChildFragmentManager().F(fbu.f(V().u.t.getCurrentItem(), "f"));
        if (ijfVarF instanceof rcr) {
            return (rcr) ijfVarF;
        }
        return null;
    }

    public final ldr Z() {
        Object value = this.i.getValue();
        value.getClass();
        return (ldr) value;
    }

    public final long a0() {
        return requireArguments().getLong("userRemoteId");
    }

    public final jx10 b0() {
        return (jx10) this.m.getValue();
    }

    public final void c0() {
        ((ConstraintLayout) V().u.n.b).setVisibility(8);
        V().u.o.b.setVisibility(8);
    }

    public final boolean d0() {
        hm2 hm2Var = this.e;
        if (hm2Var != null) {
            return hm2Var.k.r(a0());
        }
        Intrinsics.l("authStatusReader");
        throw null;
    }

    public final void e0(Uri uri) {
        this.x.a(new sw6(uri, new CropImageOptions(ww6.OVAL, null, 0.0f, 0.0f, 0.0f, xw6.OFF, null, false, false, false, false, false, false, 0, 0.0f, true, 1, 1, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -10223749, -1)), null);
    }

    public final void f0() {
        kx10 kx10Var = (kx10) b0().L.d();
        Integer num = kx10Var != null ? kx10Var.B : null;
        V().u.t.setCurrentItem(num != null ? num.intValue() : 0);
        this.u = true;
    }

    public final void g0() {
        CharSequence charSequence;
        BannerToolbar bannerToolbar = V().u.v;
        if (q6c.s(V().u.m.l)) {
            charSequence = "";
        } else {
            fv10 fv10Var = (fv10) W().b.d();
            charSequence = fv10Var != null ? fv10Var.a : null;
        }
        bannerToolbar.setTitle(charSequence);
    }

    public final void h0(boolean z2) {
        ker kerVar = V().u;
        kerVar.h.setVisibility(z2 ? 0 : 8);
        kerVar.g.setContent(new gh5(true, 621525398, new eu10(this, (byte) 2)));
    }

    public final void i0(boolean z2, boolean z3) {
        ker kerVar = V().u;
        kerVar.t.setVisibility(z2 ? 0 : 8);
        kerVar.q.setVisibility(z2 ? 0 : 8);
        kerVar.r.setVisibility(z2 ? 0 : 8);
        kerVar.d.setVisibility(z3 ? false : z2 ? 0 : 8);
        kerVar.b.setVisibility(z2 ? 0 : 8);
        kerVar.u.setEnabled(z2);
    }

    public final void j0(boolean z2) {
        V().u.s.setVisibility(z2 ? 0 : 8);
        V().u.m.c.setVisibility(z2 ? 8 : 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 36 && i2 == -1) {
            List listD = intent != null ? p9q.D(intent) : y9a.b;
            listD.getClass();
            Uri uri = (Uri) CollectionsKt.firstOrNull(listD);
            if (uri != null) {
                e0(uri);
            }
            Unit unit = Unit.a;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = a0e.x;
        a0e a0eVar = (a0e) z68.c(layoutInflater, R.layout.fragment_user_detail, viewGroup, false);
        a0eVar.getClass();
        dgh dghVar = A[0];
        zn2 zn2Var = this.n;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = a0eVar;
        View view = V().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        String string;
        String string2;
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        byte b = 1;
        if (itemId == R.id.menu_share_profile) {
            jx10 jx10VarB0 = b0();
            cl20 cl20Var = jx10VarB0.H;
            iv10 iv10Var = jx10VarB0.d;
            String str = jx10VarB0.D6().l;
            s9 s9Var = jx10VarB0.g;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            String strO = ws10Var.o();
            iv10Var.getClass();
            cl20Var.b(new pv10(str, strO, iv10Var.h, iv10Var.i));
        } else if (itemId == R.id.menu_edit_profile) {
            jx10 jx10VarB1 = b0();
            jx10VarB1.H.b(new kv10(jx10VarB1.d.i, b));
        } else if (itemId == R.id.menu_report_block_user) {
            jx10 jx10VarB2 = b0();
            kx10 kx10Var = (kx10) jx10VarB2.L.d();
            if (kx10Var != null) {
                long j = kx10Var.a;
                c06.b(jx10VarB2.v, j, null, 6);
                jx10VarB2.H.b(new rv10(jx10VarB2.d.h, j));
            }
        } else if (itemId == R.id.menu_remove_follower) {
            pv8 pv8Var = new pv8(this, (byte) 2);
            kx10 kx10Var2 = (kx10) b0().L.d();
            if (kx10Var2 == null || (string2 = getString(R.string.user_full_name, kx10Var2.d, kx10Var2.e)) == null || (string = getString(R.string.remove_follower_explanation, string2)) == null) {
                string = "";
            }
            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
            sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 42, confirmationDialogFragment);
            confirmationDialogFragment.g0(getString(R.string.remove_follower_dialog_title));
            confirmationDialogFragment.c0(string);
            confirmationDialogFragment.e0(getString(R.string.cancel));
            confirmationDialogFragment.f0(getString(R.string.remove_follower_confirmation_action));
            confirmationDialogFragment.u = pv8Var;
            confirmationDialogFragment.b0(getChildFragmentManager(), "ConfirmationDialogFragment");
        } else {
            if (itemId != R.id.menu_unblock_user) {
                return super.onOptionsItemSelected(menuItem);
            }
            jx10 jx10VarB3 = b0();
            c06 c06Var = jx10VarB3.w;
            long j2 = jx10VarB3.D6().a;
            c06Var.getClass();
            c06Var.a(j2, null, wdi.Unblock);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        wd0 wd0Var;
        super.onResume();
        jx10 jx10VarB0 = b0();
        if (jx10VarB0.A.isConnected()) {
            jx10VarB0.J.g();
        }
        jx10 jx10VarB1 = b0();
        long jA0 = a0();
        Bundle arguments = getArguments();
        if (arguments != null) {
            wd0Var = wd0.values()[arguments.getInt("fromTab", wd0.Unknown.ordinal())];
            if (wd0Var == null) {
                wd0Var = wd0.Unknown;
            }
        } else {
            wd0Var = wd0.Unknown;
        }
        wd0 wd0Var2 = wd0Var;
        wd0Var2.getClass();
        boolean zF6 = jx10VarB1.F6();
        cl20 cl20Var = jx10VarB1.H;
        iv10 iv10Var = jx10VarB1.d;
        iv10Var.getClass();
        cl20Var.b(new mv10(iv10Var.h, jA0, zF6, wd0Var2));
        cl20Var.b(new nv10(iv10Var.h, (byte) 0));
        jx10 jx10VarB2 = b0();
        e6x e6xVar = jx10VarB2.K;
        lx10 lx10Var = jx10VarB2.c;
        kx10 kx10VarD6 = jx10VarB2.D6();
        lx10Var.getClass();
        kx10VarD6.getClass();
        kx10 kx10VarA = kx10.a(kx10VarD6, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, null, null, null, 0, 0, false, null, false, null, 1006632959);
        e6xVar.getClass();
        e6xVar.m(null, kx10VarA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v69, types: [fu10] */
    /* JADX WARN: Type inference failed for: r1v52, types: [fu10] */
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
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Resources.Theme theme;
        view.getClass();
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        au10 au10Var = new au10(contextRequireContext, b0().L);
        final byte b = 1;
        dgh dghVar = A[1];
        zn2 zn2Var = this.o;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = au10Var;
        V();
        W();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        final byte b2 = 3;
        w8b w8bVar = new w8b(j740.v(new atu(p9q.q(b0().L), (byte) 15)), (byte) 3);
        k7i k7iVar = k7i.STARTED;
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new lo00(un8Var, k7iVar, (ycd) w8bVar, (Continuation) null, (Object) this, (byte) 4), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new wu10(b, this, continuation), 3);
        final fdr fdrVar = V().u.m;
        mtk mtkVar = W().b;
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        final Object[] objArr7 = 0 == true ? 1 : 0;
        byte b3 = 9;
        mtkVar.e(viewLifecycleOwner2, new vs6(new Function1() { // from class: gu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b4 = objArr7;
                fdr fdrVar2 = fdrVar;
                switch (b4) {
                    case 0:
                        fv10 fv10Var = (fv10) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        TextView textView = fdrVar2.l;
                        textView.setVisibility(fv10Var.b);
                        textView.setText(fv10Var.a);
                        break;
                    case 1:
                        dv10 dv10Var = (dv10) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        TextView textView2 = fdrVar2.k;
                        textView2.setVisibility(dv10Var.b);
                        textView2.setText(dv10Var.a);
                        break;
                    case 2:
                        kmu kmuVar3 = UserDetailsFragment.z;
                        fdrVar2.e.setText((String) obj);
                        break;
                    default:
                        kmu kmuVar4 = UserDetailsFragment.z;
                        fdrVar2.g.setText((String) obj);
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        W().c.e(getViewLifecycleOwner(), new vs6(new Function1() { // from class: gu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b4 = b;
                fdr fdrVar2 = fdrVar;
                switch (b4) {
                    case 0:
                        fv10 fv10Var = (fv10) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        TextView textView = fdrVar2.l;
                        textView.setVisibility(fv10Var.b);
                        textView.setText(fv10Var.a);
                        break;
                    case 1:
                        dv10 dv10Var = (dv10) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        TextView textView2 = fdrVar2.k;
                        textView2.setVisibility(dv10Var.b);
                        textView2.setText(dv10Var.a);
                        break;
                    case 2:
                        kmu kmuVar3 = UserDetailsFragment.z;
                        fdrVar2.e.setText((String) obj);
                        break;
                    default:
                        kmu kmuVar4 = UserDetailsFragment.z;
                        fdrVar2.g.setText((String) obj);
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        final byte b4 = 2;
        W().d.e(getViewLifecycleOwner(), new vs6(new Function1() { // from class: gu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b4;
                fdr fdrVar2 = fdrVar;
                switch (b5) {
                    case 0:
                        fv10 fv10Var = (fv10) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        TextView textView = fdrVar2.l;
                        textView.setVisibility(fv10Var.b);
                        textView.setText(fv10Var.a);
                        break;
                    case 1:
                        dv10 dv10Var = (dv10) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        TextView textView2 = fdrVar2.k;
                        textView2.setVisibility(dv10Var.b);
                        textView2.setText(dv10Var.a);
                        break;
                    case 2:
                        kmu kmuVar3 = UserDetailsFragment.z;
                        fdrVar2.e.setText((String) obj);
                        break;
                    default:
                        kmu kmuVar4 = UserDetailsFragment.z;
                        fdrVar2.g.setText((String) obj);
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        W().e.e(getViewLifecycleOwner(), new vs6(new Function1() { // from class: gu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b2;
                fdr fdrVar2 = fdrVar;
                switch (b5) {
                    case 0:
                        fv10 fv10Var = (fv10) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        TextView textView = fdrVar2.l;
                        textView.setVisibility(fv10Var.b);
                        textView.setText(fv10Var.a);
                        break;
                    case 1:
                        dv10 dv10Var = (dv10) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        TextView textView2 = fdrVar2.k;
                        textView2.setVisibility(dv10Var.b);
                        textView2.setText(dv10Var.a);
                        break;
                    case 2:
                        kmu kmuVar3 = UserDetailsFragment.z;
                        fdrVar2.e.setText((String) obj);
                        break;
                    default:
                        kmu kmuVar4 = UserDetailsFragment.z;
                        fdrVar2.g.setText((String) obj);
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        mtk mtkVar2 = W().h;
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        final Object[] objArr8 = 0 == true ? 1 : 0;
        mtkVar2.e(viewLifecycleOwner3, new vs6(new Function1() { // from class: iu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = objArr8;
                UserDetailsFragment userDetailsFragment = this;
                fdr fdrVar2 = fdrVar;
                switch (b5) {
                    case 0:
                        bu10 bu10Var = (bu10) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        fdrVar2.j.setVisibility(bu10Var.c);
                        ShimmerFrameLayout shimmerFrameLayout = userDetailsFragment.V().u.l.i;
                        int i2 = bu10Var.b;
                        shimmerFrameLayout.setVisibility(i2);
                        userDetailsFragment.V().u.j.a.setVisibility(i2);
                        break;
                    default:
                        Integer num = (Integer) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        ConstraintLayout constraintLayout = fdrVar2.h.s;
                        num.getClass();
                        constraintLayout.setVisibility(num.intValue());
                        userDetailsFragment.V().u.l.b.setVisibility(num.intValue());
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        W().i.e(getViewLifecycleOwner(), new vs6(new Function1() { // from class: iu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b;
                UserDetailsFragment userDetailsFragment = this;
                fdr fdrVar2 = fdrVar;
                switch (b5) {
                    case 0:
                        bu10 bu10Var = (bu10) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        fdrVar2.j.setVisibility(bu10Var.c);
                        ShimmerFrameLayout shimmerFrameLayout = userDetailsFragment.V().u.l.i;
                        int i2 = bu10Var.b;
                        shimmerFrameLayout.setVisibility(i2);
                        userDetailsFragment.V().u.j.a.setVisibility(i2);
                        break;
                    default:
                        Integer num = (Integer) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        ConstraintLayout constraintLayout = fdrVar2.h.s;
                        num.getClass();
                        constraintLayout.setVisibility(num.intValue());
                        userDetailsFragment.V().u.l.b.setVisibility(num.intValue());
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        final HorizontalMultiUserAvatar horizontalMultiUserAvatar = V().u.m.n;
        W().j.e(getViewLifecycleOwner(), new vs6(new zd00(horizontalMultiUserAvatar, this, (byte) 23), (byte) 9));
        mtk mtkVar3 = W().l;
        l8i viewLifecycleOwner4 = getViewLifecycleOwner();
        final Object[] objArr9 = 0 == true ? 1 : 0;
        mtkVar3.e(viewLifecycleOwner4, new vs6(new Function1() { // from class: nu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = objArr9;
                HorizontalMultiUserAvatar horizontalMultiUserAvatar2 = horizontalMultiUserAvatar;
                switch (b5) {
                    case 0:
                        List<String> list = (List) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        list.getClass();
                        horizontalMultiUserAvatar2.setUserProfileImages(list);
                        break;
                    default:
                        wpd wpdVar = (wpd) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        wpdVar.getClass();
                        horizontalMultiUserAvatar2.setFollowersText(wpdVar);
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        W().k.e(getViewLifecycleOwner(), new vs6(new Function1() { // from class: nu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b;
                HorizontalMultiUserAvatar horizontalMultiUserAvatar2 = horizontalMultiUserAvatar;
                switch (b5) {
                    case 0:
                        List<String> list = (List) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        list.getClass();
                        horizontalMultiUserAvatar2.setUserProfileImages(list);
                        break;
                    default:
                        wpd wpdVar = (wpd) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        wpdVar.getClass();
                        horizontalMultiUserAvatar2.setFollowersText(wpdVar);
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        horizontalMultiUserAvatar.setOnClickListener(new View.OnClickListener(this) { // from class: ku10
            public final /* synthetic */ UserDetailsFragment c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b;
                Object[] objArr10 = 0;
                UserDetailsFragment userDetailsFragment = this.c;
                switch (b5) {
                    case 0:
                        kmu kmuVar = UserDetailsFragment.z;
                        userDetailsFragment.requireActivity().getOnBackPressedDispatcher().c();
                        break;
                    case 1:
                        kmu kmuVar2 = UserDetailsFragment.z;
                        jx10 jx10VarB0 = userDetailsFragment.b0();
                        cl20 cl20Var = jx10VarB0.H;
                        iv10 iv10Var = jx10VarB0.d;
                        long j = jx10VarB0.D6().a;
                        boolean z2 = jx10VarB0.D6().j == null;
                        iv10Var.getClass();
                        cl20Var.b(new qv10(j, z2, (byte) 2));
                        break;
                    default:
                        kmu kmuVar3 = UserDetailsFragment.z;
                        jx10 jx10VarB1 = userDetailsFragment.b0();
                        long jA0 = userDetailsFragment.a0();
                        cl20 cl20Var2 = jx10VarB1.H;
                        iv10 iv10Var2 = jx10VarB1.d;
                        mb20 mb20Var = jx10VarB1.D6().D;
                        iv10Var2.getClass();
                        cl20Var2.b(new rv10(jA0, mb20Var, objArr10 == true ? 1 : 0));
                        break;
                }
            }
        });
        fdr fdrVar2 = V().u.m;
        vzd.B(fdrVar2.m, getString(R.string.profile_picture_click_label), new lu10(this, (byte) 4));
        vzd.B(fdrVar2.d, getString(R.string.followers_click_label), new lu10(this, (byte) 5));
        vzd.B(fdrVar2.f, getString(R.string.following_click_label), new lu10(this, (byte) 6));
        l8i viewLifecycleOwner5 = getViewLifecycleOwner();
        viewLifecycleOwner5.getClass();
        uq50.O(new ced(new qm(p9q.q(b0().L), this, new un8(viewLifecycleOwner5), (byte) 22), new tu10(this, null), b4), nn1.H(this));
        final ker kerVar = V().u;
        vzd.B((ConstraintLayout) kerVar.n.b, getString(R.string.profile_stats_click_label), new lu10(this, b));
        mtk mtkVar4 = W().m;
        l8i viewLifecycleOwner6 = getViewLifecycleOwner();
        final Object[] objArr10 = 0 == true ? 1 : 0;
        mtkVar4.e(viewLifecycleOwner6, new vs6(new Function1() { // from class: mu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = objArr10;
                UserDetailsFragment userDetailsFragment = this;
                ker kerVar2 = kerVar;
                switch (b5) {
                    case 0:
                        Integer num = (Integer) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        ConstraintLayout constraintLayout = (ConstraintLayout) kerVar2.n.b;
                        num.getClass();
                        constraintLayout.setVisibility(num.intValue());
                        kerVar2.d.setVisibility(userDetailsFragment.d0() ? 4 : num.intValue());
                        break;
                    case 1:
                        qqy qqyVar = (qqy) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        p03 p03Var = kerVar2.n;
                        if (qqyVar != null) {
                            int i2 = qqyVar.c;
                            int i3 = qqyVar.b;
                            ((TextView) p03Var.e).setText(userDetailsFragment.getResources().getString(R.string.saved));
                            ((TextView) p03Var.c).setText(String.valueOf(i3));
                            ((TextView) p03Var.d).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_lists_plural, i3));
                            ((TextView) p03Var.f).setText(String.valueOf(i2));
                            ((TextView) p03Var.g).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_maps_plural, i2));
                        }
                        break;
                    default:
                        qqy qqyVar2 = (qqy) obj;
                        kmu kmuVar3 = UserDetailsFragment.z;
                        pvd pvdVar = kerVar2.o;
                        if (qqyVar2 != null) {
                            int i4 = qqyVar2.b;
                            int i5 = qqyVar2.a;
                            pvdVar.d.setText(String.valueOf(i5));
                            pvdVar.e.setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_activities_plural, i5));
                            pvdVar.g.setText(String.valueOf(i4));
                            ((TextView) pvdVar.h).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_lists_plural, i4));
                        }
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        final ker kerVar2 = V().u;
        vzd.B((CardView) kerVar2.o.c, getString(R.string.profile_stats_click_label), new lu10(this, (byte) 8));
        ((CardView) kerVar2.o.f).setOnClickListener(new View.OnClickListener(this) { // from class: ku10
            public final /* synthetic */ UserDetailsFragment c;

            {
                this.c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b4;
                Object[] objArr11 = 0;
                UserDetailsFragment userDetailsFragment = this.c;
                switch (b5) {
                    case 0:
                        kmu kmuVar = UserDetailsFragment.z;
                        userDetailsFragment.requireActivity().getOnBackPressedDispatcher().c();
                        break;
                    case 1:
                        kmu kmuVar2 = UserDetailsFragment.z;
                        jx10 jx10VarB0 = userDetailsFragment.b0();
                        cl20 cl20Var = jx10VarB0.H;
                        iv10 iv10Var = jx10VarB0.d;
                        long j = jx10VarB0.D6().a;
                        boolean z2 = jx10VarB0.D6().j == null;
                        iv10Var.getClass();
                        cl20Var.b(new qv10(j, z2, (byte) 2));
                        break;
                    default:
                        kmu kmuVar3 = UserDetailsFragment.z;
                        jx10 jx10VarB1 = userDetailsFragment.b0();
                        long jA0 = userDetailsFragment.a0();
                        cl20 cl20Var2 = jx10VarB1.H;
                        iv10 iv10Var2 = jx10VarB1.d;
                        mb20 mb20Var = jx10VarB1.D6().D;
                        iv10Var2.getClass();
                        cl20Var2.b(new rv10(jA0, mb20Var, objArr11 == true ? 1 : 0));
                        break;
                }
            }
        });
        byte b5 = 14;
        W().n.e(getViewLifecycleOwner(), new vs6(new tc00(kerVar2, b5), (byte) 9));
        W().o.e(getViewLifecycleOwner(), new vs6(new Function1() { // from class: mu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b6 = b;
                UserDetailsFragment userDetailsFragment = this;
                ker kerVar3 = kerVar2;
                switch (b6) {
                    case 0:
                        Integer num = (Integer) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        ConstraintLayout constraintLayout = (ConstraintLayout) kerVar3.n.b;
                        num.getClass();
                        constraintLayout.setVisibility(num.intValue());
                        kerVar3.d.setVisibility(userDetailsFragment.d0() ? 4 : num.intValue());
                        break;
                    case 1:
                        qqy qqyVar = (qqy) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        p03 p03Var = kerVar3.n;
                        if (qqyVar != null) {
                            int i2 = qqyVar.c;
                            int i3 = qqyVar.b;
                            ((TextView) p03Var.e).setText(userDetailsFragment.getResources().getString(R.string.saved));
                            ((TextView) p03Var.c).setText(String.valueOf(i3));
                            ((TextView) p03Var.d).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_lists_plural, i3));
                            ((TextView) p03Var.f).setText(String.valueOf(i2));
                            ((TextView) p03Var.g).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_maps_plural, i2));
                        }
                        break;
                    default:
                        qqy qqyVar2 = (qqy) obj;
                        kmu kmuVar3 = UserDetailsFragment.z;
                        pvd pvdVar = kerVar3.o;
                        if (qqyVar2 != null) {
                            int i4 = qqyVar2.b;
                            int i5 = qqyVar2.a;
                            pvdVar.d.setText(String.valueOf(i5));
                            pvdVar.e.setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_activities_plural, i5));
                            pvdVar.g.setText(String.valueOf(i4));
                            ((TextView) pvdVar.h).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_lists_plural, i4));
                        }
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        W().o.e(getViewLifecycleOwner(), new vs6(new Function1() { // from class: mu10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b6 = b4;
                UserDetailsFragment userDetailsFragment = this;
                ker kerVar3 = kerVar2;
                switch (b6) {
                    case 0:
                        Integer num = (Integer) obj;
                        kmu kmuVar = UserDetailsFragment.z;
                        ConstraintLayout constraintLayout = (ConstraintLayout) kerVar3.n.b;
                        num.getClass();
                        constraintLayout.setVisibility(num.intValue());
                        kerVar3.d.setVisibility(userDetailsFragment.d0() ? 4 : num.intValue());
                        break;
                    case 1:
                        qqy qqyVar = (qqy) obj;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        p03 p03Var = kerVar3.n;
                        if (qqyVar != null) {
                            int i2 = qqyVar.c;
                            int i3 = qqyVar.b;
                            ((TextView) p03Var.e).setText(userDetailsFragment.getResources().getString(R.string.saved));
                            ((TextView) p03Var.c).setText(String.valueOf(i3));
                            ((TextView) p03Var.d).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_lists_plural, i3));
                            ((TextView) p03Var.f).setText(String.valueOf(i2));
                            ((TextView) p03Var.g).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_maps_plural, i2));
                        }
                        break;
                    default:
                        qqy qqyVar2 = (qqy) obj;
                        kmu kmuVar3 = UserDetailsFragment.z;
                        pvd pvdVar = kerVar3.o;
                        if (qqyVar2 != null) {
                            int i4 = qqyVar2.b;
                            int i5 = qqyVar2.a;
                            pvdVar.d.setText(String.valueOf(i5));
                            pvdVar.e.setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_activities_plural, i5));
                            pvdVar.g.setText(String.valueOf(i4));
                            ((TextView) pvdVar.h).setText(userDetailsFragment.getResources().getQuantityString(R.plurals.user_stats_lists_plural, i4));
                        }
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        ln1.f0(vbh.B(getLifecycle()), null, null, new gp10(this, continuation, b), 3);
        V().t.setContent(new gh5(true, -897089695, new eu10(this, b2)));
        BannerToolbar bannerToolbar = V().u.v;
        CollapsingToolbarLayout collapsingToolbarLayout = V().u.k;
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(collapsingToolbarLayout, null);
        this.p = new ik1(this) { // from class: fu10
            public final /* synthetic */ UserDetailsFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.ik1
            public final void a(AppBarLayout appBarLayout, int i2) {
                byte b6 = b;
                UserDetailsFragment userDetailsFragment = this.b;
                switch (b6) {
                    case 0:
                        kmu kmuVar = UserDetailsFragment.z;
                        try {
                            userDetailsFragment.V().u.u.setEnabled(Intrinsics.f(userDetailsFragment.b0().D6().x, Boolean.TRUE));
                            float f = i2;
                            userDetailsFragment.V().t.setAlpha((f / 100.0f) + 1.0f);
                            userDetailsFragment.V().t.setTranslationY(f * (-0.75f));
                        } catch (IllegalStateException unused) {
                            y.c("UserDetailsFragment", "View was cleared while offsetChangedListener was still active", true);
                            return;
                        }
                        break;
                    default:
                        kmu kmuVar2 = UserDetailsFragment.z;
                        try {
                            int iD = r05.d(((Number) userDetailsFragment.t.getValue()).intValue(), Math.min(255, Math.max(0, (Math.abs(i2) * 255) / 300)));
                            q activity = userDetailsFragment.getActivity();
                            Window window = activity != null ? activity.getWindow() : null;
                            if (window != null) {
                                window.setStatusBarColor(iD);
                            }
                            userDetailsFragment.g0();
                        } catch (IllegalStateException unused2) {
                            y.c("UserDetailsFragment", "View was cleared while offsetChangedListener was still active", true);
                        }
                        break;
                }
            }
        };
        V().u.i.a(this.p);
        g6t g6tVar = g6t.MARGIN;
        f6t f6tVar = f6t.TOP;
        g6tVar.getClass();
        f6tVar.getClass();
        int i2 = j6c.a[g6tVar.ordinal()];
        if (i2 == 1) {
            q6c.b(bannerToolbar, new l6c(f6tVar, objArr == true ? 1 : 0));
        } else {
            if (i2 != 2) {
                k530.a();
                return;
            }
            q6c.b(bannerToolbar, new l6c(f6tVar, b));
        }
        final BannerToolbar bannerToolbar2 = V().u.v;
        mtk mtkVar5 = W().g;
        l8i viewLifecycleOwner7 = getViewLifecycleOwner();
        final Object[] objArr11 = objArr6 == true ? 1 : 0;
        mtkVar5.e(viewLifecycleOwner7, new vs6(new Function1() { // from class: ju10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b6 = objArr11;
                UserDetailsFragment userDetailsFragment = this;
                switch (b6) {
                    case 0:
                        kmu kmuVar = UserDetailsFragment.z;
                        int menuId = ((qu10) obj).getMenuId();
                        lu10 lu10Var = new lu10(userDetailsFragment, (byte) 2);
                        String string = userDetailsFragment.getString(R.string.edit_profile_label);
                        String string2 = userDetailsFragment.getString(R.string.edit_profile_click_label);
                        byte b7 = 3;
                        kpd kpdVar = new kpd(userDetailsFragment, b7);
                        BannerToolbar bannerToolbar3 = bannerToolbar2;
                        p03 p03Var = bannerToolbar3.b;
                        ((BannerToolbarItemCard) p03Var.e).setVisibility(0);
                        BannerToolbarItemCard bannerToolbarItemCard = (BannerToolbarItemCard) p03Var.e;
                        bannerToolbarItemCard.setContentDescription(string);
                        vzd.B(bannerToolbarItemCard, string2, new ur((Object) bannerToolbar3, menuId, (Object) lu10Var, (Object) kpdVar, (byte) 2));
                        bannerToolbar3.setOverflowOpenedListener(new hu10(userDetailsFragment, b7));
                        break;
                    default:
                        p03 p03Var2 = bannerToolbar2.b;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        if (((Boolean) obj).booleanValue()) {
                            Context context = userDetailsFragment.getContext();
                            String string3 = context != null ? context.getString(R.string.label_settings) : null;
                            String string4 = userDetailsFragment.getString(R.string.settings_click_label);
                            hu10 hu10Var = new hu10(userDetailsFragment, (byte) 4);
                            BannerToolbarItemCard bannerToolbarItemCard2 = (BannerToolbarItemCard) p03Var2.f;
                            bannerToolbarItemCard2.setImageResource(R.drawable.ic_denali_settings);
                            bannerToolbarItemCard2.setContentDescription(string3);
                            vzd.B(bannerToolbarItemCard2, string4, new w1(hu10Var, (byte) 17));
                            bannerToolbarItemCard2.setVisibility(0);
                        } else {
                            ((BannerToolbarItemCard) p03Var2.f).setVisibility(8);
                            ((BannerToolbarItemCard) p03Var2.f).setOnClickListener(null);
                        }
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        W().f.e(getViewLifecycleOwner(), new vs6(new Function1() { // from class: ju10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b6 = b;
                UserDetailsFragment userDetailsFragment = this;
                switch (b6) {
                    case 0:
                        kmu kmuVar = UserDetailsFragment.z;
                        int menuId = ((qu10) obj).getMenuId();
                        lu10 lu10Var = new lu10(userDetailsFragment, (byte) 2);
                        String string = userDetailsFragment.getString(R.string.edit_profile_label);
                        String string2 = userDetailsFragment.getString(R.string.edit_profile_click_label);
                        byte b7 = 3;
                        kpd kpdVar = new kpd(userDetailsFragment, b7);
                        BannerToolbar bannerToolbar3 = bannerToolbar2;
                        p03 p03Var = bannerToolbar3.b;
                        ((BannerToolbarItemCard) p03Var.e).setVisibility(0);
                        BannerToolbarItemCard bannerToolbarItemCard = (BannerToolbarItemCard) p03Var.e;
                        bannerToolbarItemCard.setContentDescription(string);
                        vzd.B(bannerToolbarItemCard, string2, new ur((Object) bannerToolbar3, menuId, (Object) lu10Var, (Object) kpdVar, (byte) 2));
                        bannerToolbar3.setOverflowOpenedListener(new hu10(userDetailsFragment, b7));
                        break;
                    default:
                        p03 p03Var2 = bannerToolbar2.b;
                        kmu kmuVar2 = UserDetailsFragment.z;
                        if (((Boolean) obj).booleanValue()) {
                            Context context = userDetailsFragment.getContext();
                            String string3 = context != null ? context.getString(R.string.label_settings) : null;
                            String string4 = userDetailsFragment.getString(R.string.settings_click_label);
                            hu10 hu10Var = new hu10(userDetailsFragment, (byte) 4);
                            BannerToolbarItemCard bannerToolbarItemCard2 = (BannerToolbarItemCard) p03Var2.f;
                            bannerToolbarItemCard2.setImageResource(R.drawable.ic_denali_settings);
                            bannerToolbarItemCard2.setContentDescription(string3);
                            vzd.B(bannerToolbarItemCard2, string4, new w1(hu10Var, (byte) 17));
                            bannerToolbarItemCard2.setVisibility(0);
                        } else {
                            ((BannerToolbarItemCard) p03Var2.f).setVisibility(8);
                            ((BannerToolbarItemCard) p03Var2.f).setOnClickListener(null);
                        }
                        break;
                }
                return Unit.a;
            }
        }, (byte) 9));
        if (requireArguments().getBoolean("fromBottomNav")) {
            bannerToolbar2.setNavigationOnClickListener(null);
        } else {
            final Object[] objArr12 = objArr5 == true ? 1 : 0;
            bannerToolbar2.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: ku10
                public final /* synthetic */ UserDetailsFragment c;

                {
                    this.c = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b6 = objArr12;
                    Object[] objArr13 = 0;
                    UserDetailsFragment userDetailsFragment = this.c;
                    switch (b6) {
                        case 0:
                            kmu kmuVar = UserDetailsFragment.z;
                            userDetailsFragment.requireActivity().getOnBackPressedDispatcher().c();
                            break;
                        case 1:
                            kmu kmuVar2 = UserDetailsFragment.z;
                            jx10 jx10VarB0 = userDetailsFragment.b0();
                            cl20 cl20Var = jx10VarB0.H;
                            iv10 iv10Var = jx10VarB0.d;
                            long j = jx10VarB0.D6().a;
                            boolean z2 = jx10VarB0.D6().j == null;
                            iv10Var.getClass();
                            cl20Var.b(new qv10(j, z2, (byte) 2));
                            break;
                        default:
                            kmu kmuVar3 = UserDetailsFragment.z;
                            jx10 jx10VarB1 = userDetailsFragment.b0();
                            long jA0 = userDetailsFragment.a0();
                            cl20 cl20Var2 = jx10VarB1.H;
                            iv10 iv10Var2 = jx10VarB1.d;
                            mb20 mb20Var = jx10VarB1.D6().D;
                            iv10Var2.getClass();
                            cl20Var2.b(new rv10(jA0, mb20Var, objArr13 == true ? 1 : 0));
                            break;
                    }
                }
            });
        }
        BannerToolbar bannerToolbar3 = V().w;
        bannerToolbar3.getClass();
        bannerToolbar3.setVisibility(8);
        SwipeRefreshLayout swipeRefreshLayout = V().u.u;
        swipeRefreshLayout.getClass();
        swipeRefreshLayout.setVisibility(0);
        V().u.p.setVisibility(0);
        V().s(getViewLifecycleOwner());
        a0e a0eVarV = V();
        q qVarRequireActivity = requireActivity();
        qVarRequireActivity.getClass();
        lj20.c(a0eVarV.d, new k8c(qVarRequireActivity, (byte) 16));
        V().s.setContent(new gh5(true, 1166481678, new eu10(this, objArr4 == true ? 1 : 0)));
        l8i viewLifecycleOwner8 = getViewLifecycleOwner();
        viewLifecycleOwner8.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner8.getLifecycle()), null, null, new yu10(new un8(viewLifecycleOwner8), k7iVar, j740.v(new atu(p9q.q(b0().L), b5)), null, this, (byte) 0), 3);
        vnh vnhVarD0 = ln1.D0(X().d().q(new ozz(new pu10(objArr3 == true ? 1 : 0), (byte) 25)), "UserDetailsFragment", null, null, new lu10(this, b3), 6);
        l8i viewLifecycleOwner9 = getViewLifecycleOwner();
        viewLifecycleOwner9.getClass();
        ut3.l0(vnhVarD0, viewLifecycleOwner9);
        l8i viewLifecycleOwner10 = getViewLifecycleOwner();
        viewLifecycleOwner10.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner10.getLifecycle()), null, null, new wu10(b4, this, continuation), 3);
        V().u.u.setOnRefreshListener(new du10(this));
        V().u.u.setOnChildScrollUpCallback(new du10(this));
        final Object[] objArr13 = objArr2 == true ? 1 : 0;
        this.q = new ik1(this) { // from class: fu10
            public final /* synthetic */ UserDetailsFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.ik1
            public final void a(AppBarLayout appBarLayout, int i3) {
                byte b6 = objArr13;
                UserDetailsFragment userDetailsFragment = this.b;
                switch (b6) {
                    case 0:
                        kmu kmuVar = UserDetailsFragment.z;
                        try {
                            userDetailsFragment.V().u.u.setEnabled(Intrinsics.f(userDetailsFragment.b0().D6().x, Boolean.TRUE));
                            float f = i3;
                            userDetailsFragment.V().t.setAlpha((f / 100.0f) + 1.0f);
                            userDetailsFragment.V().t.setTranslationY(f * (-0.75f));
                        } catch (IllegalStateException unused) {
                            y.c("UserDetailsFragment", "View was cleared while offsetChangedListener was still active", true);
                            return;
                        }
                        break;
                    default:
                        kmu kmuVar2 = UserDetailsFragment.z;
                        try {
                            int iD = r05.d(((Number) userDetailsFragment.t.getValue()).intValue(), Math.min(255, Math.max(0, (Math.abs(i3) * 255) / 300)));
                            q activity = userDetailsFragment.getActivity();
                            Window window = activity != null ? activity.getWindow() : null;
                            if (window != null) {
                                window.setStatusBarColor(iD);
                            }
                            userDetailsFragment.g0();
                        } catch (IllegalStateException unused2) {
                            y.c("UserDetailsFragment", "View was cleared while offsetChangedListener was still active", true);
                        }
                        break;
                }
            }
        };
        V().u.i.a(this.q);
        boolean zD0 = d0();
        Boolean boolValueOf = Boolean.valueOf(!X().isConnected());
        e6x e6xVar = this.r;
        e6xVar.getClass();
        e6xVar.m(null, boolValueOf);
        vei veiVarB = a.b();
        veiVarB.add(new ner(a0(), d0()));
        long jA0 = a0();
        y30 y30Var = z30.Companion;
        String string = requireArguments().getString("userUuid");
        y30Var.getClass();
        veiVarB.add(new oer(jA0, y30.a(string), d0()));
        veiVarB.add(new per(a0(), d0()));
        if (!zD0) {
            veiVarB.add(new ler(a0(), d0()));
        }
        long jA1 = a0();
        String string2 = requireArguments().getString("userUuid");
        y30Var.getClass();
        veiVarB.add(new mer(jA1, y30.a(string2), d0()));
        this.v = a.a(veiVarB);
        V().u.q.setTabGravity(zD0 ? 1 : 0);
        ker kerVar3 = V().u;
        if (!d0()) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context != null && (theme = context.getTheme()) != null) {
                theme.resolveAttribute(R.attr.actionBarSize, typedValue, true);
                int iComplexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
                ViewPager2 viewPager2 = V().u.t;
                viewPager2.setPadding(viewPager2.getPaddingLeft(), viewPager2.getPaddingTop(), viewPager2.getPaddingRight(), iComplexToDimensionPixelSize);
            }
        }
        ViewPager2 viewPager3 = kerVar3.t;
        DenaliTabLayout denaliTabLayout = kerVar3.q;
        viewPager3.setUserInputEnabled(false);
        viewPager3.setAdapter(new cod(this));
        new j5y(denaliTabLayout, viewPager3, new du10(this), 0).a();
        denaliTabLayout.a(new dod(this, b4));
        viewPager3.setOffscreenPageLimit(this.v.size());
        int i3 = -1;
        if (X().isConnected()) {
            Bundle arguments = getArguments();
            ot10 ot10Var = arguments != null ? ot10.values()[arguments.getInt("deepLink", ot10.None.ordinal())] : null;
            switch (ot10Var == null ? -1 : su10.b[ot10Var.ordinal()]) {
                case -1:
                case 6:
                    f0();
                    break;
                case 0:
                default:
                    k530.a();
                    return;
                case 1:
                    Iterator it = this.v.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (!(((qer) it.next()) instanceof ler)) {
                            i++;
                        }
                    }
                    if (i != -1) {
                        V().u.t.setCurrentItem(i);
                    } else {
                        f0();
                    }
                    break;
                case 2:
                    ViewPager2 viewPager4 = V().u.t;
                    int i4 = 0;
                    for (qer qerVar : this.v) {
                        qerVar.getClass();
                        if (qerVar instanceof mer) {
                            i3 = i4;
                            viewPager4.d(i3, false);
                        } else {
                            i4++;
                        }
                        break;
                    }
                    viewPager4.d(i3, false);
                    break;
                case 3:
                    ViewPager2 viewPager5 = V().u.t;
                    int i5 = 0;
                    for (qer qerVar2 : this.v) {
                        qerVar2.getClass();
                        if (qerVar2 instanceof oer) {
                            i3 = i5;
                            viewPager5.d(i3, false);
                        } else {
                            i5++;
                        }
                        break;
                    }
                    viewPager5.d(i3, false);
                    break;
                case 4:
                    ViewPager2 viewPager6 = V().u.t;
                    int i6 = 0;
                    for (qer qerVar3 : this.v) {
                        qerVar3.getClass();
                        if (qerVar3 instanceof per) {
                            i3 = i6;
                            viewPager6.d(i3, false);
                        } else {
                            i6++;
                        }
                        break;
                    }
                    viewPager6.d(i3, false);
                    break;
                case 5:
                    ViewPager2 viewPager7 = V().u.t;
                    int i7 = 0;
                    for (qer qerVar4 : this.v) {
                        qerVar4.getClass();
                        if (qerVar4 instanceof ner) {
                            i3 = i7;
                            viewPager7.d(i3, false);
                        } else {
                            i7++;
                        }
                        break;
                    }
                    viewPager7.d(i3, false);
                    break;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.putInt("deepLink", ot10.None.ordinal());
            }
        } else if (zD0) {
            ViewPager2 viewPager8 = V().u.t;
            int i8 = 0;
            for (qer qerVar5 : this.v) {
                qerVar5.getClass();
                if (qerVar5 instanceof ner) {
                    i3 = i8;
                    break;
                }
                i8++;
            }
            viewPager8.d(i3, false);
        } else {
            ViewPager2 viewPager9 = V().u.t;
            int i9 = 0;
            for (qer qerVar6 : this.v) {
                qerVar6.getClass();
                if (qerVar6 instanceof ler) {
                    i3 = i9;
                    break;
                }
                i9++;
            }
            viewPager9.d(i3, false);
        }
        l8i viewLifecycleOwner11 = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner11, viewLifecycleOwner11);
        ged gedVarQ = eo1.q(p9q.q(b0().L), 1);
        k7i k7iVar2 = k7i.STARTED;
        Continuation continuation2 = null;
        ln1.f0(vbh.B(viewLifecycleOwner11.getLifecycle()), null, null, new lo00(un8VarC, k7iVar2, (ycd) gedVarQ, continuation2, (Object) this, (byte) 3), 3);
        ln1.f0(vbh.B(viewLifecycleOwner11.getLifecycle()), null, null, new yu10(un8VarC, k7iVar2, b0().I, continuation2, this, (byte) 1), 3);
    }
}
