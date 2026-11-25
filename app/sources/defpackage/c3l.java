package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c3l implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public static final HashMap f = new HashMap();
    public final WeakReference d;
    public final LinkedHashSet b = new LinkedHashSet();
    public final Handler c = new Handler(Looper.getMainLooper());
    public final AtomicBoolean e = new AtomicBoolean(false);

    public c3l(Activity activity) {
        this.d = new WeakReference(activity);
    }

    /* JADX INFO: Removed unreachable split cross block B:23:0x0034 */
    public final void a(View view) {
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            c9i c9iVar = new c9i(view, this, (byte) 14);
            if (!set.contains(this)) {
                try {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        c9iVar.run();
                    } else {
                        this.c.post(c9iVar);
                    }
                } catch (Throwable th) {
                    qp6.a(this, th);
                }
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2 A[SYNTHETIC] */
    public final void b(View view) {
        String str;
        String str2;
        boolean zF;
        LinkedHashSet linkedHashSet = this.b;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            String string = ((EditText) view).getText().toString();
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string2 = StringsKt.r0(string).toString();
            if (string2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = string2.toLowerCase();
            lowerCase.getClass();
            if (lowerCase.length() != 0 && !linkedHashSet.contains(lowerCase) && lowerCase.length() <= 100) {
                linkedHashSet.add(lowerCase);
                HashMap map = new HashMap();
                ArrayList arrayListS0 = w2l.S0(view);
                CopyOnWriteArraySet copyOnWriteArraySet = z2l.d;
                ArrayList arrayListR0 = null;
                for (z2l z2lVar : new HashSet(z2l.a())) {
                    String strReplace = "r2".equals(z2lVar.c()) ? new Regex("[^\\d.]").replace(lowerCase, "") : lowerCase;
                    if (qp6.a.contains(z2lVar)) {
                        str = null;
                    } else {
                        try {
                            str = z2lVar.b;
                        } catch (Throwable th) {
                            qp6.a(z2lVar, th);
                            str = null;
                        }
                    }
                    if (str.length() > 0) {
                        if (qp6.a.contains(z2lVar)) {
                            str2 = null;
                            zF = false;
                            if (!qp6.a.contains(w2l.class)) {
                                try {
                                    strReplace.getClass();
                                    str2.getClass();
                                    zF = new Regex(str2).f(strReplace);
                                } catch (Throwable th2) {
                                    qp6.a(w2l.class, th2);
                                }
                            }
                            if (!zF) {
                            }
                        } else {
                            try {
                                str2 = z2lVar.b;
                            } catch (Throwable th3) {
                                qp6.a(z2lVar, th3);
                                str2 = null;
                            }
                            zF = false;
                            if (!qp6.a.contains(w2l.class)) {
                                strReplace.getClass();
                                str2.getClass();
                                zF = new Regex(str2).f(strReplace);
                            }
                            if (!zF) {
                            }
                        }
                    }
                    if (w2l.b1(arrayListS0, z2lVar.b())) {
                        iyi.G(z2lVar.c(), strReplace, map);
                    } else {
                        if (arrayListR0 == null) {
                            arrayListR0 = w2l.R0(view);
                        }
                        if (w2l.b1(arrayListR0, z2lVar.b())) {
                            iyi.G(z2lVar.c(), strReplace, map);
                        }
                    }
                }
                gt10.e(map);
            }
        } catch (Throwable th4) {
            qp6.a(this, th4);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (qp6.a.contains(this)) {
            return;
        }
        if (view != null) {
            try {
                a(view);
            } catch (Throwable th) {
                qp6.a(this, th);
                return;
            }
        }
        if (view2 != null) {
            a(view2);
        }
    }
}
