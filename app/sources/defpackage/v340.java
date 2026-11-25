package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PointF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v340 {
    public final Context a;
    public final ec50 b;
    public String c;
    public String d;
    public String e;
    public String f;
    public final int h;
    public PointF i;
    public PointF j;
    public final ap30 k;
    public int g = 0;
    public final dt30 l = new dt30(this, 1);

    public v340(Context context) {
        this.a = context;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        g470 g470Var = g470.A;
        g470Var.r.q();
        this.k = (ap30) g470Var.r.e;
        this.b = (ec50) g470Var.m.g;
    }

    public static final int e(String str, ArrayList arrayList, boolean z) {
        if (!z) {
            return -1;
        }
        arrayList.add(str);
        return arrayList.size() - 1;
    }

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.g = 0;
            this.i = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i = this.g;
        if (i == -1) {
            return;
        }
        dt30 dt30Var = this.l;
        ap30 ap30Var = this.k;
        if (i == 0) {
            if (actionMasked == 5) {
                this.g = 5;
                this.j = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                ap30Var.postDelayed(dt30Var, ((Long) qb40.d.c.a(xa40.B4)).longValue());
                return;
            }
            return;
        }
        if (i == 5) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean z = false;
                for (int i2 = 0; i2 < historySize; i2++) {
                    z |= !d(motionEvent.getHistoricalX(0, i2), motionEvent.getHistoricalY(0, i2), motionEvent.getHistoricalX(1, i2), motionEvent.getHistoricalY(1, i2));
                }
                if (d(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z) {
                    return;
                }
            }
            this.g = -1;
            ap30Var.removeCallbacks(dt30Var);
        }
    }

    public final void b() {
        String str;
        Context context = this.a;
        try {
            if (!(context instanceof Activity)) {
                zvz.V("Can not create dialog without Activity Context");
                return;
            }
            g470 g470Var = g470.A;
            ay3 ay3Var = g470Var.m;
            synchronized (ay3Var.e) {
                str = (String) ay3Var.d;
            }
            String str2 = "Creative preview (enabled)";
            if (true == TextUtils.isEmpty(str)) {
                str2 = "Creative preview";
            }
            String str3 = true != g470Var.m.h() ? "Troubleshooting" : "Troubleshooting (enabled)";
            ArrayList arrayList = new ArrayList();
            final int iE = e("Ad information", arrayList, true);
            final int iE2 = e(str2, arrayList, true);
            final int iE3 = e(str3, arrayList, true);
            boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.R8)).booleanValue();
            final int iE4 = e("Open ad inspector", arrayList, zBooleanValue);
            final int iE5 = e("Ad inspector settings", arrayList, zBooleanValue);
            AlertDialog.Builder builderJ = m170.j(context);
            builderJ.setTitle("Select a debug mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: dz30
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    final v340 v340Var = this.b;
                    ec50 ec50Var = v340Var.b;
                    Context context2 = v340Var.a;
                    final byte b = 0;
                    if (i != iE) {
                        if (i == iE2) {
                            zvz.R("Debug mode [Creative Preview] selected.");
                            qp40.a.execute(new dt30(v340Var, (byte) 2));
                            return;
                        }
                        if (i == iE3) {
                            zvz.R("Debug mode [Troubleshooting] selected.");
                            qp40.a.execute(new dt30(v340Var, (byte) 6));
                            return;
                        }
                        if (i == iE4) {
                            final pp40 pp40Var = qp40.f;
                            pp40 pp40Var2 = qp40.a;
                            if (ec50Var.g()) {
                                pp40Var.execute(new dt30(v340Var, (byte) 5));
                                return;
                            } else {
                                final byte b2 = 1;
                                pp40Var2.execute(new Runnable() { // from class: qy30
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        pp40 pp40Var3 = pp40Var;
                                        v340 v340Var2 = v340Var;
                                        switch (b3) {
                                            case 0:
                                                g470 g470Var2 = g470.A;
                                                ay3 ay3Var2 = g470Var2.m;
                                                Context context3 = v340Var2.a;
                                                if (!ay3Var2.f(context3, v340Var2.d, v340Var2.e)) {
                                                    g470Var2.m.b(context3, v340Var2.d, v340Var2.e);
                                                } else {
                                                    pp40Var3.execute(new dt30(v340Var2, (byte) 4));
                                                }
                                                break;
                                            default:
                                                g470 g470Var3 = g470.A;
                                                ay3 ay3Var3 = g470Var3.m;
                                                Context context4 = v340Var2.a;
                                                if (!ay3Var3.f(context4, v340Var2.d, v340Var2.e)) {
                                                    g470Var3.m.b(context4, v340Var2.d, v340Var2.e);
                                                } else {
                                                    pp40Var3.execute(new dt30(v340Var2, (byte) 3));
                                                }
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                        if (i == iE5) {
                            final pp40 pp40Var3 = qp40.f;
                            pp40 pp40Var4 = qp40.a;
                            if (ec50Var.g()) {
                                pp40Var3.execute(new dt30(v340Var, b));
                                return;
                            } else {
                                pp40Var4.execute(new Runnable() { // from class: qy30
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b;
                                        pp40 pp40Var5 = pp40Var3;
                                        v340 v340Var2 = v340Var;
                                        switch (b3) {
                                            case 0:
                                                g470 g470Var2 = g470.A;
                                                ay3 ay3Var2 = g470Var2.m;
                                                Context context3 = v340Var2.a;
                                                if (!ay3Var2.f(context3, v340Var2.d, v340Var2.e)) {
                                                    g470Var2.m.b(context3, v340Var2.d, v340Var2.e);
                                                } else {
                                                    pp40Var5.execute(new dt30(v340Var2, (byte) 4));
                                                }
                                                break;
                                            default:
                                                g470 g470Var3 = g470.A;
                                                ay3 ay3Var3 = g470Var3.m;
                                                Context context4 = v340Var2.a;
                                                if (!ay3Var3.f(context4, v340Var2.d, v340Var2.e)) {
                                                    g470Var3.m.b(context4, v340Var2.d, v340Var2.e);
                                                } else {
                                                    pp40Var5.execute(new dt30(v340Var2, (byte) 3));
                                                }
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                        return;
                    }
                    if (!(context2 instanceof Activity)) {
                        zvz.V("Can not create dialog without Activity Context");
                        return;
                    }
                    String str4 = v340Var.c;
                    String str5 = "No debug information";
                    if (!TextUtils.isEmpty(str4)) {
                        Uri uriBuild = new Uri.Builder().encodedQuery(str4.replaceAll("\\+", "%20")).build();
                        StringBuilder sb = new StringBuilder();
                        m170 m170Var = g470.A.c;
                        HashMap mapL = m170.l(uriBuild);
                        for (String str6 : mapL.keySet()) {
                            sb.append(str6);
                            sb.append(" = ");
                            sb.append((String) mapL.get(str6));
                            sb.append("\n\n");
                        }
                        String strTrim = sb.toString().trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            str5 = strTrim;
                        }
                    }
                    m170 m170Var2 = g470.A.c;
                    AlertDialog.Builder builderJ2 = m170.j(context2);
                    builderJ2.setMessage(str5);
                    builderJ2.setTitle("Ad Information");
                    builderJ2.setPositiveButton("Share", new wv30(v340Var, str5, b));
                    builderJ2.setNegativeButton("Close", new mw30());
                    builderJ2.create().show();
                }
            });
            builderJ.create().show();
        } catch (WindowManager.BadTokenException e) {
            zvz.O("", e);
        }
    }

    public final void c(Context context) {
        final int i;
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        int iE = e("None", arrayList, true);
        final int iE2 = e("Shake", arrayList, true);
        final int iE3 = e("Flick", arrayList, true);
        int iOrdinal = this.b.r.ordinal();
        byte b2 = 2;
        if (iOrdinal != 1) {
            i = iOrdinal != 2 ? iE : iE3;
        } else {
            i = iE2;
        }
        m170 m170Var = g470.A.c;
        AlertDialog.Builder builderJ = m170.j(context);
        final AtomicInteger atomicInteger = new AtomicInteger(i);
        builderJ.setTitle("Setup gesture");
        builderJ.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i, new umi(atomicInteger, b));
        builderJ.setNegativeButton("Dismiss", new umi(this, b2));
        builderJ.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: n040
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                v340 v340Var = this.b;
                ec50 ec50Var = v340Var.b;
                AtomicInteger atomicInteger2 = atomicInteger;
                if (atomicInteger2.get() != i) {
                    if (atomicInteger2.get() == iE2) {
                        ec50Var.k(bc50.zzb, true);
                    } else if (atomicInteger2.get() == iE3) {
                        ec50Var.k(bc50.zzc, true);
                    } else {
                        ec50Var.k(bc50.zza, true);
                    }
                }
                v340Var.b();
            }
        });
        builderJ.setOnCancelListener(new z040(this, (byte) 0));
        builderJ.create().show();
    }

    public final boolean d(float f, float f2, float f3, float f4) {
        float fAbs = Math.abs(this.i.x - f);
        int i = this.h;
        return fAbs < ((float) i) && Math.abs(this.i.y - f2) < ((float) i) && Math.abs(this.j.x - f3) < ((float) i) && Math.abs(this.j.y - f4) < ((float) i);
    }

    public final String toString() {
        StringBuilder sbR = u.r(100, "{Dialog: ");
        sbR.append(this.c);
        sbR.append(",DebugSignal: ");
        sbR.append(this.f);
        sbR.append(",AFMA Version: ");
        sbR.append(this.e);
        sbR.append(",Ad Unit ID: ");
        return u.p(sbR, this.d, "}");
    }
}
