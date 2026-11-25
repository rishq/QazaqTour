package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.RemoteException;
import android.util.Log;
import androidx.activity.result.IntentSenderRequest;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bq8 {
    public int a;
    public int b;
    public final Object c;
    public Object d;

    public bq8(CharSequence charSequence, int i, Locale locale) {
        this.c = charSequence;
        if (charSequence.length() < 0) {
            hmg.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            hmg.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.d = wordInstance;
        this.a = Math.max(0, -50);
        this.b = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new qi4(i, charSequence));
    }

    public IntentSenderRequest a() {
        return new IntentSenderRequest((IntentSender) this.c, (Intent) this.d, this.a, this.b);
    }

    public void b(int i) {
        int i2 = this.a;
        int i3 = this.b;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbS = d6e.s(i, i2, "Invalid offset: ", ". Valid range is [", " , ");
        sbS.append(i3);
        sbS.append(']');
        hmg.a(sbS.toString());
    }

    public boolean c(int i) {
        CharSequence charSequence = (CharSequence) this.c;
        int i2 = this.a + 1;
        if (i > this.b || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!r8a.d()) {
                    return false;
                }
                r8a r8aVarA = r8a.a();
                if (r8aVarA.c() != 1 || r8aVarA.b(i3, charSequence) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean d(int i) {
        int i2 = this.a + 1;
        if (i > this.b || i2 > i) {
            return false;
        }
        return r9j.N(Character.codePointBefore((CharSequence) this.c, i));
    }

    public boolean e(int i) {
        b(i);
        if (!((BreakIterator) this.d).isBoundary(i)) {
            return false;
        }
        if (g(i) && g(i - 1) && g(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.c).length() - 1 || !(f(i) || f(i + 1));
    }

    public boolean f(int i) {
        CharSequence charSequence = (CharSequence) this.c;
        int i2 = i - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (Intrinsics.f(unicodeBlockOf, unicodeBlock) && Intrinsics.f(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return Intrinsics.f(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && Intrinsics.f(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean g(int i) {
        CharSequence charSequence = (CharSequence) this.c;
        int i2 = this.a;
        if (i >= this.b || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!r8a.d()) {
                return false;
            }
            r8a r8aVarA = r8a.a();
            if (r8aVarA.c() != 1 || r8aVarA.b(i, charSequence) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean h(int i) {
        int i2 = this.a;
        if (i >= this.b || i2 > i) {
            return false;
        }
        return r9j.N(Character.codePointAt((CharSequence) this.c, i));
    }

    public void i(int i, int i2, int i3, int i4) {
        int i5 = this.b;
        if (i < 0) {
            int i6 = this.a;
            i += i6;
            i2 += 4 - ((i6 + 4) % 8);
        }
        if (i2 < 0) {
            i2 += i5;
            i += 4 - ((i5 + 4) % 8);
        }
        ((byte[]) this.d)[(i * i5) + i2] = (byte) ((((String) this.c).charAt(i3) & (1 << (8 - i4))) == 0 ? 0 : 1);
    }

    public int j(int i) {
        b(i);
        int iFollowing = ((BreakIterator) this.d).following(i);
        return (g(iFollowing + (-1)) && g(iFollowing) && !f(iFollowing)) ? j(iFollowing) : iFollowing;
    }

    public int k(int i) {
        b(i);
        int iPreceding = ((BreakIterator) this.d).preceding(i);
        return (g(iPreceding) && c(iPreceding) && !f(iPreceding)) ? k(iPreceding) : iPreceding;
    }

    public void l(Intent intent) {
        this.d = intent;
    }

    public void m(int i, int i2) {
        this.b = i;
        this.a = i2;
    }

    public void n(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        i(i4, i5, i3, 1);
        int i6 = i2 - 1;
        i(i4, i6, i3, 2);
        int i7 = i - 1;
        i(i7, i5, i3, 3);
        i(i7, i6, i3, 4);
        i(i7, i2, i3, 5);
        i(i, i5, i3, 6);
        i(i, i6, i3, 7);
        i(i, i2, i3, 8);
    }

    public synchronized void o() {
        try {
            nw50 nw50Var = (nw50) this.c;
            if (nw50Var.b) {
                nw50Var.a.Q2((byte[]) this.d);
                ((nw50) this.c).a.y1(this.a);
                ((nw50) this.c).a.y(this.b);
                ((nw50) this.c).a.u2();
                ((nw50) this.c).a.d();
                return;
            }
            return;
        } catch (RemoteException e) {
            Log.d("GASS", "Clearcut log failed", e);
            return;
        }
        throw th;
    }

    public /* synthetic */ bq8(nw50 nw50Var, byte[] bArr) {
        this.c = nw50Var;
        this.d = bArr;
    }

    public bq8(int i, ArrayList arrayList, int i2, x040 x040Var) {
        this.a = i;
        this.c = arrayList;
        this.b = i2;
        this.d = x040Var;
    }

    public bq8(String str, int i, int i2) {
        this.c = str;
        this.b = i;
        this.a = i2;
        byte[] bArr = new byte[i * i2];
        this.d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public bq8(IntentSender intentSender) {
        intentSender.getClass();
        this.c = intentSender;
    }

    public bq8(int i, int i2, float[] fArr, float[] fArr2) {
        this.a = i;
        ln1.w(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.c = fArr;
        this.d = fArr2;
        this.b = i2;
    }
}
