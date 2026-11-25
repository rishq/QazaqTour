package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.detail.HeaderScrollingConstraintLayout;
import com.qazaqtour.bannertoolbar.BannerToolbar;
import com.qazaqtour.denali.view.DenaliTabLayout;
import com.qazaqtour.multiuseravatar.HorizontalMultiUserAvatar;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b0e extends a0e {
    public static final SparseIntArray z;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.profileTabSection, 1);
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.plusBannerCompose, 3);
        sparseIntArray.put(R.id.offlineToastComposeView, 4);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0362 A[PHI: r10
  0x0362: PHI (r10v11 int) = (r10v9 int), (r10v12 int) binds: [B:107:0x0296, B:117:0x02d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:145:0x037c A[PHI: r10
  0x037c: PHI (r10v7 int) = (r10v6 int), (r10v9 int) binds: [B:81:0x01f6, B:83:0x0203] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x03a6 A[PHI: r9
  0x03a6: PHI (r9v13 int) = (r9v12 int), (r9v15 int), (r9v25 int) binds: [B:27:0x00b0, B:29:0x00b9, B:47:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x03bb A[PHI: r7
  0x03bb: PHI (r7v3 int) = 
  (r7v2 int)
  (r7v4 int)
  (r7v5 int)
  (r7v6 int)
  (r7v7 int)
  (r7v8 int)
  (r7v9 int)
  (r7v10 int)
  (r7v11 int)
  (r7v12 int)
 binds: [B:7:0x0035, B:9:0x003e, B:11:0x004a, B:13:0x0055, B:15:0x0061, B:17:0x006c, B:19:0x0079, B:21:0x0086, B:23:0x0093, B:25:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    public b0e(View view) throws Throwable {
        Throwable th;
        ker kerVar;
        Object[] objArrL = ek20.l(view, 5, null, z);
        ComposeView composeView = (ComposeView) objArrL[4];
        ComposeView composeView2 = (ComposeView) objArrL[3];
        Object obj = objArrL[1];
        if (obj != null) {
            View view2 = (View) obj;
            int i = R.id.chevron;
            ImageView imageView = (ImageView) h7z.a(view2, R.id.chevron);
            if (imageView != null) {
                int i2 = R.id.composeViewLogbookButton;
                ComposeView composeView3 = (ComposeView) h7z.a(view2, R.id.composeViewLogbookButton);
                if (composeView3 != null) {
                    i2 = R.id.divider;
                    View viewA = h7z.a(view2, R.id.divider);
                    if (viewA != null) {
                        i2 = R.id.dividerContainer;
                        FrameLayout frameLayout = (FrameLayout) h7z.a(view2, R.id.dividerContainer);
                        if (frameLayout != null) {
                            i2 = R.id.elements_header_stats;
                            if (((Barrier) h7z.a(view2, R.id.elements_header_stats)) != null) {
                                i2 = R.id.headerContainer;
                                FrameLayout frameLayout2 = (FrameLayout) h7z.a(view2, R.id.headerContainer);
                                if (frameLayout2 != null) {
                                    i2 = R.id.header_layout_content;
                                    if (((HeaderScrollingConstraintLayout) h7z.a(view2, R.id.header_layout_content)) != null) {
                                        i2 = R.id.no_content_view_pager;
                                        ComposeView composeView4 = (ComposeView) h7z.a(view2, R.id.no_content_view_pager);
                                        if (composeView4 != null) {
                                            i2 = R.id.null_state_view_group;
                                            NestedScrollView nestedScrollView = (NestedScrollView) h7z.a(view2, R.id.null_state_view_group);
                                            if (nestedScrollView != null) {
                                                i2 = R.id.profileAppBarLayout;
                                                AppBarLayout appBarLayout = (AppBarLayout) h7z.a(view2, R.id.profileAppBarLayout);
                                                if (appBarLayout != null) {
                                                    i2 = R.id.profile_body_shimmer;
                                                    View viewA2 = h7z.a(view2, R.id.profile_body_shimmer);
                                                    if (viewA2 != null) {
                                                        pcr pcrVar = new pcr((ShimmerFrameLayout) viewA2);
                                                        int i3 = R.id.profileCollapsingToolbar;
                                                        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) h7z.a(view2, R.id.profileCollapsingToolbar);
                                                        if (collapsingToolbarLayout != null) {
                                                            i3 = R.id.profile_header_shimmer;
                                                            View viewA3 = h7z.a(view2, R.id.profile_header_shimmer);
                                                            if (viewA3 != null) {
                                                                int i4 = R.id.followStatusButtonShimmer;
                                                                View viewA4 = h7z.a(viewA3, R.id.followStatusButtonShimmer);
                                                                if (viewA4 != null) {
                                                                    i4 = R.id.headerFollowersShimmer;
                                                                    View viewA5 = h7z.a(viewA3, R.id.headerFollowersShimmer);
                                                                    if (viewA5 != null) {
                                                                        i4 = R.id.headerFollowingFollowersSeparatorShimmer;
                                                                        View viewA6 = h7z.a(viewA3, R.id.headerFollowingFollowersSeparatorShimmer);
                                                                        if (viewA6 != null) {
                                                                            i4 = R.id.headerFollowingShimmer;
                                                                            View viewA7 = h7z.a(viewA3, R.id.headerFollowingShimmer);
                                                                            if (viewA7 != null) {
                                                                                i4 = R.id.headerLocationTextShimmer;
                                                                                View viewA8 = h7z.a(viewA3, R.id.headerLocationTextShimmer);
                                                                                if (viewA8 != null) {
                                                                                    i4 = R.id.headerNameShimmer;
                                                                                    View viewA9 = h7z.a(viewA3, R.id.headerNameShimmer);
                                                                                    if (viewA9 != null) {
                                                                                        i4 = R.id.headerProfileImageShimmer;
                                                                                        View viewA10 = h7z.a(viewA3, R.id.headerProfileImageShimmer);
                                                                                        if (viewA10 != null) {
                                                                                            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewA3;
                                                                                            i4 = R.id.mutualFollowersWidgetShimmer;
                                                                                            View viewA11 = h7z.a(viewA3, R.id.mutualFollowersWidgetShimmer);
                                                                                            if (viewA11 != null) {
                                                                                                edr edrVar = new edr(shimmerFrameLayout, viewA4, viewA5, viewA6, viewA7, viewA8, viewA9, viewA10, shimmerFrameLayout, viewA11);
                                                                                                i3 = R.id.profileHeaderView;
                                                                                                View viewA12 = h7z.a(view2, R.id.profileHeaderView);
                                                                                                if (viewA12 != null) {
                                                                                                    int i5 = R.id.composeViewContainerBadge;
                                                                                                    ComposeView composeView5 = (ComposeView) h7z.a(viewA12, R.id.composeViewContainerBadge);
                                                                                                    if (composeView5 != null) {
                                                                                                        i5 = R.id.followStatsContainer;
                                                                                                        FlexboxLayout flexboxLayout = (FlexboxLayout) h7z.a(viewA12, R.id.followStatsContainer);
                                                                                                        if (flexboxLayout != null) {
                                                                                                            i5 = R.id.followersContainer;
                                                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) h7z.a(viewA12, R.id.followersContainer);
                                                                                                            if (constraintLayout != null) {
                                                                                                                i5 = R.id.followersLabelText;
                                                                                                                if (((TextView) h7z.a(viewA12, R.id.followersLabelText)) != null) {
                                                                                                                    i5 = R.id.followersNumberText;
                                                                                                                    TextView textView = (TextView) h7z.a(viewA12, R.id.followersNumberText);
                                                                                                                    if (textView != null) {
                                                                                                                        i5 = R.id.followingContainer;
                                                                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) h7z.a(viewA12, R.id.followingContainer);
                                                                                                                        if (constraintLayout2 != null) {
                                                                                                                            i5 = R.id.followingLabelText;
                                                                                                                            if (((TextView) h7z.a(viewA12, R.id.followingLabelText)) != null) {
                                                                                                                                i5 = R.id.followingNumberText;
                                                                                                                                TextView textView2 = (TextView) h7z.a(viewA12, R.id.followingNumberText);
                                                                                                                                if (textView2 != null) {
                                                                                                                                    i5 = R.id.headerFollowButton;
                                                                                                                                    View viewA13 = h7z.a(viewA12, R.id.headerFollowButton);
                                                                                                                                    if (viewA13 != null) {
                                                                                                                                        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
                                                                                                                                        qcr qcrVar = (qcr) ek20.c(null, viewA13, R.layout.profile_connect_button_medium);
                                                                                                                                        i5 = R.id.headerFollowingFollowersSeparator;
                                                                                                                                        View viewA14 = h7z.a(viewA12, R.id.headerFollowingFollowersSeparator);
                                                                                                                                        if (viewA14 != null) {
                                                                                                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) viewA12;
                                                                                                                                            i5 = R.id.headerLocationText;
                                                                                                                                            TextView textView3 = (TextView) h7z.a(viewA12, R.id.headerLocationText);
                                                                                                                                            if (textView3 != null) {
                                                                                                                                                i5 = R.id.headerNameText;
                                                                                                                                                TextView textView4 = (TextView) h7z.a(viewA12, R.id.headerNameText);
                                                                                                                                                if (textView4 != null) {
                                                                                                                                                    i5 = R.id.headerProfileImage;
                                                                                                                                                    ImageView imageView2 = (ImageView) h7z.a(viewA12, R.id.headerProfileImage);
                                                                                                                                                    if (imageView2 != null) {
                                                                                                                                                        i5 = R.id.mutualFollowersWidget;
                                                                                                                                                        HorizontalMultiUserAvatar horizontalMultiUserAvatar = (HorizontalMultiUserAvatar) h7z.a(viewA12, R.id.mutualFollowersWidget);
                                                                                                                                                        if (horizontalMultiUserAvatar != null) {
                                                                                                                                                            fdr fdrVar = new fdr(constraintLayout3, composeView5, flexboxLayout, constraintLayout, textView, constraintLayout2, textView2, qcrVar, viewA14, constraintLayout3, textView3, textView4, imageView2, horizontalMultiUserAvatar);
                                                                                                                                                            i = R.id.profile_stats_large_widget;
                                                                                                                                                            View viewA15 = h7z.a(view2, R.id.profile_stats_large_widget);
                                                                                                                                                            if (viewA15 != null) {
                                                                                                                                                                int i6 = R.id.centerGuideline;
                                                                                                                                                                if (((Guideline) h7z.a(viewA15, R.id.centerGuideline)) != null) {
                                                                                                                                                                    int i7 = R.id.chevron;
                                                                                                                                                                    if (((ImageFilterView) h7z.a(viewA15, R.id.chevron)) != null) {
                                                                                                                                                                        i7 = R.id.firstStat;
                                                                                                                                                                        TextView textView5 = (TextView) h7z.a(viewA15, R.id.firstStat);
                                                                                                                                                                        if (textView5 != null) {
                                                                                                                                                                            th = null;
                                                                                                                                                                            int i8 = R.id.firstStatLabel;
                                                                                                                                                                            TextView textView6 = (TextView) h7z.a(viewA15, R.id.firstStatLabel);
                                                                                                                                                                            if (textView6 != null) {
                                                                                                                                                                                i8 = R.id.heading;
                                                                                                                                                                                TextView textView7 = (TextView) h7z.a(viewA15, R.id.heading);
                                                                                                                                                                                if (textView7 != null) {
                                                                                                                                                                                    TextView textView8 = (TextView) h7z.a(viewA15, R.id.secondStat);
                                                                                                                                                                                    if (textView8 != null) {
                                                                                                                                                                                        i8 = R.id.secondStatLabel;
                                                                                                                                                                                        TextView textView9 = (TextView) h7z.a(viewA15, R.id.secondStatLabel);
                                                                                                                                                                                        if (textView9 != null) {
                                                                                                                                                                                            p03 p03Var = new p03((ConstraintLayout) viewA15, textView5, textView6, textView7, textView8, textView9);
                                                                                                                                                                                            i3 = R.id.profile_stats_split_widget;
                                                                                                                                                                                            View viewA16 = h7z.a(view2, R.id.profile_stats_split_widget);
                                                                                                                                                                                            if (viewA16 != null) {
                                                                                                                                                                                                CardView cardView = (CardView) h7z.a(viewA16, R.id.activitiesCard);
                                                                                                                                                                                                if (cardView == null) {
                                                                                                                                                                                                    i6 = R.id.activitiesCard;
                                                                                                                                                                                                } else if (((Guideline) h7z.a(viewA16, R.id.centerGuideline)) != null) {
                                                                                                                                                                                                    i6 = R.id.centerGuidelineOuter;
                                                                                                                                                                                                    if (((Guideline) h7z.a(viewA16, R.id.centerGuidelineOuter)) != null) {
                                                                                                                                                                                                        i6 = R.id.clMain;
                                                                                                                                                                                                        if (((ConstraintLayout) h7z.a(viewA16, R.id.clMain)) != null) {
                                                                                                                                                                                                            i6 = R.id.firstChevron;
                                                                                                                                                                                                            if (((ImageFilterView) h7z.a(viewA16, R.id.firstChevron)) != null) {
                                                                                                                                                                                                                i6 = R.id.firstHeading;
                                                                                                                                                                                                                if (((TextView) h7z.a(viewA16, R.id.firstHeading)) != null) {
                                                                                                                                                                                                                    TextView textView10 = (TextView) h7z.a(viewA16, R.id.firstStat);
                                                                                                                                                                                                                    if (textView10 != null) {
                                                                                                                                                                                                                        i6 = R.id.firstStatLabel;
                                                                                                                                                                                                                        TextView textView11 = (TextView) h7z.a(viewA16, R.id.firstStatLabel);
                                                                                                                                                                                                                        if (textView11 != null) {
                                                                                                                                                                                                                            i6 = R.id.listsCard;
                                                                                                                                                                                                                            CardView cardView2 = (CardView) h7z.a(viewA16, R.id.listsCard);
                                                                                                                                                                                                                            if (cardView2 != null) {
                                                                                                                                                                                                                                i6 = R.id.secondChevron;
                                                                                                                                                                                                                                if (((ImageFilterView) h7z.a(viewA16, R.id.secondChevron)) != null) {
                                                                                                                                                                                                                                    i6 = R.id.secondHeading;
                                                                                                                                                                                                                                    if (((TextView) h7z.a(viewA16, R.id.secondHeading)) != null) {
                                                                                                                                                                                                                                        i7 = R.id.secondStat;
                                                                                                                                                                                                                                        TextView textView12 = (TextView) h7z.a(viewA16, R.id.secondStat);
                                                                                                                                                                                                                                        if (textView12 != null) {
                                                                                                                                                                                                                                            i6 = R.id.secondStatLabel;
                                                                                                                                                                                                                                            TextView textView13 = (TextView) h7z.a(viewA16, R.id.secondStatLabel);
                                                                                                                                                                                                                                            if (textView13 != null) {
                                                                                                                                                                                                                                                pvd pvdVar = new pvd((ConstraintLayout) viewA16, cardView, textView10, textView11, cardView2, textView12, textView13, (byte) 1);
                                                                                                                                                                                                                                                i = R.id.profileTabLayout;
                                                                                                                                                                                                                                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) h7z.a(view2, R.id.profileTabLayout);
                                                                                                                                                                                                                                                if (coordinatorLayout != null) {
                                                                                                                                                                                                                                                    i = R.id.profileTabView;
                                                                                                                                                                                                                                                    DenaliTabLayout denaliTabLayout = (DenaliTabLayout) h7z.a(view2, R.id.profileTabView);
                                                                                                                                                                                                                                                    if (denaliTabLayout != null) {
                                                                                                                                                                                                                                                        i = R.id.profileTabViewContainer;
                                                                                                                                                                                                                                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) h7z.a(view2, R.id.profileTabViewContainer);
                                                                                                                                                                                                                                                        if (constraintLayout4 != null) {
                                                                                                                                                                                                                                                            i = R.id.profileUnavailableImage;
                                                                                                                                                                                                                                                            if (((ImageView) h7z.a(view2, R.id.profileUnavailableImage)) != null) {
                                                                                                                                                                                                                                                                i = R.id.profileUnavailableLayout;
                                                                                                                                                                                                                                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) h7z.a(view2, R.id.profileUnavailableLayout);
                                                                                                                                                                                                                                                                if (constraintLayout5 != null) {
                                                                                                                                                                                                                                                                    i = R.id.profileUnavailableMessage;
                                                                                                                                                                                                                                                                    if (((TextView) h7z.a(view2, R.id.profileUnavailableMessage)) != null) {
                                                                                                                                                                                                                                                                        i = R.id.profileViewPager;
                                                                                                                                                                                                                                                                        ViewPager2 viewPager2 = (ViewPager2) h7z.a(view2, R.id.profileViewPager);
                                                                                                                                                                                                                                                                        if (viewPager2 != null) {
                                                                                                                                                                                                                                                                            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view2;
                                                                                                                                                                                                                                                                            i = R.id.toolbar;
                                                                                                                                                                                                                                                                            BannerToolbar bannerToolbar = (BannerToolbar) h7z.a(view2, R.id.toolbar);
                                                                                                                                                                                                                                                                            kerVar = bannerToolbar != null ? new ker(swipeRefreshLayout, imageView, composeView3, viewA, frameLayout, frameLayout2, composeView4, nestedScrollView, appBarLayout, pcrVar, collapsingToolbarLayout, edrVar, fdrVar, p03Var, pvdVar, coordinatorLayout, denaliTabLayout, constraintLayout4, constraintLayout5, viewPager2, swipeRefreshLayout, bannerToolbar) : kerVar;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                            i6 = i7;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                        i6 = i7;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                k530.j("Missing required view with ID: ".concat(viewA16.getResources().getResourceName(i6)));
                                                                                                                                                                                                throw null;
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        i7 = R.id.secondStat;
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            i6 = i8;
                                                                                                                                                                        } else {
                                                                                                                                                                            th = null;
                                                                                                                                                                        }
                                                                                                                                                                        i6 = i7;
                                                                                                                                                                    } else {
                                                                                                                                                                        th = null;
                                                                                                                                                                        i6 = i7;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    th = null;
                                                                                                                                                                }
                                                                                                                                                                k530.j("Missing required view with ID: ".concat(viewA15.getResources().getResourceName(i6)));
                                                                                                                                                                throw th;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    k530.j("Missing required view with ID: ".concat(viewA12.getResources().getResourceName(i5)));
                                                                                                    throw null;
                                                                                                }
                                                                                                th = null;
                                                                                                i = i3;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                k530.j("Missing required view with ID: ".concat(viewA3.getResources().getResourceName(i4)));
                                                                throw null;
                                                            }
                                                            th = null;
                                                            i = i3;
                                                        } else {
                                                            th = null;
                                                            i = i3;
                                                        }
                                                    } else {
                                                        th = null;
                                                        i = i2;
                                                    }
                                                } else {
                                                    th = null;
                                                    i = i2;
                                                }
                                            } else {
                                                th = null;
                                                i = i2;
                                            }
                                        } else {
                                            th = null;
                                            i = i2;
                                        }
                                    } else {
                                        th = null;
                                        i = i2;
                                    }
                                } else {
                                    th = null;
                                    i = i2;
                                }
                            } else {
                                th = null;
                                i = i2;
                            }
                        } else {
                            th = null;
                            i = i2;
                        }
                    } else {
                        th = null;
                        i = i2;
                    }
                } else {
                    th = null;
                    i = i2;
                }
                k530.j("Missing required view with ID: ".concat(view2.getResources().getResourceName(i)));
                throw th;
            }
            th = null;
            k530.j("Missing required view with ID: ".concat(view2.getResources().getResourceName(i)));
            throw th;
        }
        th = null;
        kerVar = null;
        super(null, view, composeView, composeView2, kerVar, (ConstraintLayout) objArrL[0], (BannerToolbar) objArrL[2]);
        this.y = -1L;
        this.v.setTag(th);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.y = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.y = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
