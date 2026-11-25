package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uln implements sy0, xa0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ uln(byte b) {
        this.a = b;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        switch (this.a) {
            case 0:
                gb0Var.b("observation camera info clicked", u.w(gb0Var));
                break;
            case 1:
                gb0Var.b("observation id loading state viewed", u.w(gb0Var));
                break;
            case 2:
                gb0Var.b("observation id notification shown", u.w(gb0Var));
                break;
            case 3:
                gb0Var.b("observation id offline result modal viewed", u.w(gb0Var));
                break;
            case 4:
                gb0Var.b("payment selection method dismissed", u.w(gb0Var));
                break;
            case 5:
                gb0Var.b("post nav modal tapped", u.w(gb0Var));
                break;
            case 6:
                gb0Var.b("post nav modal viewed", u.w(gb0Var));
                break;
            case 7:
                gb0Var.b("privacy settings page viewed", u.w(gb0Var));
                break;
            case 8:
                gb0Var.b("pro downgrade", u.w(gb0Var));
                break;
            case 9:
                gb0Var.b("pro onboarding profile menu screen viewed", u.w(gb0Var));
                break;
            case 10:
                gb0Var.b("profile edit viewed", u.w(gb0Var));
                break;
            case 11:
                gb0Var.b("profile overflow menu edit profile selected", u.w(gb0Var));
                break;
            case 12:
                gb0Var.b("profile photo update menu album selected", u.w(gb0Var));
                break;
            case 13:
                gb0Var.b("profile photo update camera selected", u.w(gb0Var));
                break;
            case 14:
                gb0Var.b("profile photo update menu cancel selected", u.w(gb0Var));
                break;
            case 15:
                gb0Var.b("profile photo update menu selected", u.w(gb0Var));
                break;
            case 16:
                gb0Var.b("profile updated", u.w(gb0Var));
                break;
            case 17:
                gb0Var.b("referral dashboard viewed", u.w(gb0Var));
                break;
            case 18:
                gb0Var.b("referral how it works viewed", u.w(gb0Var));
                break;
            case 19:
                gb0Var.b("rei connect account button clicked", u.w(gb0Var));
                break;
            case 20:
                gb0Var.b("rei find member id button clicked", u.w(gb0Var));
                break;
            case 21:
                gb0Var.b("review flow recent reviews tapped", u.w(gb0Var));
                break;
            case 22:
                gb0Var.b("route assistant split menu tapped", u.w(gb0Var));
                break;
            case 23:
                gb0Var.b("saved areas section clicked", u.w(gb0Var));
                break;
            case 24:
                gb0Var.b("saved lists custom routes build cta clicked", u.w(gb0Var));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                gb0Var.b("saved search box clicked", u.w(gb0Var));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                gb0Var.b("saved tab clicked", u.w(gb0Var));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                gb0Var.b("settings facebook page viewed", u.w(gb0Var));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                gb0Var.b("share user close", u.w(gb0Var));
                break;
            default:
                gb0Var.b("tagalong recipient link opened", u.w(gb0Var));
                break;
        }
    }

    @Override // defpackage.sy0
    public final String c() {
        switch (this.a) {
            case 0:
                aaa aaaVar = aaa.b;
                return u.g(aaaVar, "ObservationCameraInfoClicked : ", aaaVar);
            case 1:
                aaa aaaVar2 = aaa.b;
                return u.g(aaaVar2, "ObservationIDLoadingStateViewed : ", aaaVar2);
            case 2:
                aaa aaaVar3 = aaa.b;
                return u.g(aaaVar3, "ObservationIDNotificationShown : ", aaaVar3);
            case 3:
                aaa aaaVar4 = aaa.b;
                return u.g(aaaVar4, "ObservationIDOfflineResultModalViewed : ", aaaVar4);
            case 4:
                aaa aaaVar5 = aaa.b;
                return u.g(aaaVar5, "PaymentSelectionMethodDismissed : ", aaaVar5);
            case 5:
                aaa aaaVar6 = aaa.b;
                return u.g(aaaVar6, "PostNavModalTapped : ", aaaVar6);
            case 6:
                aaa aaaVar7 = aaa.b;
                return u.g(aaaVar7, "PostNavModalViewed : ", aaaVar7);
            case 7:
                aaa aaaVar8 = aaa.b;
                return u.g(aaaVar8, "PrivacySettingsPageViewed : ", aaaVar8);
            case 8:
                aaa aaaVar9 = aaa.b;
                return u.g(aaaVar9, "ProDowngrade : ", aaaVar9);
            case 9:
                aaa aaaVar10 = aaa.b;
                return u.g(aaaVar10, "ProOnboardingProfileMenuScreenViewed : ", aaaVar10);
            case 10:
                aaa aaaVar11 = aaa.b;
                return u.g(aaaVar11, "ProfileEditViewed : ", aaaVar11);
            case 11:
                aaa aaaVar12 = aaa.b;
                return u.g(aaaVar12, "ProfileOverflowMenuEditProfileSelected : ", aaaVar12);
            case 12:
                aaa aaaVar13 = aaa.b;
                return u.g(aaaVar13, "ProfilePhotoUpdateMenuAlbumSelected : ", aaaVar13);
            case 13:
                aaa aaaVar14 = aaa.b;
                return u.g(aaaVar14, "ProfilePhotoUpdateMenuCameraSelected : ", aaaVar14);
            case 14:
                aaa aaaVar15 = aaa.b;
                return u.g(aaaVar15, "ProfilePhotoUpdateMenuCancelSelected : ", aaaVar15);
            case 15:
                aaa aaaVar16 = aaa.b;
                return u.g(aaaVar16, "ProfilePhotoUpdateMenuSelected : ", aaaVar16);
            case 16:
                aaa aaaVar17 = aaa.b;
                return u.g(aaaVar17, "ProfileUpdated : ", aaaVar17);
            case 17:
                aaa aaaVar18 = aaa.b;
                return u.g(aaaVar18, "ReferralDashboardViewed : ", aaaVar18);
            case 18:
                aaa aaaVar19 = aaa.b;
                return u.g(aaaVar19, "ReferralHowItWorksViewed : ", aaaVar19);
            case 19:
                aaa aaaVar20 = aaa.b;
                return u.g(aaaVar20, "ReiConnectAccountButtonClicked : ", aaaVar20);
            case 20:
                aaa aaaVar21 = aaa.b;
                return u.g(aaaVar21, "ReiFindMemberIdButtonClicked : ", aaaVar21);
            case 21:
                aaa aaaVar22 = aaa.b;
                return u.g(aaaVar22, "ReviewFlowRecentReviewsTapped : ", aaaVar22);
            case 22:
                aaa aaaVar23 = aaa.b;
                return u.g(aaaVar23, "RouteAssistantSplitMenuTapped : ", aaaVar23);
            case 23:
                aaa aaaVar24 = aaa.b;
                return u.g(aaaVar24, "SavedAreasSectionClicked : ", aaaVar24);
            case 24:
                aaa aaaVar25 = aaa.b;
                return u.g(aaaVar25, "SavedListsCustomRoutesBuildCTAClicked : ", aaaVar25);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                aaa aaaVar26 = aaa.b;
                return u.g(aaaVar26, "SavedSearchBoxClicked : ", aaaVar26);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                aaa aaaVar27 = aaa.b;
                return u.g(aaaVar27, "SavedTabClicked : ", aaaVar27);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                aaa aaaVar28 = aaa.b;
                return u.g(aaaVar28, "SettingsFacebookPageViewed : ", aaaVar28);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                aaa aaaVar29 = aaa.b;
                return u.g(aaaVar29, "ShareUserClose : ", aaaVar29);
            default:
                aaa aaaVar30 = aaa.b;
                return u.g(aaaVar30, "TagalongRecipientLinkOpened : ", aaaVar30);
        }
    }
}
