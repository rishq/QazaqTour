package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListOverflowFragment;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xzr extends vb3 {
    public static final long i = UUID.randomUUID().getLeastSignificantBits();
    public static final long j = UUID.randomUUID().getLeastSignificantBits();
    public static final long k = UUID.randomUUID().getLeastSignificantBits();
    public final lpc e;
    public final mnc f;
    public final a g;
    public final int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xzr(long j2, lpc lpcVar, mnc mncVar, a aVar, int i2) {
        super(j2);
        mncVar.getClass();
        this.e = lpcVar;
        this.f = mncVar;
        this.g = aVar;
        this.h = i2;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i2) {
        hlc hlcVar = (hlc) dj20Var;
        hlcVar.getClass();
        r(hlcVar);
        q(hlcVar);
    }

    @Override // defpackage.ub3
    public final void c(dj20 dj20Var, int i2, List list) {
        hlc hlcVar = (hlc) dj20Var;
        hlcVar.getClass();
        list.getClass();
        if (list.contains(Long.valueOf(i))) {
            r(hlcVar);
            q(hlcVar);
        } else if (list.contains(Long.valueOf(j))) {
            r(hlcVar);
            q(hlcVar);
        } else if (list.contains(Long.valueOf(k))) {
            r(hlcVar);
        } else {
            r(hlcVar);
            q(hlcVar);
        }
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        long j2;
        ub3Var.getClass();
        if (!(ub3Var instanceof xzr)) {
            return null;
        }
        lpc lpcVar = ((xzr) ub3Var).e;
        boolean z = lpcVar.d;
        long j3 = lpcVar.b;
        lpc lpcVar2 = this.e;
        if (j3 != lpcVar2.b) {
            return null;
        }
        boolean z2 = lpcVar2.d;
        if (z2 || !z) {
            j2 = (!z2 || z) ? k : j;
        } else {
            j2 = i;
        }
        return Long.valueOf(j2);
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_item_reaction;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        xzr xzrVar = ub3Var instanceof xzr ? (xzr) ub3Var : null;
        return Intrinsics.f(xzrVar != null ? xzrVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i2 = hlc.y;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        hlc hlcVar = (hlc) ek20.c(null, view, R.layout.feed_item_reaction);
        s7j.U(hlcVar, this.f.a());
        return hlcVar;
    }

    public final void q(hlc hlcVar) {
        if (this.e.d) {
            ImageView imageView = hlcVar.v;
            imageView.getClass();
            imageView.setImageResource(R.drawable.ic_denali_thumbs_up_filled);
        } else {
            ImageView imageView2 = hlcVar.v;
            imageView2.getClass();
            imageView2.setImageResource(R.drawable.ic_denali_thumbs_up);
        }
    }

    public final void r(final hlc hlcVar) {
        hlcVar.u.setOnClickListener(null);
        final byte b = 0;
        hlcVar.u.setClickable(false);
        ilc ilcVar = (ilc) hlcVar;
        ilcVar.x = this.e.e;
        synchronized (ilcVar) {
            ilcVar.z |= 1;
        }
        ilcVar.m(13);
        ilcVar.p();
        if (!StringsKt.T(this.e.e)) {
            hlcVar.u.setOnClickListener(new View.OnClickListener(this) { // from class: vzr
                public final /* synthetic */ xzr c;

                {
                    this.c = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b2 = b;
                    xzr xzrVar = this.c;
                    switch (b2) {
                        case 0:
                            mnc mncVar = xzrVar.f;
                            lpc lpcVar = xzrVar.e;
                            klc klcVar = lpcVar.g;
                            klc klcVar2 = lpcVar.f;
                            if (klcVar != null) {
                                y7f y7fVar = xzrVar.b;
                                if (y7fVar != null) {
                                    y7fVar.e(xzrVar, 0);
                                }
                                pic picVar = mncVar.c;
                                String href = klcVar.getHref();
                                pz0 pz0VarA = mncVar.m.a(new pc0((Long) null, xzrVar.h, xzrVar.g, mncVar.p, (of0) null, 49));
                                href.getClass();
                                b55 b55Var = (b55) picVar.a;
                                b55Var.getClass();
                                z13 z13Var = b55Var.a;
                                if (z13Var.getSupportFragmentManager().F("ConnectionsListOverflowFragment") == null) {
                                    y supportFragmentManager = z13Var.getSupportFragmentManager();
                                    androidx.fragment.app.a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
                                    aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                                    aVarD.d("ConnectionsListOverflowFragment");
                                    f46 f46Var = new f46(href, pz0VarA);
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("connections_list_overflow_title_key", R.string.reactions_title);
                                    bundle.putSerializable("connections_list_config_key", f46Var);
                                    ConnectionsListOverflowFragment connectionsListOverflowFragment = new ConnectionsListOverflowFragment();
                                    connectionsListOverflowFragment.setArguments(bundle);
                                    aVarD.n(R.id.full_screen_layout, connectionsListOverflowFragment, "ConnectionsListOverflowFragment");
                                    aVarD.g();
                                }
                            } else if (klcVar2 != null) {
                                xzrVar.t(klcVar2, lpcVar);
                            }
                            break;
                        default:
                            lpc lpcVar2 = xzrVar.e;
                            klc klcVar3 = lpcVar2.f;
                            if (klcVar3 != null) {
                                xzrVar.t(klcVar3, lpcVar2);
                            }
                            break;
                    }
                }
            });
        }
        final byte b2 = 1;
        hlcVar.v.setOnClickListener(new View.OnClickListener(this) { // from class: vzr
            public final /* synthetic */ xzr c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                xzr xzrVar = this.c;
                switch (b3) {
                    case 0:
                        mnc mncVar = xzrVar.f;
                        lpc lpcVar = xzrVar.e;
                        klc klcVar = lpcVar.g;
                        klc klcVar2 = lpcVar.f;
                        if (klcVar != null) {
                            y7f y7fVar = xzrVar.b;
                            if (y7fVar != null) {
                                y7fVar.e(xzrVar, 0);
                            }
                            pic picVar = mncVar.c;
                            String href = klcVar.getHref();
                            pz0 pz0VarA = mncVar.m.a(new pc0((Long) null, xzrVar.h, xzrVar.g, mncVar.p, (of0) null, 49));
                            href.getClass();
                            b55 b55Var = (b55) picVar.a;
                            b55Var.getClass();
                            z13 z13Var = b55Var.a;
                            if (z13Var.getSupportFragmentManager().F("ConnectionsListOverflowFragment") == null) {
                                y supportFragmentManager = z13Var.getSupportFragmentManager();
                                androidx.fragment.app.a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
                                aVarD.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                                aVarD.d("ConnectionsListOverflowFragment");
                                f46 f46Var = new f46(href, pz0VarA);
                                Bundle bundle = new Bundle();
                                bundle.putInt("connections_list_overflow_title_key", R.string.reactions_title);
                                bundle.putSerializable("connections_list_config_key", f46Var);
                                ConnectionsListOverflowFragment connectionsListOverflowFragment = new ConnectionsListOverflowFragment();
                                connectionsListOverflowFragment.setArguments(bundle);
                                aVarD.n(R.id.full_screen_layout, connectionsListOverflowFragment, "ConnectionsListOverflowFragment");
                                aVarD.g();
                            }
                        } else if (klcVar2 != null) {
                            xzrVar.t(klcVar2, lpcVar);
                        }
                        break;
                    default:
                        lpc lpcVar2 = xzrVar.e;
                        klc klcVar3 = lpcVar2.f;
                        if (klcVar3 != null) {
                            xzrVar.t(klcVar3, lpcVar2);
                        }
                        break;
                }
            }
        });
        hlcVar.s.setText(this.e.j);
        hlcVar.t.setOnClickListener(new View.OnClickListener(this) { // from class: wzr
            public final /* synthetic */ xzr c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                snx snxVar;
                byte b3 = b;
                hlc hlcVar2 = hlcVar;
                xzr xzrVar = this.c;
                switch (b3) {
                    case 0:
                        String str = xzrVar.e.l;
                        if (str != null) {
                            boolean z = hlcVar2.d.getContext() instanceof SingleCommunityFeedPostActivity;
                            mnc mncVar = xzrVar.f;
                            if (!z) {
                                xzrVar.s(str, mncVar.c, true);
                            } else {
                                jk jkVar = ((b55) mncVar.c.a).a;
                                snxVar = jkVar instanceof snx ? (snx) jkVar : null;
                                if (snxVar != null) {
                                    snxVar.q(false);
                                }
                            }
                        }
                        break;
                    default:
                        lpc lpcVar = xzrVar.e;
                        mnc mncVar2 = xzrVar.f;
                        boolean z2 = lpcVar.i == 0;
                        if (!(hlcVar2.d.getContext() instanceof SingleCommunityFeedPostActivity)) {
                            String str2 = z2 ? lpcVar.l : lpcVar.k;
                            if (str2 != null) {
                                xzrVar.s(str2, mncVar2.c, z2);
                            }
                        } else {
                            boolean z3 = !z2;
                            jk jkVar2 = ((b55) mncVar2.c.a).a;
                            snxVar = jkVar2 instanceof snx ? (snx) jkVar2 : null;
                            if (snxVar != null) {
                                snxVar.q(z3);
                            }
                        }
                        break;
                }
            }
        });
        hlcVar.s.setOnClickListener(new View.OnClickListener(this) { // from class: wzr
            public final /* synthetic */ xzr c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                snx snxVar;
                byte b3 = b2;
                hlc hlcVar2 = hlcVar;
                xzr xzrVar = this.c;
                switch (b3) {
                    case 0:
                        String str = xzrVar.e.l;
                        if (str != null) {
                            boolean z = hlcVar2.d.getContext() instanceof SingleCommunityFeedPostActivity;
                            mnc mncVar = xzrVar.f;
                            if (!z) {
                                xzrVar.s(str, mncVar.c, true);
                            } else {
                                jk jkVar = ((b55) mncVar.c.a).a;
                                snxVar = jkVar instanceof snx ? (snx) jkVar : null;
                                if (snxVar != null) {
                                    snxVar.q(false);
                                }
                            }
                        }
                        break;
                    default:
                        lpc lpcVar = xzrVar.e;
                        mnc mncVar2 = xzrVar.f;
                        boolean z2 = lpcVar.i == 0;
                        if (!(hlcVar2.d.getContext() instanceof SingleCommunityFeedPostActivity)) {
                            String str2 = z2 ? lpcVar.l : lpcVar.k;
                            if (str2 != null) {
                                xzrVar.s(str2, mncVar2.c, z2);
                            }
                        } else {
                            boolean z3 = !z2;
                            jk jkVar2 = ((b55) mncVar2.c.a).a;
                            snxVar = jkVar2 instanceof snx ? (snx) jkVar2 : null;
                            if (snxVar != null) {
                                snxVar.q(z3);
                            }
                        }
                        break;
                }
            }
        });
    }

    public final void s(String str, pic picVar, boolean z) {
        mnc mncVar = this.f;
        pz0 pz0VarA = mncVar.m.a(new pc0((Long) null, this.h, this.g, mncVar.p, (of0) null, 49));
        ofw ofwVar = mncVar.k;
        ofwVar.getClass();
        vlc.a.C0099a c0099aA = ofwVar.d.a();
        hz0 hz0Var = ofwVar.a;
        af0 af0Var = pz0VarA.l;
        long j2 = pz0VarA.d;
        long j3 = pz0VarA.f;
        long j4 = pz0VarA.e;
        String str2 = pz0VarA.c;
        qf0 qf0Var = pz0VarA.j;
        long j5 = pz0VarA.m;
        long j6 = pz0VarA.i;
        hz0Var.b(new b65(af0Var, j2, c0099aA != null ? c0099aA.getName() : null, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, j3, j4, Long.valueOf(j6), str2, qf0Var, j5));
        ((b55) picVar.a).h(new ydw(pz0VarA, z, z ? pyu.INSTANCE : qyu.INSTANCE, str));
    }

    public final void t(klc klcVar, lpc lpcVar) {
        r6t r6tVarB;
        ddw<uzr> ddwVarAddReactionByUrl;
        mnc mncVar = this.f;
        b0s b0sVar = mncVar.n;
        lpc lpcVar2 = this.e;
        String str = lpcVar2.h;
        boolean z = !lpcVar2.d;
        jlc jlcVar = jlc.Like;
        zzr zzrVar = b0sVar.a;
        str.getClass();
        jlcVar.getClass();
        klcVar.getClass();
        b0sVar.b.g(new nlc(str, new mlc.b(sjk.l(kotlin.collections.a.c(new Pair(jlcVar, Boolean.valueOf(z)))), lpcVar)));
        int i2 = a0s.a[klcVar.getRel().ordinal()];
        if (i2 != 1) {
            ddwVarAddReactionByUrl = i2 != 2 ? ddw.e(new IllegalArgumentException("invalid link.rel for reaction actions")) : zzrVar.removeReactionByUrl(klcVar.getHref());
        } else {
            String payload = klcVar.getPayload();
            if (payload != null) {
                t6t.Companion.getClass();
                r6tVarB = s6t.b(payload, null);
            } else {
                r6tVarB = null;
            }
            ddwVarAddReactionByUrl = zzrVar.addReactionByUrl(klcVar.getHref(), r6tVarB);
        }
        ln1.B0(ln1.S(ddwVarAddReactionByUrl), "ReactionsWorker", null, new ucr(b0sVar, (byte) 4), 2);
        wic wicVar = mncVar.i;
        af0 af0Var = mncVar.p;
        pc0 pc0Var = new pc0((Long) null, this.h, this.g, af0Var, (of0) null, 49);
        boolean z2 = lpcVar2.d;
        wicVar.getClass();
        pz0 pz0VarA = wicVar.c.a(pc0Var);
        vlc.a.C0099a c0099aA = wicVar.f.a();
        hz0 hz0Var = wicVar.a;
        long j2 = pz0VarA.d;
        long j3 = pz0VarA.f;
        long j4 = pz0VarA.e;
        String str2 = pz0VarA.c;
        qf0 qf0Var = pz0VarA.j;
        boolean z3 = pz0VarA.g;
        uf0 uf0Var = uf0.Like;
        long j5 = pz0VarA.m;
        hz0Var.b(new s75(af0Var, j2, c0099aA != null ? c0099aA.getName() : null, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, z2, Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(pz0VarA.i), str2, qf0Var, Long.valueOf(j5), Boolean.valueOf(z3), uf0Var));
    }
}
