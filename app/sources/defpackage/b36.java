package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b36 extends vb3 {
    public final /* synthetic */ byte e;

    public /* synthetic */ b36() {
        this.e = (byte) 4;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        switch (this.e) {
            case 0:
                s55 s55Var = (s55) dj20Var;
                s55Var.getClass();
                s55Var.s.setVisibility(0);
                break;
            case 1:
                ((mbn) dj20Var).getClass();
                break;
            case 2:
                ((sbn) dj20Var).getClass();
                break;
            case 3:
                ((ryr) dj20Var).getClass();
                break;
            default:
                ((hoc) dj20Var).getClass();
                break;
        }
    }

    @Override // defpackage.ub3
    public final int j() {
        switch (this.e) {
            case 0:
                return R.layout.community_connection_suggestion_shimmer;
            case 1:
                return R.layout.notification_settings_header_shimmer;
            case 2:
                return R.layout.notification_settings_row_shimmer;
            case 3:
                return R.layout.ratings_breakdown_shimmer;
            default:
                return R.layout.feed_stub_item;
        }
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        switch (this.e) {
            case 0:
                view.getClass();
                int i = s55.t;
                DataBinderMapperImpl dataBinderMapperImpl = z68.a;
                s55 s55Var = (s55) ek20.c(null, view, R.layout.community_connection_suggestion_shimmer);
                s55Var.getClass();
                return s55Var;
            case 1:
                view.getClass();
                int i2 = mbn.s;
                DataBinderMapperImpl dataBinderMapperImpl2 = z68.a;
                return (mbn) ek20.c(null, view, R.layout.notification_settings_header_shimmer);
            case 2:
                view.getClass();
                int i3 = sbn.t;
                DataBinderMapperImpl dataBinderMapperImpl3 = z68.a;
                return (sbn) ek20.c(null, view, R.layout.notification_settings_row_shimmer);
            case 3:
                view.getClass();
                int i4 = R.id.fiveStars;
                View viewA = h7z.a(view, R.id.fiveStars);
                if (viewA != null) {
                    yxd.b(viewA);
                    i4 = R.id.fourStars;
                    View viewA2 = h7z.a(view, R.id.fourStars);
                    if (viewA2 != null) {
                        yxd.b(viewA2);
                        i4 = R.id.numReviewsShimmer;
                        View viewA3 = h7z.a(view, R.id.numReviewsShimmer);
                        if (viewA3 != null) {
                            i4 = R.id.oneStar;
                            View viewA4 = h7z.a(view, R.id.oneStar);
                            if (viewA4 != null) {
                                yxd.b(viewA4);
                                i4 = R.id.overallRatingShimmer;
                                View viewA5 = h7z.a(view, R.id.overallRatingShimmer);
                                if (viewA5 != null) {
                                    i4 = R.id.ratingBar;
                                    View viewA6 = h7z.a(view, R.id.ratingBar);
                                    if (viewA6 != null) {
                                        i4 = R.id.threeStars;
                                        View viewA7 = h7z.a(view, R.id.threeStars);
                                        if (viewA7 != null) {
                                            yxd.b(viewA7);
                                            i4 = R.id.twoStars;
                                            View viewA8 = h7z.a(view, R.id.twoStars);
                                            if (viewA8 != null) {
                                                yxd.b(viewA8);
                                                return new ryr((ShimmerFrameLayout) view, viewA3, viewA5, viewA6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                k530.j("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
                return null;
            default:
                view.getClass();
                int i5 = hoc.u;
                DataBinderMapperImpl dataBinderMapperImpl4 = z68.a;
                hoc hocVar = (hoc) ek20.c(null, view, R.layout.feed_stub_item);
                hocVar.getClass();
                return hocVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b36(long j, byte b) {
        super(j);
        this.e = b;
    }
}
