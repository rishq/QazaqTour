package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class fhz {
    public static long a(boolean z, int i, yy2 yy2Var, long j, long j2, int i2, boolean z2, long j3, long j4, long j5, long j6) {
        yy2Var.getClass();
        if (j6 != Long.MAX_VALUE && z2) {
            if (i2 != 0) {
                long j7 = j2 + 900000;
                if (j6 < j7) {
                    return j7;
                }
            }
            return j6;
        }
        if (z) {
            long jScalb = yy2Var == yy2.LINEAR ? j * ((long) i) : (long) Math.scalb(j, i - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j2 + jScalb;
        }
        if (z2) {
            long j8 = i2 == 0 ? j2 + j3 : j2 + j5;
            return (j4 == j5 || i2 != 0) ? j8 : (j5 - j4) + j8;
        }
        if (j2 == -1) {
            return Long.MAX_VALUE;
        }
        return j2 + j3;
    }

    public static final String d(l80 l80Var, Resources resources) {
        String string;
        l80Var.getClass();
        resources.getClass();
        long jB = l80Var.b();
        vu9 vu9Var = wu9.c;
        double dQ = wu9.q(jB, cv9.MINUTES);
        int i = (int) (dQ / 60.0d);
        String string2 = resources.getString(R.string.content_card_estimate_hours, String.valueOf(i));
        string2.getClass();
        String string3 = resources.getString(R.string.content_card_estimate_minutes, String.valueOf((int) (dQ % 60.0d)));
        string3.getClass();
        if (dQ == 0.0d) {
            string3 = "";
        } else if (i > 0) {
            string3 = d6e.B(string2, ServerSentEventKt.SPACE, string3);
        }
        if (StringsKt.T(string3)) {
            string3 = null;
        }
        return (string3 == null || (string = resources.getString(R.string.content_card_estimate, string3)) == null) ? "" : string;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    public static final String e(Context context, w6v w6vVar, String str, String str2, String str3) {
        Resources resources;
        context.getClass();
        w6vVar.getClass();
        int i = ehz.a[w6vVar.ordinal()];
        String strK = null;
        if (i != 1) {
            if (i != 2) {
                k530.a();
                return null;
            }
            Resources resources2 = context.getResources();
            if (resources2 != null) {
                strK = bb20.K(resources2, str2, str3, null);
            }
        } else if (str == null) {
            resources = context.getResources();
            if (resources != null) {
                strK = bb20.K(resources, str2, null, null);
            }
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                resources = context.getResources();
                if (resources != null) {
                    strK = bb20.K(resources, str2, null, null);
                }
            } else {
                strK = str;
            }
        }
        if (strK != null) {
            return strK;
        }
        String string = context.getString(R.string.trail_location_unknown);
        string.getClass();
        return string;
    }

    public static final String f(l80 l80Var, Context context, cc10 cc10Var, String str) {
        l80Var.getClass();
        str.getClass();
        if (context == null) {
            return "";
        }
        Resources resources = context.getResources();
        resources.getClass();
        List listJ = iz4.j(cc10Var.f(resources, l80Var.d(), bc10.SINGLE_PLACE), d(l80Var, resources));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (!StringsKt.T((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.b0(arrayList, str, null, null, null, 62);
    }

    public static final nf5 o(y60 y60Var, d4y d4yVar) {
        boolean zContains;
        y60Var.getClass();
        d4yVar.getClass();
        int iB = yjx.B(d4yVar);
        if (iB != 0) {
            if (iB != 1) {
                k530.a();
                return null;
            }
            int iD = yjx.D(d4yVar);
            boolean zContains2 = false;
            if (iD == 0) {
                zContains = false;
            } else {
                if (iD != 1) {
                    k530.a();
                    return null;
                }
                zContains = ((b4y) d4yVar).c.contains(xc5.d(new eji(r020.b.Trail, Long.valueOf(y60Var.b()), Long.valueOf(y60Var.c()))));
            }
            if (zContains) {
                return kf5.a;
            }
            int iD2 = yjx.D(d4yVar);
            if (iD2 != 0) {
                if (iD2 != 1) {
                    k530.a();
                    return null;
                }
                zContains2 = ((b4y) d4yVar).b.contains(xc5.d(new eji(r020.b.Trail, Long.valueOf(y60Var.b()), Long.valueOf(y60Var.c()))));
            }
            if (zContains2) {
                return jf5.a;
            }
        }
        return mf5.a;
    }

    public static final void p(m930 m930Var, Function1 function1) {
        m930Var.getClass();
        try {
            ct10 ct10VarI = m930Var.i();
            if (ct10VarI != null) {
                m930Var.n((ct10) ((bt10) function1.invoke(ct10VarI.u())).i());
            }
        } catch (Exception e) {
            y.b("UserDataManagerProto", "cannot performUpdateUserData", e);
        }
    }

    public int b(View view, int i) {
        return view.getLeft();
    }

    public int c(View view, int i) {
        return view.getTop();
    }

    public int g(View view) {
        return 0;
    }

    public int h(View view) {
        return 0;
    }

    public abstract void l(int i);

    public abstract void m(View view, int i, int i2);

    public abstract void n(View view, float f, float f2);

    public abstract boolean q(View view, int i);

    public void j() {
    }

    public void i(int i, int i2) {
    }

    public void k(View view, int i) {
    }
}
