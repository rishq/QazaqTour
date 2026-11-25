package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iq40 extends FrameLayout {
    public final pt40 b;
    public final FrameLayout c;
    public final View d;
    public final cb40 e;
    public final hq40 f;
    public final long g;
    public final fq40 h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public long m;
    public long n;
    public String o;
    public String[] p;
    public Bitmap q;
    public final ImageView r;
    public boolean s;

    public iq40(Context context, pt40 pt40Var, int i, boolean z, cb40 cb40Var, lr40 lr40Var) {
        fq40 eq40Var;
        cb40 cb40Var2;
        fq40 ct40Var;
        super(context);
        this.b = pt40Var;
        this.e = cb40Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        st40 st40Var = pt40Var.b;
        cn1.x(st40Var.h);
        Object obj = st40Var.h.c;
        mr40 mr40Var = new mr40(context, st40Var.f, st40Var.C0(), cb40Var, st40Var.K);
        if (i == 3) {
            ct40Var = new ct40(context, mr40Var);
            cb40Var2 = cb40Var;
        } else {
            if (i == 2) {
                st40Var.Y().getClass();
                eq40Var = new vr40(context, mr40Var, pt40Var, z, lr40Var);
                cb40Var2 = cb40Var;
            } else {
                cb40Var2 = cb40Var;
                eq40Var = new eq40(context, pt40Var, z, st40Var.Y().b(), new mr40(context, st40Var.f, st40Var.C0(), cb40Var, st40Var.K));
            }
            ct40Var = eq40Var;
        }
        this.h = ct40Var;
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(0);
        frameLayout.addView(ct40Var, new FrameLayout.LayoutParams(-1, -1, 17));
        qa40 qa40Var = xa40.J;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) qb40Var.c.a(xa40.G)).booleanValue()) {
            k();
        }
        this.r = new ImageView(context);
        this.g = ((Long) qb40Var.c.a(xa40.L)).longValue();
        boolean zBooleanValue = ((Boolean) qb40Var.c.a(xa40.I)).booleanValue();
        this.l = zBooleanValue;
        cb40Var2.b("spinner_used", true != zBooleanValue ? "0" : "1");
        this.f = new hq40(this);
        ct40Var.v(this);
    }

    public final void a(int i, int i2, int i3, int i4) {
        if (zvz.P()) {
            StringBuilder sbS = d6e.s(i, i2, "Set video bounds to x:", ";y:", ";w:");
            sbS.append(i3);
            sbS.append(";h:");
            sbS.append(i4);
            zvz.N(sbS.toString());
        }
        if (i3 == 0 || i4 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
        layoutParams.setMargins(i, i2, 0, 0);
        this.c.setLayoutParams(layoutParams);
        requestLayout();
    }

    public final void b() {
        pt40 pt40Var = this.b;
        if (pt40Var.e() == null || !this.j || this.k) {
            return;
        }
        pt40Var.e().getWindow().clearFlags(128);
        this.j = false;
    }

    public final void c(String str, String... strArr) {
        HashMap map = new HashMap();
        fq40 fq40Var = this.h;
        Integer numZ = fq40Var != null ? fq40Var.z() : null;
        if (numZ != null) {
            map.put("playerId", numZ.toString());
        }
        map.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                map.put(str2, str3);
                str2 = null;
            }
        }
        this.b.c("onVideoEvent", map);
    }

    public final void d() {
        if (((Boolean) qb40.d.c.a(xa40.R1)).booleanValue()) {
            this.f.a();
        }
        c("ended", new String[0]);
        b();
    }

    public final void e() {
        c("pause", new String[0]);
        b();
        this.i = false;
    }

    public final void f() {
        if (((Boolean) qb40.d.c.a(xa40.R1)).booleanValue()) {
            hq40 hq40Var = this.f;
            hq40Var.c = false;
            rp50 rp50Var = m170.l;
            rp50Var.removeCallbacks(hq40Var);
            rp50Var.postDelayed(hq40Var, 250L);
        }
        pt40 pt40Var = this.b;
        if (pt40Var.e() != null && !this.j) {
            boolean z = (pt40Var.e().getWindow().getAttributes().flags & 128) != 0;
            this.k = z;
            if (!z) {
                pt40Var.e().getWindow().addFlags(128);
                this.j = true;
            }
        }
        this.i = true;
    }

    public final void finalize() throws Throwable {
        try {
            this.f.a();
            fq40 fq40Var = this.h;
            if (fq40Var != null) {
                qp40.f.execute(new o340(fq40Var, (byte) 11));
            }
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        fq40 fq40Var = this.h;
        if (fq40Var != null && this.n == 0) {
            c("canplaythrough", "duration", String.valueOf(fq40Var.k() / 1000.0f), "videoWidth", String.valueOf(fq40Var.m()), "videoHeight", String.valueOf(fq40Var.l()));
        }
    }

    public final void h() {
        this.d.setVisibility(4);
        m170.l.post(new gq40(this, (byte) 0));
    }

    public final void i() {
        if (this.s && this.q != null) {
            ImageView imageView = this.r;
            if (imageView.getParent() == null) {
                imageView.setImageBitmap(this.q);
                imageView.invalidate();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                FrameLayout frameLayout = this.c;
                frameLayout.addView(imageView, layoutParams);
                frameLayout.bringChildToFront(imageView);
            }
        }
        this.f.a();
        this.n = this.m;
        m170.l.post(new gq40(this, (byte) 2));
    }

    public final void j(int i, int i2) {
        if (this.l) {
            qa40 qa40Var = xa40.K;
            qb40 qb40Var = qb40.d;
            int iMax = Math.max(i / ((Integer) qb40Var.c.a(qa40Var)).intValue(), 1);
            int iMax2 = Math.max(i2 / ((Integer) qb40Var.c.a(qa40Var)).intValue(), 1);
            Bitmap bitmap = this.q;
            if (bitmap != null && bitmap.getWidth() == iMax && this.q.getHeight() == iMax2) {
                return;
            }
            this.q = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.s = false;
        }
    }

    public final void k() {
        fq40 fq40Var = this.h;
        if (fq40Var == null) {
            return;
        }
        TextView textView = new TextView(fq40Var.getContext());
        Resources resourcesB = g470.A.g.b();
        textView.setText(String.valueOf(resourcesB == null ? "AdMob - " : resourcesB.getString(R.string.watermark_label_prefix)).concat(fq40Var.q()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        FrameLayout frameLayout = this.c;
        frameLayout.addView(textView, layoutParams);
        frameLayout.bringChildToFront(textView);
    }

    public final void l() {
        fq40 fq40Var = this.h;
        if (fq40Var == null) {
            return;
        }
        long jI = fq40Var.i();
        if (this.m == jI || jI <= 0) {
            return;
        }
        float f = jI / 1000.0f;
        if (((Boolean) qb40.d.c.a(xa40.P1)).booleanValue()) {
            String strValueOf = String.valueOf(f);
            String strValueOf2 = String.valueOf(fq40Var.p());
            String strValueOf3 = String.valueOf(fq40Var.n());
            String strValueOf4 = String.valueOf(fq40Var.o());
            String strValueOf5 = String.valueOf(fq40Var.j());
            g470.A.getClass();
            c("timeupdate", RtspHeaders.Values.TIME, strValueOf, "totalBytes", strValueOf2, "qoeCachedBytes", strValueOf3, "qoeLoadedBytes", strValueOf4, "droppedFrames", strValueOf5, "reportTime", String.valueOf(System.currentTimeMillis()));
        } else {
            c("timeupdate", RtspHeaders.Values.TIME, String.valueOf(f));
        }
        this.m = jI;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        byte b = 0;
        hq40 hq40Var = this.f;
        if (z) {
            hq40Var.c = false;
            rp50 rp50Var = m170.l;
            rp50Var.removeCallbacks(hq40Var);
            rp50Var.postDelayed(hq40Var, 250L);
        } else {
            hq40Var.a();
            this.n = this.m;
        }
        m170.l.post(new hq40(this, z, b));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        byte b = 1;
        boolean z = false;
        hq40 hq40Var = this.f;
        if (i == 0) {
            hq40Var.c = false;
            rp50 rp50Var = m170.l;
            rp50Var.removeCallbacks(hq40Var);
            rp50Var.postDelayed(hq40Var, 250L);
            z = true;
        } else {
            hq40Var.a();
            this.n = this.m;
        }
        m170.l.post(new hq40(this, z, b));
    }
}
