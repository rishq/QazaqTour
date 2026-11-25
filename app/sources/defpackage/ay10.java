package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ay10 extends vb3 {
    public final wpc e;
    public final mnc f;
    public final Resources g;
    public final int h;
    public final a i;
    public final d7o j;
    public final k4o k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay10(wpc wpcVar, mnc mncVar, Resources resources, int i, a aVar, d7o d7oVar, k4o k4oVar) {
        super(wpcVar.h);
        mncVar.getClass();
        resources.getClass();
        this.e = wpcVar;
        this.f = mncVar;
        this.g = resources;
        this.h = i;
        this.i = aVar;
        this.j = d7oVar;
        this.k = k4oVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        TextView textView;
        ypc ypcVar = (ypc) dj20Var;
        ypcVar.getClass();
        mnc mncVar = this.f;
        CommunityFeedConfiguration communityFeedConfiguration = mncVar.q;
        communityFeedConfiguration.getClass();
        final tc00 tc00Var = ((communityFeedConfiguration instanceof CommunityFeedConfiguration.Local) || (communityFeedConfiguration instanceof CommunityFeedConfiguration.Timeline) || (communityFeedConfiguration instanceof CommunityFeedConfiguration.MyFeed)) ? new tc00(this, (byte) 16) : null;
        ImageView imageView = ypcVar.h;
        Resources resources = this.g;
        resources.getClass();
        ImageView imageView2 = ypcVar.d;
        final wpc wpcVar = this.e;
        String str = wpcVar.i;
        boolean z = wpcVar.j;
        oy2.y(imageView, str, lv3.b);
        final byte b = 1;
        final byte b2 = 0;
        if (tc00Var != null) {
            imageView.setClickable(true);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: aqc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Exception {
                    byte b3 = b;
                    wpc wpcVar2 = wpcVar;
                    tc00 tc00Var2 = tc00Var;
                    switch (b3) {
                        case 0:
                            tc00Var2.invoke(Long.valueOf(wpcVar2.h));
                            break;
                        default:
                            tc00Var2.invoke(Long.valueOf(wpcVar2.h));
                            break;
                    }
                }
            });
        } else {
            imageView.setClickable(false);
        }
        TextView textView2 = ypcVar.i;
        textView2.setText(wpcVar.c);
        if (tc00Var != null) {
            imageView.setClickable(true);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: aqc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Exception {
                    byte b3 = b2;
                    wpc wpcVar2 = wpcVar;
                    tc00 tc00Var2 = tc00Var;
                    switch (b3) {
                        case 0:
                            tc00Var2.invoke(Long.valueOf(wpcVar2.h));
                            break;
                        default:
                            tc00Var2.invoke(Long.valueOf(wpcVar2.h));
                            break;
                    }
                }
            });
        } else {
            textView2.setClickable(false);
        }
        final wic wicVar = mncVar.i;
        final r07 r07Var = new r07(this.j, (byte) 21);
        TextView textView3 = ypcVar.g;
        ImageView imageView3 = ypcVar.e;
        LottieAnimationView lottieAnimationView = ypcVar.f;
        TextView textView4 = ypcVar.c;
        TextView textView5 = ypcVar.b;
        String str2 = wpcVar.e;
        ey10 ey10Var = wpcVar.g;
        if (str2 == null) {
            str2 = "";
        } else if (!(ey10Var instanceof cy10)) {
            String string = resources.getString(R.string.string_with_dot, str2);
            string.getClass();
            str2 = string;
        }
        textView3.setText(str2);
        if (ey10Var != null) {
            boolean z2 = ey10Var instanceof cy10;
            final int i2 = this.h;
            if (z2) {
                textView4.setVisibility(8);
                lottieAnimationView.setVisibility(8);
                textView5.setVisibility(8);
                imageView3.setVisibility(8);
            } else if (ey10Var instanceof by10) {
                textView4.setVisibility(8);
                lottieAnimationView.setVisibility(8);
                by10 by10Var = (by10) ey10Var;
                com.qazaqtour.invalid.localmunity.service.privacy.a aVar = by10Var.c;
                boolean zF = Intrinsics.f(aVar, com.qazaqtour.invalid.localmunity.service.privacy.a.d.INSTANCE);
                String string2 = by10Var.b;
                if (!zF) {
                    string2 = resources.getString(R.string.string_with_dot, string2);
                    string2.getClass();
                }
                textView5.setText(string2);
                textView5.setVisibility(0);
                dqc.a(imageView3, aVar, resources);
            } else if (ey10Var instanceof dy10) {
                textView5.setVisibility(8);
                imageView3.setVisibility(8);
                final lr10 lr10Var = wpcVar.f;
                final dy10 dy10Var = (dy10) ey10Var;
                dy10 dy10Var2 = dy10.Loading;
                textView4.setVisibility(doy.c(dy10Var != dy10Var2));
                if (lr10Var != null) {
                    textView = textView4;
                    textView.setOnClickListener(new View.OnClickListener() { // from class: bqc
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ir10 ir10Var;
                            ir10 ir10Var2;
                            ir10 ir10Var3;
                            lr10 lr10Var2 = lr10Var;
                            hr10 hr10VarW = a3j.w(lr10Var2);
                            gr10 gr10Var = hr10VarW != null ? hr10VarW.b : null;
                            oe0 oe0Var = oe0.LocationFeed;
                            long j = lr10Var2.b.a;
                            kr10 kr10Var = lr10Var2.e;
                            oe0Var.getClass();
                            wic wicVar2 = wicVar;
                            wicVar2.getClass();
                            hz0 hz0Var = wicVar2.a;
                            Long lValueOf = Long.valueOf(i2);
                            ue0 ue0VarV = pjf.V(gr10Var);
                            String strValueOf = String.valueOf(wicVar2.e.k.p());
                            String strValueOf2 = String.valueOf(j);
                            hz0Var.b(new g55("", null, kr10Var != null ? kpx.toExtraReasonsJsonStrings(kr10Var, wicVar2.d) : null, oe0Var, lValueOf, (kr10Var == null || (ir10Var = kr10Var.a) == null) ? null : ir10Var.a, (kr10Var == null || (ir10Var3 = kr10Var.a) == null) ? null : Double.valueOf(ir10Var3.d), (kr10Var == null || (ir10Var2 = kr10Var.a) == null) ? null : ir10Var2.c, ue0VarV, strValueOf, strValueOf2));
                            r07Var.invoke(lr10Var2, dy10Var);
                        }
                    });
                } else {
                    textView = textView4;
                }
                lottieAnimationView.setVisibility(dy10Var == dy10Var2 ? 0 : 4);
                int i3 = cqc.a[dy10Var.ordinal()];
                if (i3 == 1) {
                    String string3 = resources.getString(R.string.follow_member);
                    string3.getClass();
                    textView.setText(qej.Y(string3));
                } else if (i3 == 2) {
                    String string4 = resources.getString(R.string.following);
                    string4.getClass();
                    textView.setText(qej.Y(string4));
                } else if (i3 == 3) {
                    String string5 = resources.getString(R.string.requested);
                    string5.getClass();
                    textView.setText(qej.Y(string5));
                } else if (i3 != 4) {
                    k530.a();
                    return;
                }
            }
            zpc zpcVar = new zpc(this.i, mncVar, this.k, wpcVar, i2);
            imageView2.setVisibility(doy.c(!z));
            if (z) {
                return;
            }
            imageView2.setOnClickListener(new go(zpcVar, (byte) 17));
            return;
        }
        k530.a();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_user_info;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        ay10 ay10Var = ub3Var instanceof ay10 ? (ay10) ub3Var : null;
        return Intrinsics.f(ay10Var != null ? ay10Var.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = R.id.activityName;
        TextView textView = (TextView) h7z.a(view, R.id.activityName);
        if (textView != null) {
            i = R.id.feed_social_action_link_text;
            TextView textView2 = (TextView) h7z.a(view, R.id.feed_social_action_link_text);
            if (textView2 != null) {
                i = R.id.overflowMenu;
                ImageView imageView = (ImageView) h7z.a(view, R.id.overflowMenu);
                if (imageView != null) {
                    i = R.id.privacyLevelIndicator;
                    ImageView imageView2 = (ImageView) h7z.a(view, R.id.privacyLevelIndicator);
                    if (imageView2 != null) {
                        i = R.id.socialActionLoading;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) h7z.a(view, R.id.socialActionLoading);
                        if (lottieAnimationView != null) {
                            i = R.id.timestampText;
                            TextView textView3 = (TextView) h7z.a(view, R.id.timestampText);
                            if (textView3 != null) {
                                i = R.id.userImageThumbnail;
                                ImageView imageView3 = (ImageView) h7z.a(view, R.id.userImageThumbnail);
                                if (imageView3 != null) {
                                    i = R.id.usernameText;
                                    TextView textView4 = (TextView) h7z.a(view, R.id.usernameText);
                                    if (textView4 != null) {
                                        return new ypc((ConstraintLayout) view, textView, textView2, imageView, imageView2, lottieAnimationView, textView3, imageView3, textView4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        a aVar = this.i;
        if (aVar == null || !(aVar instanceof a.b)) {
            return;
        }
        mnc mncVar = this.f;
        wic wicVar = mncVar.i;
        af0 af0Var = mncVar.p;
        int i = this.h;
        pc0 pc0Var = new pc0((Long) null, i, (a.b) aVar, af0Var, (of0) null, 49);
        wicVar.getClass();
        pz0 pz0VarA = wicVar.c.a(pc0Var);
        vlc.a.C0099a c0099aA = wicVar.f.a();
        hz0 hz0Var = wicVar.a;
        long j = i;
        long j2 = pz0VarA.f;
        long j3 = pz0VarA.e;
        String str = pz0VarA.c;
        qf0 qf0Var = pz0VarA.j;
        long j4 = pz0VarA.m;
        long j5 = pz0VarA.i;
        String name = c0099aA != null ? c0099aA.getName() : null;
        String id = c0099aA != null ? c0099aA.getId() : null;
        String type = c0099aA != null ? c0099aA.getType() : null;
        String strValueOf = String.valueOf(pz0VarA.n);
        Integer num = pz0VarA.o;
        hz0Var.b(new q75(af0Var, j, name, id, type, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(num != null ? num.intValue() : 0L), Long.valueOf(j5), str, strValueOf, qf0Var, Long.valueOf(j4)));
        wicVar.b.c(String.format("community_feed_post_%s_dwell_time", Arrays.copyOf(new Object[]{pz0VarA.c}, 1)), new tic(wicVar, i, pz0VarA, pc0Var, null));
    }

    @Override // defpackage.ub3
    public final void o(o8f o8fVar) {
        a aVar = this.i;
        if (aVar == null || !(aVar instanceof a.b)) {
            return;
        }
        mnc mncVar = this.f;
        wic wicVar = mncVar.i;
        af0 af0Var = mncVar.p;
        pc0 pc0Var = new pc0((Long) null, this.h, (a.b) aVar, af0Var, (of0) null, 49);
        wicVar.getClass();
        wicVar.b.b(wicVar.c.a(pc0Var).c, true);
    }
}
