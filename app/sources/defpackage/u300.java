package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.alltrails.trails.gallery.ui.interop.TrailGalleryFragment;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u300 extends p2e {
    public final long a;
    public final double b;
    public final int c;
    public final String d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final m800 h;

    public u300(long j, double d, int i, String str, int i2, boolean z, boolean z2, m800 m800Var) {
        m800Var.getClass();
        this.a = j;
        this.b = d;
        this.c = i;
        this.d = str;
        this.e = i2;
        this.f = z;
        this.g = z2;
        this.h = m800Var;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) fragment;
        trailDetailsFragment.getClass();
        y supportFragmentManager = trailDetailsFragment.requireActivity().getSupportFragmentManager();
        supportFragmentManager.getClass();
        Fragment fragmentF = supportFragmentManager.F("TrailGalleryFragment");
        if (fragmentF == null) {
            long jV0 = trailDetailsFragment.v0();
            boolean z = this.e < 3;
            TrailGalleryFragment trailGalleryFragment = new TrailGalleryFragment();
            trailGalleryFragment.setArguments(ut3.X(new Pair("TrailGalleryFragment.TrailRemoteId", Long.valueOf(jV0)), new Pair("TrailGalleryFragment.TrailLengthMeters", Float.valueOf((float) this.b)), new Pair("TrailGalleryFragment.StartTourIndex", Integer.valueOf(this.c)), new Pair("TrailGalleryFragment.StartingImageUrl", this.d), new Pair("TrailGalleryFragment.LowPhotosFallback", Boolean.valueOf(z)), new Pair("TrailGalleryFragment.PlayTrailTour", Boolean.valueOf(this.f)), new Pair("TrailGalleryFragment.ShouldPaywallPremiumTabs", Boolean.valueOf(this.g))));
            fragmentF = trailGalleryFragment;
        }
        a aVar = new a(supportFragmentManager);
        k800 k800Var = k800.a;
        m800 m800Var = this.h;
        if (Intrinsics.f(m800Var, k800Var)) {
            aVar.o(R.anim.noop, R.anim.fragment_details_out, R.anim.noop, R.anim.noop);
        } else {
            if (!Intrinsics.f(m800Var, l800.a)) {
                k530.a();
                return;
            }
            aVar.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        }
        aVar.n(R.id.full_screen_layout, fragmentF, "TrailGalleryFragment");
        aVar.d("TrailGalleryFragment");
        aVar.g();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u300)) {
            return false;
        }
        u300 u300Var = (u300) obj;
        return this.a == u300Var.a && n3l.g(this.b, u300Var.b) && this.c == u300Var.c && Intrinsics.f(this.d, u300Var.d) && this.e == u300Var.e && this.f == u300Var.f && this.g == u300Var.g && Intrinsics.f(this.h, u300Var.h);
    }

    public final int hashCode() {
        int iA = d6e.a(this.c, jg3.a(this.b, Long.hashCode(this.a) * 31, 31), 31);
        String str = this.d;
        return this.h.hashCode() + jg3.b(jg3.b(d6e.a(this.e, (iA + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ShowGallery(trailLocalId=", ", trailLengthMeters=", n3l.k(this.b));
        sbS.append(", currentImageIndex=");
        sbS.append(this.c);
        sbS.append(", currentImageUrl=");
        sbS.append(this.d);
        sbS.append(", totalPhotos=");
        sbS.append(this.e);
        sbS.append(", playTrailTour=");
        sbS.append(this.f);
        sbS.append(", shouldPaywallPremiumTabs=");
        sbS.append(this.g);
        sbS.append(", transitionStyle=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
