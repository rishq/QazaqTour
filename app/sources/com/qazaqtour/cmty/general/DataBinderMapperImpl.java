package com.qazaqtour.cmty.general;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import ch.qos.logback.core.net.SyslogConstants;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;
import com.qazaqtour.denali.view.DenaliButtonDefaultMedium;
import com.qazaqtour.denali.view.DenaliButtonDefaultSmall;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimarySmall;
import com.qazaqtour.magicimagepager.MagicImagePager;
import com.qazaqtour.multiuseravatar.MultiUserAvatar;
import com.qazaqtour.snackbar.SnackbarView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.bj20;
import defpackage.c25;
import defpackage.c9n;
import defpackage.ct10;
import defpackage.djc;
import defpackage.ek20;
import defpackage.eoc;
import defpackage.f35;
import defpackage.fjc;
import defpackage.goc;
import defpackage.gyd;
import defpackage.h68;
import defpackage.h7z;
import defpackage.han;
import defpackage.hcn;
import defpackage.hoc;
import defpackage.i25;
import defpackage.i94;
import defpackage.ilc;
import defpackage.ils;
import defpackage.ioc;
import defpackage.k530;
import defpackage.k55;
import defpackage.ken;
import defpackage.koc;
import defpackage.lcn;
import defpackage.m55;
import defpackage.n55;
import defpackage.oan;
import defpackage.okc;
import defpackage.p55;
import defpackage.p68;
import defpackage.p85;
import defpackage.pa5;
import defpackage.pan;
import defpackage.pii;
import defpackage.pmc;
import defpackage.poc;
import defpackage.pw9;
import defpackage.qan;
import defpackage.qnc;
import defpackage.r55;
import defpackage.rii;
import defpackage.rr4;
import defpackage.s85;
import defpackage.s8n;
import defpackage.sii;
import defpackage.smc;
import defpackage.svd;
import defpackage.sxd;
import defpackage.t55;
import defpackage.ujc;
import defpackage.umc;
import defpackage.uvd;
import defpackage.v55;
import defpackage.vnc;
import defpackage.vyd;
import defpackage.w15;
import defpackage.w8n;
import defpackage.wjc;
import defpackage.xgu;
import defpackage.xnc;
import defpackage.xxd;
import defpackage.yhg;
import defpackage.ylc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(56);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.comment_header, 1);
        sparseIntArray.put(R.layout.comment_item, 2);
        sparseIntArray.put(R.layout.comment_item_shimmer, 3);
        sparseIntArray.put(R.layout.comment_view_previous_comments, 4);
        sparseIntArray.put(R.layout.community_connection_header, 5);
        sparseIntArray.put(R.layout.community_connection_integration_item, 6);
        sparseIntArray.put(R.layout.community_connection_item_dismissable, 7);
        sparseIntArray.put(R.layout.community_connection_item_non_dismissable, 8);
        sparseIntArray.put(R.layout.community_connection_request, 9);
        sparseIntArray.put(R.layout.community_connection_suggestion_shimmer, 10);
        sparseIntArray.put(R.layout.community_connects_fragment, 11);
        sparseIntArray.put(R.layout.community_friend_suggestions_fragment, 12);
        sparseIntArray.put(R.layout.community_member_search_item, 13);
        sparseIntArray.put(R.layout.community_prompt_item, 14);
        sparseIntArray.put(R.layout.feed_cta_header, 15);
        sparseIntArray.put(R.layout.feed_cta_header_shimmer, 16);
        sparseIntArray.put(R.layout.feed_follow_suggestion, 17);
        sparseIntArray.put(R.layout.feed_follow_suggestion_carousel, 18);
        sparseIntArray.put(R.layout.feed_image_slider_card_layout, 19);
        sparseIntArray.put(R.layout.feed_item_reaction, 20);
        sparseIntArray.put(R.layout.feed_multi_photo, 21);
        sparseIntArray.put(R.layout.feed_photo_gallery, 22);
        sparseIntArray.put(R.layout.feed_photo_gallery_item, 23);
        sparseIntArray.put(R.layout.feed_photo_gallery_item_v2, 24);
        sparseIntArray.put(R.layout.feed_photo_item, 25);
        sparseIntArray.put(R.layout.feed_review_info, 26);
        sparseIntArray.put(R.layout.feed_review_shimmer_item, 27);
        sparseIntArray.put(R.layout.feed_review_text_item, 28);
        sparseIntArray.put(R.layout.feed_shimmer, 29);
        sparseIntArray.put(R.layout.feed_star_rating, 30);
        sparseIntArray.put(R.layout.feed_stub_item, 31);
        sparseIntArray.put(R.layout.feed_subheader, 32);
        sparseIntArray.put(R.layout.feed_title_and_subtitle, 33);
        sparseIntArray.put(R.layout.feed_trail_card, 34);
        sparseIntArray.put(R.layout.fragment_connect_permissions, 35);
        sparseIntArray.put(R.layout.fragment_connect_suggestions, 36);
        sparseIntArray.put(R.layout.fragment_notifications_inbox, 37);
        sparseIntArray.put(R.layout.fragment_paged_community_feed, 38);
        sparseIntArray.put(R.layout.fragment_recording_review_edit_bottomsheet, 39);
        sparseIntArray.put(R.layout.fragment_single_community_post, 40);
        sparseIntArray.put(R.layout.include_connect_button, 41);
        sparseIntArray.put(R.layout.list_item_community_generic_overflow, 42);
        sparseIntArray.put(R.layout.list_item_community_recommended_photos, 43);
        sparseIntArray.put(R.layout.list_item_connection_description_header, 44);
        sparseIntArray.put(R.layout.notification_connect, 45);
        sparseIntArray.put(R.layout.notification_divider, 46);
        sparseIntArray.put(R.layout.notification_header, 47);
        sparseIntArray.put(R.layout.notification_row, 48);
        sparseIntArray.put(R.layout.notification_row_pinned_follow_request, 49);
        sparseIntArray.put(R.layout.notification_row_with_button, 50);
        sparseIntArray.put(R.layout.notification_row_with_dismiss, 51);
        sparseIntArray.put(R.layout.notification_shimmer, 52);
        sparseIntArray.put(R.layout.notification_stub, 53);
        sparseIntArray.put(R.layout.null_state_community_activity, 54);
        sparseIntArray.put(R.layout.referral_banner_container, 55);
        sparseIntArray.put(R.layout.view_all_list_item, 56);
    }

    @Override // defpackage.h68
    public final List a() {
        ArrayList arrayList = new ArrayList(9);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.denali.traditional.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.glideextensions.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.informativealertdialog.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.infra.legacy.groupie.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.infra.ui.contentlist.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.legacy.shared.databinding.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.map_ui.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.snackbar.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // defpackage.h68
    public final ek20 b(int i, View[] viewArr) {
        if (viewArr.length != 0 && a.get(i) > 0 && viewArr[0].getTag() == null) {
            k530.m("view must have a tag");
        }
        return null;
    }

    @Override // defpackage.h68
    public final ek20 c(View view, int i) {
        i94 i94Var;
        int i2 = a.get(i);
        if (i2 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i3 = (i2 - 1) / 50;
                if (i3 == 0) {
                    switch (i2) {
                        case 1:
                            if (!"layout/comment_header_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for comment_header is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL = ek20.l(view, 1, null, null);
                            w15 w15Var = new w15(null, view, 0);
                            w15Var.s = -1L;
                            ((LinearLayout) objArrL[0]).setTag(null);
                            view.setTag(R.id.dataBinding, w15Var);
                            w15Var.j();
                            return w15Var;
                        case 2:
                            if ("layout/comment_item_0".equals(tag)) {
                                return new c25(view);
                            }
                            k530.l(rr4.j(tag, "The tag for comment_item is invalid. Received: "));
                            return null;
                        case 3:
                            if (!"layout/comment_item_shimmer_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for comment_item_shimmer is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL2 = ek20.l(view, 10, null, i25.D);
                            View view2 = (View) objArrL2[1];
                            i25 i25Var = new i25(null, view, view2, (View) objArrL2[7], (ConstraintLayout) objArrL2[3], (View) objArrL2[9], (View) objArrL2[8], (View) objArrL2[5], (ConstraintLayout) objArrL2[2], (View) objArrL2[6]);
                            i25Var.C = -1L;
                            ((ShimmerFrameLayout) objArrL2[0]).setTag(null);
                            i25Var.s.setTag(null);
                            i25Var.u.setTag(null);
                            i25Var.y.setTag(null);
                            view.setTag(R.id.dataBinding, i25Var);
                            i25Var.j();
                            return i25Var;
                        case 4:
                            if (!"layout/comment_view_previous_comments_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for comment_view_previous_comments is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL3 = ek20.l(view, 1, null, null);
                            f35 f35Var = new f35(null, view, 0);
                            f35Var.s = -1L;
                            ((TextView) objArrL3[0]).setTag(null);
                            view.setTag(R.id.dataBinding, f35Var);
                            f35Var.j();
                            return f35Var;
                        case 5:
                            if ("layout/community_connection_header_0".equals(tag)) {
                                return new k55(view);
                            }
                            k530.l(rr4.j(tag, "The tag for community_connection_header is invalid. Received: "));
                            return null;
                        case 6:
                            if (!"layout/community_connection_integration_item_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for community_connection_integration_item is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL4 = ek20.l(view, 7, null, m55.F);
                            m55 m55Var = new m55(null, view, (DenaliButtonPrimaryMedium) objArrL4[3], (ShimmerFrameLayout) objArrL4[6], (ShimmerFrameLayout) objArrL4[5], (ImageView) objArrL4[1], (ShimmerFrameLayout) objArrL4[4], (TextView) objArrL4[2]);
                            m55Var.E = -1L;
                            m55Var.s.setTag(null);
                            m55Var.v.setTag(null);
                            ((ConstraintLayout) objArrL4[0]).setTag(null);
                            m55Var.x.setTag(null);
                            view.setTag(R.id.dataBinding, m55Var);
                            m55Var.j();
                            return m55Var;
                        case 7:
                            if ("layout/community_connection_item_dismissable_0".equals(tag)) {
                                return new n55(view);
                            }
                            k530.l(rr4.j(tag, "The tag for community_connection_item_dismissable is invalid. Received: "));
                            return null;
                        case 8:
                            if (!"layout/community_connection_item_non_dismissable_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for community_connection_item_non_dismissable is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL5 = ek20.l(view, 8, null, null);
                            p55 p55Var = new p55(null, view, (ConstraintLayout) objArrL5[0], (ImageView) objArrL5[1], (LottieAnimationView) objArrL5[6], (TextView) objArrL5[2], (DenaliButtonPrimarySmall) objArrL5[4], (DenaliButtonDefaultSmall) objArrL5[5], (TextView) objArrL5[3], (ImageView) objArrL5[7]);
                            p55Var.K = -1L;
                            p55Var.s.setTag(null);
                            p55Var.t.setTag(null);
                            p55Var.u.setTag(null);
                            p55Var.v.setTag(null);
                            p55Var.w.setTag(null);
                            p55Var.x.setTag(null);
                            p55Var.y.setTag(null);
                            p55Var.z.setTag(null);
                            view.setTag(R.id.dataBinding, p55Var);
                            p55Var.j();
                            return p55Var;
                        case 9:
                            if ("layout/community_connection_request_0".equals(tag)) {
                                return new r55(view);
                            }
                            k530.l(rr4.j(tag, "The tag for community_connection_request is invalid. Received: "));
                            return null;
                        case 10:
                            if (!"layout/community_connection_suggestion_shimmer_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for community_connection_suggestion_shimmer is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL6 = ek20.l(view, 6, null, t55.v);
                            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrL6[5];
                            t55 t55Var = new t55(null, view, shimmerFrameLayout);
                            t55Var.u = -1L;
                            ((ConstraintLayout) objArrL6[0]).setTag(null);
                            view.setTag(R.id.dataBinding, t55Var);
                            t55Var.j();
                            return t55Var;
                        case 11:
                            if (!"layout/community_connects_fragment_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for community_connects_fragment is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL7 = ek20.l(view, 7, null, v55.A);
                            v55 v55Var = new v55(null, view, (RecyclerView) objArrL7[1], (SwipeRefreshLayout) objArrL7[5], (SnackbarView) objArrL7[6], (RecyclerView) objArrL7[2], (Toolbar) objArrL7[4]);
                            v55Var.z = -1L;
                            v55Var.s.setTag(null);
                            ((CoordinatorLayout) objArrL7[0]).setTag(null);
                            v55Var.v.setTag(null);
                            view.setTag(R.id.dataBinding, v55Var);
                            v55Var.j();
                            return v55Var;
                        case 12:
                            if (!"layout/community_friend_suggestions_fragment_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for community_friend_suggestions_fragment is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL8 = ek20.l(view, 3, null, p85.w);
                            p85 p85Var = new p85(null, view, (RecyclerView) objArrL8[1], (Toolbar) objArrL8[2]);
                            p85Var.v = -1L;
                            p85Var.s.setTag(null);
                            ((CoordinatorLayout) objArrL8[0]).setTag(null);
                            view.setTag(R.id.dataBinding, p85Var);
                            p85Var.j();
                            return p85Var;
                        case 13:
                            if ("layout/community_member_search_item_0".equals(tag)) {
                                return new s85(view);
                            }
                            k530.l(rr4.j(tag, "The tag for community_member_search_item is invalid. Received: "));
                            return null;
                        case 14:
                            if (!"layout/community_prompt_item_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for community_prompt_item is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL9 = ek20.l(view, 4, null, pa5.w);
                            ImageView imageView = (ImageView) objArrL9[1];
                            pa5 pa5Var = new pa5(null, view, imageView, (TextView) objArrL9[3]);
                            pa5Var.v = -1L;
                            pa5Var.s.setTag(null);
                            ((CardView) objArrL9[0]).setTag(null);
                            view.setTag(R.id.dataBinding, pa5Var);
                            pa5Var.j();
                            return pa5Var;
                        case 15:
                            if (!"layout/feed_cta_header_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_cta_header is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL10 = ek20.l(view, 6, null, djc.A);
                            djc djcVar = new djc(null, view, (ComposeView) objArrL10[4], (DenaliButtonDefaultSmall) objArrL10[3], (ComposeView) objArrL10[5], (ConstraintLayout) objArrL10[0], (TextView) objArrL10[2], (TextView) objArrL10[1]);
                            djcVar.z = -1L;
                            djcVar.v.setTag(null);
                            view.setTag(R.id.dataBinding, djcVar);
                            djcVar.j();
                            return djcVar;
                        case 16:
                            if (!"layout/feed_cta_header_shimmer_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_cta_header_shimmer is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL11 = ek20.l(view, 4, null, fjc.x);
                            fjc fjcVar = new fjc(null, view, (View) objArrL11[3], (View) objArrL11[2], (View) objArrL11[1]);
                            fjcVar.w = -1L;
                            ((ShimmerFrameLayout) objArrL11[0]).setTag(null);
                            view.setTag(R.id.dataBinding, fjcVar);
                            fjcVar.j();
                            return fjcVar;
                        case 17:
                            if (!"layout/feed_follow_suggestion_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_follow_suggestion is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL12 = ek20.l(view, 9, null, ujc.L);
                            ujc ujcVar = new ujc(null, view, (FrameLayout) objArrL12[8], (CardView) objArrL12[0], (LottieAnimationView) objArrL12[7], (TextView) objArrL12[4], (TextView) objArrL12[3], (DenaliButtonPrimaryMedium) objArrL12[5], (ImageView) objArrL12[2], (DenaliButtonDefaultMedium) objArrL12[6], (ImageView) objArrL12[1]);
                            ujcVar.K = -1L;
                            ujcVar.t.setTag(null);
                            ujcVar.u.setTag(null);
                            ujcVar.v.setTag(null);
                            ujcVar.w.setTag(null);
                            ujcVar.x.setTag(null);
                            ujcVar.y.setTag(null);
                            ujcVar.z.setTag(null);
                            ujcVar.A.setTag(null);
                            view.setTag(R.id.dataBinding, ujcVar);
                            ujcVar.j();
                            return ujcVar;
                        case 18:
                            if ("layout/feed_follow_suggestion_carousel_0".equals(tag)) {
                                return new wjc(view);
                            }
                            k530.l(rr4.j(tag, "The tag for feed_follow_suggestion_carousel is invalid. Received: "));
                            return null;
                        case 19:
                            if (!"layout/feed_image_slider_card_layout_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_image_slider_card_layout is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL13 = ek20.l(view, 4, null, okc.x);
                            Object obj = objArrL13[2];
                            if (obj != null) {
                                View view3 = (View) obj;
                                int i4 = R.id.downloadIcon;
                                MapDownloadIndicatorView mapDownloadIndicatorView = (MapDownloadIndicatorView) h7z.a(view3, R.id.downloadIcon);
                                if (mapDownloadIndicatorView != null) {
                                    i4 = R.id.saveIcon;
                                    ImageView imageView2 = (ImageView) h7z.a(view3, R.id.saveIcon);
                                    if (imageView2 != null) {
                                        i94Var = new i94((ConstraintLayout) view3, mapDownloadIndicatorView, imageView2, (byte) 0);
                                    }
                                }
                                k530.j("Missing required view with ID: ".concat(view3.getResources().getResourceName(i4)));
                                return null;
                            }
                            i94Var = null;
                            okc okcVar = new okc(null, view, i94Var, (CardView) objArrL13[1], (MagicImagePager) objArrL13[3]);
                            okcVar.w = -1L;
                            okcVar.t.setTag(null);
                            ((ConstraintLayout) objArrL13[0]).setTag(null);
                            view.setTag(R.id.dataBinding, okcVar);
                            okcVar.j();
                            return okcVar;
                        case 20:
                            if (!"layout/feed_item_reaction_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_item_reaction is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL14 = ek20.l(view, 5, null, ilc.A);
                            ilc ilcVar = new ilc(null, view, (TextView) objArrL14[4], (ImageView) objArrL14[3], (TextView) objArrL14[1], (ImageView) objArrL14[2], (ConstraintLayout) objArrL14[0]);
                            ilcVar.z = -1L;
                            ilcVar.u.setTag(null);
                            ilcVar.w.setTag(null);
                            view.setTag(R.id.dataBinding, ilcVar);
                            ilcVar.j();
                            return ilcVar;
                        case 21:
                            if (!"layout/feed_multi_photo_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_multi_photo is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL15 = ek20.l(view, 4, null, null);
                            ylc ylcVar = new ylc(null, view, (ImageView) objArrL15[1], (ConstraintLayout) objArrL15[0], (ImageView) objArrL15[3], (ImageView) objArrL15[2]);
                            ylcVar.x = -1L;
                            ylcVar.s.setTag(null);
                            ylcVar.t.setTag(null);
                            ylcVar.u.setTag(null);
                            ylcVar.v.setTag(null);
                            view.setTag(R.id.dataBinding, ylcVar);
                            ylcVar.j();
                            return ylcVar;
                        case 22:
                            if (!"layout/feed_photo_gallery_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_photo_gallery is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL16 = ek20.l(view, 2, null, null);
                            pmc pmcVar = new pmc(null, view, (RecyclerView) objArrL16[1]);
                            pmcVar.t = -1L;
                            pmcVar.s.setTag(null);
                            ((ScrollView) objArrL16[0]).setTag(null);
                            view.setTag(R.id.dataBinding, pmcVar);
                            pmcVar.j();
                            return pmcVar;
                        case 23:
                            if ("layout/feed_photo_gallery_item_0".equals(tag)) {
                                return new xgu(view, (byte) 2);
                            }
                            k530.l(rr4.j(tag, "The tag for feed_photo_gallery_item is invalid. Received: "));
                            return null;
                        case 24:
                            if ("layout/feed_photo_gallery_item_v2_0".equals(tag)) {
                                return new smc(view);
                            }
                            k530.l(rr4.j(tag, "The tag for feed_photo_gallery_item_v2 is invalid. Received: "));
                            return null;
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            if (!"layout/feed_photo_item_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_photo_item is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL17 = ek20.l(view, 3, null, umc.y);
                            umc umcVar = new umc(null, view, (ImageView) objArrL17[1], (ConstraintLayout) objArrL17[0]);
                            umcVar.x = -1L;
                            umcVar.s.setTag(null);
                            umcVar.t.setTag(null);
                            view.setTag(R.id.dataBinding, umcVar);
                            umcVar.j();
                            return umcVar;
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            if (!"layout/feed_review_info_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_review_info is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL18 = ek20.l(view, 3, null, qnc.v);
                            qnc qncVar = new qnc(null, view, (ConstraintLayout) objArrL18[0], (ComposeView) objArrL18[2], (TextView) objArrL18[1]);
                            qncVar.u = -1L;
                            qncVar.s.setTag(null);
                            qncVar.t.setTag(null);
                            view.setTag(R.id.dataBinding, qncVar);
                            qncVar.j();
                            return qncVar;
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            if (!"layout/feed_review_shimmer_item_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_review_shimmer_item is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL19 = ek20.l(view, 2, null, vnc.u);
                            vnc vncVar = new vnc(null, view, 0);
                            vncVar.t = -1L;
                            ((ConstraintLayout) objArrL19[0]).setTag(null);
                            view.setTag(R.id.dataBinding, vncVar);
                            vncVar.j();
                            return vncVar;
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                            if ("layout/feed_review_text_item_0".equals(tag)) {
                                return new xnc(view);
                            }
                            k530.l(rr4.j(tag, "The tag for feed_review_text_item is invalid. Received: "));
                            return null;
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            if (!"layout/feed_shimmer_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_shimmer is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL20 = ek20.l(view, 4, null, eoc.x);
                            eoc eocVar = new eoc(null, view, (View) objArrL20[2], (View) objArrL20[3], (View) objArrL20[1]);
                            eocVar.w = -1L;
                            ((ShimmerFrameLayout) objArrL20[0]).setTag(null);
                            view.setTag(R.id.dataBinding, eocVar);
                            eocVar.j();
                            return eocVar;
                        case 30:
                            if (!"layout/feed_star_rating_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_star_rating is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL21 = ek20.l(view, 2, null, goc.v);
                            goc gocVar = new goc(null, view, (ComposeView) objArrL21[1]);
                            gocVar.u = -1L;
                            ((ConstraintLayout) objArrL21[0]).setTag(null);
                            view.setTag(R.id.dataBinding, gocVar);
                            gocVar.j();
                            return gocVar;
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                            if ("layout/feed_stub_item_0".equals(tag)) {
                                return new hoc(view);
                            }
                            k530.l(rr4.j(tag, "The tag for feed_stub_item is invalid. Received: "));
                            return null;
                        case 32:
                            if (!"layout/feed_subheader_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_subheader is invalid. Received: "));
                                return null;
                            }
                            ioc iocVar = new ioc(null, view, (TextView) ek20.l(view, 1, null, null)[0]);
                            iocVar.t = -1L;
                            iocVar.s.setTag(null);
                            view.setTag(R.id.dataBinding, iocVar);
                            iocVar.j();
                            return iocVar;
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                            if (!"layout/feed_title_and_subtitle_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for feed_title_and_subtitle is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL22 = ek20.l(view, 3, null, null);
                            koc kocVar = new koc(null, view, (TextView) objArrL22[2], (TextView) objArrL22[1]);
                            kocVar.w = -1L;
                            ((ConstraintLayout) objArrL22[0]).setTag(null);
                            kocVar.s.setTag(null);
                            kocVar.t.setTag(null);
                            view.setTag(R.id.dataBinding, kocVar);
                            kocVar.j();
                            return kocVar;
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            if ("layout/feed_trail_card_0".equals(tag)) {
                                return new poc(view);
                            }
                            k530.l(rr4.j(tag, "The tag for feed_trail_card is invalid. Received: "));
                            return null;
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                            if ("layout/fragment_connect_permissions_0".equals(tag)) {
                                return new svd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_connect_permissions is invalid. Received: "));
                            return null;
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                            if ("layout/fragment_connect_suggestions_0".equals(tag)) {
                                return new uvd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_connect_suggestions is invalid. Received: "));
                            return null;
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            if (!"layout/fragment_notifications_inbox_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for fragment_notifications_inbox is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL23 = ek20.l(view, 7, null, sxd.B);
                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrL23[2];
                            RecyclerView recyclerView = (RecyclerView) objArrL23[3];
                            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) objArrL23[1];
                            Object obj2 = objArrL23[4];
                            sxd sxdVar = new sxd(null, view, linearLayoutCompat, recyclerView, swipeRefreshLayout, obj2 != null ? pw9.a((View) obj2) : null, (Toolbar) objArrL23[6]);
                            sxdVar.A = -1L;
                            sxdVar.s.setTag(null);
                            ((CoordinatorLayout) objArrL23[0]).setTag(null);
                            sxdVar.t.setTag(null);
                            sxdVar.u.setTag(null);
                            view.setTag(R.id.dataBinding, sxdVar);
                            sxdVar.j();
                            return sxdVar;
                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                            if (!"layout/fragment_paged_community_feed_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for fragment_paged_community_feed is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL24 = ek20.l(view, 4, null, xxd.y);
                            xxd xxdVar = new xxd(null, view, (SnackbarView) objArrL24[2], (RecyclerView) objArrL24[3], (SwipeRefreshLayout) objArrL24[1]);
                            xxdVar.x = -1L;
                            xxdVar.s.setTag(null);
                            xxdVar.u.setTag(null);
                            ((ConstraintLayout) objArrL24[0]).setTag(null);
                            view.setTag(R.id.dataBinding, xxdVar);
                            xxdVar.j();
                            return xxdVar;
                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                            if ("layout/fragment_recording_review_edit_bottomsheet_0".equals(tag)) {
                                return new gyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_recording_review_edit_bottomsheet is invalid. Received: "));
                            return null;
                        case 40:
                            if (!"layout/fragment_single_community_post_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for fragment_single_community_post is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL25 = ek20.l(view, 9, null, vyd.D);
                            vyd vydVar = new vyd(null, view, (SnackbarView) objArrL25[6], (View) objArrL25[7], (TextInputEditText) objArrL25[8], (TextInputLayout) objArrL25[2], (RecyclerView) objArrL25[5], (SwipeRefreshLayout) objArrL25[1], (Toolbar) objArrL25[4]);
                            vydVar.C = -1L;
                            ((CoordinatorLayout) objArrL25[0]).setTag(null);
                            vydVar.v.setTag(null);
                            vydVar.x.setTag(null);
                            view.setTag(R.id.dataBinding, vydVar);
                            vydVar.j();
                            return vydVar;
                        case 41:
                            if ("layout/include_connect_button_0".equals(tag)) {
                                return new yhg(view);
                            }
                            k530.l(rr4.j(tag, "The tag for include_connect_button is invalid. Received: "));
                            return null;
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                            if (!"layout/list_item_community_generic_overflow_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for list_item_community_generic_overflow is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL26 = ek20.l(view, 2, null, null);
                            pii piiVar = new pii(null, view, (ImageView) objArrL26[1]);
                            piiVar.v = -1L;
                            piiVar.s.setTag(null);
                            ((ConstraintLayout) objArrL26[0]).setTag(null);
                            view.setTag(R.id.dataBinding, piiVar);
                            piiVar.j();
                            return piiVar;
                        case ct10.UUID_FIELD_NUMBER /* 43 */:
                            if (!"layout/list_item_community_recommended_photos_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for list_item_community_recommended_photos is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL27 = ek20.l(view, 3, null, rii.u);
                            rii riiVar = new rii(null, view, 0);
                            riiVar.t = -1L;
                            ((ConstraintLayout) objArrL27[0]).setTag(null);
                            view.setTag(R.id.dataBinding, riiVar);
                            riiVar.j();
                            return riiVar;
                        case 44:
                            if (!"layout/list_item_connection_description_header_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for list_item_connection_description_header is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL28 = ek20.l(view, 2, null, null);
                            sii siiVar = new sii(null, view, (TextView) objArrL28[1]);
                            siiVar.u = -1L;
                            ((ConstraintLayout) objArrL28[0]).setTag(null);
                            siiVar.s.setTag(null);
                            view.setTag(R.id.dataBinding, siiVar);
                            siiVar.j();
                            return siiVar;
                        case 45:
                            if (!"layout/notification_connect_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for notification_connect is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL29 = ek20.l(view, 4, null, s8n.z);
                            s8n s8nVar = new s8n(null, view, (ConstraintLayout) objArrL29[0], (TextView) objArrL29[1], (TextView) objArrL29[2], (FrameLayout) objArrL29[3]);
                            s8nVar.y = -1L;
                            s8nVar.s.setTag(null);
                            s8nVar.t.setTag(null);
                            s8nVar.u.setTag(null);
                            view.setTag(R.id.dataBinding, s8nVar);
                            s8nVar.j();
                            return s8nVar;
                        case 46:
                            if (!"layout/notification_divider_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for notification_divider is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL30 = ek20.l(view, 1, null, null);
                            w8n w8nVar = new w8n(null, view, 0);
                            w8nVar.s = -1L;
                            ((ConstraintLayout) objArrL30[0]).setTag(null);
                            view.setTag(R.id.dataBinding, w8nVar);
                            w8nVar.j();
                            return w8nVar;
                        case 47:
                            if ("layout/notification_header_0".equals(tag)) {
                                return new c9n(view);
                            }
                            k530.l(rr4.j(tag, "The tag for notification_header is invalid. Received: "));
                            return null;
                        case 48:
                            if (!"layout/notification_row_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for notification_row is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL31 = ek20.l(view, 8, null, han.F);
                            han hanVar = new han(null, view, (AppCompatImageView) objArrL31[2], (LottieAnimationView) objArrL31[5], (TextView) objArrL31[7], (ConstraintLayout) objArrL31[0], (DenaliButtonPrimarySmall) objArrL31[3], (DenaliButtonDefaultSmall) objArrL31[4], (MultiUserAvatar) objArrL31[1], (ImageView) objArrL31[6]);
                            hanVar.E = -1L;
                            hanVar.s.setTag(null);
                            hanVar.t.setTag(null);
                            hanVar.v.setTag(null);
                            hanVar.w.setTag(null);
                            hanVar.x.setTag(null);
                            hanVar.y.setTag(null);
                            hanVar.z.setTag(null);
                            view.setTag(R.id.dataBinding, hanVar);
                            hanVar.j();
                            return hanVar;
                        case 49:
                            if (!"layout/notification_row_pinned_follow_request_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for notification_row_pinned_follow_request is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL32 = ek20.l(view, 5, null, oan.z);
                            oan oanVar = new oan(null, view, (ConstraintLayout) objArrL32[0], (TextView) objArrL32[2], (View) objArrL32[4], (TextView) objArrL32[3], (MultiUserAvatar) objArrL32[1]);
                            oanVar.y = -1L;
                            oanVar.s.setTag(null);
                            view.setTag(R.id.dataBinding, oanVar);
                            oanVar.j();
                            return oanVar;
                        case 50:
                            if ("layout/notification_row_with_button_0".equals(tag)) {
                                return new pan(view);
                            }
                            k530.l(rr4.j(tag, "The tag for notification_row_with_button is invalid. Received: "));
                            return null;
                    }
                }
                if (i3 == 1) {
                    switch (i2) {
                        case 51:
                            if ("layout/notification_row_with_dismiss_0".equals(tag)) {
                                return new qan(view);
                            }
                            k530.l(rr4.j(tag, "The tag for notification_row_with_dismiss is invalid. Received: "));
                            return null;
                        case 52:
                            if (!"layout/notification_shimmer_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for notification_shimmer is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL33 = ek20.l(view, 4, null, hcn.x);
                            hcn hcnVar = new hcn(null, view, (View) objArrL33[2], (View) objArrL33[3], (View) objArrL33[1]);
                            hcnVar.w = -1L;
                            ((ShimmerFrameLayout) objArrL33[0]).setTag(null);
                            view.setTag(R.id.dataBinding, hcnVar);
                            hcnVar.j();
                            return hcnVar;
                        case 53:
                            if ("layout/notification_stub_0".equals(tag)) {
                                return new lcn(view, (byte) 0);
                            }
                            k530.l(rr4.j(tag, "The tag for notification_stub is invalid. Received: "));
                            return null;
                        case 54:
                            if ("layout/null_state_community_activity_0".equals(tag)) {
                                return new ken(view);
                            }
                            k530.l(rr4.j(tag, "The tag for null_state_community_activity is invalid. Received: "));
                            return null;
                        case 55:
                            if (!"layout/referral_banner_container_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for referral_banner_container is invalid. Received: "));
                                return null;
                            }
                            ils ilsVar = new ils(null, view, (FrameLayout) ek20.l(view, 1, null, null)[0]);
                            ilsVar.v = -1L;
                            ilsVar.s.setTag(null);
                            view.setTag(R.id.dataBinding, ilsVar);
                            ilsVar.j();
                            return ilsVar;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            if ("layout/view_all_list_item_0".equals(tag)) {
                                return new bj20(view);
                            }
                            k530.l(rr4.j(tag, "The tag for view_all_list_item is invalid. Received: "));
                            return null;
                    }
                }
            } else {
                k530.m("view must have a tag");
            }
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) p68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
