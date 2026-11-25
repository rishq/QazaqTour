package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import ch.qos.logback.classic.Level;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z5i {
    public final View a;
    public final lng b;
    public x5i e;
    public lly f;
    public zj20 g;
    public Rect l;
    public final k3i m;
    public Function1 c = new y5i(0);
    public Function1 d = new y5i(1);
    public vly h = new vly(4, tny.b, "");
    public yeg i = yeg.g;
    public final ArrayList j = new ArrayList();
    public final xvh k = myh.a(f2i.NONE, new rog(this, 11));

    public z5i(View view, s61 s61Var, lng lngVar) {
        this.a = view;
        this.b = lngVar;
        this.m = new k3i(s61Var, lngVar);
    }

    public final rgs a(EditorInfo editorInfo) {
        int i;
        int i2;
        vly vlyVar = this.h;
        String str = vlyVar.a.c;
        long j = vlyVar.b;
        yeg yegVar = this.i;
        int i3 = yegVar.e;
        int i4 = yegVar.d;
        boolean z = yegVar.a;
        if (i3 == 1) {
            i = z ? 6 : 0;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                k530.f("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        w7j w7jVar = yegVar.f;
        if (Intrinsics.f(w7jVar, w7j.d)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(jz4.q(10, w7jVar));
            Iterator it = w7jVar.b.iterator();
            while (it.hasNext()) {
                arrayList.add(((u7j) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        if (i4 == 1) {
            i2 = 1;
        } else if (i4 == 2) {
            editorInfo.imeOptions |= Level.ALL_INT;
            i2 = 1;
        } else if (i4 == 3) {
            i2 = 2;
        } else if (i4 == 4) {
            i2 = 3;
        } else if (i4 == 5) {
            i2 = 17;
        } else if (i4 == 6) {
            i2 = 33;
        } else if (i4 == 7) {
            i2 = 129;
        } else if (i4 == 8) {
            i2 = 18;
        } else {
            if (i4 != 9) {
                k530.f("Invalid Keyboard Type");
                return null;
            }
            i2 = 8194;
        }
        editorInfo.inputType = i2;
        if (!z && (i2 & 1) == 1) {
            i2 |= 131072;
            editorInfo.inputType = i2;
            if (yegVar.e == 1) {
                editorInfo.imeOptions |= Pow2.MAX_POW2;
            }
        }
        if ((i2 & 1) == 1) {
            int i5 = yegVar.b;
            if (i5 == 1) {
                i2 |= 4096;
                editorInfo.inputType = i2;
            } else if (i5 == 2) {
                i2 |= 8192;
                editorInfo.inputType = i2;
            } else if (i5 == 3) {
                i2 |= 16384;
                editorInfo.inputType = i2;
            }
            if (yegVar.c) {
                editorInfo.inputType = 32768 | i2;
            }
        }
        int i6 = tny.c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        a930.Q(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (!cgx.a || i4 == 7 || i4 == 8) {
            if (Build.VERSION.SDK_INT >= 35) {
                vz9.d(editorInfo, false);
            }
            Bundle bundle = editorInfo.extras;
            if (bundle == null) {
                bundle = new Bundle();
                editorInfo.extras = bundle;
            }
            bundle.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        } else {
            if (Build.VERSION.SDK_INT >= 35) {
                vz9.d(editorInfo, true);
            }
            Bundle bundle2 = editorInfo.extras;
            if (bundle2 == null) {
                bundle2 = new Bundle();
                editorInfo.extras = bundle2;
            }
            bundle2.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
            n7.u(editorInfo);
        }
        s5i s5iVar = t5i.a;
        if (r8a.d()) {
            r8a.a().i(editorInfo);
        }
        rgs rgsVar = new rgs(this.h, new kvf(this), this.i.c, this.e, this.f, this.g);
        this.j.add(new WeakReference(rgsVar));
        return rgsVar;
    }
}
