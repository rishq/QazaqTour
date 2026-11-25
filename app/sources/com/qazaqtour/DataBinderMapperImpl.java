package com.qazaqtour;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.common.logger.LogPriority;
import com.mapbox.maps.MapView;
import defpackage.a1z;
import defpackage.a2e;
import defpackage.a6q;
import defpackage.aig;
import defpackage.awd;
import defpackage.ayd;
import defpackage.b0e;
import defpackage.bbn;
import defpackage.bjc;
import defpackage.bt20;
import defpackage.bxd;
import defpackage.csj;
import defpackage.ct10;
import defpackage.dc6;
import defpackage.dyd;
import defpackage.e6q;
import defpackage.ed6;
import defpackage.ei3;
import defpackage.eiz;
import defpackage.ek20;
import defpackage.en;
import defpackage.esj;
import defpackage.eu7;
import defpackage.ewd;
import defpackage.eyd;
import defpackage.fie;
import defpackage.fiz;
import defpackage.fsj;
import defpackage.fwd;
import defpackage.fz9;
import defpackage.fzf;
import defpackage.g6q;
import defpackage.giz;
import defpackage.h68;
import defpackage.hfi;
import defpackage.hod;
import defpackage.hwd;
import defpackage.hyd;
import defpackage.i520;
import defpackage.ic6;
import defpackage.iyd;
import defpackage.izd;
import defpackage.jyd;
import defpackage.k530;
import defpackage.kxd;
import defpackage.kzd;
import defpackage.l7p;
import defpackage.lcn;
import defpackage.lg;
import defpackage.lyd;
import defpackage.men;
import defpackage.mwd;
import defpackage.n4p;
import defpackage.nc6;
import defpackage.ndp;
import defpackage.nvd;
import defpackage.nxd;
import defpackage.nyd;
import defpackage.o68;
import defpackage.om00;
import defpackage.oxd;
import defpackage.p7r;
import defpackage.phs;
import defpackage.q6q;
import defpackage.qcr;
import defpackage.qei;
import defpackage.qhs;
import defpackage.qt6;
import defpackage.qxd;
import defpackage.qyd;
import defpackage.qyr;
import defpackage.r22;
import defpackage.rbk;
import defpackage.rhs;
import defpackage.ri3;
import defpackage.rpj;
import defpackage.rr4;
import defpackage.sa6;
import defpackage.sb00;
import defpackage.sgw;
import defpackage.smt;
import defpackage.st4;
import defpackage.syd;
import defpackage.tek;
import defpackage.tj;
import defpackage.to9;
import defpackage.u3h;
import defpackage.u8e;
import defpackage.vdq;
import defpackage.w3h;
import defpackage.w8e;
import defpackage.wcs;
import defpackage.wvd;
import defpackage.wx6;
import defpackage.xgu;
import defpackage.xs20;
import defpackage.ycr;
import defpackage.ydr;
import defpackage.ynd;
import defpackage.yvd;
import defpackage.z9k;
import defpackage.zhg;
import defpackage.zki;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends h68 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(101);
        a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_card_skeleton_loader, 1);
        sparseIntArray.put(R.layout.activity_recording_details, 2);
        sparseIntArray.put(R.layout.activity_user_content_list, 3);
        sparseIntArray.put(R.layout.area_trail_list_activity, 4);
        sparseIntArray.put(R.layout.bottom_sheet_edit_profile_photo_option_fragment, 5);
        sparseIntArray.put(R.layout.bottomsheet_elevation_graph_with_viewmodel, 6);
        sparseIntArray.put(R.layout.collab_list_bubble_stack_container, 7);
        sparseIntArray.put(R.layout.content_card_end_button, 8);
        sparseIntArray.put(R.layout.content_list_bottomsheet_sort_menu, 9);
        sparseIntArray.put(R.layout.content_list_create_list_item, 10);
        sparseIntArray.put(R.layout.content_list_filter_sort_bar, 11);
        sparseIntArray.put(R.layout.content_list_fragment, 12);
        sparseIntArray.put(R.layout.create_list_fragment, 13);
        sparseIntArray.put(R.layout.crop_recording_fragment, 14);
        sparseIntArray.put(R.layout.custom_routes_cta_container, 15);
        sparseIntArray.put(R.layout.downloaded_maps_plus_upsell_null_state, 16);
        sparseIntArray.put(R.layout.edit_profile_fragment, 17);
        sparseIntArray.put(R.layout.feed_content_cards, 18);
        sparseIntArray.put(R.layout.follow_list_fragment, 19);
        sparseIntArray.put(R.layout.follow_lists_fragment, 20);
        sparseIntArray.put(R.layout.fragment_all_trails_settings, 21);
        sparseIntArray.put(R.layout.fragment_connections_list_overflow, 22);
        sparseIntArray.put(R.layout.fragment_contact_settings, 23);
        sparseIntArray.put(R.layout.fragment_container, 24);
        sparseIntArray.put(R.layout.fragment_facebook_connection, 25);
        sparseIntArray.put(R.layout.fragment_friends_on_qazaqtour_list, 26);
        sparseIntArray.put(R.layout.fragment_gdpr_email_signup, 27);
        sparseIntArray.put(R.layout.fragment_log_level_picker, 28);
        sparseIntArray.put(R.layout.fragment_navigation_units, 29);
        sparseIntArray.put(R.layout.fragment_navigator_list_details, 30);
        sparseIntArray.put(R.layout.fragment_navigator_settings, 31);
        sparseIntArray.put(R.layout.fragment_new_followers_list, 32);
        sparseIntArray.put(R.layout.fragment_notification_settings, 33);
        sparseIntArray.put(R.layout.fragment_privacy_preference, 34);
        sparseIntArray.put(R.layout.fragment_recording_details, 35);
        sparseIntArray.put(R.layout.fragment_recording_edit, 36);
        sparseIntArray.put(R.layout.fragment_recording_save_flow, 37);
        sparseIntArray.put(R.layout.fragment_recording_save_rating, 38);
        sparseIntArray.put(R.layout.fragment_recording_share, 39);
        sparseIntArray.put(R.layout.fragment_refer, 40);
        sparseIntArray.put(R.layout.fragment_referral_dashboard, 41);
        sparseIntArray.put(R.layout.fragment_remove_contacts, 42);
        sparseIntArray.put(R.layout.fragment_sandbox, 43);
        sparseIntArray.put(R.layout.fragment_trail_conditions_info_bottom_sheet, 44);
        sparseIntArray.put(R.layout.fragment_trail_review, 45);
        sparseIntArray.put(R.layout.fragment_user_detail, 46);
        sparseIntArray.put(R.layout.full_profile_photo, 47);
        sparseIntArray.put(R.layout.gallery_pager_fragment, 48);
        sparseIntArray.put(R.layout.gallery_pager_item, 49);
        sparseIntArray.put(R.layout.generic_compose_view_container, 50);
        sparseIntArray.put(R.layout.homepage_map_bottom_sheet, 51);
        sparseIntArray.put(R.layout.include_review_comment_default, 52);
        sparseIntArray.put(R.layout.include_review_comment_first_review, 53);
        sparseIntArray.put(R.layout.item_photo_collection, 54);
        sparseIntArray.put(R.layout.item_photo_collection_rounded, 55);
        sparseIntArray.put(R.layout.list, 56);
        sparseIntArray.put(R.layout.list_content_with_collapsing_header, 57);
        sparseIntArray.put(R.layout.list_map_view_fragment, 58);
        sparseIntArray.put(R.layout.map_bottom_sheet, 59);
        sparseIntArray.put(R.layout.map_card_layout, 60);
        sparseIntArray.put(R.layout.map_card_loading_layout, 61);
        sparseIntArray.put(R.layout.map_card_skeleton_loader, 62);
        sparseIntArray.put(R.layout.map_search_result_bottom_sheet, 63);
        sparseIntArray.put(R.layout.map_stats_with_binding, 64);
        sparseIntArray.put(R.layout.map_waypoint_list_item, 65);
        sparseIntArray.put(R.layout.notification_settings_disabled, 66);
        sparseIntArray.put(R.layout.null_state_container, 67);
        sparseIntArray.put(R.layout.park_activity, 68);
        sparseIntArray.put(R.layout.park_details_activity, 69);
        sparseIntArray.put(R.layout.park_full_card, 70);
        sparseIntArray.put(R.layout.park_mini_card, 71);
        sparseIntArray.put(R.layout.photo_bottom_details_view, 72);
        sparseIntArray.put(R.layout.photo_bottom_details_view_multiline, 73);
        sparseIntArray.put(R.layout.photo_bottom_sheet_container, 74);
        sparseIntArray.put(R.layout.photo_exhibit_item, 75);
        sparseIntArray.put(R.layout.plain_groupie_list_page, 76);
        sparseIntArray.put(R.layout.privacy_preference_option, 77);
        sparseIntArray.put(R.layout.profile_connect_button_medium, 78);
        sparseIntArray.put(R.layout.profile_feed_list_layout, 79);
        sparseIntArray.put(R.layout.profile_photos_list_layout, 80);
        sparseIntArray.put(R.layout.ratings_breakdown, 81);
        sparseIntArray.put(R.layout.recording_detail_toolbar, 82);
        sparseIntArray.put(R.layout.recording_save_flow_name, 83);
        sparseIntArray.put(R.layout.recording_save_flow_photos, 84);
        sparseIntArray.put(R.layout.recording_save_flow_review, 85);
        sparseIntArray.put(R.layout.referral_banner_shimmer_container, 86);
        sparseIntArray.put(R.layout.review_list_item_shimmer, 87);
        sparseIntArray.put(R.layout.sandbox_title_large, 88);
        sparseIntArray.put(R.layout.sandbox_title_small, 89);
        sparseIntArray.put(R.layout.single_waypoint_bottom_sheet, 90);
        sparseIntArray.put(R.layout.toolbar, 91);
        sparseIntArray.put(R.layout.trail_card_shimmer, 92);
        sparseIntArray.put(R.layout.trail_card_shimmer_new, 93);
        sparseIntArray.put(R.layout.trail_card_skeleton_loader, 94);
        sparseIntArray.put(R.layout.trail_condition_shimmer, 95);
        sparseIntArray.put(R.layout.trail_mini_card, 96);
        sparseIntArray.put(R.layout.trailcard_bottomsheet_with_viewmodel, 97);
        sparseIntArray.put(R.layout.trails_flyover_fragment_main, 98);
        sparseIntArray.put(R.layout.user_review_list_item_layout, 99);
        sparseIntArray.put(R.layout.waypoint_list_bottom_sheet, 100);
        sparseIntArray.put(R.layout.waypoint_list_item_shimmer, 101);
    }

    @Override // defpackage.h68
    public final List a() {
        ArrayList arrayList = new ArrayList(15);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.cmty.general.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.denali.traditional.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.feature.settings.facebook.ui.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.feature.settings.notifications.ui.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.feature.settings.privacy.ui.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.glideextensions.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.informativealertdialog.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.infra.legacy.groupie.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.infra.ui.contentlist.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.legacy.shared.databinding.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.map_ui.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.privacylineitem.DataBinderMapperImpl());
        arrayList.add(new com.qazaqtour.progresstrackerwidget.DataBinderMapperImpl());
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
        int i2 = a.get(i);
        if (i2 > 0) {
            Object tag = view.getTag();
            if (tag != null) {
                int i3 = (i2 - 1) / 50;
                if (i3 == 0) {
                    switch (i2) {
                        case 1:
                            if ("layout/activity_card_skeleton_loader_0".equals(tag)) {
                                return new lg(view);
                            }
                            k530.l(rr4.j(tag, "The tag for activity_card_skeleton_loader is invalid. Received: "));
                            return null;
                        case 2:
                            if ("layout/activity_recording_details_0".equals(tag)) {
                                return new tj(view);
                            }
                            k530.l(rr4.j(tag, "The tag for activity_recording_details is invalid. Received: "));
                            return null;
                        case 3:
                            if ("layout/activity_user_content_list_0".equals(tag)) {
                                return new en(view);
                            }
                            k530.l(rr4.j(tag, "The tag for activity_user_content_list is invalid. Received: "));
                            return null;
                        case 4:
                            if ("layout/area_trail_list_activity_0".equals(tag)) {
                                return new r22(view);
                            }
                            k530.l(rr4.j(tag, "The tag for area_trail_list_activity is invalid. Received: "));
                            return null;
                        case 5:
                            if ("layout/bottom_sheet_edit_profile_photo_option_fragment_0".equals(tag)) {
                                return new ei3(view);
                            }
                            k530.l(rr4.j(tag, "The tag for bottom_sheet_edit_profile_photo_option_fragment is invalid. Received: "));
                            return null;
                        case 6:
                            if ("layout/bottomsheet_elevation_graph_with_viewmodel_0".equals(tag)) {
                                return new ri3(view);
                            }
                            k530.l(rr4.j(tag, "The tag for bottomsheet_elevation_graph_with_viewmodel is invalid. Received: "));
                            return null;
                        case 7:
                            if ("layout/collab_list_bubble_stack_container_0".equals(tag)) {
                                return new st4(view);
                            }
                            k530.l(rr4.j(tag, "The tag for collab_list_bubble_stack_container is invalid. Received: "));
                            return null;
                        case 8:
                            if ("layout/content_card_end_button_0".equals(tag)) {
                                return new sa6(view);
                            }
                            k530.l(rr4.j(tag, "The tag for content_card_end_button is invalid. Received: "));
                            return null;
                        case 9:
                            if ("layout/content_list_bottomsheet_sort_menu_0".equals(tag)) {
                                return new dc6(view);
                            }
                            k530.l(rr4.j(tag, "The tag for content_list_bottomsheet_sort_menu is invalid. Received: "));
                            return null;
                        case 10:
                            if ("layout/content_list_create_list_item_0".equals(tag)) {
                                return new ic6(view);
                            }
                            k530.l(rr4.j(tag, "The tag for content_list_create_list_item is invalid. Received: "));
                            return null;
                        case 11:
                            if ("layout/content_list_filter_sort_bar_0".equals(tag)) {
                                return new nc6(view);
                            }
                            k530.l(rr4.j(tag, "The tag for content_list_filter_sort_bar is invalid. Received: "));
                            return null;
                        case 12:
                            if ("layout/content_list_fragment_0".equals(tag)) {
                                return new ed6(view);
                            }
                            k530.l(rr4.j(tag, "The tag for content_list_fragment is invalid. Received: "));
                            return null;
                        case 13:
                            if ("layout/create_list_fragment_0".equals(tag)) {
                                return new qt6(view);
                            }
                            k530.l(rr4.j(tag, "The tag for create_list_fragment is invalid. Received: "));
                            return null;
                        case 14:
                            if ("layout/crop_recording_fragment_0".equals(tag)) {
                                return new wx6(view);
                            }
                            k530.l(rr4.j(tag, "The tag for crop_recording_fragment is invalid. Received: "));
                            return null;
                        case 15:
                            if ("layout/custom_routes_cta_container_0".equals(tag)) {
                                return new eu7(view);
                            }
                            k530.l(rr4.j(tag, "The tag for custom_routes_cta_container is invalid. Received: "));
                            return null;
                        case 16:
                            if ("layout/downloaded_maps_plus_upsell_null_state_0".equals(tag)) {
                                return new to9(view);
                            }
                            k530.l(rr4.j(tag, "The tag for downloaded_maps_plus_upsell_null_state is invalid. Received: "));
                            return null;
                        case 17:
                            if ("layout/edit_profile_fragment_0".equals(tag)) {
                                return new fz9(view);
                            }
                            k530.l(rr4.j(tag, "The tag for edit_profile_fragment is invalid. Received: "));
                            return null;
                        case 18:
                            if ("layout/feed_content_cards_0".equals(tag)) {
                                return new bjc(view, (byte) 0);
                            }
                            k530.l(rr4.j(tag, "The tag for feed_content_cards is invalid. Received: "));
                            return null;
                        case 19:
                            if ("layout/follow_list_fragment_0".equals(tag)) {
                                return new ynd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for follow_list_fragment is invalid. Received: "));
                            return null;
                        case 20:
                            if ("layout/follow_lists_fragment_0".equals(tag)) {
                                return new hod(view);
                            }
                            k530.l(rr4.j(tag, "The tag for follow_lists_fragment is invalid. Received: "));
                            return null;
                        case 21:
                            if ("layout/fragment_all_trails_settings_0".equals(tag)) {
                                return new nvd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_all_trails_settings is invalid. Received: "));
                            return null;
                        case 22:
                            if ("layout/fragment_connections_list_overflow_0".equals(tag)) {
                                return new wvd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_connections_list_overflow is invalid. Received: "));
                            return null;
                        case 23:
                            if ("layout/fragment_contact_settings_0".equals(tag)) {
                                return new yvd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_contact_settings is invalid. Received: "));
                            return null;
                        case 24:
                            if (!"layout/fragment_container_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for fragment_container is invalid. Received: "));
                                return null;
                            }
                            awd awdVar = new awd(null, view, (FrameLayout) ek20.l(view, 1, null, null)[0]);
                            awdVar.t = -1L;
                            awdVar.s.setTag(null);
                            view.setTag(R.id.dataBinding, awdVar);
                            awdVar.j();
                            return awdVar;
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            if ("layout/fragment_facebook_connection_0".equals(tag)) {
                                return new ewd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_facebook_connection is invalid. Received: "));
                            return null;
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            if ("layout/fragment_friends_on_qazaqtour_list_0".equals(tag)) {
                                return new fwd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_friends_on_qazaqtour_list is invalid. Received: "));
                            return null;
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            if ("layout/fragment_gdpr_email_signup_0".equals(tag)) {
                                return new hwd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_gdpr_email_signup is invalid. Received: "));
                            return null;
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                            if ("layout/fragment_log_level_picker_0".equals(tag)) {
                                return new mwd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_log_level_picker is invalid. Received: "));
                            return null;
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            if ("layout/fragment_navigation_units_0".equals(tag)) {
                                return new bxd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_navigation_units is invalid. Received: "));
                            return null;
                        case 30:
                            if ("layout/fragment_navigator_list_details_0".equals(tag)) {
                                return new kxd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_navigator_list_details is invalid. Received: "));
                            return null;
                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                            if ("layout/fragment_navigator_settings_0".equals(tag)) {
                                return new nxd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_navigator_settings is invalid. Received: "));
                            return null;
                        case 32:
                            if ("layout/fragment_new_followers_list_0".equals(tag)) {
                                return new oxd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_new_followers_list is invalid. Received: "));
                            return null;
                        case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                            if ("layout/fragment_notification_settings_0".equals(tag)) {
                                return new qxd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_notification_settings is invalid. Received: "));
                            return null;
                        case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            if ("layout/fragment_privacy_preference_0".equals(tag)) {
                                return new ayd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_privacy_preference is invalid. Received: "));
                            return null;
                        case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                            if ("layout/fragment_recording_details_0".equals(tag)) {
                                return new dyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_recording_details is invalid. Received: "));
                            return null;
                        case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                            if ("layout/fragment_recording_edit_0".equals(tag)) {
                                return new eyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_recording_edit is invalid. Received: "));
                            return null;
                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            if ("layout/fragment_recording_save_flow_0".equals(tag)) {
                                return new hyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_recording_save_flow is invalid. Received: "));
                            return null;
                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                            if ("layout/fragment_recording_save_rating_0".equals(tag)) {
                                return new iyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_recording_save_rating is invalid. Received: "));
                            return null;
                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                            if ("layout/fragment_recording_share_0".equals(tag)) {
                                return new jyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_recording_share is invalid. Received: "));
                            return null;
                        case 40:
                            if ("layout/fragment_refer_0".equals(tag)) {
                                return new lyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_refer is invalid. Received: "));
                            return null;
                        case 41:
                            if ("layout/fragment_referral_dashboard_0".equals(tag)) {
                                return new nyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_referral_dashboard is invalid. Received: "));
                            return null;
                        case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                            if ("layout/fragment_remove_contacts_0".equals(tag)) {
                                return new qyd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_remove_contacts is invalid. Received: "));
                            return null;
                        case ct10.UUID_FIELD_NUMBER /* 43 */:
                            if ("layout/fragment_sandbox_0".equals(tag)) {
                                return new syd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_sandbox is invalid. Received: "));
                            return null;
                        case 44:
                            if ("layout/fragment_trail_conditions_info_bottom_sheet_0".equals(tag)) {
                                return new izd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_trail_conditions_info_bottom_sheet is invalid. Received: "));
                            return null;
                        case 45:
                            if ("layout/fragment_trail_review_0".equals(tag)) {
                                return new kzd(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_trail_review is invalid. Received: "));
                            return null;
                        case 46:
                            if ("layout/fragment_user_detail_0".equals(tag)) {
                                return new b0e(view);
                            }
                            k530.l(rr4.j(tag, "The tag for fragment_user_detail is invalid. Received: "));
                            return null;
                        case 47:
                            if ("layout/full_profile_photo_0".equals(tag)) {
                                return new a2e(view);
                            }
                            k530.l(rr4.j(tag, "The tag for full_profile_photo is invalid. Received: "));
                            return null;
                        case 48:
                            if ("layout/gallery_pager_fragment_0".equals(tag)) {
                                return new u8e(view);
                            }
                            k530.l(rr4.j(tag, "The tag for gallery_pager_fragment is invalid. Received: "));
                            return null;
                        case 49:
                            if ("layout/gallery_pager_item_0".equals(tag)) {
                                return new w8e(view);
                            }
                            k530.l(rr4.j(tag, "The tag for gallery_pager_item is invalid. Received: "));
                            return null;
                        case 50:
                            if ("layout/generic_compose_view_container_0".equals(tag)) {
                                return new fie(view);
                            }
                            k530.l(rr4.j(tag, "The tag for generic_compose_view_container is invalid. Received: "));
                            return null;
                    }
                }
                if (i3 == 1) {
                    switch (i2) {
                        case 51:
                            if (!"layout/homepage_map_bottom_sheet_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for homepage_map_bottom_sheet is invalid. Received: "));
                                return null;
                            }
                            Object[] objArrL = ek20.l(view, 3, null, fzf.u);
                            FrameLayout frameLayout = (FrameLayout) objArrL[2];
                            fzf fzfVar = new fzf(null, view, frameLayout);
                            fzfVar.t = -1L;
                            ((ConstraintLayout) objArrL[0]).setTag(null);
                            view.setTag(R.id.dataBinding, fzfVar);
                            fzfVar.j();
                            return fzfVar;
                        case 52:
                            if ("layout/include_review_comment_default_0".equals(tag)) {
                                return new zhg(view);
                            }
                            k530.l(rr4.j(tag, "The tag for include_review_comment_default is invalid. Received: "));
                            return null;
                        case 53:
                            if ("layout/include_review_comment_first_review_0".equals(tag)) {
                                return new aig(view);
                            }
                            k530.l(rr4.j(tag, "The tag for include_review_comment_first_review is invalid. Received: "));
                            return null;
                        case 54:
                            if ("layout/item_photo_collection_0".equals(tag)) {
                                return new u3h(view);
                            }
                            k530.l(rr4.j(tag, "The tag for item_photo_collection is invalid. Received: "));
                            return null;
                        case 55:
                            if ("layout/item_photo_collection_rounded_0".equals(tag)) {
                                return new w3h(view);
                            }
                            k530.l(rr4.j(tag, "The tag for item_photo_collection_rounded is invalid. Received: "));
                            return null;
                        case SyslogConstants.LOG_NEWS /* 56 */:
                            if ("layout/list_0".equals(tag)) {
                                return new qei(view);
                            }
                            k530.l(rr4.j(tag, "The tag for list is invalid. Received: "));
                            return null;
                        case 57:
                            if ("layout/list_content_with_collapsing_header_0".equals(tag)) {
                                return new hfi(view);
                            }
                            k530.l(rr4.j(tag, "The tag for list_content_with_collapsing_header is invalid. Received: "));
                            return null;
                        case 58:
                            if ("layout/list_map_view_fragment_0".equals(tag)) {
                                return new zki(view);
                            }
                            k530.l(rr4.j(tag, "The tag for list_map_view_fragment is invalid. Received: "));
                            return null;
                        case 59:
                            if ("layout/map_bottom_sheet_0".equals(tag)) {
                                return new rpj(view);
                            }
                            k530.l(rr4.j(tag, "The tag for map_bottom_sheet is invalid. Received: "));
                            return null;
                        case MapView.DEFAULT_FPS /* 60 */:
                            if ("layout/map_card_layout_0".equals(tag)) {
                                return new csj(view);
                            }
                            k530.l(rr4.j(tag, "The tag for map_card_layout is invalid. Received: "));
                            return null;
                        case 61:
                            if ("layout/map_card_loading_layout_0".equals(tag)) {
                                return new esj(view);
                            }
                            k530.l(rr4.j(tag, "The tag for map_card_loading_layout is invalid. Received: "));
                            return null;
                        case 62:
                            if ("layout/map_card_skeleton_loader_0".equals(tag)) {
                                return new fsj(view);
                            }
                            k530.l(rr4.j(tag, "The tag for map_card_skeleton_loader is invalid. Received: "));
                            return null;
                        case 63:
                            if ("layout/map_search_result_bottom_sheet_0".equals(tag)) {
                                return new z9k(view);
                            }
                            k530.l(rr4.j(tag, "The tag for map_search_result_bottom_sheet is invalid. Received: "));
                            return null;
                        case 64:
                            if ("layout/map_stats_with_binding_0".equals(tag)) {
                                return new rbk(view);
                            }
                            k530.l(rr4.j(tag, "The tag for map_stats_with_binding is invalid. Received: "));
                            return null;
                        case 65:
                            if ("layout/map_waypoint_list_item_0".equals(tag)) {
                                return new tek(view);
                            }
                            k530.l(rr4.j(tag, "The tag for map_waypoint_list_item is invalid. Received: "));
                            return null;
                        case 66:
                            if ("layout/notification_settings_disabled_0".equals(tag)) {
                                return new bbn(view);
                            }
                            k530.l(rr4.j(tag, "The tag for notification_settings_disabled is invalid. Received: "));
                            return null;
                        case 67:
                            if ("layout/null_state_container_0".equals(tag)) {
                                return new men(view);
                            }
                            k530.l(rr4.j(tag, "The tag for null_state_container is invalid. Received: "));
                            return null;
                        case 68:
                            if ("layout/park_activity_0".equals(tag)) {
                                return new n4p(view);
                            }
                            k530.l(rr4.j(tag, "The tag for park_activity is invalid. Received: "));
                            return null;
                        case 69:
                            if ("layout/park_details_activity_0".equals(tag)) {
                                return new l7p(view);
                            }
                            k530.l(rr4.j(tag, "The tag for park_details_activity is invalid. Received: "));
                            return null;
                        case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                            if ("layout/park_full_card_0".equals(tag)) {
                                return new ndp(view, (byte) 0);
                            }
                            k530.l(rr4.j(tag, "The tag for park_full_card is invalid. Received: "));
                            return null;
                        case 71:
                            if ("layout/park_mini_card_0".equals(tag)) {
                                return new ndp(view, (byte) 1);
                            }
                            k530.l(rr4.j(tag, "The tag for park_mini_card is invalid. Received: "));
                            return null;
                        case SyslogConstants.LOG_CRON /* 72 */:
                            if ("layout/photo_bottom_details_view_0".equals(tag)) {
                                return new a6q(view);
                            }
                            k530.l(rr4.j(tag, "The tag for photo_bottom_details_view is invalid. Received: "));
                            return null;
                        case 73:
                            if ("layout/photo_bottom_details_view_multiline_0".equals(tag)) {
                                return new e6q(view);
                            }
                            k530.l(rr4.j(tag, "The tag for photo_bottom_details_view_multiline is invalid. Received: "));
                            return null;
                        case 74:
                            if ("layout/photo_bottom_sheet_container_0".equals(tag)) {
                                return new g6q(view);
                            }
                            k530.l(rr4.j(tag, "The tag for photo_bottom_sheet_container is invalid. Received: "));
                            return null;
                        case 75:
                            if ("layout/photo_exhibit_item_0".equals(tag)) {
                                return new q6q(view);
                            }
                            k530.l(rr4.j(tag, "The tag for photo_exhibit_item is invalid. Received: "));
                            return null;
                        case 76:
                            if ("layout/plain_groupie_list_page_0".equals(tag)) {
                                return new vdq(view);
                            }
                            k530.l(rr4.j(tag, "The tag for plain_groupie_list_page is invalid. Received: "));
                            return null;
                        case 77:
                            if ("layout/privacy_preference_option_0".equals(tag)) {
                                return new p7r(view);
                            }
                            k530.l(rr4.j(tag, "The tag for privacy_preference_option is invalid. Received: "));
                            return null;
                        case 78:
                            if ("layout/profile_connect_button_medium_0".equals(tag)) {
                                return new qcr(view);
                            }
                            k530.l(rr4.j(tag, "The tag for profile_connect_button_medium is invalid. Received: "));
                            return null;
                        case 79:
                            if ("layout/profile_feed_list_layout_0".equals(tag)) {
                                return new ycr(view);
                            }
                            k530.l(rr4.j(tag, "The tag for profile_feed_list_layout is invalid. Received: "));
                            return null;
                        case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                            if ("layout/profile_photos_list_layout_0".equals(tag)) {
                                return new ydr(view);
                            }
                            k530.l(rr4.j(tag, "The tag for profile_photos_list_layout is invalid. Received: "));
                            return null;
                        case 81:
                            if ("layout/ratings_breakdown_0".equals(tag)) {
                                return new qyr(view);
                            }
                            k530.l(rr4.j(tag, "The tag for ratings_breakdown is invalid. Received: "));
                            return null;
                        case 82:
                            if ("layout/recording_detail_toolbar_0".equals(tag)) {
                                return new wcs(view);
                            }
                            k530.l(rr4.j(tag, "The tag for recording_detail_toolbar is invalid. Received: "));
                            return null;
                        case 83:
                            if ("layout/recording_save_flow_name_0".equals(tag)) {
                                return new phs(view);
                            }
                            k530.l(rr4.j(tag, "The tag for recording_save_flow_name is invalid. Received: "));
                            return null;
                        case 84:
                            if ("layout/recording_save_flow_photos_0".equals(tag)) {
                                return new qhs(view);
                            }
                            k530.l(rr4.j(tag, "The tag for recording_save_flow_photos is invalid. Received: "));
                            return null;
                        case 85:
                            if ("layout/recording_save_flow_review_0".equals(tag)) {
                                return new rhs(view);
                            }
                            k530.l(rr4.j(tag, "The tag for recording_save_flow_review is invalid. Received: "));
                            return null;
                        case 86:
                            if ("layout/referral_banner_shimmer_container_0".equals(tag)) {
                                return new lcn(view, (byte) 1);
                            }
                            k530.l(rr4.j(tag, "The tag for referral_banner_shimmer_container is invalid. Received: "));
                            return null;
                        case 87:
                            if ("layout/review_list_item_shimmer_0".equals(tag)) {
                                return new smt(view);
                            }
                            k530.l(rr4.j(tag, "The tag for review_list_item_shimmer is invalid. Received: "));
                            return null;
                        case SyslogConstants.LOG_FTP /* 88 */:
                            if ("layout/sandbox_title_large_0".equals(tag)) {
                                return new xgu(view, (byte) 0);
                            }
                            k530.l(rr4.j(tag, "The tag for sandbox_title_large is invalid. Received: "));
                            return null;
                        case 89:
                            if ("layout/sandbox_title_small_0".equals(tag)) {
                                return new xgu(view, (byte) 1);
                            }
                            k530.l(rr4.j(tag, "The tag for sandbox_title_small is invalid. Received: "));
                            return null;
                        case 90:
                            if ("layout/single_waypoint_bottom_sheet_0".equals(tag)) {
                                return new sgw(view);
                            }
                            k530.l(rr4.j(tag, "The tag for single_waypoint_bottom_sheet is invalid. Received: "));
                            return null;
                        case 91:
                            if ("layout/toolbar_0".equals(tag)) {
                                return new a1z(view);
                            }
                            k530.l(rr4.j(tag, "The tag for toolbar is invalid. Received: "));
                            return null;
                        case 92:
                            if ("layout/trail_card_shimmer_0".equals(tag)) {
                                return new eiz(view);
                            }
                            k530.l(rr4.j(tag, "The tag for trail_card_shimmer is invalid. Received: "));
                            return null;
                        case 93:
                            if ("layout/trail_card_shimmer_new_0".equals(tag)) {
                                return new fiz(view);
                            }
                            k530.l(rr4.j(tag, "The tag for trail_card_shimmer_new is invalid. Received: "));
                            return null;
                        case 94:
                            if (!"layout/trail_card_skeleton_loader_0".equals(tag)) {
                                k530.l(rr4.j(tag, "The tag for trail_card_skeleton_loader is invalid. Received: "));
                                return null;
                            }
                            giz gizVar = new giz(null, view, (ComposeView) ek20.l(view, 1, null, null)[0]);
                            gizVar.t = -1L;
                            gizVar.s.setTag(null);
                            view.setTag(R.id.dataBinding, gizVar);
                            gizVar.j();
                            return gizVar;
                        case 95:
                            if ("layout/trail_condition_shimmer_0".equals(tag)) {
                                return new ndp(view, (byte) 2);
                            }
                            k530.l(rr4.j(tag, "The tag for trail_condition_shimmer is invalid. Received: "));
                            return null;
                        case SyslogConstants.LOG_NTP /* 96 */:
                            if ("layout/trail_mini_card_0".equals(tag)) {
                                return new sb00(view);
                            }
                            k530.l(rr4.j(tag, "The tag for trail_mini_card is invalid. Received: "));
                            return null;
                        case 97:
                            if ("layout/trailcard_bottomsheet_with_viewmodel_0".equals(tag)) {
                                return new bjc(view, (byte) 1);
                            }
                            k530.l(rr4.j(tag, "The tag for trailcard_bottomsheet_with_viewmodel is invalid. Received: "));
                            return null;
                        case 98:
                            if ("layout/trails_flyover_fragment_main_0".equals(tag)) {
                                return new om00(view);
                            }
                            k530.l(rr4.j(tag, "The tag for trails_flyover_fragment_main is invalid. Received: "));
                            return null;
                        case LogPriority.NONE /* 99 */:
                            if ("layout/user_review_list_item_layout_0".equals(tag)) {
                                return new i520(view);
                            }
                            k530.l(rr4.j(tag, "The tag for user_review_list_item_layout is invalid. Received: "));
                            return null;
                        case 100:
                            if ("layout/waypoint_list_bottom_sheet_0".equals(tag)) {
                                return new xs20(view);
                            }
                            k530.l(rr4.j(tag, "The tag for waypoint_list_bottom_sheet is invalid. Received: "));
                            return null;
                    }
                }
                if (i3 == 2 && i2 == 101) {
                    if ("layout/waypoint_list_item_shimmer_0".equals(tag)) {
                        return new bt20(view);
                    }
                    k530.l(rr4.j(tag, "The tag for waypoint_list_item_shimmer is invalid. Received: "));
                    return null;
                }
            } else {
                k530.m("view must have a tag");
            }
        }
        return null;
    }

    @Override // defpackage.h68
    public final int d(String str) {
        Integer num = (Integer) o68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
