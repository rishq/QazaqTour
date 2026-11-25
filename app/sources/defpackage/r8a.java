package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r8a {
    public static final Object j = new Object();
    public static volatile r8a k;
    public final ReentrantReadWriteLock a;
    public final o52 b;
    public volatile byte c;
    public final Handler d;
    public final vc0 e;
    public final q8a f;
    public final c66 g;
    public final boolean h;
    public final en8 i;

    public r8a(rqd rqdVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        q8a q8aVar = rqdVar.a;
        this.f = q8aVar;
        boolean z = rqdVar.b;
        this.h = z;
        this.i = rqdVar.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new o52(0);
        this.g = new c66((byte) 4);
        vc0 vc0Var = new vc0(this);
        this.e = vc0Var;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.c = (byte) 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                q8aVar.a(new n8a(vc0Var));
            } catch (Throwable th2) {
                f(th2);
            }
        }
    }

    public static r8a a() {
        r8a r8aVar;
        synchronized (j) {
            r8aVar = k;
            oo3.D("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", r8aVar != null);
        }
        return r8aVar;
    }

    public static boolean d() {
        return k != null;
    }

    public final int b(int i, CharSequence charSequence) {
        oo3.D("Not initialized yet", c() == 1);
        oo3.C(charSequence, "charSequence cannot be null");
        rt60 rt60Var = (rt60) this.e.a;
        rt60Var.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            i510[] i510VarArr = (i510[]) spanned.getSpans(i, i + 1, i510.class);
            if (i510VarArr.length > 0) {
                return spanned.getSpanStart(i510VarArr[0]);
            }
        }
        return ((d9a) rt60Var.y(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new d9a(i))).c;
    }

    public final int c() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void e() {
        oo3.D("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.h);
        if (c() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = (byte) 0;
            this.a.writeLock().unlock();
            vc0 vc0Var = this.e;
            r8a r8aVar = (r8a) vc0Var.b;
            try {
                r8aVar.f.a(new n8a(vc0Var));
            } catch (Throwable th) {
                r8aVar.f(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new p8a(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ab A[Catch: all -> 0x008e, TryCatch #2 {all -> 0x008e, blocks: (B:35:0x0066, B:38:0x006b, B:40:0x006f, B:42:0x007c, B:49:0x009b, B:51:0x00a5, B:53:0x00a8, B:55:0x00ab, B:57:0x00bb, B:58:0x00be), top: B:94:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb A[Catch: all -> 0x008e, TryCatch #2 {all -> 0x008e, blocks: (B:35:0x0066, B:38:0x006b, B:40:0x006f, B:42:0x007c, B:49:0x009b, B:51:0x00a5, B:53:0x00a8, B:55:0x00ab, B:57:0x00bb, B:58:0x00be), top: B:94:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final CharSequence g(int i, int i2, int i3, CharSequence charSequence) throws Throwable {
        CharSequence charSequence2;
        Throwable th;
        int i4;
        int i5;
        i510[] i510VarArr;
        int spanStart;
        oo3.D("Not initialized yet", c() == 1);
        sc10 sc10Var = null;
        if (i < 0) {
            k530.l("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            k530.l("end cannot be negative");
            return null;
        }
        oo3.w("start should be <= than end", i <= i2);
        if (charSequence == null) {
            return null;
        }
        oo3.w("start should be < than charSequence length", i <= charSequence.length());
        oo3.w("end should be < than charSequence length", i2 <= charSequence.length());
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        boolean z = i3 == 1;
        rt60 rt60Var = (rt60) this.e.a;
        rt60Var.getClass();
        boolean z2 = charSequence instanceof tvw;
        if (z2) {
            ((tvw) charSequence).a();
        }
        if (z2) {
            sc10Var = new sc10((Spannable) charSequence);
            if (sc10Var != null) {
                for (i510 i510Var : i510VarArr) {
                    spanStart = sc10Var.c.getSpanStart(i510Var);
                    int spanEnd = sc10Var.c.getSpanEnd(i510Var);
                    if (spanStart != i2) {
                        sc10Var.removeSpan(i510Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((tvw) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    sc10Var = new sc10((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((tvw) charSequence2).b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, i510.class) <= i2) {
                sc10Var = new sc10();
                sc10Var.b = false;
                sc10Var.c = new SpannableString(charSequence);
            }
            if (sc10Var != null && (i510VarArr = (i510[]) sc10Var.c.getSpans(i, i2, i510.class)) != null && i510VarArr.length > 0) {
                while (i < r2) {
                    spanStart = sc10Var.c.getSpanStart(i510Var);
                    int spanEnd2 = sc10Var.c.getSpanEnd(i510Var);
                    if (spanStart != i2) {
                        sc10Var.removeSpan(i510Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5 || i4 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                try {
                    sc10 sc10Var2 = (sc10) rt60Var.y(charSequence2, i4, i5, Integer.MAX_VALUE, z, new k930((Object) sc10Var, rt60Var.b, (byte) 7));
                    if (sc10Var2 != null) {
                        Spannable spannable = sc10Var2.c;
                        if (z2) {
                            ((tvw) charSequence2).b();
                        }
                        return spannable;
                    }
                    if (!z2) {
                        return charSequence2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((tvw) charSequence2).b();
                    throw th;
                }
            }
            ((tvw) charSequence2).b();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((tvw) charSequence2).b();
        throw th;
    }

    public final void h(o8a o8aVar) {
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new p8a(Arrays.asList(o8aVar), this.c, null));
            } else {
                this.b.add(o8aVar);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        vc0 vc0Var = this.e;
        vc0Var.getClass();
        Bundle bundle = editorInfo.extras;
        v2l v2lVar = (v2l) ((opv) vc0Var.c).b;
        int iA = v2lVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) v2lVar.e).getInt(iA + v2lVar.b) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
