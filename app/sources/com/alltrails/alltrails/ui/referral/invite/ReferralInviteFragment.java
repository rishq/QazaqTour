package com.alltrails.alltrails.ui.referral.invite;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.dgh;
import defpackage.e78;
import defpackage.eh4;
import defpackage.el20;
import defpackage.g7;
import defpackage.hz0;
import defpackage.ijc;
import defpackage.isg;
import defpackage.j740;
import defpackage.k7i;
import defpackage.ke9;
import defpackage.khl;
import defpackage.kms;
import defpackage.kt;
import defpackage.kyd;
import defpackage.l8i;
import defpackage.lms;
import defpackage.ln1;
import defpackage.lyd;
import defpackage.mk1;
import defpackage.oo3;
import defpackage.pbs;
import defpackage.rny;
import defpackage.sfs;
import defpackage.t2w;
import defpackage.tos;
import defpackage.u;
import defpackage.ums;
import defpackage.un8;
import defpackage.us5;
import defpackage.vbh;
import defpackage.w;
import defpackage.w8r;
import defpackage.xb;
import defpackage.z15;
import defpackage.z68;
import defpackage.zdk;
import defpackage.zn2;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/referral/invite/ReferralInviteFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "us5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ReferralInviteFragment extends BaseFragment {
    public hz0 f;
    public ijc g;
    public el20 h;
    public final g7 i = new g7(tos.a.b(ums.class), new lms(this, 0), new w8r(this, 9), new lms(this, 1));
    public final zn2 j = e78.h(this);
    public final rny k = new rny();
    public static final /* synthetic */ dgh[] m = {new khl(ReferralInviteFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/FragmentReferBinding;", 0)};
    public static final us5 l = new us5((byte) 28, false);

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final kyd a0() {
        return (kyd) this.j.getValue(this, m[0]);
    }

    public final ums b0() {
        return (ums) this.i.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = kyd.z;
        kyd kydVar = (kyd) z68.c(layoutInflater, R.layout.fragment_refer, viewGroup, false);
        kydVar.getClass();
        zn2 zn2Var = this.j;
        dgh dghVar = m[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = kydVar;
        a0().s(getViewLifecycleOwner());
        lyd lydVar = (lyd) a0();
        lydVar.y = new zdk(oo3.s(b0().g), b0(), vbh.B(getLifecycle()));
        synchronized (lydVar) {
            lydVar.D |= 4;
        }
        lydVar.m(3);
        lydVar.p();
        TextView textView = a0().v;
        textView.getClass();
        Context context = textView.getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.denaliColorTextPrimary});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, -65281);
        typedArrayObtainStyledAttributes.recycle();
        pbs pbsVar = new pbs(0, b0(), ums.class, "learnMoreClicked", "learnMoreClicked()V", 0, (byte) 6);
        String string = textView.getContext().getString(R.string.refer_learn_more);
        string.getClass();
        String string2 = textView.getContext().getString(R.string.refer_details, string);
        string2.getClass();
        int iR = StringsKt.R(string2, string, 0, false, 6);
        int length = string.length() + iR;
        SpannableString spannableString = new SpannableString(string2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TextAppearanceSpan(textView.getContext(), R.attr.denaliLinkPrimaryMedium));
        arrayList.add(new z15(pbsVar, (byte) 4));
        arrayList.add(new UnderlineSpan());
        arrayList.add(new StyleSpan(1));
        arrayList.add(new ForegroundColorSpan(color));
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) arrayList.toArray(new CharacterStyle[0]);
        for (CharacterStyle characterStyle : (CharacterStyle[]) Arrays.copyOf(characterStyleArr, characterStyleArr.length)) {
            spannableString.setSpan(characterStyle, iR, length, 17);
        }
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(requireContext().getColor(R.color.color_neutral_transparent));
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        a0().x.s.setBackgroundColor(j740.y(R.attr.denaliColorTransparent, contextRequireContext));
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null) {
            mk1Var.setSupportActionBar(a0().x.s);
            xb supportActionBar = mk1Var.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.z("");
            }
            xb supportActionBar2 = mk1Var.getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.t(R.drawable.ic_denali_close_light);
            }
            xb supportActionBar3 = mk1Var.getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.q(true);
            }
        }
        setHasOptionsMenu(true);
        ijc ijcVar = this.g;
        if (ijcVar == null) {
            Intrinsics.l("getShareTargetDataItems");
            throw null;
        }
        ArrayList arrayListT = ijcVar.t(this.k, false, true);
        RecyclerView recyclerView = a0().t;
        t2w t2wVar = new t2w(false);
        ke9 ke9VarV = oo3.v(new kt(t2wVar.c, arrayListT, (byte) 3), true);
        t2wVar.c = arrayListT;
        ke9VarV.c(t2wVar);
        t2wVar.d = new sfs(1, b0(), ums.class, "shareTargetClicked", "shareTargetClicked(Ljava/lang/String;)V", 0, (byte) 5);
        recyclerView.setAdapter(t2wVar);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), arrayListT.size()));
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        q activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        hz0 hz0Var = this.f;
        if (hz0Var != null) {
            hz0Var.b(new w((byte) 17));
        } else {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = b0().c.e;
        k7i k7iVar = k7i.STARTED;
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new kms(un8VarC, k7iVar, eh4Var, continuation, this, (byte) 0), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new kms(un8VarC, k7iVar, b0().i, continuation, this, (byte) 1), 3);
    }
}
